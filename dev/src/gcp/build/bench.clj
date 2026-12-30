(ns gcp.build.bench
  "Hygienic clean child-JVM cold-start and memory benchmark runner.

   Reuses the isolated tools.build (b/create-basis, b/java-command, b/process,
   temporary b/compile-clj class-dir) pattern from gcp.build.gate to capture
   noise-free cold-start latency, classloading deltas, post-GC memory footprint,
   and gcp.global/*registry* structural attribution."
  (:require
    [clojure.edn :as edn]
    [clojure.java.io :as io]
    [clojure.pprint :as pprint]
    [clojure.string :as string]
    [clojure.tools.build.api :as b]
    [gcp.build.global :as build-global]
    [gcp.dev.pkg :as p]
    [gcp.dev.pkg.git :as git]
    [gcp.dev.pkg.layout :as layout])
  (:import
    (java.io File)
    (java.nio.file Files)
    (java.nio.file.attribute FileAttribute)
    (java.time Instant ZoneOffset)
    (java.time.format DateTimeFormatter)))

(def ^:private result-marker "__GCP_BENCH_RESULT__")

(def default-jvm-opts
  ["-Xms512m" "-Xmx512m" "-XX:+UseG1GC"])

(def benchmarks-dir
  (io/file layout/state-root "benchmarks"))

(defn- pkg-root-for
  ^File [pkg-key]
  (if (= :global pkg-key)
    build-global/package-root
    (:package-root (p/as-pkg pkg-key))))

(defn- resolve-local-roots
  "Rewrites relative :local/root entries in deps map to canonical absolute paths
   relative to pkg-root so merged multi-package bases resolve cleanly."
  [deps-map ^File pkg-root]
  (into {}
        (map (fn [[lib coord]]
               (if-let [lr (and (map? coord) (:local/root coord))]
                 (let [f (io/file lr)
                       abs (if (.isAbsolute f)
                             (.getCanonicalPath f)
                             (.getCanonicalPath (io/file pkg-root lr)))]
                   [lib (assoc coord :local/root abs)])
                 [lib coord])))
        deps-map))

(defn project-spec
  "Builds a merged tools.build project map and absolute src-dirs vector for `pkg-keys`."
  [pkg-keys & [{:keys [aot-dir]}]]
  (assert (seq pkg-keys) "pkg-keys must be non-empty")
  (let [specs (mapv (fn [k]
                      (let [^File root (pkg-root-for k)
                            deps-map   (edn/read-string (slurp (io/file root "deps.edn")))
                            abs-paths  (mapv #(.getCanonicalPath (io/file root %)) (:paths deps-map))
                            abs-deps   (resolve-local-roots (:deps deps-map) root)]
                        {:paths abs-paths :deps abs-deps}))
                    pkg-keys)
        ;; Never include gcp/global as a local/root dep if :global itself is in pkg-keys.
        has-global? (some #{:global} pkg-keys)
        src-dirs    (vec (distinct (mapcat :paths specs)))
        merged-deps (cond-> (reduce merge {} (map :deps specs))
                      has-global? (dissoc 'gcp/global)
                      true (assoc 'org.clojure/clojure {:mvn/version "1.12.0"}))
        paths       (cond->> src-dirs
                      aot-dir (into [aot-dir]))]
    {:proj     {:paths paths :deps merged-deps}
     :src-dirs src-dirs}))

(defn build-basis
  "Creates an isolated tools.build basis (:user nil) for `pkg-keys`."
  [pkg-keys & [opts]]
  (let [{:keys [proj]} (project-spec pkg-keys opts)]
    (b/create-basis {:project proj :user nil})))

(defn prepare-aot!
  "Compiles `target-nss` (and gcp.global) into a temporary directory under dev/target/
   via b/compile-clj (keeping :paths inside the project so tools.deps emits no external-path warning).
   Caller is responsible for deleting :aot-dir in a finally block."
  [basis src-dirs target-nss]
  (let [base-dir (doto (io/file layout/gcp-repo-root "dev/target") .mkdirs)
        tmp-dir  (str (Files/createTempDirectory
                        (.toPath base-dir)
                        "gcp-bench-aot-"
                        (into-array FileAttribute [])))
        ns-list  (vec (distinct (cons 'gcp.global target-nss)))
        t0       (System/nanoTime)]
    (try
      (b/compile-clj {:basis      basis
                      :src-dirs   src-dirs
                      :class-dir  tmp-dir
                      :ns-compile ns-list})
      (let [compile-ms (/ (double (- (System/nanoTime) t0)) 1e6)
            cls-count  (count (filter #(.isFile ^File %) (file-seq (io/file tmp-dir))))]
        {:aot-dir        tmp-dir
         :aot-compile-ms compile-ms
         :class-files    cls-count
         :compiled-ns    ns-list})
      (catch Throwable t
        (b/delete {:path tmp-dir})
        (throw t)))))

(defn- bench-expr
  "Generates the Clojure source expression evaluated in each isolated child JVM."
  [target-nss]
  (let [quoted-nss (mapv #(list 'quote %) target-nss)]
    (pr-str
      `(do
         (let [rt#       (java.lang.management.ManagementFactory/getRuntimeMXBean)
               cl#       (java.lang.management.ManagementFactory/getClassLoadingMXBean)
               mem#      (java.lang.management.ManagementFactory/getMemoryMXBean)
               t0-boot#  (double (.getUptime rt#))
               cl-0#     (.getLoadedClassCount cl#)
               g-start#  (System/nanoTime)
               _#        (require '~'gcp.global)
               t1-glob#  (/ (double (- (System/nanoTime) g-start#)) 1e6)
               cl-1#     (.getLoadedClassCount cl#)
               t-start#  (System/nanoTime)
               _#        (doseq [n# ~quoted-nss]
                           (when (not= n# '~'gcp.global)
                             (require n#)))
               t2-tgt#   (/ (double (- (System/nanoTime) t-start#)) 1e6)
               cl-2#     (.getLoadedClassCount cl#)
               libs#     (loaded-libs)
               malli-edn?# (contains? libs# '~'malli.edn)
               sci-core?#  (contains? libs# '~'sci.core)
               libs-cnt#   (count libs#)
               _#        (dotimes [_# 3] (System/gc) (Thread/sleep 50))
               to-mb#    (fn [bytes#] (/ (double bytes#) (* 1024.0 1024.0)))
               heap-mb#  (to-mb# (.getUsed (.getHeapMemoryUsage mem#)))
               nheap-mb# (to-mb# (.getUsed (.getNonHeapMemoryUsage mem#)))
               pools#    (into {}
                               (map (fn [^java.lang.management.MemoryPoolMXBean p#]
                                      [(.getName p#) (to-mb# (.getUsed (.getUsage p#)))]))
                               (java.lang.management.ManagementFactory/getMemoryPoolMXBeans))
               old-gen#  (some (fn [[k# v#]] (when (clojure.string/includes? k# "Old Gen") v#)) pools#)
               meta-mb#  (some (fn [[k# v#]] (when (= k# "Metaspace") v#)) pools#)
               ccs-mb#   (some (fn [[k# v#]] (when (= k# "Compressed Class Space") v#)) pools#)
               all-sch#  ((resolve '~'gcp.global/get-all-schemas))
               doc-ks#   #{:doc :getter-doc :setter-doc}
               walk-fn#  (fn ~'walk-node [acc# x#]
                           (cond
                             (and (map? x#) (not (record? x#)))
                             (reduce-kv
                               (fn [a# k# v#]
                                 (let [a1# (if (and (keyword? k#)
                                                    (contains? doc-ks# k#)
                                                    (string? v#))
                                             (update a# :doc-bytes + (alength (.getBytes ^String v# "UTF-8")))
                                             a#)
                                       a2# (if (and (keyword? k#)
                                                    (= "gen" (namespace k#)))
                                             (update a1# :gen-props inc)
                                             a1#)]
                                   (~'walk-node a2# v#)))
                               acc#
                               x#)
                             (or (vector? x#) (list? x#) (seq? x#) (set? x#))
                             (reduce ~'walk-node acc# x#)
                             :else acc#))
               gcp-cnt#  (count (filter (fn [[k# _#]]
                                          (and (keyword? k#)
                                               (some-> (namespace k#) (clojure.string/starts-with? "gcp."))))
                                        all-sch#))
               attr#     (reduce walk-fn# {:doc-bytes 0 :gen-props 0} (vals all-sch#))
               res#      {:t0-boot-ms                t0-boot#
                          :t1-global-ms              t1-glob#
                          :t2-target-ms              t2-tgt#
                          :total-ms                  (+ t0-boot# t1-glob# t2-tgt#)
                          :malli-edn-loaded?         malli-edn?#
                          :sci-core-loaded?          sci-core?#
                          :loaded-libs-count         libs-cnt#
                          :heap-used-mb              heap-mb#
                          :non-heap-used-mb          nheap-mb#
                          :old-gen-used-mb           old-gen#
                          :metaspace-used-mb         meta-mb#
                          :compressed-class-space-mb ccs-mb#
                          :classes-before-global     cl-0#
                          :classes-after-global      cl-1#
                          :classes-after-target      cl-2#
                          :classes-delta-global      (- cl-1# cl-0#)
                          :classes-delta-target      (- cl-2# cl-1#)
                          :registry-schema-count     (count all-sch#)
                          :registry-gcp-schema-count gcp-cnt#
                          :registry-doc-utf8-bytes   (:doc-bytes attr#)
                          :registry-gen-props-count  (:gen-props attr#)}]
           (println ~result-marker (pr-str res#))
           (shutdown-agents)
           (System/exit 0))))))

(defn- parse-result-line
  [out]
  (when out
    (when-let [line (last (filter #(string/starts-with? % result-marker)
                                  (string/split-lines out)))]
      (edn/read-string (string/trim (subs line (count result-marker)))))))

(defn run-single-iteration
  "Executes one fresh isolated child JVM measurement against `basis`."
  [basis target-nss & [{:keys [jvm-opts verify-schemas?]
                        :or   {jvm-opts default-jvm-opts
                               verify-schemas? false}}]]
  (let [expr      (bench-expr target-nss)
        full-opts (conj (vec jvm-opts)
                        (str "-Dgcp.verify.schemas=" (boolean verify-schemas?)))
        cmd       (b/java-command {:basis     basis
                                   :java-opts full-opts
                                   :main      'clojure.main
                                   :main-args ["-e" expr]})
        proc      (b/process (assoc cmd :out :capture :err :capture))
        exit      (:exit proc)]
    (when-not (zero? exit)
      (throw (ex-info "Benchmark child JVM failed"
                      {:exit       exit
                       :target-nss target-nss
                       :out        (:out proc)
                       :err        (:err proc)})))
    (or (parse-result-line (:out proc))
        (throw (ex-info "Benchmark child JVM did not emit result marker"
                        {:target-nss target-nss
                         :out        (:out proc)
                         :err        (:err proc)})))))

(defn- round2 [x]
  (when (number? x)
    (/ (Math/round (* (double x) 100.0)) 100.0)))

(defn- percentile
  [sorted-vals p]
  (when (seq sorted-vals)
    (let [n   (count sorted-vals)
          idx (* p (dec n))
          lo  (int (Math/floor idx))
          hi  (int (Math/ceil idx))
          f   (- idx lo)]
      (if (= lo hi)
        (double (nth sorted-vals lo))
        (+ (* (- 1.0 f) (double (nth sorted-vals lo)))
           (* f (double (nth sorted-vals hi))))))))

(defn stats
  "Computes {:median :p95 :iqr :min :max} rounded to 2 decimals."
  [xs]
  (let [sv (vec (sort (filter number? xs)))]
    (when (seq sv)
      (let [q1 (percentile sv 0.25)
            q3 (percentile sv 0.75)]
        {:median (round2 (percentile sv 0.5))
         :p95    (round2 (percentile sv 0.95))
         :iqr    (round2 (- q3 q1))
         :min    (round2 (first sv))
         :max    (round2 (last sv))}))))

(def ^:private numeric-summary-keys
  [:t0-boot-ms
   :t1-global-ms
   :t2-target-ms
   :total-ms
   :old-gen-used-mb
   :heap-used-mb
   :non-heap-used-mb
   :metaspace-used-mb
   :compressed-class-space-mb])

(def ^:private deterministic-keys
  [:malli-edn-loaded?
   :sci-core-loaded?
   :loaded-libs-count
   :classes-before-global
   :classes-after-global
   :classes-after-target
   :classes-delta-global
   :classes-delta-target
   :registry-schema-count
   :registry-gcp-schema-count
   :registry-doc-utf8-bytes
   :registry-gen-props-count])

(defn summarize-samples
  "Aggregates N child-JVM iteration maps into median/p95/IQR + deterministic fields."
  [samples]
  (let [metrics (into {}
                      (keep (fn [k]
                              (when-let [s (stats (map k samples))]
                                [k s])))
                      numeric-summary-keys)
        det     (select-keys (last samples) deterministic-keys)]
    (merge det {:metrics metrics :samples samples})))

(defn bench-target!
  "Runs `iterations` (default 5) cold isolated child JVMs for the given target spec:
   {:id              keyword/string identifier
    :packages        vector of package keys (e.g. [:storage] or [:storage :bigquery])
    :target-nss      vector of namespace symbols to require
    :mode            :source-jar (default) or :aot
    :verify-schemas? boolean (default false)
    :iterations      integer (default 5)
    :jvm-opts        vector of JVM flags (default default-jvm-opts)}"
  [{:keys [id packages target-nss mode verify-schemas? iterations jvm-opts]
    :or   {mode            :source-jar
           verify-schemas? false
           iterations      5
           jvm-opts        default-jvm-opts}}]
  (assert (seq packages) "packages must be non-empty")
  (assert (seq target-nss) "target-nss must be non-empty")
  (let [{:keys [src-dirs]} (project-spec packages)
        base-basis         (build-basis packages)
        aot-info           (when (= mode :aot)
                             (prepare-aot! base-basis src-dirs target-nss))]
    (try
      (let [run-basis (if aot-info
                        (build-basis packages {:aot-dir (:aot-dir aot-info)})
                        base-basis)
            samples   (mapv (fn [_]
                              (run-single-iteration
                                run-basis
                                target-nss
                                {:jvm-opts        jvm-opts
                                 :verify-schemas? verify-schemas?}))
                            (range iterations))
            summary   (summarize-samples samples)]
        (cond-> (assoc summary
                       :id              id
                       :packages        (vec packages)
                       :target-nss      (vec target-nss)
                       :mode            mode
                       :verify-schemas? (boolean verify-schemas?)
                       :iterations      iterations
                       :jvm-opts        (vec jvm-opts))
          aot-info (assoc :aot (dissoc aot-info :aot-dir))))
      (finally
        (when-let [d (:aot-dir aot-info)]
          (b/delete {:path d}))))))

(defn- current-git-sha []
  (try
    (let [s (git/run-git-quiet layout/gcp-repo-root "rev-parse" "--short" "HEAD")]
      (if (string/blank? s) "unknown" s))
    (catch Exception _ "unknown")))

(defn save-snapshot!
  "Persists benchmark results EDN under pkpkpk/gcp/dev/state/benchmarks/."
  [results & [{:keys [label jvm-opts]
               :or   {label "baseline" jvm-opts default-jvm-opts}}]]
  (let [now      (Instant/now)
        ts-file  (.format (DateTimeFormatter/ofPattern "yyyyMMdd_HHmmss")
                          (.atZone now ZoneOffset/UTC))
        git-sha  (current-git-sha)
        filename (format "%s_%s_%s.edn" ts-file git-sha label)
        out-file (io/file benchmarks-dir filename)
        payload  {:timestamp   (str now)
                  :git-sha     git-sha
                  :jdk-version (System/getProperty "java.version")
                  :jdk-vendor  (System/getProperty "java.vendor")
                  :jvm-opts    (vec jvm-opts)
                  :results     (vec results)}]
    (io/make-parents out-file)
    (with-open [w (io/writer out-file)]
      (binding [*print-namespace-maps* false]
        (pprint/pprint payload w)))
    (.getAbsolutePath out-file)))
