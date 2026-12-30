(ns gcp.dev.toolchain.fuzz
  "Toolchain component for certifying generated bindings via property-based fuzzing.
   Implements a multi-stage fuzz protocol to verify correctness before emission."
  (:require
   [clojure.edn :as edn]
   [clojure.java.io :as io]
   [clojure.string :as string]
   [clojure.test.check :as tc]
   [clojure.test.check.generators :as tgen]
   [clojure.test.check.properties :as prop]
   [gcp.dev.digest :as digest]
   [gcp.dev.pkg :as pkg]
   [gcp.dev.pkg.git :as git]
   [gcp.dev.pkg.layout :as layout]
   [gcp.dev.toolchain.fuzz.generators :as fg]
   [gcp.dev.util :as u]
   [gcp.gen :as gen]
   [gcp.global :as g]
   [malli.core :as m]
   [taoensso.telemere :as tel])
  (:import
   (java.time Duration Instant)
   (java.util.concurrent CancellationException)))

(def CERTIFICATION_PROTOCOL
  {:version "v1"
   :stages [{:name :smoke    :tests 10  :max-size 10 :timeout-ms    15000}
            {:name :standard :tests 50  :max-size 20 :timeout-ms  120000}
            {:name :stress   :tests 100  :max-size 30 :timeout-ms  300000}]})

(def CERTIFICATION_HASH
  (digest/sha256 (str (pr-str CERTIFICATION_PROTOCOL)
                      (slurp (io/resource "gcp/dev/toolchain/fuzz.clj")))))

(defn- run-with-timeout [timeout-ms thunk]
  (let [f (future
            (try
              (thunk)
              (catch Exception e
                {:pass? false :error e})))]
    (try
      (deref f timeout-ms {:pass? false :reason :timeout})
      (catch CancellationException _
        {:pass? false :reason :cancelled})
      (finally
        (future-cancel f)))))

(def TRIAL_BATCH_SIZE 10)

(def ^:private GC_HEAP_THRESHOLD 0.85)

(defn- maybe-gc!
  "Triggers a GC hint only when JVM heap utilization exceeds GC_HEAP_THRESHOLD."
  []
  (let [rt    (Runtime/getRuntime)
        max-m (.maxMemory rt)
        used  (- (.totalMemory rt) (.freeMemory rt))]
    (when (and (pos? max-m)
               (> (/ (double used) (double max-m)) GC_HEAP_THRESHOLD))
      (System/gc))))

(defn check
  [property options]
  (let [num-tests (or (:num-tests options) (:tests options) 100)
        max-size (or (:max-size options) 200)
        seed (or (:seed options) (System/currentTimeMillis))
        result (run-with-timeout (or (:timeout-ms options) 60000)
                 (fn []
                   (loop [tests-run 0
                          current-seed seed]
                     (let [chunk-size (min (- num-tests tests-run) TRIAL_BATCH_SIZE)
                           res (tc/quick-check chunk-size property
                                               :seed current-seed
                                               :max-size max-size)]
                       (if (:pass? res)
                         (let [total-run (+ tests-run chunk-size)]
                           (if (< total-run num-tests)
                             (do
                               (maybe-gc!) ;; Only nudge GC under high heap pressure
                               (recur total-run (hash [current-seed total-run])))
                             (assoc res :num-tests total-run :seed seed)))
                         res)))))]
    (if (:pass? result)
      (assoc result :seed seed)
      (assoc result :seed seed :pass? false))))

(defn load-class-code! [fqcn code]
  (try
    (let [forms (edamame.core/parse-string-all code {:regex true})
          ns-form (first forms)
          _ (assert (and (seq? ns-form) (= 'ns (first ns-form))))
          ns-name (second ns-form)]
      (binding [g/*verify-schemas* true]
        (eval ns-form)
        (doseq [f (rest forms)]
          (eval `(do (in-ns '~(symbol (name ns-name))) ~f)))
        (require ns-name)))
    (catch Exception e
      (tel/log! :error ["Failed to load code for" fqcn ":" (.getMessage e)])
      (throw e))))

(defn run-certification-protocol
  [sk generator verify-fn options]
  (let [base-seed (or (:seed options) (System/currentTimeMillis))
        property (prop/for-all [v generator] (verify-fn v))]
    (tel/log! :info ["Starting fuzz stages for" sk])
    (loop [stages (:stages CERTIFICATION_PROTOCOL)
           history []]
      (if-let [stage (first stages)]
        (let [stage-seed (+ base-seed (count history))
              res (check property (assoc stage :seed stage-seed))]
          (if (:pass? res)
            (do
              (tel/log! :info ["Stage passed" (:name stage) "for" sk])
              (maybe-gc!) ;; Only nudge GC under high heap pressure before the next stage
              (recur (rest stages) (conj history (merge stage {:seed stage-seed :result :pass}))))
            (do
              (tel/log! :error ["Certification Stage Failed" stage res "for" sk])
              (throw (ex-info "Certification Failed" {:stage stage :result res :schema sk})))))
        {:protocol-hash CERTIFICATION_HASH
         :base-seed base-seed
         :timestamp (str (Instant/now))
         :passed-stages (into {} (map (juxt :name :seed) history))}))))

(defn- read-only-category? [cat]
  (contains? #{:read-only :nested/read-only :interface :variant-read-only :nested/variant-read-only} cat))

(defn- write-only-category? [cat]
  (contains? #{:factory :nested/factory :fluent-config-factory} cat))

(def ^:dynamic *visited-schemas* #{})

(defn- bounded-and-gen
  "Returns a test.check generator when an :and schema carries :gcp/min-ms or :gcp/min/:gcp/max metadata."
  [children options]
  (some (fn [child]
          (let [cprops (m/properties child options)]
            (cond
              (or (contains? cprops :gcp/min-ms) (contains? cprops :gcp/max-ms))
              (let [lo (or (:gcp/min-ms cprops) 0)
                    hi (or (:gcp/max-ms cprops) (+ lo 10000))]
                (tgen/fmap #(Duration/ofMillis %) (tgen/choose lo hi)))

              (or (contains? cprops :gcp/min) (contains? cprops :gcp/max))
              (let [lo      (double (or (:gcp/min cprops) -1000.0))
                    hi      (double (or (:gcp/max cprops) (+ lo 1000.0)))
                    min-ex? (:gcp/min-exclusive? cprops)
                    max-ex? (:gcp/max-exclusive? cprops)
                    cast-fn (if (= :f32 (:gcp/base cprops)) float double)
                    base-g  (tgen/double* {:min lo :max hi :NaN? false :infinite? false})]
                (cond->> base-g
                  (or min-ex? max-ex?)
                  (tgen/such-that (fn [v]
                                    (and (or (not min-ex?) (> v lo))
                                         (or (not max-ex?) (< v hi)))))
                  true (tgen/fmap cast-fn)))

              :else nil)))
        children))

(def ^:private oneof-msg-prefix "Only one of these keys may be present: ")

(defn- oneof-and-gen
  "Returns a direct test.check generator for :union-protobuf-oneof [:and [:map ...] [:fn ...]]
   schemas so large oneof groups (e.g. 7+ branches) never exhaust Malli's such-that retry limit."
  [children options]
  (when (and (>= (count children) 2)
             (= :map (m/type (first children))))
    (let [constraints (rest children)
          groups      (keep (fn [child]
                              (let [msg (:error/message (m/properties child options))]
                                (when (and (string? msg)
                                           (string/starts-with? msg oneof-msg-prefix))
                                  (let [ks (try (edn/read-string (subs msg (count oneof-msg-prefix)))
                                                (catch Exception _ nil))]
                                    (when (and (set? ks) (seq ks))
                                      ks)))))
                            constraints)]
      (when (= (count groups) (count constraints))
        (let [base-gen (gen/generator (first children) {:gen/elements 3})
              idx-gen  (tgen/vector tgen/nat (count groups))]
          (tgen/fmap
            (fn [[m idxs]]
              (reduce (fn [acc [ks idx]]
                        (let [present (vec (sort (filter #(contains? acc %) ks)))]
                          (if (> (count present) 1)
                            (let [keep-k (nth present (mod idx (count present)))]
                              (apply dissoc acc (remove #{keep-k} present)))
                            acc)))
                      m
                      (map vector groups idxs)))
            (tgen/tuple base-gen idx-gen)))))))

(defn- prune-read-only-walker [schema _ children options]
  (let [type (m/type schema)
        props (g/properties schema)
        form (m/form schema options)
        cat (:gcp/category props)]
    (cond
      (or (read-only-category? cat)
          (write-only-category? cat)) ::pruned

      (keyword? form)
      (let [k-props (g/properties form)]
        (if (or (read-only-category? (:gcp/category k-props))
                (write-only-category? (:gcp/category k-props)))
          ::pruned
          (if (*visited-schemas* form)
            schema
            (if-let [child (g/get-schema form)]
              (binding [*visited-schemas* (conj *visited-schemas* form)]
                (m/walk child prune-read-only-walker options))
              schema))))

      (= :ref type)
      (let [key (if (map? (second form)) (nth form 2) (second form))
            k-props (g/properties key)]
        (if (and (keyword? key)
                 (or (read-only-category? (:gcp/category k-props))
                     (write-only-category? (:gcp/category k-props))))
          ::pruned
          (if (*visited-schemas* key)
            schema
            (if-let [child (g/get-schema key)]
              (binding [*visited-schemas* (conj *visited-schemas* key)]
                (m/walk child prune-read-only-walker options))
              schema))))

      (= :map type)
      (let [entries (filter #(not= (last %) ::pruned) children)]
        (m/into-schema type props entries options))

      :else
      (if (some #{::pruned} children)
        (case type
          (:vector :list :set :seqable :map-of :tuple) ::pruned
          :maybe [:enum nil]
          (:or :and)
          (let [valid (remove #{::pruned} children)]
            (if (empty? valid)
              ::pruned
              (m/into-schema type props valid options)))
          ::pruned)
        (let [props' (if (= :and type)
                       (if-let [g (or (bounded-and-gen children options)
                                      (oneof-and-gen children options))]
                         (assoc props :gen/gen g)
                         props)
                       props)]
          (m/into-schema type props' children options))))))

(defn prune-read-only-schema [schema]
  (assert (some? schema) "schema cannot be nil")
  (try
    (binding [*visited-schemas* #{}]
      (let [res (m/walk schema prune-read-only-walker (g/mopts))]
        (if (= res ::pruned) [:enum nil] res)))
    (catch Exception e
      (throw (ex-info (str "failed to prune schema: " (ex-message e))
                      {:schema schema
                       :cause e})))))

(defn- ns-sym->schema-key [ns-sym]
  (let [s (str ns-sym)
        last-dot (string/last-index-of s ".")
        ns (-> (subs s 0 last-dot)
               (string/replace ".custom" "")
               (string/replace ".bindings" ""))
        class (subs s (inc last-dot))]
    (keyword ns class)))

(defn certified?
  "Checks if the file at path is already certified.
   Returns the certification metadata if valid, nil otherwise."
  [file-or-path]
  (try
    (let [content (slurp (io/file file-or-path))
          meta (u/source-ns-meta content)]
      (:gcp.dev/certification meta))
    (catch Exception _ nil)))

(defn- fqcn->java-file
  "Resolves the top-level .java source file for `fqcn` in the package's synced worktree
   without invoking JavaParser."
  [pkg fqcn]
  (try
    (when-let [src-root (layout/package-source-root pkg)]
      (let [fqcn-str (str fqcn)
            segs     (string/split fqcn-str #"\.")
            pkg-segs (take-while #(and (seq %) (Character/isLowerCase (.charAt ^String % 0))) segs)
            cls-seg  (first (drop-while #(and (seq %) (Character/isLowerCase (.charAt ^String % 0))) segs))
            top-cls  (first (string/split (or cls-seg "") #"\$"))
            rel-java (when (seq top-cls)
                       (str (when (seq pkg-segs)
                              (str (string/join "/" pkg-segs) "/"))
                            top-cls ".java"))]
        (when (and rel-java (.exists src-root))
          (some (fn [inc-path]
                  (let [trimmed  (if (string/starts-with? inc-path "/") (subs inc-path 1) inc-path)
                        inc-file (io/file src-root trimmed)
                        direct   (io/file inc-file (str top-cls ".java"))
                        idx      (string/index-of trimmed "/src/main/java")
                        rooted   (when idx
                                   (io/file src-root
                                            (subs trimmed 0 (+ idx (count "/src/main/java")))
                                            rel-java))]
                    (cond
                      (.isFile direct) direct
                      (and rooted (.isFile rooted)) rooted
                      :else nil)))
                (:include pkg)))))
    (catch Exception _ nil)))

(defn- java-file-unchanged?
  "Returns true when the upstream .java file for `fqcn` at `file-git-sha` matches
   the current synced worktree HEAD (by commit SHA or git blob SHA)."
  [pkg fqcn file-git-sha]
  (if (or (nil? pkg) (nil? fqcn) (string/blank? file-git-sha))
    false
    (try
      (when-let [^java.io.File jf (fqcn->java-file pkg fqcn)]
        (let [dir      (.getParent jf)
              fname    (.getName jf)
              cur-sha  (git/run-git-quiet dir "log" "-n" "1" "--format=%H" "--" fname)]
          (if (= file-git-sha cur-sha)
            true
            (let [top      (git/run-git-quiet dir "rev-parse" "--show-toplevel")
                  rel      (when top
                             (-> (io/file top) .toPath .toRealPath
                                 (.relativize (.toRealPath (.toPath jf)))
                                 str))
                  old-blob (when rel
                             (git/run-git-quiet top "rev-parse" (str file-git-sha ":" rel)))
                  new-blob (when rel
                             (git/run-git-quiet top "rev-parse" (str "HEAD:" rel)))]
              (boolean (and (not (string/blank? old-blob))
                            (= old-blob new-blob)))))))
      (catch Exception _ false))))

(defn certification-stale?
  "Checks if the certification for the file is stale compared to the package manifest.
   Uses fast :fqcn / :file-git-sha ns-metadata lookup: when :manifest matches, returns false
   immediately; when :manifest bumped (e.g. :superficial SDK release), checks whether the
   upstream Java file is unchanged in the synced worktree.
   Optional ctx map supports {:pkg :pkg-key :fqcn :manifest-hash} to avoid redundant lookups."
  ([file-or-path]
   (certification-stale? file-or-path nil))
  ([file-or-path {:keys [pkg pkg-key fqcn manifest-hash]}]
   (let [file    (io/file file-or-path)
         ns-meta (try (u/source-ns-meta (slurp file)) (catch Exception _ nil))]
     (if-let [cert (:gcp.dev/certification ns-meta)]
       (let [fqcn    (or fqcn
                         (:fqcn ns-meta)
                         (if-let [p (or pkg pkg-key)]
                           (pkg/target-file->fqcn p file)
                           (pkg/target-file->fqcn file)))
             pkg-key (or pkg-key (when fqcn (pkg/lookup-pkg-key fqcn)))]
         (if pkg-key
           (let [current-hash (or manifest-hash (u/hasch (pkg/manifest pkg-key)))
                 file-hash    (:manifest cert)]
             (if (= current-hash file-hash)
               false
               (not (java-file-unchanged? (or pkg (pkg/as-pkg pkg-key)) fqcn (:file-git-sha ns-meta)))))
           true)) ;; Unknown package, assume stale
       true)))) ;; Not certified

(defn certify-file
  "Certifies a generated file by loading it and running the fuzz certification protocol.
   Accepts a java.io.File or path string.
   On success, updates the file with certification metadata including manifest hash.
   Optional options map supports {:fqcn :pkg-key :pkg :manifest-hash :skip-sdk-check?}."
  ([file-or-path]
   (certify-file file-or-path nil))
  ([file-or-path options]
   (let [file    (io/file file-or-path)
         content (slurp file)
         ns-form (first (edamame.core/parse-string-all content {:regex true}))
         _       (assert (and (seq? ns-form) (= 'ns (first ns-form))) "File must start with ns declaration")
         ns-sym  (second ns-form)
         sk      (ns-sym->schema-key ns-sym)
         _ (println "schema-key: " sk)
         fqcn    (or (:fqcn options)
                     (:fqcn (u/source-ns-meta content))
                     (if-let [p (or (:pkg options) (:pkg-key options))]
                       (pkg/target-file->fqcn p file)
                       (pkg/target-file->fqcn file)))
         _ (assert (some? fqcn) (str "Could not determine fqcn for file: " file))
         _ (println "Certifying file..." file "for" fqcn)
         pkg-key (or (:pkg-key options) (pkg/lookup-pkg-key fqcn))]
     (assert (some? pkg-key) (str "could not determine package-key for fqcn:" fqcn))
     (when-not (:skip-sdk-check? options)
       (pkg/assert-runtime-sdk! pkg-key))
     (println "pkg:" pkg-key)
     (if (and pkg-key fqcn)
       (let [original-ns   *ns*
             manifest-hash (or (:manifest-hash options)
                               (u/hasch (pkg/manifest pkg-key)))]
         (try
           (println "requiring " ns-sym)
           (binding [g/*verify-schemas* true]
             (require :reload ns-sym))
           (println "successfully required " ns-sym)
           (let [node          (pkg/analyze-class (or (:pkg options) pkg-key) fqcn)
                 category      (:category node)
                 sk-props      (g/properties sk)
                 top-level-cat (:gcp/category sk-props)]
             (cond
               (read-only-category? top-level-cat)
               (do
                 (tel/log! :info ["Skipping certification for read-only file" file])
                 (let [results        {:protocol-hash CERTIFICATION_HASH
                                       :base-seed     0
                                       :timestamp     (str (Instant/now))
                                       :skipped       true
                                       :reason        :read-only
                                       :manifest      manifest-hash}
                       sorted-results (into (sorted-map) results)
                       updated-source (u/update-ns-metadata content :gcp.dev/certification sorted-results)]
                   (spit file updated-source)
                   sorted-results))

               (write-only-category? top-level-cat)
               (do
                 (tel/log! :info ["Skipping certification for write-only file" file])
                 (let [results        {:protocol-hash CERTIFICATION_HASH
                                       :base-seed     0
                                       :timestamp     (str (Instant/now))
                                       :skipped       true
                                       :reason        :write-only
                                       :manifest      manifest-hash}
                       sorted-results (into (sorted-map) results)
                       updated-source (u/update-ns-metadata content :gcp.dev/certification sorted-results)]
                   (spit file updated-source)
                   sorted-results))

               (= :client category)
               (do
                 (tel/log! :info ["Skipping certification for client file" file])
                 (let [results        {:protocol-hash CERTIFICATION_HASH
                                       :base-seed     0
                                       :timestamp     (str (Instant/now))
                                       :skipped       true
                                       :reason        :client
                                       :manifest      manifest-hash}
                       sorted-results (into (sorted-map) results)
                       updated-source (u/update-ns-metadata content :gcp.dev/certification sorted-results)]
                   (spit file updated-source)
                   sorted-results))

               :else
               (do
                 (fg/ensure-package-generators! pkg-key)
                 (binding [g/*registry* (fg/test-registry)]
                 (let [schema        (g/get-schema sk)
                       ; _             (println "pruning schema" sk)
                       pruned-schema (prune-read-only-schema schema)
                       ; _             (println "constructing generator for pruned schema")
                       generator     (try
                                       (gen/generator pruned-schema {:gen/elements 3})
                                       (catch Exception e
                                         (if (= ":malli.generator/no-generator" (ex-message e))
                                           (let [ex (ex-info (str "missing generator for schema") {:schema (:schema (:data (ex-data e)))})]
                                             (throw ex))
                                           (throw e))))
                       ; _             (println "successfully built generator")
                       from-edn      (ns-resolve ns-sym 'from-edn)
                       to-edn        (ns-resolve ns-sym 'to-edn)
                       _ (when-not (and from-edn to-edn)
                           (throw (ex-info "Missing functions" {:ns ns-sym})))
                       verify-fn     (fn [edn]
                                       (let [obj    (from-edn edn)
                                             rt-edn (to-edn obj)]
                                         (if (g/valid? sk rt-edn)
                                           true
                                           (do
                                             (tel/log! :error ["Validation Failed" (g/humanize (g/explain sk rt-edn))])
                                             false))))]
                   (let [_                     (println "starting certification protocol")
                         results               (run-certification-protocol sk generator verify-fn options)
                         results-with-manifest (assoc results :manifest manifest-hash)
                         ;; Convert to sorted-map for deterministic output
                         sorted-results        (into (sorted-map) results-with-manifest)
                         ;; Update file metadata
                         updated-source        (u/update-ns-metadata content :gcp.dev/certification sorted-results)]
                     (spit file updated-source)
                     sorted-results))))))
           (finally
             (in-ns (ns-name original-ns)))))
       (throw (ex-info "Could not map file to known package/FQCN" {:file file :ns ns-sym :sk sk}))))))

(defn certify-foreign-namespace
  "Certifies all bindings in a foreign namespace.
   A foreign namespace is considered certified if all its exported Type-from/to-edn
   pairs pass the fuzzing protocol.
   
   Returns a map of Type -> CertificationMetadata."
  [ns-sym options]
  (tel/log! :info ["Certifying foreign namespace" ns-sym])
  (binding [g/*verify-schemas* true]
    (require ns-sym :reload))
  (let [source-hash (digest/compute-foreign-source-hash ns-sym)
        vars (u/foreign-vars ns-sym)
        registry (try (ns-resolve ns-sym 'registry) (catch Exception _ nil))
        registry-map (when registry @registry)
        types (->> vars
                   (keep #(second (re-find #"^(.+)-from-edn$" (name %))))
                   (filter #(contains? vars (symbol (str % "-to-edn"))))
                   (sort))]
    (if (empty? types)
      (do
        (tel/log! :warn ["No bindings found to certify in" ns-sym])
        {})
      (let [results (reduce
                      (fn [acc type-name]
                        (let [sk (keyword (name ns-sym) type-name)
                              _ (tel/log! :info ["Certifying foreign type" type-name "in" ns-sym])
                              ;; Check if schema exists, or try to register it from the registry map
                              _ (when-not (gen/generator sk)
                                  (if (and registry-map (contains? registry-map sk))
                                    (g/register-schema! sk (get registry-map sk))
                                    (tel/log! :warn ["Schema not found for" sk "and not in registry"])))
                              sk-props (g/properties sk)
                              top-level-cat (:gcp/category sk-props)
                              generator (if (read-only-category? top-level-cat)
                                          nil
                                          (try (let [schema (g/schema sk)
                                                     pruned (prune-read-only-schema schema)]
                                                 (gen/generator pruned {:gen/elements 3}))
                                               (catch Exception e
                                                 (tel/log! :error ["Failed to get generator for" sk (.getMessage e)])
                                                 nil)))
                              from-edn (ns-resolve ns-sym (symbol (str type-name "-from-edn")))
                              to-edn (ns-resolve ns-sym (symbol (str type-name "-to-edn")))
                              verify-fn (fn [edn]
                                          (let [obj (from-edn edn)
                                                rt-edn (to-edn obj)]
                                            (if (g/valid? sk rt-edn)
                                              true
                                              (do
                                                (tel/log! :error ["Validation Failed for foreign type" type-name (g/humanize (g/explain sk rt-edn))])
                                                false))))]
                          (if (and (not (read-only-category? top-level-cat)) (nil? generator))
                            (do
                              (tel/log! :error ["Missing schema/generator for" type-name])
                              (assoc acc (keyword type-name) {:pass? false :reason :missing-schema}))
                            (if (read-only-category? top-level-cat)
                              (do
                                (tel/log! :info ["Skipping foreign read-only type" type-name])
                                (assoc acc (keyword type-name) {:protocol-hash CERTIFICATION_HASH
                                                                :base-seed 0
                                                                :timestamp (str (Instant/now))
                                                                :skipped true
                                                                :reason :read-only
                                                                :source-hash source-hash}))
                              (let [cert-res (run-certification-protocol sk generator verify-fn options)]
                                (assoc acc (keyword type-name) (assoc cert-res :source-hash source-hash)))))))
                      {}
                      types)]
        (tel/log! :info ["Foreign namespace" ns-sym "certified" (keys results)])
        results))))

(defn update-foreign-namespace-certification
  "Updates the source file of a foreign namespace with certification metadata.
   Takes the namespace symbol and the certification results map."
  [ns-sym results]
  (if (every? #(not (false? (:pass? %))) (vals results))
    (let [path (str (u/get-gcp-repo-root) "/packages/global/src/" (string/replace (name ns-sym) #"\." "/") ".clj")
          source (slurp path)
          updated-source (u/update-ns-metadata source :gcp.dev/certification results)]
      (spit path updated-source)
      (tel/log! :info ["Updated source file" path "with certification metadata"])
      results)
    (do
      (tel/log! :error ["Certification failed for some types" (filter (comp false? :pass? val) results)])
      (throw (ex-info "Certification Failed" {:results results})))))
