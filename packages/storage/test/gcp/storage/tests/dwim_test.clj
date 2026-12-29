(ns gcp.storage.tests.dwim-test
  (:require
   [clojure.string :as string]
   [clojure.test :refer :all]
   [gcp.dwim :as dwim]
   [gcp.global :as g]
   [gcp.storage]
   [gcp.storage.BlobAppendableUploadConfig :as BlobAppendableUploadConfig]
   [gcp.storage.BlobWriteSessionConfigs]
   [gcp.storage.FlushPolicy :as FlushPolicy]
   [gcp.storage.RangeSpec :as RangeSpec]
   [gcp.storage.ReadProjectionConfigs]
   [gcp.storage.Storage :as S]
   [gcp.storage.core :as gsc]
   [gcp.storage.custom.Cors :as Cors]
   [gcp.storage.custom.PostPolicyV4 :as PostPolicyV4]
   [gcp.storage.custom.StorageOptions :as SO]
   [gcp.storage.custom.StorageRetryStrategy :as SRS])
  (:import
   (com.google.cloud.storage
     BlobAppendableUploadConfig
     FlushPolicy$MaxFlushSizeFlushPolicy
     FlushPolicy$MinFlushSizeFlushPolicy
     GrpcStorageOptions
     HttpStorageOptions
     PostPolicyV4
     PostPolicyV4$PostConditionsV4
     PostPolicyV4$PostFieldsV4
     PostPolicyV4$PostPolicyV4Document
     RangeSpec
     Storage$ComposeRequest
     Storage$CopyRequest
     StorageBatch
     StorageOptions
     StorageRetryStrategy)
   (java.io ByteArrayInputStream ByteArrayOutputStream File)
   (java.net URI)
   (java.util.concurrent TimeUnit)))

(def client (gsc/client))

(deftest bucket-test
  (testing "list-buckets (->BucketList)"
    (is (= {:op :gcp.storage/BucketList} (gsc/->BucketList [])))
    (is (= {:op :gcp.storage/BucketList :storage client} (gsc/->BucketList [client])))
    (is (= {:op :gcp.storage/BucketList :opts {:pageSize 10}} (gsc/->BucketList [{:pageSize 10}])))
    (is (= {:op :gcp.storage/BucketList :storage client :opts {:pageSize 10}} (gsc/->BucketList [client {:pageSize 10}])))
    (is (= {:op :gcp.storage/BucketList :opts {:pageSize 10}} (gsc/->BucketList [{:opts {:pageSize 10}}])))
    (is (= {:op :gcp.storage/BucketList :storage client :opts {:pageSize 10}}
           (gsc/->BucketList [{:op :gcp.storage/BucketList :storage client :opts {:pageSize 10}}]))))

  (testing "get-bucket (->BucketGet)"
    (is (= {:op :gcp.storage/BucketGet :bucket "b"} (gsc/->BucketGet ["b"])))
    (is (= {:op :gcp.storage/BucketGet :storage client :bucket "b"} (gsc/->BucketGet [client "b"])))
    (is (= {:op :gcp.storage/BucketGet :bucket "b" :opts {:userProject "p"}} (gsc/->BucketGet ["b" {:userProject "p"}])))
    (is (= {:op :gcp.storage/BucketGet :storage client :bucket "b" :opts {:userProject "p"}}
           (gsc/->BucketGet [client "b" {:userProject "p"}])))
    (is (= {:op :gcp.storage/BucketGet :bucket "b"} (gsc/->BucketGet [{:bucket "b"}]))))

  (testing "create-bucket (->BucketCreate)"
    (is (= {:op :gcp.storage/BucketCreate :bucketInfo {:name "b"}} (gsc/->BucketCreate [{:name "b"}])))
    (is (= {:op :gcp.storage/BucketCreate :storage client :bucketInfo {:name "b"}} (gsc/->BucketCreate [client {:name "b"}])))
    (is (= {:op :gcp.storage/BucketCreate :bucketInfo {:name "b"} :opts {:predefinedAcl "PRIVATE"}}
           (gsc/->BucketCreate [{:name "b"} {:predefinedAcl "PRIVATE"}])))
    (is (= {:op :gcp.storage/BucketCreate :bucketInfo {:name "b"}}
           (gsc/->BucketCreate [{:bucketInfo {:name "b"}}]))))

  (testing "update-bucket (->BucketUpdate)"
    (is (= {:op :gcp.storage/BucketUpdate :bucketInfo {:name "b"}} (gsc/->BucketUpdate [{:name "b"}])))
    (is (= {:op :gcp.storage/BucketUpdate :storage client :bucketInfo {:name "b"}} (gsc/->BucketUpdate [client {:name "b"}])))
    (is (= {:op :gcp.storage/BucketUpdate :bucketInfo {:name "b"} :opts {:predefinedAcl "PRIVATE"}}
           (gsc/->BucketUpdate [{:name "b"} {:predefinedAcl "PRIVATE"}]))))

  (testing "delete-bucket (->BucketDelete)"
    (is (= {:op :gcp.storage/BucketDelete :bucket "b"} (gsc/->BucketDelete ["b"])))
    (is (= {:op :gcp.storage/BucketDelete :storage client :bucket "b"} (gsc/->BucketDelete [client "b"])))
    (is (= {:op :gcp.storage/BucketDelete :bucket "b" :opts {:userProject "p"}} (gsc/->BucketDelete ["b" {:userProject "p"}]))))

  (testing "lock-retention-policy (->LockRetentionPolicy)"
    (is (= {:op :gcp.storage/BucketLockRetentionPolicy :bucketInfo {:name "b"}} (gsc/->LockRetentionPolicy [{:name "b"}])))
    (is (= {:op :gcp.storage/BucketLockRetentionPolicy :storage client :bucketInfo {:name "b"}} (gsc/->LockRetentionPolicy [client {:name "b"}])))
    (is (= {:op :gcp.storage/BucketLockRetentionPolicy :bucketInfo {:name "b"} :opts {:userProject "p"}} (gsc/->LockRetentionPolicy [{:name "b"} {:userProject "p"}])))))

(def blob-id {:bucket "b" :name "n"})
(def blob-info {:blobId blob-id})

(deftest blob-test
  (testing "list-blobs (->BlobList)"
    (is (= {:op :gcp.storage/BlobList :bucket "b"} (gsc/->BlobList ["b"])))
    (is (= {:op :gcp.storage/BlobList :storage client :bucket "b"} (gsc/->BlobList [client "b"])))
    (is (= {:op :gcp.storage/BlobList :bucket "b" :opts {:pageSize 10}} (gsc/->BlobList ["b" {:pageSize 10}])))
    (is (= {:op :gcp.storage/BlobList :storage client :bucket "b" :opts {:pageSize 10}} (gsc/->BlobList [client "b" {:pageSize 10}])))
    (is (= {:op :gcp.storage/BlobList :bucket "b"} (gsc/->BlobList [{:bucket "b"}]))))

  (testing "get-blob (->BlobGet)"
    (is (= {:op :gcp.storage/BlobGet :blobId blob-id} (gsc/->BlobGet [blob-id])))
    (is (= {:op :gcp.storage/BlobGet :blobId "gs://b/n"} (gsc/->BlobGet ["gs://b/n"])))
    (is (= {:op :gcp.storage/BlobGet :blobId blob-id} (gsc/->BlobGet ["b" "n"])))
    (is (= {:op :gcp.storage/BlobGet :storage client :blobId blob-id} (gsc/->BlobGet [client blob-id])))
    (is (= {:op :gcp.storage/BlobGet :blobId blob-id :opts {:userProject "p"}} (gsc/->BlobGet [blob-id {:userProject "p"}])))
    (is (= {:op :gcp.storage/BlobGet :storage client :blobId blob-id} (gsc/->BlobGet [client "b" "n"])))
    (is (= {:op :gcp.storage/BlobGet :blobId blob-id} (gsc/->BlobGet [{:blobId blob-id}]))))

  (testing "get-blobs (->BlobGetMany)"
    (is (= {:op :gcp.storage/BlobGetMany :blobIds [blob-id]} (gsc/->BlobGetMany [[blob-id]])))
    (is (= {:op :gcp.storage/BlobGetMany :storage client :blobIds [blob-id]} (gsc/->BlobGetMany [client [blob-id]]))))

  (testing "create-blob (->BlobCreate)"
    (let [content (.getBytes "hello")
          stream  (ByteArrayInputStream. content)
          path    (.toPath (File. "/tmp/dwim-blob-test"))]
      (is (= {:op :gcp.storage/BlobCreate :blobInfo blob-info} (gsc/->BlobCreate [blob-info])))
      (is (= {:op :gcp.storage/BlobCreate :blobInfo blob-info} (gsc/->BlobCreate [{:blobInfo blob-info}])))
      (is (= {:op :gcp.storage/BlobCreate :blobInfo blob-info :content content} (gsc/->BlobCreate [blob-info content])))
      (is (= {:op :gcp.storage/BlobCreate :storage client :blobInfo blob-info :content content}
             (gsc/->BlobCreate [client blob-info content])))
      (is (= {:op :gcp.storage/BlobCreate :blobInfo blob-info :opts {:predefinedAcl "PRIVATE"}}
             (gsc/->BlobCreate [blob-info {:predefinedAcl "PRIVATE"}])))
      (is (= {:op :gcp.storage/BlobCreate :blobInfo blob-info :content stream :bufferSize 1024}
             (gsc/->BlobCreate [blob-info stream 1024])))
      (is (= {:op :gcp.storage/BlobCreate :blobInfo blob-info :content content :offset 0 :length 5}
             (gsc/->BlobCreate [blob-info content 0 5])))
      (is (= {:op :gcp.storage/BlobCreate :storage client :blobInfo blob-info :content path :bufferSize 4096}
             (gsc/->BlobCreate [client blob-info path 4096])))
      (is (= {:op :gcp.storage/BlobCreate :blobInfo blob-info :content path :bufferSize 4096 :opts {:doesNotExist true}}
             (gsc/->BlobCreate [blob-info path 4096 {:doesNotExist true}])))
      (is (= {:op :gcp.storage/BlobCreate :storage client :blobInfo blob-info :content content :offset 0 :length 5}
             (gsc/->BlobCreate [client blob-info content 0 5])))
      (is (= {:op :gcp.storage/BlobCreate :blobInfo blob-info :content content :offset 0 :length 5 :opts {:doesNotExist true}}
             (gsc/->BlobCreate [blob-info content 0 5 {:doesNotExist true}])))
      (is (= {:op :gcp.storage/BlobCreate :storage client :blobInfo blob-info :content stream :bufferSize 2048 :opts {:doesNotExist true}}
             (gsc/->BlobCreate [client blob-info stream 2048 {:doesNotExist true}])))
      (is (= {:op :gcp.storage/BlobCreate :storage client :blobInfo blob-info :content content :offset 0 :length 5 :opts {:doesNotExist true}}
             (gsc/->BlobCreate [client blob-info content 0 5 {:doesNotExist true}])))))

  (testing "update-blob (->BlobUpdate)"
    (is (= {:op :gcp.storage/BlobUpdate :blobInfo blob-info} (gsc/->BlobUpdate [blob-info])))
    (is (= {:op :gcp.storage/BlobUpdate :storage client :blobInfo blob-info} (gsc/->BlobUpdate [client blob-info])))
    (is (= {:op :gcp.storage/BlobUpdate :blobInfo blob-info :opts {:predefinedAcl "PRIVATE"}}
           (gsc/->BlobUpdate [blob-info {:predefinedAcl "PRIVATE"}]))))

  (testing "delete-blob (->BlobDelete)"
    (is (= {:op :gcp.storage/BlobDelete :blobId blob-id} (gsc/->BlobDelete [blob-id])))
    (is (= {:op :gcp.storage/BlobDelete :storage client :blobId blob-id} (gsc/->BlobDelete [client blob-id])))
    (is (= {:op :gcp.storage/BlobDelete :blobId blob-id :opts {:userProject "p"}} (gsc/->BlobDelete [blob-id {:userProject "p"}]))))

  (testing "read-blob (->BlobRead)"
    (is (= {:op :gcp.storage/BlobRead :blobId blob-id} (gsc/->BlobRead [blob-id])))
    (is (= {:op :gcp.storage/BlobRead :storage client :blobId blob-id} (gsc/->BlobRead [client blob-id])))
    (is (= {:op :gcp.storage/BlobRead :blobId blob-id :opts {:userProject "p"}} (gsc/->BlobRead [blob-id {:userProject "p"}]))))

  (testing "download-blob (->BlobDownload)"
    (let [out (ByteArrayOutputStream.)]
      (is (= {:op :gcp.storage/BlobDownload :blobId blob-id :destination out} (gsc/->BlobDownload [blob-id out])))
      (is (= {:op :gcp.storage/BlobDownload :storage client :blobId blob-id :destination out} (gsc/->BlobDownload [client blob-id out])))
      (is (= {:op :gcp.storage/BlobDownload :blobId blob-id :destination out :opts {:userProject "p"}} (gsc/->BlobDownload [blob-id out {:userProject "p"}])))
      (is (= {:op :gcp.storage/BlobDownload :blobId blob-id :destination out}
             (gsc/->BlobDownload [{:blobId blob-id :destination out}])))))

  (testing "move-blob (->BlobMove)"
    (let [req {:source {:bucket "b1" :name "n1"}
               :target {:bucket "b2" :name "n2"}}
          req-with-opts (assoc req
                               :sourceOptions {:metagenerationMatch 1 :userProject "p1"}
                               :targetOptions {:doesNotExist true :userProject "p2"})
          built (S/MoveBlobRequest-from-edn req-with-opts)]
      (is (= {:op :gcp.storage/BlobMove :request req} (gsc/->BlobMove [req])))
      (is (= {:op :gcp.storage/BlobMove :storage client :request req} (gsc/->BlobMove [client req])))
      (is (= {:op :gcp.storage/BlobMove :request req} (gsc/->BlobMove [{:request req}])))
      (is (= {:op :gcp.storage/BlobMove :request req-with-opts} (gsc/->BlobMove [req-with-opts])))
      (is (= 2 (count (.getSourceOptions built))))
      (is (= 2 (count (.getTargetOptions built))))))

  (testing "copy-blob (->BlobCopy)"
    (let [src-id {:bucket "src-b" :name "src-o"}
          dst-id {:bucket "dst-b" :name "dst-o"}
          dst-info {:blobId dst-id :contentType "text/plain"}
          req-id {:source src-id :target dst-id}
          req-info {:source "gs://src-b/src-o"
                    :target dst-info
                    :sourceOptions {:metagenerationMatch 1 :userProject "p1"}
                    :targetOptions {:doesNotExist true :userProject "p2"}
                    :megabytesCopiedPerChunk 16}
          built-id (S/CopyRequest-from-edn req-id)
          built-info (S/CopyRequest-from-edn req-info)]
      (is (= {:op :gcp.storage/BlobCopy :request req-id} (gsc/->BlobCopy [req-id])))
      (is (= {:op :gcp.storage/BlobCopy :request req-info} (gsc/->BlobCopy [{:request req-info}])))
      (is (= {:op :gcp.storage/BlobCopy :request built-id} (gsc/->BlobCopy [built-id])))
      (is (= {:op :gcp.storage/BlobCopy :storage client :request req-info} (gsc/->BlobCopy [client req-info])))
      (is (= {:op :gcp.storage/BlobCopy :request {:source src-id :target dst-id}}
             (gsc/->BlobCopy [src-id dst-id])))
      (is (= {:op :gcp.storage/BlobCopy :request {:source src-id :target dst-info}}
             (gsc/->BlobCopy [src-id dst-info])))
      (is (= {:op :gcp.storage/BlobCopy :storage client :request {:source src-id :target dst-info}}
             (gsc/->BlobCopy [client src-id dst-info])))
      (is (= {:op :gcp.storage/BlobCopy :request {:source src-id :target dst-info :targetOptions {:doesNotExist true}}}
             (gsc/->BlobCopy [src-id dst-info {:doesNotExist true}])))
      (is (= {:op :gcp.storage/BlobCopy :storage client :request {:source src-id :target dst-info :targetOptions {:doesNotExist true}}}
             (gsc/->BlobCopy [client src-id dst-info {:doesNotExist true}])))
      (is (= {:op :gcp.storage/BlobCopy :request {:source src-id :target dst-id}}
             (gsc/->BlobCopy ["src-b" "src-o" "dst-b" "dst-o"])))
      (is (= {:op :gcp.storage/BlobCopy :storage client :request {:source src-id :target dst-id}}
             (gsc/->BlobCopy [client "src-b" "src-o" "dst-b" "dst-o"])))
      (is (instance? Storage$CopyRequest built-id))
      (is (false? (.overrideInfo built-id)))
      (is (true? (.overrideInfo built-info)))
      (is (= "text/plain" (.getContentType (.getTarget built-info))))
      (is (= 2 (count (.getSourceOptions built-info))))
      (is (= 2 (count (.getTargetOptions built-info))))
      (is (= 16 (.getMegabytesCopiedPerChunk built-info)))))

  (testing "sign-blob-url (->BlobSignUrl)"
    (is (= {:op :gcp.storage/BlobSignUrl :blobInfo blob-info :duration 60 :unit TimeUnit/SECONDS}
           (gsc/->BlobSignUrl [blob-info 60 TimeUnit/SECONDS]))))

  (testing "sign-post-policy-v4 (->BlobSignPostPolicyV4)"
    (let [fields {:acl "public-read" :contentType "image/jpeg"}
          conds  [{:type "MATCHES" :field "content-type" :value "image/jpeg"}]
          opts   {:withVirtualHostedStyle true}]
      (is (= {:op :gcp.storage/BlobSignPostPolicyV4 :blobInfo blob-info :duration 7 :unit TimeUnit/DAYS}
             (gsc/->BlobSignPostPolicyV4 [blob-info 7 TimeUnit/DAYS])))
      (is (= {:op :gcp.storage/BlobSignPostPolicyV4 :blobInfo blob-info :duration 7 :unit TimeUnit/DAYS :fields fields :conditions conds :opts opts}
             (gsc/->BlobSignPostPolicyV4 [{:blobInfo blob-info :duration 7 :unit TimeUnit/DAYS :fields fields :conditions conds :opts opts}])))
      (is (= {:op :gcp.storage/BlobSignPostPolicyV4 :storage client :blobInfo blob-info :duration 7 :unit TimeUnit/DAYS}
             (gsc/->BlobSignPostPolicyV4 [client blob-info 7 TimeUnit/DAYS])))
      (is (= {:op :gcp.storage/BlobSignPostPolicyV4 :blobInfo blob-info :duration 7 :unit TimeUnit/DAYS :fields fields}
             (gsc/->BlobSignPostPolicyV4 [blob-info 7 TimeUnit/DAYS fields])))
      (is (= {:op :gcp.storage/BlobSignPostPolicyV4 :blobInfo blob-info :duration 7 :unit TimeUnit/DAYS :conditions conds}
             (gsc/->BlobSignPostPolicyV4 [blob-info 7 TimeUnit/DAYS conds])))
      (is (= {:op :gcp.storage/BlobSignPostPolicyV4 :blobInfo blob-info :duration 7 :unit TimeUnit/DAYS :opts opts}
             (gsc/->BlobSignPostPolicyV4 [blob-info 7 TimeUnit/DAYS opts])))
      (is (= {:op :gcp.storage/BlobSignPostPolicyV4 :blobInfo blob-info :duration 7 :unit TimeUnit/DAYS :opts {}}
             (gsc/->BlobSignPostPolicyV4 [blob-info 7 TimeUnit/DAYS {}])))
      (is (= {:op :gcp.storage/BlobSignPostPolicyV4 :storage client :blobInfo blob-info :duration 7 :unit TimeUnit/DAYS :fields fields}
             (gsc/->BlobSignPostPolicyV4 [client blob-info 7 TimeUnit/DAYS fields])))
      (is (= {:op :gcp.storage/BlobSignPostPolicyV4 :storage client :blobInfo blob-info :duration 7 :unit TimeUnit/DAYS :conditions conds}
             (gsc/->BlobSignPostPolicyV4 [client blob-info 7 TimeUnit/DAYS conds])))
      (is (= {:op :gcp.storage/BlobSignPostPolicyV4 :storage client :blobInfo blob-info :duration 7 :unit TimeUnit/DAYS :opts opts}
             (gsc/->BlobSignPostPolicyV4 [client blob-info 7 TimeUnit/DAYS opts])))
      (is (= {:op :gcp.storage/BlobSignPostPolicyV4 :blobInfo blob-info :duration 7 :unit TimeUnit/DAYS :fields fields :conditions conds}
             (gsc/->BlobSignPostPolicyV4 [blob-info 7 TimeUnit/DAYS fields conds])))
      (is (= {:op :gcp.storage/BlobSignPostPolicyV4 :blobInfo blob-info :duration 7 :unit TimeUnit/DAYS :fields fields :opts opts}
             (gsc/->BlobSignPostPolicyV4 [blob-info 7 TimeUnit/DAYS fields opts])))
      (is (= {:op :gcp.storage/BlobSignPostPolicyV4 :blobInfo blob-info :duration 7 :unit TimeUnit/DAYS :conditions conds :opts opts}
             (gsc/->BlobSignPostPolicyV4 [blob-info 7 TimeUnit/DAYS conds opts])))
      (is (= {:op :gcp.storage/BlobSignPostPolicyV4 :storage client :blobInfo blob-info :duration 7 :unit TimeUnit/DAYS :fields fields :conditions conds}
             (gsc/->BlobSignPostPolicyV4 [client blob-info 7 TimeUnit/DAYS fields conds])))
      (is (= {:op :gcp.storage/BlobSignPostPolicyV4 :storage client :blobInfo blob-info :duration 7 :unit TimeUnit/DAYS :fields fields :opts opts}
             (gsc/->BlobSignPostPolicyV4 [client blob-info 7 TimeUnit/DAYS fields opts])))
      (is (= {:op :gcp.storage/BlobSignPostPolicyV4 :storage client :blobInfo blob-info :duration 7 :unit TimeUnit/DAYS :conditions conds :opts opts}
             (gsc/->BlobSignPostPolicyV4 [client blob-info 7 TimeUnit/DAYS conds opts])))
      (is (= {:op :gcp.storage/BlobSignPostPolicyV4 :blobInfo blob-info :duration 7 :unit TimeUnit/DAYS :fields fields :conditions conds :opts opts}
             (gsc/->BlobSignPostPolicyV4 [blob-info 7 TimeUnit/DAYS fields conds opts])))
      (is (= {:op :gcp.storage/BlobSignPostPolicyV4 :storage client :blobInfo blob-info :duration 7 :unit TimeUnit/DAYS :fields fields :conditions conds :opts opts}
             (gsc/->BlobSignPostPolicyV4 [client blob-info 7 TimeUnit/DAYS fields conds opts])))))

  (testing "compose-blobs (->BlobCompose)"
    (let [req {:sourceBlobs ["a" {:name "b" :generation 42} {:name "c"}]
               :target      {:blobId {:bucket "b" :name "out"}}}
          built (S/ComposeRequest-from-edn (assoc req
                                                  :targetOptions {:doesNotExist true :userProject "p"}
                                                  :deleteSourceObjects true))]
      (is (= {:op :gcp.storage/BlobCompose :request req} (gsc/->BlobCompose [req])))
      (is (= {:op :gcp.storage/BlobCompose :request req} (gsc/->BlobCompose [{:request req}])))
      (is (= {:op :gcp.storage/BlobCompose :storage client :request req} (gsc/->BlobCompose [client req])))
      (is (= {:op :gcp.storage/BlobCompose :request {:sourceBlobs ["a" "b"] :target blob-info}}
             (gsc/->BlobCompose [["a" "b"] blob-info])))
      (is (= {:op :gcp.storage/BlobCompose :storage client :request {:sourceBlobs ["a" "b"] :target blob-info}}
             (gsc/->BlobCompose [client ["a" "b"] blob-info])))
      (is (= {:op :gcp.storage/BlobCompose :request {:sourceBlobs ["a"] :target blob-info :targetOptions {:doesNotExist true}}}
             (gsc/->BlobCompose [["a"] blob-info {:doesNotExist true}])))
      (is (= {:op :gcp.storage/BlobCompose :request {:sourceBlobs ["a" "b"] :target {:blobId {:bucket "b" :name "out"}}}}
             (gsc/->BlobCompose ["b" ["a" "b"] "out"])))
      (is (= {:op :gcp.storage/BlobCompose :storage client :request {:sourceBlobs ["a"] :target blob-info :targetOptions {:doesNotExist true}}}
             (gsc/->BlobCompose [client ["a"] blob-info {:doesNotExist true}])))
      (is (= {:op :gcp.storage/BlobCompose :storage client :request {:sourceBlobs ["a" "b"] :target {:blobId {:bucket "b" :name "out"}}}}
             (gsc/->BlobCompose [client "b" ["a" "b"] "out"])))
      (is (= {:op :gcp.storage/BlobCompose :request {:sourceBlobs ["a" "b"] :target {:blobId {:bucket "b" :name "out"}} :targetOptions {:doesNotExist true}}}
             (gsc/->BlobCompose ["b" ["a" "b"] "out" {:doesNotExist true}])))
      (is (= {:op :gcp.storage/BlobCompose :storage client :request {:sourceBlobs ["a" "b"] :target {:blobId {:bucket "b" :name "out"}} :targetOptions {:doesNotExist true}}}
             (gsc/->BlobCompose [client "b" ["a" "b"] "out" {:doesNotExist true}])))
      (is (thrown? clojure.lang.ExceptionInfo (gsc/->BlobCompose [{:sourceBlobs ["a"]}])))
      (is (thrown? clojure.lang.ExceptionInfo (gsc/->BlobCompose [{:target blob-info}])))
      (is (instance? Storage$ComposeRequest built))
      (is (= {:op :gcp.storage/BlobCompose :request built} (gsc/->BlobCompose [built])))
      (is (= [{:name "a" :generation nil} {:name "b" :generation 42} {:name "c" :generation nil}]
             (mapv (fn [s] {:name (.getName s) :generation (.getGeneration s)}) (.getSourceBlobs built))))
      (is (= "out" (.getName (.getBlobId (.getTarget built)))))
      (is (true? (.isDeleteSourceObjects built)))
      (is (= 2 (count (.getTargetOptions built))))))

  (testing "reader (->BlobReader)"
    (is (= {:op :gcp.storage/BlobReader :blobId blob-id} (gsc/->BlobReader [blob-id])))
    (is (= {:op :gcp.storage/BlobReader :blobId "gs://b/n"} (gsc/->BlobReader ["gs://b/n"])))
    (is (= {:op :gcp.storage/BlobReader :blobId blob-id} (gsc/->BlobReader [{:blobId blob-id}])))
    (is (= {:op :gcp.storage/BlobReader :blobId blob-id} (gsc/->BlobReader ["b" "n"])))
    (is (= {:op :gcp.storage/BlobReader :blobId blob-id :opts {:userProject "p"}} (gsc/->BlobReader [blob-id {:userProject "p"}])))
    (is (= {:op :gcp.storage/BlobReader :storage client :blobId blob-id} (gsc/->BlobReader [client blob-id])))
    (is (= {:op :gcp.storage/BlobReader :storage client :blobId blob-id} (gsc/->BlobReader [client "b" "n"])))
    (is (= {:op :gcp.storage/BlobReader :blobId blob-id :opts {:userProject "p"}} (gsc/->BlobReader ["b" "n" {:userProject "p"}])))
    (is (= {:op :gcp.storage/BlobReader :storage client :blobId blob-id :opts {:userProject "p"}} (gsc/->BlobReader [client blob-id {:userProject "p"}])))
    (is (= {:op :gcp.storage/BlobReader :storage client :blobId blob-id :opts {:userProject "p"}} (gsc/->BlobReader [client "b" "n" {:userProject "p"}]))))

  (testing "writer (->BlobWriter)"
    (let [url-str "https://storage.googleapis.com/b/n?X-Goog-Signature=abc"
          url     (.toURL (URI/create url-str))]
      (is (= {:op :gcp.storage/BlobWriter :blobInfo blob-info} (gsc/->BlobWriter [blob-info])))
      (is (= {:op :gcp.storage/BlobWriter :blobInfo blob-info} (gsc/->BlobWriter [{:blobInfo blob-info}])))
      (is (= {:op :gcp.storage/BlobWriter :blobInfo blob-info :opts {:doesNotExist true}}
             (gsc/->BlobWriter [blob-info {:doesNotExist true}])))
      (is (= {:op :gcp.storage/BlobWriter :storage client :blobInfo blob-info}
             (gsc/->BlobWriter [client blob-info])))
      (is (= {:op :gcp.storage/BlobWriter :storage client :blobInfo blob-info :opts {:doesNotExist true}}
             (gsc/->BlobWriter [client blob-info {:doesNotExist true}])))
      (is (= {:op :gcp.storage/BlobWriter :signedURL url} (gsc/->BlobWriter [url])))
      (is (= {:op :gcp.storage/BlobWriter :signedURL url-str} (gsc/->BlobWriter [url-str])))
      (is (= {:op :gcp.storage/BlobWriter :signedURL url-str} (gsc/->BlobWriter [{:signedURL url-str}])))
      (is (= {:op :gcp.storage/BlobWriter :storage client :signedURL url} (gsc/->BlobWriter [client url])))
      (is (= {:op :gcp.storage/BlobWriter :storage client :signedURL url-str} (gsc/->BlobWriter [client url-str])))
      (is (thrown? clojure.lang.ExceptionInfo (gsc/->BlobWriter ["not-a-url"])))))

  (testing "blob-read-session (->BlobReadSession)"
    (is (= {:op :gcp.storage/BlobReadSession :blobId blob-id} (gsc/->BlobReadSession [blob-id])))
    (is (= {:op :gcp.storage/BlobReadSession :blobId "gs://b/n"} (gsc/->BlobReadSession ["gs://b/n"])))
    (is (= {:op :gcp.storage/BlobReadSession :blobId blob-id} (gsc/->BlobReadSession [{:blobId blob-id}])))
    (is (= {:op :gcp.storage/BlobReadSession :blobId blob-id} (gsc/->BlobReadSession ["b" "n"])))
    (is (= {:op :gcp.storage/BlobReadSession :blobId blob-id :opts {:userProject "p"}} (gsc/->BlobReadSession [blob-id {:userProject "p"}])))
    (is (= {:op :gcp.storage/BlobReadSession :storage client :blobId blob-id} (gsc/->BlobReadSession [client blob-id])))
    (is (= {:op :gcp.storage/BlobReadSession :storage client :blobId blob-id} (gsc/->BlobReadSession [client "b" "n"])))
    (is (= {:op :gcp.storage/BlobReadSession :blobId blob-id :opts {:userProject "p"}} (gsc/->BlobReadSession ["b" "n" {:userProject "p"}])))
    (is (= {:op :gcp.storage/BlobReadSession :storage client :blobId blob-id :opts {:userProject "p"}} (gsc/->BlobReadSession [client blob-id {:userProject "p"}])))
    (is (= {:op :gcp.storage/BlobReadSession :storage client :blobId blob-id :opts {:userProject "p"}} (gsc/->BlobReadSession [client "b" "n" {:userProject "p"}]))))

  (testing "blob-appendable-upload (->BlobAppendableUpload)"
    (let [cfg      {:closeAction "FINALIZE_WHEN_CLOSING"
                    :flushPolicy {:minFlushSize 262144 :maxPendingBytes 1048576}}
          cfg-inst (BlobAppendableUploadConfig/from-edn cfg)
          opts     {:doesNotExist true}]
      (is (= {:op :gcp.storage/BlobAppendableUpload :blobInfo blob-info}
             (gsc/->BlobAppendableUpload [blob-info])))
      (is (= {:op :gcp.storage/BlobAppendableUpload :blobInfo blob-info :uploadConfig cfg}
             (gsc/->BlobAppendableUpload [{:blobInfo blob-info :uploadConfig cfg}])))
      (is (= {:op :gcp.storage/BlobAppendableUpload :storage client :blobInfo blob-info}
             (gsc/->BlobAppendableUpload [client blob-info])))
      (is (= {:op :gcp.storage/BlobAppendableUpload :blobInfo blob-info :uploadConfig cfg}
             (gsc/->BlobAppendableUpload [blob-info cfg])))
      (is (= {:op :gcp.storage/BlobAppendableUpload :blobInfo blob-info :uploadConfig cfg-inst}
             (gsc/->BlobAppendableUpload [blob-info cfg-inst])))
      (is (= {:op :gcp.storage/BlobAppendableUpload :storage client :blobInfo blob-info :uploadConfig cfg}
             (gsc/->BlobAppendableUpload [client blob-info cfg])))
      (is (= {:op :gcp.storage/BlobAppendableUpload :blobInfo blob-info :uploadConfig cfg :opts opts}
             (gsc/->BlobAppendableUpload [blob-info cfg opts])))
      (is (= {:op :gcp.storage/BlobAppendableUpload :storage client :blobInfo blob-info :uploadConfig cfg :opts opts}
             (gsc/->BlobAppendableUpload [client blob-info cfg opts])))))

  (testing "generated fluent static-factory roots (FlushPolicy, BlobAppendableUploadConfig, RangeSpec)"
    (let [fp-max (FlushPolicy/from-edn {:maxFlushSize 1048576})
          fp-min (FlushPolicy/from-edn {:minFlushSize 262144 :maxPendingBytes 2097152})
          cfg    (BlobAppendableUploadConfig/from-edn {:closeAction "FINALIZE_WHEN_CLOSING"
                                                      :flushPolicy {:minFlushSize 262144}})
          r-all  (RangeSpec/from-edn nil)
          r-beg  (RangeSpec/from-edn 10)
          r-len  (RangeSpec/from-edn {:begin 10 :maxLength 20})]
      (is (instance? FlushPolicy$MaxFlushSizeFlushPolicy fp-max))
      (is (= {:maxFlushSize 1048576} (FlushPolicy/to-edn fp-max)))
      (is (instance? FlushPolicy$MinFlushSizeFlushPolicy fp-min))
      (is (= {:minFlushSize 262144 :maxPendingBytes 2097152} (FlushPolicy/to-edn fp-min)))
      (is (instance? BlobAppendableUploadConfig cfg))
      (is (= {:closeAction "FINALIZE_WHEN_CLOSING"
              :flushPolicy {:minFlushSize 262144 :maxPendingBytes 16777216}}
             (BlobAppendableUploadConfig/to-edn cfg)))
      (is (instance? RangeSpec r-all))
      (is (= {:begin 0} (RangeSpec/to-edn r-all)))
      (is (= {:begin 10} (RangeSpec/to-edn r-beg)))
      (is (= {:begin 10 :maxLength 20} (RangeSpec/to-edn r-len))))))

(def acl {:entity {:type "USER" :email "p@example.com"} :role "OWNER"})
(def entity {:type "USER" :email "p@example.com"})

(deftest acl-test
  (testing "list-acls (->AclList)"
    (is (= {:op :gcp.storage/AclList :bucket "b"} (gsc/->AclList ["b"])))
    (is (= {:op :gcp.storage/AclList :blobId blob-id} (gsc/->AclList [blob-id])))
    (is (= {:op :gcp.storage/AclList :blobId "gs://b/n"} (gsc/->AclList ["gs://b/n"])))
    (is (= {:op :gcp.storage/AclList :storage client :bucket "b"} (gsc/->AclList [client "b"])))
    (is (= {:op :gcp.storage/AclList :bucket "b" :opts {:userProject "p"}} (gsc/->AclList ["b" {:userProject "p"}])))
    (is (= {:op :gcp.storage/AclList :bucket "b"} (gsc/->AclList [{:bucket "b"}])))
    (is (thrown? clojure.lang.ExceptionInfo (gsc/->AclList [blob-id {:userProject "p"}])))
    (is (thrown? clojure.lang.ExceptionInfo (gsc/->AclList [{:blobId blob-id :opts {:userProject "p"}}]))))

  (testing "create-acl (->AclCreate)"
    (is (= {:op :gcp.storage/AclCreate :bucket "b" :acl acl} (gsc/->AclCreate ["b" acl])))
    (is (= {:op :gcp.storage/AclCreate :blobId blob-id :acl acl} (gsc/->AclCreate [blob-id acl])))
    (is (= {:op :gcp.storage/AclCreate :blobId "gs://b/n" :acl acl} (gsc/->AclCreate ["gs://b/n" acl])))
    (is (= {:op :gcp.storage/AclCreate :storage client :bucket "b" :acl acl} (gsc/->AclCreate [client "b" acl])))
    (is (= {:op :gcp.storage/AclCreate :bucket "b" :acl acl :opts {:userProject "p"}} (gsc/->AclCreate ["b" acl {:userProject "p"}])))
    (is (= {:op :gcp.storage/AclCreate :bucket "b" :acl acl} (gsc/->AclCreate [{:bucket "b" :acl acl}])))
    (is (thrown? clojure.lang.ExceptionInfo (gsc/->AclCreate [blob-id acl {:userProject "p"}]))))

  (testing "get-acl (->AclGet)"
    (is (= {:op :gcp.storage/AclGet :bucket "b" :entity entity} (gsc/->AclGet ["b" entity])))
    (is (= {:op :gcp.storage/AclGet :blobId blob-id :entity entity} (gsc/->AclGet [blob-id entity])))
    (is (= {:op :gcp.storage/AclGet :blobId "gs://b/n" :entity entity} (gsc/->AclGet ["gs://b/n" entity])))
    (is (= {:op :gcp.storage/AclGet :storage client :bucket "b" :entity entity} (gsc/->AclGet [client "b" entity])))
    (is (= {:op :gcp.storage/AclGet :bucket "b" :entity entity :opts {:userProject "p"}} (gsc/->AclGet ["b" entity {:userProject "p"}])))
    (is (thrown? clojure.lang.ExceptionInfo (gsc/->AclGet ["gs://b/n" entity {:userProject "p"}]))))

  (testing "delete-acl (->AclDelete)"
    (is (= {:op :gcp.storage/AclDelete :bucket "b" :entity entity} (gsc/->AclDelete ["b" entity])))
    (is (= {:op :gcp.storage/AclDelete :blobId blob-id :entity entity} (gsc/->AclDelete [blob-id entity])))
    (is (= {:op :gcp.storage/AclDelete :blobId "gs://b/n" :entity entity} (gsc/->AclDelete ["gs://b/n" entity])))
    (is (= {:op :gcp.storage/AclDelete :storage client :bucket "b" :entity entity} (gsc/->AclDelete [client "b" entity])))
    (is (= {:op :gcp.storage/AclDelete :bucket "b" :entity entity :opts {:userProject "p"}} (gsc/->AclDelete ["b" entity {:userProject "p"}]))))

  (testing "update-acl (->AclUpdate)"
    (is (= {:op :gcp.storage/AclUpdate :bucket "b" :acl acl} (gsc/->AclUpdate ["b" acl])))
    (is (= {:op :gcp.storage/AclUpdate :blobId blob-id :acl acl} (gsc/->AclUpdate [blob-id acl])))
    (is (= {:op :gcp.storage/AclUpdate :blobId "gs://b/n" :acl acl} (gsc/->AclUpdate ["gs://b/n" acl])))
    (is (= {:op :gcp.storage/AclUpdate :storage client :bucket "b" :acl acl} (gsc/->AclUpdate [client "b" acl])))
    (is (= {:op :gcp.storage/AclUpdate :bucket "b" :acl acl :opts {:userProject "p"}} (gsc/->AclUpdate ["b" acl {:userProject "p"}]))))

  (testing "default-acl-list (->DefaultAclList)"
    (is (= {:op :gcp.storage/DefaultAclList :bucket "b"} (gsc/->DefaultAclList ["b"])))
    (is (= {:op :gcp.storage/DefaultAclList :storage client :bucket "b"} (gsc/->DefaultAclList [client "b"]))))

  (testing "default-acl-get (->DefaultAclGet)"
    (is (= {:op :gcp.storage/DefaultAclGet :bucket "b" :entity entity} (gsc/->DefaultAclGet ["b" entity])))
    (is (= {:op :gcp.storage/DefaultAclGet :storage client :bucket "b" :entity entity} (gsc/->DefaultAclGet [client "b" entity]))))

  (testing "default-acl-create (->DefaultAclCreate)"
    (is (= {:op :gcp.storage/DefaultAclCreate :bucket "b" :acl acl} (gsc/->DefaultAclCreate ["b" acl])))
    (is (= {:op :gcp.storage/DefaultAclCreate :storage client :bucket "b" :acl acl} (gsc/->DefaultAclCreate [client "b" acl]))))

  (testing "default-acl-update (->DefaultAclUpdate)"
    (is (= {:op :gcp.storage/DefaultAclUpdate :bucket "b" :acl acl} (gsc/->DefaultAclUpdate ["b" acl])))
    (is (= {:op :gcp.storage/DefaultAclUpdate :storage client :bucket "b" :acl acl} (gsc/->DefaultAclUpdate [client "b" acl]))))

  (testing "default-acl-delete (->DefaultAclDelete)"
    (is (= {:op :gcp.storage/DefaultAclDelete :bucket "b" :entity entity} (gsc/->DefaultAclDelete ["b" entity])))
    (is (= {:op :gcp.storage/DefaultAclDelete :storage client :bucket "b" :entity entity} (gsc/->DefaultAclDelete [client "b" entity])))))

(def hmac-meta {:serviceAccount {:email "sa@example.com"} :accessId "aid" :state "ACTIVE"})
(def hmac-state "INACTIVE")
(def service-account {:email "sa@example.com"})

(deftest hmac-keys-test
  (testing "list-hmac-keys (->HmacKeysList)"
    (is (= {:op :gcp.storage/HmacKeysList} (gsc/->HmacKeysList [])))
    (is (= {:op :gcp.storage/HmacKeysList :storage client} (gsc/->HmacKeysList [client])))
    (is (= {:op :gcp.storage/HmacKeysList :opts {:projectId "p"}} (gsc/->HmacKeysList [{:projectId "p"}])))
    (is (= {:op :gcp.storage/HmacKeysList :storage client :opts {:projectId "p"}} (gsc/->HmacKeysList [client {:projectId "p"}]))))

  (testing "get-hmac-key (->HmacKeyGet)"
    (is (= {:op :gcp.storage/HmacKeyGet :accessId "aid"} (gsc/->HmacKeyGet ["aid"])))
    (is (= {:op :gcp.storage/HmacKeyGet :storage client :accessId "aid"} (gsc/->HmacKeyGet [client "aid"])))
    (is (= {:op :gcp.storage/HmacKeyGet :accessId "aid" :opts {:userProject "p"}} (gsc/->HmacKeyGet ["aid" {:userProject "p"}])))
    (is (= {:op :gcp.storage/HmacKeyGet :storage client :accessId "aid" :opts {:userProject "p"}} (gsc/->HmacKeyGet [client "aid" {:userProject "p"}]))))

  (testing "create-hmac-key (->HmacKeyCreate)"
    (is (= {:op :gcp.storage/HmacKeyCreate :serviceAccount service-account} (gsc/->HmacKeyCreate [service-account])))
    (is (= {:op :gcp.storage/HmacKeyCreate :storage client :serviceAccount service-account} (gsc/->HmacKeyCreate [client service-account])))
    (is (= {:op :gcp.storage/HmacKeyCreate :serviceAccount service-account :opts {:userProject "p"}} (gsc/->HmacKeyCreate [service-account {:userProject "p"}])))
    (is (= {:op :gcp.storage/HmacKeyCreate :storage client :serviceAccount service-account :opts {:userProject "p"}} (gsc/->HmacKeyCreate [client service-account {:userProject "p"}]))))

  (testing "update-hmac-key (->HmacKeyUpdate)"
    (is (= {:op :gcp.storage/HmacKeyUpdate :hmacKeyMetadata hmac-meta :state hmac-state} (gsc/->HmacKeyUpdate [hmac-meta hmac-state])))
    (is (= {:op :gcp.storage/HmacKeyUpdate :storage client :hmacKeyMetadata hmac-meta :state hmac-state} (gsc/->HmacKeyUpdate [client hmac-meta hmac-state])))
    (is (= {:op :gcp.storage/HmacKeyUpdate :hmacKeyMetadata hmac-meta :state hmac-state :opts {:userProject "p"}} (gsc/->HmacKeyUpdate [hmac-meta hmac-state {:userProject "p"}])))
    (is (= {:op :gcp.storage/HmacKeyUpdate :storage client :hmacKeyMetadata hmac-meta :state hmac-state :opts {:userProject "p"}} (gsc/->HmacKeyUpdate [client hmac-meta hmac-state {:userProject "p"}]))))

  (testing "delete-hmac-key (->HmacKeyDelete)"
    (is (= {:op :gcp.storage/HmacKeyDelete :hmacKeyMetadata hmac-meta} (gsc/->HmacKeyDelete [hmac-meta])))
    (is (= {:op :gcp.storage/HmacKeyDelete :storage client :hmacKeyMetadata hmac-meta} (gsc/->HmacKeyDelete [client hmac-meta])))
    (is (= {:op :gcp.storage/HmacKeyDelete :hmacKeyMetadata hmac-meta :opts {:userProject "p"}} (gsc/->HmacKeyDelete [hmac-meta {:userProject "p"}])))
    (is (= {:op :gcp.storage/HmacKeyDelete :storage client :hmacKeyMetadata hmac-meta :opts {:userProject "p"}} (gsc/->HmacKeyDelete [client hmac-meta {:userProject "p"}])))))

(def notif-info {:topic "projects/p/topics/t" :payloadFormat "NONE"})

(deftest notification-test
  (testing "list-notifications (->NotificationsList)"
    (is (= {:op :gcp.storage/NotificationsList :bucket "b"} (gsc/->NotificationsList ["b"])))
    (is (= {:op :gcp.storage/NotificationsList :storage client :bucket "b"} (gsc/->NotificationsList [client "b"]))))

  (testing "get-notification (->NotificationGet)"
    (is (= {:op :gcp.storage/NotificationGet :bucket "b" :notificationId "n1"} (gsc/->NotificationGet ["b" "n1"])))
    (is (= {:op :gcp.storage/NotificationGet :storage client :bucket "b" :notificationId "n1"} (gsc/->NotificationGet [client "b" "n1"]))))

  (testing "create-notification (->NotificationCreate)"
    (is (= {:op :gcp.storage/NotificationCreate :bucket "b" :notificationInfo notif-info} (gsc/->NotificationCreate ["b" notif-info])))
    (is (= {:op :gcp.storage/NotificationCreate :storage client :bucket "b" :notificationInfo notif-info} (gsc/->NotificationCreate [client "b" notif-info])))
    (is (thrown? clojure.lang.ExceptionInfo
                 (gsc/->NotificationCreate ["b" {:topic "t" :payloadFormat "NONE"}]))))

  (testing "delete-notification (->NotificationDelete)"
    (is (= {:op :gcp.storage/NotificationDelete :bucket "b" :notificationId "n1"} (gsc/->NotificationDelete ["b" "n1"])))
    (is (= {:op :gcp.storage/NotificationDelete :storage client :bucket "b" :notificationId "n1"} (gsc/->NotificationDelete [client "b" "n1"])))))

(def policy {:version 3})

(deftest iam-test
  (testing "get-iam-policy (->IamPolicyGet)"
    (is (= {:op :gcp.storage/IamPolicyGet :bucket "b"} (gsc/->IamPolicyGet ["b"])))
    (is (= {:op :gcp.storage/IamPolicyGet :storage client :bucket "b"} (gsc/->IamPolicyGet [client "b"])))
    (is (= {:op :gcp.storage/IamPolicyGet :bucket "b" :opts {:userProject "p"}} (gsc/->IamPolicyGet ["b" {:userProject "p"}])))
    (is (= {:op :gcp.storage/IamPolicyGet :storage client :bucket "b" :opts {:userProject "p"}} (gsc/->IamPolicyGet [client "b" {:userProject "p"}]))))

  (testing "set-iam-policy (->IamPolicySet)"
    (is (= {:op :gcp.storage/IamPolicySet :bucket "b" :policy policy} (gsc/->IamPolicySet ["b" policy])))
    (is (= {:op :gcp.storage/IamPolicySet :storage client :bucket "b" :policy policy} (gsc/->IamPolicySet [client "b" policy])))
    (is (= {:op :gcp.storage/IamPolicySet :bucket "b" :policy policy :opts {:userProject "p"}} (gsc/->IamPolicySet ["b" policy {:userProject "p"}])))
    (is (= {:op :gcp.storage/IamPolicySet :storage client :bucket "b" :policy policy :opts {:userProject "p"}} (gsc/->IamPolicySet [client "b" policy {:userProject "p"}]))))

  (testing "test-iam-permissions (->IamPermissionsTest)"
    (is (= {:op :gcp.storage/IamPermissionsTest :bucket "b" :permissions ["p1"]} (gsc/->IamPermissionsTest ["b" ["p1"]])))
    (is (= {:op :gcp.storage/IamPermissionsTest :storage client :bucket "b" :permissions ["p1"]} (gsc/->IamPermissionsTest [client "b" ["p1"]])))
    (is (= {:op :gcp.storage/IamPermissionsTest :bucket "b" :permissions ["p1"] :opts {:userProject "p"}} (gsc/->IamPermissionsTest ["b" ["p1"] {:userProject "p"}])))
    (is (= {:op :gcp.storage/IamPermissionsTest :storage client :bucket "b" :permissions ["p1"] :opts {:userProject "p"}} (gsc/->IamPermissionsTest [client "b" ["p1"] {:userProject "p"}])))))

(deftest service-account-test
  (testing "get-service-account (->ServiceAccountGet)"
    (is (= {:op :gcp.storage/ServiceAccountGet :projectId "my-project"} (gsc/->ServiceAccountGet ["my-project"])))
    (is (= {:op :gcp.storage/ServiceAccountGet :projectId "my-project"} (gsc/->ServiceAccountGet [{:projectId "my-project"}])))
    (is (= {:op :gcp.storage/ServiceAccountGet :storage client :projectId "my-project"} (gsc/->ServiceAccountGet [client "my-project"])))
    (is (thrown? clojure.lang.ExceptionInfo (gsc/->ServiceAccountGet [""])))))

(deftest batch-test
  (testing "batch (->Batch)"
    (let [ops [{:op :get :blobId {:bucket "b" :name "o1"} :opts {:userProject "p"}}
               {:op :gcp.storage/BlobUpdate :blobInfo {:blobId {:bucket "b" :name "o2"} :contentType "text/plain"}}
               {:op :delete :blobId "gs://b/o3"}]]
      (is (= {:op :gcp.storage/Batch} (gsc/->Batch [])))
      (is (= {:op :gcp.storage/Batch :storage client} (gsc/->Batch [client])))
      (is (= {:op :gcp.storage/Batch :ops ops} (gsc/->Batch [ops])))
      (is (= {:op :gcp.storage/Batch :storage client :ops ops} (gsc/->Batch [client ops])))
      (is (= {:op :gcp.storage/Batch :storage client :ops ops} (gsc/->Batch [{:storage client :ops ops}])))
      (is (instance? StorageBatch (gcp.storage/batch client))))))

(deftest dwim-discovery-and-diagnostics-test
  (testing "discover-commands finds all 51 commands with valid facades, schemas, and execute! methods"
    (let [cmds (dwim/discover-commands 'gcp.storage.core)]
      (is (= 51 (count cmds)))
      (doseq [[op cmd] cmds]
        (is (resolve (:facade cmd)) (str "missing facade for " op))
        (is (g/schema op) (str "missing schema for " op))
        (is (get-method g/-execute! op) (str "missing g/-execute! method for " op)))))

  (testing "calling a generated [& args] facade with invalid arity throws DWIM ExceptionInfo (not ArityException)"
    (try
      (gcp.storage/get-bucket)
      (is false "expected ExceptionInfo for 0-arg call to gcp.storage/get-bucket")
      (catch clojure.lang.ExceptionInfo ex
        (is (= 0 (:arity (ex-data ex))))
        (is (re-find #"Invalid arity" (ex-message ex))))))

  (testing "arity errors produce dwim ArityException without internal errors"
    (try
      (gsc/->BucketList [1 2 3])
      (is false "expected ArityException")
      (catch clojure.lang.ExceptionInfo e
        (let [data (ex-data e)]
          (is (not (contains? data :issue-url)))
          (is (= 'gcp.storage/list-buckets (:facade data)))
          (is (= :gcp.storage/BucketList (:cmd data)))
          (is (= 3 (:arity data)))
          (is (string/includes? (ex-message e) "Invalid arity for gcp.storage/list-buckets"))))))

  (testing "parse errors produce dwim ParseException with suggested forms"
    (try
      (gsc/->BucketGet [""])
      (is false "expected ParseException")
      (catch clojure.lang.ExceptionInfo e
        (let [data (ex-data e)]
          (is (not (contains? data :issue-url)))
          (is (= 'gcp.storage/get-bucket (:facade data)))
          (is (= :gcp.storage/BucketGet (:cmd data)))
          (is (= 1 (:arity data)))
          (is (seq (:suggested-forms data)))
          (is (string/includes? (ex-message e) "(clojure.repl/doc gcp.storage/get-bucket)")))))))

(deftest custom-namespaces-test
  (testing "StorageOptions roundtrip, :quotaProjectId fix, and HTTP/gRPC transport selection"
    (let [interval (java.time.Duration/ofSeconds 90)
          opts (SO/from-edn {:projectId              "p1"
                             :quotaProjectId         "qp1"
                             :enableOtelMetrics      true
                             :enableOtelDebugMetrics false
                             :metricInterval         interval})
          edn  (SO/to-edn opts)
          grpc-explicit (SO/from-edn {:projectId "p1" :transport :grpc})
          grpc-inferred (SO/from-edn {:projectId                        "p1"
                                      :attemptDirectPath                true
                                      :enableGrpcClientMetrics          false
                                      :terminationAwaitJavaTimeDuration (java.time.Duration/ofSeconds 5)})]
      (is (instance? StorageOptions opts))
      (is (instance? HttpStorageOptions opts))
      (is (identical? opts (SO/from-edn opts)))
      (is (= :http (:transport edn)))
      (is (= "p1" (:projectId edn)))
      (is (= "qp1" (:quotaProjectId edn)))
      (is (not (contains? edn :quoteProjectId)))
      (is (true? (:enableOtelMetrics edn)))
      (is (false? (:enableOtelDebugMetrics edn)))
      (is (= interval (:metricInterval edn)))
      (is (instance? GrpcStorageOptions grpc-explicit))
      (is (= :grpc (:transport (SO/to-edn grpc-explicit))))
      (is (instance? GrpcStorageOptions grpc-inferred))
      (is (= :grpc (:transport (SO/to-edn grpc-inferred))))
      (is (thrown? clojure.lang.ExceptionInfo
                   (SO/from-edn {:transport :http :attemptDirectPath true})))
      (is (= {:op      :gcp.storage/BlobReadSession
              :storage {:projectId "p1" :transport :grpc}
              :blobId  "gs://b/n"}
             (gsc/->BlobReadSession [{:projectId "p1" :transport :grpc} "gs://b/n"])))))

  (testing "StorageRetryStrategy/from-edn handles strategies, nil, and instances"
    (is (instance? StorageRetryStrategy (SRS/from-edn {:strategy :uniform})))
    (is (= (class (StorageRetryStrategy/getUniformStorageRetryStrategy))
           (class (SRS/from-edn {:strategy :uniform}))))
    (is (instance? StorageRetryStrategy (SRS/from-edn {:strategy :legacy})))
    (is (= (class (StorageRetryStrategy/getLegacyStorageRetryStrategy))
           (class (SRS/from-edn {:strategy :legacy}))))
    (is (= (StorageRetryStrategy/getDefaultStorageRetryStrategy)
           (SRS/from-edn {:strategy :default})))
    (is (= (StorageRetryStrategy/getDefaultStorageRetryStrategy)
           (SRS/from-edn nil)))
    (let [inst (StorageRetryStrategy/getUniformStorageRetryStrategy)]
      (is (identical? inst (SRS/from-edn inst)))))

  (testing "Cors/Origin-from-edn throws on invalid input"
    (is (thrown? clojure.lang.ExceptionInfo
                 (Cors/Origin-from-edn {:invalid true}))))

  (testing "PostPolicyV4 custom conversions and roundtrips"
    (let [fields-edn {:acl                   "public-read"
                      :cacheControl          "max-age=3600"
                      :contentDisposition    "inline"
                      :contentEncoding       "gzip"
                      :contentType           "image/jpeg"
                      :expires               "2026-12-31T00:00:00Z"
                      :successActionRedirect "https://example.com/done"
                      :successActionStatus   201
                      :customMetadata        {:env "prod" :x-goog-meta-team "core"}}
          fields-obj (PostPolicyV4/PostFieldsV4-from-edn fields-edn)
          fields-map (PostPolicyV4/PostFieldsV4-from-edn {:fieldsMap {:acl "private"}})
          conds-edn  [{:type "MATCHES" :field "acl" :value "public-read"}
                      {:type "STARTS_WITH" :field "key" :value "uploads/"}
                      {:type "MATCHES" :field "expires" :value "2026-12-31T00:00:00Z"}
                      {:field "success_action_status" :value 201}
                      {:type "CONTENT_LENGTH_RANGE" :min 10 :max 1024}]
          conds-obj  (PostPolicyV4/PostConditionsV4-from-edn conds-edn)
          doc-obj    (PostPolicyV4/PostPolicyV4Document-from-edn {:expiration "2026-12-31T00:00:00Z"
                                                                :conditions conds-obj})
          policy-edn {:url    "https://storage.googleapis.com/my-bucket"
                      :fields {:key "uploads/a.jpg" :policy "abc"}}
          policy-obj (PostPolicyV4/from-edn policy-edn)]
      (is (instance? PostPolicyV4$PostFieldsV4 fields-obj))
      (is (= "prod" (get (.getFieldsMap fields-obj) "x-goog-meta-env")))
      (is (= "core" (get (.getFieldsMap fields-obj) "x-goog-meta-team")))
      (is (= {:fieldsMap {:acl "private"}} (PostPolicyV4/PostFieldsV4-to-edn fields-map)))
      (is (instance? PostPolicyV4$PostConditionsV4 conds-obj))
      (is (= [{:type "MATCHES" :field "acl" :value "public-read"}
              {:type "STARTS_WITH" :field "key" :value "uploads/"}
              {:type "MATCHES" :field "expires" :value "2026-12-31T00:00:00Z"}
              {:type "MATCHES" :field "success_action_status" :value 201}
              {:type "CONTENT_LENGTH_RANGE" :min 10 :max 1024}]
             (:conditions (PostPolicyV4/PostConditionsV4-to-edn conds-obj))))
      (is (instance? PostPolicyV4$PostPolicyV4Document doc-obj))
      (is (string/includes? (.toJson doc-obj) "\"content-length-range\""))
      (is (instance? PostPolicyV4 policy-obj))
      (is (= policy-edn (PostPolicyV4/to-edn policy-obj)))
      (is (false? (g/valid? :gcp.storage/PostPolicyV4.PostFieldsV4 {})))
      (binding [g/*strict-mode* true]
        (is (thrown? clojure.lang.ExceptionInfo
                     (PostPolicyV4/PostFieldsV4-from-edn {})))))))

(deftest fluent-config-factory-test
  (testing "ReadProjectionConfigs supports nil and fluent with* tuning maps"
    (is (instance? com.google.cloud.storage.ReadAsChannel
                   (gcp.storage.ReadProjectionConfigs/from-edn {:asChannel nil})))
    (is (instance? com.google.cloud.storage.ReadAsChannel
                   (gcp.storage.ReadProjectionConfigs/from-edn {:asChannel {:range {:begin 0 :maxLength 1024}}})))
    (is (instance? com.google.cloud.storage.ReadAsFutureBytes
                   (gcp.storage.ReadProjectionConfigs/from-edn {:asFutureBytes nil}))))
  (testing "BlobWriteSessionConfigs supports nil and fluent with* tuning maps"
    (is (instance? com.google.cloud.storage.DefaultBlobWriteSessionConfig
                   (gcp.storage.BlobWriteSessionConfigs/from-edn {:getDefault nil})))
    (is (instance? com.google.cloud.storage.DefaultBlobWriteSessionConfig
                   (gcp.storage.BlobWriteSessionConfigs/from-edn {:getDefault {:chunkSize 1048576}})))))

(deftest range-spec-function-test
  (require '[gcp.storage.custom.RangeSpecFunction])
  (testing "RangeSpecFunction supports maxLength, linearExponential, and recursive andThen"
    (is (g/valid? :gcp.storage/RangeSpecFunction {:maxLength 1024}))
    (is (g/valid? :gcp.storage/RangeSpecFunction {:linearExponential nil}))
    (is (g/valid? :gcp.storage/RangeSpecFunction {:linearExponential {:initialMaxLength 512 :maxLengthScalar 2.0}}))
    (is (g/valid? :gcp.storage/RangeSpecFunction {:andThen [{:linearExponential nil} {:maxLength 4096}]}))
    (is (instance? com.google.cloud.storage.MaxLengthRangeSpecFunction
                   (gcp.storage.custom.RangeSpecFunction/from-edn {:maxLength 1024})))
    (is (instance? com.google.cloud.storage.LinearExponentialRangeSpecFunction
                   (gcp.storage.custom.RangeSpecFunction/from-edn {:linearExponential {:initialMaxLength 512 :maxLengthScalar 2.0}})))
    (is (instance? com.google.cloud.storage.AndThenRangeSpecFunction
                   (gcp.storage.custom.RangeSpecFunction/from-edn {:andThen [{:linearExponential nil} {:maxLength 4096}]})))))

(deftest missing-blob-ops-test
  (let [client {:projectId "my-project"}
        blob-id {:bucket "b" :name "o"}
        blob-info {:blobId blob-id}]
    (testing "BlobWriteSession"
      (is (= {:op :gcp.storage/BlobWriteSession :blobInfo blob-info}
             (gsc/->BlobWriteSession [blob-info])))
      (is (= {:op :gcp.storage/BlobWriteSession :blobInfo blob-info :opts {:doesNotExist true}}
             (gsc/->BlobWriteSession [blob-info {:doesNotExist true}])))
      (is (= {:op :gcp.storage/BlobWriteSession :storage client :blobInfo blob-info}
             (gsc/->BlobWriteSession [client blob-info])))
      (is (= {:op :gcp.storage/BlobWriteSession :storage client :blobInfo blob-info :opts {:doesNotExist true}}
             (gsc/->BlobWriteSession [client blob-info {:doesNotExist true}]))))
    (testing "BlobUpdateMany"
      (is (= {:op :gcp.storage/BlobUpdateMany :blobInfos [blob-info]}
             (gsc/->BlobUpdateMany [[blob-info]])))
      (is (= {:op :gcp.storage/BlobUpdateMany :storage client :blobInfos [blob-info]}
             (gsc/->BlobUpdateMany [client [blob-info]]))))
    (testing "BlobDeleteMany"
      (is (= {:op :gcp.storage/BlobDeleteMany :blobIds [blob-id]}
             (gsc/->BlobDeleteMany [[blob-id]])))
      (is (= {:op :gcp.storage/BlobDeleteMany :storage client :blobIds [blob-id]}
             (gsc/->BlobDeleteMany [client [blob-id]]))))
    (testing "BlobRestore"
      (is (= {:op :gcp.storage/BlobRestore :blobId blob-id}
             (gsc/->BlobRestore [blob-id])))
      (is (= {:op :gcp.storage/BlobRestore :blobId blob-id :opts {}}
             (gsc/->BlobRestore [blob-id {}])))
      (is (= {:op :gcp.storage/BlobRestore :storage client :blobId blob-id}
             (gsc/->BlobRestore [client blob-id])))
      (is (= {:op :gcp.storage/BlobRestore :storage client :blobId blob-id :opts {}}
             (gsc/->BlobRestore [client blob-id {}]))))))
