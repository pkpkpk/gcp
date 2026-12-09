(ns gcp.storage.parse-args-tests
  (:require
   [clojure.string :as string]
   [clojure.test :refer :all]
   [gcp.dwim :as dwim]
   [gcp.global :as g]
   [gcp.storage]
   [gcp.storage.core :as gsc]
   [gcp.storage.custom.Cors :as Cors]
   [gcp.storage.custom.StorageOptions :as SO]
   [gcp.storage.custom.StorageRetryStrategy :as SRS])
  (:import
   (com.google.cloud.storage StorageOptions StorageRetryStrategy)
   (java.io ByteArrayInputStream ByteArrayOutputStream File)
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
               :target {:bucket "b2" :name "n2"}}]
      (is (= {:op :gcp.storage/BlobMove :request req} (gsc/->BlobMove [req])))
      (is (= {:op :gcp.storage/BlobMove :storage client :request req} (gsc/->BlobMove [client req])))
      (is (= {:op :gcp.storage/BlobMove :request req} (gsc/->BlobMove [{:request req}])))))

  (testing "sign-blob-url (->BlobSignUrl)"
    (is (= {:op :gcp.storage/BlobSignUrl :blobInfo blob-info :duration 60 :unit TimeUnit/SECONDS}
           (gsc/->BlobSignUrl [blob-info 60 TimeUnit/SECONDS])))))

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

(deftest dwim-discovery-and-diagnostics-test
  (testing "discover-commands finds all 42 commands with valid facades, schemas, and execute! methods"
    (let [cmds (dwim/discover-commands 'gcp.storage.core)]
      (is (= 42 (count cmds)))
      (doseq [[op cmd] cmds]
        (is (resolve (:facade cmd)) (str "missing facade for " op))
        (is (g/schema op) (str "missing schema for " op))
        (is (get-method gsc/execute! op) (str "missing execute! method for " op)))))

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
  (testing "StorageOptions roundtrip and :quotaProjectId fix"
    (let [interval (java.time.Duration/ofSeconds 90)
          opts (SO/from-edn {:projectId              "p1"
                             :quotaProjectId         "qp1"
                             :enableOtelMetrics      true
                             :enableOtelDebugMetrics false
                             :metricInterval         interval})
          edn  (SO/to-edn opts)]
      (is (instance? StorageOptions opts))
      (is (identical? opts (SO/from-edn opts)))
      (is (= "p1" (:projectId edn)))
      (is (= "qp1" (:quotaProjectId edn)))
      (is (not (contains? edn :quoteProjectId)))
      (is (true? (:enableOtelMetrics edn)))
      (is (false? (:enableOtelDebugMetrics edn)))
      (is (= interval (:metricInterval edn)))))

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
                 (Cors/Origin-from-edn {:invalid true})))))
