(ns gcp.logging.tests
  (:require
   [clojure.test :refer [deftest is testing]]
   [gcp.logging :as logging]
   [gcp.logging.core :as core]
   [gcp.logging.custom.LogDestinationName :as LogDestinationName]
   [gcp.logging.custom.LogEntry :as LogEntry]
   [gcp.logging.custom.LogName :as LogName]
   [gcp.logging.custom.LoggingOptions :as LO]
   [gcp.logging.custom.Payload :as Payload]
   [gcp.logging.custom.SinkInfo :as SinkInfo]))

(deftest facade-metadata-test
  (testing "discover and build-info return expected maps"
    (is (= {:service "logging" :version "v2"}
           (select-keys (logging/discover) [:service :version])))
    (is (map? (logging/build-info)))))

(deftest custom-bindings-roundtrip-test
  (testing "LogName from-edn/to-edn"
    (let [m {:project "my-proj" :log "my-log"}
          ln (LogName/from-edn m)]
      (is (= m (LogName/to-edn ln)))
      (is (= m (LogName/to-edn (LogName/from-edn "projects/my-proj/logs/my-log"))))))

  (testing "LogDestinationName from-edn/to-edn"
    (let [dest {:type "PROJECT" :id "my-proj"}
          ldn (LogDestinationName/from-edn dest)]
      (is (= dest (LogDestinationName/to-edn ldn)))))

  (testing "LoggingOptions from-edn/to-edn"
    (let [opts (LO/from-edn {:projectId "my-proj" :autoPopulateMetadata false})
          edn (LO/to-edn opts)]
      (is (= "my-proj" (:projectId edn)))
      (is (= false (:autoPopulateMetadata edn)))
      (is (string? (:version edn)))))

  (testing "Payload STRING and JSON from-edn/to-edn"
    (let [str-p {:type "STRING" :data "hello"}]
      (is (= str-p (Payload/to-edn (Payload/from-edn str-p)))))
    (let [json-p {:type "JSON" :data {"k" "v"}}]
      (is (= json-p (Payload/to-edn (Payload/from-edn json-p))))))

  (testing "SinkInfo from-edn/to-edn"
    (let [sink {:name "my-sink"
                :destination {:type "BUCKET" :bucket "my-bucket"}
                :filter "severity >= ERROR"
                :versionFormat "V2"}
          edn (SinkInfo/to-edn (SinkInfo/from-edn sink))]
      (is (= sink edn))))

  (testing "LogEntry from-edn/to-edn"
    (let [entry {:logName "my-log"
                 :severity "INFO"
                 :payload {:type "STRING" :data "msg"}
                 :labels {"env" "test"}}
          edn (LogEntry/to-edn (LogEntry/from-edn entry))]
      (is (= "my-log" (:logName edn)))
      (is (= "INFO" (:severity edn)))
      (is (= {:type "STRING" :data "msg"} (:payload edn)))
      (is (= {"env" "test"} (:labels edn))))))

(deftest dwim-normalization-test
  (let [opts {:projectId "my-proj"}]
    (testing "ExclusionGet normalizes positional, client-first, and command maps"
      (is (= {:op :gcp.logging/ExclusionGet :name "ex1"}
             (core/->ExclusionGet ["ex1"])))
      (is (= {:op :gcp.logging/ExclusionGet :logging opts :name "ex1"}
             (core/->ExclusionGet [opts "ex1"])))
      (is (= {:op :gcp.logging/ExclusionGet :name "ex1"}
             (core/->ExclusionGet [{:name "ex1"}])))
      (is (= {:op :gcp.logging/ExclusionGet :logging opts :name "ex1"}
             (core/->ExclusionGet [{:op :gcp.logging/ExclusionGet :logging opts :name "ex1"}]))))

    (testing "ExclusionList normalizes 0-arity, client, opts, and client+opts"
      (is (= {:op :gcp.logging/ExclusionList}
             (core/->ExclusionList [])))
      (is (= {:op :gcp.logging/ExclusionList :logging opts}
             (core/->ExclusionList [opts])))
      (is (= {:op :gcp.logging/ExclusionList :opts {:pageSize 10}}
             (core/->ExclusionList [{:pageSize 10}])))
      (is (= {:op :gcp.logging/ExclusionList :logging opts :opts {:pageSize 10}}
             (core/->ExclusionList [opts {:pageSize 10}]))))

    (testing "LogDelete normalizes log and optional destination"
      (is (= {:op :gcp.logging/LogDelete :log "my-log"}
             (core/->LogDelete ["my-log"])))
      (is (= {:op :gcp.logging/LogDelete :logging opts :log "my-log"}
             (core/->LogDelete [opts "my-log"])))
      (is (= {:op :gcp.logging/LogDelete
              :log "my-log"
              :destination {:type "PROJECT" :id "my-proj"}}
             (core/->LogDelete ["my-log" {:type "PROJECT" :id "my-proj"}]))))

    (testing "LogEntryList normalizes sortOrder tuple option"
      (is (= {:op :gcp.logging/LogEntryList :opts {:sortOrder ["TIMESTAMP" "DESCENDING"]}}
             (core/->LogEntryList [{:sortOrder ["TIMESTAMP" "DESCENDING"]}]))))

    (testing "Flush normalizes 0-arity and client-arg"
      (is (= {:op :gcp.logging/Flush}
             (core/->Flush [])))
      (is (= {:op :gcp.logging/Flush :logging opts}
             (core/->Flush [opts]))))))

(defn run-unit-tests []
  (clojure.test/run-tests 'gcp.logging.tests))

(defn run-cloud-tests []
  {:test 0 :pass 0 :fail 0 :error 0 :type :summary :skipped true})

(defn run-tests []
  (run-unit-tests))
