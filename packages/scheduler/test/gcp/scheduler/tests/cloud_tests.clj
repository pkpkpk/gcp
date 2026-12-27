(ns gcp.scheduler.tests.cloud-tests
  (:require
   [clojure.test :refer [deftest is testing]]
   [gcp.global :as g]
   [gcp.scheduler :as scheduler])
  (:import
   (com.google.api.gax.rpc AbortedException NotFoundException)
   (com.google.auth.oauth2 GoogleCredentials ServiceAccountCredentials)))

(defn- retry-on-aborted
  "Retries f when Cloud Scheduler rejects concurrent/queued synchronous mutations."
  [f & {:keys [max-attempts delay-ms] :or {max-attempts 6 delay-ms 3000}}]
  (loop [attempt 1]
    (let [res (try
                {:ok (f)}
                (catch AbortedException e
                  {:aborted e}))]
      (if (contains? res :ok)
        (:ok res)
        (if (< attempt max-attempts)
          (do (Thread/sleep delay-ms) (recur (inc attempt)))
          (throw (:aborted res)))))))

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
      (let [locs (vec (take 10 (scheduler/list-locations
                                 {:name (str "projects/" project)
                                  :filter ""
                                  :pageSize 10
                                  :pageToken ""})))]
        (is (seq locs))))
    (testing "get-location string shorthand"
      (let [res (scheduler/get-location parent)]
        (is (= loc (:locationId res)))))
    (testing "list-jobs string shorthand"
      (is (sequential? (doall (take 5 (scheduler/list-jobs parent))))))
    (testing "get-job throws NotFoundException on nonexistent job"
      (is (thrown? NotFoundException
                   (scheduler/get-job (str parent "/jobs/nonexistent-gcp-scheduler-test")))))))

(deftest ephemeral-job-crud-test
  (let [project (test-project)
        loc (test-location)
        parent (str "projects/" project "/locations/" loc)
        job-id (str "gcp-sched-test-" (mod (System/currentTimeMillis) 1000000))
        job-name (str parent "/jobs/" job-id)
        created (scheduler/create-job
                  {:parent parent
                   :job {:name job-name
                         :description "gcp-scheduler-test"
                         :schedule "0 0 1 1 *"
                         :timeZone "UTC"
                         :httpTarget {:uri "https://example.com/gcp-scheduler-test"
                                      :httpMethod "POST"}
                         :retryConfig {:retryCount 2
                                       :maxDoublings 3}}})]
    (try
      (is (g/valid? :gcp.scheduler.v1/Job created))
      (is (= job-name (:name created)))
      (is (= 2 (get-in created [:retryConfig :retryCount])))
      (let [fetched (scheduler/get-job job-name)]
        (is (g/valid? :gcp.scheduler.v1/Job fetched))
        (is (= job-name (:name fetched))))
      (let [paused (retry-on-aborted #(scheduler/pause-job job-name))]
        (is (= "PAUSED" (:state paused))))
      (let [resumed (retry-on-aborted #(scheduler/resume-job job-name))]
        (is (= "ENABLED" (:state resumed)))
        (let [updated (retry-on-aborted
                        #(scheduler/update-job
                           {:job (assoc resumed :description "gcp-scheduler-test updated")
                            :updateMask ["description"]}))]
          (is (g/valid? :gcp.scheduler.v1/Job updated))
          (is (= "gcp-scheduler-test updated" (:description updated)))))
      (finally
        (try
          (retry-on-aborted #(scheduler/delete-job job-name))
          (catch NotFoundException _ nil))))))
