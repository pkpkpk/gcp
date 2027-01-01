(ns gcp.global
  (:refer-clojure :exclude [merge type])
  (:require
    [clojure.string :as string]
    [gcp.global.manifest :as manifest]
    [malli.core :as m]
    [malli.error :as me]
    [malli.registry :as mr]
    [malli.util :as mu])
  (:import
    (clojure.lang ExceptionInfo IBlockingDeref IDeref IKVReduce IPending)
    (java.lang AutoCloseable)
    (java.lang.ref SoftReference)
    (java.lang.reflect Field InvocationTargetException Method Modifier)
    (java.net URLEncoder)
    (java.time LocalTime LocalDate LocalDateTime OffsetDateTime Duration)
    (java.util Map Map$Entry)
    (java.util.concurrent Future TimeUnit TimeoutException)
    (org.threeten.extra PeriodDuration)))

(defonce *classes (atom {}))

(defn- parse-class-symbol [class-symbol]
  (if (simple-symbol? class-symbol)
    [class-symbol nil]
    (let [nest (name class-symbol)]
      (assert (and (= 1 (count nest))
                   (some? (re-find #"\d" nest))) "qualified symbols representing arrays must have singular digit name")
      [(symbol (namespace class-symbol)) (Integer/parseInt nest)])))

(defmacro instance-schema
  "Given fully qualified class symbol, create a instance predicate schema.
   This will register the class into the global sci environment"
  ([class-symbol]
   `(instance-schema nil ~class-symbol))
  ([properties class-symbol]
   (assert (symbol? class-symbol))
   (when properties (assert (map? properties)))
   (let [[scalar-sym array-nest] (parse-class-symbol class-symbol)
         scalar-class (eval `(import ~scalar-sym))
         array-class  (when array-nest
                        (loop [i     array-nest
                               ^Class class scalar-class]
                          (if (zero? i)
                            class
                            (recur (dec i) (.arrayType class)))))
         props (clojure.core/merge
                 {:error/message (str "not an instance of " class-symbol)
                  :gcp/outer-type :scalar}
                 properties)]
     `(do
        (swap! *classes assoc '~scalar-sym ~scalar-sym)
        ~@(when array-class
            `((swap! *classes assoc '~class-symbol (Class/forName ~(.getName ^Class array-class)))))
        [:fn ~props (quote (~'fn [~'v] (~'instance? ~class-symbol ~'v)))]))))

(import '(java.util.concurrent CompletableFuture)
        '(java.util.function Function))

(def return-contract-schema
  "Closed, EDN-safe Malli meta-schema for canonical defdwim / :gcp/contract :returns maps."
  [:or
   [:map {:closed true}
    [:schema :any]
    [:nullable? {:optional true} :boolean]
    [:doc {:optional true} :string]]
   [:map {:closed true}
    [:collection [:enum :lazy-seq :vector :set :sequential]]
    [:schema :any]
    [:nullable? {:optional true} :boolean]
    [:doc {:optional true} :string]]
   [:map {:closed true}
    [:future [:= :operation-future]]
    [:schema :any]
    [:metadata {:optional true} :any]
    [:doc {:optional true} :string]]
   [:map {:closed true}
    [:future [:= :completable-future]]
    [:schema :any]
    [:doc {:optional true} :string]]
   [:map {:closed true}
    [:handle [:= true]]
    [:class {:optional true} 'symbol?]
    [:nullable? {:optional true} :boolean]
    [:doc {:optional true} :string]]])

(def built-in-schemas
  {:non-empty-string [:string {:min 1 :doc "Non-empty string."}]
   :gcp.global/ReturnContract return-contract-schema
   :bigint           (instance-schema java.math.BigInteger)
   :bigdec         'decimal?
   :regexp         (instance-schema java.util.regex.Pattern)
   :inst           'inst?
   :i32            [:int {:min -2147483648 :max 2147483647}]
   :pi32           [:int {:min 0 :max 2147483647}]
   :i64            :int
   :pi64           [:int {:min 0}]
   :f32            [:or (instance-schema java.lang.Float) [:double {:min -3.4028235E38 :max 3.4028235E38}]]
   :f64            'float?
   :byte           (instance-schema java.lang.Byte)
   :char           'char?
   :Timestamp      'inst?
   :Time           (instance-schema java.time.LocalTime)
   :Date           (instance-schema java.time.LocalDate)
   :DateTime       (instance-schema java.time.LocalDateTime)
   :OffsetDateTime (instance-schema java.time.OffsetDateTime)
   :Duration       (instance-schema java.time.Duration)
   :PeriodDuration (instance-schema org.threeten.extra.PeriodDuration)})

(defn float-range
  "Returns an EDN-safe Malli schema for :f32 or :f64 constrained to the given bounds."
  [{:keys [base min max min-exclusive? max-exclusive?] :or {base :f32}}]
  (let [cast-fn (if (= base :f32) float double)
        lo      (when (some? min) (double (cast-fn min)))
        hi      (when (some? max) (double (cast-fn max)))
        msg     (str (name base) " must satisfy"
                     (when (some? min) (str (if min-exclusive? " > " " >= ") min))
                     (when (and (some? min) (some? max)) " and")
                     (when (some? max) (str (if max-exclusive? " < " " <= ") max)))
        checks  (cond-> []
                  (some? lo) (conj (list (if min-exclusive? '> '>=) 'dv lo))
                  (some? hi) (conj (list (if max-exclusive? '< '<=) 'dv hi)))
        pred    (list 'fn '[v]
                      (list 'let ['dv (list 'double 'v)]
                            (if (= 1 (count checks))
                              (first checks)
                              (cons 'and checks))))]
    [:and
     base
     [:fn (cond-> {:error/message msg
                   :gcp/base      base}
            (some? lo) (assoc :gcp/min lo)
            (some? hi) (assoc :gcp/max hi)
            min-exclusive? (assoc :gcp/min-exclusive? true)
            max-exclusive? (assoc :gcp/max-exclusive? true))
      pred]]))

(defn duration-range
  "Returns an EDN-safe Malli schema for :Duration constrained by millisecond bounds."
  [{:keys [min-ms max-ms]}]
  (let [lo   (or min-ms 0)
        hi   (or max-ms Long/MAX_VALUE)
        msg  (str "Duration must be between " lo "ms and " hi "ms")
        pred (list 'fn '[d] (list '<= lo (list '.toMillis 'd) hi))]
    [:and
     :Duration
     [:fn {:error/message msg
           :gcp/min-ms    lo
           :gcp/max-ms    hi}
      pred]]))

(defn resolve-strict-mode-env
  "Resolves the default strict mode from -Dgcp.strict.mode or GCP_STRICT_MODE.
   Defaults to :off (no-op for users); library_version is wired via gcp.global.manifest/library-version.
   Set GCP_STRICT_MODE=warn or GCP_STRICT_MODE=throw to enable."
  []
  (let [raw (some-> (or (System/getProperty "gcp.strict.mode")
                        (System/getenv "GCP_STRICT_MODE"))
                    string/trim
                    string/lower-case)]
    (case raw
      ("throw" "strict" "true") :throw
      "warn" :warn
      ("off" "false" "none" nil "") :off
      :off)))

(defonce ^:dynamic *strict-mode* (resolve-strict-mode-env))

(defn resolve-verify-schemas-env
  "Resolves whether include-registry! should run EDN roundtrip verification on load
   from -Dgcp.verify.schemas or GCP_VERIFY_SCHEMAS. Defaults to false (dev/verify-time only)."
  []
  (let [raw (some-> (or (System/getProperty "gcp.verify.schemas")
                        (System/getenv "GCP_VERIFY_SCHEMAS"))
                    string/trim
                    string/lower-case)]
    (contains? #{"true" "1" "yes" "on"} raw)))

(defonce ^:dynamic *verify-schemas* (resolve-verify-schemas-env))
(defonce ^:dynamic *dbg* false)
(defonce ^:dynamic *registry* (mr/composite-registry
                                built-in-schemas
                                (m/default-schemas)
                                (mu/schemas)))

;; Monotonic counter bumped on every include-registry! so *validator-cache*
;; stays sound even if *registry* is ever switched to a mutable/atom-backed impl.
(defonce ^:private *registry-version (atom 0))

;; Intentionally omits :namespaces — a 1,377-file audit across all packages
;; confirmed SCI's built-in clojure.core covers every :fn schema, avoiding
;; sci/copy-ns bytecode bloat (688 vars) in gcp.global's <clinit>.
(defn mopts
  ([] (mopts *registry*))
  ([registry]
   {:registry            registry
    :gcp.global/registry registry
    ::m/sci-options      {:classes @*classes}}))

(defn get-all-schemas [] (mr/schemas *registry*))

(defn get-schema
  ([key] (get-schema key *registry*))
  ([key registry]
   (let [reg-map (if (map? registry) registry (mr/schemas registry))
         key     (or (and (keyword? key) key)
                     (-> key meta :gcp/key)
                     (-> key :gcp/key)
                     (throw (Exception. (str "invalid schema key: " (pr-str key)))))]
     (get reg-map key))))

(defn assoc-map-schema
  "Pure-EDN equivalent of `(m/form (gu/assoc schema k v ...))` for `:map` schemas.
   Resolves keyword registry references via `get-schema` without compiling Malli
   schemas or loading `sci.core`. Preserves map-level properties, entry ordering,
   and existing entry properties (e.g. `:getter-doc`, `:setter-doc`)."
  [schema-or-key & kvs]
  (assert (and (seq kvs) (even? (count kvs)))
          "assoc-map-schema requires one or more key/schema pairs")
  (let [base (if (keyword? schema-or-key)
               (or (get-schema schema-or-key)
                   (throw (ex-info (str "Schema not found in registry: " schema-or-key)
                                   {:schema schema-or-key})))
               schema-or-key)]
    (when-not (and (vector? base) (= :map (first base)))
      (throw (ex-info (str "assoc-map-schema requires a :map schema vector, got: " (pr-str (first base)))
                      {:schema-or-key schema-or-key :base base})))
    (let [has-props? (map? (second base))
          header     (if has-props? [(first base) (second base)] [(first base)])
          entries    (vec (subvec base (if has-props? 2 1)))
          updated    (reduce
                       (fn [es [k new-schema]]
                         (let [idx (loop [i 0]
                                     (cond
                                       (>= i (count es)) nil
                                       (= k (first (nth es i))) i
                                       :else (recur (inc i))))]
                           (if (some? idx)
                             (let [entry (nth es idx)]
                               (assoc es idx (if (= 3 (count entry))
                                               [k (second entry) new-schema]
                                               [k new-schema])))
                             (conj es [k new-schema]))))
                       entries
                       (partition 2 kvs))]
      (into header updated))))

(defn- schema-key?
  "Returns true if k is a keyword shaped like :gcp.vertexai.v1.api/Schema.
   Rejects pseudo-qualifiers that don't have a namespace."
  [k]
  (and (keyword? k)
       (some? (namespace k))
       (some? (name k))
       (string/includes? (namespace k) ".")))

(defn- assert-schema-key!
  "Throws a helpful error when a schema registry key is not a qualified keyword.
   This catches dotted keys like :gcp.vertexai.v1.api.Schema early."
  [k]
  (when (keyword? k)
    (when-not (schema-key? k)
      (throw (ex-info (str "invalid schema registry key " k
                           " (expected qualified keyword like :gcp.vertexai.v1.api/Schema; "
                           "Clojure keyword namespaces use '/', not '.')")
                      {:key          k
                       :expected     :qualified-keyword
                       :example      :gcp.vertexai.v1.api/Schema
                       :hint         "rename the key and update [:ref ...] sites accordingly"}))))
  k)

(defn- assert-registry-keys!
  "Validates registry keys before attempting Malli EDN roundtrip/compile.
   Strings are allowed (Malli refs can be strings), but keyword keys must be qualified."
  [registry registry-name]
  (let [bad (not-empty
              (reduce (fn [acc [k _v]]
                        (try
                          (cond
                            (keyword? k) (do (assert-schema-key! k) acc)
                            (string? k)  acc
                            :else        (conj acc k))
                          (catch ExceptionInfo ei
                            (conj acc {:key k :error (ex-data ei)}))))
                      [] registry))]
    (when bad
      (throw (ex-info (str "invalid schema registry keys in " registry-name)
                      {:bad bad
                       :registry-name registry-name})))))

(defn- schemas-equivalent? [form1 form2]
  (loop [stack [[form1 form2]]]
    (if-let [[a b] (peek stack)]
      (cond
        (and (instance? java.util.regex.Pattern a)
             (instance? java.util.regex.Pattern b))
        (if (= (str a) (str b))
          (recur (pop stack))
          false)

        (and (sequential? a) (sequential? b))
        (if (= (count a) (count b))
          (recur (into (pop stack) (map vector a b)))
          false)

        (and (map? a) (map? b))
        (if (= (count a) (count b))
          (recur (into (pop stack)
                       (map (fn [[k v]] [v (get b k)]) a)))
          false)

        :else
        (and (= a b) (recur (pop stack))))
      true)))

(defn- written-res [schema opts]
  (try
    (let [write-string (requiring-resolve 'malli.edn/write-string)]
      [nil (write-string schema opts)])
    (catch Exception err
      [err])))

(defn- read-res [written opts]
  (try
    (let [read-string (requiring-resolve 'malli.edn/read-string)]
      [nil (read-string written opts)])
    (catch Exception e
      [e])))

(defn- safety-check-schema [schema opts]
  (let [[err written :as res] (written-res schema opts)]
    (if err
      res
      (let [[err recovered :as res] (read-res written opts)]
        (if err
          res
          (if (schemas-equivalent? (m/form (m/schema schema opts)) (m/form (m/schema recovered opts)))
            [nil true]
            [nil false]))))))

(defn- ref-schema? [schema]
  (or (keyword? schema)
      (and (vector? schema)
           (= :or (first schema))
           (every? keyword? (rest schema)))))

(defn properties [schema-or-key]
  (if (keyword? schema-or-key)
    (some-> (get-schema schema-or-key) (m/properties (mopts)))
    (m/properties schema-or-key (mopts))))

(defn ensure-gcp-key [[key schema :as entry]]
  (if (or (keyword? schema)
          (and (vector? schema)
               (= :ref (first schema))))
    entry
    (let [props (when-let [p (second schema)]
                  (when (map? p)
                    p))]
      (if (contains? props :gcp/key)
        entry
        (let [props' (assoc props :gcp/key key)]
          (if (nil? props)
            [key (into [(first schema) props'] (rest schema))]
            [key (assoc-in schema [1] props')]))))))

(defn- verify-entries!
  [entries opts keyable]
  (when-let [bad-pairs (not-empty
                         (reduce
                           (fn [acc [k schema]]
                             (if (ref-schema? schema)
                               acc
                               (let [[err same?] (safety-check-schema schema opts)]
                                 (if (or err (false? same?))
                                   (assoc acc k {:schema schema :err err :same? same?})
                                   acc))))
                           (sorted-map)
                           (into (sorted-map) entries)))]
    (throw (ex-info (str "edn-unsafe schema entries in " keyable)
                    {:unsafe        bad-pairs
                     :registry-name keyable})))
  {:verified (count entries)
   :registry-name keyable})

(defn verify-registry!
  "Validates that schema entries are EDN-roundtrip-safe via Malli EDN + double-compile.
   - 0-arity: verifies all gcp.* entries currently in *registry*.
   - 1-arity: accepts either a schema map or a package/namespace prefix (string, symbol, keyword).
   - 2-arity: verifies a candidate registry map against (*registry* merged with registry)."
  ([]
   (let [entries (into {}
                       (filter (fn [[k _]]
                                 (and (keyword? k)
                                      (some-> (namespace k) (string/starts-with? "gcp.")))))
                       (mr/schemas *registry*))]
     (verify-entries! entries (mopts *registry*) "*registry*")))
  ([target]
   (cond
     (map? target)
     (verify-registry! "<anonymous>" target)

     (or (string? target) (symbol? target) (keyword? target))
     (let [prefix (if (keyword? target)
                    (if-let [ns-part (namespace target)]
                      (str ns-part "." (name target))
                      (name target))
                    (str target))
           prefix-dot (str prefix ".")
           entries (into {}
                         (filter (fn [[k _]]
                                   (and (keyword? k)
                                        (when-let [kns (namespace k)]
                                          (or (= kns prefix)
                                              (string/starts-with? kns prefix-dot))))))
                         (mr/schemas *registry*))]
       (verify-entries! entries (mopts *registry*) prefix))

     :else
     (throw (ex-info (str "invalid verify-registry! target: " (pr-str target))
                     {:target target}))))
  ([keyable registry]
   (assert-registry-keys! registry keyable)
   (let [candidate     (into (mr/schemas *registry*) (map ensure-gcp-key) registry)
         candidate-reg (mr/simple-registry candidate)]
     (verify-entries! registry (mopts candidate-reg) keyable))))

(defn include-registry!
  [keyable registry]
  (assert-registry-keys! registry keyable)
  (when *verify-schemas*
    (verify-registry! keyable registry))
  (let [entries (into {} (map ensure-gcp-key) registry)
        updated (alter-var-root #'*registry*
                                (fn [extant]
                                  (mr/simple-registry (into (mr/schemas extant) entries))))]
    (swap! *registry-version inc)
    (when (or *dbg* (System/getenv "GCP_DEBUG"))
      (println "successfully merged registry " keyable))
    updated))

(defn register-schema!
  [key schema]
  (assert-schema-key! key)
  (include-registry! (name key) {key schema}))

(defn valid? [?schema value]
  (try
    (m/validate ?schema value (mopts))
    (catch ExceptionInfo ei
      (if (and (keyword? ?schema)
               (= ":malli.core/invalid-schema" (ex-message ei))
               (nil? (get-schema ?schema)))
        (throw (ex-info (str "missing schema for " ?schema " in registry") {:schema ?schema :value value}))
        (throw ei)))))

(defn explain [?schema value]
  (try
    (m/explain ?schema value (mopts))
    (catch ExceptionInfo ei
      (if (and (keyword? ?schema)
               (= ":malli.core/invalid-schema" (ex-message ei))
               (nil? (get-schema ?schema)))
        (throw (ex-info (str "missing schema for " ?schema " in registry") {:schema ?schema :value value}))
        (if-let [bad-schema (get-in (ex-data ei) [:data :schema])]
          (if (and (keyword? bad-schema)
                   (nil? (get-schema bad-schema)))
            (throw (ex-info (str "missing nested schema " bad-schema)
                            {:schema ?schema
                             :data   (ex-data ei)
                             :value  value}))
            (throw (ex-info (str "bad schema: " bad-schema) {:schema ?schema
                                                             :data   (ex-data ei)
                                                             :value  value})))
          (throw ei))))))

(defn humanize [explanation]
  (me/humanize explanation))

(defn human-ex-info
  ([schema value]
   (human-ex-info schema (explain schema value) value))
  ([schema explanation value]
   (let [human (humanize explanation)
         human-str (pr-str human)
         human-str (if (< (count human-str) 60)
                     human-str
                     (str (subs human-str 0 60) "..."))
         props (properties schema)
         msg   (if-let [clazz (:class props)]
                 (str "schema for class " clazz " failed: " human-str)
                 (str "schema failed: " human-str))]
     (ex-info msg {:explain explanation
                   :human   human
                   :props   props
                   :value   value}))))

(defn coerce
  ([schema value]
   (if-let [explanation (explain schema value)]
     (throw (human-ex-info schema explanation value))
     value))
  ([?schema value xf]
   (m/coerce ?schema value xf (mopts)))
  ;;TODO we are missing arities
  ;([?schema value transformer options] (coerce ?schema value transformer nil nil options))
  ;([?schema value transformer respond raise] (coerce ?schema value transformer respond raise nil))
  ;([?schema value transformer respond raise options] ((coercer ?schema transformer respond raise options) value))
  )

(defn effective-strict-mode
  "Normalizes *strict-mode* (keyword, legacy boolean, or per-direction map) for a conversion direction."
  [mode direction]
  (let [resolved (cond
                   (map? mode) (or (when direction (get mode direction))
                                   (get mode :default)
                                   :warn)
                   :else mode)]
    (cond
      (true? resolved) :throw
      (or (false? resolved) (nil? resolved)) :off
      (contains? #{:warn :throw :off} resolved) resolved
      :else :warn)))

;; SoftReference values avoid pinning reclaimed lazy schema packs (Track 4).
;; Invalidated on both registry identity (for `binding [*registry* ...]`) and
;; @*registry-version (for `include-registry!` / future mutable registries).
(defonce ^:private *validator-cache
  (atom {:registry nil :version nil :validators {}}))

(defn- cached-validator
  [schema]
  (let [reg     *registry*
        reg-ver @*registry-version
        cache   @*validator-cache
        hit     (when (and (identical? (:registry cache) reg)
                           (= (:version cache) reg-ver))
                  (when-let [^SoftReference ref (get-in cache [:validators schema])]
                    (.get ref)))]
    (if (some? hit)
      hit
      (let [v   (m/validator schema (mopts))
            ref (SoftReference. v)]
        (swap! *validator-cache
               (fn [c]
                 (let [base (if (and (identical? (:registry c) reg)
                                     (= (:version c) reg-ver))
                              (:validators c)
                              {})]
                   {:registry   reg
                    :version    reg-ver
                    :validators (if (< (count base) 4096)
                                  (assoc base schema ref)
                                  {schema ref})})))
        v))))

(def schema-mismatch-issue-url-base
  "https://github.com/pkpkpk/gcp/issues/new?template=schema-mismatch.yml")

(defonce ^:private *strict-warnings-seen (atom #{}))

(defn reset-strict-warnings!
  "Clears the deduplicated schema-mismatch warning cache."
  []
  (reset! *strict-warnings-seen #{}))

(defn- bounded-url-param
  [s max-len]
  (if (<= (count s) max-len)
    s
    (str (subs s 0 (max 0 (- max-len 3))) "...")))

(defn build-schema-mismatch-issue-url
  "Builds a GitHub schema-mismatch issue URL containing only schema metadata and anonymized strings."
  [{:keys [schema direction library-version error-summary anonymized-edn equivalence-verified?]}]
  (let [encode #(URLEncoder/encode (str %) "UTF-8")
        dir-s  (if direction (name direction) "unknown")
        ver    (or library-version (manifest/library-version schema))
        params {"title"                (str "[Schema Mismatch] " schema " (" dir-s ")")
                "schema_key"           (pr-str schema)
                "direction"            dir-s
                "library_version"      ver
                "java_version"         (System/getProperty "java.version")
                "clojure_version"      (clojure-version)
                "equivalence_verified" (str (boolean equivalence-verified?))
                "error_summary"        (bounded-url-param (str error-summary) 500)
                "anonymized_value"     (bounded-url-param (str anonymized-edn) 1200)}]
    (str schema-mismatch-issue-url-base
         "&"
         (string/join
           "&"
           (map (fn [[k v]] (str (encode k) "=" (encode v))) params)))))

(defn default-strict-warning-handler
  "Default non-fatal strict-mode warning reporter; prints an anonymized report and issue URL to *err*."
  [{:keys [schema direction error-summary anonymized-edn equivalence-verified? issue-url]}]
  (binding [*out* *err*]
    (println
      (str "WARN gcp.global: schema validation mismatch on " (pr-str schema)
           " (" (if direction (name direction) "unknown") ")\n"
           "  anonymized summary: " error-summary "\n"
           "  anonymized value:   " anonymized-edn
           (when equivalence-verified? " [equivalence verified]")
           "\n"
           "  report schema drift: " issue-url))))

(def ^:dynamic *strict-warning-handler* default-strict-warning-handler)

(defn- valid-fast?
  [schema-or-spec value]
  (if (keyword? schema-or-spec)
    (if (some? (get-schema schema-or-spec))
      ((cached-validator schema-or-spec) value)
      (throw (ex-info (str "missing schema for " schema-or-spec " in registry")
                      {:schema schema-or-spec :value value})))
    ((cached-validator schema-or-spec) value)))

(defn strict-check!
  "Runtime enforcement for gcp.global/strict!:
   - :off / false -> returns true without validating
   - :throw / true -> validates and throws ExceptionInfo on failure, returns true on pass
   - :warn -> validates with cached validator, emits a deduplicated anonymized warning + issue URL on failure, returns true.
   Note: returns true on pass/:warn/:off so :post assertions succeed even when a function legitimately returns nil/false."
  [schema-or-spec value direction]
  (let [mode (effective-strict-mode *strict-mode* direction)]
    (cond
      (= :off mode)
      true

      ;; Generated to-edn functions return nil when input arg is nil via `(when arg ...)`.
      (and (= :to-edn direction) (nil? value))
      true

      :else
      (if (valid-fast? schema-or-spec value)
        true
        (case mode
          :throw
          (throw (human-ex-info schema-or-spec (explain schema-or-spec value) value))

          :warn
          (do
            (try
              (when-let [explanation (explain schema-or-spec value)]
                (let [fingerprint [schema-or-spec
                                   direction
                                   (mapv (juxt :in :type) (:errors explanation))]
                      [old _]     (swap-vals! *strict-warnings-seen
                                              (fn [s]
                                                (if (or (contains? s fingerprint)
                                                        (>= (count s) 500))
                                                  s
                                                  (conj s fingerprint))))]
                  (when (and (not (contains? old fingerprint))
                             (< (count old) 500))
                    (let [anonymize-fn   (requiring-resolve 'gcp.global.anonymize/anonymize-for-report)
                          anon-report    (anonymize-fn schema-or-spec value explanation {:mopts (mopts)})
                          anon-exp       (:anon-explanation anon-report)
                          error-summary  (if anon-exp
                                           (pr-str (humanize anon-exp))
                                           "schema mismatch (unable to re-explain anonymized value)")
                          report         (cond-> {:schema                schema-or-spec
                                                  :error-summary         error-summary
                                                  :anonymized-value      (:anonymized-value anon-report)
                                                  :anonymized-edn        (:anonymized-edn anon-report)
                                                  :equivalence-verified? (:equivalence-verified? anon-report)}
                                                 (some? direction) (assoc :direction direction)
                                                 (seq (:java-instance-paths anon-report))
                                                 (assoc :java-instance-paths (:java-instance-paths anon-report)))
                          issue-url      (build-schema-mismatch-issue-url report)]
                      (*strict-warning-handler* (assoc report :issue-url issue-url))))))
              (catch Throwable _ nil))
            true)

          true)))))

(defmacro strict!
  ([schema-or-spec value]
   `(if (or (false? *strict-mode*) (= :off *strict-mode*))
      true
      (strict-check! ~schema-or-spec ~value nil)))
  ([schema-or-spec value direction]
   `(if (or (false? *strict-mode*) (= :off *strict-mode*))
      true
      (strict-check! ~schema-or-spec ~value ~direction))))

(defn schema
  ([?schema]
   (schema ?schema nil))
  ([?schema opts]
   (if-let [?schema (and (keyword? ?schema) (get-schema ?schema))]
     (m/schema ?schema (mopts))
     (m/schema ?schema (clojure.core/merge (mopts) opts)))))

(defn form [schema]
  (m/form schema (mopts)))

(defn type [schema]
  (m/type schema (mopts)))

(defn merge
  [schema1 schema2]
  (mu/merge schema1 schema2 (mopts)))

(defn children [schema]
  (m/children schema (mopts)))

#!----------------------------------------------------------------------------------------------------------------------
#! adaptation of malli.error/with-error-messages (because it does not accept custom registry internally)

(defn type-properties
  ([schema]
   (type-properties schema nil))
  ([schema opts]
   (m/type-properties schema (clojure.core/merge (mopts) opts))))

(defn eval-form
  ([form]
   (eval-form form nil))
  ([form opts]
   (m/eval form (clojure.core/merge (mopts) opts))))

(defn- maybe-localized [x locale]
  (if (map? x) (get x locale) x))

(defn- pred-min-max-error-fn [pred message]
  (fn [{:keys [schema value negated]} _]
    (let [{:keys [min max]} (properties schema)]
      (cond
        (not (pred value)) message
        (and min (= min max)) (str "should be " min)
        (and min ((if negated >= <) value min)) (str "should be at least " min)
        max (str "should be at most " max)
        negated message))))

(def ^:private default-error-definitions
  (clojure.core/merge
    ;; Retain Malli's static messages, but not its callbacks: those callbacks
    ;; use m/properties, m/type, and other operations outside our wrappers.
    (into {}
          (remove (fn [[_ definition]]
                    (contains? definition :error/fn)))
          me/default-errors)

    {:malli.core/limits
     {:error/fn
      {:en (fn [{:keys [schema value]} _]
             (let [{:keys [min max]} (properties schema)
                   size (count value)]
               (cond
                 (and min (= min max)) (str "should have " min " elements")
                 (and min (< size min)) (str "should have at least " min " elements")
                 max (str "should have at most " max " elements"))))}}

     :malli.core/tuple-size
     {:error/fn
      {:en (fn [{:keys [schema value]} _]
             (str "invalid tuple size " (count value)
                  ", expected " (count (children schema))))}}

     :string
     {:error/fn
      {:en (fn [{:keys [schema value negated]} _]
             (let [{:keys [min max]} (properties schema)]
               (cond
                 (not (string? value)) "should be a string"
                 (and min (= min max))
                 (str "should be " min " character" (when (not= 1 min) "s"))
                 (and min ((if negated >= <) (count value) min))
                 (str "should be at least " min " character" (when (not= 1 min) "s"))
                 max
                 (str "should be at most " max " character" (when (not= 1 max) "s"))
                 negated "should be a string")))}}

     :int
     {:error/fn {:en (pred-min-max-error-fn int? "should be an integer")}}

     :double
     {:error/fn {:en (pred-min-max-error-fn double? "should be a double")}}

     :float
     {:error/fn {:en (pred-min-max-error-fn float? "should be a float")}}

     :enum
     {:error/fn
      {:en (fn [{:keys [schema]} _]
             (let [values (children schema)]
               (str "should be "
                    (if (= 1 (clojure.core/count values))
                      (pr-str (first values))
                      (str "either "
                           (->> values butlast (map pr-str) (clojure.string/join ", "))
                           " or "
                           (pr-str (last values)))))))}}}))

(defn- message-from-properties [error props locale options]
  (when props
    (or
      (when-let [error-fn (maybe-localized (:error/fn props) locale)]
        ((eval-form error-fn options) error options))
      (maybe-localized (:error/message props) locale))))

(defn error-message
  ([error]
   (error-message error nil))
  ([{:keys [schema] :as error}
    {:keys [errors unknown locale default-locale]
     :or {errors default-error-definitions
          unknown true
          default-locale :en}
     :as options}]
   (let [options     (clojure.core/merge (mopts) options)
         props       (properties schema)
         type-props  (type-properties schema)
         error-type  (:type error)
         schema-type (type schema)]
     (or
       (message-from-properties error props locale options)
       (message-from-properties error type-props locale options)
       (message-from-properties error (errors error-type) locale options)
       (message-from-properties error (errors schema-type) locale options)
       (message-from-properties error props default-locale options)
       (message-from-properties error type-props default-locale options)
       (message-from-properties error (errors error-type) default-locale options)
       (message-from-properties error (errors schema-type) default-locale options)
       (and unknown
            (message-from-properties error (errors :malli.error/unknown) locale options))
       (and unknown
            (message-from-properties error (errors :malli.error/unknown) default-locale options))))))

(defn with-error-message
  ([error]
   (with-error-message error nil))
  ([error options]
   (assoc error :message (error-message error options))))

(defn with-error-messages
  ([explanation]
   (with-error-messages explanation nil))
  ([explanation {wrap-error :wrap :or {wrap-error identity} :as options}]
   (when explanation
     (update explanation :errors
             (fn [errors]
               (doall (map #(wrap-error (with-error-message % options)) errors)))))))

#!----------------------------------------------------------------------------------------------------------------------

(defn to-vec [v]
  (cond
    (nil? v) []
    (sequential? v) (vec v)
    :else [v]))

(defn stringify-keys
  "Returns a persistent map with string keys (via `name` for non-string keys).
   Optional `vf` transforms each value. Handles Clojure persistent maps (`IKVReduce`),
   Java `java.util.Map` instances, `nil` (returns `{}`), and seqs of `[k v]` pairs
   without allocating intermediate lazy seqs or pair vectors."
  ([m]
   (cond
     (nil? m) {}
     (and (map? m) (instance? IKVReduce m))
     (persistent!
       (reduce-kv (fn [acc k v]
                    (assoc! acc (if (string? k) k (name k)) v))
                  (transient {})
                  m))
     (instance? Map m)
     (let [it (.iterator (.entrySet ^Map m))]
       (loop [acc (transient {})]
         (if (.hasNext it)
           (let [^Map$Entry e (.next it)
                 k (.getKey e)]
             (recur (assoc! acc (if (string? k) k (name k)) (.getValue e))))
           (persistent! acc))))
     :else
     (persistent!
       (reduce (fn [acc [k v]]
                 (assoc! acc (if (string? k) k (name k)) v))
               (transient {})
               m))))
  ([m vf]
   (cond
     (nil? m) {}
     (and (map? m) (instance? IKVReduce m))
     (persistent!
       (reduce-kv (fn [acc k v]
                    (assoc! acc (if (string? k) k (name k)) (vf v)))
                  (transient {})
                  m))
     (instance? Map m)
     (let [it (.iterator (.entrySet ^Map m))]
       (loop [acc (transient {})]
         (if (.hasNext it)
           (let [^Map$Entry e (.next it)
                 k (.getKey e)]
             (recur (assoc! acc (if (string? k) k (name k)) (vf (.getValue e)))))
           (persistent! acc))))
     :else
     (persistent!
       (reduce (fn [acc [k v]]
                 (assoc! acc (if (string? k) k (name k)) (vf v)))
               (transient {})
               m)))))

(defn keywordize-keys
  "Returns a persistent map with keyword keys (via `keyword` for non-keyword keys).
   Optional `vf` transforms each value. Handles Clojure persistent maps (`IKVReduce`),
   Java `java.util.Map` instances, `nil` (returns `{}`), and seqs of `[k v]` pairs
   without allocating intermediate lazy seqs or pair vectors."
  ([m]
   (cond
     (nil? m) {}
     (and (map? m) (instance? IKVReduce m))
     (persistent!
       (reduce-kv (fn [acc k v]
                    (assoc! acc (if (keyword? k) k (keyword k)) v))
                  (transient {})
                  m))
     (instance? Map m)
     (let [it (.iterator (.entrySet ^Map m))]
       (loop [acc (transient {})]
         (if (.hasNext it)
           (let [^Map$Entry e (.next it)
                 k (.getKey e)]
             (recur (assoc! acc (if (keyword? k) k (keyword k)) (.getValue e))))
           (persistent! acc))))
     :else
     (persistent!
       (reduce (fn [acc [k v]]
                 (assoc! acc (if (keyword? k) k (keyword k)) v))
               (transient {})
               m))))
  ([m vf]
   (cond
     (nil? m) {}
     (and (map? m) (instance? IKVReduce m))
     (persistent!
       (reduce-kv (fn [acc k v]
                    (assoc! acc (if (keyword? k) k (keyword k)) (vf v)))
                  (transient {})
                  m))
     (instance? Map m)
     (let [it (.iterator (.entrySet ^Map m))]
       (loop [acc (transient {})]
         (if (.hasNext it)
           (let [^Map$Entry e (.next it)
                 k (.getKey e)]
             (recur (assoc! acc (if (keyword? k) k (keyword k)) (vf (.getValue e)))))
           (persistent! acc))))
     :else
     (persistent!
       (reduce (fn [acc [k v]]
                 (assoc! acc (if (keyword? k) k (keyword k)) (vf v)))
               (transient {})
               m)))))

(defn get-private-field
  [obj field-name]
  (loop [clazz (class obj)]
    (if-not clazz
      (throw (NoSuchFieldException. (str "Field " field-name " not found in class hierarchy.")))
      (if-let [^Field f (try
                          (.getDeclaredField clazz field-name)
                          (catch NoSuchFieldException _ nil))]
        (do
          (.setAccessible f true)
          (.get f obj))
        (recur (.getSuperclass clazz))))))

(defn invoke-private-method
  "Invokes a no-arg private or package-private method on obj."
  [obj method-name]
  (loop [clazz (class obj)]
    (if-not clazz
      (throw (NoSuchMethodException. (str "Method " method-name " not found in class hierarchy.")))
      (if-let [^Method m (try
                           (.getDeclaredMethod clazz method-name (into-array Class []))
                           (catch NoSuchMethodException _ nil))]
        (do
          (.setAccessible m true)
          (.invoke m obj (object-array 0)))
        (recur (.getSuperclass clazz))))))

(defn runtime-stats []
  (let [runtime (Runtime/getRuntime)
        total (.totalMemory runtime)
        free (.freeMemory runtime)
        used (- total free)
        max (.maxMemory runtime)]
    {:memory {:total-bytes total
              :free-bytes free
              :used-bytes used
              :max-bytes max
              :used-mb (quot used 1048576)
              :total-mb (quot total 1048576)
              :max-mb (quot max 1048576)
              :used-percent (float (/ (* 100 used) total))}
      :schema-count (count (get-all-schemas))
      :class-count (count @*classes)}))

(defn- find-public-method
  ^Method [^Class clazz ^String method-name ^"[Ljava.lang.Class;" param-types]
  (let [public-method (fn [^Class c]
                        (when (and c (Modifier/isPublic (.getModifiers c)))
                          (try (.getMethod c method-name param-types)
                               (catch NoSuchMethodException _ nil))))]
    (or (public-method clazz)
        (loop [q (conj clojure.lang.PersistentQueue/EMPTY clazz)
               seen #{}]
          (when-let [^Class c (peek q)]
            (if (contains? seen c)
              (recur (pop q) seen)
              (or (public-method c)
                  (let [next-cs (cond-> (vec (.getInterfaces c))
                                  (.getSuperclass c) (conj (.getSuperclass c)))]
                    (recur (into (pop q) next-cs) (conj seen c)))))))
        (try (.getMethod clazz method-name param-types)
             (catch NoSuchMethodException _ nil)))))

(defn- find-public-noarg-method
  ^Method [^Class clazz ^String method-name]
  (find-public-method clazz method-name (into-array Class [])))

(defn- invoke-public-method
  [obj ^Method m ^"[Ljava.lang.Object;" args]
  (try
    (.invoke m obj args)
    (catch InvocationTargetException ite
      (throw (or (.getCause ite) ite)))))

(defn close!
  "Nil-safe, idempotent close helper for GAPIC clients and `AutoCloseable` resources.
   Supports optional `{:timeout-ms ms :force? true}` for GAX `BackgroundResource` clients
   (calls `shutdown` + `awaitTermination`, falling back to `shutdownNow` on timeout or
   interruption when `:force?` is truthy). Always returns `nil`."
  ([x]
   (close! x nil))
  ([x opts]
   (when (some? x)
     (let [^Class cls   (class x)
           no-args      (object-array 0)
           m-terminated (find-public-noarg-method cls "isTerminated")]
       (when-not (and m-terminated (true? (invoke-public-method x m-terminated no-args)))
         (let [timeout-ms (:timeout-ms opts)
               force?     (if (contains? opts :force?) (boolean (:force? opts)) true)]
           (if (some? timeout-ms)
             (let [m-shutdown (find-public-noarg-method cls "shutdown")
                   m-await    (find-public-method cls "awaitTermination"
                                                  (into-array Class [Long/TYPE TimeUnit]))]
               (if (and m-shutdown m-await)
                 (let [m-is-shutdown  (find-public-noarg-method cls "isShutdown")
                       m-shutdown-now (find-public-noarg-method cls "shutdownNow")]
                   (when-not (and m-is-shutdown (true? (invoke-public-method x m-is-shutdown no-args)))
                     (invoke-public-method x m-shutdown no-args))
                   (try
                     (let [done? (boolean (invoke-public-method
                                            x m-await
                                            (object-array [(long timeout-ms) TimeUnit/MILLISECONDS])))]
                       (when (and (not done?) force? m-shutdown-now)
                         (invoke-public-method x m-shutdown-now no-args)))
                     (catch InterruptedException _
                       (.interrupt (Thread/currentThread))
                       (when (and force? m-shutdown-now)
                         (invoke-public-method x m-shutdown-now no-args)))))
                 (if (instance? AutoCloseable x)
                   (.close ^AutoCloseable x)
                   (throw (ex-info (str "Object does not implement AutoCloseable or shutdown()/awaitTermination(): "
                                        (.getName cls))
                                   {:class (.getName cls)})))))
             (cond
               (instance? AutoCloseable x)
               (.close ^AutoCloseable x)

               :else
               (if-let [m-shutdown (find-public-noarg-method cls "shutdown")]
                 (invoke-public-method x m-shutdown no-args)
                 (throw (ex-info (str "Object does not implement AutoCloseable or shutdown(): "
                                      (.getName cls))
                                 {:class (.getName cls)})))))))))
   nil))

(defmacro with-client
  "Acquires one or more disposable clients, evaluates `body`, and closes them in reverse
   order via `gcp.global/close!` in a `finally` block. Do NOT pass a cached singleton
   returned by `(pkg/client)` — use `(pkg/new-client)` instead.

   Accepts an optional leading options map forwarded to `gcp.global/close!`:
     (with-client [c (pkg/new-client)] ...)
     (with-client {:timeout-ms 5000} [c1 (a/new-client) c2 (b/new-client)] ...)"
  [& args]
  (let [[opts bindings body] (if (map? (first args))
                               [(first args) (second args) (nnext args)]
                               [nil (first args) (rest args)])]
    (assert (and (vector? bindings) (seq bindings) (even? (count bindings)))
            "with-client requires a non-empty binding vector with an even number of forms")
    (let [close-form (fn [sym]
                       (if (some? opts)
                         `(close! ~sym ~opts)
                         `(close! ~sym)))]
      (cond
        (= 2 (count bindings))
        `(let [~(bindings 0) ~(bindings 1)]
           (try
             ~@body
             (finally
               ~(close-form (bindings 0)))))

        :else
        (let [inner (if (some? opts)
                      `(with-client ~opts ~(subvec bindings 2) ~@body)
                      `(with-client ~(subvec bindings 2) ~@body))]
          `(let [~(bindings 0) ~(bindings 1)]
             (try
               ~inner
               (finally
                 ~(close-form (bindings 0))))))))))

#!----------------------------------------------------------------------------------------------------------------------
#! Wrapped GAX OperationFuture (zero compile-time GAX dependency)

(defprotocol IOperationFuture
  "Protocol for accessing long-running operation handles and EDN-converted metadata
   from wrapped GAX OperationFuture instances without a compile-time GAX dependency."
  (operation-future [this] "Returns the underlying Java OperationFuture (or Future).")
  (operation-name [this] "Returns the long-running operation name string (blocks until initial RPC completes).")
  (operation-metadata [this] "Fetches the latest operation metadata and converts it to EDN.")
  (peek-operation-metadata [this] "Returns the latest already-fetched operation metadata converted to EDN without polling."))

(defn- invoke-op-method
  [obj ^String method-name]
  (if-let [^Method m (find-public-noarg-method (class obj) method-name)]
    (invoke-public-method obj m (object-array 0))
    (throw (UnsupportedOperationException.
             (str "Underlying future " (.getName (class obj)) " does not implement " method-name "()")))))

(defn- unwrap-maybe-future
  [v]
  (if (instance? Future v)
    (.get ^Future v)
    v))

(defn wrap-operation-future
  "Wraps a Java Future / GAX OperationFuture so deref (`@fut`, `(deref fut timeout-ms timeout-val)`),
   `realized?`, and `java.util.concurrent.Future` methods return EDN transformed by `resp->edn`.
   For `com.google.protobuf.Empty` LRO responses, pass `(constantly nil)` so `@fut` yields `nil`.

   Optional `meta->edn` converts metadata returned by `operation-metadata` and `peek-operation-metadata`.
   Use `operation-future` to retrieve the raw Java future if GAX-specific methods are needed."
  ([fut resp->edn]
   (wrap-operation-future fut resp->edn nil))
  ([^Future fut resp->edn meta->edn]
   (let [cached       (atom ::unrealized)
         convert-resp (fn [raw]
                        (let [v @cached]
                          (if (not= ::unrealized v)
                            v
                            (let [edn (if resp->edn (resp->edn raw) nil)]
                              (reset! cached edn)
                              edn))))
         convert-meta (fn [raw]
                        (when (some? raw)
                          (if meta->edn (meta->edn raw) raw)))]
     (reify
       IDeref
       (deref [_]
         (convert-resp (.get fut)))

       IBlockingDeref
       (deref [_ timeout-ms timeout-val]
         (try
           (convert-resp (.get fut (long timeout-ms) TimeUnit/MILLISECONDS))
           (catch TimeoutException _
             timeout-val)))

       IPending
       (isRealized [_]
         (.isDone fut))

       Future
       (cancel [_ may-interrupt?]
         (.cancel fut (boolean may-interrupt?)))
       (isCancelled [_]
         (.isCancelled fut))
       (isDone [_]
         (.isDone fut))
       (get [_]
         (convert-resp (.get fut)))
       (get [_ timeout unit]
         (convert-resp (.get fut (long timeout) ^TimeUnit unit)))

       IOperationFuture
       (operation-future [_] fut)
       (operation-name [_]
         (invoke-op-method fut "getName"))
       (operation-metadata [_]
         (convert-meta (unwrap-maybe-future (invoke-op-method fut "getMetadata"))))
       (peek-operation-metadata [_]
         (convert-meta (unwrap-maybe-future (invoke-op-method fut "peekMetadata"))))))))

#!----------------------------------------------------------------------------------------------------------------------
#! Return Contracts, Deferred Validation, & Malli Instrumentation

(defn valid-return-contract?
  "Returns true when `x` conforms to `return-contract-schema`."
  [x]
  (m/validate return-contract-schema x (mopts)))

(defn normalize-return-contract
  "Normalizes legacy :returns shapes ({:lazy-seq S}, {:doc \"nil\"}, wrapped OperationFuture
   strings/maps) into canonical `return-contract-schema` maps. Leaves canonical maps intact."
  [x]
  (cond
    (nil? x) nil

    (and (map? x)
         (not (contains? x :future))
         (string? (:doc x))
         (string/includes? (:doc x) "OperationFuture"))
    (let [doc-s   (:doc x)
          meta-kw (some-> (re-find #"g/operation-metadata\s*->\s*(:[^\s\)\;]+)" doc-s)
                          second
                          (subs 1)
                          keyword)
          nil?    (boolean (string/includes? doc-s "@fut -> nil"))]
      (cond-> {:future :operation-future
               :schema (if nil? :nil (or (:schema x) :any))}
        meta-kw (assoc :metadata meta-kw)))

    (valid-return-contract? x) x

    (keyword? x) {:schema x}

    (string? x)
    (if (string/includes? x "OperationFuture")
      (let [meta-kw (some-> (re-find #"g/operation-metadata\s*->\s*(:[^\s\)\;]+)" x)
                            second
                            (subs 1)
                            keyword)
            nil?    (boolean (string/includes? x "@fut -> nil"))]
        (cond-> {:future :operation-future
                 :schema (if nil? :nil :any)}
          meta-kw (assoc :metadata meta-kw)))
      {:schema :any :doc x})

    (map? x)
    (cond
      (contains? x :lazy-seq)
      (cond-> {:collection :lazy-seq
               :schema     (:lazy-seq x)}
        (:nullable? x) (assoc :nullable? true)
        (:doc x)       (assoc :doc (:doc x)))

      (and (= "nil" (:doc x)) (nil? (:schema x)) (nil? (:collection x)) (nil? (:future x)))
      {:schema :nil}

      :else x)

    :else x))

(defn return-contract->malli-schema
  "Converts a canonical :returns contract map into a pure EDN Malli output schema form."
  [contract]
  (let [c (normalize-return-contract contract)]
    (cond
      (nil? c) :any
      (:handle c) (if (:nullable? c) [:maybe :any] :any)
      (:future c) :any
      (:collection c)
      (let [coll-t (case (:collection c)
                     :vector     :vector
                     :set        :set
                     :lazy-seq   :sequential
                     :sequential :sequential
                     :sequential)
            base   [coll-t (:schema c)]]
        (if (:nullable? c) [:maybe base] base))
      (= :nil (:schema c)) :nil
      (:nullable? c) [:maybe (:schema c)]
      (:schema c) (:schema c)
      :else :any)))

(defn- handle-contract-violation!
  [mode contract res msg]
  (case mode
    :throw
    (throw (ex-info msg {:contract contract
                         :actual   (if (nil? res) nil (.getName (class res)))}))
    :warn
    (try
      (*strict-warning-handler*
        {:schema                (or (:schema contract) (:future contract) (:class contract) :return-contract)
         :direction             :to-edn
         :error-summary         msg
         :anonymized-edn        (if (nil? res) "nil" (str "<" (.getName (class res)) ">"))
         :equivalence-verified? false
         :issue-url             (build-schema-mismatch-issue-url
                                  {:schema                (or (:schema contract) (:future contract) :return-contract)
                                   :direction             :to-edn
                                   :error-summary         msg
                                   :anonymized-edn        (if (nil? res) "nil" (str "<" (.getName (class res)) ">"))
                                   :equivalence-verified? false})})
      (catch Throwable _ nil))
    nil))

(defn- validate-return-value!
  [schema val nullable? mode contract]
  (cond
    (= :nil schema)
    (when (some? val)
      (strict-check! :nil val :to-edn))

    (nil? val)
    (when-not nullable?
      (handle-contract-violation! mode contract val
                                  (str "Return contract violation: expected " (pr-str schema) " but got nil")))

    (= :any schema)
    true

    :else
    (strict-check! schema val :to-edn))
  val)

(defn- wrap-checked-operation-future
  [op-fut contract mode]
  (let [resp-schema (:schema contract)
        meta-schema (:metadata contract)
        check-resp  (fn [v]
                      (validate-return-value! resp-schema v (= :nil resp-schema) mode contract))
        check-meta  (fn [m]
                      (when (and meta-schema (some? m))
                        (strict-check! meta-schema m :to-edn))
                      m)]
    (reify
      IDeref
      (deref [_] (check-resp (deref op-fut)))

      IBlockingDeref
      (deref [_ timeout-ms timeout-val]
        (let [sentinel ::__timeout__
              v        (deref op-fut timeout-ms sentinel)]
          (if (identical? v sentinel)
            timeout-val
            (check-resp v))))

      IPending
      (isRealized [_] (realized? op-fut))

      Future
      (cancel [_ may-interrupt?] (.cancel ^Future op-fut (boolean may-interrupt?)))
      (isCancelled [_] (.isCancelled ^Future op-fut))
      (isDone [_] (.isDone ^Future op-fut))
      (get [_] (check-resp (.get ^Future op-fut)))
      (get [_ timeout unit] (check-resp (.get ^Future op-fut (long timeout) ^TimeUnit unit)))

      IOperationFuture
      (operation-future [_] (operation-future op-fut))
      (operation-name [_] (operation-name op-fut))
      (operation-metadata [_] (check-meta (operation-metadata op-fut)))
      (peek-operation-metadata [_] (check-meta (peek-operation-metadata op-fut))))))

;; Deferred contract checks:
;; - :lazy-seq wraps with `map` so large/infinite paged responses are never eagerly realized.
;; - :operation-future validates IOperationFuture immediately (catches raw OperationFuture leaks)
;;   while deferring response/metadata schema checks until deref or metadata access.
;; - :completable-future checks type immediately and attaches .thenApply for response validation.
(defn- check-return-active!
  [contract res mode]
  (cond
    (:handle contract)
    (if (and (:nullable? contract) (nil? res))
      res
      (if-let [cls-sym (:class contract)]
        (let [^Class c (Class/forName (str cls-sym))]
          (when-not (instance? c res)
            (handle-contract-violation! mode contract res
                                        (str "Expected handle instance of " cls-sym
                                             " but got " (if (nil? res) "nil" (.getName (class res))))))
          res)
        res))

    (= :operation-future (:future contract))
    (if-not (satisfies? IOperationFuture res)
      (do
        (handle-contract-violation! mode contract res
                                    (str "Expected wrapped OperationFuture satisfying gcp.global/IOperationFuture"
                                         " but got " (if (nil? res) "nil" (.getName (class res)))))
        res)
      (wrap-checked-operation-future res contract mode))

    (= :completable-future (:future contract))
    (if-not (instance? CompletableFuture res)
      (do
        (handle-contract-violation! mode contract res
                                    (str "Expected CompletableFuture but got "
                                         (if (nil? res) "nil" (.getName (class res)))))
        res)
      (let [resp-schema (:schema contract)]
        (.thenApply ^CompletableFuture res
                    (reify Function
                      (apply [_ v]
                        (validate-return-value! resp-schema v (= :nil resp-schema) mode contract))))))

    (= :lazy-seq (:collection contract))
    (if (and (:nullable? contract) (nil? res))
      nil
      (if-not (or (nil? res) (sequential? res))
        (do
          (handle-contract-violation! mode contract res
                                      (str "Expected lazy sequential collection of " (pr-str (:schema contract))
                                           " but got " (.getName (class res))))
          res)
        (let [item-schema (:schema contract)]
          (map (fn [item]
                 (validate-return-value! item-schema item false mode contract))
               res))))

    (:collection contract)
    (let [coll-t (case (:collection contract)
                   :vector     :vector
                   :set        :set
                   :sequential :sequential
                   :sequential)
          schema [coll-t (:schema contract)]]
      (validate-return-value! schema res (boolean (:nullable? contract)) mode contract))

    :else
    (validate-return-value! (:schema contract) res (boolean (:nullable? contract)) mode contract)))

(defn check-return-val!
  "Runtime implementation of `check-return!`."
  [contract res]
  (let [mode (effective-strict-mode *strict-mode* :to-edn)]
    (if (or (= :off mode) (nil? contract))
      res
      (check-return-active! contract res mode))))

(defmacro check-return!
  "Validates a return value against its canonical :returns contract when g/*strict-mode*
   is active (:warn or :throw). Inlines a fast-path check so when *strict-mode* is :off
   or false (production default), `contract` is not evaluated and `res` passes through."
  [contract res]
  `(let [res# ~res]
     (if (or (false? *strict-mode*) (= :off *strict-mode*))
       res#
       (check-return-val! ~contract res#))))

(defmulti -execute!
  "Internal multimethod backing `gcp.global/execute!`, dispatched on `:op`.
   Package core namespaces register handlers via `(defmethod g/-execute! :gcp.<pkg>/<Op> [cmd] ...)`.
   Callers should invoke `gcp.global/execute!` so strict return-contract checking applies uniformly."
  :op)

(defmethod -execute! :default
  [cmd]
  (let [op (when (map? cmd) (:op cmd))]
    (if (nil? op)
      (throw (ex-info "Cannot execute command without an :op key"
                      {:cmd cmd}))
      (let [op-ns (when (keyword? op) (namespace op))]
        (throw (ex-info (str "No gcp.global/-execute! method registered for :op " (pr-str op)
                             (when op-ns
                               (str ". Ensure namespace " op-ns " (or its facade) has been required.")))
                        {:op op :cmd cmd}))))))

(defn- check-return-for-op!
  [op res]
  (if-let [cmd-fn (requiring-resolve 'gcp.dwim/command-by-cmd)]
    (if-let [contract (:returns (cmd-fn op))]
      (check-return-val! contract res)
      res)
    res))

(defn execute!
  "Executes a normalized GCP command map via the centralized `g/-execute!` multimethod.
   When `g/*strict-mode*` is `:off` or `false` (production default), tail-calls `(-execute! cmd)`
   directly with zero contract-lookup overhead. When `:warn` or `:throw`, validates the return
   value against the command's canonical `:returns` contract."
  [cmd]
  (if (or (false? *strict-mode*) (= :off *strict-mode*))
    (-execute! cmd)
    (check-return-for-op! (:op cmd) (-execute! cmd))))

(defn- synthesize-arities-from-arglists
  [arglists]
  (when (seq arglists)
    (into (sorted-map)
          (keep (fn [al]
                  (when (and (vector? al) (not-any? #{'&} al))
                    [(count al)
                     (into [:catn]
                           (map-indexed (fn [i p]
                                          [(keyword (if (symbol? p) (name p) (str "arg" i)))
                                           :any])
                                        al))])))
          arglists)))

;; Pre-compile schemas against (mopts) and register via m/-register-function-schema!
;; directly because malli.instrument/-strument! only forwards [:scope :report :gen]
;; (ignoring :registry) and malli.instrument/collect! uses Malli's default registry.
(defn- collect-malli-var!
  [v]
  (let [{:keys [ns name arglists] :as m} (meta v)]
    (when (and ns name)
      (let [ns-sym (ns-name ns)
            facade-sym (symbol (clojure.core/name ns-sym) (clojure.core/name name))
            raw-schema (cond
                         (:malli/schema m)
                         (:malli/schema m)

                         (:gcp/cmd m)
                         (let [cmd-by-facade (requiring-resolve 'gcp.dwim/command-by-facade)
                               cmd->fn-schema (requiring-resolve 'gcp.dwim/command->fn-schema)]
                           (when-let [cmd (cmd-by-facade facade-sym)]
                             (cmd->fn-schema cmd)))

                         (:gcp/contract m)
                         (let [c (:gcp/contract m)
                               cmd->fn-schema (requiring-resolve 'gcp.dwim/command->fn-schema)
                               contract (cond-> (assoc c :facade facade-sym)
                                          (and (nil? (:arities c)) (seq arglists))
                                          (assoc :arities (synthesize-arities-from-arglists arglists)))]
                           (cmd->fn-schema contract)))]
        (when raw-schema
          (let [compiled (m/schema raw-schema (mopts))]
            (m/-register-function-schema! ns-sym name compiled (m/-unlift-keys m "malli"))))))))

(defn- normalize-ns-syms
  [ns-opt]
  (when ns-opt
    (let [xs (if (coll? ns-opt) ns-opt [ns-opt])]
      (mapv (fn [x] (if (instance? clojure.lang.Namespace x) (ns-name x) x)) xs))))

(defn- instrument-filter-opts
  [opts]
  (let [ns-syms (normalize-ns-syms (:ns opts))
        base    (dissoc opts :ns)]
    (if (and (seq ns-syms) (nil? (:filters base)))
      (let [filter-ns (requiring-resolve 'malli.instrument/-filter-ns)]
        (assoc base :filters (mapv filter-ns ns-syms)))
      base)))

(defn instrument!
  "Collects and instruments function vars using (gcp.global/mopts) so :gcp.*
   schema references and SCI predicates resolve correctly.

   Supports :ns (namespace symbol or collection of symbols) as a shorthand for
   malli.instrument's :filters, and discovers :malli/schema, :gcp/cmd (defdwim),
   and :gcp/contract metadata."
  [& [opts]]
  (let [ns-syms   (normalize-ns-syms (:ns opts))
        filters   (:filters opts)
        target-vs (cond
                    (seq ns-syms)
                    (mapcat (fn [ns-sym]
                              (when-let [ns-obj (find-ns ns-sym)]
                                (vals (ns-interns ns-obj))))
                            ns-syms)

                    (seq filters)
                    (for [ns-obj (all-ns)
                          [sym v] (ns-interns ns-obj)
                          :when (some #(% (ns-name ns-obj) sym nil) filters)]
                      v)

                    :else
                    (for [ns-obj (all-ns)
                          :when (.startsWith (clojure.core/name (ns-name ns-obj)) "gcp.")
                          v (vals (ns-interns ns-obj))]
                      v))]
    (doseq [v target-vs]
      (collect-malli-var! v))
    (let [f (requiring-resolve 'malli.instrument/instrument!)]
      (f (instrument-filter-opts opts)))))

(defn unstrument!
  "Thin wrapper around malli.instrument/unstrument! matching `instrument!`.
   Supports :ns shorthand in addition to standard malli.instrument options."
  [& [opts]]
  (let [f (requiring-resolve 'malli.instrument/unstrument!)]
    (if opts (f (instrument-filter-opts opts)) (f))))