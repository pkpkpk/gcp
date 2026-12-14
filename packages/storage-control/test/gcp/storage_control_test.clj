(ns gcp.storage-control-test
  (:require
   [clojure.test :refer [deftest is testing]]
   [gcp.storage-control :as sc]
   [gcp.storage-control.StorageControlSettings :as StorageControlSettings]
   [gcp.storage-control.core :as core]
   [gcp.storage.control.v2.BucketName :as BucketName]
   [gcp.storage.control.v2.Folder :as Folder]
   [gcp.storage.control.v2.GetStorageLayoutRequest :as GetStorageLayoutRequest]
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
  (testing "discovery and build-info"
    (is (fn? sc/discovery))
    (is (fn? sc/build-info))
    (is (map? (sc/discovery)))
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
      (is (= 1 (:metageneration (Folder/to-edn f)))))))
