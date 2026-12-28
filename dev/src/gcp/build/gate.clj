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
   resources + deps.edn), gcp.global/dwim, and SDK version."
  [pkg]
  (let [deps-file (io/file (:package-root pkg) "deps.edn")
        deps-map  (edn/read-string (slurp deps-file))
        pkg-hash  (core/current-hash pkg deps-map)
        glob-hash (build-global/current-hash)
        sdk-ver   (sync/deps-sdk-version pkg)]
    {:hash        (u/hasch {:pkg-hash    pkg-hash
                            :global-hash glob-hash
                            :sdk-version sdk-ver})
     :pkg-hash    pkg-hash
     :global-hash glob-hash
     :sdk-version sdk-ver}))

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

(defn- build-test-basis
  [pkg]
  (let [pkg-root  (:package-root pkg)
        deps-file (io/file pkg-root "deps.edn")
        deps-map  (edn/read-string (slurp deps-file))
        abs-paths (mapv #(.getPath (io/file pkg-root %))
                        (distinct (conj (vec (:paths deps-map)) "test")))
        test-proj (-> deps-map
                      (assoc :paths abs-paths)
                      (update :deps assoc 'org.clojure/clojure {:mvn/version "1.12.0"}))]
    (b/create-basis {:project test-proj :dir (.getPath pkg-root)})))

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
   in a clean isolated child JVM using only the package's deps.edn + \"test\" path.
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
                       "(let [r (if-let [f (resolve '" test-ns "/run-unit-tests)] "
                       "(f) "
                       "(clojure.test/run-tests '" test-ns "))] "
                       "(println \"" result-marker "\" (pr-str r)) "
                       "(shutdown-agents) "
                       "(System/exit (if (and (zero? (:fail r 1)) (zero? (:error r 1))) 0 1))))")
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

(defn verify-aot!
  "Smoke-tests downstream consumer AOT compilation (`tools.build/compile-clj`) for a package
   (or `:global`) in a clean isolated basis (`:user nil`) into a temporary class-dir that is
   deleted on completion. Returns {:package ... :passed? bool :compiled-ns [...] ...}."
  [pkg-or-key & [{:keys [ns-compile]}]]
  (let [t0         (System/nanoTime)
        global?    (= :global pkg-or-key)
        pkg        (when-not global?
                     (if (map? pkg-or-key) pkg-or-key (p/as-pkg pkg-or-key)))
        pkg-name   (if global? :global (:name pkg))
        ^File root (if global? build-global/package-root (:package-root pkg))
        deps-map   (edn/read-string (slurp (io/file root "deps.edn")))
        abs-paths  (mapv #(.getPath (io/file root %)) (:paths deps-map))
        proj       (cond-> (assoc deps-map :paths abs-paths)
                     (not global?)
                     (update :deps assoc 'org.clojure/clojure {:mvn/version "1.12.0"}))
        target-ns  (vec (or (seq ns-compile)
                            (if global?
                              ['gcp.global 'gcp.dwim 'gcp.global.discovery
                               'gcp.global.anonymize 'gcp.global.util 'gcp.global.manifest]
                              (distinct (concat (:main-namespaces pkg)
                                                (map :facade-ns (:facades pkg)))))))
        tmp-dir    (str (Files/createTempDirectory
                          "gcp-verify-aot"
                          (into-array FileAttribute [])))]
    (try
      (let [basis (b/create-basis {:project proj :dir (.getPath root) :user nil})]
        (b/compile-clj {:basis      basis
                        :src-dirs   abs-paths
                        :class-dir  tmp-dir
                        :ns-compile target-ns})
        {:package     pkg-name
         :passed?     true
         :compiled-ns target-ns
         :class-files (count (filter #(.isFile ^File %) (file-seq (io/file tmp-dir))))
         :duration-ms (long (/ (- (System/nanoTime) t0) 1000000))})
      (catch Throwable t
        {:package     pkg-name
         :passed?     false
         :compiled-ns target-ns
         :error       (or (ex-message t) (str t))
         :duration-ms (long (/ (- (System/nanoTime) t0) 1000000))})
      (finally
        (b/delete {:path tmp-dir})))))

(defn assert-tests-passed!
  "Throws ex-info if the package lacks a fresh passing :unit stamp matching the current
   composite hash (facade + core + custom + bindings + discovery.edn + global + SDK),
   or if any declared facade is stale. Optionally checks :cloud stamp when :require-cloud? true."
  [pkg & [{:keys [require-cloud?] :or {require-cloud? false}}]]
  (let [hash-info (composite-hash pkg)
        expected  (:hash hash-info)
        stamp     (read-stamp pkg)
        unit      (:unit stamp)
        pkg-key   (some (fn [[k v]] (when (= (:name v) (:name pkg)) k))
                        (p/packages))]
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
    {:ok true :package (:name pkg) :hash expected}))
