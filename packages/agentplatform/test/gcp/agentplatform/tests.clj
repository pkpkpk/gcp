(ns gcp.agentplatform.tests
  (:require
   [clojure.string :as string]
   [clojure.test :refer [deftest is run-tests testing]]
   [gcp.agentplatform :as ap]
   [gcp.agentplatform.async :as async]
   [gcp.agentplatform.aux :as aux]
   [gcp.agentplatform.core :as core]
   [gcp.agentplatform.detections :as detections]
   [gcp.agentplatform.sandbox-snapshots :as snapshots]
   [gcp.agentplatform.sandbox-templates :as templates]
   [gcp.agentplatform.sandboxes :as sandboxes]
   [gcp.agentplatform.types.AgentEngineSandboxOperation :as SandboxOp]
   [gcp.agentplatform.types.DetectContentConfig :as DetectConfig]
   [gcp.agentplatform.types.Metadata :as Metadata]
   [gcp.agentplatform.types.SandboxEnvironment :as SandboxEnv]
   [gcp.agentplatform.types.SandboxState :as SandboxState]
   [gcp.genai.types.Content :as Content]
   [gcp.global :as g])
  (:import
   (com.google.cloud.agentplatform Client)))

(deftest facade-metadata-and-lifecycle-test
  (testing "root facade exposes discover, build-info, client, new-client, close-clients!"
    (is (map? (ap/discover)))
    (is (map? (ap/build-info)))
    (doseq [f [ap/client ap/new-client ap/close-clients!
               sandboxes/create sandboxes/get sandboxes/list sandboxes/delete
               sandboxes/execute-code sandboxes/get-operation
               templates/create templates/get templates/list templates/delete templates/get-operation
               snapshots/create snapshots/get snapshots/list snapshots/delete snapshots/get-operation
               detections/detect-content
               async/detect-content async/get-template-operation async/get-snapshot-operation
               aux/wait-operation!]]
      (is (fn? f))))
  (testing "new-client / client / close-clients! lifecycle with dummy options"
    (let [c (ap/new-client {:project     "dummy-project"
                            :location    "us-central1"
                            :httpOptions {:timeout 5000}})]
      (try
        (is (instance? Client c))
        (is (= "dummy-project" (.project c)))
        (is (= "us-central1" (.location c)))
        (finally
          (g/close! c))))
    (is (thrown? clojure.lang.ExceptionInfo
                 (binding [g/*strict-mode* :throw]
                   (ap/new-client {:bogusKey 123})))))
  (testing "offline (discover :readme) returns bundled README"
    (let [rd (ap/discover :readme)]
      (is (string? rd))
      (is (string/includes? rd "gcp.agentplatform")))))

(deftest autovalue-roundtrip-test
  (testing "Metadata (Map<String, byte[]>), SandboxEnvironment, Known enum, *Operation, DetectContentConfig, and Content interop"
    (binding [g/*strict-mode* :throw]
      (let [meta-m {:attributes {:k [(byte 1) (byte 2) (byte 3)]}}]
        (is (= meta-m (Metadata/to-edn (Metadata/from-edn meta-m)))))
      (let [sb {:state "STATE_RUNNING" :displayName "unit-demo"}]
        (is (= sb (SandboxEnv/to-edn (SandboxEnv/from-edn sb)))))
      (is (= "STATE_RUNNING"
             (SandboxState/to-edn (SandboxState/from-edn "STATE_RUNNING"))))
      (let [op {:name     "projects/p/locations/l/operations/1"
                :done     true
                :response {:state "STATE_RUNNING"}}]
        (is (= op (SandboxOp/to-edn (SandboxOp/from-edn op)))))
      (let [cfg {}]
        (is (= cfg (DetectConfig/to-edn (DetectConfig/from-edn cfg)))))
      (let [ct {:role "user" :parts [{:text "hello"}]}
            rt (Content/to-edn (Content/from-edn ct))]
        (is (= "user" (:role rt)))
        (is (= "hello" (get-in (vec (:parts rt)) [0 :text])))))))

(deftest wait-operation-test
  (testing "immediate done returns op directly"
    (let [op {:name "op/1" :done true :response {:ok true}}]
      (is (= op (aux/wait-operation! op (fn [_] (throw (ex-info "should not poll" {}))))))))
  (testing "multi-poll resolves when :done becomes true"
    (let [calls (atom 0)
          res   (aux/wait-operation!
                  {:name "op/2" :done false}
                  (fn [nm]
                    (is (= "op/2" nm))
                    (if (= 2 (swap! calls inc))
                      {:name nm :done true :response {:ready true}}
                      {:name nm :done false}))
                  {:timeout-ms 5000 :interval-ms 1})]
      (is (= 2 @calls))
      (is (true? (:done res)))
      (is (= {:ready true} (:response res)))))
  (testing "throws structured ex-info on :error"
    (let [ex (try
               (aux/wait-operation!
                 {:name "op/3" :done true :error {:code 13 :message "boom"}}
                 (fn [_] nil))
               nil
               (catch clojure.lang.ExceptionInfo e e))]
      (is (some? ex))
      (is (= :agentplatform/operation-error (:type (ex-data ex))))))
  (testing "throws structured ex-info on timeout"
    (let [ex (try
               (aux/wait-operation!
                 {:name "op/4" :done false}
                 (fn [nm] {:name nm :done false})
                 {:timeout-ms 20 :interval-ms 5})
               nil
               (catch clojure.lang.ExceptionInfo e e))]
      (is (some? ex))
      (is (= :agentplatform/operation-timeout (:type (ex-data ex)))))))

(defn run-unit-tests
  "Runs strictly offline unit tests for gcp.agentplatform."
  []
  (run-tests 'gcp.agentplatform.tests))

(defn run-cloud-tests
  "Lazily loads and runs opt-in live cloud smoke tests (GCP_AGENTPLATFORM_CLOUD_TEST=1)."
  []
  (require 'gcp.agentplatform.tests.cloud-tests)
  ((ns-resolve 'gcp.agentplatform.tests.cloud-tests 'run-cloud-tests)))
