(ns gcp.storage.tests.crud-tests
  (:require
   [clojure.test :refer [deftest is testing]]
   [gcp.global :as g]
   [gcp.storage :as storage]))

(defn wipe-bucket!
  [bucket]
  (when (storage/get-bucket bucket)
    (let [blobs (storage/list-blobs bucket)]
      (when (seq blobs)
        (storage/delete-many-blobs (mapv :blobId blobs))))
    (storage/delete-bucket bucket)))

(deftest crud-test
  (let [bucket (str "gcp-storage-crud-test-" (random-uuid))
        blob-id {:bucket bucket :name "hello.txt"}]
    (try
      (testing "bucket list/create/get/update"
        (is (sequential? (storage/list-buckets)))
        (is (nil? (storage/get-bucket bucket)))
        (is (g/valid? :gcp.storage/BucketInfo
                      (storage/create-bucket {:name bucket :location "US-EAST1"})))
        (is (contains? (into #{} (map :name) (storage/list-buckets)) bucket))
        (is (g/valid? :gcp.storage/BucketInfo
                      (storage/update-bucket {:name bucket :labels {:env "crud-test"}})))
        (is (= {:env "crud-test"} (:labels (storage/get-bucket bucket)))))

      (testing "blob list/create/read/get/update"
        (is (empty? (storage/list-blobs bucket)))
        (is (nil? (storage/get-blob blob-id)))
        (is (g/valid? :gcp.storage/BlobInfo
                      (storage/create-blob {:blobId blob-id :contentType "text/plain"}
                                           (.getBytes "hello world" "UTF-8"))))
        (is (= 1 (count (storage/list-blobs bucket))))
        (is (= "hello world" (String. ^bytes (storage/read-blob blob-id) "UTF-8")))
        (is (g/valid? :gcp.storage/BlobInfo
                      (storage/update-blob {:blobId blob-id :metadata {:k "v"}})))
        (is (= {:k "v"} (:metadata (storage/get-blob blob-id)))))

      (testing "multi-blob and copy/move/compose/delete"
        (let [b1 {:bucket bucket :name "b1.txt"}
              b2 {:bucket bucket :name "b2.txt"}
              composed {:bucket bucket :name "composed.txt"}
              copied {:bucket bucket :name "copied.txt"}
              moved {:bucket bucket :name "moved.txt"}]
          (is (g/valid? :gcp.storage/BlobInfo
                        (storage/create-blob {:blobId b1} (.getBytes "part1-" "UTF-8"))))
          (is (g/valid? :gcp.storage/BlobInfo
                        (storage/create-blob {:blobId b2} (.getBytes "part2" "UTF-8"))))
          (let [many (storage/get-many-blobs [blob-id b1 b2])]
            (is (= 3 (count many)))
            (is (every? #(g/valid? :gcp.storage/BlobInfo %) many)))
          (let [updated (storage/update-many-blobs [{:blobId b1 :metadata {:batch "1"}}
                                                    {:blobId b2 :metadata {:batch "2"}}])]
            (is (= 2 (count updated)))
            (is (= "1" (get-in (storage/get-blob b1) [:metadata :batch]))))
          (is (g/valid? :gcp.storage/BlobInfo
                        (storage/compose-blobs bucket ["b1.txt" "b2.txt"] "composed.txt")))
          (is (= "part1-part2" (String. ^bytes (storage/read-blob composed) "UTF-8")))
          (let [copy-writer (storage/copy-blob {:source composed :target copied})]
            (is (some? copy-writer)))
          (is (= "part1-part2" (String. ^bytes (storage/read-blob copied) "UTF-8")))
          (is (g/valid? :gcp.storage/BlobInfo
                        (storage/move-blob {:source copied :target moved})))
          (is (nil? (storage/get-blob copied)))
          (is (= "part1-part2" (String. ^bytes (storage/read-blob moved) "UTF-8")))
          (is (true? (storage/delete-blob blob-id)))
          (is (nil? (storage/get-blob blob-id)))
          (let [deleted (storage/delete-many-blobs [b1 b2 composed moved])]
            (is (= [true true true true] (vec deleted))))
          (is (empty? (storage/list-blobs bucket)))))

      (testing "bucket delete"
        (is (true? (storage/delete-bucket bucket)))
        (is (nil? (storage/get-bucket bucket))))
      (finally
        (wipe-bucket! bucket)))))
