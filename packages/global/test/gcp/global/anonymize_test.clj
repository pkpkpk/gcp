(ns gcp.global.anonymize-test
  (:require
    [clojure.string :as string]
    [clojure.test :refer :all]
    [gcp.global :as g]
    [gcp.global.anonymize :as anon]
    [malli.core :as m])
  (:import
    (java.time Instant LocalDate)
    (java.util ArrayList UUID)))

(deftype SecretHolder [secret]
  Object
  (toString [_] (str "SECRET_TOSTRING:" secret)))

(def canary-secrets
  ["TOP_SECRET_PROJECT_ID"
   "SELECT * FROM pii.customers WHERE ssn = '123-45-6789'"
   "secret@example.com"
   "secretExtraKey"
   "secretParamKey"
   "secretParamVal"
   "SECRET_TOSTRING"
   "super-secret-kw"
   "super-secret-ns"])

(defn assert-no-secrets!
  [s]
  (doseq [secret canary-secrets]
    (is (not (string/includes? s secret))
        (str "Leaked secret substring: " secret))))

(deftest anonymize-non-leakage-and-allowlist-test
  (testing "strict allowlist scrubs all user data while preserving public schema keys and enum constants"
    (let [schema [:map
                  [:projectId :non-empty-string]
                  [:jobType [:enum "QUERY" "LOAD"]]
                  [:configuration
                   [:map
                    [:query :non-empty-string]
                    [:dryRun :boolean]
                    [:params [:map-of :string :non-empty-string]]
                    [:custom [:map-of :keyword :int]]]]
                  [:secretObj :any]]
          input  {:projectId     "TOP_SECRET_PROJECT_ID"
                  :jobType       "QUERY"
                  :secretExtraKey "secret@example.com"
                  :configuration {:query  "SELECT * FROM pii.customers WHERE ssn = '123-45-6789'"
                                  :dryRun true
                                  :params {"secretParamKey" "secretParamVal"}
                                  :custom {:super-secret-ns/super-secret-kw 987654}}
                  :secretObj     (->SecretHolder "TOP_SECRET_PROJECT_ID")}
          {:keys [value java-instance-paths]} (anon/anonymize schema input {:mopts (g/mopts)})
          rendered (pr-str value)]
      (assert-no-secrets! rendered)
      (is (contains? value :projectId))
      (is (= "QUERY" (:jobType value)))
      (is (= true (get-in value [:configuration :dryRun])))
      (is (= 1 (first (vals (get-in value [:configuration :custom])))))
      (is (contains? java-instance-paths [:secretObj]))
      (is (tagged-literal? (:secretObj value)))
      (is (= 'gcp/instance (:tag (:secretObj value)))))))

(deftest anonymize-constraint-preservation-test
  (testing "min/max string lengths, number bounds, regexes, empty string, lazy seqs, and cycles"
    (let [s-bounded [:string {:min 5 :max 10}]
          v-valid   (anon/anonymize-value s-bounded "abcdef" {:mopts (g/mopts)})
          v-short   (anon/anonymize-value s-bounded "ab" {:mopts (g/mopts)})
          v-long    (anon/anonymize-value s-bounded "abcdefghijkl" {:mopts (g/mopts)})
          v-empty   (anon/anonymize-value s-bounded "" {:mopts (g/mopts)})]
      (is (g/valid? s-bounded v-valid))
      (is (not (g/valid? s-bounded v-short)))
      (is (not (g/valid? s-bounded v-long)))
      (is (= "" v-empty)))

    (let [i-bounded [:int {:min 10 :max 20}]]
      (is (g/valid? i-bounded (anon/anonymize-value i-bounded 15 {:mopts (g/mopts)})))
      (is (= 9 (anon/anonymize-value i-bounded 3 {:mopts (g/mopts)})))
      (is (= 21 (anon/anonymize-value i-bounded 99 {:mopts (g/mopts)}))))

    (let [d-bounded [:double {:min 1.0 :max 5.0}]
          anon-d    (anon/anonymize-value d-bounded 3.14 {:mopts (g/mopts)})]
      (is (instance? Double anon-d))
      (is (g/valid? d-bounded anon-d)))

    (let [re-schema [:re #"^projects/[^/]+/topics/[^/]+$"]]
      (is (g/valid? re-schema (anon/anonymize-value re-schema "projects/secret-proj/topics/secret-topic" {:mopts (g/mopts)})))
      (let [bad (anon/anonymize-value re-schema "TOP_SECRET_PROJECT_ID" {:mopts (g/mopts)})]
        (is (not (string/includes? bad "TOP_SECRET_PROJECT_ID")))
        (is (not (g/valid? re-schema bad)))))

    (let [lazy-val (take 3 (iterate inc 100))]
      (is (not (realized? lazy-val)))
      (let [anon-lazy (anon/anonymize-value [:vector :int] lazy-val {:mopts (g/mopts)})]
        (is (not (realized? lazy-val)))
        (is (tagged-literal? anon-lazy))
        (is (= 'gcp/unrealized-lazy-seq (:tag anon-lazy)))))

    (let [cyclic (ArrayList.)]
      (.add cyclic "TOP_SECRET_PROJECT_ID")
      (.add cyclic cyclic)
      (let [anon-cyc (anon/anonymize-value :any cyclic {:mopts (g/mopts)})]
        (is (not (string/includes? (pr-str anon-cyc) "TOP_SECRET_PROJECT_ID")))
        (is (= 'gcp/instance (:tag anon-cyc)))))

    (let [anon-dates (anon/anonymize-value :any
                                           [(UUID/randomUUID)
                                            (Instant/now)
                                            (LocalDate/of 2026 12 8)]
                                           {:mopts (g/mopts)})]
      (is (= (UUID. 0 0) (first anon-dates)))
      (is (= Instant/EPOCH (second anon-dates)))
      (is (= (LocalDate/of 2020 1 1) (nth anon-dates 2))))))

(deftest anonymize-for-report-equivalence-test
  (testing "JobStatistics dry-run mismatch produces pruned, non-leaking, equivalent report"
    (let [schema [:map
                  [:jobId :non-empty-string]
                  [:statistics
                   [:map
                    [:creationTime :int]
                    [:startTime :int]
                    [:totalBytesProcessed :int]]]
                  [:optionalHuge {:optional true} [:vector :string]]]
          input  {:jobId        "TOP_SECRET_PROJECT_ID"
                  :statistics   {:creationTime        1733660000000
                                 :startTime           nil
                                 :totalBytesProcessed 42000}
                  :optionalHuge (vec (repeat 50 "SELECT * FROM pii.customers WHERE ssn = '123-45-6789'"))}
          exp    (g/explain schema input)
          report (anon/anonymize-for-report schema input exp {:mopts (g/mopts)})]
      (assert-no-secrets! (:anonymized-edn report))
      (is (true? (:equivalence-verified? report)))
      (is (not (contains? (:anonymized-value report) :optionalHuge)))
      (is (= [:statistics :startTime]
             (-> report :anon-explanation :errors first :in))))))
