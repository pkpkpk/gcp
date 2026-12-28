(ns gcp.storage-control-test
  (:require
   [clojure.test :refer [deftest is testing]]
   [gcp.storage-control :as sc]
   [gcp.storage-control.StorageControlSettings :as StorageControlSettings]
   [gcp.storage-control.core :as core]
   [gcp.storage.control.v2.BucketName :as BucketName]
   [gcp.storage.control.v2.FindingSummary :as FindingSummary]
   [gcp.storage.control.v2.Folder :as Folder]
   [gcp.storage.control.v2.GetStorageLayoutRequest :as GetStorageLayoutRequest]
   [gcp.storage.control.v2.IntelligenceFinding :as IntelligenceFinding]
   [gcp.storage.control.v2.StorageLayoutName :as StorageLayoutName])
  (:import
   (com.google.storage.control.v2 StorageControlClient StorageControlSettings)))

(deftest settings-coercion-test
  (testing "StorageControlSettings/from-edn"
    (is (instance? StorageControlSettings (StorageControlSettings/from-edn)))
    (is (instance? StorageControlSettings (StorageControlSettings/from-edn nil)))
    (let [s (StorageControlSettings/from-edn {:endpoint "storage.googleapis.com:443"
                                              :quotaProjectId "my-project"})]
      (is (instance? StorageControlSettings s))
      (is (= "storage.googleapis.com:443" (.getEndpoint s)))
      (is (= "my-project" (.getQuotaProjectId s)))
      (is (identical? s (StorageControlSettings/from-edn s))))))

(deftest client-lifecycle-test
  (testing "client returns AutoCloseable StorageControlClient"
    (with-open [c (sc/client)]
      (is (instance? StorageControlClient c)))))

(deftest facade-metadata-test
  (testing "discover and build-info"
    (is (fn? sc/discover))
    (is (fn? sc/build-info))
    (is (map? (sc/discover)))
    (is (map? (sc/build-info)))))

(deftest model-round-trip-test
  (testing "BucketName and StorageLayoutName"
    (let [bn (BucketName/from-edn {:project "my-proj" :bucket "my-bucket"})]
      (is (= "my-proj" (:project (BucketName/to-edn bn))))
      (is (= "my-bucket" (:bucket (BucketName/to-edn bn)))))
    (let [sln (StorageLayoutName/from-edn {:project "my-proj" :bucket "my-bucket"})]
      (is (= "my-proj" (:project (StorageLayoutName/to-edn sln))))
      (is (= "my-bucket" (:bucket (StorageLayoutName/to-edn sln))))))
  (testing "GetStorageLayoutRequest"
    (let [req (GetStorageLayoutRequest/from-edn {:name "projects/my-proj/buckets/my-bucket/storageLayout"
                                                 :prefix "foo/"})]
      (is (= {:name "projects/my-proj/buckets/my-bucket/storageLayout"
              :prefix "foo/"}
             (GetStorageLayoutRequest/to-edn req)))))
  (testing "Folder"
    (let [f (Folder/from-edn {:name "projects/_/buckets/my-bucket/folders/my-folder/"
                              :metageneration 1})]
      (is (= "projects/_/buckets/my-bucket/folders/my-folder/" (:name (Folder/to-edn f))))
      (is (= 1 (:metageneration (Folder/to-edn f))))))
  (testing "IntelligenceFinding"
    (let [data {:name "projects/my-proj/locations/global/intelligenceFindings/f1"
                :category "FINDING_CATEGORY_PERFORMANCE"
                :severity "FINDING_SEVERITY_CRITICAL"}
          finding (IntelligenceFinding/from-edn data)
          round-tripped (IntelligenceFinding/to-edn finding)]
      (is (= (:name data) (:name round-tripped)))
      (is (= (:category data) (:category round-tripped)))
      (is (= (:severity data) (:severity round-tripped)))))
  (testing "FindingSummary"
    (let [data {:category "FINDING_CATEGORY_PERFORMANCE"
                :severity "FINDING_SEVERITY_CRITICAL"
                :targetResource "//cloudresourcemanager.googleapis.com/projects/my-proj"}
          summary (FindingSummary/from-edn data)
          round-tripped (FindingSummary/to-edn summary)]
      (is (= (:category data) (:category round-tripped)))
      (is (= (:severity data) (:severity round-tripped)))
      (is (= (:targetResource data) (:targetResource round-tripped))))))

(deftest leaked-ops-removed-test
  (testing "internal operations client getters are absent from public facade"
    (let [pubs (ns-publics 'gcp.storage-control)]
      (is (not (contains? pubs 'get-http-json-operations-client)))
      (is (not (contains? pubs 'get-operations-client))))))

(deftest iam-dwim-normalization-test
  (testing "GetIamPolicy accepts EDN request maps across arities"
    (let [req {:resource "projects/_/buckets/my-bucket"}
          expected {:op :gcp.storage-control.core/GetIamPolicy
                    :request req}]
      (is (= expected (core/->GetIamPolicy [req])))
      (is (= expected (core/->GetIamPolicy [{:request req}])))
      (is (= (assoc expected :client {:quotaProjectId "my-proj"})
             (core/->GetIamPolicy [{:quotaProjectId "my-proj"} req])))))
  (testing "SetIamPolicy accepts EDN request maps across arities"
    (let [req {:resource "projects/_/buckets/my-bucket"
               :policy {:version 1
                        :etag ""
                        :bindings [{:role "roles/storage.objectViewer"
                                    :members ["user:alice@example.com"]}]}}
          expected {:op :gcp.storage-control.core/SetIamPolicy
                    :request req}]
      (is (= expected (core/->SetIamPolicy [req])))
      (is (= expected (core/->SetIamPolicy [{:request req}])))
      (is (= (assoc expected :client {:quotaProjectId "my-proj"})
             (core/->SetIamPolicy [{:quotaProjectId "my-proj"} req])))))
  (testing "TestIamPermissions accepts EDN request maps across arities"
    (let [req {:resource "projects/_/buckets/my-bucket"
               :permissions ["storage.buckets.get"]}
          expected {:op :gcp.storage-control.core/TestIamPermissions
                    :request req}]
      (is (= expected (core/->TestIamPermissions [req])))
      (is (= expected (core/->TestIamPermissions [{:request req}])))
      (is (= (assoc expected :client {:quotaProjectId "my-proj"})
             (core/->TestIamPermissions [{:quotaProjectId "my-proj"} req]))))))
