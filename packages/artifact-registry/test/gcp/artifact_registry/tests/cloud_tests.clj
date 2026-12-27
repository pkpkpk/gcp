(ns gcp.artifact-registry.tests.cloud-tests
  (:require
   [clojure.test :refer [deftest is testing]]
   [gcp.artifact-registry :as ar]
   [gcp.artifact-registry.v1.Repository :as Repository]
   [gcp.global :as g])
  (:import
   (com.google.api.gax.longrunning OperationFuture)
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
      (let [locs (vec (take 10 (ar/list-locations
                                 {:name (str "projects/" project)
                                  :filter ""
                                  :pageSize 10
                                  :pageToken ""})))]
        (is (seq locs))))
    (testing "get-location string shorthand"
      (let [res (ar/get-location parent)]
        (is (= loc (:locationId res)))))
    (testing "list-repositories string shorthand"
      (is (sequential? (doall (take 5 (ar/list-repositories parent))))))
    (testing "get-repository throws NotFoundException on nonexistent repo"
      (is (thrown? NotFoundException
                   (ar/get-repository (str parent "/repositories/nonexistent-gcp-ar-test")))))))

(deftest ephemeral-repository-crud-test
  (let [project (test-project)
        loc (test-location)
        parent (str "projects/" project "/locations/" loc)
        repo-id (str "gcp-ar-test-" (mod (System/currentTimeMillis) 1000000))
        repo-name (str parent "/repositories/" repo-id)
        ^OperationFuture op (ar/create-repository-async
                              {:parent parent
                               :repositoryId repo-id
                               :repository {:format "GENERIC"
                                            :mode "STANDARD_REPOSITORY"
                                            :description "gcp-ar-test"}})
        created (Repository/to-edn (.get op))]
    (try
      (is (g/valid? :gcp.artifact-registry.v1/Repository created))
      (is (= repo-name (:name created)))
      (is (= "GENERIC" (:format created)))
      (let [fetched (ar/get-repository repo-name)]
        (is (g/valid? :gcp.artifact-registry.v1/Repository fetched))
        (is (= repo-name (:name fetched))))
      (let [updated (ar/update-repository
                      {:repository {:name repo-name
                                    :description "gcp-ar-test updated"}
                       :updateMask ["description"]})]
        (is (g/valid? :gcp.artifact-registry.v1/Repository updated))
        (is (= "gcp-ar-test updated" (:description updated))))
      (finally
        (try
          (let [^OperationFuture del-op (ar/delete-repository-async repo-name)]
            (.get del-op))
          (catch NotFoundException _ nil))))))
