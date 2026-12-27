(ns gcp.scheduler.tests
  (:require
   [clojure.test :refer [deftest is testing]]
   [gcp.global :as g]
   [gcp.scheduler :as scheduler]
   [gcp.scheduler.CloudSchedulerSettings :as CloudSchedulerSettings]
   [gcp.scheduler.core :as core]
   [gcp.scheduler.v1.CreateJobRequest :as CreateJobRequest]
   [gcp.scheduler.v1.Job :as Job]
   [gcp.scheduler.v1.UpdateJobRequest :as UpdateJobRequest])
  (:import
   (com.google.cloud.scheduler.v1 CloudSchedulerSettings)))

(deftest facade-metadata-test
  (testing "discover and build-info return expected maps"
    (is (map? (scheduler/discover)))
    (is (map? (scheduler/build-info))))
  (testing "CloudSchedulerSettings/from-edn accepts nil and map"
    (is (instance? CloudSchedulerSettings
                   (CloudSchedulerSettings/from-edn nil)))
    (is (instance? CloudSchedulerSettings
                   (CloudSchedulerSettings/from-edn {:endpoint "cloudscheduler.googleapis.com:443"})))))

(deftest dwim-normalization-test
  (let [parent "projects/my-proj/locations/us-central1"
        job-name (str parent "/jobs/my-job")]
    (testing "request maps"
      (is (= {:op :gcp.scheduler.core/ListJobs :request {:parent parent}}
             (core/->ListJobs [{:parent parent}])))
      (is (= {:op :gcp.scheduler.core/GetJob :request {:name job-name}}
             (core/->GetJob [{:name job-name}])))
      (is (= {:op :gcp.scheduler.core/CreateJob
              :request {:parent parent :job {:name job-name :schedule "0 * * * *"}}}
             (core/->CreateJob [{:parent parent :job {:name job-name :schedule "0 * * * *"}}])))
      (is (= {:op :gcp.scheduler.core/UpdateJob
              :request {:job {:name job-name :schedule "*/5 * * * *"} :updateMask ["schedule"]}}
             (core/->UpdateJob [{:job {:name job-name :schedule "*/5 * * * *"} :updateMask ["schedule"]}])))
      (is (= {:op :gcp.scheduler.core/DeleteJob :request {:name job-name}}
             (core/->DeleteJob [{:name job-name}])))
      (is (= {:op :gcp.scheduler.core/PauseJob :request {:name job-name}}
             (core/->PauseJob [{:name job-name}])))
      (is (= {:op :gcp.scheduler.core/ResumeJob :request {:name job-name}}
             (core/->ResumeJob [{:name job-name}])))
      (is (= {:op :gcp.scheduler.core/RunJob :request {:name job-name}}
             (core/->RunJob [{:name job-name}])))
      (is (= {:op :gcp.scheduler.core/ListLocations
              :request {:name "projects/my-proj" :filter "" :pageSize 10 :pageToken ""}}
             (core/->ListLocations [{:name "projects/my-proj" :filter "" :pageSize 10 :pageToken ""}])))
      (is (= {:op :gcp.scheduler.core/GetLocation :request {:name parent}}
             (core/->GetLocation [{:name parent}]))))
    (testing "shorthand string arities"
      (is (= {:op :gcp.scheduler.core/ListJobs :request {:parent parent}}
             (core/->ListJobs [parent])))
      (is (= {:op :gcp.scheduler.core/GetJob :request {:name job-name}}
             (core/->GetJob [job-name])))
      (is (= {:op :gcp.scheduler.core/DeleteJob :request {:name job-name}}
             (core/->DeleteJob [job-name])))
      (is (= {:op :gcp.scheduler.core/PauseJob :request {:name job-name}}
             (core/->PauseJob [job-name])))
      (is (= {:op :gcp.scheduler.core/ResumeJob :request {:name job-name}}
             (core/->ResumeJob [job-name])))
      (is (= {:op :gcp.scheduler.core/RunJob :request {:name job-name}}
             (core/->RunJob [job-name])))
      (is (= {:op :gcp.scheduler.core/GetLocation :request {:name parent}}
             (core/->GetLocation [parent]))))))

(deftest bindings-roundtrip-test
  (let [http-job {:name "projects/my-proj/locations/us-central1/jobs/http-job"
                  :description "ping"
                  :schedule "0 * * * *"
                  :timeZone "UTC"
                  :httpTarget {:uri "https://example.com/hook"
                               :httpMethod "POST"
                               :headers {"X-Test" "1"}}
                  :retryConfig {:retryCount 3
                                :maxDoublings 5}}
        pubsub-job {:name "projects/my-proj/locations/us-central1/jobs/ps-job"
                    :schedule "*/15 * * * *"
                    :pubsubTarget {:topicName "projects/my-proj/topics/my-topic"
                                   :attributes {"env" "dev"}}}]
    (testing "Job roundtrip with httpTarget and retryConfig"
      (is (g/valid? :gcp.scheduler.v1/Job http-job))
      (let [rt (Job/to-edn (Job/from-edn http-job))]
        (is (g/valid? :gcp.scheduler.v1/Job rt))
        (is (= (:name http-job) (:name rt)))
        (is (= (:schedule http-job) (:schedule rt)))
        (is (= "https://example.com/hook" (get-in rt [:httpTarget :uri])))
        (is (= {:X-Test "1"} (get-in rt [:httpTarget :headers])))
        (is (= 3 (get-in rt [:retryConfig :retryCount])))))
    (testing "Job roundtrip with pubsubTarget"
      (is (g/valid? :gcp.scheduler.v1/Job pubsub-job))
      (let [rt (Job/to-edn (Job/from-edn pubsub-job))]
        (is (g/valid? :gcp.scheduler.v1/Job rt))
        (is (= "projects/my-proj/topics/my-topic" (get-in rt [:pubsubTarget :topicName])))))
    (testing "CreateJobRequest roundtrip"
      (let [req {:parent "projects/my-proj/locations/us-central1" :job http-job}
            rt (CreateJobRequest/to-edn (CreateJobRequest/from-edn req))]
        (is (g/valid? :gcp.scheduler.v1/CreateJobRequest rt))
        (is (= (:parent req) (:parent rt)))
        (is (= (:name http-job) (get-in rt [:job :name])))))
    (testing "UpdateJobRequest roundtrip"
      (let [req {:job http-job :updateMask ["schedule" "http_target"]}
            rt (UpdateJobRequest/to-edn (UpdateJobRequest/from-edn req))]
        (is (g/valid? :gcp.scheduler.v1/UpdateJobRequest rt))
        (is (= ["schedule" "http_target"] (:updateMask rt)))))))

(defn run-unit-tests []
  (clojure.test/run-tests 'gcp.scheduler.tests))

(defn run-cloud-tests []
  (require 'gcp.scheduler.tests.cloud-tests)
  (clojure.test/run-tests 'gcp.scheduler.tests.cloud-tests))

(defn run-tests []
  (require 'gcp.scheduler.tests.cloud-tests)
  (clojure.test/run-tests 'gcp.scheduler.tests
                          'gcp.scheduler.tests.cloud-tests))
