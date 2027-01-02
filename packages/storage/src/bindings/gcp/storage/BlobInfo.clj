;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.storage.BlobInfo
  {:doc
     "Information about an object in Google Cloud Storage. A `BlobInfo` object includes the\n`BlobId` instance and the set of properties, such as the blob's access control\nconfiguration, user provided metadata, the CRC32C checksum, etc. Instances of this class are used\nto create a new object in Google Cloud Storage or update the properties of an existing object. To\ndeal with existing Storage objects the API includes the `Blob` class which extends `BlobInfo` and declares methods to perform operations on the object. Neither `BlobInfo` nor\n`Blob` instances keep the object content, just the object properties.\n\nExample of usage `BlobInfo` to create an object in Google Cloud Storage:\n\n```\nBlobId blobId = BlobId.of(bucketName, blobName);\nBlobInfo blobInfo = BlobInfo.newBuilder(blobId).setContentType(\"text/plain\").build();\nBlob blob = storage.create(blobInfo, \"Hello, world\".getBytes(StandardCharsets.UTF_8));\n```"
   :file-git-sha "ea3067e8ff721dec38528af2a8da1c7d5ce32932"
   :fqcn "com.google.cloud.storage.BlobInfo"
   :gcp.dev/certification
     {:base-seed 1798842896887
      :manifest "0e0fcd0d-ebed-578c-ba0a-092ef600a6af"
      :passed-stages
        {:smoke 1798842896887 :standard 1798842896888 :stress 1798842896889}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:34:57.026459950Z"}
   :gcp/see
     ["https://cloud.google.com/storage/docs/concepts-techniques#concepts"]}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let mapv not= seq
                   simple-keyword? some->> some? when])
  (:require [gcp.global :as global]
            [gcp.storage.Acl :as Acl]
            [gcp.storage.BlobId :as BlobId])
  (:import [com.google.cloud.storage BlobInfo BlobInfo$Builder
            BlobInfo$CustomerEncryption BlobInfo$ObjectContexts
            BlobInfo$ObjectContexts$Builder BlobInfo$ObjectCustomContextPayload
            BlobInfo$ObjectCustomContextPayload$Builder BlobInfo$Retention
            BlobInfo$Retention$Builder BlobInfo$Retention$Mode StorageClass]))

(declare from-edn
         to-edn
         CustomerEncryption-from-edn
         CustomerEncryption-to-edn
         Retention$Mode-from-edn
         Retention$Mode-to-edn
         Retention-from-edn
         Retention-to-edn
         ObjectContexts-from-edn
         ObjectContexts-to-edn
         ObjectCustomContextPayload-from-edn
         ObjectCustomContextPayload-to-edn)

(defn ^BlobInfo$CustomerEncryption CustomerEncryption-from-edn
  [arg]
  (throw
    (Exception.
      "Class com.google.cloud.storage.BlobInfo.CustomerEncryption is read-only")))

(defn CustomerEncryption-to-edn
  [^BlobInfo$CustomerEncryption arg]
  (when arg
    (cond-> {}
      (some->> (.getEncryptionAlgorithm arg)
               (not= ""))
        (assoc :encryptionAlgorithm (.getEncryptionAlgorithm arg))
      (some->> (.getKeySha256 arg)
               (not= ""))
        (assoc :keySha256 (.getKeySha256 arg)))))

(def CustomerEncryption-schema
  [:map
   {:closed true,
    :doc
      "Objects of this class hold information on the customer-supplied encryption key, if the blob is\nencrypted using such a key.",
    :gcp/category :nested/read-only,
    :gcp/key :gcp.storage/BlobInfo.CustomerEncryption}
   [:encryptionAlgorithm
    {:read-only? true,
     :optional true,
     :doc "Returns the algorithm used to encrypt the blob."}
    [:string {:min 1, :gen/max 1}]]
   [:keySha256
    {:read-only? true,
     :optional true,
     :doc "Returns the SHA256 hash of the encryption key."}
    [:string {:min 1, :gen/max 1}]]])

(def Retention$Mode-schema
  [:enum
   {:closed true,
    :gcp/category :nested/string-enum,
    :gcp/key :gcp.storage/BlobInfo.Retention.Mode} "UNLOCKED" "LOCKED"])

(defn ^BlobInfo$Retention Retention-from-edn
  [arg]
  (let [builder (BlobInfo$Retention/newBuilder)]
    (when (some? (get arg :mode))
      (.setMode builder (BlobInfo$Retention$Mode/valueOf (get arg :mode))))
    (when (some? (get arg :retainUntilTime))
      (.setRetainUntilTime builder (get arg :retainUntilTime)))
    (.build builder)))

(defn Retention-to-edn
  [^BlobInfo$Retention arg]
  (when arg
    (cond-> {}
      (.getMode arg) (assoc :mode (.name (.getMode arg)))
      (.getRetainUntilTime arg) (assoc :retainUntilTime
                                  (.getRetainUntilTime arg)))))

(def Retention-schema
  [:map
   {:closed true,
    :doc
      "Defines a blob's Retention policy. Can only be used on objects in a retention-enabled bucket.",
    :gcp/category :nested/accessor-with-builder,
    :gcp/key :gcp.storage/BlobInfo.Retention}
   [:mode
    {:optional true,
     :doc "Returns the retention policy's Mode. Can be Locked or Unlocked."}
    [:enum {:closed true} "Unlocked" "Locked"]]
   [:retainUntilTime
    {:optional true,
     :doc
       "Returns what time this object will be retained until, if the mode is Locked."}
    :OffsetDateTime]])

(defn ^BlobInfo$ObjectContexts ObjectContexts-from-edn
  [arg]
  (let [builder (BlobInfo$ObjectContexts/newBuilder)]
    (when (seq (get arg :custom))
      (.setCustom builder
                  (global/stringify-keys (get arg :custom)
                                         ObjectCustomContextPayload-from-edn)))
    (.build builder)))

(defn ObjectContexts-to-edn
  [^BlobInfo$ObjectContexts arg]
  (when arg
    (cond-> {}
      (seq (.getCustom arg)) (assoc :custom
                               (global/keywordize-keys
                                 (.getCustom arg)
                                 ObjectCustomContextPayload-to-edn)))))

(def ObjectContexts-schema
  [:map
   {:closed true,
    :gcp/category :nested/accessor-with-builder,
    :gcp/key :gcp.storage/BlobInfo.ObjectContexts}
   [:custom
    {:optional true, :doc "Returns the map of user-defined object contexts."}
    [:map-of [:or simple-keyword? [:string {:min 1}]]
     :gcp.storage/BlobInfo.ObjectCustomContextPayload]]])

(defn
  ^BlobInfo$ObjectCustomContextPayload ObjectCustomContextPayload-from-edn
  [arg]
  (let [builder (BlobInfo$ObjectCustomContextPayload/newBuilder)]
    (when (some? (get arg :createTime))
      (.setCreateTime builder (get arg :createTime)))
    (when (some? (get arg :updateTime))
      (.setUpdateTime builder (get arg :updateTime)))
    (when (some? (get arg :value)) (.setValue builder (get arg :value)))
    (.build builder)))

(defn
  ObjectCustomContextPayload-to-edn
  [^BlobInfo$ObjectCustomContextPayload arg]
  (when arg
    (cond-> {}
      (.getCreateTime arg) (assoc :createTime (.getCreateTime arg))
      (.getUpdateTime arg) (assoc :updateTime (.getUpdateTime arg))
      (some->> (.getValue arg)
               (not= ""))
        (assoc :value (.getValue arg)))))

(def ObjectCustomContextPayload-schema
  [:map
   {:closed true,
    :doc "Represents the payload of a user-defined object context.",
    :gcp/category :nested/accessor-with-builder,
    :gcp/key :gcp.storage/BlobInfo.ObjectCustomContextPayload}
   [:createTime {:optional true} :OffsetDateTime]
   [:updateTime {:optional true} :OffsetDateTime]
   [:value {:optional true} [:string {:min 1, :gen/max 1}]]])

(defn ^BlobInfo from-edn
  [arg]
  (global/strict! :gcp.storage/BlobInfo arg :from-edn)
  (let [builder (BlobInfo/newBuilder (BlobId/from-edn (get arg :blobId)))]
    (when (seq (get arg :acl))
      (.setAcl builder (mapv Acl/from-edn (get arg :acl))))
    (when (some? (get arg :cacheControl))
      (.setCacheControl builder (get arg :cacheControl)))
    (when (some? (get arg :contentDisposition))
      (.setContentDisposition builder (get arg :contentDisposition)))
    (when (some? (get arg :contentEncoding))
      (.setContentEncoding builder (get arg :contentEncoding)))
    (when (some? (get arg :contentLanguage))
      (.setContentLanguage builder (get arg :contentLanguage)))
    (when (some? (get arg :contentType))
      (.setContentType builder (get arg :contentType)))
    (when (some? (get arg :contexts))
      (.setContexts builder (ObjectContexts-from-edn (get arg :contexts))))
    (when (some? (get arg :crc32c)) (.setCrc32c builder (get arg :crc32c)))
    (when (some? (get arg :crc32cFromHexString))
      (.setCrc32cFromHexString builder (get arg :crc32cFromHexString)))
    (when (some? (get arg :customTimeOffsetDateTime))
      (.setCustomTimeOffsetDateTime builder
                                    (get arg :customTimeOffsetDateTime)))
    (when (some? (get arg :eventBasedHold))
      (.setEventBasedHold builder (get arg :eventBasedHold)))
    (when (some? (get arg :md5)) (.setMd5 builder (get arg :md5)))
    (when (some? (get arg :md5FromHexString))
      (.setMd5FromHexString builder (get arg :md5FromHexString)))
    (when (seq (get arg :metadata))
      (.setMetadata builder (global/stringify-keys (get arg :metadata))))
    (when (some? (get arg :retention))
      (.setRetention builder (Retention-from-edn (get arg :retention))))
    (when (some? (get arg :storageClass))
      (.setStorageClass builder (StorageClass/valueOf (get arg :storageClass))))
    (when (some? (get arg :temporaryHold))
      (.setTemporaryHold builder (get arg :temporaryHold)))
    (when (some? (get arg :timeStorageClassUpdatedOffsetDateTime))
      (.setTimeStorageClassUpdatedOffsetDateTime
        builder
        (get arg :timeStorageClassUpdatedOffsetDateTime)))
    (.build builder)))

(defn to-edn
  [^BlobInfo arg]
  (when arg
    (let [res (cond-> {:blobId (BlobId/to-edn (.getBlobId arg))}
                (seq (.getAcl arg)) (assoc :acl (mapv Acl/to-edn (.getAcl arg)))
                (some->> (.getBucket arg)
                         (not= ""))
                  (assoc :bucket (.getBucket arg))
                (some->> (.getCacheControl arg)
                         (not= ""))
                  (assoc :cacheControl (.getCacheControl arg))
                (.getComponentCount arg) (assoc :componentCount
                                           (.getComponentCount arg))
                (some->> (.getContentDisposition arg)
                         (not= ""))
                  (assoc :contentDisposition (.getContentDisposition arg))
                (some->> (.getContentEncoding arg)
                         (not= ""))
                  (assoc :contentEncoding (.getContentEncoding arg))
                (some->> (.getContentLanguage arg)
                         (not= ""))
                  (assoc :contentLanguage (.getContentLanguage arg))
                (some->> (.getContentType arg)
                         (not= ""))
                  (assoc :contentType (.getContentType arg))
                (.getContexts arg) (assoc :contexts
                                     (ObjectContexts-to-edn (.getContexts arg)))
                (some->> (.getCrc32c arg)
                         (not= ""))
                  (assoc :crc32c (.getCrc32c arg))
                (.getCreateTimeOffsetDateTime arg)
                  (assoc :createTime (.getCreateTimeOffsetDateTime arg))
                (.getCustomTimeOffsetDateTime arg)
                  (assoc :customTime (.getCustomTimeOffsetDateTime arg))
                (.getCustomerEncryption arg) (assoc :customerEncryption
                                               (CustomerEncryption-to-edn
                                                 (.getCustomerEncryption arg)))
                (.getDeleteTimeOffsetDateTime arg)
                  (assoc :deleteTime (.getDeleteTimeOffsetDateTime arg))
                (.isDirectory arg) (assoc :directory (.isDirectory arg))
                (some->> (.getEtag arg)
                         (not= ""))
                  (assoc :etag (.getEtag arg))
                (.getEventBasedHold arg) (assoc :eventBasedHold
                                           (.getEventBasedHold arg))
                (some->> (.getGeneratedId arg)
                         (not= ""))
                  (assoc :generatedId (.getGeneratedId arg))
                (.getGeneration arg) (assoc :generation (.getGeneration arg))
                (.getHardDeleteTime arg) (assoc :hardDeleteTime
                                           (.getHardDeleteTime arg))
                (some->> (.getKmsKeyName arg)
                         (not= ""))
                  (assoc :kmsKeyName (.getKmsKeyName arg))
                (some->> (.getMd5 arg)
                         (not= ""))
                  (assoc :md5 (.getMd5 arg))
                (some->> (.getMediaLink arg)
                         (not= ""))
                  (assoc :mediaLink (.getMediaLink arg))
                (seq (.getMetadata arg))
                  (assoc :metadata (global/keywordize-keys (.getMetadata arg)))
                (.getMetageneration arg) (assoc :metageneration
                                           (.getMetageneration arg))
                (some->> (.getName arg)
                         (not= ""))
                  (assoc :name (.getName arg))
                (.getOwner arg) (assoc :owner
                                  (Acl/Entity-to-edn (.getOwner arg)))
                (.getRetention arg) (assoc :retention
                                      (Retention-to-edn (.getRetention arg)))
                (.getRetentionExpirationTimeOffsetDateTime arg)
                  (assoc :retentionExpirationTime
                    (.getRetentionExpirationTimeOffsetDateTime arg))
                (some->> (.getSelfLink arg)
                         (not= ""))
                  (assoc :selfLink (.getSelfLink arg))
                (.getSize arg) (assoc :size (.getSize arg))
                (.getSoftDeleteTime arg) (assoc :softDeleteTime
                                           (.getSoftDeleteTime arg))
                (.getStorageClass arg) (assoc :storageClass
                                         (.name (.getStorageClass arg)))
                (.getTemporaryHold arg) (assoc :temporaryHold
                                          (.getTemporaryHold arg))
                (.getTimeStorageClassUpdatedOffsetDateTime arg)
                  (assoc :timeStorageClassUpdated
                    (.getTimeStorageClassUpdatedOffsetDateTime arg))
                (.getUpdateTimeOffsetDateTime arg)
                  (assoc :updateTime (.getUpdateTimeOffsetDateTime arg)))]
      (global/strict! :gcp.storage/BlobInfo res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Information about an object in Google Cloud Storage. A `BlobInfo` object includes the\n`BlobId` instance and the set of properties, such as the blob's access control\nconfiguration, user provided metadata, the CRC32C checksum, etc. Instances of this class are used\nto create a new object in Google Cloud Storage or update the properties of an existing object. To\ndeal with existing Storage objects the API includes the `Blob` class which extends `BlobInfo` and declares methods to perform operations on the object. Neither `BlobInfo` nor\n`Blob` instances keep the object content, just the object properties.\n\nExample of usage `BlobInfo` to create an object in Google Cloud Storage:\n\n```\nBlobId blobId = BlobId.of(bucketName, blobName);\nBlobInfo blobInfo = BlobInfo.newBuilder(blobId).setContentType(\"text/plain\").build();\nBlob blob = storage.create(blobInfo, \"Hello, world\".getBytes(StandardCharsets.UTF_8));\n```",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.storage/BlobInfo,
    :gcp/see
      ["https://cloud.google.com/storage/docs/concepts-techniques#concepts"]}
   [:acl
    {:optional true,
     :doc "Returns the blob's access control configuration.",
     :gcp/see
       ["https://cloud.google.com/storage/docs/access-control#About-Access-Control-Lists"]}
    [:sequential {:min 1, :gen/max 2} :gcp.storage/Acl]]
   [:blobId {:doc "Returns the blob's identity."} :gcp.storage/BlobId]
   [:bucket
    {:optional true,
     :read-only? true,
     :doc "Returns the name of the containing bucket."}
    [:string {:min 1, :gen/max 1}]]
   [:cacheControl
    {:optional true,
     :doc "Returns the blob's data cache control.",
     :gcp/see ["https://tools.ietf.org/html/rfc7234#section-5.2"]}
    [:string {:min 1, :gen/max 1}]]
   [:componentCount
    {:optional true,
     :read-only? true,
     :doc
       "Returns the number of components that make up this blob. Components are accumulated through the\n`Storage#compose(Storage.ComposeRequest)` operation and are limited to a count of 1024,\ncounting 1 for each non-composite component blob and componentCount for each composite\ncomponent blob. This value is set only for composite blobs.",
     :gcp/see
       ["https://cloud.google.com/storage/docs/composite-objects#_Count"]} :i32]
   [:contentDisposition
    {:optional true,
     :doc "Returns the blob's data content disposition.",
     :gcp/see ["https://tools.ietf.org/html/rfc6266"]}
    [:string {:min 1, :gen/max 1}]]
   [:contentEncoding
    {:optional true,
     :doc "Returns the blob's data content encoding.",
     :gcp/see ["https://tools.ietf.org/html/rfc7231#section-3.1.2.2"]}
    [:string {:min 1, :gen/max 1}]]
   [:contentLanguage
    {:optional true,
     :doc "Returns the blob's data content language.",
     :gcp/see ["http://tools.ietf.org/html/bcp47"]}
    [:string {:min 1, :gen/max 1}]]
   [:contentType
    {:optional true,
     :doc "Returns the blob's data content type.",
     :gcp/see ["https://tools.ietf.org/html/rfc2616#section-14.17"]}
    [:string {:min 1, :gen/max 1}]]
   [:contexts {:optional true} [:ref :gcp.storage/BlobInfo.ObjectContexts]]
   [:crc32c
    {:optional true,
     :doc
       "Returns the CRC32C checksum of blob's data as described in RFC 4960, Appendix B; (http://tools.ietf.org/html/rfc4960#appendix-B) encoded in\nbase64 in big-endian order.",
     :gcp/see ["https://cloud.google.com/storage/docs/hashes-etags#_JSONAPI"]}
    [:string {:min 1, :gen/max 1}]]
   [:createTime
    {:optional true,
     :read-only? true,
     :doc "Returns the creation time of the blob."} :OffsetDateTime]
   [:customTime
    {:optional true,
     :read-only? true,
     :doc "Returns the custom time specified by the user for an object."}
    :OffsetDateTime]
   [:customerEncryption
    {:optional true,
     :read-only? true,
     :doc
       "Returns information on the customer-supplied encryption key, if the blob is encrypted using\nsuch a key."}
    [:ref :gcp.storage/BlobInfo.CustomerEncryption]]
   [:deleteTime
    {:optional true,
     :read-only? true,
     :doc "Returns the deletion time of the blob."} :OffsetDateTime]
   [:directory
    {:optional true,
     :read-only? true,
     :doc
       "Returns `true` if the current blob represents a directory. This can only happen if the\nblob is returned by `Storage#list(String, Storage.BlobListOption...)` when the `Storage.BlobListOption#currentDirectory()` option is used. When this is the case only `#getBlobId()` and `#getSize()` are set for the current blob: `BlobId#getName()`\nends with the '/' character, `BlobId#getGeneration()` returns `null` and `#getSize()` is `0`."}
    :boolean]
   [:etag
    {:optional true,
     :read-only? true,
     :doc "Returns HTTP 1.1 Entity tag for the blob.",
     :gcp/see ["http://tools.ietf.org/html/rfc2616#section-3.11"]}
    [:string {:min 1, :gen/max 1}]]
   [:eventBasedHold
    {:optional true,
     :doc
       "Returns a `Boolean` with either `true`, `null` and in certain cases `false`.\n\nCase 1: `true` the field `com.google.cloud.storage.Storage.BlobField#EVENT_BASED_HOLD` is selected in a `Storage#get(BlobId, Storage.BlobGetOption...)` and event-based hold for the blob is enabled.\n\nCase 2.1: `null` the field `com.google.cloud.storage.Storage.BlobField#EVENT_BASED_HOLD` is selected in a `Storage#get(BlobId, Storage.BlobGetOption...)`, but event-based hold for the blob is not\nenabled. This case can be considered implicitly `false`.\n\nCase 2.2: `null` the field `com.google.cloud.storage.Storage.BlobField#EVENT_BASED_HOLD` is not selected in a `Storage#get(BlobId, Storage.BlobGetOption...)`, and the state for this field is unknown.\n\nCase 3: `false` event-based hold is explicitly set to false using in a `Builder#setEventBasedHold(Boolean)` client side for a follow-up request e.g. `Storage#update(BlobInfo, Storage.BlobTargetOption...)` in which case the value of event-based\nhold will remain `false` for the given instance.",
     :setter-doc "Sets the blob's event-based hold."} :boolean]
   [:generatedId
    {:optional true,
     :read-only? true,
     :doc "Returns the service-generated for the blob."}
    [:string {:min 1, :gen/max 1}]]
   [:generation
    {:optional true,
     :read-only? true,
     :doc "Returns blob's data generation. Used for blob versioning."} :i64]
   [:hardDeleteTime
    {:optional true,
     :read-only? true,
     :doc
       "If this object has been soft-deleted, returns the time at which it will be permanently deleted."}
    :OffsetDateTime]
   [:kmsKeyName
    {:optional true,
     :read-only? true,
     :doc "Returns the Cloud KMS key used to encrypt the blob, if any."}
    [:string {:min 1, :gen/max 1}]]
   [:md5
    {:optional true,
     :doc "Returns the MD5 hash of blob's data encoded in base64.",
     :setter-doc
       "Sets the MD5 hash of blob's data. MD5 value must be encoded in base64.",
     :gcp/see ["https://cloud.google.com/storage/docs/hashes-etags#_JSONAPI"]}
    [:string {:min 1, :gen/max 1}]]
   [:mediaLink
    {:optional true,
     :read-only? true,
     :doc "Returns the blob's media download link."}
    [:string {:min 1, :gen/max 1}]]
   [:metadata
    {:optional true,
     :doc "Returns blob's user provided metadata.",
     :setter-doc "Sets the blob's user provided metadata."}
    [:map-of [:or simple-keyword? [:string {:min 1}]]
     [:string {:min 1, :gen/max 1}]]]
   [:metageneration
    {:optional true,
     :read-only? true,
     :doc
       "Returns blob's metageneration. Used for preconditions and for detecting changes in metadata. A\nmetageneration number is only meaningful in the context of a particular generation of a\nparticular blob."}
    :i64]
   [:name {:optional true, :read-only? true, :doc "Returns the blob's name."}
    [:string {:min 1, :gen/max 1}]]
   [:owner
    {:optional true,
     :read-only? true,
     :doc
       "Returns the blob's owner. This will always be the uploader of the blob."}
    :gcp.storage/Acl.Entity]
   [:retention {:optional true, :doc "Returns the object's Retention policy."}
    [:ref :gcp.storage/BlobInfo.Retention]]
   [:retentionExpirationTime
    {:optional true,
     :read-only? true,
     :doc
       "Returns the retention expiration time of the blob, if a retention period is defined. If\nretention period is not defined this value returns `null`"}
    :OffsetDateTime]
   [:selfLink
    {:optional true,
     :read-only? true,
     :doc "Returns the URI of this blob as a string."}
    [:string {:min 1, :gen/max 1}]]
   [:size
    {:optional true,
     :read-only? true,
     :doc "Returns the content length of the data in bytes.",
     :gcp/see ["https://tools.ietf.org/html/rfc2616#section-14.13"]} :i64]
   [:softDeleteTime
    {:optional true,
     :read-only? true,
     :doc
       "If this object has been soft-deleted, returns the time it was soft-deleted."}
    :OffsetDateTime]
   [:storageClass {:optional true, :doc "Sets the blob's storage class."}
    [:enum {:closed true} "STANDARD" "NEARLINE" "COLDLINE" "ARCHIVE"
     "STANDARD_ENTERPRISE" "LR_STANDARD_ENTERPRISE"
     "STANDARD_FLEXBACKUP_ENTERPRISE" "REGIONAL" "MULTI_REGIONAL"
     "DURABLE_REDUCED_AVAILABILITY"]]
   [:temporaryHold
    {:optional true,
     :doc
       "Returns a `Boolean` with either `true`, `null` and in certain cases `false`.\n\nCase 1: `true` the field `com.google.cloud.storage.Storage.BlobField#TEMPORARY_HOLD` is selected in a `Storage#get(BlobId, Storage.BlobGetOption...)` and temporary hold for the blob is enabled.\n\nCase 2.1: `null` the field `com.google.cloud.storage.Storage.BlobField#TEMPORARY_HOLD` is selected in a `Storage#get(BlobId, Storage.BlobGetOption...)`, but temporary hold for the blob is not enabled.\nThis case can be considered implicitly `false`.\n\nCase 2.2: `null` the field `com.google.cloud.storage.Storage.BlobField#TEMPORARY_HOLD` is not selected in a `Storage#get(BlobId, Storage.BlobGetOption...)`, and the state for this field is unknown.\n\nCase 3: `false` event-based hold is explicitly set to false using in a `Builder#setEventBasedHold(Boolean)` client side for a follow-up request e.g. `Storage#update(BlobInfo, Storage.BlobTargetOption...)` in which case the value of temporary\nhold will remain `false` for the given instance.",
     :setter-doc "Sets the blob's temporary hold."} :boolean]
   [:timeStorageClassUpdated
    {:optional true,
     :read-only? true,
     :doc
       "Returns the time that the object's storage class was last changed or the time of the object\ncreation."}
    :OffsetDateTime]
   [:updateTime
    {:optional true,
     :read-only? true,
     :doc "Returns the last modification time of the blob's metadata."}
    :OffsetDateTime]])

(global/include-registry!
  "gcp.storage.BlobInfo"
  {:gcp.storage/BlobInfo schema,
   :gcp.storage/BlobInfo.CustomerEncryption CustomerEncryption-schema,
   :gcp.storage/BlobInfo.ObjectContexts ObjectContexts-schema,
   :gcp.storage/BlobInfo.ObjectCustomContextPayload
     ObjectCustomContextPayload-schema,
   :gcp.storage/BlobInfo.Retention Retention-schema,
   :gcp.storage/BlobInfo.Retention.Mode Retention$Mode-schema})