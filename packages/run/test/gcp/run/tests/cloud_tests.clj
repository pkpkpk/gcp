(ns gcp.run.tests.cloud-tests
  (:require
   [clojure.test :refer [deftest is testing]]
   [gcp.global :as g]
   [gcp.run.executions :as executions]
   [gcp.run.instances :as instances]
   [gcp.run.jobs :as jobs]
   [gcp.run.revisions :as revisions]
   [gcp.run.services :as services]
   [gcp.run.v2.Job :as Job]
   [gcp.run.v2.Service :as Service]
   [gcp.run.worker-pools :as worker-pools])
  (:import
   (com.google.api.gax.rpc NotFoundException PermissionDeniedException UnimplementedException)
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

(def ^:private hello-image "us-docker.pkg.dev/cloudrun/container/hello")

(deftest read-only-test
  (let [project (test-project)
        loc (test-location)
        parent (str "projects/" project "/locations/" loc)]
    (testing "list-services and list-jobs"
      (is (sequential? (doall (take 5 (services/list-services parent)))))
      (is (sequential? (doall (take 5 (jobs/list-jobs parent))))))
    (testing "preview list endpoints (skip cleanly if unimplemented or denied)"
      (doseq [[label f] [["worker-pools/list-worker-pools" #(worker-pools/list-worker-pools parent)]
                         ["instances/list-instances" #(instances/list-instances parent)]]]
        (try
          (is (sequential? (doall (take 5 (f)))))
          (catch UnimplementedException e
            (println "SKIP" label "(unimplemented):" (.getMessage e)))
          (catch PermissionDeniedException e
            (println "SKIP" label "(permission denied):" (.getMessage e))))))
    (testing "get-* throw NotFoundException on nonexistent IDs"
      (is (thrown? NotFoundException
                   (services/get-service (str parent "/services/nonexistent-gcp-run-test"))))
      (is (thrown? NotFoundException
                   (jobs/get-job (str parent "/jobs/nonexistent-gcp-run-test")))))))

(deftest ephemeral-job-crud-test
  (let [project (test-project)
        loc (test-location)
        parent (str "projects/" project "/locations/" loc)
        job-id (str "gcp-run-job-test-" (mod (System/currentTimeMillis) 1000000))
        job-name (str parent "/jobs/" job-id)
        created (Job/to-edn
                  (.get (jobs/create-job-async
                          {:parent parent
                           :jobId job-id
                           :job {:template {:taskCount 1
                                            :template {:containers [{:image hello-image}]}}}})))]
    (try
      (is (g/valid? :gcp.run.v2/Job created))
      (is (= job-name (:name created)))
      (is (= 1 (get-in created [:template :taskCount])))
      (let [fetched (jobs/get-job job-name)]
        (is (g/valid? :gcp.run.v2/Job fetched))
        (is (= job-name (:name fetched))))
      (is (map? (jobs/get-iam-policy job-name)))
      (is (sequential? (doall (take 5 (executions/list-executions job-name)))))
      (let [updated (Job/to-edn
                      (.get (jobs/update-job-async
                              {:job {:name job-name
                                     :labels {"gcp-test" "updated"}
                                     :template {:taskCount 1
                                                :template {:containers [{:image hello-image}]}}}})))]
        (is (g/valid? :gcp.run.v2/Job updated))
        (is (= "updated" (get-in updated [:labels :gcp-test]))))
      (finally
        (try
          (.get (jobs/delete-job-async job-name))
          (catch Throwable _ nil))))))

(deftest ephemeral-service-crud-test
  (let [project (test-project)
        loc (test-location)
        parent (str "projects/" project "/locations/" loc)
        svc-id (str "gcp-run-svc-test-" (mod (System/currentTimeMillis) 1000000))
        svc-name (str parent "/services/" svc-id)
        created (Service/to-edn
                  (.get (services/create-service-async
                          {:parent parent
                           :serviceId svc-id
                           :service {:description "gcp-run-test"
                                     :scaling {:minInstanceCount 0
                                               :maxInstanceCount 1}
                                     :template {:containers [{:image hello-image}]}}})))]
    (try
      (is (g/valid? :gcp.run.v2/Service created))
      (is (= svc-name (:name created)))
      (is (= 1 (get-in created [:scaling :maxInstanceCount])))
      (let [fetched (services/get-service svc-name)]
        (is (g/valid? :gcp.run.v2/Service fetched))
        (is (= svc-name (:name fetched))))
      (is (map? (services/get-iam-policy svc-name)))
      (let [revs (vec (take 5 (revisions/list-revisions svc-name)))]
        (is (seq revs))
        (let [rev (revisions/get-revision (:name (first revs)))]
          (is (g/valid? :gcp.run.v2/Revision rev))))
      (let [updated (Service/to-edn
                      (.get (services/update-service-async
                              {:service {:name svc-name
                                         :description "gcp-run-test updated"
                                         :scaling {:minInstanceCount 0
                                                   :maxInstanceCount 1}
                                         :template {:containers [{:image hello-image}]}}})))]
        (is (g/valid? :gcp.run.v2/Service updated))
        (is (= "gcp-run-test updated" (:description updated))))
      (finally
        (try
          (.get (services/delete-service-async svc-name))
          (catch Throwable _ nil))))))
