(ns gcp.tasks.tests.cloud-tests
  (:require
   [clojure.string :as string]
   [clojure.test :refer [deftest is testing]]
   [gcp.global :as g]
   [gcp.tasks :as tasks])
  (:import
   (com.google.api.gax.rpc NotFoundException)
   (com.google.auth.oauth2 GoogleCredentials ServiceAccountCredentials)))

(defn test-project []
  (or (System/getenv "GOOGLE_CLOUD_PROJECT")
      (System/getenv "GCP_PROJECT")
      (System/getenv "GCLOUD_PROJECT")
      (try
        (let [creds (GoogleCredentials/getApplicationDefault)]
          (or (when (instance? ServiceAccountCredentials creds)
                (.getProjectId ^ServiceAccountCredentials creds))
              (.getQuotaProjectId creds)))
        (catch Throwable _ nil))
      (throw (ex-info "Set GOOGLE_CLOUD_PROJECT (or GCP_PROJECT / GCLOUD_PROJECT)" {}))))

(defn test-location []
  (or (System/getenv "GCP_TEST_LOCATION")
      "us-central1"))

(deftest read-only-test
  (let [project (test-project)
        loc (test-location)
        parent (str "projects/" project "/locations/" loc)]
    (testing "list-locations returns non-empty sequence"
      (let [locs (vec (take 10 (tasks/list-locations
                                 {:name (str "projects/" project)
                                  :filter ""
                                  :pageSize 10
                                  :pageToken ""})))]
        (is (seq locs))))
    (testing "get-location string shorthand"
      (let [res (tasks/get-location parent)]
        (is (= loc (:locationId res)))))
    (testing "list-queues string shorthand"
      (is (sequential? (doall (take 5 (tasks/list-queues parent))))))
    (testing "get-queue throws NotFoundException on nonexistent queue"
      (is (thrown? NotFoundException
                   (tasks/get-queue (str parent "/queues/nonexistent-gcp-tasks-test")))))))

(deftest ephemeral-queue-and-task-crud-test
  (let [project (test-project)
        loc (test-location)
        parent (str "projects/" project "/locations/" loc)
        queue-id (str "gcp-tasks-test-" (mod (System/currentTimeMillis) 1000000))
        queue-name (str parent "/queues/" queue-id)
        created (tasks/create-queue
                  {:parent parent
                   :queue {:name queue-name
                           :rateLimits {:maxDispatchesPerSecond 1.0}
                           :retryConfig {:maxAttempts 2}}})]
    (try
      (is (g/valid? :gcp.tasks.v2/Queue created))
      (is (= queue-name (:name created)))
      (let [fetched (tasks/get-queue queue-name)]
        (is (g/valid? :gcp.tasks.v2/Queue fetched))
        (is (= queue-name (:name fetched))))
      (let [paused (tasks/pause-queue queue-name)]
        (is (= "PAUSED" (:state paused))))
      (let [task (tasks/create-task
                   {:parent queue-name
                    :task {:httpRequest {:url "https://example.com/gcp-tasks-test"
                                         :httpMethod "POST"}}})
            task-name (:name task)]
        (is (g/valid? :gcp.tasks.v2/Task task))
        (is (string/starts-with? task-name (str queue-name "/tasks/")))
        (let [listed (vec (tasks/list-tasks queue-name))]
          (is (some #(= task-name (:name %)) listed)))
        (tasks/delete-task task-name))
      (let [resumed (tasks/resume-queue queue-name)]
        (is (= "RUNNING" (:state resumed))))
      (finally
        (try
          (tasks/delete-queue queue-name)
          (catch NotFoundException _ nil))))))
