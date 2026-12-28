(ns gcp.dev.packages.bigquery.arity-fuzz
  (:require
   [clojure.test :refer [deftest is testing]]
   [clojure.test.check :as tc]
   [clojure.test.check.generators :as gen]
   [clojure.test.check.properties :as prop]
   [gcp.bigquery.core :as bqc]
   [gcp.dev.packages.bigquery.generators :as bqg]
   [gcp.dev.toolchain.fuzz.generators :as fg]
   [gcp.dwim :as dwim]
   [gcp.gen]
   [gcp.global :as g])
  (:import
   (com.google.cloud.bigquery BigQueryOptions)))

(defonce bq-instance (delay (BigQueryOptions/getDefaultInstance)))

(def registry
  {:gcp.bigquery/client               (fg/with-gen
                                        (get bqc/registry :gcp.bigquery/client)
                                        (gen/elements [@bq-instance
                                                       nil
                                                       {:projectId "foo"}
                                                       {:bigquery @bq-instance}
                                                       {:bigquery nil}
                                                       {:bigquery {:projectId "nested-foo"}}]))
   :gcp.bigquery/Field                (fg/with-gen (g/get-schema :gcp.bigquery/Field) (bqg/field-generator))
   :gcp.bigquery/Range                (fg/with-gen (g/get-schema :gcp.bigquery/Range) (bqg/range-generator))
   :gcp.bigquery.custom/RangeSequence (fg/with-gen (g/get-schema :gcp.bigquery.custom/RangeSequence) (bqg/range-sequence-generator))})

(defn generator
  [schema]
  (binding [g/*registry* (fg/test-registry registry)]
    (let [schema (g/schema schema)]
      (println schema)
      (gcp.gen/generator schema {:gen/elements 3}))))

(defn- normalize-property
  [op f raw-schema]
  (binding [g/*registry* (fg/test-registry registry)]
    (let [arity-schema (g/schema raw-schema)]
      (prop/for-all [argv (gcp.gen/generator arity-schema {:gen/elements 3})]
        (let [normalized (try
                           (f (vec argv))
                           (catch Exception e
                             (throw (ex-info "error normalizing generated argv"
                                             {:arity                 (count argv)
                                              :argv                  (vec argv)
                                              :raw-arity-schema      raw-schema
                                              :compiled-arity-schema arity-schema}
                                             e))))]
          (and
            (= op (:op normalized))
            (g/valid? op normalized)))))))

(def ^:dynamic *trials*
  "Number of test.check trials per arity."
  20)

(def ^:dynamic *seed*
  "Optional deterministic seed for test.check runs."
  nil)

(defn do-proptest
  [{:keys [op arities f]}]
  (testing op
    (loop [ks (sort (keys arities))]
      (if-let [k (first ks)]
        (when (testing (str op " arity " k)
                (let [raw-schema (get arities k)
                      prop       (normalize-property op f raw-schema)
                      result     (if *seed*
                                   (tc/quick-check *trials* prop :seed *seed*)
                                   (tc/quick-check *trials* prop))]
                  (is (:pass? result) (pr-str result))))
          (Thread/sleep 100)
          (System/gc)
          (recur (rest ks)))
        (do
          (println "SUCCESS" op)
          true)))))

(deftest proptest
  (let [commands (dwim/discover-commands 'gcp.bigquery.core)]
    (loop [fixtures (map (fn [[_ {:keys [cmd impl arities]}]]
                           {:op cmd
                            :f (resolve impl)
                            :arities arities})
                         commands)]
      (when-let [fixture (first fixtures)]
        (when (do-proptest fixture)
          (Thread/sleep 1000)
          (System/gc)
          (recur (rest fixtures)))))))

(defn run-arity-fuzz!
  "Runs configurable arity-fuzz certification over gcp.bigquery.core commands.
   Defaults to deep certification (100 trials, deterministic seed 1337)."
  [& [{:keys [trials seed] :or {trials 100 seed 1337}}]]
  (binding [*trials* trials
            *seed*   seed]
    (let [res (atom {:test 0 :pass 0 :fail 0 :error 0 :type :summary})]
      (binding [clojure.test/*report-counters* (ref clojure.test/*initial-report-counters*)]
        (clojure.test/test-vars [#'proptest])
        (reset! res (assoc @clojure.test/*report-counters*
                           :type :summary
                           :trials trials
                           :seed seed)))
      @res)))

(comment
  (do (require :reload 'gcp.dev.packages.bigquery.arity-fuzz) (in-ns 'gcp.dev.packages.bigquery.arity-fuzz))
  (gen/generate [:altn [:two-strings [:catn [:project :string] [:dataset :string]]]])
  (proptest))
