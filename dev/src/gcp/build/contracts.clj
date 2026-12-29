(ns gcp.build.contracts
  "Contract snapshots, breaking-change diffing, and clj-kondo config export
   for GCP wrapper packages."
  (:require
    [clojure.edn :as edn]
    [clojure.java.io :as io]
    [clojure.pprint :as pprint]
    [clojure.string :as string]
    [gcp.dev.pkg :as p]
    [gcp.dev.toolchain.emit.facade :as facade]
    [gcp.dwim :as dwim]
    [gcp.global :as g])
  (:import
    (java.io File)))

(defn ^File contracts-file
  "Returns dev/state/<pkg>/contracts.edn."
  [pkg]
  (io/file (:state-root pkg) "contracts.edn"))

(defn- manual-facade-contracts
  [facade-ns]
  (try
    (require facade-ns)
    (into {}
          (for [[sym v] (ns-publics facade-ns)
                :let [c (:gcp/contract (meta v))]
                :when (map? c)]
            [(symbol (name facade-ns) (name sym))
             (cond-> (select-keys c [:arities :returns])
               (and (nil? (:arities c)) (seq (:arglists (meta v))))
               (assoc :arities
                      (into (sorted-map)
                            (map (fn [al]
                                   [(count al)
                                    (into [:catn]
                                          (map-indexed (fn [i p]
                                                         [(keyword (if (symbol? p) (name p) (str "arg" i)))
                                                          :any])
                                                       al))]))
                            (:arglists (meta v)))))]))
    (catch Throwable _ {})))

(defn snapshot-contracts
  "Extracts a deterministic sorted map {facade-sym {:arities ... :returns ...}}
   covering all defdwim commands and manual :gcp/contract facade vars in `pkg-or-key`."
  [pkg-or-key]
  (let [pkg (if (map? pkg-or-key) pkg-or-key (p/as-pkg pkg-or-key))]
    (into (sorted-map)
          (mapcat (fn [{:keys [facade-ns generated? ops-overrides] :or {generated? true} :as entry}]
                    (if generated?
                      (let [cmds (try (facade/collect-facade-commands entry)
                                      (catch Throwable _ []))
                            cmd-entries (for [cmd cmds]
                                          [(:facade cmd)
                                           (cond-> {}
                                             (:arities cmd) (assoc :arities (into (sorted-map) (:arities cmd)))
                                             (:returns cmd) (assoc :returns (:returns cmd)))])
                            ;; Also scan :ops-overrides namespaces so aux/data-plane vars
                            ;; carrying :gcp/contract are included in snapshots and clj-kondo.
                            extra-nss (->> (keys ops-overrides)
                                           (keep (fn [sym]
                                                   (when-let [ns-str (and (symbol? sym) (namespace sym))]
                                                     (let [ns-sym (symbol ns-str)]
                                                       (when (not= ns-sym facade-ns) ns-sym)))))
                                           distinct
                                           sort)
                            manual-entries (mapcat manual-facade-contracts extra-nss)]
                        (concat cmd-entries manual-entries))
                      (let [manual-nss (sort (distinct
                                               (concat [facade-ns]
                                                       (:main-namespaces pkg)
                                                       (keep (fn [sym]
                                                               (when-let [ns-str (and (symbol? sym) (namespace sym))]
                                                                 (symbol ns-str)))
                                                             (keys ops-overrides)))))]
                        (mapcat manual-facade-contracts manual-nss))))
                  (:facades pkg)))))

(defn write-contracts-snapshot!
  "Writes dev/state/<pkg>/contracts.edn and returns {:file ... :ops-count ...}."
  [pkg-or-key]
  (let [pkg  (if (map? pkg-or-key) pkg-or-key (p/as-pkg pkg-or-key))
        ^File f (contracts-file pkg)
        snap (snapshot-contracts pkg)]
    (io/make-parents f)
    (with-open [w (io/writer f)]
      (binding [*print-namespace-maps* false]
        (pprint/pprint snap w)))
    {:package   (:name pkg)
     :file      (.getPath f)
     :ops-count (count snap)}))

(defn read-contracts-snapshot
  "Reads dev/state/<pkg>/contracts.edn, or returns nil if absent."
  [pkg]
  (let [^File f (contracts-file pkg)]
    (when (.exists f)
      (edn/read-string (slurp f)))))

(defn- returns-diff
  [op-sym old-ret new-ret]
  (let [old-clean (if (map? old-ret) (dissoc old-ret :doc) old-ret)
        new-clean (if (map? new-ret) (dissoc new-ret :doc) new-ret)]
    (cond
      (= old-clean new-clean)
      (when (and (map? old-ret) (map? new-ret) (not= (:doc old-ret) (:doc new-ret)))
        {:additive {:op op-sym :kind :doc-updated}})

      ;; Tightening nullable -> non-nullable on output is safe/additive for callers
      ;; (breaking changes are: removed op, removed/changed arity, or incompatible return change).
      (and (map? old-clean) (map? new-clean)
           (= (dissoc old-clean :nullable?) (dissoc new-clean :nullable?))
           (true? (:nullable? old-clean))
           (not (true? (:nullable? new-clean))))
      {:additive {:op op-sym :kind :return-tightened :old old-clean :new new-clean}}

      :else
      {:breaking {:op op-sym :kind :return-changed :old old-ret :new new-ret}})))

(defn diff-contracts
  "Diffs two contract snapshots, classifying changes into :breaking and :additive."
  [old-snap new-snap]
  (let [breaking (atom [])
        additive (atom [])
        old-keys (set (keys old-snap))
        new-keys (set (keys new-snap))]
    (doseq [op (sort (remove new-keys old-keys))]
      (swap! breaking conj {:op op :kind :removed-op}))
    (doseq [op (sort (remove old-keys new-keys))]
      (swap! additive conj {:op op :kind :added-op}))
    (doseq [op (sort (filter new-keys old-keys))
            :let [old-c (get old-snap op)
                  new-c (get new-snap op)
                  old-a (or (:arities old-c) {})
                  new-a (or (:arities new-c) {})]]
      (doseq [ar (sort (keys old-a))]
        (cond
          (not (contains? new-a ar))
          (swap! breaking conj {:op op :kind :removed-arity :arity ar})

          (not= (get old-a ar) (get new-a ar))
          (swap! breaking conj {:op op :kind :changed-arity :arity ar
                                :old (get old-a ar) :new (get new-a ar)})))
      (doseq [ar (sort (remove #(contains? old-a %) (keys new-a)))]
        (swap! additive conj {:op op :kind :added-arity :arity ar}))
      (when-let [rd (returns-diff op (:returns old-c) (:returns new-c))]
        (when-let [b (:breaking rd)] (swap! breaking conj b))
        (when-let [a (:additive rd)] (swap! additive conj a))))
    {:compatible? (empty? @breaking)
     :breaking    @breaking
     :additive    @additive}))

(defn contract-diff-status
  "Compares live contracts against dev/state/<pkg>/contracts.edn."
  [pkg-or-key]
  (let [pkg      (if (map? pkg-or-key) pkg-or-key (p/as-pkg pkg-or-key))
        old-snap (read-contracts-snapshot pkg)]
    (if-not old-snap
      {:has-snapshot? false
       :compatible?   true
       :breaking      []
       :additive      []}
      (assoc (diff-contracts old-snap (snapshot-contracts pkg))
             :has-snapshot? true))))

(defn assert-contracts-compatible!
  "Throws ex-info if live contracts have breaking changes relative to dev/state/<pkg>/contracts.edn."
  [pkg-or-key]
  (let [pkg (if (map? pkg-or-key) pkg-or-key (p/as-pkg pkg-or-key))
        st  (contract-diff-status pkg)]
    (when-not (:compatible? st)
      (let [pkg-key (some (fn [[k v]] (when (= (:name v) (:name pkg)) k)) (p/packages))]
        (throw (ex-info (str "Breaking contract change(s) detected for " (:name pkg)
                             " (" (count (:breaking st)) " breaking). "
                             "Pass :allow-breaking-contracts? true or update snapshot with "
                             "(gcp.build.contracts/write-contracts-snapshot! " (pr-str (or pkg-key (:name pkg))) ").")
                        (assoc st :package (:name pkg) :reason :breaking-contracts)))))
    st))

(defn- sanitize-kondo-form
  [x]
  (cond
    (keyword? x) x
    (symbol? x)  x
    (string? x)  x
    (number? x)  x
    (boolean? x) x
    (nil? x)     nil
    (map? x)     (into (sorted-map)
                       (keep (fn [[k v]]
                               (when (and (or (keyword? k) (string? k) (symbol? k))
                                          (not (fn? v)))
                                 [k (sanitize-kondo-form v)])))
                       x)
    (vector? x)  (mapv sanitize-kondo-form x)
    (set? x)     (into #{} (map sanitize-kondo-form) x)
    (seq? x)     (map sanitize-kondo-form x)
    :else        nil))

(defn- kondo-type-for-schema
  [schema]
  (cond
    (= :string schema)      :string
    (= :non-empty-string schema) :string
    (= :int schema)         :int
    (= :i32 schema)         :int
    (= :i64 schema)         :int
    (= :pi32 schema)        :int
    (= :pi64 schema)        :int
    (= :double schema)      :double
    (= :float schema)       :double
    (= :f32 schema)         :double
    (= :f64 schema)         :double
    (= :boolean schema)     :boolean
    (= :keyword schema)     :keyword
    (= :symbol schema)      :symbol
    (= :nil schema)         :nil
    (= :map schema)         :map
    (= :vector schema)      :vector
    (= :set schema)         :set
    (= :sequential schema)  :seqable
    (= :any schema)         :any
    (vector? schema)
    (case (first schema)
      :map        :map
      :map-of     :map
      :vector     :vector
      :set        :set
      :sequential :seqable
      :maybe      [:nilable (kondo-type-for-schema (second schema))]
      :or         :any
      :and        (kondo-type-for-schema (second schema))
      :string     :string
      :int        :int
      :any)
    (keyword? schema)
    (if-let [resolved (g/get-schema schema)]
      (if (vector? resolved)
        (kondo-type-for-schema (first resolved))
        :any)
      :any)
    :else :any))

(defn- fn-schema->kondo-arities
  [fn-schema]
  (when (and (vector? fn-schema) (= :function (first fn-schema)))
    (into (sorted-map)
          (for [clause (rest fn-schema)
                :when (and (vector? clause) (= :=> (first clause)))
                :let [in-cat (second clause)
                      out-s  (nth clause 2 :any)
                      args   (if (and (vector? in-cat) (= :cat (first in-cat)))
                               (mapv kondo-type-for-schema (rest in-cat))
                               [])]]
            [(count args) {:args args :ret (kondo-type-for-schema out-s)}]))))

(defn emit-clj-kondo-export!
  "Emits packages/<pkg>/resources/clj-kondo.exports/com.github.pkpkpk/<pkg-name>/config.edn
   from live defdwim and :gcp/contract metadata."
  [pkg-or-key]
  (let [pkg      (if (map? pkg-or-key) pkg-or-key (p/as-pkg pkg-or-key))
        pkg-name (name (:name pkg))
        lib-name (some-> (:lib pkg) name)
        snap     (snapshot-contracts pkg)
        ns-map   (reduce-kv
                   (fn [acc facade-sym contract-map]
                     (let [fns (dwim/command->fn-schema (assoc contract-map :facade facade-sym))
                           ars (fn-schema->kondo-arities fns)]
                       (if (seq ars)
                         (assoc-in acc [(symbol (namespace facade-sym))
                                        (symbol (name facade-sym))]
                                   {:arities ars})
                         acc)))
                   (sorted-map)
                   snap)
        config   (sanitize-kondo-form
                   {:linters {:type-mismatch {:namespaces ns-map}}})
        ^File f  (io/file (:package-root pkg)
                          "resources" "clj-kondo.exports"
                          "com.github.pkpkpk" (or lib-name pkg-name)
                          "config.edn")]
    (io/make-parents f)
    (with-open [w (io/writer f)]
      (binding [*print-namespace-maps* false]
        (pprint/pprint config w)))
    {:package    (:name pkg)
     :file       (.getPath f)
     :ops-count  (count snap)}))
