(ns gcp.genai.cloud-test
  "Opt-in live cloud smoke tests for gcp.genai (requires API key/creds and network)."
  (:require
   [clojure.test :refer [deftest is testing]]
   [gcp.genai :as genai]
   [gcp.genai.batches :as batches]
   [gcp.genai.decisions :as decisions]))

(deftest list-models-smoke-test
  (testing "list-models returns at least one model"
    (let [ms (vec (take 3 (genai/list-models)))]
      (is (seq ms))
      (is (string? (:name (first ms)))))))

(deftest generate-content-smoke-test
  (testing "generate-content works on gemini-3.5-flash-lite"
    (let [resp (genai/generate-content "gemini-3.5-flash-lite" "Reply with the single word OK.")]
      (is (map? resp))
      (is (seq (get-in resp [:candidates 0 :content :parts]))))))

(deftest decisions-create-smoke-test
  (testing "decisions/create works on /v1beta with gemini-decision-1"
    (let [resp (decisions/create
                 (genai/client)
                 {:model     "gemini-decision-1"
                  :input     "Deletes a Cloud Storage bucket permanently."
                  :questions {:destructive
                              {:type         "noul"
                               :instructions "Is this operation destructive?"
                               :criteria     {:trueDescription  "Deletes or destroys data."
                                              :falseDescription "Read-only or safe."}}}}
                 {:api-version "v1beta"})]
      (is (map? resp))
      (is (map? (:answers resp)))
      (is (>= (double (get-in resp [:answers :destructive :noul] 0.0)) 0.5)))))

(deftest batches-list-smoke-test
  (testing "batches/list returns a lazy sequence"
    (let [bs (doall (take 3 (batches/list)))]
      (is (sequential? bs)))))
