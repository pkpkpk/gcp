(ns gcp.build.gate
  "Composite-hash release gating and clean child-JVM unit test execution.

   Stamps passing :unit / :cloud test results under dev/state/<pkg>/test-stamp.edn,
   keyed by a composite hash covering:
     - package src/bindings, src/custom, src/main (facade + core), resources (discovery.edn), deps.edn
     - gcp.global / gcp.dwim source hash
     - declared Google SDK version"
  (:require
    [clojure.edn :as edn]
    [clojure.java.io :as io]
    [clojure.pprint :as pprint]
    [clojure.string :as string]
    [clojure.tools.build.api :as b]
    [gcp.build.core :as core]
    [gcp.build.global :as build-global]
    [gcp.build.publishability :as pub]
    [gcp.dev.pkg :as p]
    [gcp.dev.pkg.sync :as sync]
    [gcp.dev.toolchain.emit.facade :as facade]
    [gcp.dev.util :as u])
  (:import
    (java.io File)
    (java.nio.file Files)
    (java.nio.file.attribute FileAttribute)))

(def ^:private result-marker "__GCP_TEST_RESULT__")

(defn test-ns-for-pkg
  "Returns the canonical test runner namespace symbol for `pkg` (gcp.<pkg>.tests)."
  [pkg]
  (symbol (str (name (:name pkg)) ".tests")))

(defn composite-hash
  "Computes the composite hash across package sources (facade + core + custom + bindings +
   resources + deps.edn), gcp.global/dwim, any sibling :local/root packages, and SDK version."
  [pkg]
  (let [deps-file      (io/file (:package-root pkg) "deps.edn")
        deps-map       (edn/read-string (slurp deps-file))
        pkg-hash       (core/current-hash pkg deps-map)
        glob-hash      (build-global/current-hash)
        sdk-ver        (sync/deps-sdk-version pkg)
        sibling-pairs  (core/sibling-packages pkg deps-map)
        sibling-hashes (when (seq sibling-pairs)
                         (into (sorted-map)
                               (map (fn [[_ spkg]]
                                      (let [sdeps (edn/read-string (slurp (io/file (:package-root spkg) "deps.edn")))]
                                        [(:name spkg) (core/current-hash spkg sdeps)])))
                               sibling-pairs))
        hash-input     (cond-> {:pkg-hash    pkg-hash
                                :global-hash glob-hash
                                :sdk-version sdk-ver}
                         sibling-hashes (assoc :sibling-hashes sibling-hashes))]
    (cond-> {:hash        (u/hasch hash-input)
             :pkg-hash    pkg-hash
             :global-hash glob-hash
             :sdk-version sdk-ver}
      sibling-hashes (assoc :sibling-hashes sibling-hashes))))

(defn ^File stamp-file
  "Returns dev/state/<pkg>/test-stamp.edn."
  [pkg]
  (io/file (:state-root pkg) "test-stamp.edn"))

(defn read-stamp
  "Reads dev/state/<pkg>/test-stamp.edn, or returns {} when absent."
  [pkg]
  (let [^File f (stamp-file pkg)]
    (if (.exists f)
      (or (edn/read-string (slurp f)) {})
      {})))

(defn write-stamp!
  "Records a test suite result map under `suite` (:unit or :cloud) in dev/state/<pkg>/test-stamp.edn."
  [pkg suite entry]
  (let [^File f  (stamp-file pkg)
        existing (read-stamp pkg)
        updated  (assoc existing suite entry)]
    (io/make-parents f)
    (with-open [w (io/writer f)]
      (binding [*print-namespace-maps* false]
        (pprint/pprint updated w)))
    updated))

(defn optional-dep-namespaces
  "Returns the set of namespace symbols declared as requiring optional deps on `pkg`."
  [pkg]
  (into #{} (mapcat :for) (:optional-deps pkg)))

(defn- build-test-basis
  [pkg]
  (let [pkg-root     (:package-root pkg)
        deps-file    (io/file pkg-root "deps.edn")
        deps-map     (edn/read-string (slurp deps-file))
        test-alias   (get-in deps-map [:aliases :test])
        extra-paths  (:extra-paths test-alias)
        extra-deps   (:extra-deps test-alias)
        abs-paths    (mapv #(.getPath (io/file pkg-root %))
                           (distinct (concat (vec (:paths deps-map))
                                             (or (seq extra-paths) ["test"])
                                             ["test"])))
        test-proj    (-> deps-map
                         (assoc :paths abs-paths)
                         (update :deps merge extra-deps)
                         (update :deps assoc 'org.clojure/clojure {:mvn/version "1.12.0"}))]
    (b/create-basis {:project test-proj :dir (.getPath pkg-root) :user nil})))

(defn- parse-result-line
  [out]
  (when out
    (when-let [line (last (filter #(string/starts-with? % result-marker)
                                  (string/split-lines out)))]
      (try
        (edn/read-string (subs line (count result-marker)))
        (catch Exception _ nil)))))

(defn run-unit-tests!
  "Executes `gcp.<pkg>.tests/run-unit-tests` (falling back to `clojure.test/run-tests`)
   in a clean isolated child JVM pinned to Clojure 1.12.0 (`:user nil`) using only the
   package's deps.edn + \"test\" path, with `g/*strict-mode*` bound to `:throw`.
   Persists the :unit pass stamp in dev/state/<pkg>/test-stamp.edn on success."
  [pkg-or-key]
  (let [pkg       (if (map? pkg-or-key) pkg-or-key (p/as-pkg pkg-or-key))
        test-ns   (test-ns-for-pkg pkg)
        hash-info (composite-hash pkg)
        basis     (build-test-basis pkg)
        expr      (str "(do "
                       "(require 'clojure.test 'gcp.global 'gcp.dwim '" test-ns ") "
                       "(gcp.global/verify-registry!) "
                       "(gcp.dwim/verify-commands!) "
                       "(binding [gcp.global/*strict-mode* :throw] "
                       "(let [r (if-let [f (resolve '" test-ns "/run-unit-tests)] "
                       "(f) "
                       "(clojure.test/run-tests '" test-ns "))] "
                       "(println \"" result-marker "\" (pr-str r)) "
                       "(shutdown-agents) "
                       "(System/exit (if (and (zero? (:fail r 1)) (zero? (:error r 1))) 0 1)))))")
        cmd       (b/java-command {:basis     basis
                                   :main      'clojure.main
                                   :main-args ["-e" expr]})
        proc      (b/process (assoc cmd :out :capture :err :capture))
        exit      (:exit proc)
        res       (parse-result-line (:out proc))
        passed?   (and (zero? exit)
                       (map? res)
                       (zero? (:fail res 1))
                       (zero? (:error res 1)))
        entry     (cond-> (merge hash-info
                                 {:test-ns   test-ns
                                  :passed?   passed?
                                  :exit      exit
                                  :timestamp (str (java.time.Instant/now))})
                    (map? res) (assoc :summary res))]
    (when passed?
      (write-stamp! pkg :unit entry))
    (cond-> entry
      (not passed?) (assoc :out (:out proc)
                           :err (:err proc)))))

(defn verify-clean-classpath!
  "Verifies primary facades/namespaces require cleanly using ONLY base packages/<pkg>/deps.edn
   (zero :aliases :test :extra-deps, zero test/ path, :user nil) and asserts none of the
   package's optional-dep namespaces are loaded."
  [pkg-or-key & [{:keys [namespaces]}]]
  (let [t0        (System/nanoTime)
        pkg       (if (map? pkg-or-key) pkg-or-key (p/as-pkg pkg-or-key))
        pkg-root  (:package-root pkg)
        deps-map  (edn/read-string (slurp (io/file pkg-root "deps.edn")))
        abs-paths (mapv #(.getPath (io/file pkg-root %)) (:paths deps-map))
        proj      (-> (dissoc deps-map :aliases)
                      (assoc :paths abs-paths)
                      (update :deps assoc 'org.clojure/clojure {:mvn/version "1.12.0"}))
        opt-nss   (optional-dep-namespaces pkg)
        req-nss   (vec (or (seq namespaces)
                           (remove opt-nss
                                   (distinct (concat (map :facade-ns (:facades pkg))
                                                     (:main-namespaces pkg))))))
        basis     (b/create-basis {:project proj :dir (.getPath pkg-root) :user nil})
        expr      (str "(do "
                       "(doseq [n '" (pr-str req-nss) "] (require n)) "
                       "(let [loaded (loaded-libs) "
                       "      leaked (vec (sort (filter loaded '" (pr-str (vec (sort opt-nss))) ")))] "
                       "  (println \"" result-marker "\" (pr-str {:loaded-ok? (empty? leaked) :leaked leaked})) "
                       "  (shutdown-agents) "
                       "  (System/exit (if (empty? leaked) 0 1))))")
        cmd       (b/java-command {:basis     basis
                                   :main      'clojure.main
                                   :main-args ["-e" expr]})
        proc      (b/process (assoc cmd :out :capture :err :capture))
        exit      (:exit proc)
        res       (parse-result-line (:out proc))
        passed?   (and (zero? exit) (true? (:loaded-ok? res)))]
    (cond-> {:package              (:name pkg)
             :passed?              passed?
             :required-ns          req-nss
             :excluded-optional-ns (vec (sort opt-nss))
             :duration-ms          (long (/ (- (System/nanoTime) t0) 1000000))}
      (seq (:leaked res)) (assoc :leaked (:leaked res))
      (not passed?)       (assoc :exit exit :out (:out proc) :err (:err proc)))))

(defn run-global-unit-tests!
  "Runs all unit test namespaces in packages/global/test/ in a clean isolated
   Clojure 1.12.0 child JVM (:user nil) with g/*strict-mode* bound to :throw."
  []
  (let [t0        (System/nanoTime)
        root      build-global/package-root
        deps-map  (edn/read-string (slurp (io/file root "deps.edn")))
        abs-paths (mapv #(.getPath (io/file root %))
                        (distinct (conj (vec (:paths deps-map)) "test")))
        test-proj (-> deps-map
                      (assoc :paths abs-paths)
                      (update :deps assoc 'org.clojure/clojure {:mvn/version "1.12.0"}))
        basis     (b/create-basis {:project test-proj :dir (.getPath root) :user nil})
        test-nss  ['gcp.aot-test
                   'gcp.global-strict-test
                   'gcp.dwim-test
                   'gcp.global.operation-future-test
                   'gcp.global.anonymize-test
                   'gcp.global.discovery-test
                   'gcp.global.helpers-and-lifecycle-test]
        expr      (str "(do "
                       "(require 'clojure.test 'gcp.global 'gcp.dwim) "
                       "(doseq [n '" (pr-str test-nss) "] (require n)) "
                       "(binding [gcp.global/*strict-mode* :throw] "
                       "  (let [r (apply clojure.test/run-tests '" (pr-str test-nss) ")] "
                       "    (println \"" result-marker "\" (pr-str r)) "
                       "    (shutdown-agents) "
                       "    (System/exit (if (and (zero? (:fail r 1)) (zero? (:error r 1))) 0 1)))))")
        cmd       (b/java-command {:basis     basis
                                   :main      'clojure.main
                                   :main-args ["-e" expr]})
        proc      (b/process (assoc cmd :out :capture :err :capture))
        exit      (:exit proc)
        res       (parse-result-line (:out proc))
        passed?   (and (zero? exit)
                       (map? res)
                       (zero? (:fail res 1))
                       (zero? (:error res 1)))]
    (cond-> {:package     :global
             :passed?     passed?
             :exit        exit
             :test-ns     test-nss
             :duration-ms (long (/ (- (System/nanoTime) t0) 1000000))}
      (map? res)    (assoc :summary res)
      (not passed?) (assoc :out (:out proc) :err (:err proc)))))

(defn verify-aot!
  "Smoke-tests downstream consumer AOT compilation (`tools.build/compile-clj`) for a package
   (or `:global`) in a clean isolated basis (`:user nil`) into a temporary class-dir that is
   deleted on completion. By default excludes namespaces requiring optional deps so base
   deps.edn stays self-contained; pass {:include-optional-deps? true} to merge :aliases :test
   :extra-deps and compile optional aux namespaces too."
  [pkg-or-key & [{:keys [ns-compile include-optional-deps?]
                  :or   {include-optional-deps? false}}]]
  (let [t0          (System/nanoTime)
        global?     (= :global pkg-or-key)
        pkg         (when-not global?
                      (if (map? pkg-or-key) pkg-or-key (p/as-pkg pkg-or-key)))
        pkg-name    (if global? :global (:name pkg))
        ^File root  (if global? build-global/package-root (:package-root pkg))
        deps-map    (edn/read-string (slurp (io/file root "deps.edn")))
        extra-deps  (when (and (not global?) include-optional-deps?)
                      (get-in deps-map [:aliases :test :extra-deps]))
        abs-paths   (mapv #(.getPath (io/file root %)) (:paths deps-map))
        proj        (cond-> (assoc deps-map :paths abs-paths)
                      (not global?)
                      (-> (update :deps merge extra-deps)
                          (update :deps assoc 'org.clojure/clojure {:mvn/version "1.12.0"})))
        opt-nss     (if global? #{} (optional-dep-namespaces pkg))
        default-nss (if global?
                      ['gcp.global 'gcp.dwim 'gcp.global.discovery
                       'gcp.global.anonymize 'gcp.global.util 'gcp.global.manifest]
                      (distinct (concat (:main-namespaces pkg)
                                        (map :facade-ns (:facades pkg)))))
        skipped-opt (if (or (seq ns-compile) include-optional-deps?)
                      []
                      (vec (sort (filter opt-nss default-nss))))
        target-ns   (vec (or (seq ns-compile)
                             (if include-optional-deps?
                               default-nss
                               (remove opt-nss default-nss))))
        tmp-dir     (str (Files/createTempDirectory
                           "gcp-verify-aot"
                           (into-array FileAttribute [])))]
    (try
      (let [basis (b/create-basis {:project proj :dir (.getPath root) :user nil})]
        (b/compile-clj {:basis      basis
                        :src-dirs   abs-paths
                        :class-dir  tmp-dir
                        :ns-compile target-ns})
        (cond-> {:package                pkg-name
                 :passed?                true
                 :include-optional-deps? (boolean include-optional-deps?)
                 :compiled-ns            target-ns
                 :class-files            (count (filter #(.isFile ^File %) (file-seq (io/file tmp-dir))))
                 :duration-ms            (long (/ (- (System/nanoTime) t0) 1000000))}
          (seq skipped-opt) (assoc :skipped-optional-ns skipped-opt)))
      (catch Throwable t
        (cond-> {:package                pkg-name
                 :passed?                false
                 :include-optional-deps? (boolean include-optional-deps?)
                 :compiled-ns            target-ns
                 :error                  (or (ex-message t) (str t))
                 :duration-ms            (long (/ (- (System/nanoTime) t0) 1000000))}
          (seq skipped-opt) (assoc :skipped-optional-ns skipped-opt)))
      (finally
        (b/delete {:path tmp-dir})))))

(defn- pkg-key-for
  [pkg]
  (some (fn [[k v]] (when (= (:name v) (:name pkg)) k))
        (p/packages)))

(defn run-publishability-judge!
  "Runs the cached Layer 2 gemini-decision-1 publishability judge for `pkg-or-key`.
   Reuses existing passing stamp when composite-hash matches unless :force? true."
  [pkg-or-key & [{:keys [client force?]}]]
  (let [pkg       (if (map? pkg-or-key) pkg-or-key (p/as-pkg pkg-or-key))
        pkg-key   (pkg-key-for pkg)
        hash-info (composite-hash pkg)
        expected  (:hash hash-info)
        stamp     (read-stamp pkg)]
    (if (and (not force?) (pub/judge-stamp-fresh? stamp expected))
      (assoc (:publishability stamp) :cached? true)
      (let [entry (merge hash-info
                         (pub/judge-package pkg hash-info {:client client :pkg-key pkg-key}))]
        (when (:passed? entry)
          (write-stamp! pkg :publishability entry))
        entry))))

(defn run-arity-fuzz!
  "Runs deep hash-stamped arity-fuzz certification for `pkg-or-key` and persists
   the :arity-fuzz stamp in dev/state/<pkg>/test-stamp.edn on pass."
  [pkg-or-key & [{:keys [trials seed] :or {trials 100 seed 1337}}]]
  (let [pkg        (if (map? pkg-or-key) pkg-or-key (p/as-pkg pkg-or-key))
        pkg-name   (name (:name pkg))
        short-name (last (string/split pkg-name #"\."))
        candidates [(symbol (str pkg-name ".tests.arity-fuzz"))
                    (symbol (str "gcp.dev.packages." short-name ".arity-fuzz"))]
        fuzz-ns    (some (fn [ns-sym]
                           (try
                             (require ns-sym)
                             (when (resolve (symbol (name ns-sym) "run-arity-fuzz!"))
                               ns-sym)
                             (catch Throwable _ nil)))
                         candidates)]
    (if-not fuzz-ns
      {:package (:name pkg) :skipped true :reason :no-arity-fuzz-ns}
      (let [hash-info (composite-hash pkg)
            runner    (resolve (symbol (name fuzz-ns) "run-arity-fuzz!"))
            summary   (runner {:trials trials :seed seed})
            passed?   (and (map? summary)
                           (zero? (:fail summary 1))
                           (zero? (:error summary 1)))
            entry     (merge hash-info
                             {:fuzz-ns   fuzz-ns
                              :trials    trials
                              :seed      seed
                              :passed?   passed?
                              :timestamp (str (java.time.Instant/now))
                              :summary   summary})]
        (when passed?
          (write-stamp! pkg :arity-fuzz entry))
        entry))))

(defn assert-tests-passed!
  "Throws ex-info if Layer 1 publishability lint fails, the package lacks a fresh passing
   :unit stamp matching the current composite hash (facade + core + custom + bindings +
   discovery.edn + global + SDK), or any declared facade is stale.
   Optionally checks :cloud, :publishability, and :arity-fuzz stamps when requested."
  [pkg & [{:keys [require-cloud? require-judge? require-arity-fuzz?]
           :or   {require-cloud? false require-judge? false require-arity-fuzz? false}}]]
  (pub/assert-lint-passed! pkg)
  (let [hash-info (composite-hash pkg)
        expected  (:hash hash-info)
        stamp     (read-stamp pkg)
        unit      (:unit stamp)
        pkg-key   (pkg-key-for pkg)]
    (when-not (and (map? unit) (:passed? unit))
      (throw (ex-info (str "No passing :unit test stamp for " (:name pkg)
                           ". Run (gcp.build.gate/run-unit-tests! " (pr-str (or pkg-key (:name pkg))) ").")
                      {:package (:name pkg)
                       :reason  :missing-unit-stamp
                       :stamp   unit})))
    (when (not= expected (:hash unit))
      (throw (ex-info (str "Stale :unit test stamp for " (:name pkg)
                           " (composite hash changed across facade/core/custom/bindings/global/SDK).")
                      {:package       (:name pkg)
                       :reason        :stale-unit-stamp
                       :expected-hash expected
                       :stamp-hash    (:hash unit)})))
    (when (and pkg-key (seq (:facades pkg)))
      (let [stale-facades (facade/package-facades-stale? pkg-key)]
        (when stale-facades
          (throw (ex-info (str "Stale facade(s) detected for " (:name pkg))
                          {:package       (:name pkg)
                           :reason        :stale-facades
                           :stale-facades stale-facades})))))
    (when require-cloud?
      (let [cloud (:cloud stamp)]
        (when-not (and (map? cloud) (:passed? cloud) (= expected (:hash cloud)))
          (throw (ex-info (str "Missing or stale :cloud test stamp for " (:name pkg))
                          {:package       (:name pkg)
                           :reason        :stale-cloud-stamp
                           :expected-hash expected
                           :stamp-hash    (:hash cloud)})))))
    (when require-judge?
      (when-not (pub/judge-stamp-fresh? stamp expected)
        (throw (ex-info (str "Missing or stale :publishability judge stamp for " (:name pkg)
                             ". Run (gcp.build.gate/run-publishability-judge! " (pr-str (or pkg-key (:name pkg))) ").")
                        {:package       (:name pkg)
                         :reason        :stale-publishability-stamp
                         :expected-hash expected
                         :stamp-hash    (get-in stamp [:publishability :hash])}))))
    (when require-arity-fuzz?
      (let [af (:arity-fuzz stamp)]
        (when-not (and (map? af) (:passed? af) (= expected (:hash af)))
          (throw (ex-info (str "Missing or stale :arity-fuzz certification stamp for " (:name pkg)
                               ". Run (gcp.build.gate/run-arity-fuzz! " (pr-str (or pkg-key (:name pkg))) ").")
                          {:package       (:name pkg)
                           :reason        :stale-arity-fuzz-stamp
                           :expected-hash expected
                           :stamp-hash    (:hash af)})))))
    {:ok true :package (:name pkg) :hash expected}))
