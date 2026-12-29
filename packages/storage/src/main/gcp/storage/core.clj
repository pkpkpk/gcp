(ns gcp.storage.core
  (:require
   [gcp.dwim :as dwim]
   [gcp.foreign.com.google.cloud :as cloud]
   [gcp.global :as g]
   [gcp.storage.Acl :as Acl]
   [gcp.storage.BlobAppendableUploadConfig :as BAUC]
   [gcp.storage.BlobId :as BlobId]
   [gcp.storage.BlobInfo :as BlobInfo]
   [gcp.storage.BucketInfo :as BucketInfo]
   [gcp.storage.HmacKey :as HmacKey]
   [gcp.storage.NotificationInfo :as NotificationInfo]
   [gcp.storage.ServiceAccount :as ServiceAccount]
   [gcp.storage.Storage :as S]
   [gcp.storage.custom.PostPolicyV4 :as PostPolicyV4]
   [gcp.storage.custom.StorageOptions :as SO])
  (:import
   (com.google.cloud.storage BlobAppendableUploadConfig Storage Storage$ComposeRequest Storage$CopyRequest StorageBatchResult)
   (java.net URI URL)
   (java.util.concurrent TimeUnit)))

(defonce ^:dynamic *client* nil)

(defonce *clients (atom {}))

(defn client
  ([]
   (client nil))
  ([arg]
   (or *client*
       (if (instance? Storage arg)
         arg
         (or (get @*clients arg)
             (let [client (SO/get-service arg)]
               (swap! *clients assoc arg client)
               client))))))

(def registry
  {:gcp.storage/client
   [:or
    {:gcp/key       :gcp.storage/client
     :doc           "A Storage client instance, StorageOptions map/instance, or nil for the default client."
     :error/message "a Storage client, options map, or nil for default"}
    (g/instance-schema com.google.cloud.storage.Storage)
    :gcp.storage/StorageOptions]

   :gcp.storage/bucket-name
   [:re
    {:doc           "A Cloud Storage bucket name (non-empty string without '/')."
     :error/message "bucket name (not a gs:// URI)"
     :error/example "my-bucket"}
    #"^(?!gs://)[^/]+$"]

   :gcp.storage/blob-content
   [:or
    {:doc "Blob content as a byte array, java.io.InputStream, or java.nio.file.Path."}
    'bytes?
    (g/instance-schema java.io.InputStream)
    (g/instance-schema java.nio.file.Path)]

   :gcp.storage/blob-stream-source
   [:or
    {:doc "Streamable blob source as a java.io.InputStream or java.nio.file.Path."}
    (g/instance-schema java.io.InputStream)
    (g/instance-schema java.nio.file.Path)]

   :gcp.storage/blob-create-opts
   [:or
    {:doc "Options for creating a blob (BlobTargetOption for byte arrays/empty blobs, or BlobWriteOption for streams/paths)."}
    :gcp.storage/Storage.BlobTargetOption
    :gcp.storage/Storage.BlobWriteOption]

   :gcp.storage/blob-destination
   [:or
    {:doc "Download destination as a java.nio.file.Path or java.io.OutputStream."}
    (g/instance-schema java.nio.file.Path)
    (g/instance-schema java.io.OutputStream)]

   :gcp.storage/compose-source
   [:or
    {:doc "Compose source blob as a blob name string or map with :name and optional :generation."}
    :non-empty-string
    [:map {:closed true}
     [:name :non-empty-string]
     [:generation {:optional true} :i64]]]

   :gcp.storage/compose-request
   [:or
    {:doc "A Storage$ComposeRequest instance or :gcp.storage/Storage.ComposeRequest map."}
    (g/instance-schema com.google.cloud.storage.Storage$ComposeRequest)
    :gcp.storage/Storage.ComposeRequest]

   :gcp.storage/signed-url
   [:or
    {:doc "Signed URL as a java.net.URL or http(s) URL string."
     :error/message "a java.net.URL or http(s) URL string"}
    (g/instance-schema java.net.URL)
    [:re #"^https?://.+"]]

   :gcp.storage/time-unit
   (g/instance-schema java.util.concurrent.TimeUnit)

   :gcp.storage/appendable-upload-config
   [:or
    {:doc "A BlobAppendableUploadConfig instance or :gcp.storage/BlobAppendableUploadConfig map."}
    (g/instance-schema com.google.cloud.storage.BlobAppendableUploadConfig)
    :gcp.storage/BlobAppendableUploadConfig]

   :gcp.storage/copy-target
   [:or
    {:doc "Copy target as a BlobInfo map (overrides metadata) or BlobId (inherits metadata)."}
    :gcp.storage/BlobInfo
    :gcp.storage/BlobId]

   :gcp.storage/copy-request
   [:or
    {:doc "A Storage$CopyRequest instance or :gcp.storage/Storage.CopyRequest map."}
    (g/instance-schema com.google.cloud.storage.Storage$CopyRequest)
    :gcp.storage/Storage.CopyRequest]

   :gcp.storage/batch-op
   [:or
    {:doc "A single Storage batch operation map (:get, :update, or :delete)."}
    [:map {:closed true}
     [:op [:enum :get :gcp.storage/BlobGet]]
     [:blobId :gcp.storage/BlobId]
     [:opts {:optional true} :gcp.storage/Storage.BlobGetOption]]
    [:map {:closed true}
     [:op [:enum :update :gcp.storage/BlobUpdate]]
     [:blobInfo :gcp.storage/BlobInfo]
     [:opts {:optional true} :gcp.storage/Storage.BlobTargetOption]]
    [:map {:closed true}
     [:op [:enum :delete :gcp.storage/BlobDelete]]
     [:blobId :gcp.storage/BlobId]
     [:opts {:optional true} :gcp.storage/Storage.BlobSourceOption]]]

   :gcp.storage/batch-ops
   [:sequential {:min 1} [:ref :gcp.storage/batch-op]]

   :gcp.storage/BucketList
   [:map {:closed true :doc "cmd definition for storage.list()"}
    [:op {:optional true} [:= :gcp.storage/BucketList]]
    [:storage {:optional true} [:ref :gcp.storage/client]]
    [:opts {:optional true} :gcp.storage/Storage.BucketListOption]]

   :gcp.storage/BucketGet
   [:map {:closed true :doc "cmd definition for storage.get(bucket)"}
    [:op {:optional true} [:= :gcp.storage/BucketGet]]
    [:storage {:optional true} [:ref :gcp.storage/client]]
    [:bucket :gcp.storage/bucket-name]
    [:opts {:optional true} :gcp.storage/Storage.BucketGetOption]]

   :gcp.storage/BucketCreate
   [:map {:closed true :doc "cmd definition for storage.create(bucketInfo)"}
    [:op {:optional true} [:= :gcp.storage/BucketCreate]]
    [:storage {:optional true} [:ref :gcp.storage/client]]
    [:bucketInfo :gcp.storage/BucketInfo]
    [:opts {:optional true} :gcp.storage/Storage.BucketTargetOption]]

   :gcp.storage/BucketUpdate
   [:map {:closed true :doc "cmd definition for storage.update(bucketInfo)"}
    [:op {:optional true} [:= :gcp.storage/BucketUpdate]]
    [:storage {:optional true} [:ref :gcp.storage/client]]
    [:bucketInfo :gcp.storage/BucketInfo]
    [:opts {:optional true} :gcp.storage/Storage.BucketTargetOption]]

   :gcp.storage/BucketDelete
   [:map {:closed true :doc "cmd definition for storage.delete(bucket)"}
    [:op {:optional true} [:= :gcp.storage/BucketDelete]]
    [:storage {:optional true} [:ref :gcp.storage/client]]
    [:bucket :gcp.storage/bucket-name]
    [:opts {:optional true} :gcp.storage/Storage.BucketSourceOption]]

   :gcp.storage/BucketLockRetentionPolicy
   [:map {:closed true :doc "cmd definition for storage.lockRetentionPolicy(bucketInfo)"}
    [:op {:optional true} [:= :gcp.storage/BucketLockRetentionPolicy]]
    [:storage {:optional true} [:ref :gcp.storage/client]]
    [:bucketInfo :gcp.storage/BucketInfo]
    [:opts {:optional true} :gcp.storage/Storage.BucketTargetOption]]

   :gcp.storage/BlobList
   [:map {:closed true :doc "cmd definition for storage.list(bucket)"}
    [:op {:optional true} [:= :gcp.storage/BlobList]]
    [:storage {:optional true} [:ref :gcp.storage/client]]
    [:bucket :gcp.storage/bucket-name]
    [:opts {:optional true} :gcp.storage/Storage.BlobListOption]]

   :gcp.storage/BlobGet
   [:map {:closed true :doc "cmd definition for storage.get(blobId)"}
    [:op {:optional true} [:= :gcp.storage/BlobGet]]
    [:storage {:optional true} [:ref :gcp.storage/client]]
    [:blobId :gcp.storage/BlobId]
    [:opts {:optional true} :gcp.storage/Storage.BlobGetOption]]

   :gcp.storage/BlobGetMany
   [:map {:closed true :doc "cmd definition for storage.get(blobIds)"}
    [:op {:optional true} [:= :gcp.storage/BlobGetMany]]
    [:storage {:optional true} [:ref :gcp.storage/client]]
    [:blobIds [:sequential :gcp.storage/BlobId]]]

   :gcp.storage/BlobCreate
   [:map {:closed true :doc "cmd definition for storage.create(blobInfo, content)"}
    [:op {:optional true} [:= :gcp.storage/BlobCreate]]
    [:storage {:optional true} [:ref :gcp.storage/client]]
    [:blobInfo :gcp.storage/BlobInfo]
    [:content {:optional true} [:ref :gcp.storage/blob-content]]
    [:offset {:optional true} :int]
    [:length {:optional true} :int]
    [:bufferSize {:optional true} :int]
    [:opts {:optional true} [:ref :gcp.storage/blob-create-opts]]]

   :gcp.storage/BlobWriteSession
   [:map {:closed true :doc "cmd definition for storage.blobWriteSession(blobInfo, options)"}
    [:op {:optional true} [:= :gcp.storage/BlobWriteSession]]
    [:storage {:optional true} [:ref :gcp.storage/client]]
    [:blobInfo :gcp.storage/BlobInfo]
    [:opts {:optional true} :gcp.storage/Storage.BlobWriteOption]]

   :gcp.storage/BlobUpdate
   [:map {:closed true :doc "cmd definition for storage.update(blobInfo)"}
    [:op {:optional true} [:= :gcp.storage/BlobUpdate]]
    [:storage {:optional true} [:ref :gcp.storage/client]]
    [:blobInfo :gcp.storage/BlobInfo]
    [:opts {:optional true} :gcp.storage/Storage.BlobTargetOption]]

   :gcp.storage/BlobUpdateMany
   [:map {:closed true :doc "cmd definition for storage.update(blobInfos)"}
    [:op {:optional true} [:= :gcp.storage/BlobUpdateMany]]
    [:storage {:optional true} [:ref :gcp.storage/client]]
    [:blobInfos [:sequential :gcp.storage/BlobInfo]]]

   :gcp.storage/BlobDelete
   [:map {:closed true :doc "cmd definition for storage.delete(blobId)"}
    [:op {:optional true} [:= :gcp.storage/BlobDelete]]
    [:storage {:optional true} [:ref :gcp.storage/client]]
    [:blobId :gcp.storage/BlobId]
    [:opts {:optional true} :gcp.storage/Storage.BlobSourceOption]]

   :gcp.storage/BlobDeleteMany
   [:map {:closed true :doc "cmd definition for storage.delete(blobIds)"}
    [:op {:optional true} [:= :gcp.storage/BlobDeleteMany]]
    [:storage {:optional true} [:ref :gcp.storage/client]]
    [:blobIds [:sequential :gcp.storage/BlobId]]]

   :gcp.storage/BlobRead
   [:map {:closed true :doc "cmd definition for storage.readAllBytes(blobId)"}
    [:op {:optional true} [:= :gcp.storage/BlobRead]]
    [:storage {:optional true} [:ref :gcp.storage/client]]
    [:blobId :gcp.storage/BlobId]
    [:opts {:optional true} :gcp.storage/Storage.BlobSourceOption]]

   :gcp.storage/BlobMove
   [:map {:closed true :doc "cmd definition for storage.moveBlob(request)"}
    [:op {:optional true} [:= :gcp.storage/BlobMove]]
    [:storage {:optional true} [:ref :gcp.storage/client]]
    [:request :gcp.storage/Storage.MoveBlobRequest]]

   :gcp.storage/BlobDownload
   [:map {:closed true :doc "cmd definition for storage.downloadTo(blobId, destination)"}
    [:op {:optional true} [:= :gcp.storage/BlobDownload]]
    [:storage {:optional true} [:ref :gcp.storage/client]]
    [:blobId :gcp.storage/BlobId]
    [:destination [:ref :gcp.storage/blob-destination]]
    [:opts {:optional true} :gcp.storage/Storage.BlobSourceOption]]

   :gcp.storage/BlobRestore
   [:map {:closed true :doc "cmd definition for storage.restore(blobId)"}
    [:op {:optional true} [:= :gcp.storage/BlobRestore]]
    [:storage {:optional true} [:ref :gcp.storage/client]]
    [:blobId :gcp.storage/BlobId]
    [:opts {:optional true} :gcp.storage/Storage.BlobRestoreOption]]

   :gcp.storage/BlobSignUrl
   [:map {:closed true :doc "cmd definition for storage.signUrl(blobInfo, duration, unit)"}
    [:op {:optional true} [:= :gcp.storage/BlobSignUrl]]
    [:storage {:optional true} [:ref :gcp.storage/client]]
    [:blobInfo :gcp.storage/BlobInfo]
    [:duration :int]
    [:unit (g/instance-schema java.util.concurrent.TimeUnit)]
    [:opts {:optional true} :gcp.storage/Storage.SignUrlOption]]

   :gcp.storage/AclList
   [:or {:doc "cmd definition for storage.listAcls(bucket|blobId)"}
    [:map {:closed true}
     [:op {:optional true} [:= :gcp.storage/AclList]]
     [:storage {:optional true} [:ref :gcp.storage/client]]
     [:bucket :gcp.storage/bucket-name]
     [:opts {:optional true} :gcp.storage/Storage.BucketSourceOption]]
    [:map {:closed true}
     [:op {:optional true} [:= :gcp.storage/AclList]]
     [:storage {:optional true} [:ref :gcp.storage/client]]
     [:blobId :gcp.storage/BlobId]]]

   :gcp.storage/AclCreate
   [:or {:doc "cmd definition for storage.createAcl(bucket|blobId, acl)"}
    [:map {:closed true}
     [:op {:optional true} [:= :gcp.storage/AclCreate]]
     [:storage {:optional true} [:ref :gcp.storage/client]]
     [:bucket :gcp.storage/bucket-name]
     [:acl :gcp.storage/Acl]
     [:opts {:optional true} :gcp.storage/Storage.BucketSourceOption]]
    [:map {:closed true}
     [:op {:optional true} [:= :gcp.storage/AclCreate]]
     [:storage {:optional true} [:ref :gcp.storage/client]]
     [:blobId :gcp.storage/BlobId]
     [:acl :gcp.storage/Acl]]]

   :gcp.storage/AclGet
   [:or {:doc "cmd definition for storage.getAcl(bucket|blobId, entity)"}
    [:map {:closed true}
     [:op {:optional true} [:= :gcp.storage/AclGet]]
     [:storage {:optional true} [:ref :gcp.storage/client]]
     [:bucket :gcp.storage/bucket-name]
     [:entity :gcp.storage/Acl.Entity]
     [:opts {:optional true} :gcp.storage/Storage.BucketSourceOption]]
    [:map {:closed true}
     [:op {:optional true} [:= :gcp.storage/AclGet]]
     [:storage {:optional true} [:ref :gcp.storage/client]]
     [:blobId :gcp.storage/BlobId]
     [:entity :gcp.storage/Acl.Entity]]]

   :gcp.storage/AclDelete
   [:or {:doc "cmd definition for storage.deleteAcl(bucket|blobId, entity)"}
    [:map {:closed true}
     [:op {:optional true} [:= :gcp.storage/AclDelete]]
     [:storage {:optional true} [:ref :gcp.storage/client]]
     [:bucket :gcp.storage/bucket-name]
     [:entity :gcp.storage/Acl.Entity]
     [:opts {:optional true} :gcp.storage/Storage.BucketSourceOption]]
    [:map {:closed true}
     [:op {:optional true} [:= :gcp.storage/AclDelete]]
     [:storage {:optional true} [:ref :gcp.storage/client]]
     [:blobId :gcp.storage/BlobId]
     [:entity :gcp.storage/Acl.Entity]]]

   :gcp.storage/AclUpdate
   [:or {:doc "cmd definition for storage.updateAcl(bucket|blobId, acl)"}
    [:map {:closed true}
     [:op {:optional true} [:= :gcp.storage/AclUpdate]]
     [:storage {:optional true} [:ref :gcp.storage/client]]
     [:bucket :gcp.storage/bucket-name]
     [:acl :gcp.storage/Acl]
     [:opts {:optional true} :gcp.storage/Storage.BucketSourceOption]]
    [:map {:closed true}
     [:op {:optional true} [:= :gcp.storage/AclUpdate]]
     [:storage {:optional true} [:ref :gcp.storage/client]]
     [:blobId :gcp.storage/BlobId]
     [:acl :gcp.storage/Acl]]]

   :gcp.storage/DefaultAclList
   [:map {:closed true :doc "cmd definition for storage.listDefaultAcls(bucket)"}
    [:op {:optional true} [:= :gcp.storage/DefaultAclList]]
    [:storage {:optional true} [:ref :gcp.storage/client]]
    [:bucket :gcp.storage/bucket-name]]

   :gcp.storage/DefaultAclGet
   [:map {:closed true :doc "cmd definition for storage.getDefaultAcl(bucket, entity)"}
    [:op {:optional true} [:= :gcp.storage/DefaultAclGet]]
    [:storage {:optional true} [:ref :gcp.storage/client]]
    [:bucket :gcp.storage/bucket-name]
    [:entity :gcp.storage/Acl.Entity]]

   :gcp.storage/DefaultAclCreate
   [:map {:closed true :doc "cmd definition for storage.createDefaultAcl(bucket, acl)"}
    [:op {:optional true} [:= :gcp.storage/DefaultAclCreate]]
    [:storage {:optional true} [:ref :gcp.storage/client]]
    [:bucket :gcp.storage/bucket-name]
    [:acl :gcp.storage/Acl]]

   :gcp.storage/DefaultAclUpdate
   [:map {:closed true :doc "cmd definition for storage.updateDefaultAcl(bucket, acl)"}
    [:op {:optional true} [:= :gcp.storage/DefaultAclUpdate]]
    [:storage {:optional true} [:ref :gcp.storage/client]]
    [:bucket :gcp.storage/bucket-name]
    [:acl :gcp.storage/Acl]]

   :gcp.storage/DefaultAclDelete
   [:map {:closed true :doc "cmd definition for storage.deleteDefaultAcl(bucket, entity)"}
    [:op {:optional true} [:= :gcp.storage/DefaultAclDelete]]
    [:storage {:optional true} [:ref :gcp.storage/client]]
    [:bucket :gcp.storage/bucket-name]
    [:entity :gcp.storage/Acl.Entity]]

   :gcp.storage/HmacKeysList
   [:map {:closed true :doc "cmd definition for storage.listHmacKeys()"}
    [:op {:optional true} [:= :gcp.storage/HmacKeysList]]
    [:storage {:optional true} [:ref :gcp.storage/client]]
    [:opts {:optional true} :gcp.storage/Storage.ListHmacKeysOption]]

   :gcp.storage/HmacKeyGet
   [:map {:closed true :doc "cmd definition for storage.getHmacKey(accessId)"}
    [:op {:optional true} [:= :gcp.storage/HmacKeyGet]]
    [:storage {:optional true} [:ref :gcp.storage/client]]
    [:accessId :non-empty-string]
    [:opts {:optional true} :gcp.storage/Storage.GetHmacKeyOption]]

   :gcp.storage/HmacKeyCreate
   [:map {:closed true :doc "cmd definition for storage.createHmacKey(serviceAccount)"}
    [:op {:optional true} [:= :gcp.storage/HmacKeyCreate]]
    [:storage {:optional true} [:ref :gcp.storage/client]]
    [:serviceAccount :gcp.storage/ServiceAccount]
    [:opts {:optional true} :gcp.storage/Storage.CreateHmacKeyOption]]

   :gcp.storage/HmacKeyUpdate
   [:map {:closed true :doc "cmd definition for storage.updateHmacKeyState(hmacKeyMetadata, state)"}
    [:op {:optional true} [:= :gcp.storage/HmacKeyUpdate]]
    [:storage {:optional true} [:ref :gcp.storage/client]]
    [:hmacKeyMetadata :gcp.storage/HmacKey.HmacKeyMetadata]
    [:state :gcp.storage/HmacKey.HmacKeyState]
    [:opts {:optional true} :gcp.storage/Storage.UpdateHmacKeyOption]]

   :gcp.storage/HmacKeyDelete
   [:map {:closed true :doc "cmd definition for storage.deleteHmacKey(hmacKeyMetadata)"}
    [:op {:optional true} [:= :gcp.storage/HmacKeyDelete]]
    [:storage {:optional true} [:ref :gcp.storage/client]]
    [:hmacKeyMetadata :gcp.storage/HmacKey.HmacKeyMetadata]
    [:opts {:optional true} :gcp.storage/Storage.DeleteHmacKeyOption]]

   :gcp.storage/NotificationsList
   [:map {:closed true :doc "cmd definition for storage.listNotifications(bucket)"}
    [:op {:optional true} [:= :gcp.storage/NotificationsList]]
    [:storage {:optional true} [:ref :gcp.storage/client]]
    [:bucket :gcp.storage/bucket-name]]

   :gcp.storage/NotificationGet
   [:map {:closed true :doc "cmd definition for storage.getNotification(bucket, notificationId)"}
    [:op {:optional true} [:= :gcp.storage/NotificationGet]]
    [:storage {:optional true} [:ref :gcp.storage/client]]
    [:bucket :gcp.storage/bucket-name]
    [:notificationId :non-empty-string]]

   :gcp.storage/NotificationCreate
   [:map {:closed true :doc "cmd definition for storage.createNotification(bucket, notificationInfo)"}
    [:op {:optional true} [:= :gcp.storage/NotificationCreate]]
    [:storage {:optional true} [:ref :gcp.storage/client]]
    [:bucket :gcp.storage/bucket-name]
    [:notificationInfo :gcp.storage/NotificationInfo]]

   :gcp.storage/NotificationDelete
   [:map {:closed true :doc "cmd definition for storage.deleteNotification(bucket, notificationId)"}
    [:op {:optional true} [:= :gcp.storage/NotificationDelete]]
    [:storage {:optional true} [:ref :gcp.storage/client]]
    [:bucket :gcp.storage/bucket-name]
    [:notificationId :non-empty-string]]

   :gcp.storage/IamPolicyGet
   [:map {:closed true :doc "cmd definition for storage.getIamPolicy(bucket)"}
    [:op {:optional true} [:= :gcp.storage/IamPolicyGet]]
    [:storage {:optional true} [:ref :gcp.storage/client]]
    [:bucket :gcp.storage/bucket-name]
    [:opts {:optional true} :gcp.storage/Storage.BucketSourceOption]]

   :gcp.storage/IamPolicySet
   [:map {:closed true :doc "cmd definition for storage.setIamPolicy(bucket, policy)"}
    [:op {:optional true} [:= :gcp.storage/IamPolicySet]]
    [:storage {:optional true} [:ref :gcp.storage/client]]
    [:bucket :gcp.storage/bucket-name]
    [:policy ::cloud/Policy]
    [:opts {:optional true} :gcp.storage/Storage.BucketSourceOption]]

   :gcp.storage/IamPermissionsTest
   [:map {:closed true :doc "cmd definition for storage.testIamPermissions(bucket, permissions)"}
    [:op {:optional true} [:= :gcp.storage/IamPermissionsTest]]
    [:storage {:optional true} [:ref :gcp.storage/client]]
    [:bucket :gcp.storage/bucket-name]
    [:permissions [:sequential :string]]
    [:opts {:optional true} :gcp.storage/Storage.BucketSourceOption]]

   :gcp.storage/ServiceAccountGet
   [:map {:closed true :doc "cmd definition for storage.getServiceAccount(projectId)"}
    [:op {:optional true} [:= :gcp.storage/ServiceAccountGet]]
    [:storage {:optional true} [:ref :gcp.storage/client]]
    [:projectId :non-empty-string]]

   :gcp.storage/BlobCompose
   [:map {:closed true :doc "cmd definition for storage.compose(composeRequest)"}
    [:op {:optional true} [:= :gcp.storage/BlobCompose]]
    [:storage {:optional true} [:ref :gcp.storage/client]]
    [:request [:ref :gcp.storage/compose-request]]]

   :gcp.storage/BlobReader
   [:map {:closed true :doc "cmd definition for storage.reader(blobId, options)"}
    [:op {:optional true} [:= :gcp.storage/BlobReader]]
    [:storage {:optional true} [:ref :gcp.storage/client]]
    [:blobId :gcp.storage/BlobId]
    [:opts {:optional true} :gcp.storage/Storage.BlobSourceOption]]

   :gcp.storage/BlobWriter
   [:or {:doc "cmd definition for storage.writer(blobInfo, options) or storage.writer(signedURL)"}
    [:map {:closed true}
     [:op {:optional true} [:= :gcp.storage/BlobWriter]]
     [:storage {:optional true} [:ref :gcp.storage/client]]
     [:blobInfo :gcp.storage/BlobInfo]
     [:opts {:optional true} :gcp.storage/Storage.BlobWriteOption]]
    [:map {:closed true}
     [:op {:optional true} [:= :gcp.storage/BlobWriter]]
     [:storage {:optional true} [:ref :gcp.storage/client]]
     [:signedURL [:ref :gcp.storage/signed-url]]]]

   :gcp.storage/BlobCopy
   [:map {:closed true :doc "cmd definition for storage.copy(copyRequest)"}
    [:op {:optional true} [:= :gcp.storage/BlobCopy]]
    [:storage {:optional true} [:ref :gcp.storage/client]]
    [:request [:ref :gcp.storage/copy-request]]]

   :gcp.storage/Batch
   [:map {:closed true :doc "cmd definition for storage.batch()"}
    [:op {:optional true} [:= :gcp.storage/Batch]]
    [:storage {:optional true} [:ref :gcp.storage/client]]
    [:ops {:optional true} [:ref :gcp.storage/batch-ops]]]

   :gcp.storage/BlobReadSession
   [:map {:closed true :doc "cmd definition for storage.blobReadSession(blobId, opts...) -> ApiFuture<BlobReadSession>"}
    [:op {:optional true} [:= :gcp.storage/BlobReadSession]]
    [:storage {:optional true} [:ref :gcp.storage/client]]
    [:blobId :gcp.storage/BlobId]
    [:opts {:optional true} :gcp.storage/Storage.BlobSourceOption]]

   :gcp.storage/BlobSignPostPolicyV4
   [:map {:closed true :doc "cmd definition for storage.generateSignedPostPolicyV4(blobInfo, duration, unit, ...)"}
    [:op {:optional true} [:= :gcp.storage/BlobSignPostPolicyV4]]
    [:storage {:optional true} [:ref :gcp.storage/client]]
    [:blobInfo :gcp.storage/BlobInfo]
    [:duration :int]
    [:unit [:ref :gcp.storage/time-unit]]
    [:fields {:optional true} :gcp.storage/PostPolicyV4.PostFieldsV4]
    [:conditions {:optional true} :gcp.storage/PostPolicyV4.PostConditionsV4]
    [:opts {:optional true} :gcp.storage/Storage.PostPolicyV4Option]]

   :gcp.storage/BlobAppendableUpload
   [:map {:closed true :doc "cmd definition for storage.blobAppendableUpload(blobInfo, uploadConfig, opts...)"}
    [:op {:optional true} [:= :gcp.storage/BlobAppendableUpload]]
    [:storage {:optional true} [:ref :gcp.storage/client]]
    [:blobInfo :gcp.storage/BlobInfo]
    [:uploadConfig {:optional true} [:ref :gcp.storage/appendable-upload-config]]
    [:opts {:optional true} :gcp.storage/Storage.BlobWriteOption]]})

(g/include-registry! "gcp.storage.core" registry)

(def execute! g/execute!)

#!----------------------------------------------------------------------------------------------------------------------
#! BucketList

(def ^:private BucketList-arities
  {0 [:catn]
   1 [:altn
      [:cmd [:catn [:cmd :gcp.storage/BucketList]]]
      [:opts [:catn [:opts :gcp.storage/Storage.BucketListOption]]]
      [:client [:catn [:client :gcp.storage/client]]]]
   2 [:catn
      [:client :gcp.storage/client]
      [:opts :gcp.storage/Storage.BucketListOption]]})

(dwim/defdwim ->BucketList
              {:facade    gcp.storage/list-buckets
               :cmd       :gcp.storage/BucketList
               :returns   {:collection :lazy-seq, :schema :gcp.storage/BucketInfo}
               :arities   BucketList-arities
               :normalize (fn [{:keys [cmd client opts]}]
                            (or (some-> cmd (assoc :op :gcp.storage/BucketList))
                                (cond-> {:op :gcp.storage/BucketList}
                                  (some? client) (assoc :storage client)
                                  (some? opts)   (assoc :opts opts))))})

(defmethod g/-execute! :gcp.storage/BucketList [{:keys [storage opts]}]
  (let [client (client storage)
        opts (S/BucketListOption-Array-from-edn opts)
        res (.list client opts)]
    (map BucketInfo/to-edn (seq (.iterateAll res)))))

#!----------------------------------------------------------------------------------------------------------------------
#! BucketGet

(def ^:private BucketGet-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.storage/BucketGet]]]
      [:bucket [:catn [:bucket :gcp.storage/bucket-name]]]]
   2 [:altn
      [:bucket-opts [:catn [:bucket :gcp.storage/bucket-name] [:opts :gcp.storage/Storage.BucketGetOption]]]
      [:client-bucket [:catn [:client :gcp.storage/client] [:bucket :gcp.storage/bucket-name]]]]
   3 [:catn
      [:client :gcp.storage/client]
      [:bucket :gcp.storage/bucket-name]
      [:opts :gcp.storage/Storage.BucketGetOption]]})

(dwim/defdwim ->BucketGet
              {:facade    gcp.storage/get-bucket
               :cmd       :gcp.storage/BucketGet
               :returns   {:schema :gcp.storage/BucketInfo, :nullable? true}
               :arities   BucketGet-arities
               :normalize (fn [{:keys [cmd client bucket opts]}]
                            (or (some-> cmd (assoc :op :gcp.storage/BucketGet))
                                (cond-> {:op     :gcp.storage/BucketGet
                                         :bucket bucket}
                                  (some? client) (assoc :storage client)
                                  (some? opts)   (assoc :opts opts))))})

(defmethod g/-execute! :gcp.storage/BucketGet [{:keys [storage bucket opts]}]
  (let [client (client storage)
        opts (S/BucketGetOption-Array-from-edn opts)]
    (BucketInfo/to-edn (.get client bucket opts))))

#!----------------------------------------------------------------------------------------------------------------------
#! BucketCreate

(def ^:private BucketCreate-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.storage/BucketCreate]]]
      [:bucketInfo [:catn [:bucketInfo :gcp.storage/BucketInfo]]]]
   2 [:altn
      [:info-opts [:catn [:bucketInfo :gcp.storage/BucketInfo] [:opts :gcp.storage/Storage.BucketTargetOption]]]
      [:client-info [:catn [:client :gcp.storage/client] [:bucketInfo :gcp.storage/BucketInfo]]]]
   3 [:catn
      [:client :gcp.storage/client]
      [:bucketInfo :gcp.storage/BucketInfo]
      [:opts :gcp.storage/Storage.BucketTargetOption]]})

(dwim/defdwim ->BucketCreate
              {:facade    gcp.storage/create-bucket
               :cmd       :gcp.storage/BucketCreate
               :returns   {:schema :gcp.storage/BucketInfo}
               :arities   BucketCreate-arities
               :normalize (fn [{:keys [cmd client bucketInfo opts]}]
                            (or (some-> cmd (assoc :op :gcp.storage/BucketCreate))
                                (cond-> {:op         :gcp.storage/BucketCreate
                                         :bucketInfo bucketInfo}
                                  (some? client) (assoc :storage client)
                                  (some? opts)   (assoc :opts opts))))})

(defmethod g/-execute! :gcp.storage/BucketCreate [{:keys [storage bucketInfo opts]}]
  (let [client (client storage)
        info (BucketInfo/from-edn bucketInfo)
        opts (S/BucketTargetOption-Array-from-edn opts)]
    (BucketInfo/to-edn (.create client info opts))))

#!----------------------------------------------------------------------------------------------------------------------
#! BucketUpdate

(def ^:private BucketUpdate-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.storage/BucketUpdate]]]
      [:bucketInfo [:catn [:bucketInfo :gcp.storage/BucketInfo]]]]
   2 [:altn
      [:info-opts [:catn [:bucketInfo :gcp.storage/BucketInfo] [:opts :gcp.storage/Storage.BucketTargetOption]]]
      [:client-info [:catn [:client :gcp.storage/client] [:bucketInfo :gcp.storage/BucketInfo]]]]
   3 [:catn
      [:client :gcp.storage/client]
      [:bucketInfo :gcp.storage/BucketInfo]
      [:opts :gcp.storage/Storage.BucketTargetOption]]})

(dwim/defdwim ->BucketUpdate
              {:facade    gcp.storage/update-bucket
               :cmd       :gcp.storage/BucketUpdate
               :returns   {:schema :gcp.storage/BucketInfo}
               :arities   BucketUpdate-arities
               :normalize (fn [{:keys [cmd client bucketInfo opts]}]
                            (or (some-> cmd (assoc :op :gcp.storage/BucketUpdate))
                                (cond-> {:op         :gcp.storage/BucketUpdate
                                         :bucketInfo bucketInfo}
                                  (some? client) (assoc :storage client)
                                  (some? opts)   (assoc :opts opts))))})

(defmethod g/-execute! :gcp.storage/BucketUpdate [{:keys [storage bucketInfo opts]}]
  (let [client (client storage)
        info (BucketInfo/from-edn bucketInfo)
        opts (S/BucketTargetOption-Array-from-edn opts)]
    (BucketInfo/to-edn (.update client info opts))))

#!----------------------------------------------------------------------------------------------------------------------
#! BucketDelete

(def ^:private BucketDelete-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.storage/BucketDelete]]]
      [:bucket [:catn [:bucket :gcp.storage/bucket-name]]]]
   2 [:altn
      [:bucket-opts [:catn [:bucket :gcp.storage/bucket-name] [:opts :gcp.storage/Storage.BucketSourceOption]]]
      [:client-bucket [:catn [:client :gcp.storage/client] [:bucket :gcp.storage/bucket-name]]]]
   3 [:catn
      [:client :gcp.storage/client]
      [:bucket :gcp.storage/bucket-name]
      [:opts :gcp.storage/Storage.BucketSourceOption]]})

(dwim/defdwim ->BucketDelete
              {:facade    gcp.storage/delete-bucket
               :cmd       :gcp.storage/BucketDelete
               :returns   {:schema :boolean}
               :arities   BucketDelete-arities
               :normalize (fn [{:keys [cmd client bucket opts]}]
                            (or (some-> cmd (assoc :op :gcp.storage/BucketDelete))
                                (cond-> {:op     :gcp.storage/BucketDelete
                                         :bucket bucket}
                                  (some? client) (assoc :storage client)
                                  (some? opts)   (assoc :opts opts))))})

(defmethod g/-execute! :gcp.storage/BucketDelete [{:keys [storage bucket opts]}]
  (let [client (client storage)
        opts (S/BucketSourceOption-Array-from-edn opts)]
    (.delete client bucket opts)))

#!----------------------------------------------------------------------------------------------------------------------
#! BucketLockRetentionPolicy

(def ^:private BucketLockRetentionPolicy-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.storage/BucketLockRetentionPolicy]]]
      [:bucketInfo [:catn [:bucketInfo :gcp.storage/BucketInfo]]]]
   2 [:altn
      [:info-opts [:catn [:bucketInfo :gcp.storage/BucketInfo] [:opts :gcp.storage/Storage.BucketTargetOption]]]
      [:client-info [:catn [:client :gcp.storage/client] [:bucketInfo :gcp.storage/BucketInfo]]]]
   3 [:catn
      [:client :gcp.storage/client]
      [:bucketInfo :gcp.storage/BucketInfo]
      [:opts :gcp.storage/Storage.BucketTargetOption]]})

(dwim/defdwim ->LockRetentionPolicy
              {:facade    gcp.storage/lock-retention-policy
               :cmd       :gcp.storage/BucketLockRetentionPolicy
               :returns   {:schema :gcp.storage/BucketInfo}
               :arities   BucketLockRetentionPolicy-arities
               :normalize (fn [{:keys [cmd client bucketInfo opts]}]
                            (or (some-> cmd (assoc :op :gcp.storage/BucketLockRetentionPolicy))
                                (cond-> {:op         :gcp.storage/BucketLockRetentionPolicy
                                         :bucketInfo bucketInfo}
                                  (some? client) (assoc :storage client)
                                  (some? opts)   (assoc :opts opts))))})

(defmethod g/-execute! :gcp.storage/BucketLockRetentionPolicy [{:keys [storage bucketInfo opts]}]
  (let [client (client storage)
        info (BucketInfo/from-edn bucketInfo)
        opts (S/BucketTargetOption-Array-from-edn opts)]
    (BucketInfo/to-edn (.lockRetentionPolicy client info opts))))

#!----------------------------------------------------------------------------------------------------------------------
#! BlobList

(def ^:private BlobList-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.storage/BlobList]]]
      [:bucket [:catn [:bucket :gcp.storage/bucket-name]]]]
   2 [:altn
      [:bucket-opts [:catn [:bucket :gcp.storage/bucket-name] [:opts :gcp.storage/Storage.BlobListOption]]]
      [:client-bucket [:catn [:client :gcp.storage/client] [:bucket :gcp.storage/bucket-name]]]]
   3 [:catn
      [:client :gcp.storage/client]
      [:bucket :gcp.storage/bucket-name]
      [:opts :gcp.storage/Storage.BlobListOption]]})

(dwim/defdwim ->BlobList
              {:facade    gcp.storage/list-blobs
               :cmd       :gcp.storage/BlobList
               :returns   {:collection :lazy-seq, :schema :gcp.storage/BlobInfo}
               :arities   BlobList-arities
               :normalize (fn [{:keys [cmd client bucket opts]}]
                            (or (some-> cmd (assoc :op :gcp.storage/BlobList))
                                (cond-> {:op     :gcp.storage/BlobList
                                         :bucket bucket}
                                  (some? client) (assoc :storage client)
                                  (some? opts)   (assoc :opts opts))))})

(defmethod g/-execute! :gcp.storage/BlobList [{:keys [storage bucket opts]}]
  (let [client (client storage)
        opts (S/BlobListOption-Array-from-edn opts)
        res (.list client bucket opts)]
    (map BlobInfo/to-edn (seq (.iterateAll res)))))

#!----------------------------------------------------------------------------------------------------------------------
#! BlobGet

(def ^:private BlobGet-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.storage/BlobGet]]]
      [:blobId [:catn [:blobId :gcp.storage/BlobId]]]]
   2 [:altn
      [:bucket-name [:catn [:bucket :gcp.storage/bucket-name] [:name :non-empty-string]]]
      [:id-opts [:catn [:blobId :gcp.storage/BlobId] [:opts :gcp.storage/Storage.BlobGetOption]]]
      [:client-id [:catn [:client :gcp.storage/client] [:blobId :gcp.storage/BlobId]]]]
   3 [:altn
      [:client-bucket-name [:catn [:client :gcp.storage/client] [:bucket :gcp.storage/bucket-name] [:name :non-empty-string]]]
      [:bucket-name-opts [:catn [:bucket :gcp.storage/bucket-name] [:name :non-empty-string] [:opts :gcp.storage/Storage.BlobGetOption]]]
      [:client-id-opts [:catn [:client :gcp.storage/client] [:blobId :gcp.storage/BlobId] [:opts :gcp.storage/Storage.BlobGetOption]]]]
   4 [:catn
      [:client :gcp.storage/client]
      [:bucket :gcp.storage/bucket-name]
      [:name :non-empty-string]
      [:opts :gcp.storage/Storage.BlobGetOption]]})

(dwim/defdwim ->BlobGet
              {:facade    gcp.storage/get-blob
               :cmd       :gcp.storage/BlobGet
               :returns   {:schema :gcp.storage/BlobInfo, :nullable? true}
               :arities   BlobGet-arities
               :normalize (fn [{:keys [cmd client bucket name blobId opts]}]
                            (or (some-> cmd (assoc :op :gcp.storage/BlobGet))
                                (let [resolved-id (or blobId {:bucket bucket :name name})]
                                  (cond-> {:op     :gcp.storage/BlobGet
                                           :blobId resolved-id}
                                    (some? client) (assoc :storage client)
                                    (some? opts)   (assoc :opts opts)))))})

(defmethod g/-execute! :gcp.storage/BlobGet [{:keys [storage blobId opts]}]
  (let [client (client storage)
        id (BlobId/from-edn blobId)
        opts (S/BlobGetOption-Array-from-edn opts)]
    (BlobInfo/to-edn (.get client id opts))))

#!----------------------------------------------------------------------------------------------------------------------
#! BlobGetMany

(def ^:private BlobGetMany-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.storage/BlobGetMany]]]
      [:blobIds [:catn [:blobIds [:sequential :gcp.storage/BlobId]]]]]
   2 [:catn
      [:client :gcp.storage/client]
      [:blobIds [:sequential :gcp.storage/BlobId]]]})

(dwim/defdwim ->BlobGetMany
              {:facade    gcp.storage/get-many-blobs
               :cmd       :gcp.storage/BlobGetMany
               :returns   {:collection :lazy-seq, :schema :gcp.storage/BlobInfo}
               :arities   BlobGetMany-arities
               :normalize (fn [{:keys [cmd client blobIds]}]
                            (or (some-> cmd (assoc :op :gcp.storage/BlobGetMany))
                                (cond-> {:op      :gcp.storage/BlobGetMany
                                         :blobIds blobIds}
                                  (some? client) (assoc :storage client))))})

(defmethod g/-execute! :gcp.storage/BlobGetMany [{:keys [storage blobIds]}]
  (let [client (client storage)
        ids (into-array com.google.cloud.storage.BlobId (map BlobId/from-edn blobIds))]
    (map BlobInfo/to-edn (.get client ids))))

#!----------------------------------------------------------------------------------------------------------------------
#! BlobCreate

(def ^:private BlobCreate-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.storage/BlobCreate]]]
      [:blobInfo [:catn [:blobInfo :gcp.storage/BlobInfo]]]]
   2 [:altn
      [:info-content [:catn [:blobInfo :gcp.storage/BlobInfo] [:content :gcp.storage/blob-content]]]
      [:info-opts [:catn [:blobInfo :gcp.storage/BlobInfo] [:opts :gcp.storage/blob-create-opts]]]
      [:client-info [:catn [:client :gcp.storage/client] [:blobInfo :gcp.storage/BlobInfo]]]]
   3 [:altn
      [:client-info-content [:catn [:client :gcp.storage/client] [:blobInfo :gcp.storage/BlobInfo] [:content :gcp.storage/blob-content]]]
      [:client-info-opts [:catn [:client :gcp.storage/client] [:blobInfo :gcp.storage/BlobInfo] [:opts :gcp.storage/blob-create-opts]]]
      [:info-content-opts [:catn [:blobInfo :gcp.storage/BlobInfo] [:content :gcp.storage/blob-content] [:opts :gcp.storage/blob-create-opts]]]
      [:info-source-buf [:catn [:blobInfo :gcp.storage/BlobInfo] [:content :gcp.storage/blob-stream-source] [:bufferSize :int]]]]
   4 [:altn
      [:client-info-content-opts [:catn [:client :gcp.storage/client] [:blobInfo :gcp.storage/BlobInfo] [:content :gcp.storage/blob-content] [:opts :gcp.storage/blob-create-opts]]]
      [:info-content-off-len [:catn [:blobInfo :gcp.storage/BlobInfo] [:content 'bytes?] [:offset :int] [:length :int]]]
      [:client-info-source-buf [:catn [:client :gcp.storage/client] [:blobInfo :gcp.storage/BlobInfo] [:content :gcp.storage/blob-stream-source] [:bufferSize :int]]]
      [:info-source-buf-opts [:catn [:blobInfo :gcp.storage/BlobInfo] [:content :gcp.storage/blob-stream-source] [:bufferSize :int] [:opts :gcp.storage/Storage.BlobWriteOption]]]]
   5 [:altn
      [:client-info-content-off-len [:catn [:client :gcp.storage/client] [:blobInfo :gcp.storage/BlobInfo] [:content 'bytes?] [:offset :int] [:length :int]]]
      [:info-content-off-len-opts [:catn [:blobInfo :gcp.storage/BlobInfo] [:content 'bytes?] [:offset :int] [:length :int] [:opts :gcp.storage/Storage.BlobTargetOption]]]
      [:client-info-source-buf-opts [:catn [:client :gcp.storage/client] [:blobInfo :gcp.storage/BlobInfo] [:content :gcp.storage/blob-stream-source] [:bufferSize :int] [:opts :gcp.storage/Storage.BlobWriteOption]]]]
   6 [:catn
      [:client :gcp.storage/client]
      [:blobInfo :gcp.storage/BlobInfo]
      [:content 'bytes?]
      [:offset :int]
      [:length :int]
      [:opts :gcp.storage/Storage.BlobTargetOption]]})

(dwim/defdwim ->BlobCreate
              {:facade    gcp.storage/create-blob
               :cmd       :gcp.storage/BlobCreate
               :returns   {:schema :gcp.storage/BlobInfo}
               :arities   BlobCreate-arities
               :normalize (fn [{:keys [cmd client blobInfo content opts offset length bufferSize]}]
                            (or (some-> cmd (assoc :op :gcp.storage/BlobCreate))
                                (cond-> {:op       :gcp.storage/BlobCreate
                                         :blobInfo blobInfo}
                                  (some? client)     (assoc :storage client)
                                  (some? content)    (assoc :content content)
                                  (some? opts)       (assoc :opts opts)
                                  (some? offset)     (assoc :offset offset)
                                  (some? length)     (assoc :length length)
                                  (some? bufferSize) (assoc :bufferSize bufferSize))))})

(defmethod g/-execute! :gcp.storage/BlobCreate [{:keys [storage blobInfo content opts offset length bufferSize]}]
  (let [client (client storage)
        info (BlobInfo/from-edn blobInfo)
        is-path (instance? java.nio.file.Path content)
        is-stream (instance? java.io.InputStream content)]
    (cond
      (and is-stream bufferSize)
      (BlobInfo/to-edn (.createFrom client info ^java.io.InputStream content ^int bufferSize (S/BlobWriteOption-Array-from-edn opts)))
      is-stream
      (BlobInfo/to-edn (.createFrom client info ^java.io.InputStream content (S/BlobWriteOption-Array-from-edn opts)))
      (and is-path bufferSize)
      (BlobInfo/to-edn (.createFrom client info ^java.nio.file.Path content ^int bufferSize (S/BlobWriteOption-Array-from-edn opts)))
      is-path
      (BlobInfo/to-edn (.createFrom client info ^java.nio.file.Path content (S/BlobWriteOption-Array-from-edn opts)))
      (and content offset length)
      (BlobInfo/to-edn (.create client info ^bytes content ^int offset ^int length (S/BlobTargetOption-Array-from-edn opts)))
      content
      (BlobInfo/to-edn (.create client info ^bytes content (S/BlobTargetOption-Array-from-edn opts)))
      :else
      (BlobInfo/to-edn (.create client info (S/BlobTargetOption-Array-from-edn opts))))))

#!----------------------------------------------------------------------------------------------------------------------
#! BlobWriteSession

(def ^:private BlobWriteSession-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.storage/BlobWriteSession]]]
      [:blobInfo [:catn [:blobInfo :gcp.storage/BlobInfo]]]]
   2 [:altn
      [:info-opts [:catn [:blobInfo :gcp.storage/BlobInfo] [:opts :gcp.storage/Storage.BlobWriteOption]]]
      [:client-info [:catn [:client :gcp.storage/client] [:blobInfo :gcp.storage/BlobInfo]]]]
   3 [:catn
      [:client :gcp.storage/client]
      [:blobInfo :gcp.storage/BlobInfo]
      [:opts :gcp.storage/Storage.BlobWriteOption]]})

(dwim/defdwim ->BlobWriteSession
              {:facade    gcp.storage/blob-write-session
               :cmd       :gcp.storage/BlobWriteSession
               :returns   {:handle true :class 'com.google.cloud.storage.BlobWriteSession}
               :arities   BlobWriteSession-arities
               :normalize (fn [{:keys [cmd client blobInfo opts]}]
                            (or (some-> cmd (assoc :op :gcp.storage/BlobWriteSession))
                                (cond-> {:op       :gcp.storage/BlobWriteSession
                                         :blobInfo blobInfo}
                                  (some? client) (assoc :storage client)
                                  (some? opts)   (assoc :opts opts))))})

(defmethod g/-execute! :gcp.storage/BlobWriteSession [{:keys [storage blobInfo opts]}]
  (let [client (client storage)
        info (BlobInfo/from-edn blobInfo)
        opts (S/BlobWriteOption-Array-from-edn opts)]
    (.blobWriteSession client info opts)))

#!----------------------------------------------------------------------------------------------------------------------
#! BlobUpdate

(def ^:private BlobUpdate-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.storage/BlobUpdate]]]
      [:blobInfo [:catn [:blobInfo :gcp.storage/BlobInfo]]]]
   2 [:altn
      [:info-opts [:catn [:blobInfo :gcp.storage/BlobInfo] [:opts :gcp.storage/Storage.BlobTargetOption]]]
      [:client-info [:catn [:client :gcp.storage/client] [:blobInfo :gcp.storage/BlobInfo]]]]
   3 [:catn
      [:client :gcp.storage/client]
      [:blobInfo :gcp.storage/BlobInfo]
      [:opts :gcp.storage/Storage.BlobTargetOption]]})

(dwim/defdwim ->BlobUpdate
              {:facade    gcp.storage/update-blob
               :cmd       :gcp.storage/BlobUpdate
               :returns   {:schema :gcp.storage/BlobInfo}
               :arities   BlobUpdate-arities
               :normalize (fn [{:keys [cmd client blobInfo opts]}]
                            (or (some-> cmd (assoc :op :gcp.storage/BlobUpdate))
                                (cond-> {:op       :gcp.storage/BlobUpdate
                                         :blobInfo blobInfo}
                                  (some? client) (assoc :storage client)
                                  (some? opts)   (assoc :opts opts))))})

(defmethod g/-execute! :gcp.storage/BlobUpdate [{:keys [storage blobInfo opts]}]
  (let [client (client storage)
        info (BlobInfo/from-edn blobInfo)
        opts (S/BlobTargetOption-Array-from-edn opts)]
    (BlobInfo/to-edn (.update client info opts))))

#!----------------------------------------------------------------------------------------------------------------------
#! BlobUpdateMany

(def ^:private BlobUpdateMany-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.storage/BlobUpdateMany]]]
      [:blobInfos [:catn [:blobInfos [:sequential :gcp.storage/BlobInfo]]]]]
   2 [:catn
      [:client :gcp.storage/client]
      [:blobInfos [:sequential :gcp.storage/BlobInfo]]]})

(dwim/defdwim ->BlobUpdateMany
              {:facade    gcp.storage/update-many-blobs
               :cmd       :gcp.storage/BlobUpdateMany
               :returns   {:collection :lazy-seq, :schema :gcp.storage/BlobInfo}
               :arities   BlobUpdateMany-arities
               :normalize (fn [{:keys [cmd client blobInfos]}]
                            (or (some-> cmd (assoc :op :gcp.storage/BlobUpdateMany))
                                (cond-> {:op        :gcp.storage/BlobUpdateMany
                                         :blobInfos blobInfos}
                                  (some? client) (assoc :storage client))))})

(defmethod g/-execute! :gcp.storage/BlobUpdateMany [{:keys [storage blobInfos]}]
  (let [client (client storage)
        infos (into-array com.google.cloud.storage.BlobInfo (map BlobInfo/from-edn blobInfos))]
    (map BlobInfo/to-edn (.update client infos))))

#!----------------------------------------------------------------------------------------------------------------------
#! BlobDelete

(def ^:private BlobDelete-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.storage/BlobDelete]]]
      [:blobId [:catn [:blobId :gcp.storage/BlobId]]]]
   2 [:altn
      [:bucket-name [:catn [:bucket :gcp.storage/bucket-name] [:name :non-empty-string]]]
      [:id-opts [:catn [:blobId :gcp.storage/BlobId] [:opts :gcp.storage/Storage.BlobSourceOption]]]
      [:client-id [:catn [:client :gcp.storage/client] [:blobId :gcp.storage/BlobId]]]]
   3 [:altn
      [:client-bucket-name [:catn [:client :gcp.storage/client] [:bucket :gcp.storage/bucket-name] [:name :non-empty-string]]]
      [:bucket-name-opts [:catn [:bucket :gcp.storage/bucket-name] [:name :non-empty-string] [:opts :gcp.storage/Storage.BlobSourceOption]]]
      [:client-id-opts [:catn [:client :gcp.storage/client] [:blobId :gcp.storage/BlobId] [:opts :gcp.storage/Storage.BlobSourceOption]]]]
   4 [:catn
      [:client :gcp.storage/client]
      [:bucket :gcp.storage/bucket-name]
      [:name :non-empty-string]
      [:opts :gcp.storage/Storage.BlobSourceOption]]})

(dwim/defdwim ->BlobDelete
              {:facade    gcp.storage/delete-blob
               :cmd       :gcp.storage/BlobDelete
               :returns   {:schema :boolean}
               :arities   BlobDelete-arities
               :normalize (fn [{:keys [cmd client bucket name blobId opts]}]
                            (or (some-> cmd (assoc :op :gcp.storage/BlobDelete))
                                (let [resolved-id (or blobId {:bucket bucket :name name})]
                                  (cond-> {:op     :gcp.storage/BlobDelete
                                           :blobId resolved-id}
                                    (some? client) (assoc :storage client)
                                    (some? opts)   (assoc :opts opts)))))})

(defmethod g/-execute! :gcp.storage/BlobDelete [{:keys [storage blobId opts]}]
  (let [client (client storage)
        id (BlobId/from-edn blobId)
        opts (S/BlobSourceOption-Array-from-edn opts)]
    (.delete client id opts)))

#!----------------------------------------------------------------------------------------------------------------------
#! BlobDeleteMany

(def ^:private BlobDeleteMany-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.storage/BlobDeleteMany]]]
      [:blobIds [:catn [:blobIds [:sequential :gcp.storage/BlobId]]]]]
   2 [:catn
      [:client :gcp.storage/client]
      [:blobIds [:sequential :gcp.storage/BlobId]]]})

(dwim/defdwim ->BlobDeleteMany
              {:facade    gcp.storage/delete-many-blobs
               :cmd       :gcp.storage/BlobDeleteMany
               :returns   {:collection :sequential, :schema :boolean}
               :arities   BlobDeleteMany-arities
               :normalize (fn [{:keys [cmd client blobIds]}]
                            (or (some-> cmd (assoc :op :gcp.storage/BlobDeleteMany))
                                (cond-> {:op      :gcp.storage/BlobDeleteMany
                                         :blobIds blobIds}
                                  (some? client) (assoc :storage client))))})

(defmethod g/-execute! :gcp.storage/BlobDeleteMany [{:keys [storage blobIds]}]
  (let [client (client storage)
        ids (into-array com.google.cloud.storage.BlobId (map BlobId/from-edn blobIds))]
    (into [] (.delete client ids))))

#!----------------------------------------------------------------------------------------------------------------------
#! BlobRead

(def ^:private BlobRead-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.storage/BlobRead]]]
      [:blobId [:catn [:blobId :gcp.storage/BlobId]]]]
   2 [:altn
      [:bucket-name [:catn [:bucket :gcp.storage/bucket-name] [:name :non-empty-string]]]
      [:id-opts [:catn [:blobId :gcp.storage/BlobId] [:opts :gcp.storage/Storage.BlobSourceOption]]]
      [:client-id [:catn [:client :gcp.storage/client] [:blobId :gcp.storage/BlobId]]]]
   3 [:altn
      [:client-bucket-name [:catn [:client :gcp.storage/client] [:bucket :gcp.storage/bucket-name] [:name :non-empty-string]]]
      [:bucket-name-opts [:catn [:bucket :gcp.storage/bucket-name] [:name :non-empty-string] [:opts :gcp.storage/Storage.BlobSourceOption]]]
      [:client-id-opts [:catn [:client :gcp.storage/client] [:blobId :gcp.storage/BlobId] [:opts :gcp.storage/Storage.BlobSourceOption]]]]
   4 [:catn
      [:client :gcp.storage/client]
      [:bucket :gcp.storage/bucket-name]
      [:name :non-empty-string]
      [:opts :gcp.storage/Storage.BlobSourceOption]]})

(dwim/defdwim ->BlobRead
              {:facade    gcp.storage/read-blob
               :cmd       :gcp.storage/BlobRead
               :returns   {:schema :bytes}
               :arities   BlobRead-arities
               :normalize (fn [{:keys [cmd client bucket name blobId opts]}]
                            (or (some-> cmd (assoc :op :gcp.storage/BlobRead))
                                (let [resolved-id (or blobId {:bucket bucket :name name})]
                                  (cond-> {:op     :gcp.storage/BlobRead
                                           :blobId resolved-id}
                                    (some? client) (assoc :storage client)
                                    (some? opts)   (assoc :opts opts)))))})

(defmethod g/-execute! :gcp.storage/BlobRead [{:keys [storage blobId opts]}]
  (let [client (client storage)
        id (BlobId/from-edn blobId)
        opts (S/BlobSourceOption-Array-from-edn opts)]
    (.readAllBytes client id opts)))

#!----------------------------------------------------------------------------------------------------------------------
#! BlobMove

(def ^:private BlobMove-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.storage/BlobMove]]]
      [:request [:catn [:request :gcp.storage/Storage.MoveBlobRequest]]]]
   2 [:catn
      [:client :gcp.storage/client]
      [:request :gcp.storage/Storage.MoveBlobRequest]]})

(dwim/defdwim ->BlobMove
              {:facade    gcp.storage/move-blob
               :cmd       :gcp.storage/BlobMove
               :returns   {:schema :gcp.storage/BlobInfo}
               :arities   BlobMove-arities
               :normalize (fn [{:keys [cmd client request]}]
                            (or (some-> cmd (assoc :op :gcp.storage/BlobMove))
                                (cond-> {:op      :gcp.storage/BlobMove
                                         :request request}
                                  (some? client) (assoc :storage client))))})

(defmethod g/-execute! :gcp.storage/BlobMove [{:keys [storage request]}]
  (let [client (client storage)
        req (S/MoveBlobRequest-from-edn request)]
    (BlobInfo/to-edn (.moveBlob client req))))

#!----------------------------------------------------------------------------------------------------------------------
#! BlobDownload

(def ^:private BlobDownload-arities
  {1 [:catn [:cmd :gcp.storage/BlobDownload]]
   2 [:catn
      [:blobId :gcp.storage/BlobId]
      [:destination :gcp.storage/blob-destination]]
   3 [:altn
      [:client-id-dest [:catn [:client :gcp.storage/client] [:blobId :gcp.storage/BlobId] [:destination :gcp.storage/blob-destination]]]
      [:id-dest-opts [:catn [:blobId :gcp.storage/BlobId] [:destination :gcp.storage/blob-destination] [:opts :gcp.storage/Storage.BlobSourceOption]]]]
   4 [:catn
      [:client :gcp.storage/client]
      [:blobId :gcp.storage/BlobId]
      [:destination :gcp.storage/blob-destination]
      [:opts :gcp.storage/Storage.BlobSourceOption]]})

(dwim/defdwim ->BlobDownload
              {:facade    gcp.storage/download-blob
               :cmd       :gcp.storage/BlobDownload
               :returns   {:schema :nil}
               :arities   BlobDownload-arities
               :normalize (fn [{:keys [cmd client blobId destination opts]}]
                            (or (some-> cmd (assoc :op :gcp.storage/BlobDownload))
                                (cond-> {:op          :gcp.storage/BlobDownload
                                         :blobId      blobId
                                         :destination destination}
                                  (some? client) (assoc :storage client)
                                  (some? opts)   (assoc :opts opts))))})

(defmethod g/-execute! :gcp.storage/BlobDownload [{:keys [storage blobId destination opts]}]
  (let [client (client storage)
        id (BlobId/from-edn blobId)
        opts (S/BlobSourceOption-Array-from-edn opts)]
    (.downloadTo client id destination opts)))

#!----------------------------------------------------------------------------------------------------------------------
#! BlobRestore

(def ^:private BlobRestore-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.storage/BlobRestore]]]
      [:blobId [:catn [:blobId :gcp.storage/BlobId]]]]
   2 [:altn
      [:id-opts [:catn [:blobId :gcp.storage/BlobId] [:opts :gcp.storage/Storage.BlobRestoreOption]]]
      [:client-id [:catn [:client :gcp.storage/client] [:blobId :gcp.storage/BlobId]]]]
   3 [:catn
      [:client :gcp.storage/client]
      [:blobId :gcp.storage/BlobId]
      [:opts :gcp.storage/Storage.BlobRestoreOption]]})

(dwim/defdwim ->BlobRestore
              {:facade    gcp.storage/restore-blob
               :cmd       :gcp.storage/BlobRestore
               :returns   {:schema :gcp.storage/BlobInfo}
               :arities   BlobRestore-arities
               :normalize (fn [{:keys [cmd client blobId opts]}]
                            (or (some-> cmd (assoc :op :gcp.storage/BlobRestore))
                                (cond-> {:op     :gcp.storage/BlobRestore
                                         :blobId blobId}
                                  (some? client) (assoc :storage client)
                                  (some? opts)   (assoc :opts opts))))})

(defmethod g/-execute! :gcp.storage/BlobRestore [{:keys [storage blobId opts]}]
  (let [client (client storage)
        id (BlobId/from-edn blobId)
        opts (S/BlobRestoreOption-Array-from-edn opts)]
    (BlobInfo/to-edn (.restore client id opts))))

#!----------------------------------------------------------------------------------------------------------------------
#! BlobSignUrl

(def ^:private BlobSignUrl-arities
  {1 [:catn [:cmd :gcp.storage/BlobSignUrl]]
   3 [:catn
      [:blobInfo :gcp.storage/BlobInfo]
      [:duration :int]
      [:unit (g/instance-schema java.util.concurrent.TimeUnit)]]
   4 [:altn
      [:client-info-dur-unit [:catn [:client :gcp.storage/client] [:blobInfo :gcp.storage/BlobInfo] [:duration :int] [:unit (g/instance-schema java.util.concurrent.TimeUnit)]]]
      [:info-dur-unit-opts [:catn [:blobInfo :gcp.storage/BlobInfo] [:duration :int] [:unit (g/instance-schema java.util.concurrent.TimeUnit)] [:opts :gcp.storage/Storage.SignUrlOption]]]]
   5 [:catn
      [:client :gcp.storage/client]
      [:blobInfo :gcp.storage/BlobInfo]
      [:duration :int]
      [:unit (g/instance-schema java.util.concurrent.TimeUnit)]
      [:opts :gcp.storage/Storage.SignUrlOption]]})

(dwim/defdwim ->BlobSignUrl
              {:facade    gcp.storage/sign-blob-url
               :cmd       :gcp.storage/BlobSignUrl
               :returns   {:handle true :class 'java.net.URL}
               :arities   BlobSignUrl-arities
               :normalize (fn [{:keys [cmd client blobInfo duration unit opts]}]
                            (or (some-> cmd (assoc :op :gcp.storage/BlobSignUrl))
                                (cond-> {:op       :gcp.storage/BlobSignUrl
                                         :blobInfo blobInfo
                                         :duration duration
                                         :unit     unit}
                                  (some? client) (assoc :storage client)
                                  (some? opts)   (assoc :opts opts))))})

(defmethod g/-execute! :gcp.storage/BlobSignUrl [{:keys [storage blobInfo duration unit opts]}]
  (let [client (client storage)
        info (BlobInfo/from-edn blobInfo)
        opts (S/SignUrlOption-Array-from-edn opts)]
    (.signUrl client info (long duration) unit opts)))

#!----------------------------------------------------------------------------------------------------------------------
#! AclList

(def ^:private AclList-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.storage/AclList]]]
      [:blobId [:catn [:blobId :gcp.storage/BlobId]]]
      [:bucket [:catn [:bucket :gcp.storage/bucket-name]]]]
   2 [:altn
      [:client-blobId [:catn [:client :gcp.storage/client] [:blobId :gcp.storage/BlobId]]]
      [:client-bucket [:catn [:client :gcp.storage/client] [:bucket :gcp.storage/bucket-name]]]
      [:bucket-opts [:catn [:bucket :gcp.storage/bucket-name] [:opts :gcp.storage/Storage.BucketSourceOption]]]]
   3 [:catn
      [:client :gcp.storage/client]
      [:bucket :gcp.storage/bucket-name]
      [:opts :gcp.storage/Storage.BucketSourceOption]]})

(dwim/defdwim ->AclList
              {:facade    gcp.storage/list-acls
               :cmd       :gcp.storage/AclList
               :returns   {:collection :lazy-seq, :schema :gcp.storage/Acl}
               :arities   AclList-arities
               :normalize (fn [{:keys [cmd client bucket blobId opts]}]
                            (or (some-> cmd (assoc :op :gcp.storage/AclList))
                                (cond-> {:op :gcp.storage/AclList}
                                  (some? client) (assoc :storage client)
                                  (some? bucket) (assoc :bucket bucket)
                                  (some? blobId) (assoc :blobId blobId)
                                  (some? opts)   (assoc :opts opts))))})

(defmethod g/-execute! :gcp.storage/AclList [{:keys [storage bucket blobId opts]}]
  (let [client (client storage)]
    (if bucket
      (let [opts (S/BucketSourceOption-Array-from-edn opts)]
        (map Acl/to-edn (.listAcls client bucket opts)))
      (let [id (BlobId/from-edn blobId)]
        (map Acl/to-edn (.listAcls client id))))))

#!----------------------------------------------------------------------------------------------------------------------
#! AclCreate

(def ^:private AclCreate-arities
  {1 [:catn [:cmd :gcp.storage/AclCreate]]
   2 [:altn
      [:blobId-acl [:catn [:blobId :gcp.storage/BlobId] [:acl :gcp.storage/Acl]]]
      [:bucket-acl [:catn [:bucket :gcp.storage/bucket-name] [:acl :gcp.storage/Acl]]]]
   3 [:altn
      [:client-blobId-acl [:catn [:client :gcp.storage/client] [:blobId :gcp.storage/BlobId] [:acl :gcp.storage/Acl]]]
      [:client-bucket-acl [:catn [:client :gcp.storage/client] [:bucket :gcp.storage/bucket-name] [:acl :gcp.storage/Acl]]]
      [:bucket-acl-opts [:catn [:bucket :gcp.storage/bucket-name] [:acl :gcp.storage/Acl] [:opts :gcp.storage/Storage.BucketSourceOption]]]]
   4 [:catn
      [:client :gcp.storage/client]
      [:bucket :gcp.storage/bucket-name]
      [:acl :gcp.storage/Acl]
      [:opts :gcp.storage/Storage.BucketSourceOption]]})

(dwim/defdwim ->AclCreate
              {:facade    gcp.storage/create-acl
               :cmd       :gcp.storage/AclCreate
               :returns   {:schema :gcp.storage/Acl}
               :arities   AclCreate-arities
               :normalize (fn [{:keys [cmd client bucket blobId acl opts]}]
                            (or (some-> cmd (assoc :op :gcp.storage/AclCreate))
                                (cond-> {:op  :gcp.storage/AclCreate
                                         :acl acl}
                                  (some? client) (assoc :storage client)
                                  (some? bucket) (assoc :bucket bucket)
                                  (some? blobId) (assoc :blobId blobId)
                                  (some? opts)   (assoc :opts opts))))})

(defmethod g/-execute! :gcp.storage/AclCreate [{:keys [storage bucket blobId acl opts]}]
  (let [client (client storage)
        acl-obj (Acl/from-edn acl)]
    (if bucket
      (let [opts (S/BucketSourceOption-Array-from-edn opts)]
        (Acl/to-edn (.createAcl client bucket acl-obj opts)))
      (let [id (BlobId/from-edn blobId)]
        (Acl/to-edn (.createAcl client id acl-obj))))))

#!----------------------------------------------------------------------------------------------------------------------
#! AclGet

(def ^:private AclGet-arities
  {1 [:catn [:cmd :gcp.storage/AclGet]]
   2 [:altn
      [:blobId-entity [:catn [:blobId :gcp.storage/BlobId] [:entity :gcp.storage/Acl.Entity]]]
      [:bucket-entity [:catn [:bucket :gcp.storage/bucket-name] [:entity :gcp.storage/Acl.Entity]]]]
   3 [:altn
      [:client-blobId-entity [:catn [:client :gcp.storage/client] [:blobId :gcp.storage/BlobId] [:entity :gcp.storage/Acl.Entity]]]
      [:client-bucket-entity [:catn [:client :gcp.storage/client] [:bucket :gcp.storage/bucket-name] [:entity :gcp.storage/Acl.Entity]]]
      [:bucket-entity-opts [:catn [:bucket :gcp.storage/bucket-name] [:entity :gcp.storage/Acl.Entity] [:opts :gcp.storage/Storage.BucketSourceOption]]]]
   4 [:catn
      [:client :gcp.storage/client]
      [:bucket :gcp.storage/bucket-name]
      [:entity :gcp.storage/Acl.Entity]
      [:opts :gcp.storage/Storage.BucketSourceOption]]})

(dwim/defdwim ->AclGet
              {:facade    gcp.storage/get-acl
               :cmd       :gcp.storage/AclGet
               :returns   {:schema :gcp.storage/Acl, :nullable? true}
               :arities   AclGet-arities
               :normalize (fn [{:keys [cmd client bucket blobId entity opts]}]
                            (or (some-> cmd (assoc :op :gcp.storage/AclGet))
                                (cond-> {:op     :gcp.storage/AclGet
                                         :entity entity}
                                  (some? client) (assoc :storage client)
                                  (some? bucket) (assoc :bucket bucket)
                                  (some? blobId) (assoc :blobId blobId)
                                  (some? opts)   (assoc :opts opts))))})

(defmethod g/-execute! :gcp.storage/AclGet [{:keys [storage bucket blobId entity opts]}]
  (let [client (client storage)
        ent (Acl/Entity-from-edn entity)]
    (if bucket
      (let [opts (S/BucketSourceOption-Array-from-edn opts)]
        (Acl/to-edn (.getAcl client bucket ent opts)))
      (let [id (BlobId/from-edn blobId)]
        (Acl/to-edn (.getAcl client id ent))))))

#!----------------------------------------------------------------------------------------------------------------------
#! AclDelete

(def ^:private AclDelete-arities
  {1 [:catn [:cmd :gcp.storage/AclDelete]]
   2 [:altn
      [:blobId-entity [:catn [:blobId :gcp.storage/BlobId] [:entity :gcp.storage/Acl.Entity]]]
      [:bucket-entity [:catn [:bucket :gcp.storage/bucket-name] [:entity :gcp.storage/Acl.Entity]]]]
   3 [:altn
      [:client-blobId-entity [:catn [:client :gcp.storage/client] [:blobId :gcp.storage/BlobId] [:entity :gcp.storage/Acl.Entity]]]
      [:client-bucket-entity [:catn [:client :gcp.storage/client] [:bucket :gcp.storage/bucket-name] [:entity :gcp.storage/Acl.Entity]]]
      [:bucket-entity-opts [:catn [:bucket :gcp.storage/bucket-name] [:entity :gcp.storage/Acl.Entity] [:opts :gcp.storage/Storage.BucketSourceOption]]]]
   4 [:catn
      [:client :gcp.storage/client]
      [:bucket :gcp.storage/bucket-name]
      [:entity :gcp.storage/Acl.Entity]
      [:opts :gcp.storage/Storage.BucketSourceOption]]})

(dwim/defdwim ->AclDelete
              {:facade    gcp.storage/delete-acl
               :cmd       :gcp.storage/AclDelete
               :returns   {:schema :boolean}
               :arities   AclDelete-arities
               :normalize (fn [{:keys [cmd client bucket blobId entity opts]}]
                            (or (some-> cmd (assoc :op :gcp.storage/AclDelete))
                                (cond-> {:op     :gcp.storage/AclDelete
                                         :entity entity}
                                  (some? client) (assoc :storage client)
                                  (some? bucket) (assoc :bucket bucket)
                                  (some? blobId) (assoc :blobId blobId)
                                  (some? opts)   (assoc :opts opts))))})

(defmethod g/-execute! :gcp.storage/AclDelete [{:keys [storage bucket blobId entity opts]}]
  (let [client (client storage)
        ent (Acl/Entity-from-edn entity)]
    (if bucket
      (let [opts (S/BucketSourceOption-Array-from-edn opts)]
        (.deleteAcl client bucket ent opts))
      (let [id (BlobId/from-edn blobId)]
        (.deleteAcl client id ent)))))

#!----------------------------------------------------------------------------------------------------------------------
#! AclUpdate

(def ^:private AclUpdate-arities
  {1 [:catn [:cmd :gcp.storage/AclUpdate]]
   2 [:altn
      [:blobId-acl [:catn [:blobId :gcp.storage/BlobId] [:acl :gcp.storage/Acl]]]
      [:bucket-acl [:catn [:bucket :gcp.storage/bucket-name] [:acl :gcp.storage/Acl]]]]
   3 [:altn
      [:client-blobId-acl [:catn [:client :gcp.storage/client] [:blobId :gcp.storage/BlobId] [:acl :gcp.storage/Acl]]]
      [:client-bucket-acl [:catn [:client :gcp.storage/client] [:bucket :gcp.storage/bucket-name] [:acl :gcp.storage/Acl]]]
      [:bucket-acl-opts [:catn [:bucket :gcp.storage/bucket-name] [:acl :gcp.storage/Acl] [:opts :gcp.storage/Storage.BucketSourceOption]]]]
   4 [:catn
      [:client :gcp.storage/client]
      [:bucket :gcp.storage/bucket-name]
      [:acl :gcp.storage/Acl]
      [:opts :gcp.storage/Storage.BucketSourceOption]]})

(dwim/defdwim ->AclUpdate
              {:facade    gcp.storage/update-acl
               :cmd       :gcp.storage/AclUpdate
               :returns   {:schema :gcp.storage/Acl}
               :arities   AclUpdate-arities
               :normalize (fn [{:keys [cmd client bucket blobId acl opts]}]
                            (or (some-> cmd (assoc :op :gcp.storage/AclUpdate))
                                (cond-> {:op  :gcp.storage/AclUpdate
                                         :acl acl}
                                  (some? client) (assoc :storage client)
                                  (some? bucket) (assoc :bucket bucket)
                                  (some? blobId) (assoc :blobId blobId)
                                  (some? opts)   (assoc :opts opts))))})

(defmethod g/-execute! :gcp.storage/AclUpdate [{:keys [storage bucket blobId acl opts]}]
  (let [client (client storage)
        acl-obj (Acl/from-edn acl)]
    (if bucket
      (let [opts (S/BucketSourceOption-Array-from-edn opts)]
        (Acl/to-edn (.updateAcl client bucket acl-obj opts)))
      (let [id (BlobId/from-edn blobId)]
        (Acl/to-edn (.updateAcl client id acl-obj))))))

#!----------------------------------------------------------------------------------------------------------------------
#! DefaultAclList

(def ^:private DefaultAclList-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.storage/DefaultAclList]]]
      [:bucket [:catn [:bucket :gcp.storage/bucket-name]]]]
   2 [:catn
      [:client :gcp.storage/client]
      [:bucket :gcp.storage/bucket-name]]})

(dwim/defdwim ->DefaultAclList
              {:facade    gcp.storage/list-default-acls
               :cmd       :gcp.storage/DefaultAclList
               :returns   {:collection :lazy-seq, :schema :gcp.storage/Acl}
               :arities   DefaultAclList-arities
               :normalize (fn [{:keys [cmd client bucket]}]
                            (or (some-> cmd (assoc :op :gcp.storage/DefaultAclList))
                                (cond-> {:op     :gcp.storage/DefaultAclList
                                         :bucket bucket}
                                  (some? client) (assoc :storage client))))})

(defmethod g/-execute! :gcp.storage/DefaultAclList [{:keys [storage bucket]}]
  (let [client (client storage)]
    (map Acl/to-edn (.listDefaultAcls client bucket))))

#!----------------------------------------------------------------------------------------------------------------------
#! DefaultAclGet

(def ^:private DefaultAclGet-arities
  {1 [:catn [:cmd :gcp.storage/DefaultAclGet]]
   2 [:catn
      [:bucket :gcp.storage/bucket-name]
      [:entity :gcp.storage/Acl.Entity]]
   3 [:catn
      [:client :gcp.storage/client]
      [:bucket :gcp.storage/bucket-name]
      [:entity :gcp.storage/Acl.Entity]]})

(dwim/defdwim ->DefaultAclGet
              {:facade    gcp.storage/get-default-acl
               :cmd       :gcp.storage/DefaultAclGet
               :returns   {:schema :gcp.storage/Acl, :nullable? true}
               :arities   DefaultAclGet-arities
               :normalize (fn [{:keys [cmd client bucket entity]}]
                            (or (some-> cmd (assoc :op :gcp.storage/DefaultAclGet))
                                (cond-> {:op     :gcp.storage/DefaultAclGet
                                         :bucket bucket
                                         :entity entity}
                                  (some? client) (assoc :storage client))))})

(defmethod g/-execute! :gcp.storage/DefaultAclGet [{:keys [storage bucket entity]}]
  (let [client (client storage)
        ent (Acl/Entity-from-edn entity)]
    (Acl/to-edn (.getDefaultAcl client bucket ent))))

#!----------------------------------------------------------------------------------------------------------------------
#! DefaultAclCreate

(def ^:private DefaultAclCreate-arities
  {1 [:catn [:cmd :gcp.storage/DefaultAclCreate]]
   2 [:catn
      [:bucket :gcp.storage/bucket-name]
      [:acl :gcp.storage/Acl]]
   3 [:catn
      [:client :gcp.storage/client]
      [:bucket :gcp.storage/bucket-name]
      [:acl :gcp.storage/Acl]]})

(dwim/defdwim ->DefaultAclCreate
              {:facade    gcp.storage/create-default-acl
               :cmd       :gcp.storage/DefaultAclCreate
               :returns   {:schema :gcp.storage/Acl}
               :arities   DefaultAclCreate-arities
               :normalize (fn [{:keys [cmd client bucket acl]}]
                            (or (some-> cmd (assoc :op :gcp.storage/DefaultAclCreate))
                                (cond-> {:op     :gcp.storage/DefaultAclCreate
                                         :bucket bucket
                                         :acl    acl}
                                  (some? client) (assoc :storage client))))})

(defmethod g/-execute! :gcp.storage/DefaultAclCreate [{:keys [storage bucket acl]}]
  (let [client (client storage)
        acl-obj (Acl/from-edn acl)]
    (Acl/to-edn (.createDefaultAcl client bucket acl-obj))))

#!----------------------------------------------------------------------------------------------------------------------
#! DefaultAclUpdate

(def ^:private DefaultAclUpdate-arities
  {1 [:catn [:cmd :gcp.storage/DefaultAclUpdate]]
   2 [:catn
      [:bucket :gcp.storage/bucket-name]
      [:acl :gcp.storage/Acl]]
   3 [:catn
      [:client :gcp.storage/client]
      [:bucket :gcp.storage/bucket-name]
      [:acl :gcp.storage/Acl]]})

(dwim/defdwim ->DefaultAclUpdate
              {:facade    gcp.storage/update-default-acl
               :cmd       :gcp.storage/DefaultAclUpdate
               :returns   {:schema :gcp.storage/Acl}
               :arities   DefaultAclUpdate-arities
               :normalize (fn [{:keys [cmd client bucket acl]}]
                            (or (some-> cmd (assoc :op :gcp.storage/DefaultAclUpdate))
                                (cond-> {:op     :gcp.storage/DefaultAclUpdate
                                         :bucket bucket
                                         :acl    acl}
                                  (some? client) (assoc :storage client))))})

(defmethod g/-execute! :gcp.storage/DefaultAclUpdate [{:keys [storage bucket acl]}]
  (let [client (client storage)
        acl-obj (Acl/from-edn acl)]
    (Acl/to-edn (.updateDefaultAcl client bucket acl-obj))))

#!----------------------------------------------------------------------------------------------------------------------
#! DefaultAclDelete

(def ^:private DefaultAclDelete-arities
  {1 [:catn [:cmd :gcp.storage/DefaultAclDelete]]
   2 [:catn
      [:bucket :gcp.storage/bucket-name]
      [:entity :gcp.storage/Acl.Entity]]
   3 [:catn
      [:client :gcp.storage/client]
      [:bucket :gcp.storage/bucket-name]
      [:entity :gcp.storage/Acl.Entity]]})

(dwim/defdwim ->DefaultAclDelete
              {:facade    gcp.storage/delete-default-acl
               :cmd       :gcp.storage/DefaultAclDelete
               :returns   {:schema :boolean}
               :arities   DefaultAclDelete-arities
               :normalize (fn [{:keys [cmd client bucket entity]}]
                            (or (some-> cmd (assoc :op :gcp.storage/DefaultAclDelete))
                                (cond-> {:op     :gcp.storage/DefaultAclDelete
                                         :bucket bucket
                                         :entity entity}
                                  (some? client) (assoc :storage client))))})

(defmethod g/-execute! :gcp.storage/DefaultAclDelete [{:keys [storage bucket entity]}]
  (let [client (client storage)
        ent (Acl/Entity-from-edn entity)]
    (.deleteDefaultAcl client bucket ent)))

#!----------------------------------------------------------------------------------------------------------------------
#! HmacKeysList

(def ^:private HmacKeysList-arities
  {0 [:catn]
   1 [:altn
      [:cmd [:catn [:cmd :gcp.storage/HmacKeysList]]]
      [:opts [:catn [:opts :gcp.storage/Storage.ListHmacKeysOption]]]
      [:client [:catn [:client :gcp.storage/client]]]]
   2 [:catn
      [:client :gcp.storage/client]
      [:opts :gcp.storage/Storage.ListHmacKeysOption]]})

(dwim/defdwim ->HmacKeysList
              {:facade    gcp.storage/list-hmac-keys
               :cmd       :gcp.storage/HmacKeysList
               :returns   {:collection :lazy-seq, :schema :gcp.storage/HmacKey.HmacKeyMetadata}
               :arities   HmacKeysList-arities
               :normalize (fn [{:keys [cmd client opts]}]
                            (or (some-> cmd (assoc :op :gcp.storage/HmacKeysList))
                                (cond-> {:op :gcp.storage/HmacKeysList}
                                  (some? client) (assoc :storage client)
                                  (some? opts)   (assoc :opts opts))))})

(defmethod g/-execute! :gcp.storage/HmacKeysList [{:keys [storage opts]}]
  (let [client (client storage)
        opts (S/ListHmacKeysOption-Array-from-edn opts)
        res (.listHmacKeys client opts)]
    (map HmacKey/HmacKeyMetadata-to-edn (seq (.iterateAll res)))))

#!----------------------------------------------------------------------------------------------------------------------
#! HmacKeyGet

(def ^:private HmacKeyGet-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.storage/HmacKeyGet]]]
      [:accessId [:catn [:accessId :non-empty-string]]]]
   2 [:altn
      [:id-opts [:catn [:accessId :non-empty-string] [:opts :gcp.storage/Storage.GetHmacKeyOption]]]
      [:client-id [:catn [:client :gcp.storage/client] [:accessId :non-empty-string]]]]
   3 [:catn
      [:client :gcp.storage/client]
      [:accessId :non-empty-string]
      [:opts :gcp.storage/Storage.GetHmacKeyOption]]})

(dwim/defdwim ->HmacKeyGet
              {:facade    gcp.storage/get-hmac-key
               :cmd       :gcp.storage/HmacKeyGet
               :returns   {:schema :gcp.storage/HmacKey.HmacKeyMetadata, :nullable? true}
               :arities   HmacKeyGet-arities
               :normalize (fn [{:keys [cmd client accessId opts]}]
                            (or (some-> cmd (assoc :op :gcp.storage/HmacKeyGet))
                                (cond-> {:op       :gcp.storage/HmacKeyGet
                                         :accessId accessId}
                                  (some? client) (assoc :storage client)
                                  (some? opts)   (assoc :opts opts))))})

(defmethod g/-execute! :gcp.storage/HmacKeyGet [{:keys [storage accessId opts]}]
  (let [client (client storage)
        opts (S/GetHmacKeyOption-Array-from-edn opts)]
    (HmacKey/HmacKeyMetadata-to-edn (.getHmacKey client accessId opts))))

#!----------------------------------------------------------------------------------------------------------------------
#! HmacKeyCreate

(def ^:private HmacKeyCreate-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.storage/HmacKeyCreate]]]
      [:serviceAccount [:catn [:serviceAccount :gcp.storage/ServiceAccount]]]]
   2 [:altn
      [:sa-opts [:catn [:serviceAccount :gcp.storage/ServiceAccount] [:opts :gcp.storage/Storage.CreateHmacKeyOption]]]
      [:client-sa [:catn [:client :gcp.storage/client] [:serviceAccount :gcp.storage/ServiceAccount]]]]
   3 [:catn
      [:client :gcp.storage/client]
      [:serviceAccount :gcp.storage/ServiceAccount]
      [:opts :gcp.storage/Storage.CreateHmacKeyOption]]})

(dwim/defdwim ->HmacKeyCreate
              {:facade    gcp.storage/create-hmac-key
               :cmd       :gcp.storage/HmacKeyCreate
               :returns   {:schema :gcp.storage/HmacKey}
               :arities   HmacKeyCreate-arities
               :normalize (fn [{:keys [cmd client serviceAccount opts]}]
                            (or (some-> cmd (assoc :op :gcp.storage/HmacKeyCreate))
                                (cond-> {:op             :gcp.storage/HmacKeyCreate
                                         :serviceAccount serviceAccount}
                                  (some? client) (assoc :storage client)
                                  (some? opts)   (assoc :opts opts))))})

(defmethod g/-execute! :gcp.storage/HmacKeyCreate [{:keys [storage serviceAccount opts]}]
  (let [client (client storage)
        sa (ServiceAccount/from-edn serviceAccount)
        opts (S/CreateHmacKeyOption-Array-from-edn opts)]
    (HmacKey/to-edn (.createHmacKey client sa opts))))

#!----------------------------------------------------------------------------------------------------------------------
#! HmacKeyUpdate

(def ^:private HmacKeyUpdate-arities
  {1 [:catn [:cmd :gcp.storage/HmacKeyUpdate]]
   2 [:catn
      [:hmacKeyMetadata :gcp.storage/HmacKey.HmacKeyMetadata]
      [:state :gcp.storage/HmacKey.HmacKeyState]]
   3 [:altn
      [:meta-state-opts [:catn [:hmacKeyMetadata :gcp.storage/HmacKey.HmacKeyMetadata] [:state :gcp.storage/HmacKey.HmacKeyState] [:opts :gcp.storage/Storage.UpdateHmacKeyOption]]]
      [:client-meta-state [:catn [:client :gcp.storage/client] [:hmacKeyMetadata :gcp.storage/HmacKey.HmacKeyMetadata] [:state :gcp.storage/HmacKey.HmacKeyState]]]]
   4 [:catn
      [:client :gcp.storage/client]
      [:hmacKeyMetadata :gcp.storage/HmacKey.HmacKeyMetadata]
      [:state :gcp.storage/HmacKey.HmacKeyState]
      [:opts :gcp.storage/Storage.UpdateHmacKeyOption]]})

(dwim/defdwim ->HmacKeyUpdate
              {:facade    gcp.storage/update-hmac-key
               :cmd       :gcp.storage/HmacKeyUpdate
               :returns   {:schema :gcp.storage/HmacKey.HmacKeyMetadata}
               :arities   HmacKeyUpdate-arities
               :normalize (fn [{:keys [cmd client hmacKeyMetadata state opts]}]
                            (or (some-> cmd (assoc :op :gcp.storage/HmacKeyUpdate))
                                (cond-> {:op              :gcp.storage/HmacKeyUpdate
                                         :hmacKeyMetadata hmacKeyMetadata
                                         :state           state}
                                  (some? client) (assoc :storage client)
                                  (some? opts)   (assoc :opts opts))))})

(defmethod g/-execute! :gcp.storage/HmacKeyUpdate [{:keys [storage hmacKeyMetadata state opts]}]
  (let [client (client storage)
        meta (HmacKey/HmacKeyMetadata-from-edn hmacKeyMetadata)
        st (HmacKey/HmacKeyState-from-edn state)
        opts (S/UpdateHmacKeyOption-Array-from-edn opts)]
    (HmacKey/HmacKeyMetadata-to-edn (.updateHmacKeyState client meta st opts))))

#!----------------------------------------------------------------------------------------------------------------------
#! HmacKeyDelete

(def ^:private HmacKeyDelete-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.storage/HmacKeyDelete]]]
      [:hmacKeyMetadata [:catn [:hmacKeyMetadata :gcp.storage/HmacKey.HmacKeyMetadata]]]]
   2 [:altn
      [:meta-opts [:catn [:hmacKeyMetadata :gcp.storage/HmacKey.HmacKeyMetadata] [:opts :gcp.storage/Storage.DeleteHmacKeyOption]]]
      [:client-meta [:catn [:client :gcp.storage/client] [:hmacKeyMetadata :gcp.storage/HmacKey.HmacKeyMetadata]]]]
   3 [:catn
      [:client :gcp.storage/client]
      [:hmacKeyMetadata :gcp.storage/HmacKey.HmacKeyMetadata]
      [:opts :gcp.storage/Storage.DeleteHmacKeyOption]]})

(dwim/defdwim ->HmacKeyDelete
              {:facade    gcp.storage/delete-hmac-key
               :cmd       :gcp.storage/HmacKeyDelete
               :returns   {:schema :boolean}
               :arities   HmacKeyDelete-arities
               :normalize (fn [{:keys [cmd client hmacKeyMetadata opts]}]
                            (or (some-> cmd (assoc :op :gcp.storage/HmacKeyDelete))
                                (cond-> {:op              :gcp.storage/HmacKeyDelete
                                         :hmacKeyMetadata hmacKeyMetadata}
                                  (some? client) (assoc :storage client)
                                  (some? opts)   (assoc :opts opts))))})

(defmethod g/-execute! :gcp.storage/HmacKeyDelete [{:keys [storage hmacKeyMetadata opts]}]
  (let [client (client storage)
        meta (HmacKey/HmacKeyMetadata-from-edn hmacKeyMetadata)
        opts (S/DeleteHmacKeyOption-Array-from-edn opts)]
    (.deleteHmacKey client meta opts)))

#!----------------------------------------------------------------------------------------------------------------------
#! NotificationsList

(def ^:private NotificationsList-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.storage/NotificationsList]]]
      [:bucket [:catn [:bucket :gcp.storage/bucket-name]]]]
   2 [:catn
      [:client :gcp.storage/client]
      [:bucket :gcp.storage/bucket-name]]})

(dwim/defdwim ->NotificationsList
              {:facade    gcp.storage/list-notifications
               :cmd       :gcp.storage/NotificationsList
               :returns   {:collection :lazy-seq, :schema :gcp.storage/NotificationInfo}
               :arities   NotificationsList-arities
               :normalize (fn [{:keys [cmd client bucket]}]
                            (or (some-> cmd (assoc :op :gcp.storage/NotificationsList))
                                (cond-> {:op     :gcp.storage/NotificationsList
                                         :bucket bucket}
                                  (some? client) (assoc :storage client))))})

(defmethod g/-execute! :gcp.storage/NotificationsList [{:keys [storage bucket]}]
  (let [client (client storage)]
    (map NotificationInfo/to-edn (.listNotifications client bucket))))

#!----------------------------------------------------------------------------------------------------------------------
#! NotificationGet

(def ^:private NotificationGet-arities
  {1 [:catn [:cmd :gcp.storage/NotificationGet]]
   2 [:catn
      [:bucket :gcp.storage/bucket-name]
      [:notificationId :non-empty-string]]
   3 [:catn
      [:client :gcp.storage/client]
      [:bucket :gcp.storage/bucket-name]
      [:notificationId :non-empty-string]]})

(dwim/defdwim ->NotificationGet
              {:facade    gcp.storage/get-notification
               :cmd       :gcp.storage/NotificationGet
               :returns   {:schema :gcp.storage/NotificationInfo, :nullable? true}
               :arities   NotificationGet-arities
               :normalize (fn [{:keys [cmd client bucket notificationId]}]
                            (or (some-> cmd (assoc :op :gcp.storage/NotificationGet))
                                (cond-> {:op             :gcp.storage/NotificationGet
                                         :bucket         bucket
                                         :notificationId notificationId}
                                  (some? client) (assoc :storage client))))})

(defmethod g/-execute! :gcp.storage/NotificationGet [{:keys [storage bucket notificationId]}]
  (let [client (client storage)]
    (NotificationInfo/to-edn (.getNotification client bucket notificationId))))

#!----------------------------------------------------------------------------------------------------------------------
#! NotificationCreate

(def ^:private NotificationCreate-arities
  {1 [:catn [:cmd :gcp.storage/NotificationCreate]]
   2 [:catn
      [:bucket :gcp.storage/bucket-name]
      [:notificationInfo :gcp.storage/NotificationInfo]]
   3 [:catn
      [:client :gcp.storage/client]
      [:bucket :gcp.storage/bucket-name]
      [:notificationInfo :gcp.storage/NotificationInfo]]})

(dwim/defdwim ->NotificationCreate
              {:facade    gcp.storage/create-notification
               :cmd       :gcp.storage/NotificationCreate
               :returns   {:schema :gcp.storage/NotificationInfo}
               :arities   NotificationCreate-arities
               :normalize (fn [{:keys [cmd client bucket notificationInfo]}]
                            (or (some-> cmd (assoc :op :gcp.storage/NotificationCreate))
                                (cond-> {:op               :gcp.storage/NotificationCreate
                                         :bucket           bucket
                                         :notificationInfo notificationInfo}
                                  (some? client) (assoc :storage client))))})

(defmethod g/-execute! :gcp.storage/NotificationCreate [{:keys [storage bucket notificationInfo]}]
  (let [client (client storage)
        info (NotificationInfo/from-edn notificationInfo)]
    (NotificationInfo/to-edn (.createNotification client bucket info))))

#!----------------------------------------------------------------------------------------------------------------------
#! NotificationDelete

(def ^:private NotificationDelete-arities
  {1 [:catn [:cmd :gcp.storage/NotificationDelete]]
   2 [:catn
      [:bucket :gcp.storage/bucket-name]
      [:notificationId :non-empty-string]]
   3 [:catn
      [:client :gcp.storage/client]
      [:bucket :gcp.storage/bucket-name]
      [:notificationId :non-empty-string]]})

(dwim/defdwim ->NotificationDelete
              {:facade    gcp.storage/delete-notification
               :cmd       :gcp.storage/NotificationDelete
               :returns   {:schema :boolean}
               :arities   NotificationDelete-arities
               :normalize (fn [{:keys [cmd client bucket notificationId]}]
                            (or (some-> cmd (assoc :op :gcp.storage/NotificationDelete))
                                (cond-> {:op             :gcp.storage/NotificationDelete
                                         :bucket         bucket
                                         :notificationId notificationId}
                                  (some? client) (assoc :storage client))))})

(defmethod g/-execute! :gcp.storage/NotificationDelete [{:keys [storage bucket notificationId]}]
  (let [client (client storage)]
    (.deleteNotification client bucket notificationId)))

#!----------------------------------------------------------------------------------------------------------------------
#! IamPolicyGet

(def ^:private IamPolicyGet-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.storage/IamPolicyGet]]]
      [:bucket [:catn [:bucket :gcp.storage/bucket-name]]]]
   2 [:altn
      [:bucket-opts [:catn [:bucket :gcp.storage/bucket-name] [:opts :gcp.storage/Storage.BucketSourceOption]]]
      [:client-bucket [:catn [:client :gcp.storage/client] [:bucket :gcp.storage/bucket-name]]]]
   3 [:catn
      [:client :gcp.storage/client]
      [:bucket :gcp.storage/bucket-name]
      [:opts :gcp.storage/Storage.BucketSourceOption]]})

(dwim/defdwim ->IamPolicyGet
              {:facade    gcp.storage/get-iam-policy
               :cmd       :gcp.storage/IamPolicyGet
               :returns   {:schema :gcp.foreign.com.google.cloud/Policy, :nullable? true}
               :arities   IamPolicyGet-arities
               :normalize (fn [{:keys [cmd client bucket opts]}]
                            (or (some-> cmd (assoc :op :gcp.storage/IamPolicyGet))
                                (cond-> {:op     :gcp.storage/IamPolicyGet
                                         :bucket bucket}
                                  (some? client) (assoc :storage client)
                                  (some? opts)   (assoc :opts opts))))})

(defmethod g/-execute! :gcp.storage/IamPolicyGet [{:keys [storage bucket opts]}]
  (let [client (client storage)
        opts (S/BucketSourceOption-Array-from-edn opts)]
    (some-> (.getIamPolicy client bucket opts) cloud/Policy-to-edn)))

#!----------------------------------------------------------------------------------------------------------------------
#! IamPolicySet

(def ^:private IamPolicySet-arities
  {1 [:catn [:cmd :gcp.storage/IamPolicySet]]
   2 [:catn
      [:bucket :gcp.storage/bucket-name]
      [:policy ::cloud/Policy]]
   3 [:altn
      [:bucket-policy-opts [:catn [:bucket :gcp.storage/bucket-name] [:policy ::cloud/Policy] [:opts :gcp.storage/Storage.BucketSourceOption]]]
      [:client-bucket-policy [:catn [:client :gcp.storage/client] [:bucket :gcp.storage/bucket-name] [:policy ::cloud/Policy]]]]
   4 [:catn
      [:client :gcp.storage/client]
      [:bucket :gcp.storage/bucket-name]
      [:policy ::cloud/Policy]
      [:opts :gcp.storage/Storage.BucketSourceOption]]})

(dwim/defdwim ->IamPolicySet
              {:facade    gcp.storage/set-iam-policy
               :cmd       :gcp.storage/IamPolicySet
               :returns   {:schema :gcp.foreign.com.google.cloud/Policy, :nullable? true}
               :arities   IamPolicySet-arities
               :normalize (fn [{:keys [cmd client bucket policy opts]}]
                            (or (some-> cmd (assoc :op :gcp.storage/IamPolicySet))
                                (cond-> {:op     :gcp.storage/IamPolicySet
                                         :bucket bucket
                                         :policy policy}
                                  (some? client) (assoc :storage client)
                                  (some? opts)   (assoc :opts opts))))})

(defmethod g/-execute! :gcp.storage/IamPolicySet [{:keys [storage bucket policy opts]}]
  (let [client (client storage)
        policy (cloud/Policy-from-edn policy)
        opts (S/BucketSourceOption-Array-from-edn opts)]
    (some-> (.setIamPolicy client bucket policy opts) cloud/Policy-to-edn)))

#!----------------------------------------------------------------------------------------------------------------------
#! IamPermissionsTest

(def ^:private IamPermissionsTest-arities
  {1 [:catn [:cmd :gcp.storage/IamPermissionsTest]]
   2 [:catn
      [:bucket :gcp.storage/bucket-name]
      [:permissions [:sequential :string]]]
   3 [:altn
      [:bucket-perms-opts [:catn [:bucket :gcp.storage/bucket-name] [:permissions [:sequential :string]] [:opts :gcp.storage/Storage.BucketSourceOption]]]
      [:client-bucket-perms [:catn [:client :gcp.storage/client] [:bucket :gcp.storage/bucket-name] [:permissions [:sequential :string]]]]]
   4 [:catn
      [:client :gcp.storage/client]
      [:bucket :gcp.storage/bucket-name]
      [:permissions [:sequential :string]]
      [:opts :gcp.storage/Storage.BucketSourceOption]]})

(dwim/defdwim ->IamPermissionsTest
              {:facade    gcp.storage/test-iam-permissions
               :cmd       :gcp.storage/IamPermissionsTest
               :returns   {:collection :vector, :schema :boolean}
               :arities   IamPermissionsTest-arities
               :normalize (fn [{:keys [cmd client bucket permissions opts]}]
                            (or (some-> cmd (assoc :op :gcp.storage/IamPermissionsTest))
                                (cond-> {:op          :gcp.storage/IamPermissionsTest
                                         :bucket      bucket
                                         :permissions permissions}
                                  (some? client) (assoc :storage client)
                                  (some? opts)   (assoc :opts opts))))})

(defmethod g/-execute! :gcp.storage/IamPermissionsTest [{:keys [storage bucket permissions opts]}]
  (let [client (client storage)
        permissions (vec permissions)
        opts (S/BucketSourceOption-Array-from-edn opts)]
    (into [] (.testIamPermissions client bucket permissions opts))))

#!----------------------------------------------------------------------------------------------------------------------
#! ServiceAccountGet

(def ^:private ServiceAccountGet-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.storage/ServiceAccountGet]]]
      [:project [:catn [:projectId :non-empty-string]]]]
   2 [:catn
      [:client :gcp.storage/client]
      [:projectId :non-empty-string]]})

(dwim/defdwim ->ServiceAccountGet
              {:facade    gcp.storage/get-service-account
               :cmd       :gcp.storage/ServiceAccountGet
               :returns   {:schema :gcp.storage/ServiceAccount}
               :arities   ServiceAccountGet-arities
               :normalize (fn [{:keys [cmd client projectId]}]
                            (or (some-> cmd (assoc :op :gcp.storage/ServiceAccountGet))
                                (cond-> {:op        :gcp.storage/ServiceAccountGet
                                         :projectId projectId}
                                  (some? client) (assoc :storage client))))})

(defmethod g/-execute! :gcp.storage/ServiceAccountGet [{:keys [storage projectId]}]
  (let [client (client storage)]
    (ServiceAccount/to-edn (.getServiceAccount client projectId))))

#!----------------------------------------------------------------------------------------------------------------------
#! BlobCompose

(def ^:private BlobCompose-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.storage/BlobCompose]]]
      [:request [:catn [:request :gcp.storage/compose-request]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.storage/client] [:request :gcp.storage/compose-request]]]
      [:sources-target [:catn [:sourceBlobs [:sequential {:min 1} :gcp.storage/compose-source]] [:target :gcp.storage/BlobInfo]]]]
   3 [:altn
      [:client-sources-target [:catn [:client :gcp.storage/client] [:sourceBlobs [:sequential {:min 1} :gcp.storage/compose-source]] [:target :gcp.storage/BlobInfo]]]
      [:sources-target-opts [:catn [:sourceBlobs [:sequential {:min 1} :gcp.storage/compose-source]] [:target :gcp.storage/BlobInfo] [:targetOptions :gcp.storage/Storage.BlobTargetOption]]]
      [:bucket-sources-target [:catn [:bucket :gcp.storage/bucket-name] [:sourceBlobs [:sequential {:min 1} :gcp.storage/compose-source]] [:targetName :non-empty-string]]]]
   4 [:altn
      [:client-sources-target-opts [:catn [:client :gcp.storage/client] [:sourceBlobs [:sequential {:min 1} :gcp.storage/compose-source]] [:target :gcp.storage/BlobInfo] [:targetOptions :gcp.storage/Storage.BlobTargetOption]]]
      [:client-bucket-sources-target [:catn [:client :gcp.storage/client] [:bucket :gcp.storage/bucket-name] [:sourceBlobs [:sequential {:min 1} :gcp.storage/compose-source]] [:targetName :non-empty-string]]]
      [:bucket-sources-target-opts [:catn [:bucket :gcp.storage/bucket-name] [:sourceBlobs [:sequential {:min 1} :gcp.storage/compose-source]] [:targetName :non-empty-string] [:targetOptions :gcp.storage/Storage.BlobTargetOption]]]]
   5 [:catn
      [:client :gcp.storage/client]
      [:bucket :gcp.storage/bucket-name]
      [:sourceBlobs [:sequential {:min 1} :gcp.storage/compose-source]]
      [:targetName :non-empty-string]
      [:targetOptions :gcp.storage/Storage.BlobTargetOption]]})

(dwim/defdwim ->BlobCompose
              {:facade    gcp.storage/compose-blobs
               :cmd       :gcp.storage/BlobCompose
               :returns   {:schema :gcp.storage/BlobInfo}
               :arities   BlobCompose-arities
               :normalize (fn [{:keys [cmd client request bucket sourceBlobs target targetName targetOptions]}]
                            (or (some-> cmd (assoc :op :gcp.storage/BlobCompose))
                                (let [resolved-target (or target {:blobId {:bucket bucket :name targetName}})
                                      resolved-req    (or request
                                                          (cond-> {:sourceBlobs sourceBlobs
                                                                   :target      resolved-target}
                                                            (some? targetOptions) (assoc :targetOptions targetOptions)))]
                                  (cond-> {:op      :gcp.storage/BlobCompose
                                           :request resolved-req}
                                    (some? client) (assoc :storage client)))))})

(defmethod g/-execute! :gcp.storage/BlobCompose [{:keys [storage request]}]
  (let [client (client storage)
        req (if (instance? Storage$ComposeRequest request)
              request
              (S/ComposeRequest-from-edn request))]
    (BlobInfo/to-edn (.compose client req))))

#!----------------------------------------------------------------------------------------------------------------------
#! BlobReader

(def ^:private BlobReader-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.storage/BlobReader]]]
      [:blobId [:catn [:blobId :gcp.storage/BlobId]]]]
   2 [:altn
      [:bucket-name [:catn [:bucket :gcp.storage/bucket-name] [:name :non-empty-string]]]
      [:id-opts [:catn [:blobId :gcp.storage/BlobId] [:opts :gcp.storage/Storage.BlobSourceOption]]]
      [:client-id [:catn [:client :gcp.storage/client] [:blobId :gcp.storage/BlobId]]]]
   3 [:altn
      [:client-bucket-name [:catn [:client :gcp.storage/client] [:bucket :gcp.storage/bucket-name] [:name :non-empty-string]]]
      [:bucket-name-opts [:catn [:bucket :gcp.storage/bucket-name] [:name :non-empty-string] [:opts :gcp.storage/Storage.BlobSourceOption]]]
      [:client-id-opts [:catn [:client :gcp.storage/client] [:blobId :gcp.storage/BlobId] [:opts :gcp.storage/Storage.BlobSourceOption]]]]
   4 [:catn
      [:client :gcp.storage/client]
      [:bucket :gcp.storage/bucket-name]
      [:name :non-empty-string]
      [:opts :gcp.storage/Storage.BlobSourceOption]]})

(dwim/defdwim ->BlobReader
              {:facade    gcp.storage/reader
               :cmd       :gcp.storage/BlobReader
               :returns   {:handle true :class 'com.google.cloud.ReadChannel}
               :arities   BlobReader-arities
               :normalize (fn [{:keys [cmd client bucket name blobId opts]}]
                            (or (some-> cmd (assoc :op :gcp.storage/BlobReader))
                                (let [resolved-id (or blobId {:bucket bucket :name name})]
                                  (cond-> {:op     :gcp.storage/BlobReader
                                           :blobId resolved-id}
                                    (some? client) (assoc :storage client)
                                    (some? opts)   (assoc :opts opts)))))})

(defmethod g/-execute! :gcp.storage/BlobReader [{:keys [storage blobId opts]}]
  (let [client (client storage)
        id (BlobId/from-edn blobId)
        opts (S/BlobSourceOption-Array-from-edn opts)]
    (.reader client id opts)))

#!----------------------------------------------------------------------------------------------------------------------
#! BlobWriter

(def ^:private BlobWriter-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.storage/BlobWriter]]]
      [:blobInfo [:catn [:blobInfo :gcp.storage/BlobInfo]]]
      [:signedURL [:catn [:signedURL :gcp.storage/signed-url]]]]
   2 [:altn
      [:info-opts [:catn [:blobInfo :gcp.storage/BlobInfo] [:opts :gcp.storage/Storage.BlobWriteOption]]]
      [:client-info [:catn [:client :gcp.storage/client] [:blobInfo :gcp.storage/BlobInfo]]]
      [:client-url [:catn [:client :gcp.storage/client] [:signedURL :gcp.storage/signed-url]]]]
   3 [:catn
      [:client :gcp.storage/client]
      [:blobInfo :gcp.storage/BlobInfo]
      [:opts :gcp.storage/Storage.BlobWriteOption]]})

(dwim/defdwim ->BlobWriter
              {:facade    gcp.storage/writer
               :cmd       :gcp.storage/BlobWriter
               :returns   {:handle true :class 'com.google.cloud.WriteChannel}
               :arities   BlobWriter-arities
               :normalize (fn [{:keys [cmd client blobInfo signedURL opts]}]
                            (or (some-> cmd (assoc :op :gcp.storage/BlobWriter))
                                (cond-> {:op :gcp.storage/BlobWriter}
                                  (some? client)    (assoc :storage client)
                                  (some? blobInfo)  (assoc :blobInfo blobInfo)
                                  (some? signedURL) (assoc :signedURL signedURL)
                                  (some? opts)      (assoc :opts opts))))})

(defmethod g/-execute! :gcp.storage/BlobWriter [{:keys [storage blobInfo signedURL opts]}]
  (let [client (client storage)]
    (if (some? signedURL)
      (let [^URL url (if (instance? URL signedURL)
                       signedURL
                       (.toURL (URI/create signedURL)))]
        (.writer client url))
      (.writer client (BlobInfo/from-edn blobInfo) (S/BlobWriteOption-Array-from-edn opts)))))

#!----------------------------------------------------------------------------------------------------------------------
#! BlobCopy

(def ^:private BlobCopy-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.storage/BlobCopy]]]
      [:request [:catn [:request :gcp.storage/copy-request]]]]
   2 [:altn
      [:client-request [:catn [:client :gcp.storage/client] [:request :gcp.storage/copy-request]]]
      [:source-target [:catn [:source :gcp.storage/BlobId] [:target :gcp.storage/copy-target]]]]
   3 [:altn
      [:client-source-target [:catn [:client :gcp.storage/client] [:source :gcp.storage/BlobId] [:target :gcp.storage/copy-target]]]
      [:source-target-opts [:catn [:source :gcp.storage/BlobId] [:target :gcp.storage/copy-target] [:targetOptions :gcp.storage/Storage.BlobTargetOption]]]]
   4 [:altn
      [:client-source-target-opts [:catn [:client :gcp.storage/client] [:source :gcp.storage/BlobId] [:target :gcp.storage/copy-target] [:targetOptions :gcp.storage/Storage.BlobTargetOption]]]
      [:bucket-names [:catn [:sourceBucket :gcp.storage/bucket-name] [:sourceName :non-empty-string] [:targetBucket :gcp.storage/bucket-name] [:targetName :non-empty-string]]]]
   5 [:catn
      [:client :gcp.storage/client]
      [:sourceBucket :gcp.storage/bucket-name]
      [:sourceName :non-empty-string]
      [:targetBucket :gcp.storage/bucket-name]
      [:targetName :non-empty-string]]})

(dwim/defdwim ->BlobCopy
              {:facade    gcp.storage/copy-blob
               :cmd       :gcp.storage/BlobCopy
               :returns   {:handle true :class 'com.google.cloud.storage.CopyWriter}
               :arities   BlobCopy-arities
               :normalize (fn [{:keys [cmd client request source sourceBucket sourceName target targetBucket targetName targetOptions]}]
                            (or (some-> cmd (assoc :op :gcp.storage/BlobCopy))
                                (let [resolved-req (or request
                                                       (let [src (or source {:bucket sourceBucket :name sourceName})
                                                             dst (or target {:bucket targetBucket :name targetName})]
                                                         (cond-> {:source src
                                                                  :target dst}
                                                           (some? targetOptions) (assoc :targetOptions targetOptions))))]
                                  (cond-> {:op      :gcp.storage/BlobCopy
                                           :request resolved-req}
                                    (some? client) (assoc :storage client)))))})

(defmethod g/-execute! :gcp.storage/BlobCopy [{:keys [storage request]}]
  (let [client (client storage)
        ^Storage$CopyRequest req (if (instance? Storage$CopyRequest request)
                                   request
                                   (S/CopyRequest-from-edn request))]
    (.copy client req)))

#!----------------------------------------------------------------------------------------------------------------------
#! Batch

(def ^:private Batch-arities
  {0 [:catn]
   1 [:altn
      [:cmd [:catn [:cmd :gcp.storage/Batch]]]
      [:client [:catn [:client :gcp.storage/client]]]
      [:ops [:catn [:ops :gcp.storage/batch-ops]]]]
   2 [:catn
      [:client :gcp.storage/client]
      [:ops :gcp.storage/batch-ops]]})

(dwim/defdwim ->Batch
              {:facade    gcp.storage/batch
               :cmd       :gcp.storage/Batch
               :returns   {:schema :any, :doc "StorageBatch handle when :ops is empty, otherwise vector of EDN BlobInfo or boolean results."}
               :arities   Batch-arities
               :normalize (fn [{:keys [cmd client ops]}]
                            (or (some-> cmd (assoc :op :gcp.storage/Batch))
                                (cond-> {:op :gcp.storage/Batch}
                                  (some? client) (assoc :storage client)
                                  (some? ops)    (assoc :ops ops))))})

(defmethod g/-execute! :gcp.storage/Batch [{:keys [storage ops]}]
  (let [client (client storage)
        batch  (.batch client)]
    (if-not (seq ops)
      batch
      (let [results (mapv (fn [{:keys [op blobId blobInfo opts]}]
                            (case op
                              (:get :gcp.storage/BlobGet)
                              [:blob (.get batch (BlobId/from-edn blobId) (S/BlobGetOption-Array-from-edn opts))]

                              (:update :gcp.storage/BlobUpdate)
                              [:blob (.update batch (BlobInfo/from-edn blobInfo) (S/BlobTargetOption-Array-from-edn opts))]

                              (:delete :gcp.storage/BlobDelete)
                              [:bool (.delete batch (BlobId/from-edn blobId) (S/BlobSourceOption-Array-from-edn opts))]))
                          ops)]
        (.submit batch)
        (mapv (fn [[kind ^StorageBatchResult res]]
                (case kind
                  :blob (some-> (.get res) BlobInfo/to-edn)
                  :bool (boolean (.get res))))
              results)))))

#!----------------------------------------------------------------------------------------------------------------------
#! BlobReadSession

(def ^:private BlobReadSession-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.storage/BlobReadSession]]]
      [:blobId [:catn [:blobId :gcp.storage/BlobId]]]]
   2 [:altn
      [:bucket-name [:catn [:bucket :gcp.storage/bucket-name] [:name :non-empty-string]]]
      [:id-opts [:catn [:blobId :gcp.storage/BlobId] [:opts :gcp.storage/Storage.BlobSourceOption]]]
      [:client-id [:catn [:client :gcp.storage/client] [:blobId :gcp.storage/BlobId]]]]
   3 [:altn
      [:client-bucket-name [:catn [:client :gcp.storage/client] [:bucket :gcp.storage/bucket-name] [:name :non-empty-string]]]
      [:bucket-name-opts [:catn [:bucket :gcp.storage/bucket-name] [:name :non-empty-string] [:opts :gcp.storage/Storage.BlobSourceOption]]]
      [:client-id-opts [:catn [:client :gcp.storage/client] [:blobId :gcp.storage/BlobId] [:opts :gcp.storage/Storage.BlobSourceOption]]]]
   4 [:catn
      [:client :gcp.storage/client]
      [:bucket :gcp.storage/bucket-name]
      [:name :non-empty-string]
      [:opts :gcp.storage/Storage.BlobSourceOption]]})

(dwim/defdwim ->BlobReadSession
              {:facade    gcp.storage/blob-read-session
               :cmd       :gcp.storage/BlobReadSession
               :returns   {:handle true :class 'com.google.cloud.storage.BlobReadSession}
               :arities   BlobReadSession-arities
               :normalize (fn [{:keys [cmd client bucket name blobId opts]}]
                            (or (some-> cmd (assoc :op :gcp.storage/BlobReadSession))
                                (let [resolved-id (or blobId {:bucket bucket :name name})]
                                  (cond-> {:op     :gcp.storage/BlobReadSession
                                           :blobId resolved-id}
                                    (some? client) (assoc :storage client)
                                    (some? opts)   (assoc :opts opts)))))})

(defmethod g/-execute! :gcp.storage/BlobReadSession [{:keys [storage blobId opts]}]
  (let [client (client storage)
        id (BlobId/from-edn blobId)
        opts (S/BlobSourceOption-Array-from-edn opts)]
    (.blobReadSession client id opts)))

#!----------------------------------------------------------------------------------------------------------------------
#! BlobSignPostPolicyV4

(def ^:private BlobSignPostPolicyV4-arities
  {1 [:catn [:cmd :gcp.storage/BlobSignPostPolicyV4]]
   3 [:catn
      [:blobInfo :gcp.storage/BlobInfo]
      [:duration :int]
      [:unit :gcp.storage/time-unit]]
   4 [:altn
      [:client-info-dur-unit
       [:catn
        [:client :gcp.storage/client]
        [:blobInfo :gcp.storage/BlobInfo]
        [:duration :int]
        [:unit :gcp.storage/time-unit]]]
      [:info-dur-unit-fields
       [:catn
        [:blobInfo :gcp.storage/BlobInfo]
        [:duration :int]
        [:unit :gcp.storage/time-unit]
        [:fields :gcp.storage/PostPolicyV4.PostFieldsV4]]]
      [:info-dur-unit-conditions
       [:catn
        [:blobInfo :gcp.storage/BlobInfo]
        [:duration :int]
        [:unit :gcp.storage/time-unit]
        [:conditions :gcp.storage/PostPolicyV4.PostConditionsV4]]]
      [:info-dur-unit-opts
       [:catn
        [:blobInfo :gcp.storage/BlobInfo]
        [:duration :int]
        [:unit :gcp.storage/time-unit]
        [:opts :gcp.storage/Storage.PostPolicyV4Option]]]]
   5 [:altn
      [:client-info-dur-unit-fields
       [:catn
        [:client :gcp.storage/client]
        [:blobInfo :gcp.storage/BlobInfo]
        [:duration :int]
        [:unit :gcp.storage/time-unit]
        [:fields :gcp.storage/PostPolicyV4.PostFieldsV4]]]
      [:client-info-dur-unit-conditions
       [:catn
        [:client :gcp.storage/client]
        [:blobInfo :gcp.storage/BlobInfo]
        [:duration :int]
        [:unit :gcp.storage/time-unit]
        [:conditions :gcp.storage/PostPolicyV4.PostConditionsV4]]]
      [:client-info-dur-unit-opts
       [:catn
        [:client :gcp.storage/client]
        [:blobInfo :gcp.storage/BlobInfo]
        [:duration :int]
        [:unit :gcp.storage/time-unit]
        [:opts :gcp.storage/Storage.PostPolicyV4Option]]]
      [:info-dur-unit-fields-conditions
       [:catn
        [:blobInfo :gcp.storage/BlobInfo]
        [:duration :int]
        [:unit :gcp.storage/time-unit]
        [:fields :gcp.storage/PostPolicyV4.PostFieldsV4]
        [:conditions :gcp.storage/PostPolicyV4.PostConditionsV4]]]
      [:info-dur-unit-fields-opts
       [:catn
        [:blobInfo :gcp.storage/BlobInfo]
        [:duration :int]
        [:unit :gcp.storage/time-unit]
        [:fields :gcp.storage/PostPolicyV4.PostFieldsV4]
        [:opts :gcp.storage/Storage.PostPolicyV4Option]]]
      [:info-dur-unit-conditions-opts
       [:catn
        [:blobInfo :gcp.storage/BlobInfo]
        [:duration :int]
        [:unit :gcp.storage/time-unit]
        [:conditions :gcp.storage/PostPolicyV4.PostConditionsV4]
        [:opts :gcp.storage/Storage.PostPolicyV4Option]]]]
   6 [:altn
      [:client-info-dur-unit-fields-conditions
       [:catn
        [:client :gcp.storage/client]
        [:blobInfo :gcp.storage/BlobInfo]
        [:duration :int]
        [:unit :gcp.storage/time-unit]
        [:fields :gcp.storage/PostPolicyV4.PostFieldsV4]
        [:conditions :gcp.storage/PostPolicyV4.PostConditionsV4]]]
      [:client-info-dur-unit-fields-opts
       [:catn
        [:client :gcp.storage/client]
        [:blobInfo :gcp.storage/BlobInfo]
        [:duration :int]
        [:unit :gcp.storage/time-unit]
        [:fields :gcp.storage/PostPolicyV4.PostFieldsV4]
        [:opts :gcp.storage/Storage.PostPolicyV4Option]]]
      [:client-info-dur-unit-conditions-opts
       [:catn
        [:client :gcp.storage/client]
        [:blobInfo :gcp.storage/BlobInfo]
        [:duration :int]
        [:unit :gcp.storage/time-unit]
        [:conditions :gcp.storage/PostPolicyV4.PostConditionsV4]
        [:opts :gcp.storage/Storage.PostPolicyV4Option]]]
      [:info-dur-unit-fields-conditions-opts
       [:catn
        [:blobInfo :gcp.storage/BlobInfo]
        [:duration :int]
        [:unit :gcp.storage/time-unit]
        [:fields :gcp.storage/PostPolicyV4.PostFieldsV4]
        [:conditions :gcp.storage/PostPolicyV4.PostConditionsV4]
        [:opts :gcp.storage/Storage.PostPolicyV4Option]]]]
   7 [:catn
      [:client :gcp.storage/client]
      [:blobInfo :gcp.storage/BlobInfo]
      [:duration :int]
      [:unit :gcp.storage/time-unit]
      [:fields :gcp.storage/PostPolicyV4.PostFieldsV4]
      [:conditions :gcp.storage/PostPolicyV4.PostConditionsV4]
      [:opts :gcp.storage/Storage.PostPolicyV4Option]]})

(dwim/defdwim ->BlobSignPostPolicyV4
              {:facade    gcp.storage/sign-post-policy-v4
               :cmd       :gcp.storage/BlobSignPostPolicyV4
               :returns   {:schema :gcp.storage/PostPolicyV4}
               :arities   BlobSignPostPolicyV4-arities
               :normalize (fn [{:keys [cmd client blobInfo duration unit fields conditions opts]}]
                            (or (some-> cmd (assoc :op :gcp.storage/BlobSignPostPolicyV4))
                                (cond-> {:op       :gcp.storage/BlobSignPostPolicyV4
                                         :blobInfo blobInfo
                                         :duration duration
                                         :unit     unit}
                                  (some? client)     (assoc :storage client)
                                  (some? fields)     (assoc :fields fields)
                                  (some? conditions) (assoc :conditions conditions)
                                  (some? opts)       (assoc :opts opts))))})

(defmethod g/-execute! :gcp.storage/BlobSignPostPolicyV4
  [{:keys [storage blobInfo duration unit fields conditions opts]}]
  (let [^Storage client (client storage)
        info            (BlobInfo/from-edn blobInfo)
        dur             (long duration)
        ^TimeUnit u     unit
        opts-arr        (S/PostPolicyV4Option-Array-from-edn opts)]
    (PostPolicyV4/to-edn
      (cond
        (and (some? fields) (some? conditions))
        (.generateSignedPostPolicyV4 client info dur u
                                     (PostPolicyV4/PostFieldsV4-from-edn fields)
                                     (PostPolicyV4/PostConditionsV4-from-edn conditions)
                                     opts-arr)

        (some? fields)
        (.generateSignedPostPolicyV4 client info dur u
                                     (PostPolicyV4/PostFieldsV4-from-edn fields)
                                     opts-arr)

        (some? conditions)
        (.generateSignedPostPolicyV4 client info dur u
                                     (PostPolicyV4/PostConditionsV4-from-edn conditions)
                                     opts-arr)

        :else
        (.generateSignedPostPolicyV4 client info dur u opts-arr)))))

#!----------------------------------------------------------------------------------------------------------------------
#! BlobAppendableUpload

(def ^:private BlobAppendableUpload-arities
  {1 [:altn
      [:cmd [:catn [:cmd :gcp.storage/BlobAppendableUpload]]]
      [:blobInfo [:catn [:blobInfo :gcp.storage/BlobInfo]]]]
   2 [:altn
      [:client-info [:catn [:client :gcp.storage/client] [:blobInfo :gcp.storage/BlobInfo]]]
      [:info-cfg [:catn [:blobInfo :gcp.storage/BlobInfo] [:uploadConfig :gcp.storage/appendable-upload-config]]]]
   3 [:altn
      [:client-info-cfg [:catn [:client :gcp.storage/client] [:blobInfo :gcp.storage/BlobInfo] [:uploadConfig :gcp.storage/appendable-upload-config]]]
      [:info-cfg-opts [:catn [:blobInfo :gcp.storage/BlobInfo] [:uploadConfig :gcp.storage/appendable-upload-config] [:opts :gcp.storage/Storage.BlobWriteOption]]]]
   4 [:catn
      [:client :gcp.storage/client]
      [:blobInfo :gcp.storage/BlobInfo]
      [:uploadConfig :gcp.storage/appendable-upload-config]
      [:opts :gcp.storage/Storage.BlobWriteOption]]})

(dwim/defdwim ->BlobAppendableUpload
              {:facade    gcp.storage/blob-appendable-upload
               :cmd       :gcp.storage/BlobAppendableUpload
               :returns   {:handle true :class 'com.google.cloud.storage.BlobAppendableUpload}
               :arities   BlobAppendableUpload-arities
               :normalize (fn [{:keys [cmd client blobInfo uploadConfig opts]}]
                            (or (some-> cmd (assoc :op :gcp.storage/BlobAppendableUpload))
                                (cond-> {:op       :gcp.storage/BlobAppendableUpload
                                         :blobInfo blobInfo}
                                  (some? client)       (assoc :storage client)
                                  (some? uploadConfig) (assoc :uploadConfig uploadConfig)
                                  (some? opts)         (assoc :opts opts))))})

(defmethod g/-execute! :gcp.storage/BlobAppendableUpload [{:keys [storage blobInfo uploadConfig opts]}]
  (let [client (client storage)
        info   (BlobInfo/from-edn blobInfo)
        ^BlobAppendableUploadConfig cfg
        (cond
          (instance? BlobAppendableUploadConfig uploadConfig) uploadConfig
          (some? uploadConfig) (BAUC/from-edn uploadConfig)
          :else (BlobAppendableUploadConfig/of))
        opts-arr (S/BlobWriteOption-Array-from-edn opts)]
    (.blobAppendableUpload client info cfg opts-arr)))

#!----------------------------------------------------------------------------------------------------------------------

#_{:name "getServiceAccount"
   :returnType com.google.cloud.storage.ServiceAccount
   :parameters [{:name "projectId", :type java.lang.String}]}

#!----------------------------------------------------------------------------------------------------------------------

#_{:name "compose"
   :returnType com.google.cloud.storage.Blob
   :parameters [{:name "composeRequest", :type com.google.cloud.storage.Storage.ComposeRequest}]}

#!----------------------------------------------------------------------------------------------------------------------

#_{:name "copy"
   :returnType com.google.cloud.storage.CopyWriter
   :parameters [{:name "copyRequest", :type com.google.cloud.storage.Storage.CopyRequest}]}

#!----------------------------------------------------------------------------------------------------------------------

#_ #_
{:name "reader"
 :returnType com.google.cloud.ReadChannel
 :parameters [{:name "bucket", :type java.lang.String}
              {:name "blob", :type java.lang.String}
              {:name "options", :type [:array com.google.cloud.storage.Storage.BlobSourceOption], :varArgs? true}]}
{:name "reader"
 :returnType com.google.cloud.ReadChannel
 :parameters [{:name "blob", :type com.google.cloud.storage.BlobId}
              {:name "options", :type [:array com.google.cloud.storage.Storage.BlobSourceOption], :varArgs? true}]}
#!----------------------------------------------------------------------------------------------------------------------
#_ #_

{:name "writer"
 :returnType com.google.cloud.WriteChannel
 :parameters [{:name "blobInfo", :type com.google.cloud.storage.BlobInfo}
              {:name "options", :type [:array com.google.cloud.storage.Storage.BlobWriteOption], :varArgs? true}]}
{:name "writer", :returnType com.google.cloud.WriteChannel, :parameters [{:name "signedURL", :type java.net.URL}]}

#!----------------------------------------------------------------------------------------------------------------------

#_
{:name "blobAppendableUpload"
 :returnType com.google.cloud.storage.BlobAppendableUpload
 :parameters [{:name "blobInfo", :type com.google.cloud.storage.BlobInfo}
              {:name "uploadConfig", :type com.google.cloud.storage.BlobAppendableUploadConfig}
              {:name "options", :type [:array com.google.cloud.storage.Storage.BlobWriteOption], :varArgs? true}]}

#!----------------------------------------------------------------------------------------------------------------------

#_{:name "batch", :returnType com.google.cloud.storage.StorageBatch, :parameters []}
#!----------------------------------------------------------------------------------------------------------------------

#_{:name "blobReadSession"
   :returnType [com.google.api.core.ApiFuture com.google.cloud.storage.BlobReadSession]
   :parameters [{:name "id", :type com.google.cloud.storage.BlobId}
                {:name "options", :type [:array com.google.cloud.storage.Storage.BlobSourceOption]}]}

#!----------------------------------------------------------------------------------------------------------------------

#_
{:name "blobWriteSession"
 :returnType com.google.cloud.storage.BlobWriteSession
 :parameters [{:name "blobInfo", :type com.google.cloud.storage.BlobInfo}
              {:name "options", :type [:array com.google.cloud.storage.Storage.BlobWriteOption], :varArgs? true}]}

#!----------------------------------------------------------------------------------------------------------------------

(comment
  {:name "generateSignedPostPolicyV4"
   :returnType com.google.cloud.storage.PostPolicyV4
   :parameters [{:name "blobInfo", :type com.google.cloud.storage.BlobInfo}
                {:name "duration", :type long}
                {:name "unit", :type java.util.concurrent.TimeUnit}
                {:name "fields", :type com.google.cloud.storage.PostPolicyV4.PostFieldsV4}
                {:name "conditions", :type com.google.cloud.storage.PostPolicyV4.PostConditionsV4}
                {:name "options", :type [:array com.google.cloud.storage.Storage.PostPolicyV4Option], :varArgs? true}]}
  {:name "generateSignedPostPolicyV4"
   :returnType com.google.cloud.storage.PostPolicyV4
   :parameters [{:name "blobInfo", :type com.google.cloud.storage.BlobInfo}
                {:name "duration", :type long}
                {:name "unit", :type java.util.concurrent.TimeUnit}
                {:name "fields", :type com.google.cloud.storage.PostPolicyV4.PostFieldsV4}
                {:name "options", :type [:array com.google.cloud.storage.Storage.PostPolicyV4Option], :varArgs? true}]}
  {:name "generateSignedPostPolicyV4"
   :returnType com.google.cloud.storage.PostPolicyV4
   :parameters [{:name "blobInfo", :type com.google.cloud.storage.BlobInfo}
                {:name "duration", :type long}
                {:name "unit", :type java.util.concurrent.TimeUnit}
                {:name "conditions", :type com.google.cloud.storage.PostPolicyV4.PostConditionsV4}
                {:name "options", :type [:array com.google.cloud.storage.Storage.PostPolicyV4Option], :varArgs? true}]}
  {:name "generateSignedPostPolicyV4"
   :returnType com.google.cloud.storage.PostPolicyV4
   :parameters [{:name "blobInfo", :type com.google.cloud.storage.BlobInfo}
                {:name "duration", :type long}
                {:name "unit", :type java.util.concurrent.TimeUnit}
                {:name "options", :type [:array com.google.cloud.storage.Storage.PostPolicyV4Option], :varArgs? true}]})
