(ns gcp.agentplatform.tests.cloud-tests
  "Cost-guarded live Agent Platform smoke test.
   - Read-only lists ($0): gated behind GCP_AGENTPLATFORM_CLOUD_TEST=1.
   - Ephemeral sandbox create/execute/delete: separately gated behind GCP_AGENTPLATFORM_RUN_SANDBOX=1."
  (:require
   [clojure.test :refer [deftest is testing]]
   [gcp.agentplatform :as ap]
   [gcp.agentplatform.aux :as aux]
   [gcp.agentplatform.sandbox-snapshots :as snapshots]
   [gcp.agentplatform.sandbox-templates :as templates]
   [gcp.agentplatform.sandboxes :as sandboxes]
   [gcp.global :as g]))

(def ^:dynamic *run-cloud-test?* nil)
(def ^:dynamic *run-sandbox-test?* nil)

(defn- env-project []
  (or (System/getenv "GOOGLE_CLOUD_PROJECT")
      (System/getenv "GCP_PROJECT")
      (System/getenv "GCP_TEST_PROJECT")
      (System/getenv "GCLOUD_PROJECT")
      "pkpkpk-505301"))

(defn- env-location []
  (or (System/getenv "GCP_TEST_LOCATION")
      "us-central1"))

(deftest agentplatform-readonly-smoke-test
  (if-not (or *run-cloud-test?* (= "1" (System/getenv "GCP_AGENTPLATFORM_CLOUD_TEST")))
    (testing "skipped (set GCP_AGENTPLATFORM_CLOUD_TEST=1 to enable)"
      (is true))
    (g/with-client [cli (ap/new-client {:project  (env-project)
                                        :location (env-location)})]
      (testing "read-only list RPCs ($0)"
        (is (map? (sandboxes/list cli nil nil)))
        (is (map? (templates/list cli nil nil)))
        (is (map? (snapshots/list cli nil nil)))))))

(deftest agentplatform-ephemeral-sandbox-test
  (if-not (or *run-sandbox-test?* (= "1" (System/getenv "GCP_AGENTPLATFORM_RUN_SANDBOX")))
    (testing "skipped (set GCP_AGENTPLATFORM_RUN_SANDBOX=1 to enable)"
      (is true))
    (let [parent (or (System/getenv "GCP_AGENTPLATFORM_REASONING_ENGINE")
                     (throw (ex-info "Set GCP_AGENTPLATFORM_REASONING_ENGINE for sandbox test" {})))]
      (g/with-client [cli (ap/new-client {:project  (env-project)
                                          :location (env-location)})]
        (let [create-op (sandboxes/create cli parent {:codeExecutionEnvironment {}} {:ttl "300s"})
              done-op   (aux/wait-operation! create-op #(sandboxes/get-operation cli % nil) {:timeout-ms 180000})
              sb-name   (get-in done-op [:response :name])]
          (try
            (is (some? sb-name))
            (is (map? (sandboxes/execute-code cli sb-name [{:text "print(1 + 1)"}] nil)))
            (finally
              (when sb-name
                (sandboxes/delete cli sb-name nil)))))))))

(defn run-cloud-tests []
  (clojure.test/run-tests 'gcp.agentplatform.tests.cloud-tests))
