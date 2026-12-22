;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.storage
  {:gcp.dev/facade-hash "327f2f31-bce7-59d4-a8d4-3bcb56bf9c42"}
  (:require
   [gcp.storage.core :as core]
   [gcp.global.discovery :as discovery]
   [gcp.global.manifest :as manifest]))

(def client core/client)

(defn discover
  "Unified discovery & validation entry point for gcp.storage."
  ([] (discovery/discover 'gcp.storage))
  ([action & args] (apply discovery/discover 'gcp.storage action args)))

(defn build-info
  "Returns build and SDK version metadata for gcp.storage."
  []
  (manifest/build-info 'gcp.storage))

#!----------------------------------------------------------------------------------------------------------------------
#! OPERATIONS

(defn batch
  "Invokes gcp.storage/batch.

Preferred:
  (gcp.storage/batch {})

Arities:
  0 args:
    (gcp.storage/batch)
  1 arg:
    (gcp.storage/batch <cmd>)
    (gcp.storage/batch <client>)
    (gcp.storage/batch <ops>)
  2 args:
    (gcp.storage/batch <client> <ops>)

Parameters:
  <client> :gcp.storage/client — A Storage client instance, StorageOptions map/instance, or nil for the default client.
  <cmd>    :gcp.storage/Batch — {:op {:= :gcp.storage/Batch} (opt), :ops :gcp.storage/batch-ops (opt), :storage :gcp.storage/client (opt)}
  <ops>    :gcp.storage/batch-ops

See Also:
  Validate:     (gcp.storage/discover :validate 'batch [...])
  Schemas:      (gcp.storage/discover :schema :gcp.storage/Batch {:depth 2})
                (gcp.storage/discover :schema :gcp.storage/batch-ops {:depth 2})
                (gcp.storage/discover :schema :gcp.storage/client {:depth 2})
                (gcp.global/get-schema :gcp.storage/Batch)
                (gcp.global/explain :gcp.storage/Batch <args>)
  Dev Knowledge API (if gcp/developer-knowledge is on classpath):
                (gcp.developer-knowledge/search-document-chunks
                  {:query \"batch\"
                   :filter \"uri = \\\"https://docs.cloud.google.com/storage/*\\\"\"})"
  [& args]
  (core/execute! (core/->Batch (vec args))))

(defn blob-appendable-upload
  "Invokes gcp.storage/blob-appendable-upload.

Arities:
  1 arg:
    (gcp.storage/blob-appendable-upload <cmd>)
    (gcp.storage/blob-appendable-upload <blobInfo>)
  2 args:
    (gcp.storage/blob-appendable-upload <client> <blobInfo>)
    (gcp.storage/blob-appendable-upload <blobInfo> <uploadConfig>)
  3 args:
    (gcp.storage/blob-appendable-upload <client> <blobInfo> <uploadConfig>)
    (gcp.storage/blob-appendable-upload <blobInfo> <uploadConfig> <opts>)
  4 args:
    (gcp.storage/blob-appendable-upload <client> <blobInfo> <uploadConfig> <opts>)

Parameters:
  <blobInfo>     :gcp.storage/BlobInfo — Information about an object in Google Cloud Storage.
  <client>       :gcp.storage/client — A Storage client instance, StorageOptions map/instance, or nil for the default client.
  <cmd>          :gcp.storage/BlobAppendableUpload — {:blobInfo :gcp.storage/BlobInfo (req), :op {:= :gcp.storage/BlobAppendableUpload} (opt), :opts :gcp.storage/Storage.BlobWriteOption (opt), :storage :gcp.storage/client (opt), :uploadConfig :gcp.storage/appendable-upload-config (opt)}
  <opts>         :gcp.storage/Storage.BlobWriteOption — Class for specifying blob write options.
                   :crc32cMatch            :boolean (opt) — Returns an option for blob's data CRC32C checksum match.
                   :detectContentType      :boolean (opt) — Returns an option for detecting content type.
                   :disableGzipContent     :boolean (opt) — Returns an option that signals automatic gzip compression should not be performed en route to the bucket.
                   :doesNotExist           :boolean (opt) — Returns an option that causes an operation to succeed only if the target blob does not exist.
                   :encryptionKey          \"not an instance of java.security.Key\" (opt) — Returns an option to set a customer-supplied AES256 key for server-side encryption of the blob.
                   :expectedObjectSize     :int (opt) — Set a precondition on the number of bytes that GCS should expect for a resumable upload.
                   :extraHeaders           {map-of simple-keyword? | :string :string} (opt) — A set of extra headers to be set for all requests performed within the scope of the operation this option is passed to (a get, read, resumable upload etc).
                   :generationMatch        :boolean (opt) — Returns an option for blob's data generation match.
                   :generationNotMatch     :boolean (opt) — Returns an option for blob's data generation mismatch.
                   :kmsKeyName             :string (opt) — Returns an option to set a customer-managed KMS key for server-side encryption of the blob.
                   :metagenerationMatch    :boolean (opt) — Returns an option for blob's metageneration match.
                   :metagenerationNotMatch :boolean (opt) — Returns an option for blob's metageneration mismatch.
                   :predefinedAcl          enum \"AUTHENTICATED_READ\" | \"ALL_AUTHENTICATED_USERS\" | \"PRIVATE\" | \"PROJECT_PRIVATE\" | \"PUBLIC_READ\" | \"PUBLIC_READ_WRITE\" | \"BUCKET_OWNER_READ\" | \"BUCKET_OWNER_FULL_CONTROL\" (opt) — Returns an option for specifying blob's predefined ACL configuration.
                   :userProject            :string (opt) — Returns an option for blob's billing user project.
  <uploadConfig> :gcp.storage/appendable-upload-config — A BlobAppendableUploadConfig instance or :gcp.storage/BlobAppendableUploadConfig map.

See Also:
  Validate:     (gcp.storage/discover :validate 'blob-appendable-upload [...])
  Schemas:      (gcp.storage/discover :schema :gcp.storage/BlobAppendableUpload {:depth 2})
                (gcp.storage/discover :schema :gcp.storage/BlobInfo {:depth 2})
                (gcp.storage/discover :schema :gcp.storage/Storage.BlobWriteOption {:depth 2})
                (gcp.storage/discover :schema :gcp.storage/appendable-upload-config {:depth 2})
                (gcp.storage/discover :schema :gcp.storage/client {:depth 2})
                (gcp.global/get-schema :gcp.storage/BlobAppendableUpload)
                (gcp.global/explain :gcp.storage/BlobAppendableUpload <args>)
  Dev Knowledge API (if gcp/developer-knowledge is on classpath):
                (gcp.developer-knowledge/search-document-chunks
                  {:query \"blob-appendable-upload\"
                   :filter \"uri = \\\"https://docs.cloud.google.com/storage/*\\\"\"})"
  [& args]
  (core/execute! (core/->BlobAppendableUpload (vec args))))

(defn blob-read-session
  "Invokes gcp.storage/blob-read-session.

Arities:
  1 arg:
    (gcp.storage/blob-read-session <cmd>)
    (gcp.storage/blob-read-session <blobId>)
  2 args:
    (gcp.storage/blob-read-session <bucket> <name>)
    (gcp.storage/blob-read-session <blobId> <opts>)
    (gcp.storage/blob-read-session <client> <blobId>)
  3 args:
    (gcp.storage/blob-read-session <client> <bucket> <name>)
    (gcp.storage/blob-read-session <bucket> <name> <opts>)
    (gcp.storage/blob-read-session <client> <blobId> <opts>)
  4 args:
    (gcp.storage/blob-read-session <client> <bucket> <name> <opts>)

Parameters:
  <blobId> :gcp.storage/BlobId — Google Storage Object identifier.
  <bucket> :gcp.storage/bucket-name — A Cloud Storage bucket name (non-empty string without '/').
  <client> :gcp.storage/client — A Storage client instance, StorageOptions map/instance, or nil for the default client.
  <cmd>    :gcp.storage/BlobReadSession — {:blobId :gcp.storage/BlobId (req), :op {:= :gcp.storage/BlobReadSession} (opt), :opts :gcp.storage/Storage.BlobSourceOption (opt), :storage :gcp.storage/client (opt)}
  <name>   :non-empty-string — Non-empty string.
  <opts>   :gcp.storage/Storage.BlobSourceOption — Class for specifying blob source options.
             :decryptionKey              \"not an instance of java.security.Key\" (opt) — Returns an option to set a customer-supplied AES256 key for server-side encryption of the blob.
             :extraHeaders               {map-of simple-keyword? | :string :string} (opt) — A set of extra headers to be set for all requests performed within the scope of the operation this option is passed to (a get, read, resumable upload etc).
             :generationMatch            :boolean (opt) — Returns an option for blob's data generation match.
             :generationNotMatch         :int (opt) — Returns an option for blob's data generation mismatch.
             :metagenerationMatch        :int (opt) — Returns an option for blob's metageneration match.
             :metagenerationNotMatch     :int (opt) — Returns an option for blob's metageneration mismatch.
             :shouldReturnRawInputStream :boolean (opt) — Returns an option for whether the request should return the raw input stream, instead of automatically decompressing the content.
             :userProject                :string (opt) — Returns an option for blob's billing user project.

See Also:
  Validate:     (gcp.storage/discover :validate 'blob-read-session [...])
  Schemas:      (gcp.storage/discover :schema :gcp.storage/BlobId {:depth 2})
                (gcp.storage/discover :schema :gcp.storage/BlobReadSession {:depth 2})
                (gcp.storage/discover :schema :gcp.storage/Storage.BlobSourceOption {:depth 2})
                (gcp.storage/discover :schema :gcp.storage/bucket-name {:depth 2})
                (gcp.storage/discover :schema :gcp.storage/client {:depth 2})
                (gcp.global/get-schema :gcp.storage/BlobReadSession)
                (gcp.global/explain :gcp.storage/BlobReadSession <args>)
  Dev Knowledge API (if gcp/developer-knowledge is on classpath):
                (gcp.developer-knowledge/search-document-chunks
                  {:query \"blob-read-session\"
                   :filter \"uri = \\\"https://docs.cloud.google.com/storage/*\\\"\"})"
  [& args]
  (core/execute! (core/->BlobReadSession (vec args))))

(defn blob-write-session
  "Invokes gcp.storage/blob-write-session.

Arities:
  1 arg:
    (gcp.storage/blob-write-session <cmd>)
    (gcp.storage/blob-write-session <blobInfo>)
  2 args:
    (gcp.storage/blob-write-session <blobInfo> <opts>)
    (gcp.storage/blob-write-session <client> <blobInfo>)
  3 args:
    (gcp.storage/blob-write-session <client> <blobInfo> <opts>)

Parameters:
  <blobInfo> :gcp.storage/BlobInfo — Information about an object in Google Cloud Storage.
  <client>   :gcp.storage/client — A Storage client instance, StorageOptions map/instance, or nil for the default client.
  <cmd>      :gcp.storage/BlobWriteSession — {:blobInfo :gcp.storage/BlobInfo (req), :op {:= :gcp.storage/BlobWriteSession} (opt), :opts :gcp.storage/Storage.BlobWriteOption (opt), :storage :gcp.storage/client (opt)}
  <opts>     :gcp.storage/Storage.BlobWriteOption — Class for specifying blob write options.
               :crc32cMatch            :boolean (opt) — Returns an option for blob's data CRC32C checksum match.
               :detectContentType      :boolean (opt) — Returns an option for detecting content type.
               :disableGzipContent     :boolean (opt) — Returns an option that signals automatic gzip compression should not be performed en route to the bucket.
               :doesNotExist           :boolean (opt) — Returns an option that causes an operation to succeed only if the target blob does not exist.
               :encryptionKey          \"not an instance of java.security.Key\" (opt) — Returns an option to set a customer-supplied AES256 key for server-side encryption of the blob.
               :expectedObjectSize     :int (opt) — Set a precondition on the number of bytes that GCS should expect for a resumable upload.
               :extraHeaders           {map-of simple-keyword? | :string :string} (opt) — A set of extra headers to be set for all requests performed within the scope of the operation this option is passed to (a get, read, resumable upload etc).
               :generationMatch        :boolean (opt) — Returns an option for blob's data generation match.
               :generationNotMatch     :boolean (opt) — Returns an option for blob's data generation mismatch.
               :kmsKeyName             :string (opt) — Returns an option to set a customer-managed KMS key for server-side encryption of the blob.
               :metagenerationMatch    :boolean (opt) — Returns an option for blob's metageneration match.
               :metagenerationNotMatch :boolean (opt) — Returns an option for blob's metageneration mismatch.
               :predefinedAcl          enum \"AUTHENTICATED_READ\" | \"ALL_AUTHENTICATED_USERS\" | \"PRIVATE\" | \"PROJECT_PRIVATE\" | \"PUBLIC_READ\" | \"PUBLIC_READ_WRITE\" | \"BUCKET_OWNER_READ\" | \"BUCKET_OWNER_FULL_CONTROL\" (opt) — Returns an option for specifying blob's predefined ACL configuration.
               :userProject            :string (opt) — Returns an option for blob's billing user project.

See Also:
  Validate:     (gcp.storage/discover :validate 'blob-write-session [...])
  Schemas:      (gcp.storage/discover :schema :gcp.storage/BlobInfo {:depth 2})
                (gcp.storage/discover :schema :gcp.storage/BlobWriteSession {:depth 2})
                (gcp.storage/discover :schema :gcp.storage/Storage.BlobWriteOption {:depth 2})
                (gcp.storage/discover :schema :gcp.storage/client {:depth 2})
                (gcp.global/get-schema :gcp.storage/BlobWriteSession)
                (gcp.global/explain :gcp.storage/BlobWriteSession <args>)
  Dev Knowledge API (if gcp/developer-knowledge is on classpath):
                (gcp.developer-knowledge/search-document-chunks
                  {:query \"blob-write-session\"
                   :filter \"uri = \\\"https://docs.cloud.google.com/storage/*\\\"\"})"
  [& args]
  (core/execute! (core/->BlobWriteSession (vec args))))

(defn compose-blobs
  "Invokes gcp.storage/compose-blobs.

Arities:
  1 arg:
    (gcp.storage/compose-blobs <cmd>)
    (gcp.storage/compose-blobs <request>)
  2 args:
    (gcp.storage/compose-blobs <client> <request>)
    (gcp.storage/compose-blobs <sourceBlobs> <target>)
  3 args:
    (gcp.storage/compose-blobs <client> <sourceBlobs> <target>)
    (gcp.storage/compose-blobs <sourceBlobs> <target> <targetOptions>)
    (gcp.storage/compose-blobs <bucket> <sourceBlobs> <targetName>)
  4 args:
    (gcp.storage/compose-blobs <client> <sourceBlobs> <target> <targetOptions>)
    (gcp.storage/compose-blobs <client> <bucket> <sourceBlobs> <targetName>)
    (gcp.storage/compose-blobs <bucket> <sourceBlobs> <targetName> <targetOptions>)
  5 args:
    (gcp.storage/compose-blobs <client> <bucket> <sourceBlobs> <targetName> <targetOptions>)

Parameters:
  <bucket>        :gcp.storage/bucket-name — A Cloud Storage bucket name (non-empty string without '/').
  <client>        :gcp.storage/client — A Storage client instance, StorageOptions map/instance, or nil for the default client.
  <cmd>           :gcp.storage/BlobCompose — {:op {:= :gcp.storage/BlobCompose} (opt), :request :gcp.storage/compose-request (req), :storage :gcp.storage/client (opt)}
  <request>       :gcp.storage/compose-request — A Storage$ComposeRequest instance or :gcp.storage/Storage.ComposeRequest map.
  <sourceBlobs>   [:gcp.storage/compose-source ...]
  <target>        :gcp.storage/BlobInfo — Information about an object in Google Cloud Storage.
  <targetName>    :non-empty-string — Non-empty string.
  <targetOptions> :gcp.storage/Storage.BlobTargetOption — Class for specifying blob target options.
                    :detectContentType         :boolean (opt) — Returns an option for detecting content type.
                    :disableGzipContent        :boolean (opt) — Returns an option for blob's data disabledGzipContent.
                    :doesNotExist              :boolean (opt) — Returns an option that causes an operation to succeed only if the target blob does not exist.
                    :encryptionKey             \"not an instance of java.security.Key\" (opt) — Returns an option to set a customer-supplied AES256 key for server-side encryption of the blob.
                    :extraHeaders              {map-of simple-keyword? | :string :string} (opt) — A set of extra headers to be set for all requests performed within the scope of the operation this option is passed to (a get, read, resumable upload etc).
                    :generationMatch           :boolean (opt) — Returns an option for blob's data generation match.
                    :generationNotMatch        :boolean (opt) — Returns an option for blob's data generation mismatch.
                    :kmsKeyName                :string (opt) — Returns an option to set a customer-managed key for server-side encryption of the blob.
                    :metagenerationMatch       :boolean (opt) — Returns an option for blob's metageneration match.
                    :metagenerationNotMatch    :boolean (opt) — Returns an option for blob's metageneration mismatch.
                    :overrideUnlockedRetention :boolean (opt) — Returns an option for overriding an Unlocked Retention policy.
                    :predefinedAcl             enum \"AUTHENTICATED_READ\" | \"ALL_AUTHENTICATED_USERS\" | \"PRIVATE\" | \"PROJECT_PRIVATE\" | \"PUBLIC_READ\" | \"PUBLIC_READ_WRITE\" | \"BUCKET_OWNER_READ\" | \"BUCKET_OWNER_FULL_CONTROL\" (opt) — Returns an option for specifying blob's predefined ACL configuration.
                    :userProject               :string (opt) — Returns an option for blob's billing user project.

See Also:
  Validate:     (gcp.storage/discover :validate 'compose-blobs [...])
  Schemas:      (gcp.storage/discover :schema :gcp.storage/BlobCompose {:depth 2})
                (gcp.storage/discover :schema :gcp.storage/BlobInfo {:depth 2})
                (gcp.storage/discover :schema :gcp.storage/Storage.BlobTargetOption {:depth 2})
                (gcp.storage/discover :schema :gcp.storage/bucket-name {:depth 2})
                (gcp.storage/discover :schema :gcp.storage/client {:depth 2})
                (gcp.storage/discover :schema :gcp.storage/compose-request {:depth 2})
                (gcp.global/get-schema :gcp.storage/BlobCompose)
                (gcp.global/explain :gcp.storage/BlobCompose <args>)
  Dev Knowledge API (if gcp/developer-knowledge is on classpath):
                (gcp.developer-knowledge/search-document-chunks
                  {:query \"compose-blobs\"
                   :filter \"uri = \\\"https://docs.cloud.google.com/storage/*\\\"\"})"
  [& args]
  (core/execute! (core/->BlobCompose (vec args))))

(defn copy-blob
  "Invokes gcp.storage/copy-blob.

Arities:
  1 arg:
    (gcp.storage/copy-blob <cmd>)
    (gcp.storage/copy-blob <request>)
  2 args:
    (gcp.storage/copy-blob <client> <request>)
    (gcp.storage/copy-blob <source> <target>)
  3 args:
    (gcp.storage/copy-blob <client> <source> <target>)
    (gcp.storage/copy-blob <source> <target> <targetOptions>)
  4 args:
    (gcp.storage/copy-blob <client> <source> <target> <targetOptions>)
    (gcp.storage/copy-blob <sourceBucket> <sourceName> <targetBucket> <targetName>)
  5 args:
    (gcp.storage/copy-blob <client> <sourceBucket> <sourceName> <targetBucket> <targetName>)

Parameters:
  <client>        :gcp.storage/client — A Storage client instance, StorageOptions map/instance, or nil for the default client.
  <cmd>           :gcp.storage/BlobCopy — {:op {:= :gcp.storage/BlobCopy} (opt), :request :gcp.storage/copy-request (req), :storage :gcp.storage/client (opt)}
  <request>       :gcp.storage/copy-request — A Storage$CopyRequest instance or :gcp.storage/Storage.CopyRequest map.
  <source>        :gcp.storage/BlobId — Google Storage Object identifier.
  <sourceBucket>  :gcp.storage/bucket-name — A Cloud Storage bucket name (non-empty string without '/').
  <sourceName>    :non-empty-string — Non-empty string.
  <target>        :gcp.storage/copy-target — Copy target as a BlobInfo map (overrides metadata) or BlobId (inherits metadata).
  <targetBucket>  :gcp.storage/bucket-name — A Cloud Storage bucket name (non-empty string without '/').
  <targetName>    :non-empty-string — Non-empty string.
  <targetOptions> :gcp.storage/Storage.BlobTargetOption — Class for specifying blob target options.
                    :detectContentType         :boolean (opt) — Returns an option for detecting content type.
                    :disableGzipContent        :boolean (opt) — Returns an option for blob's data disabledGzipContent.
                    :doesNotExist              :boolean (opt) — Returns an option that causes an operation to succeed only if the target blob does not exist.
                    :encryptionKey             \"not an instance of java.security.Key\" (opt) — Returns an option to set a customer-supplied AES256 key for server-side encryption of the blob.
                    :extraHeaders              {map-of simple-keyword? | :string :string} (opt) — A set of extra headers to be set for all requests performed within the scope of the operation this option is passed to (a get, read, resumable upload etc).
                    :generationMatch           :boolean (opt) — Returns an option for blob's data generation match.
                    :generationNotMatch        :boolean (opt) — Returns an option for blob's data generation mismatch.
                    :kmsKeyName                :string (opt) — Returns an option to set a customer-managed key for server-side encryption of the blob.
                    :metagenerationMatch       :boolean (opt) — Returns an option for blob's metageneration match.
                    :metagenerationNotMatch    :boolean (opt) — Returns an option for blob's metageneration mismatch.
                    :overrideUnlockedRetention :boolean (opt) — Returns an option for overriding an Unlocked Retention policy.
                    :predefinedAcl             enum \"AUTHENTICATED_READ\" | \"ALL_AUTHENTICATED_USERS\" | \"PRIVATE\" | \"PROJECT_PRIVATE\" | \"PUBLIC_READ\" | \"PUBLIC_READ_WRITE\" | \"BUCKET_OWNER_READ\" | \"BUCKET_OWNER_FULL_CONTROL\" (opt) — Returns an option for specifying blob's predefined ACL configuration.
                    :userProject               :string (opt) — Returns an option for blob's billing user project.

See Also:
  Validate:     (gcp.storage/discover :validate 'copy-blob [...])
  Schemas:      (gcp.storage/discover :schema :gcp.storage/BlobCopy {:depth 2})
                (gcp.storage/discover :schema :gcp.storage/BlobId {:depth 2})
                (gcp.storage/discover :schema :gcp.storage/Storage.BlobTargetOption {:depth 2})
                (gcp.storage/discover :schema :gcp.storage/bucket-name {:depth 2})
                (gcp.storage/discover :schema :gcp.storage/client {:depth 2})
                (gcp.storage/discover :schema :gcp.storage/copy-request {:depth 2})
                (gcp.storage/discover :schema :gcp.storage/copy-target {:depth 2})
                (gcp.global/get-schema :gcp.storage/BlobCopy)
                (gcp.global/explain :gcp.storage/BlobCopy <args>)
  Dev Knowledge API (if gcp/developer-knowledge is on classpath):
                (gcp.developer-knowledge/search-document-chunks
                  {:query \"copy-blob\"
                   :filter \"uri = \\\"https://docs.cloud.google.com/storage/*\\\"\"})"
  [& args]
  (core/execute! (core/->BlobCopy (vec args))))

(defn create-acl
  "Invokes gcp.storage/create-acl.

Arities:
  1 arg:
    (gcp.storage/create-acl <cmd>)
  2 args:
    (gcp.storage/create-acl <blobId> <acl>)
    (gcp.storage/create-acl <bucket> <acl>)
  3 args:
    (gcp.storage/create-acl <client> <blobId> <acl>)
    (gcp.storage/create-acl <client> <bucket> <acl>)
    (gcp.storage/create-acl <bucket> <acl> <opts>)
  4 args:
    (gcp.storage/create-acl <client> <bucket> <acl> <opts>)

Parameters:
  <acl>    :gcp.storage/Acl — Access Control List for buckets or blobs.
  <blobId> :gcp.storage/BlobId — Google Storage Object identifier.
  <bucket> :gcp.storage/bucket-name — A Cloud Storage bucket name (non-empty string without '/').
  <client> :gcp.storage/client — A Storage client instance, StorageOptions map/instance, or nil for the default client.
  <cmd>    :gcp.storage/AclCreate
  <opts>   :gcp.storage/Storage.BucketSourceOption — Class for specifying bucket source options.
             :extraHeaders           {map-of simple-keyword? | :string :string} (opt) — A set of extra headers to be set for all requests performed within the scope of the operation this option is passed to (a get, read, resumable upload etc).
             :metagenerationMatch    :int (opt) — Returns an option for bucket's metageneration match.
             :metagenerationNotMatch :int (opt) — Returns an option for bucket's metageneration mismatch.
             :requestedPolicyVersion :int (opt)
             :userProject            :string (opt) — Returns an option for bucket's billing user project.

See Also:
  Validate:     (gcp.storage/discover :validate 'create-acl [...])
  Schemas:      (gcp.storage/discover :schema :gcp.storage/Acl {:depth 2})
                (gcp.storage/discover :schema :gcp.storage/AclCreate {:depth 2})
                (gcp.storage/discover :schema :gcp.storage/BlobId {:depth 2})
                (gcp.storage/discover :schema :gcp.storage/Storage.BucketSourceOption {:depth 2})
                (gcp.storage/discover :schema :gcp.storage/bucket-name {:depth 2})
                (gcp.storage/discover :schema :gcp.storage/client {:depth 2})
                (gcp.global/get-schema :gcp.storage/AclCreate)
                (gcp.global/explain :gcp.storage/AclCreate <args>)
  Dev Knowledge API (if gcp/developer-knowledge is on classpath):
                (gcp.developer-knowledge/search-document-chunks
                  {:query \"create-acl\"
                   :filter \"uri = \\\"https://docs.cloud.google.com/storage/*\\\"\"})"
  [& args]
  (core/execute! (core/->AclCreate (vec args))))

(defn create-blob
  "Invokes gcp.storage/create-blob.

Arities:
  1 arg:
    (gcp.storage/create-blob <cmd>)
    (gcp.storage/create-blob <blobInfo>)
  2 args:
    (gcp.storage/create-blob <blobInfo> <content>)
    (gcp.storage/create-blob <blobInfo> <opts>)
    (gcp.storage/create-blob <client> <blobInfo>)
  3 args:
    (gcp.storage/create-blob <client> <blobInfo> <content>)
    (gcp.storage/create-blob <client> <blobInfo> <opts>)
    (gcp.storage/create-blob <blobInfo> <content> <opts>)
    (gcp.storage/create-blob <blobInfo> <content:blob-stream-source> <bufferSize>)
  4 args:
    (gcp.storage/create-blob <client> <blobInfo> <content> <opts>)
    (gcp.storage/create-blob <blobInfo> <content:alt> <offset> <length>)
    (gcp.storage/create-blob <client> <blobInfo> <content:blob-stream-source> <bufferSize>)
    (gcp.storage/create-blob <blobInfo> <content:blob-stream-source> <bufferSize> <opts:Storage.BlobWriteOption>)
  5 args:
    (gcp.storage/create-blob <client> <blobInfo> <content:alt> <offset> <length>)
    (gcp.storage/create-blob <blobInfo> <content:alt> <offset> <length> <opts:Storage.BlobTargetOption>)
    (gcp.storage/create-blob <client> <blobInfo> <content:blob-stream-source> <bufferSize> <opts:Storage.BlobWriteOption>)
  6 args:
    (gcp.storage/create-blob <client> <blobInfo> <content:alt> <offset> <length> <opts:Storage.BlobTargetOption>)

Parameters:
  <blobInfo>   :gcp.storage/BlobInfo — Information about an object in Google Cloud Storage.
  <bufferSize> :int
  <client>     :gcp.storage/client — A Storage client instance, StorageOptions map/instance, or nil for the default client.
  <cmd>        :gcp.storage/BlobCreate — {:blobInfo :gcp.storage/BlobInfo (req), :bufferSize :int (opt), :content :gcp.storage/blob-content (opt), :length :int (opt), :offset :int (opt), :op {:= :gcp.storage/BlobCreate} (opt), :opts :gcp.storage/blob-create-opts (opt), :storage :gcp.storage/client (opt)}
  <content>    :gcp.storage/blob-content — Blob content as a byte array, java.io.InputStream, or java.nio.file.Path.
               (in branches marked <content:blob-stream-source>: :gcp.storage/blob-stream-source — Streamable blob source as a java.io.InputStream or java.nio.file.Path.)
               (in branches marked <content:alt>: bytes?)
  <length>     :int
  <offset>     :int
  <opts>       :gcp.storage/blob-create-opts — Options for creating a blob (BlobTargetOption for byte arrays/empty blobs, or BlobWriteOption for streams/paths).
               (in branches marked <opts:Storage.BlobWriteOption>: :gcp.storage/Storage.BlobWriteOption — Class for specifying blob write options.)
               (in branches marked <opts:Storage.BlobTargetOption>: :gcp.storage/Storage.BlobTargetOption — Class for specifying blob target options.)

See Also:
  Validate:     (gcp.storage/discover :validate 'create-blob [...])
  Schemas:      (gcp.storage/discover :schema :gcp.storage/BlobCreate {:depth 2})
                (gcp.storage/discover :schema :gcp.storage/BlobInfo {:depth 2})
                (gcp.storage/discover :schema :gcp.storage/Storage.BlobTargetOption {:depth 2})
                (gcp.storage/discover :schema :gcp.storage/Storage.BlobWriteOption {:depth 2})
                (gcp.storage/discover :schema :gcp.storage/blob-content {:depth 2})
                (gcp.storage/discover :schema :gcp.storage/blob-create-opts {:depth 2})
                (gcp.storage/discover :schema :gcp.storage/blob-stream-source {:depth 2})
                (gcp.storage/discover :schema :gcp.storage/client {:depth 2})
                (gcp.global/get-schema :gcp.storage/BlobCreate)
                (gcp.global/explain :gcp.storage/BlobCreate <args>)
  Dev Knowledge API (if gcp/developer-knowledge is on classpath):
                (gcp.developer-knowledge/search-document-chunks
                  {:query \"create-blob\"
                   :filter \"uri = \\\"https://docs.cloud.google.com/storage/*\\\"\"})"
  [& args]
  (core/execute! (core/->BlobCreate (vec args))))

(defn create-bucket
  "Invokes gcp.storage/create-bucket.

Preferred:
  (gcp.storage/create-bucket {:bucketInfo {:name \"example\"}})

Arities:
  1 arg:
    (gcp.storage/create-bucket <cmd>)
    (gcp.storage/create-bucket <bucketInfo>)
  2 args:
    (gcp.storage/create-bucket <bucketInfo> <opts>)
    (gcp.storage/create-bucket <client> <bucketInfo>)
  3 args:
    (gcp.storage/create-bucket <client> <bucketInfo> <opts>)

Parameters:
  <bucketInfo> :gcp.storage/BucketInfo — Google Storage bucket metadata; Terminology
  <client>     :gcp.storage/client — A Storage client instance, StorageOptions map/instance, or nil for the default client.
  <cmd>        :gcp.storage/BucketCreate — {:bucketInfo :gcp.storage/BucketInfo (req), :op {:= :gcp.storage/BucketCreate} (opt), :opts :gcp.storage/Storage.BucketTargetOption (opt), :storage :gcp.storage/client (opt)}
  <opts>       :gcp.storage/Storage.BucketTargetOption — Class for specifying bucket target options.
                 :enableObjectRetention      :boolean (opt) — Returns an option for enabling Object Retention on this bucket.
                 :extraHeaders               {map-of simple-keyword? | :string :string} (opt) — A set of extra headers to be set for all requests performed within the scope of the operation this option is passed to (a get, read, resumable upload etc).
                 :metagenerationMatch        :boolean (opt) — Returns an option for bucket's metageneration match.
                 :metagenerationNotMatch     :boolean (opt) — Returns an option for bucket's metageneration mismatch.
                 :predefinedAcl              enum \"AUTHENTICATED_READ\" | \"ALL_AUTHENTICATED_USERS\" | \"PRIVATE\" | \"PROJECT_PRIVATE\" | \"PUBLIC_READ\" | \"PUBLIC_READ_WRITE\" | \"BUCKET_OWNER_READ\" | \"BUCKET_OWNER_FULL_CONTROL\" (opt) — Returns an option for specifying bucket's predefined ACL configuration.
                 :predefinedDefaultObjectAcl enum \"AUTHENTICATED_READ\" | \"ALL_AUTHENTICATED_USERS\" | \"PRIVATE\" | \"PROJECT_PRIVATE\" | \"PUBLIC_READ\" | \"PUBLIC_READ_WRITE\" | \"BUCKET_OWNER_READ\" | \"BUCKET_OWNER_FULL_CONTROL\" (opt) — Returns an option for specifying bucket's default ACL configuration for blobs.
                 :projection                 :string (opt) — Returns an option to define the projection in the API request.
                 :userProject                :string (opt) — Returns an option to define the billing user project.

See Also:
  Validate:     (gcp.storage/discover :validate 'create-bucket [...])
  Schemas:      (gcp.storage/discover :schema :gcp.storage/BucketCreate {:depth 2})
                (gcp.storage/discover :schema :gcp.storage/BucketInfo {:depth 2})
                (gcp.storage/discover :schema :gcp.storage/Storage.BucketTargetOption {:depth 2})
                (gcp.storage/discover :schema :gcp.storage/client {:depth 2})
                (gcp.global/get-schema :gcp.storage/BucketCreate)
                (gcp.global/explain :gcp.storage/BucketCreate <args>)
  Dev Knowledge API (if gcp/developer-knowledge is on classpath):
                (gcp.developer-knowledge/search-document-chunks
                  {:query \"create-bucket\"
                   :filter \"uri = \\\"https://docs.cloud.google.com/storage/*\\\"\"})"
  [& args]
  (core/execute! (core/->BucketCreate (vec args))))

(defn create-default-acl
  "Invokes gcp.storage/create-default-acl.

Arities:
  1 arg:
    (gcp.storage/create-default-acl <cmd>)
  2 args:
    (gcp.storage/create-default-acl <bucket> <acl>)
  3 args:
    (gcp.storage/create-default-acl <client> <bucket> <acl>)

Parameters:
  <acl>    :gcp.storage/Acl — Access Control List for buckets or blobs.
  <bucket> :gcp.storage/bucket-name — A Cloud Storage bucket name (non-empty string without '/').
  <client> :gcp.storage/client — A Storage client instance, StorageOptions map/instance, or nil for the default client.
  <cmd>    :gcp.storage/DefaultAclCreate — {:acl :gcp.storage/Acl (req), :bucket :gcp.storage/bucket-name (req), :op {:= :gcp.storage/DefaultAclCreate} (opt), :storage :gcp.storage/client (opt)}

See Also:
  Validate:     (gcp.storage/discover :validate 'create-default-acl [...])
  Schemas:      (gcp.storage/discover :schema :gcp.storage/Acl {:depth 2})
                (gcp.storage/discover :schema :gcp.storage/DefaultAclCreate {:depth 2})
                (gcp.storage/discover :schema :gcp.storage/bucket-name {:depth 2})
                (gcp.storage/discover :schema :gcp.storage/client {:depth 2})
                (gcp.global/get-schema :gcp.storage/DefaultAclCreate)
                (gcp.global/explain :gcp.storage/DefaultAclCreate <args>)
  Dev Knowledge API (if gcp/developer-knowledge is on classpath):
                (gcp.developer-knowledge/search-document-chunks
                  {:query \"create-default-acl\"
                   :filter \"uri = \\\"https://docs.cloud.google.com/storage/*\\\"\"})"
  [& args]
  (core/execute! (core/->DefaultAclCreate (vec args))))

(defn create-hmac-key
  "Invokes gcp.storage/create-hmac-key.

Preferred:
  (gcp.storage/create-hmac-key {:serviceAccount \"example\"})

Arities:
  1 arg:
    (gcp.storage/create-hmac-key <cmd>)
    (gcp.storage/create-hmac-key <serviceAccount>)
  2 args:
    (gcp.storage/create-hmac-key <serviceAccount> <opts>)
    (gcp.storage/create-hmac-key <client> <serviceAccount>)
  3 args:
    (gcp.storage/create-hmac-key <client> <serviceAccount> <opts>)

Parameters:
  <client>         :gcp.storage/client — A Storage client instance, StorageOptions map/instance, or nil for the default client.
  <cmd>            :gcp.storage/HmacKeyCreate — {:op {:= :gcp.storage/HmacKeyCreate} (opt), :opts :gcp.storage/Storage.CreateHmacKeyOption (opt), :serviceAccount :gcp.storage/ServiceAccount (req), :storage :gcp.storage/client (opt)}
  <opts>           :gcp.storage/Storage.CreateHmacKeyOption — Class for specifying createHmacKey options
                     :extraHeaders {map-of simple-keyword? | :string :string} (opt) — A set of extra headers to be set for all requests performed within the scope of the operation this option is passed to (a get, read, resumable upload etc).
                     :projectId    :string (opt) — Returns an option to specify the Project ID for this request.
                     :userProject  :string (opt) — Returns an option to specify the project to be billed for this request.
  <serviceAccount> :gcp.storage/ServiceAccount — A service account, with its specified scopes, authorized for this instance.

See Also:
  Validate:     (gcp.storage/discover :validate 'create-hmac-key [...])
  Schemas:      (gcp.storage/discover :schema :gcp.storage/HmacKeyCreate {:depth 2})
                (gcp.storage/discover :schema :gcp.storage/ServiceAccount {:depth 2})
                (gcp.storage/discover :schema :gcp.storage/Storage.CreateHmacKeyOption {:depth 2})
                (gcp.storage/discover :schema :gcp.storage/client {:depth 2})
                (gcp.global/get-schema :gcp.storage/HmacKeyCreate)
                (gcp.global/explain :gcp.storage/HmacKeyCreate <args>)
  Dev Knowledge API (if gcp/developer-knowledge is on classpath):
                (gcp.developer-knowledge/search-document-chunks
                  {:query \"create-hmac-key\"
                   :filter \"uri = \\\"https://docs.cloud.google.com/storage/*\\\"\"})"
  [& args]
  (core/execute! (core/->HmacKeyCreate (vec args))))

(defn create-notification
  "Invokes gcp.storage/create-notification.

Arities:
  1 arg:
    (gcp.storage/create-notification <cmd>)
  2 args:
    (gcp.storage/create-notification <bucket> <notificationInfo>)
  3 args:
    (gcp.storage/create-notification <client> <bucket> <notificationInfo>)

Parameters:
  <bucket>           :gcp.storage/bucket-name — A Cloud Storage bucket name (non-empty string without '/').
  <client>           :gcp.storage/client — A Storage client instance, StorageOptions map/instance, or nil for the default client.
  <cmd>              :gcp.storage/NotificationCreate — {:bucket :gcp.storage/bucket-name (req), :notificationInfo :gcp.storage/NotificationInfo (req), :op {:= :gcp.storage/NotificationCreate} (opt), :storage :gcp.storage/client (opt)}
  <notificationInfo> :gcp.storage/NotificationInfo — The class representing Pub/Sub Notification metadata for the Storage.

See Also:
  Validate:     (gcp.storage/discover :validate 'create-notification [...])
  Schemas:      (gcp.storage/discover :schema :gcp.storage/NotificationCreate {:depth 2})
                (gcp.storage/discover :schema :gcp.storage/NotificationInfo {:depth 2})
                (gcp.storage/discover :schema :gcp.storage/bucket-name {:depth 2})
                (gcp.storage/discover :schema :gcp.storage/client {:depth 2})
                (gcp.global/get-schema :gcp.storage/NotificationCreate)
                (gcp.global/explain :gcp.storage/NotificationCreate <args>)
  Dev Knowledge API (if gcp/developer-knowledge is on classpath):
                (gcp.developer-knowledge/search-document-chunks
                  {:query \"create-notification\"
                   :filter \"uri = \\\"https://docs.cloud.google.com/storage/*\\\"\"})"
  [& args]
  (core/execute! (core/->NotificationCreate (vec args))))

(defn delete-acl
  "Invokes gcp.storage/delete-acl.

Arities:
  1 arg:
    (gcp.storage/delete-acl <cmd>)
  2 args:
    (gcp.storage/delete-acl <blobId> <entity>)
    (gcp.storage/delete-acl <bucket> <entity>)
  3 args:
    (gcp.storage/delete-acl <client> <blobId> <entity>)
    (gcp.storage/delete-acl <client> <bucket> <entity>)
    (gcp.storage/delete-acl <bucket> <entity> <opts>)
  4 args:
    (gcp.storage/delete-acl <client> <bucket> <entity> <opts>)

Parameters:
  <blobId> :gcp.storage/BlobId — Google Storage Object identifier.
  <bucket> :gcp.storage/bucket-name — A Cloud Storage bucket name (non-empty string without '/').
  <client> :gcp.storage/client — A Storage client instance, StorageOptions map/instance, or nil for the default client.
  <cmd>    :gcp.storage/AclDelete
  <entity> :gcp.storage/Acl.Entity — Base class for Access Control List entities.
  <opts>   :gcp.storage/Storage.BucketSourceOption — Class for specifying bucket source options.
             :extraHeaders           {map-of simple-keyword? | :string :string} (opt) — A set of extra headers to be set for all requests performed within the scope of the operation this option is passed to (a get, read, resumable upload etc).
             :metagenerationMatch    :int (opt) — Returns an option for bucket's metageneration match.
             :metagenerationNotMatch :int (opt) — Returns an option for bucket's metageneration mismatch.
             :requestedPolicyVersion :int (opt)
             :userProject            :string (opt) — Returns an option for bucket's billing user project.

See Also:
  Validate:     (gcp.storage/discover :validate 'delete-acl [...])
  Schemas:      (gcp.storage/discover :schema :gcp.storage/Acl.Entity {:depth 2})
                (gcp.storage/discover :schema :gcp.storage/AclDelete {:depth 2})
                (gcp.storage/discover :schema :gcp.storage/BlobId {:depth 2})
                (gcp.storage/discover :schema :gcp.storage/Storage.BucketSourceOption {:depth 2})
                (gcp.storage/discover :schema :gcp.storage/bucket-name {:depth 2})
                (gcp.storage/discover :schema :gcp.storage/client {:depth 2})
                (gcp.global/get-schema :gcp.storage/AclDelete)
                (gcp.global/explain :gcp.storage/AclDelete <args>)
  Dev Knowledge API (if gcp/developer-knowledge is on classpath):
                (gcp.developer-knowledge/search-document-chunks
                  {:query \"delete-acl\"
                   :filter \"uri = \\\"https://docs.cloud.google.com/storage/*\\\"\"})"
  [& args]
  (core/execute! (core/->AclDelete (vec args))))

(defn delete-blob
  "Invokes gcp.storage/delete-blob.

Arities:
  1 arg:
    (gcp.storage/delete-blob <cmd>)
    (gcp.storage/delete-blob <blobId>)
  2 args:
    (gcp.storage/delete-blob <bucket> <name>)
    (gcp.storage/delete-blob <blobId> <opts>)
    (gcp.storage/delete-blob <client> <blobId>)
  3 args:
    (gcp.storage/delete-blob <client> <bucket> <name>)
    (gcp.storage/delete-blob <bucket> <name> <opts>)
    (gcp.storage/delete-blob <client> <blobId> <opts>)
  4 args:
    (gcp.storage/delete-blob <client> <bucket> <name> <opts>)

Parameters:
  <blobId> :gcp.storage/BlobId — Google Storage Object identifier.
  <bucket> :gcp.storage/bucket-name — A Cloud Storage bucket name (non-empty string without '/').
  <client> :gcp.storage/client — A Storage client instance, StorageOptions map/instance, or nil for the default client.
  <cmd>    :gcp.storage/BlobDelete — {:blobId :gcp.storage/BlobId (req), :op {:= :gcp.storage/BlobDelete} (opt), :opts :gcp.storage/Storage.BlobSourceOption (opt), :storage :gcp.storage/client (opt)}
  <name>   :non-empty-string — Non-empty string.
  <opts>   :gcp.storage/Storage.BlobSourceOption — Class for specifying blob source options.
             :decryptionKey              \"not an instance of java.security.Key\" (opt) — Returns an option to set a customer-supplied AES256 key for server-side encryption of the blob.
             :extraHeaders               {map-of simple-keyword? | :string :string} (opt) — A set of extra headers to be set for all requests performed within the scope of the operation this option is passed to (a get, read, resumable upload etc).
             :generationMatch            :boolean (opt) — Returns an option for blob's data generation match.
             :generationNotMatch         :int (opt) — Returns an option for blob's data generation mismatch.
             :metagenerationMatch        :int (opt) — Returns an option for blob's metageneration match.
             :metagenerationNotMatch     :int (opt) — Returns an option for blob's metageneration mismatch.
             :shouldReturnRawInputStream :boolean (opt) — Returns an option for whether the request should return the raw input stream, instead of automatically decompressing the content.
             :userProject                :string (opt) — Returns an option for blob's billing user project.

See Also:
  Validate:     (gcp.storage/discover :validate 'delete-blob [...])
  Schemas:      (gcp.storage/discover :schema :gcp.storage/BlobDelete {:depth 2})
                (gcp.storage/discover :schema :gcp.storage/BlobId {:depth 2})
                (gcp.storage/discover :schema :gcp.storage/Storage.BlobSourceOption {:depth 2})
                (gcp.storage/discover :schema :gcp.storage/bucket-name {:depth 2})
                (gcp.storage/discover :schema :gcp.storage/client {:depth 2})
                (gcp.global/get-schema :gcp.storage/BlobDelete)
                (gcp.global/explain :gcp.storage/BlobDelete <args>)
  Dev Knowledge API (if gcp/developer-knowledge is on classpath):
                (gcp.developer-knowledge/search-document-chunks
                  {:query \"delete-blob\"
                   :filter \"uri = \\\"https://docs.cloud.google.com/storage/*\\\"\"})"
  [& args]
  (core/execute! (core/->BlobDelete (vec args))))

(defn delete-bucket
  "Invokes gcp.storage/delete-bucket.

Arities:
  1 arg:
    (gcp.storage/delete-bucket <cmd>)
    (gcp.storage/delete-bucket <bucket>)
  2 args:
    (gcp.storage/delete-bucket <bucket> <opts>)
    (gcp.storage/delete-bucket <client> <bucket>)
  3 args:
    (gcp.storage/delete-bucket <client> <bucket> <opts>)

Parameters:
  <bucket> :gcp.storage/bucket-name — A Cloud Storage bucket name (non-empty string without '/').
  <client> :gcp.storage/client — A Storage client instance, StorageOptions map/instance, or nil for the default client.
  <cmd>    :gcp.storage/BucketDelete — {:bucket :gcp.storage/bucket-name (req), :op {:= :gcp.storage/BucketDelete} (opt), :opts :gcp.storage/Storage.BucketSourceOption (opt), :storage :gcp.storage/client (opt)}
  <opts>   :gcp.storage/Storage.BucketSourceOption — Class for specifying bucket source options.
             :extraHeaders           {map-of simple-keyword? | :string :string} (opt) — A set of extra headers to be set for all requests performed within the scope of the operation this option is passed to (a get, read, resumable upload etc).
             :metagenerationMatch    :int (opt) — Returns an option for bucket's metageneration match.
             :metagenerationNotMatch :int (opt) — Returns an option for bucket's metageneration mismatch.
             :requestedPolicyVersion :int (opt)
             :userProject            :string (opt) — Returns an option for bucket's billing user project.

See Also:
  Validate:     (gcp.storage/discover :validate 'delete-bucket [...])
  Schemas:      (gcp.storage/discover :schema :gcp.storage/BucketDelete {:depth 2})
                (gcp.storage/discover :schema :gcp.storage/Storage.BucketSourceOption {:depth 2})
                (gcp.storage/discover :schema :gcp.storage/bucket-name {:depth 2})
                (gcp.storage/discover :schema :gcp.storage/client {:depth 2})
                (gcp.global/get-schema :gcp.storage/BucketDelete)
                (gcp.global/explain :gcp.storage/BucketDelete <args>)
  Dev Knowledge API (if gcp/developer-knowledge is on classpath):
                (gcp.developer-knowledge/search-document-chunks
                  {:query \"delete-bucket\"
                   :filter \"uri = \\\"https://docs.cloud.google.com/storage/*\\\"\"})"
  [& args]
  (core/execute! (core/->BucketDelete (vec args))))

(defn delete-default-acl
  "Invokes gcp.storage/delete-default-acl.

Arities:
  1 arg:
    (gcp.storage/delete-default-acl <cmd>)
  2 args:
    (gcp.storage/delete-default-acl <bucket> <entity>)
  3 args:
    (gcp.storage/delete-default-acl <client> <bucket> <entity>)

Parameters:
  <bucket> :gcp.storage/bucket-name — A Cloud Storage bucket name (non-empty string without '/').
  <client> :gcp.storage/client — A Storage client instance, StorageOptions map/instance, or nil for the default client.
  <cmd>    :gcp.storage/DefaultAclDelete — {:bucket :gcp.storage/bucket-name (req), :entity :gcp.storage/Acl.Entity (req), :op {:= :gcp.storage/DefaultAclDelete} (opt), :storage :gcp.storage/client (opt)}
  <entity> :gcp.storage/Acl.Entity — Base class for Access Control List entities.

See Also:
  Validate:     (gcp.storage/discover :validate 'delete-default-acl [...])
  Schemas:      (gcp.storage/discover :schema :gcp.storage/Acl.Entity {:depth 2})
                (gcp.storage/discover :schema :gcp.storage/DefaultAclDelete {:depth 2})
                (gcp.storage/discover :schema :gcp.storage/bucket-name {:depth 2})
                (gcp.storage/discover :schema :gcp.storage/client {:depth 2})
                (gcp.global/get-schema :gcp.storage/DefaultAclDelete)
                (gcp.global/explain :gcp.storage/DefaultAclDelete <args>)
  Dev Knowledge API (if gcp/developer-knowledge is on classpath):
                (gcp.developer-knowledge/search-document-chunks
                  {:query \"delete-default-acl\"
                   :filter \"uri = \\\"https://docs.cloud.google.com/storage/*\\\"\"})"
  [& args]
  (core/execute! (core/->DefaultAclDelete (vec args))))

(defn delete-hmac-key
  "Invokes gcp.storage/delete-hmac-key.

Arities:
  1 arg:
    (gcp.storage/delete-hmac-key <cmd>)
    (gcp.storage/delete-hmac-key <hmacKeyMetadata>)
  2 args:
    (gcp.storage/delete-hmac-key <hmacKeyMetadata> <opts>)
    (gcp.storage/delete-hmac-key <client> <hmacKeyMetadata>)
  3 args:
    (gcp.storage/delete-hmac-key <client> <hmacKeyMetadata> <opts>)

Parameters:
  <client>          :gcp.storage/client — A Storage client instance, StorageOptions map/instance, or nil for the default client.
  <cmd>             :gcp.storage/HmacKeyDelete — {:hmacKeyMetadata :gcp.storage/HmacKey.HmacKeyMetadata (req), :op {:= :gcp.storage/HmacKeyDelete} (opt), :opts :gcp.storage/Storage.DeleteHmacKeyOption (opt), :storage :gcp.storage/client (opt)}
  <hmacKeyMetadata> :gcp.storage/HmacKey.HmacKeyMetadata — The metadata for a service account HMAC key.
  <opts>            :gcp.storage/Storage.DeleteHmacKeyOption — Class for specifying deleteHmacKey options
                      :extraHeaders {map-of simple-keyword? | :string :string} (opt) — A set of extra headers to be set for all requests performed within the scope of the operation this option is passed to (a get, read, resumable upload etc).
                      :userProject  :string (opt) — Returns an option to specify the project to be billed for this request.

See Also:
  Validate:     (gcp.storage/discover :validate 'delete-hmac-key [...])
  Schemas:      (gcp.storage/discover :schema :gcp.storage/HmacKey.HmacKeyMetadata {:depth 2})
                (gcp.storage/discover :schema :gcp.storage/HmacKeyDelete {:depth 2})
                (gcp.storage/discover :schema :gcp.storage/Storage.DeleteHmacKeyOption {:depth 2})
                (gcp.storage/discover :schema :gcp.storage/client {:depth 2})
                (gcp.global/get-schema :gcp.storage/HmacKeyDelete)
                (gcp.global/explain :gcp.storage/HmacKeyDelete <args>)
  Dev Knowledge API (if gcp/developer-knowledge is on classpath):
                (gcp.developer-knowledge/search-document-chunks
                  {:query \"delete-hmac-key\"
                   :filter \"uri = \\\"https://docs.cloud.google.com/storage/*\\\"\"})"
  [& args]
  (core/execute! (core/->HmacKeyDelete (vec args))))

(defn delete-many-blobs
  "Invokes gcp.storage/delete-many-blobs.

Arities:
  1 arg:
    (gcp.storage/delete-many-blobs <cmd>)
    (gcp.storage/delete-many-blobs <blobIds>)
  2 args:
    (gcp.storage/delete-many-blobs <client> <blobIds>)

Parameters:
  <blobIds> [:gcp.storage/BlobId ...]
  <client>  :gcp.storage/client — A Storage client instance, StorageOptions map/instance, or nil for the default client.
  <cmd>     :gcp.storage/BlobDeleteMany — {:blobIds [:sequential :gcp.storage/BlobId] (req), :op {:= :gcp.storage/BlobDeleteMany} (opt), :storage :gcp.storage/client (opt)}

See Also:
  Validate:     (gcp.storage/discover :validate 'delete-many-blobs [...])
  Schemas:      (gcp.storage/discover :schema :gcp.storage/BlobDeleteMany {:depth 2})
                (gcp.storage/discover :schema :gcp.storage/client {:depth 2})
                (gcp.global/get-schema :gcp.storage/BlobDeleteMany)
                (gcp.global/explain :gcp.storage/BlobDeleteMany <args>)
  Dev Knowledge API (if gcp/developer-knowledge is on classpath):
                (gcp.developer-knowledge/search-document-chunks
                  {:query \"delete-many-blobs\"
                   :filter \"uri = \\\"https://docs.cloud.google.com/storage/*\\\"\"})"
  [& args]
  (core/execute! (core/->BlobDeleteMany (vec args))))

(defn delete-notification
  "Invokes gcp.storage/delete-notification.

Arities:
  1 arg:
    (gcp.storage/delete-notification <cmd>)
  2 args:
    (gcp.storage/delete-notification <bucket> <notificationId>)
  3 args:
    (gcp.storage/delete-notification <client> <bucket> <notificationId>)

Parameters:
  <bucket>         :gcp.storage/bucket-name — A Cloud Storage bucket name (non-empty string without '/').
  <client>         :gcp.storage/client — A Storage client instance, StorageOptions map/instance, or nil for the default client.
  <cmd>            :gcp.storage/NotificationDelete — {:bucket :gcp.storage/bucket-name (req), :notificationId :string (req), :op {:= :gcp.storage/NotificationDelete} (opt), :storage :gcp.storage/client (opt)}
  <notificationId> :non-empty-string — Non-empty string.

See Also:
  Validate:     (gcp.storage/discover :validate 'delete-notification [...])
  Schemas:      (gcp.storage/discover :schema :gcp.storage/NotificationDelete {:depth 2})
                (gcp.storage/discover :schema :gcp.storage/bucket-name {:depth 2})
                (gcp.storage/discover :schema :gcp.storage/client {:depth 2})
                (gcp.global/get-schema :gcp.storage/NotificationDelete)
                (gcp.global/explain :gcp.storage/NotificationDelete <args>)
  Dev Knowledge API (if gcp/developer-knowledge is on classpath):
                (gcp.developer-knowledge/search-document-chunks
                  {:query \"delete-notification\"
                   :filter \"uri = \\\"https://docs.cloud.google.com/storage/*\\\"\"})"
  [& args]
  (core/execute! (core/->NotificationDelete (vec args))))

(defn download-blob
  "Invokes gcp.storage/download-blob.

Arities:
  1 arg:
    (gcp.storage/download-blob <cmd>)
  2 args:
    (gcp.storage/download-blob <blobId> <destination>)
  3 args:
    (gcp.storage/download-blob <client> <blobId> <destination>)
    (gcp.storage/download-blob <blobId> <destination> <opts>)
  4 args:
    (gcp.storage/download-blob <client> <blobId> <destination> <opts>)

Parameters:
  <blobId>      :gcp.storage/BlobId — Google Storage Object identifier.
  <client>      :gcp.storage/client — A Storage client instance, StorageOptions map/instance, or nil for the default client.
  <cmd>         :gcp.storage/BlobDownload — {:blobId :gcp.storage/BlobId (req), :destination :gcp.storage/blob-destination (req), :op {:= :gcp.storage/BlobDownload} (opt), :opts :gcp.storage/Storage.BlobSourceOption (opt), :storage :gcp.storage/client (opt)}
  <destination> :gcp.storage/blob-destination — Download destination as a java.nio.file.Path or java.io.OutputStream.
  <opts>        :gcp.storage/Storage.BlobSourceOption — Class for specifying blob source options.
                  :decryptionKey              \"not an instance of java.security.Key\" (opt) — Returns an option to set a customer-supplied AES256 key for server-side encryption of the blob.
                  :extraHeaders               {map-of simple-keyword? | :string :string} (opt) — A set of extra headers to be set for all requests performed within the scope of the operation this option is passed to (a get, read, resumable upload etc).
                  :generationMatch            :boolean (opt) — Returns an option for blob's data generation match.
                  :generationNotMatch         :int (opt) — Returns an option for blob's data generation mismatch.
                  :metagenerationMatch        :int (opt) — Returns an option for blob's metageneration match.
                  :metagenerationNotMatch     :int (opt) — Returns an option for blob's metageneration mismatch.
                  :shouldReturnRawInputStream :boolean (opt) — Returns an option for whether the request should return the raw input stream, instead of automatically decompressing the content.
                  :userProject                :string (opt) — Returns an option for blob's billing user project.

See Also:
  Validate:     (gcp.storage/discover :validate 'download-blob [...])
  Schemas:      (gcp.storage/discover :schema :gcp.storage/BlobDownload {:depth 2})
                (gcp.storage/discover :schema :gcp.storage/BlobId {:depth 2})
                (gcp.storage/discover :schema :gcp.storage/Storage.BlobSourceOption {:depth 2})
                (gcp.storage/discover :schema :gcp.storage/blob-destination {:depth 2})
                (gcp.storage/discover :schema :gcp.storage/client {:depth 2})
                (gcp.global/get-schema :gcp.storage/BlobDownload)
                (gcp.global/explain :gcp.storage/BlobDownload <args>)
  Dev Knowledge API (if gcp/developer-knowledge is on classpath):
                (gcp.developer-knowledge/search-document-chunks
                  {:query \"download-blob\"
                   :filter \"uri = \\\"https://docs.cloud.google.com/storage/*\\\"\"})"
  [& args]
  (core/execute! (core/->BlobDownload (vec args))))

(defn get-acl
  "Invokes gcp.storage/get-acl.

Arities:
  1 arg:
    (gcp.storage/get-acl <cmd>)
  2 args:
    (gcp.storage/get-acl <blobId> <entity>)
    (gcp.storage/get-acl <bucket> <entity>)
  3 args:
    (gcp.storage/get-acl <client> <blobId> <entity>)
    (gcp.storage/get-acl <client> <bucket> <entity>)
    (gcp.storage/get-acl <bucket> <entity> <opts>)
  4 args:
    (gcp.storage/get-acl <client> <bucket> <entity> <opts>)

Parameters:
  <blobId> :gcp.storage/BlobId — Google Storage Object identifier.
  <bucket> :gcp.storage/bucket-name — A Cloud Storage bucket name (non-empty string without '/').
  <client> :gcp.storage/client — A Storage client instance, StorageOptions map/instance, or nil for the default client.
  <cmd>    :gcp.storage/AclGet
  <entity> :gcp.storage/Acl.Entity — Base class for Access Control List entities.
  <opts>   :gcp.storage/Storage.BucketSourceOption — Class for specifying bucket source options.
             :extraHeaders           {map-of simple-keyword? | :string :string} (opt) — A set of extra headers to be set for all requests performed within the scope of the operation this option is passed to (a get, read, resumable upload etc).
             :metagenerationMatch    :int (opt) — Returns an option for bucket's metageneration match.
             :metagenerationNotMatch :int (opt) — Returns an option for bucket's metageneration mismatch.
             :requestedPolicyVersion :int (opt)
             :userProject            :string (opt) — Returns an option for bucket's billing user project.

See Also:
  Validate:     (gcp.storage/discover :validate 'get-acl [...])
  Schemas:      (gcp.storage/discover :schema :gcp.storage/Acl.Entity {:depth 2})
                (gcp.storage/discover :schema :gcp.storage/AclGet {:depth 2})
                (gcp.storage/discover :schema :gcp.storage/BlobId {:depth 2})
                (gcp.storage/discover :schema :gcp.storage/Storage.BucketSourceOption {:depth 2})
                (gcp.storage/discover :schema :gcp.storage/bucket-name {:depth 2})
                (gcp.storage/discover :schema :gcp.storage/client {:depth 2})
                (gcp.global/get-schema :gcp.storage/AclGet)
                (gcp.global/explain :gcp.storage/AclGet <args>)
  Dev Knowledge API (if gcp/developer-knowledge is on classpath):
                (gcp.developer-knowledge/search-document-chunks
                  {:query \"get-acl\"
                   :filter \"uri = \\\"https://docs.cloud.google.com/storage/*\\\"\"})"
  [& args]
  (core/execute! (core/->AclGet (vec args))))

(defn get-blob
  "Invokes gcp.storage/get-blob.

Arities:
  1 arg:
    (gcp.storage/get-blob <cmd>)
    (gcp.storage/get-blob <blobId>)
  2 args:
    (gcp.storage/get-blob <bucket> <name>)
    (gcp.storage/get-blob <blobId> <opts>)
    (gcp.storage/get-blob <client> <blobId>)
  3 args:
    (gcp.storage/get-blob <client> <bucket> <name>)
    (gcp.storage/get-blob <bucket> <name> <opts>)
    (gcp.storage/get-blob <client> <blobId> <opts>)
  4 args:
    (gcp.storage/get-blob <client> <bucket> <name> <opts>)

Parameters:
  <blobId> :gcp.storage/BlobId — Google Storage Object identifier.
  <bucket> :gcp.storage/bucket-name — A Cloud Storage bucket name (non-empty string without '/').
  <client> :gcp.storage/client — A Storage client instance, StorageOptions map/instance, or nil for the default client.
  <cmd>    :gcp.storage/BlobGet — {:blobId :gcp.storage/BlobId (req), :op {:= :gcp.storage/BlobGet} (opt), :opts :gcp.storage/Storage.BlobGetOption (opt), :storage :gcp.storage/client (opt)}
  <name>   :non-empty-string — Non-empty string.
  <opts>   :gcp.storage/Storage.BlobGetOption — Class for specifying blob get options.
             :decryptionKey              \"not an instance of java.security.Key\" (opt) — Returns an option to set a customer-supplied AES256 key for server-side decryption of the blob.
             :extraHeaders               {map-of simple-keyword? | :string :string} (opt) — A set of extra headers to be set for all requests performed within the scope of the operation this option is passed to (a get, read, resumable upload etc).
             :fields                     [:sequential [\"ACL\" \"BUCKET\" \"CACHE_CONTROL\" \"COMPONENT_COUNT\" \"CONTENT_DISPOSITION\" \"CONTENT_ENCODING\" \"CONTENT_LANGUAGE\" \"CONTENT_TYPE\" \"CRC32C\" \"ETAG\" \"GENERATION\" \"ID\" \"KIND\" \"MD5HASH\" \"MEDIA_LINK\" \"METADATA\" \"METAGENERATION\" \"NAME\" \"OWNER\" \"SELF_LINK\" \"SIZE\" \"STORAGE_CLASS\" \"TIME_DELETED\" \"TIME_CREATED\" \"KMS_KEY_NAME\" \"EVENT_BASED_HOLD\" \"TEMPORARY_HOLD\" \"RETENTION_EXPIRATION_TIME\" \"UPDATED\" \"CUSTOM_TIME\" \"TIME_STORAGE_CLASS_UPDATED\" \"CUSTOMER_ENCRYPTION\" \"RETENTION\" \"SOFT_DELETE_TIME\" \"HARD_DELETE_TIME\" \"OBJECT_CONTEXTS\"]] (opt) — Returns an option to specify the blob's fields to be returned by the RPC call.
             :generationMatch            :boolean (opt) — Returns an option for blob's data generation match.
             :generationNotMatch         :int (opt) — Returns an option for blob's data generation mismatch.
             :metagenerationMatch        :int (opt) — Returns an option for blob's metageneration match.
             :metagenerationNotMatch     :int (opt) — Returns an option for blob's metageneration mismatch.
             :shouldReturnRawInputStream :boolean (opt) — Returns an option for whether the request should return the raw input stream, instead of automatically decompressing the content.
             :softDeleted                :boolean (opt) — Returns an option for whether the request should return a soft-deleted object.
             :userProject                :string (opt) — Returns an option for blob's billing user project.

See Also:
  Validate:     (gcp.storage/discover :validate 'get-blob [...])
  Schemas:      (gcp.storage/discover :schema :gcp.storage/BlobGet {:depth 2})
                (gcp.storage/discover :schema :gcp.storage/BlobId {:depth 2})
                (gcp.storage/discover :schema :gcp.storage/Storage.BlobGetOption {:depth 2})
                (gcp.storage/discover :schema :gcp.storage/bucket-name {:depth 2})
                (gcp.storage/discover :schema :gcp.storage/client {:depth 2})
                (gcp.global/get-schema :gcp.storage/BlobGet)
                (gcp.global/explain :gcp.storage/BlobGet <args>)
  Dev Knowledge API (if gcp/developer-knowledge is on classpath):
                (gcp.developer-knowledge/search-document-chunks
                  {:query \"get-blob\"
                   :filter \"uri = \\\"https://docs.cloud.google.com/storage/*\\\"\"})"
  [& args]
  (core/execute! (core/->BlobGet (vec args))))

(defn get-bucket
  "Invokes gcp.storage/get-bucket.

Arities:
  1 arg:
    (gcp.storage/get-bucket <cmd>)
    (gcp.storage/get-bucket <bucket>)
  2 args:
    (gcp.storage/get-bucket <bucket> <opts>)
    (gcp.storage/get-bucket <client> <bucket>)
  3 args:
    (gcp.storage/get-bucket <client> <bucket> <opts>)

Parameters:
  <bucket> :gcp.storage/bucket-name — A Cloud Storage bucket name (non-empty string without '/').
  <client> :gcp.storage/client — A Storage client instance, StorageOptions map/instance, or nil for the default client.
  <cmd>    :gcp.storage/BucketGet — {:bucket :gcp.storage/bucket-name (req), :op {:= :gcp.storage/BucketGet} (opt), :opts :gcp.storage/Storage.BucketGetOption (opt), :storage :gcp.storage/client (opt)}
  <opts>   :gcp.storage/Storage.BucketGetOption — Class for specifying bucket get options.
             :extraHeaders           {map-of simple-keyword? | :string :string} (opt) — A set of extra headers to be set for all requests performed within the scope of the operation this option is passed to (a get, read, resumable upload etc).
             :fields                 [:sequential [\"ID\" \"SELF_LINK\" \"NAME\" \"TIME_CREATED\" \"METAGENERATION\" \"ACL\" \"DEFAULT_OBJECT_ACL\" \"OWNER\" \"LABELS\" \"LOCATION\" \"LOCATION_TYPE\" \"WEBSITE\" \"VERSIONING\" \"CORS\" \"LIFECYCLE\" \"STORAGE_CLASS\" \"ETAG\" \"ENCRYPTION\" \"BILLING\" \"DEFAULT_EVENT_BASED_HOLD\" \"RETENTION_POLICY\" \"IAMCONFIGURATION\" \"LOGGING\" \"UPDATED\" \"RPO\" \"CUSTOM_PLACEMENT_CONFIG\" \"AUTOCLASS\" \"HIERARCHICAL_NAMESPACE\" \"OBJECT_RETENTION\" \"SOFT_DELETE_POLICY\" \"PROJECT\" \"IP_FILTER\"]] (opt) — Returns an option to specify the bucket's fields to be returned by the RPC call.
             :metagenerationMatch    :int (opt) — Returns an option for bucket's metageneration match.
             :metagenerationNotMatch :int (opt) — Returns an option for bucket's metageneration mismatch.
             :userProject            :string (opt) — Returns an option for bucket's billing user project.

See Also:
  Validate:     (gcp.storage/discover :validate 'get-bucket [...])
  Schemas:      (gcp.storage/discover :schema :gcp.storage/BucketGet {:depth 2})
                (gcp.storage/discover :schema :gcp.storage/Storage.BucketGetOption {:depth 2})
                (gcp.storage/discover :schema :gcp.storage/bucket-name {:depth 2})
                (gcp.storage/discover :schema :gcp.storage/client {:depth 2})
                (gcp.global/get-schema :gcp.storage/BucketGet)
                (gcp.global/explain :gcp.storage/BucketGet <args>)
  Dev Knowledge API (if gcp/developer-knowledge is on classpath):
                (gcp.developer-knowledge/search-document-chunks
                  {:query \"get-bucket\"
                   :filter \"uri = \\\"https://docs.cloud.google.com/storage/*\\\"\"})"
  [& args]
  (core/execute! (core/->BucketGet (vec args))))

(defn get-default-acl
  "Invokes gcp.storage/get-default-acl.

Arities:
  1 arg:
    (gcp.storage/get-default-acl <cmd>)
  2 args:
    (gcp.storage/get-default-acl <bucket> <entity>)
  3 args:
    (gcp.storage/get-default-acl <client> <bucket> <entity>)

Parameters:
  <bucket> :gcp.storage/bucket-name — A Cloud Storage bucket name (non-empty string without '/').
  <client> :gcp.storage/client — A Storage client instance, StorageOptions map/instance, or nil for the default client.
  <cmd>    :gcp.storage/DefaultAclGet — {:bucket :gcp.storage/bucket-name (req), :entity :gcp.storage/Acl.Entity (req), :op {:= :gcp.storage/DefaultAclGet} (opt), :storage :gcp.storage/client (opt)}
  <entity> :gcp.storage/Acl.Entity — Base class for Access Control List entities.

See Also:
  Validate:     (gcp.storage/discover :validate 'get-default-acl [...])
  Schemas:      (gcp.storage/discover :schema :gcp.storage/Acl.Entity {:depth 2})
                (gcp.storage/discover :schema :gcp.storage/DefaultAclGet {:depth 2})
                (gcp.storage/discover :schema :gcp.storage/bucket-name {:depth 2})
                (gcp.storage/discover :schema :gcp.storage/client {:depth 2})
                (gcp.global/get-schema :gcp.storage/DefaultAclGet)
                (gcp.global/explain :gcp.storage/DefaultAclGet <args>)
  Dev Knowledge API (if gcp/developer-knowledge is on classpath):
                (gcp.developer-knowledge/search-document-chunks
                  {:query \"get-default-acl\"
                   :filter \"uri = \\\"https://docs.cloud.google.com/storage/*\\\"\"})"
  [& args]
  (core/execute! (core/->DefaultAclGet (vec args))))

(defn get-hmac-key
  "Invokes gcp.storage/get-hmac-key.

Preferred:
  (gcp.storage/get-hmac-key {:accessId \"example\"})

Arities:
  1 arg:
    (gcp.storage/get-hmac-key <cmd>)
    (gcp.storage/get-hmac-key <accessId>)
  2 args:
    (gcp.storage/get-hmac-key <accessId> <opts>)
    (gcp.storage/get-hmac-key <client> <accessId>)
  3 args:
    (gcp.storage/get-hmac-key <client> <accessId> <opts>)

Parameters:
  <accessId> :non-empty-string — Non-empty string.
  <client>   :gcp.storage/client — A Storage client instance, StorageOptions map/instance, or nil for the default client.
  <cmd>      :gcp.storage/HmacKeyGet — {:accessId :string (req), :op {:= :gcp.storage/HmacKeyGet} (opt), :opts :gcp.storage/Storage.GetHmacKeyOption (opt), :storage :gcp.storage/client (opt)}
  <opts>     :gcp.storage/Storage.GetHmacKeyOption — Class for specifying getHmacKey options
               :extraHeaders {map-of simple-keyword? | :string :string} (opt) — A set of extra headers to be set for all requests performed within the scope of the operation this option is passed to (a get, read, resumable upload etc).
               :projectId    :string (opt) — Returns an option to specify the Project ID for this request.
               :userProject  :string (opt) — Returns an option to specify the project to be billed for this request.

See Also:
  Validate:     (gcp.storage/discover :validate 'get-hmac-key [...])
  Schemas:      (gcp.storage/discover :schema :gcp.storage/HmacKeyGet {:depth 2})
                (gcp.storage/discover :schema :gcp.storage/Storage.GetHmacKeyOption {:depth 2})
                (gcp.storage/discover :schema :gcp.storage/client {:depth 2})
                (gcp.global/get-schema :gcp.storage/HmacKeyGet)
                (gcp.global/explain :gcp.storage/HmacKeyGet <args>)
  Dev Knowledge API (if gcp/developer-knowledge is on classpath):
                (gcp.developer-knowledge/search-document-chunks
                  {:query \"get-hmac-key\"
                   :filter \"uri = \\\"https://docs.cloud.google.com/storage/*\\\"\"})"
  [& args]
  (core/execute! (core/->HmacKeyGet (vec args))))

(defn get-iam-policy
  "Invokes gcp.storage/get-iam-policy.

Arities:
  1 arg:
    (gcp.storage/get-iam-policy <cmd>)
    (gcp.storage/get-iam-policy <bucket>)
  2 args:
    (gcp.storage/get-iam-policy <bucket> <opts>)
    (gcp.storage/get-iam-policy <client> <bucket>)
  3 args:
    (gcp.storage/get-iam-policy <client> <bucket> <opts>)

Parameters:
  <bucket> :gcp.storage/bucket-name — A Cloud Storage bucket name (non-empty string without '/').
  <client> :gcp.storage/client — A Storage client instance, StorageOptions map/instance, or nil for the default client.
  <cmd>    :gcp.storage/IamPolicyGet — {:bucket :gcp.storage/bucket-name (req), :op {:= :gcp.storage/IamPolicyGet} (opt), :opts :gcp.storage/Storage.BucketSourceOption (opt), :storage :gcp.storage/client (opt)}
  <opts>   :gcp.storage/Storage.BucketSourceOption — Class for specifying bucket source options.
             :extraHeaders           {map-of simple-keyword? | :string :string} (opt) — A set of extra headers to be set for all requests performed within the scope of the operation this option is passed to (a get, read, resumable upload etc).
             :metagenerationMatch    :int (opt) — Returns an option for bucket's metageneration match.
             :metagenerationNotMatch :int (opt) — Returns an option for bucket's metageneration mismatch.
             :requestedPolicyVersion :int (opt)
             :userProject            :string (opt) — Returns an option for bucket's billing user project.

See Also:
  Validate:     (gcp.storage/discover :validate 'get-iam-policy [...])
  Schemas:      (gcp.storage/discover :schema :gcp.storage/IamPolicyGet {:depth 2})
                (gcp.storage/discover :schema :gcp.storage/Storage.BucketSourceOption {:depth 2})
                (gcp.storage/discover :schema :gcp.storage/bucket-name {:depth 2})
                (gcp.storage/discover :schema :gcp.storage/client {:depth 2})
                (gcp.global/get-schema :gcp.storage/IamPolicyGet)
                (gcp.global/explain :gcp.storage/IamPolicyGet <args>)
  Dev Knowledge API (if gcp/developer-knowledge is on classpath):
                (gcp.developer-knowledge/search-document-chunks
                  {:query \"get-iam-policy\"
                   :filter \"uri = \\\"https://docs.cloud.google.com/storage/*\\\"\"})"
  [& args]
  (core/execute! (core/->IamPolicyGet (vec args))))

(defn get-many-blobs
  "Invokes gcp.storage/get-many-blobs.

Arities:
  1 arg:
    (gcp.storage/get-many-blobs <cmd>)
    (gcp.storage/get-many-blobs <blobIds>)
  2 args:
    (gcp.storage/get-many-blobs <client> <blobIds>)

Parameters:
  <blobIds> [:gcp.storage/BlobId ...]
  <client>  :gcp.storage/client — A Storage client instance, StorageOptions map/instance, or nil for the default client.
  <cmd>     :gcp.storage/BlobGetMany — {:blobIds [:sequential :gcp.storage/BlobId] (req), :op {:= :gcp.storage/BlobGetMany} (opt), :storage :gcp.storage/client (opt)}

See Also:
  Validate:     (gcp.storage/discover :validate 'get-many-blobs [...])
  Schemas:      (gcp.storage/discover :schema :gcp.storage/BlobGetMany {:depth 2})
                (gcp.storage/discover :schema :gcp.storage/client {:depth 2})
                (gcp.global/get-schema :gcp.storage/BlobGetMany)
                (gcp.global/explain :gcp.storage/BlobGetMany <args>)
  Dev Knowledge API (if gcp/developer-knowledge is on classpath):
                (gcp.developer-knowledge/search-document-chunks
                  {:query \"get-many-blobs\"
                   :filter \"uri = \\\"https://docs.cloud.google.com/storage/*\\\"\"})"
  [& args]
  (core/execute! (core/->BlobGetMany (vec args))))

(defn get-notification
  "Invokes gcp.storage/get-notification.

Arities:
  1 arg:
    (gcp.storage/get-notification <cmd>)
  2 args:
    (gcp.storage/get-notification <bucket> <notificationId>)
  3 args:
    (gcp.storage/get-notification <client> <bucket> <notificationId>)

Parameters:
  <bucket>         :gcp.storage/bucket-name — A Cloud Storage bucket name (non-empty string without '/').
  <client>         :gcp.storage/client — A Storage client instance, StorageOptions map/instance, or nil for the default client.
  <cmd>            :gcp.storage/NotificationGet — {:bucket :gcp.storage/bucket-name (req), :notificationId :string (req), :op {:= :gcp.storage/NotificationGet} (opt), :storage :gcp.storage/client (opt)}
  <notificationId> :non-empty-string — Non-empty string.

See Also:
  Validate:     (gcp.storage/discover :validate 'get-notification [...])
  Schemas:      (gcp.storage/discover :schema :gcp.storage/NotificationGet {:depth 2})
                (gcp.storage/discover :schema :gcp.storage/bucket-name {:depth 2})
                (gcp.storage/discover :schema :gcp.storage/client {:depth 2})
                (gcp.global/get-schema :gcp.storage/NotificationGet)
                (gcp.global/explain :gcp.storage/NotificationGet <args>)
  Dev Knowledge API (if gcp/developer-knowledge is on classpath):
                (gcp.developer-knowledge/search-document-chunks
                  {:query \"get-notification\"
                   :filter \"uri = \\\"https://docs.cloud.google.com/storage/*\\\"\"})"
  [& args]
  (core/execute! (core/->NotificationGet (vec args))))

(defn get-service-account
  "Invokes gcp.storage/get-service-account.

Preferred:
  (gcp.storage/get-service-account {:projectId \"example\"})

Arities:
  1 arg:
    (gcp.storage/get-service-account <cmd>)
    (gcp.storage/get-service-account <projectId>)
  2 args:
    (gcp.storage/get-service-account <client> <projectId>)

Parameters:
  <client>    :gcp.storage/client — A Storage client instance, StorageOptions map/instance, or nil for the default client.
  <cmd>       :gcp.storage/ServiceAccountGet — {:op {:= :gcp.storage/ServiceAccountGet} (opt), :projectId :string (req), :storage :gcp.storage/client (opt)}
  <projectId> :non-empty-string — Non-empty string.

See Also:
  Validate:     (gcp.storage/discover :validate 'get-service-account [...])
  Schemas:      (gcp.storage/discover :schema :gcp.storage/ServiceAccountGet {:depth 2})
                (gcp.storage/discover :schema :gcp.storage/client {:depth 2})
                (gcp.global/get-schema :gcp.storage/ServiceAccountGet)
                (gcp.global/explain :gcp.storage/ServiceAccountGet <args>)
  Dev Knowledge API (if gcp/developer-knowledge is on classpath):
                (gcp.developer-knowledge/search-document-chunks
                  {:query \"get-service-account\"
                   :filter \"uri = \\\"https://docs.cloud.google.com/storage/*\\\"\"})"
  [& args]
  (core/execute! (core/->ServiceAccountGet (vec args))))

(defn list-acls
  "Invokes gcp.storage/list-acls.

Arities:
  1 arg:
    (gcp.storage/list-acls <cmd>)
    (gcp.storage/list-acls <blobId>)
    (gcp.storage/list-acls <bucket>)
  2 args:
    (gcp.storage/list-acls <client> <blobId>)
    (gcp.storage/list-acls <client> <bucket>)
    (gcp.storage/list-acls <bucket> <opts>)
  3 args:
    (gcp.storage/list-acls <client> <bucket> <opts>)

Parameters:
  <blobId> :gcp.storage/BlobId — Google Storage Object identifier.
  <bucket> :gcp.storage/bucket-name — A Cloud Storage bucket name (non-empty string without '/').
  <client> :gcp.storage/client — A Storage client instance, StorageOptions map/instance, or nil for the default client.
  <cmd>    :gcp.storage/AclList
  <opts>   :gcp.storage/Storage.BucketSourceOption — Class for specifying bucket source options.
             :extraHeaders           {map-of simple-keyword? | :string :string} (opt) — A set of extra headers to be set for all requests performed within the scope of the operation this option is passed to (a get, read, resumable upload etc).
             :metagenerationMatch    :int (opt) — Returns an option for bucket's metageneration match.
             :metagenerationNotMatch :int (opt) — Returns an option for bucket's metageneration mismatch.
             :requestedPolicyVersion :int (opt)
             :userProject            :string (opt) — Returns an option for bucket's billing user project.

See Also:
  Validate:     (gcp.storage/discover :validate 'list-acls [...])
  Schemas:      (gcp.storage/discover :schema :gcp.storage/AclList {:depth 2})
                (gcp.storage/discover :schema :gcp.storage/BlobId {:depth 2})
                (gcp.storage/discover :schema :gcp.storage/Storage.BucketSourceOption {:depth 2})
                (gcp.storage/discover :schema :gcp.storage/bucket-name {:depth 2})
                (gcp.storage/discover :schema :gcp.storage/client {:depth 2})
                (gcp.global/get-schema :gcp.storage/AclList)
                (gcp.global/explain :gcp.storage/AclList <args>)
  Dev Knowledge API (if gcp/developer-knowledge is on classpath):
                (gcp.developer-knowledge/search-document-chunks
                  {:query \"list-acls\"
                   :filter \"uri = \\\"https://docs.cloud.google.com/storage/*\\\"\"})"
  [& args]
  (core/execute! (core/->AclList (vec args))))

(defn list-blobs
  "Invokes gcp.storage/list-blobs.

Arities:
  1 arg:
    (gcp.storage/list-blobs <cmd>)
    (gcp.storage/list-blobs <bucket>)
  2 args:
    (gcp.storage/list-blobs <bucket> <opts>)
    (gcp.storage/list-blobs <client> <bucket>)
  3 args:
    (gcp.storage/list-blobs <client> <bucket> <opts>)

Parameters:
  <bucket> :gcp.storage/bucket-name — A Cloud Storage bucket name (non-empty string without '/').
  <client> :gcp.storage/client — A Storage client instance, StorageOptions map/instance, or nil for the default client.
  <cmd>    :gcp.storage/BlobList — {:bucket :gcp.storage/bucket-name (req), :op {:= :gcp.storage/BlobList} (opt), :opts :gcp.storage/Storage.BlobListOption (opt), :storage :gcp.storage/client (opt)}
  <opts>   :gcp.storage/Storage.BlobListOption — Class for specifying blob list options.
             :currentDirectory         :boolean (opt) — If specified, results are returned in a directory-like mode.
             :delimiter                :string (opt) — Returns an option to set a delimiter.
             :endOffset                :string (opt) — Returns an option to set a endOffset to filter results to objects whose names are lexicographically before endOffset.
             :extraHeaders             {map-of simple-keyword? | :string :string} (opt) — A set of extra headers to be set for all requests performed within the scope of the operation this option is passed to (a get, read, resumable upload etc).
             :fields                   [:sequential [\"ACL\" \"BUCKET\" \"CACHE_CONTROL\" \"COMPONENT_COUNT\" \"CONTENT_DISPOSITION\" \"CONTENT_ENCODING\" \"CONTENT_LANGUAGE\" \"CONTENT_TYPE\" \"CRC32C\" \"ETAG\" \"GENERATION\" \"ID\" \"KIND\" \"MD5HASH\" \"MEDIA_LINK\" \"METADATA\" \"METAGENERATION\" \"NAME\" \"OWNER\" \"SELF_LINK\" \"SIZE\" \"STORAGE_CLASS\" \"TIME_DELETED\" \"TIME_CREATED\" \"KMS_KEY_NAME\" \"EVENT_BASED_HOLD\" \"TEMPORARY_HOLD\" \"RETENTION_EXPIRATION_TIME\" \"UPDATED\" \"CUSTOM_TIME\" \"TIME_STORAGE_CLASS_UPDATED\" \"CUSTOMER_ENCRYPTION\" \"RETENTION\" \"SOFT_DELETE_TIME\" \"HARD_DELETE_TIME\" \"OBJECT_CONTEXTS\"]] (opt) — Returns an option to specify the blob's fields to be returned by the RPC call.
             :filter                   :string (opt) — Returns an option to filter list results based on object attributes, such as object contexts.
             :includeFolders           :boolean (opt) — Returns an option for whether to include all Folders (including empty Folders) in response.
             :includeTrailingDelimiter :boolean (opt) — Returns an option which will cause blobs that end in exactly one instance of `delimiter` will have their metadata included rather than being synthetic objects.
             :matchGlob                :string (opt) — Returns an option to set a glob pattern to filter results to blobs that match the pattern.
             :pageSize                 :int (opt) — Returns an option to specify the maximum number of blobs returned per page.
             :pageToken                :string (opt) — Returns an option to specify the page token from which to start listing blobs.
             :prefix                   :string (opt) — Returns an option to set a prefix to filter results to blobs whose names begin with this prefix.
             :softDeleted              :boolean (opt) — Returns an option for whether the list result should include soft-deleted objects.
             :startOffset              :string (opt) — Returns an option to set a startOffset to filter results to objects whose names are lexicographically equal to or after startOffset.
             :userProject              :string (opt) — Returns an option to define the billing user project.
             :versions                 :boolean (opt) — If set to `true`, lists all versions of a blob.

See Also:
  Validate:     (gcp.storage/discover :validate 'list-blobs [...])
  Schemas:      (gcp.storage/discover :schema :gcp.storage/BlobList {:depth 2})
                (gcp.storage/discover :schema :gcp.storage/Storage.BlobListOption {:depth 2})
                (gcp.storage/discover :schema :gcp.storage/bucket-name {:depth 2})
                (gcp.storage/discover :schema :gcp.storage/client {:depth 2})
                (gcp.global/get-schema :gcp.storage/BlobList)
                (gcp.global/explain :gcp.storage/BlobList <args>)
  Dev Knowledge API (if gcp/developer-knowledge is on classpath):
                (gcp.developer-knowledge/search-document-chunks
                  {:query \"list-blobs\"
                   :filter \"uri = \\\"https://docs.cloud.google.com/storage/*\\\"\"})"
  [& args]
  (core/execute! (core/->BlobList (vec args))))

(defn list-buckets
  "Invokes gcp.storage/list-buckets.

Preferred:
  (gcp.storage/list-buckets {})

Arities:
  0 args:
    (gcp.storage/list-buckets)
  1 arg:
    (gcp.storage/list-buckets <cmd>)
    (gcp.storage/list-buckets <opts>)
    (gcp.storage/list-buckets <client>)
  2 args:
    (gcp.storage/list-buckets <client> <opts>)

Parameters:
  <client> :gcp.storage/client — A Storage client instance, StorageOptions map/instance, or nil for the default client.
  <cmd>    :gcp.storage/BucketList — {:op {:= :gcp.storage/BucketList} (opt), :opts :gcp.storage/Storage.BucketListOption (opt), :storage :gcp.storage/client (opt)}
  <opts>   :gcp.storage/Storage.BucketListOption — Class for specifying bucket list options.
             :extraHeaders         {map-of simple-keyword? | :string :string} (opt) — A set of extra headers to be set for all requests performed within the scope of the operation this option is passed to (a get, read, resumable upload etc).
             :fields               [:sequential [\"ID\" \"SELF_LINK\" \"NAME\" \"TIME_CREATED\" \"METAGENERATION\" \"ACL\" \"DEFAULT_OBJECT_ACL\" \"OWNER\" \"LABELS\" \"LOCATION\" \"LOCATION_TYPE\" \"WEBSITE\" \"VERSIONING\" \"CORS\" \"LIFECYCLE\" \"STORAGE_CLASS\" \"ETAG\" \"ENCRYPTION\" \"BILLING\" \"DEFAULT_EVENT_BASED_HOLD\" \"RETENTION_POLICY\" \"IAMCONFIGURATION\" \"LOGGING\" \"UPDATED\" \"RPO\" \"CUSTOM_PLACEMENT_CONFIG\" \"AUTOCLASS\" \"HIERARCHICAL_NAMESPACE\" \"OBJECT_RETENTION\" \"SOFT_DELETE_POLICY\" \"PROJECT\" \"IP_FILTER\"]] (opt) — Returns an option to specify the bucket's fields to be returned by the RPC call.
             :pageSize             :int (opt) — Returns an option to specify the maximum number of buckets returned per page.
             :pageToken            :string (opt) — Returns an option to specify the page token from which to start listing buckets.
             :prefix               :string (opt) — Returns an option to set a prefix to filter results to buckets whose names begin with this prefix.
             :returnPartialSuccess :boolean (opt)
             :userProject          :string (opt) — Returns an option for bucket's billing user project.

See Also:
  Validate:     (gcp.storage/discover :validate 'list-buckets [...])
  Schemas:      (gcp.storage/discover :schema :gcp.storage/BucketList {:depth 2})
                (gcp.storage/discover :schema :gcp.storage/Storage.BucketListOption {:depth 2})
                (gcp.storage/discover :schema :gcp.storage/client {:depth 2})
                (gcp.global/get-schema :gcp.storage/BucketList)
                (gcp.global/explain :gcp.storage/BucketList <args>)
  Dev Knowledge API (if gcp/developer-knowledge is on classpath):
                (gcp.developer-knowledge/search-document-chunks
                  {:query \"list-buckets\"
                   :filter \"uri = \\\"https://docs.cloud.google.com/storage/*\\\"\"})"
  [& args]
  (core/execute! (core/->BucketList (vec args))))

(defn list-default-acls
  "Invokes gcp.storage/list-default-acls.

Arities:
  1 arg:
    (gcp.storage/list-default-acls <cmd>)
    (gcp.storage/list-default-acls <bucket>)
  2 args:
    (gcp.storage/list-default-acls <client> <bucket>)

Parameters:
  <bucket> :gcp.storage/bucket-name — A Cloud Storage bucket name (non-empty string without '/').
  <client> :gcp.storage/client — A Storage client instance, StorageOptions map/instance, or nil for the default client.
  <cmd>    :gcp.storage/DefaultAclList — {:bucket :gcp.storage/bucket-name (req), :op {:= :gcp.storage/DefaultAclList} (opt), :storage :gcp.storage/client (opt)}

See Also:
  Validate:     (gcp.storage/discover :validate 'list-default-acls [...])
  Schemas:      (gcp.storage/discover :schema :gcp.storage/DefaultAclList {:depth 2})
                (gcp.storage/discover :schema :gcp.storage/bucket-name {:depth 2})
                (gcp.storage/discover :schema :gcp.storage/client {:depth 2})
                (gcp.global/get-schema :gcp.storage/DefaultAclList)
                (gcp.global/explain :gcp.storage/DefaultAclList <args>)
  Dev Knowledge API (if gcp/developer-knowledge is on classpath):
                (gcp.developer-knowledge/search-document-chunks
                  {:query \"list-default-acls\"
                   :filter \"uri = \\\"https://docs.cloud.google.com/storage/*\\\"\"})"
  [& args]
  (core/execute! (core/->DefaultAclList (vec args))))

(defn list-hmac-keys
  "Invokes gcp.storage/list-hmac-keys.

Preferred:
  (gcp.storage/list-hmac-keys {})

Arities:
  0 args:
    (gcp.storage/list-hmac-keys)
  1 arg:
    (gcp.storage/list-hmac-keys <cmd>)
    (gcp.storage/list-hmac-keys <opts>)
    (gcp.storage/list-hmac-keys <client>)
  2 args:
    (gcp.storage/list-hmac-keys <client> <opts>)

Parameters:
  <client> :gcp.storage/client — A Storage client instance, StorageOptions map/instance, or nil for the default client.
  <cmd>    :gcp.storage/HmacKeysList — {:op {:= :gcp.storage/HmacKeysList} (opt), :opts :gcp.storage/Storage.ListHmacKeysOption (opt), :storage :gcp.storage/client (opt)}
  <opts>   :gcp.storage/Storage.ListHmacKeysOption — Class for specifying listHmacKeys options
             :extraHeaders    {map-of simple-keyword? | :string :string} (opt) — A set of extra headers to be set for all requests performed within the scope of the operation this option is passed to (a get, read, resumable upload etc).
             :maxResults      :int (opt) — Returns an option for the maximum amount of HMAC keys returned per page.
             :pageToken       :string (opt) — Returns an option to specify the page token from which to start listing HMAC keys.
             :projectId       :string (opt) — Returns an option to specify the Project ID for this request.
             :serviceAccount  :gcp.storage/ServiceAccount (opt) — Returns an option for the Service Account whose keys to list.
             :showDeletedKeys :boolean (opt) — Returns an option to specify whether to show deleted keys in the result.
             :userProject     :string (opt) — Returns an option to specify the project to be billed for this request.

See Also:
  Validate:     (gcp.storage/discover :validate 'list-hmac-keys [...])
  Schemas:      (gcp.storage/discover :schema :gcp.storage/HmacKeysList {:depth 2})
                (gcp.storage/discover :schema :gcp.storage/Storage.ListHmacKeysOption {:depth 2})
                (gcp.storage/discover :schema :gcp.storage/client {:depth 2})
                (gcp.global/get-schema :gcp.storage/HmacKeysList)
                (gcp.global/explain :gcp.storage/HmacKeysList <args>)
  Dev Knowledge API (if gcp/developer-knowledge is on classpath):
                (gcp.developer-knowledge/search-document-chunks
                  {:query \"list-hmac-keys\"
                   :filter \"uri = \\\"https://docs.cloud.google.com/storage/*\\\"\"})"
  [& args]
  (core/execute! (core/->HmacKeysList (vec args))))

(defn list-notifications
  "Invokes gcp.storage/list-notifications.

Arities:
  1 arg:
    (gcp.storage/list-notifications <cmd>)
    (gcp.storage/list-notifications <bucket>)
  2 args:
    (gcp.storage/list-notifications <client> <bucket>)

Parameters:
  <bucket> :gcp.storage/bucket-name — A Cloud Storage bucket name (non-empty string without '/').
  <client> :gcp.storage/client — A Storage client instance, StorageOptions map/instance, or nil for the default client.
  <cmd>    :gcp.storage/NotificationsList — {:bucket :gcp.storage/bucket-name (req), :op {:= :gcp.storage/NotificationsList} (opt), :storage :gcp.storage/client (opt)}

See Also:
  Validate:     (gcp.storage/discover :validate 'list-notifications [...])
  Schemas:      (gcp.storage/discover :schema :gcp.storage/NotificationsList {:depth 2})
                (gcp.storage/discover :schema :gcp.storage/bucket-name {:depth 2})
                (gcp.storage/discover :schema :gcp.storage/client {:depth 2})
                (gcp.global/get-schema :gcp.storage/NotificationsList)
                (gcp.global/explain :gcp.storage/NotificationsList <args>)
  Dev Knowledge API (if gcp/developer-knowledge is on classpath):
                (gcp.developer-knowledge/search-document-chunks
                  {:query \"list-notifications\"
                   :filter \"uri = \\\"https://docs.cloud.google.com/storage/*\\\"\"})"
  [& args]
  (core/execute! (core/->NotificationsList (vec args))))

(defn lock-retention-policy
  "Invokes gcp.storage/lock-retention-policy.

Preferred:
  (gcp.storage/lock-retention-policy {:bucketInfo {:name \"example\"}})

Arities:
  1 arg:
    (gcp.storage/lock-retention-policy <cmd>)
    (gcp.storage/lock-retention-policy <bucketInfo>)
  2 args:
    (gcp.storage/lock-retention-policy <bucketInfo> <opts>)
    (gcp.storage/lock-retention-policy <client> <bucketInfo>)
  3 args:
    (gcp.storage/lock-retention-policy <client> <bucketInfo> <opts>)

Parameters:
  <bucketInfo> :gcp.storage/BucketInfo — Google Storage bucket metadata; Terminology
  <client>     :gcp.storage/client — A Storage client instance, StorageOptions map/instance, or nil for the default client.
  <cmd>        :gcp.storage/BucketLockRetentionPolicy — {:bucketInfo :gcp.storage/BucketInfo (req), :op {:= :gcp.storage/BucketLockRetentionPolicy} (opt), :opts :gcp.storage/Storage.BucketTargetOption (opt), :storage :gcp.storage/client (opt)}
  <opts>       :gcp.storage/Storage.BucketTargetOption — Class for specifying bucket target options.
                 :enableObjectRetention      :boolean (opt) — Returns an option for enabling Object Retention on this bucket.
                 :extraHeaders               {map-of simple-keyword? | :string :string} (opt) — A set of extra headers to be set for all requests performed within the scope of the operation this option is passed to (a get, read, resumable upload etc).
                 :metagenerationMatch        :boolean (opt) — Returns an option for bucket's metageneration match.
                 :metagenerationNotMatch     :boolean (opt) — Returns an option for bucket's metageneration mismatch.
                 :predefinedAcl              enum \"AUTHENTICATED_READ\" | \"ALL_AUTHENTICATED_USERS\" | \"PRIVATE\" | \"PROJECT_PRIVATE\" | \"PUBLIC_READ\" | \"PUBLIC_READ_WRITE\" | \"BUCKET_OWNER_READ\" | \"BUCKET_OWNER_FULL_CONTROL\" (opt) — Returns an option for specifying bucket's predefined ACL configuration.
                 :predefinedDefaultObjectAcl enum \"AUTHENTICATED_READ\" | \"ALL_AUTHENTICATED_USERS\" | \"PRIVATE\" | \"PROJECT_PRIVATE\" | \"PUBLIC_READ\" | \"PUBLIC_READ_WRITE\" | \"BUCKET_OWNER_READ\" | \"BUCKET_OWNER_FULL_CONTROL\" (opt) — Returns an option for specifying bucket's default ACL configuration for blobs.
                 :projection                 :string (opt) — Returns an option to define the projection in the API request.
                 :userProject                :string (opt) — Returns an option to define the billing user project.

See Also:
  Validate:     (gcp.storage/discover :validate 'lock-retention-policy [...])
  Schemas:      (gcp.storage/discover :schema :gcp.storage/BucketInfo {:depth 2})
                (gcp.storage/discover :schema :gcp.storage/BucketLockRetentionPolicy {:depth 2})
                (gcp.storage/discover :schema :gcp.storage/Storage.BucketTargetOption {:depth 2})
                (gcp.storage/discover :schema :gcp.storage/client {:depth 2})
                (gcp.global/get-schema :gcp.storage/BucketLockRetentionPolicy)
                (gcp.global/explain :gcp.storage/BucketLockRetentionPolicy <args>)
  Dev Knowledge API (if gcp/developer-knowledge is on classpath):
                (gcp.developer-knowledge/search-document-chunks
                  {:query \"lock-retention-policy\"
                   :filter \"uri = \\\"https://docs.cloud.google.com/storage/*\\\"\"})"
  [& args]
  (core/execute! (core/->LockRetentionPolicy (vec args))))

(defn move-blob
  "Invokes gcp.storage/move-blob.

Preferred:
  (gcp.storage/move-blob {:request {}})

Arities:
  1 arg:
    (gcp.storage/move-blob <cmd>)
    (gcp.storage/move-blob <request>)
  2 args:
    (gcp.storage/move-blob <client> <request>)

Parameters:
  <client>  :gcp.storage/client — A Storage client instance, StorageOptions map/instance, or nil for the default client.
  <cmd>     :gcp.storage/BlobMove — {:op {:= :gcp.storage/BlobMove} (opt), :request :gcp.storage/Storage.MoveBlobRequest (req), :storage :gcp.storage/client (opt)}
  <request> :gcp.storage/Storage.MoveBlobRequest — A class to contain all information needed for a Google Cloud Storage Object Move.

See Also:
  Validate:     (gcp.storage/discover :validate 'move-blob [...])
  Schemas:      (gcp.storage/discover :schema :gcp.storage/BlobMove {:depth 2})
                (gcp.storage/discover :schema :gcp.storage/Storage.MoveBlobRequest {:depth 2})
                (gcp.storage/discover :schema :gcp.storage/client {:depth 2})
                (gcp.global/get-schema :gcp.storage/BlobMove)
                (gcp.global/explain :gcp.storage/BlobMove <args>)
  Dev Knowledge API (if gcp/developer-knowledge is on classpath):
                (gcp.developer-knowledge/search-document-chunks
                  {:query \"move-blob\"
                   :filter \"uri = \\\"https://docs.cloud.google.com/storage/*\\\"\"})"
  [& args]
  (core/execute! (core/->BlobMove (vec args))))

(defn read-blob
  "Invokes gcp.storage/read-blob.

Arities:
  1 arg:
    (gcp.storage/read-blob <cmd>)
    (gcp.storage/read-blob <blobId>)
  2 args:
    (gcp.storage/read-blob <bucket> <name>)
    (gcp.storage/read-blob <blobId> <opts>)
    (gcp.storage/read-blob <client> <blobId>)
  3 args:
    (gcp.storage/read-blob <client> <bucket> <name>)
    (gcp.storage/read-blob <bucket> <name> <opts>)
    (gcp.storage/read-blob <client> <blobId> <opts>)
  4 args:
    (gcp.storage/read-blob <client> <bucket> <name> <opts>)

Parameters:
  <blobId> :gcp.storage/BlobId — Google Storage Object identifier.
  <bucket> :gcp.storage/bucket-name — A Cloud Storage bucket name (non-empty string without '/').
  <client> :gcp.storage/client — A Storage client instance, StorageOptions map/instance, or nil for the default client.
  <cmd>    :gcp.storage/BlobRead — {:blobId :gcp.storage/BlobId (req), :op {:= :gcp.storage/BlobRead} (opt), :opts :gcp.storage/Storage.BlobSourceOption (opt), :storage :gcp.storage/client (opt)}
  <name>   :non-empty-string — Non-empty string.
  <opts>   :gcp.storage/Storage.BlobSourceOption — Class for specifying blob source options.
             :decryptionKey              \"not an instance of java.security.Key\" (opt) — Returns an option to set a customer-supplied AES256 key for server-side encryption of the blob.
             :extraHeaders               {map-of simple-keyword? | :string :string} (opt) — A set of extra headers to be set for all requests performed within the scope of the operation this option is passed to (a get, read, resumable upload etc).
             :generationMatch            :boolean (opt) — Returns an option for blob's data generation match.
             :generationNotMatch         :int (opt) — Returns an option for blob's data generation mismatch.
             :metagenerationMatch        :int (opt) — Returns an option for blob's metageneration match.
             :metagenerationNotMatch     :int (opt) — Returns an option for blob's metageneration mismatch.
             :shouldReturnRawInputStream :boolean (opt) — Returns an option for whether the request should return the raw input stream, instead of automatically decompressing the content.
             :userProject                :string (opt) — Returns an option for blob's billing user project.

See Also:
  Validate:     (gcp.storage/discover :validate 'read-blob [...])
  Schemas:      (gcp.storage/discover :schema :gcp.storage/BlobId {:depth 2})
                (gcp.storage/discover :schema :gcp.storage/BlobRead {:depth 2})
                (gcp.storage/discover :schema :gcp.storage/Storage.BlobSourceOption {:depth 2})
                (gcp.storage/discover :schema :gcp.storage/bucket-name {:depth 2})
                (gcp.storage/discover :schema :gcp.storage/client {:depth 2})
                (gcp.global/get-schema :gcp.storage/BlobRead)
                (gcp.global/explain :gcp.storage/BlobRead <args>)
  Dev Knowledge API (if gcp/developer-knowledge is on classpath):
                (gcp.developer-knowledge/search-document-chunks
                  {:query \"read-blob\"
                   :filter \"uri = \\\"https://docs.cloud.google.com/storage/*\\\"\"})"
  [& args]
  (core/execute! (core/->BlobRead (vec args))))

(defn reader
  "Invokes gcp.storage/reader.

Arities:
  1 arg:
    (gcp.storage/reader <cmd>)
    (gcp.storage/reader <blobId>)
  2 args:
    (gcp.storage/reader <bucket> <name>)
    (gcp.storage/reader <blobId> <opts>)
    (gcp.storage/reader <client> <blobId>)
  3 args:
    (gcp.storage/reader <client> <bucket> <name>)
    (gcp.storage/reader <bucket> <name> <opts>)
    (gcp.storage/reader <client> <blobId> <opts>)
  4 args:
    (gcp.storage/reader <client> <bucket> <name> <opts>)

Parameters:
  <blobId> :gcp.storage/BlobId — Google Storage Object identifier.
  <bucket> :gcp.storage/bucket-name — A Cloud Storage bucket name (non-empty string without '/').
  <client> :gcp.storage/client — A Storage client instance, StorageOptions map/instance, or nil for the default client.
  <cmd>    :gcp.storage/BlobReader — {:blobId :gcp.storage/BlobId (req), :op {:= :gcp.storage/BlobReader} (opt), :opts :gcp.storage/Storage.BlobSourceOption (opt), :storage :gcp.storage/client (opt)}
  <name>   :non-empty-string — Non-empty string.
  <opts>   :gcp.storage/Storage.BlobSourceOption — Class for specifying blob source options.
             :decryptionKey              \"not an instance of java.security.Key\" (opt) — Returns an option to set a customer-supplied AES256 key for server-side encryption of the blob.
             :extraHeaders               {map-of simple-keyword? | :string :string} (opt) — A set of extra headers to be set for all requests performed within the scope of the operation this option is passed to (a get, read, resumable upload etc).
             :generationMatch            :boolean (opt) — Returns an option for blob's data generation match.
             :generationNotMatch         :int (opt) — Returns an option for blob's data generation mismatch.
             :metagenerationMatch        :int (opt) — Returns an option for blob's metageneration match.
             :metagenerationNotMatch     :int (opt) — Returns an option for blob's metageneration mismatch.
             :shouldReturnRawInputStream :boolean (opt) — Returns an option for whether the request should return the raw input stream, instead of automatically decompressing the content.
             :userProject                :string (opt) — Returns an option for blob's billing user project.

See Also:
  Validate:     (gcp.storage/discover :validate 'reader [...])
  Schemas:      (gcp.storage/discover :schema :gcp.storage/BlobId {:depth 2})
                (gcp.storage/discover :schema :gcp.storage/BlobReader {:depth 2})
                (gcp.storage/discover :schema :gcp.storage/Storage.BlobSourceOption {:depth 2})
                (gcp.storage/discover :schema :gcp.storage/bucket-name {:depth 2})
                (gcp.storage/discover :schema :gcp.storage/client {:depth 2})
                (gcp.global/get-schema :gcp.storage/BlobReader)
                (gcp.global/explain :gcp.storage/BlobReader <args>)
  Dev Knowledge API (if gcp/developer-knowledge is on classpath):
                (gcp.developer-knowledge/search-document-chunks
                  {:query \"reader\"
                   :filter \"uri = \\\"https://docs.cloud.google.com/storage/*\\\"\"})"
  [& args]
  (core/execute! (core/->BlobReader (vec args))))

(defn restore-blob
  "Invokes gcp.storage/restore-blob.

Arities:
  1 arg:
    (gcp.storage/restore-blob <cmd>)
    (gcp.storage/restore-blob <blobId>)
  2 args:
    (gcp.storage/restore-blob <blobId> <opts>)
    (gcp.storage/restore-blob <client> <blobId>)
  3 args:
    (gcp.storage/restore-blob <client> <blobId> <opts>)

Parameters:
  <blobId> :gcp.storage/BlobId — Google Storage Object identifier.
  <client> :gcp.storage/client — A Storage client instance, StorageOptions map/instance, or nil for the default client.
  <cmd>    :gcp.storage/BlobRestore — {:blobId :gcp.storage/BlobId (req), :op {:= :gcp.storage/BlobRestore} (opt), :opts :gcp.storage/Storage.BlobRestoreOption (opt), :storage :gcp.storage/client (opt)}
  <opts>   :gcp.storage/Storage.BlobRestoreOption — Class for specifying blob restore options *
             :copySourceAcl          :boolean (opt) — Returns an option for whether the restored object should copy the access controls of the source object.
             :extraHeaders           {map-of simple-keyword? | :string :string} (opt) — A set of extra headers to be set for all requests performed within the scope of the operation this option is passed to (a get, read, resumable upload etc).
             :generationMatch        :int (opt) — Returns an option for blob's data generation match.
             :generationNotMatch     :int (opt) — Returns an option for blob's data generation mismatch.
             :metagenerationMatch    :int (opt) — Returns an option for blob's metageneration match.
             :metagenerationNotMatch :int (opt) — Returns an option for blob's metageneration mismatch.

See Also:
  Validate:     (gcp.storage/discover :validate 'restore-blob [...])
  Schemas:      (gcp.storage/discover :schema :gcp.storage/BlobId {:depth 2})
                (gcp.storage/discover :schema :gcp.storage/BlobRestore {:depth 2})
                (gcp.storage/discover :schema :gcp.storage/Storage.BlobRestoreOption {:depth 2})
                (gcp.storage/discover :schema :gcp.storage/client {:depth 2})
                (gcp.global/get-schema :gcp.storage/BlobRestore)
                (gcp.global/explain :gcp.storage/BlobRestore <args>)
  Dev Knowledge API (if gcp/developer-knowledge is on classpath):
                (gcp.developer-knowledge/search-document-chunks
                  {:query \"restore-blob\"
                   :filter \"uri = \\\"https://docs.cloud.google.com/storage/*\\\"\"})"
  [& args]
  (core/execute! (core/->BlobRestore (vec args))))

(defn set-iam-policy
  "Invokes gcp.storage/set-iam-policy.

Arities:
  1 arg:
    (gcp.storage/set-iam-policy <cmd>)
  2 args:
    (gcp.storage/set-iam-policy <bucket> <policy>)
  3 args:
    (gcp.storage/set-iam-policy <bucket> <policy> <opts>)
    (gcp.storage/set-iam-policy <client> <bucket> <policy>)
  4 args:
    (gcp.storage/set-iam-policy <client> <bucket> <policy> <opts>)

Parameters:
  <bucket> :gcp.storage/bucket-name — A Cloud Storage bucket name (non-empty string without '/').
  <client> :gcp.storage/client — A Storage client instance, StorageOptions map/instance, or nil for the default client.
  <cmd>    :gcp.storage/IamPolicySet — {:bucket :gcp.storage/bucket-name (req), :op {:= :gcp.storage/IamPolicySet} (opt), :opts :gcp.storage/Storage.BucketSourceOption (opt), :policy :gcp.foreign.com.google.cloud/Policy (req), :storage :gcp.storage/client (opt)}
  <opts>   :gcp.storage/Storage.BucketSourceOption — Class for specifying bucket source options.
             :extraHeaders           {map-of simple-keyword? | :string :string} (opt) — A set of extra headers to be set for all requests performed within the scope of the operation this option is passed to (a get, read, resumable upload etc).
             :metagenerationMatch    :int (opt) — Returns an option for bucket's metageneration match.
             :metagenerationNotMatch :int (opt) — Returns an option for bucket's metageneration mismatch.
             :requestedPolicyVersion :int (opt)
             :userProject            :string (opt) — Returns an option for bucket's billing user project.
  <policy> :gcp.foreign.com.google.cloud/Policy — Class for Identity and Access Management (IAM) policies.

See Also:
  Validate:     (gcp.storage/discover :validate 'set-iam-policy [...])
  Schemas:      (gcp.storage/discover :schema :gcp.foreign.com.google.cloud/Policy {:depth 2})
                (gcp.storage/discover :schema :gcp.storage/IamPolicySet {:depth 2})
                (gcp.storage/discover :schema :gcp.storage/Storage.BucketSourceOption {:depth 2})
                (gcp.storage/discover :schema :gcp.storage/bucket-name {:depth 2})
                (gcp.storage/discover :schema :gcp.storage/client {:depth 2})
                (gcp.global/get-schema :gcp.storage/IamPolicySet)
                (gcp.global/explain :gcp.storage/IamPolicySet <args>)
  Dev Knowledge API (if gcp/developer-knowledge is on classpath):
                (gcp.developer-knowledge/search-document-chunks
                  {:query \"set-iam-policy\"
                   :filter \"uri = \\\"https://docs.cloud.google.com/storage/*\\\"\"})"
  [& args]
  (core/execute! (core/->IamPolicySet (vec args))))

(defn sign-blob-url
  "Invokes gcp.storage/sign-blob-url.

Arities:
  1 arg:
    (gcp.storage/sign-blob-url <cmd>)
  3 args:
    (gcp.storage/sign-blob-url <blobInfo> <duration> <unit>)
  4 args:
    (gcp.storage/sign-blob-url <client> <blobInfo> <duration> <unit>)
    (gcp.storage/sign-blob-url <blobInfo> <duration> <unit> <opts>)
  5 args:
    (gcp.storage/sign-blob-url <client> <blobInfo> <duration> <unit> <opts>)

Parameters:
  <blobInfo> :gcp.storage/BlobInfo — Information about an object in Google Cloud Storage.
  <client>   :gcp.storage/client — A Storage client instance, StorageOptions map/instance, or nil for the default client.
  <cmd>      :gcp.storage/BlobSignUrl — {:blobInfo :gcp.storage/BlobInfo (req), :duration :int (req), :op {:= :gcp.storage/BlobSignUrl} (opt), :opts :gcp.storage/Storage.SignUrlOption (opt), :storage :gcp.storage/client (opt), :unit \"not an instance of java.util.concurrent.TimeUnit\" (req)}
  <duration> :int
  <opts>     :gcp.storage/Storage.SignUrlOption — Class for specifying signed URL options.
               :httpMethod              enum \"GET\" | \"HEAD\" | \"PUT\" | \"POST\" | \"DELETE\" | \"OPTIONS\" (opt) — The HTTP method to be used with the signed URL.
               :signWith                :gcp.foreign.com.google.auth/ServiceAccountSigner (opt) — Provides a service account signer to sign the URL.
               :withBucketBoundHostname :string (opt) — Use a bucket-bound hostname, which replaces the storage.googleapis.com host with the name of a CNAME bucket, e.g.
               :withContentType         :boolean (opt) — Use it if signature should include the blob's content-type.
               :withExtHeaders          {map-of simple-keyword? | :string :string} (opt) — Use it if signature should include the blob's canonicalized extended headers.
               :withHostName            :string (opt) — Use a different host name than the default host name 'storage.googleapis.com'.
               :withMd5                 :boolean (opt) — Use it if signature should include the blob's md5.
               :withPathStyle           :boolean (opt) — Generates a path-style URL, which places the bucket name in the path portion of the URL instead of in the hostname, e.g 'https://storage.googleapis.com/mybucket/...'.
               :withQueryParams         {map-of simple-keyword? | :string :string} (opt) — Use if the URL should contain additional query parameters.
               :withV2Signature         :boolean (opt) — Use if signature version should be V2.
               :withV4Signature         :boolean (opt) — Use if signature version should be V4.
               :withVirtualHostedStyle  :boolean (opt) — Use a virtual hosted-style hostname, which adds the bucket into the host portion of the URI rather than the path, e.g.
  <unit>     [:fn {:error/message \"not an instance of java.util.concurrent.TimeUnit\", :gcp/outer-type :scalar} (fn [v] (instance? java.util.concurrent.TimeUnit v))]

See Also:
  Validate:     (gcp.storage/discover :validate 'sign-blob-url [...])
  Schemas:      (gcp.storage/discover :schema :gcp.storage/BlobInfo {:depth 2})
                (gcp.storage/discover :schema :gcp.storage/BlobSignUrl {:depth 2})
                (gcp.storage/discover :schema :gcp.storage/Storage.SignUrlOption {:depth 2})
                (gcp.storage/discover :schema :gcp.storage/client {:depth 2})
                (gcp.global/get-schema :gcp.storage/BlobSignUrl)
                (gcp.global/explain :gcp.storage/BlobSignUrl <args>)
  Dev Knowledge API (if gcp/developer-knowledge is on classpath):
                (gcp.developer-knowledge/search-document-chunks
                  {:query \"sign-blob-url\"
                   :filter \"uri = \\\"https://docs.cloud.google.com/storage/*\\\"\"})"
  [& args]
  (core/execute! (core/->BlobSignUrl (vec args))))

(defn sign-post-policy-v4
  "Invokes gcp.storage/sign-post-policy-v4.

Arities:
  1 arg:
    (gcp.storage/sign-post-policy-v4 <cmd>)
  3 args:
    (gcp.storage/sign-post-policy-v4 <blobInfo> <duration> <unit>)
  4 args:
    (gcp.storage/sign-post-policy-v4 <client> <blobInfo> <duration> <unit>)
    (gcp.storage/sign-post-policy-v4 <blobInfo> <duration> <unit> <fields>)
    (gcp.storage/sign-post-policy-v4 <blobInfo> <duration> <unit> <conditions>)
    (gcp.storage/sign-post-policy-v4 <blobInfo> <duration> <unit> <opts>)
  5 args:
    (gcp.storage/sign-post-policy-v4 <client> <blobInfo> <duration> <unit> <fields>)
    (gcp.storage/sign-post-policy-v4 <client> <blobInfo> <duration> <unit> <conditions>)
    (gcp.storage/sign-post-policy-v4 <client> <blobInfo> <duration> <unit> <opts>)
    (gcp.storage/sign-post-policy-v4 <blobInfo> <duration> <unit> <fields> <conditions>)
    (gcp.storage/sign-post-policy-v4 <blobInfo> <duration> <unit> <fields> <opts>)
    (gcp.storage/sign-post-policy-v4 <blobInfo> <duration> <unit> <conditions> <opts>)
  6 args:
    (gcp.storage/sign-post-policy-v4 <client> <blobInfo> <duration> <unit> <fields> <conditions>)
    (gcp.storage/sign-post-policy-v4 <client> <blobInfo> <duration> <unit> <fields> <opts>)
    (gcp.storage/sign-post-policy-v4 <client> <blobInfo> <duration> <unit> <conditions> <opts>)
    (gcp.storage/sign-post-policy-v4 <blobInfo> <duration> <unit> <fields> <conditions> <opts>)
  7 args:
    (gcp.storage/sign-post-policy-v4 <client> <blobInfo> <duration> <unit> <fields> <conditions> <opts>)

Parameters:
  <blobInfo>   :gcp.storage/BlobInfo — Information about an object in Google Cloud Storage.
  <client>     :gcp.storage/client — A Storage client instance, StorageOptions map/instance, or nil for the default client.
  <cmd>        :gcp.storage/BlobSignPostPolicyV4 — {:blobInfo :gcp.storage/BlobInfo (req), :conditions :gcp.storage/PostPolicyV4.PostConditionsV4 (opt), :duration :int (req), :fields :gcp.storage/PostPolicyV4.PostFieldsV4 (opt), :op {:= :gcp.storage/BlobSignPostPolicyV4} (opt), :opts :gcp.storage/Storage.PostPolicyV4Option (opt), :storage :gcp.storage/client (opt), :unit :gcp.storage/time-unit (req)}
  <conditions> :gcp.storage/PostPolicyV4.PostConditionsV4
  <duration>   :int
  <fields>     :gcp.storage/PostPolicyV4.PostFieldsV4
  <opts>       :gcp.storage/Storage.PostPolicyV4Option — Class for specifying Post Policy V4 options.
                 :signWith                :gcp.foreign.com.google.auth/ServiceAccountSigner (opt) — Provides a service account signer to sign the policy.
                 :withBucketBoundHostname :string (opt) — Use a bucket-bound hostname, which replaces the storage.googleapis.com host with the name of a CNAME bucket, e.g.
                 :withPathStyle           :boolean (opt) — Generates a path-style URL, which places the bucket name in the path portion of the URL instead of in the hostname, e.g 'https://storage.googleapis.com/mybucket/...'.
                 :withVirtualHostedStyle  :boolean (opt) — Use a virtual hosted-style hostname, which adds the bucket into the host portion of the URI rather than the path, e.g.
  <unit>       :gcp.storage/time-unit

See Also:
  Validate:     (gcp.storage/discover :validate 'sign-post-policy-v4 [...])
  Schemas:      (gcp.storage/discover :schema :gcp.storage/BlobInfo {:depth 2})
                (gcp.storage/discover :schema :gcp.storage/BlobSignPostPolicyV4 {:depth 2})
                (gcp.storage/discover :schema :gcp.storage/PostPolicyV4.PostConditionsV4 {:depth 2})
                (gcp.storage/discover :schema :gcp.storage/PostPolicyV4.PostFieldsV4 {:depth 2})
                (gcp.storage/discover :schema :gcp.storage/Storage.PostPolicyV4Option {:depth 2})
                (gcp.storage/discover :schema :gcp.storage/client {:depth 2})
                (gcp.storage/discover :schema :gcp.storage/time-unit {:depth 2})
                (gcp.global/get-schema :gcp.storage/BlobSignPostPolicyV4)
                (gcp.global/explain :gcp.storage/BlobSignPostPolicyV4 <args>)
  Dev Knowledge API (if gcp/developer-knowledge is on classpath):
                (gcp.developer-knowledge/search-document-chunks
                  {:query \"sign-post-policy-v4\"
                   :filter \"uri = \\\"https://docs.cloud.google.com/storage/*\\\"\"})"
  [& args]
  (core/execute! (core/->BlobSignPostPolicyV4 (vec args))))

(defn test-iam-permissions
  "Invokes gcp.storage/test-iam-permissions.

Arities:
  1 arg:
    (gcp.storage/test-iam-permissions <cmd>)
  2 args:
    (gcp.storage/test-iam-permissions <bucket> <permissions>)
  3 args:
    (gcp.storage/test-iam-permissions <bucket> <permissions> <opts>)
    (gcp.storage/test-iam-permissions <client> <bucket> <permissions>)
  4 args:
    (gcp.storage/test-iam-permissions <client> <bucket> <permissions> <opts>)

Parameters:
  <bucket>      :gcp.storage/bucket-name — A Cloud Storage bucket name (non-empty string without '/').
  <client>      :gcp.storage/client — A Storage client instance, StorageOptions map/instance, or nil for the default client.
  <cmd>         :gcp.storage/IamPermissionsTest — {:bucket :gcp.storage/bucket-name (req), :op {:= :gcp.storage/IamPermissionsTest} (opt), :opts :gcp.storage/Storage.BucketSourceOption (opt), :permissions [:sequential :string] (req), :storage :gcp.storage/client (opt)}
  <opts>        :gcp.storage/Storage.BucketSourceOption — Class for specifying bucket source options.
                  :extraHeaders           {map-of simple-keyword? | :string :string} (opt) — A set of extra headers to be set for all requests performed within the scope of the operation this option is passed to (a get, read, resumable upload etc).
                  :metagenerationMatch    :int (opt) — Returns an option for bucket's metageneration match.
                  :metagenerationNotMatch :int (opt) — Returns an option for bucket's metageneration mismatch.
                  :requestedPolicyVersion :int (opt)
                  :userProject            :string (opt) — Returns an option for bucket's billing user project.
  <permissions> [:string ...]

See Also:
  Validate:     (gcp.storage/discover :validate 'test-iam-permissions [...])
  Schemas:      (gcp.storage/discover :schema :gcp.storage/IamPermissionsTest {:depth 2})
                (gcp.storage/discover :schema :gcp.storage/Storage.BucketSourceOption {:depth 2})
                (gcp.storage/discover :schema :gcp.storage/bucket-name {:depth 2})
                (gcp.storage/discover :schema :gcp.storage/client {:depth 2})
                (gcp.global/get-schema :gcp.storage/IamPermissionsTest)
                (gcp.global/explain :gcp.storage/IamPermissionsTest <args>)
  Dev Knowledge API (if gcp/developer-knowledge is on classpath):
                (gcp.developer-knowledge/search-document-chunks
                  {:query \"test-iam-permissions\"
                   :filter \"uri = \\\"https://docs.cloud.google.com/storage/*\\\"\"})"
  [& args]
  (core/execute! (core/->IamPermissionsTest (vec args))))

(defn update-acl
  "Invokes gcp.storage/update-acl.

Arities:
  1 arg:
    (gcp.storage/update-acl <cmd>)
  2 args:
    (gcp.storage/update-acl <blobId> <acl>)
    (gcp.storage/update-acl <bucket> <acl>)
  3 args:
    (gcp.storage/update-acl <client> <blobId> <acl>)
    (gcp.storage/update-acl <client> <bucket> <acl>)
    (gcp.storage/update-acl <bucket> <acl> <opts>)
  4 args:
    (gcp.storage/update-acl <client> <bucket> <acl> <opts>)

Parameters:
  <acl>    :gcp.storage/Acl — Access Control List for buckets or blobs.
  <blobId> :gcp.storage/BlobId — Google Storage Object identifier.
  <bucket> :gcp.storage/bucket-name — A Cloud Storage bucket name (non-empty string without '/').
  <client> :gcp.storage/client — A Storage client instance, StorageOptions map/instance, or nil for the default client.
  <cmd>    :gcp.storage/AclUpdate
  <opts>   :gcp.storage/Storage.BucketSourceOption — Class for specifying bucket source options.
             :extraHeaders           {map-of simple-keyword? | :string :string} (opt) — A set of extra headers to be set for all requests performed within the scope of the operation this option is passed to (a get, read, resumable upload etc).
             :metagenerationMatch    :int (opt) — Returns an option for bucket's metageneration match.
             :metagenerationNotMatch :int (opt) — Returns an option for bucket's metageneration mismatch.
             :requestedPolicyVersion :int (opt)
             :userProject            :string (opt) — Returns an option for bucket's billing user project.

See Also:
  Validate:     (gcp.storage/discover :validate 'update-acl [...])
  Schemas:      (gcp.storage/discover :schema :gcp.storage/Acl {:depth 2})
                (gcp.storage/discover :schema :gcp.storage/AclUpdate {:depth 2})
                (gcp.storage/discover :schema :gcp.storage/BlobId {:depth 2})
                (gcp.storage/discover :schema :gcp.storage/Storage.BucketSourceOption {:depth 2})
                (gcp.storage/discover :schema :gcp.storage/bucket-name {:depth 2})
                (gcp.storage/discover :schema :gcp.storage/client {:depth 2})
                (gcp.global/get-schema :gcp.storage/AclUpdate)
                (gcp.global/explain :gcp.storage/AclUpdate <args>)
  Dev Knowledge API (if gcp/developer-knowledge is on classpath):
                (gcp.developer-knowledge/search-document-chunks
                  {:query \"update-acl\"
                   :filter \"uri = \\\"https://docs.cloud.google.com/storage/*\\\"\"})"
  [& args]
  (core/execute! (core/->AclUpdate (vec args))))

(defn update-blob
  "Invokes gcp.storage/update-blob.

Arities:
  1 arg:
    (gcp.storage/update-blob <cmd>)
    (gcp.storage/update-blob <blobInfo>)
  2 args:
    (gcp.storage/update-blob <blobInfo> <opts>)
    (gcp.storage/update-blob <client> <blobInfo>)
  3 args:
    (gcp.storage/update-blob <client> <blobInfo> <opts>)

Parameters:
  <blobInfo> :gcp.storage/BlobInfo — Information about an object in Google Cloud Storage.
  <client>   :gcp.storage/client — A Storage client instance, StorageOptions map/instance, or nil for the default client.
  <cmd>      :gcp.storage/BlobUpdate — {:blobInfo :gcp.storage/BlobInfo (req), :op {:= :gcp.storage/BlobUpdate} (opt), :opts :gcp.storage/Storage.BlobTargetOption (opt), :storage :gcp.storage/client (opt)}
  <opts>     :gcp.storage/Storage.BlobTargetOption — Class for specifying blob target options.
               :detectContentType         :boolean (opt) — Returns an option for detecting content type.
               :disableGzipContent        :boolean (opt) — Returns an option for blob's data disabledGzipContent.
               :doesNotExist              :boolean (opt) — Returns an option that causes an operation to succeed only if the target blob does not exist.
               :encryptionKey             \"not an instance of java.security.Key\" (opt) — Returns an option to set a customer-supplied AES256 key for server-side encryption of the blob.
               :extraHeaders              {map-of simple-keyword? | :string :string} (opt) — A set of extra headers to be set for all requests performed within the scope of the operation this option is passed to (a get, read, resumable upload etc).
               :generationMatch           :boolean (opt) — Returns an option for blob's data generation match.
               :generationNotMatch        :boolean (opt) — Returns an option for blob's data generation mismatch.
               :kmsKeyName                :string (opt) — Returns an option to set a customer-managed key for server-side encryption of the blob.
               :metagenerationMatch       :boolean (opt) — Returns an option for blob's metageneration match.
               :metagenerationNotMatch    :boolean (opt) — Returns an option for blob's metageneration mismatch.
               :overrideUnlockedRetention :boolean (opt) — Returns an option for overriding an Unlocked Retention policy.
               :predefinedAcl             enum \"AUTHENTICATED_READ\" | \"ALL_AUTHENTICATED_USERS\" | \"PRIVATE\" | \"PROJECT_PRIVATE\" | \"PUBLIC_READ\" | \"PUBLIC_READ_WRITE\" | \"BUCKET_OWNER_READ\" | \"BUCKET_OWNER_FULL_CONTROL\" (opt) — Returns an option for specifying blob's predefined ACL configuration.
               :userProject               :string (opt) — Returns an option for blob's billing user project.

See Also:
  Validate:     (gcp.storage/discover :validate 'update-blob [...])
  Schemas:      (gcp.storage/discover :schema :gcp.storage/BlobInfo {:depth 2})
                (gcp.storage/discover :schema :gcp.storage/BlobUpdate {:depth 2})
                (gcp.storage/discover :schema :gcp.storage/Storage.BlobTargetOption {:depth 2})
                (gcp.storage/discover :schema :gcp.storage/client {:depth 2})
                (gcp.global/get-schema :gcp.storage/BlobUpdate)
                (gcp.global/explain :gcp.storage/BlobUpdate <args>)
  Dev Knowledge API (if gcp/developer-knowledge is on classpath):
                (gcp.developer-knowledge/search-document-chunks
                  {:query \"update-blob\"
                   :filter \"uri = \\\"https://docs.cloud.google.com/storage/*\\\"\"})"
  [& args]
  (core/execute! (core/->BlobUpdate (vec args))))

(defn update-bucket
  "Invokes gcp.storage/update-bucket.

Preferred:
  (gcp.storage/update-bucket {:bucketInfo {:name \"example\"}})

Arities:
  1 arg:
    (gcp.storage/update-bucket <cmd>)
    (gcp.storage/update-bucket <bucketInfo>)
  2 args:
    (gcp.storage/update-bucket <bucketInfo> <opts>)
    (gcp.storage/update-bucket <client> <bucketInfo>)
  3 args:
    (gcp.storage/update-bucket <client> <bucketInfo> <opts>)

Parameters:
  <bucketInfo> :gcp.storage/BucketInfo — Google Storage bucket metadata; Terminology
  <client>     :gcp.storage/client — A Storage client instance, StorageOptions map/instance, or nil for the default client.
  <cmd>        :gcp.storage/BucketUpdate — {:bucketInfo :gcp.storage/BucketInfo (req), :op {:= :gcp.storage/BucketUpdate} (opt), :opts :gcp.storage/Storage.BucketTargetOption (opt), :storage :gcp.storage/client (opt)}
  <opts>       :gcp.storage/Storage.BucketTargetOption — Class for specifying bucket target options.
                 :enableObjectRetention      :boolean (opt) — Returns an option for enabling Object Retention on this bucket.
                 :extraHeaders               {map-of simple-keyword? | :string :string} (opt) — A set of extra headers to be set for all requests performed within the scope of the operation this option is passed to (a get, read, resumable upload etc).
                 :metagenerationMatch        :boolean (opt) — Returns an option for bucket's metageneration match.
                 :metagenerationNotMatch     :boolean (opt) — Returns an option for bucket's metageneration mismatch.
                 :predefinedAcl              enum \"AUTHENTICATED_READ\" | \"ALL_AUTHENTICATED_USERS\" | \"PRIVATE\" | \"PROJECT_PRIVATE\" | \"PUBLIC_READ\" | \"PUBLIC_READ_WRITE\" | \"BUCKET_OWNER_READ\" | \"BUCKET_OWNER_FULL_CONTROL\" (opt) — Returns an option for specifying bucket's predefined ACL configuration.
                 :predefinedDefaultObjectAcl enum \"AUTHENTICATED_READ\" | \"ALL_AUTHENTICATED_USERS\" | \"PRIVATE\" | \"PROJECT_PRIVATE\" | \"PUBLIC_READ\" | \"PUBLIC_READ_WRITE\" | \"BUCKET_OWNER_READ\" | \"BUCKET_OWNER_FULL_CONTROL\" (opt) — Returns an option for specifying bucket's default ACL configuration for blobs.
                 :projection                 :string (opt) — Returns an option to define the projection in the API request.
                 :userProject                :string (opt) — Returns an option to define the billing user project.

See Also:
  Validate:     (gcp.storage/discover :validate 'update-bucket [...])
  Schemas:      (gcp.storage/discover :schema :gcp.storage/BucketInfo {:depth 2})
                (gcp.storage/discover :schema :gcp.storage/BucketUpdate {:depth 2})
                (gcp.storage/discover :schema :gcp.storage/Storage.BucketTargetOption {:depth 2})
                (gcp.storage/discover :schema :gcp.storage/client {:depth 2})
                (gcp.global/get-schema :gcp.storage/BucketUpdate)
                (gcp.global/explain :gcp.storage/BucketUpdate <args>)
  Dev Knowledge API (if gcp/developer-knowledge is on classpath):
                (gcp.developer-knowledge/search-document-chunks
                  {:query \"update-bucket\"
                   :filter \"uri = \\\"https://docs.cloud.google.com/storage/*\\\"\"})"
  [& args]
  (core/execute! (core/->BucketUpdate (vec args))))

(defn update-default-acl
  "Invokes gcp.storage/update-default-acl.

Arities:
  1 arg:
    (gcp.storage/update-default-acl <cmd>)
  2 args:
    (gcp.storage/update-default-acl <bucket> <acl>)
  3 args:
    (gcp.storage/update-default-acl <client> <bucket> <acl>)

Parameters:
  <acl>    :gcp.storage/Acl — Access Control List for buckets or blobs.
  <bucket> :gcp.storage/bucket-name — A Cloud Storage bucket name (non-empty string without '/').
  <client> :gcp.storage/client — A Storage client instance, StorageOptions map/instance, or nil for the default client.
  <cmd>    :gcp.storage/DefaultAclUpdate — {:acl :gcp.storage/Acl (req), :bucket :gcp.storage/bucket-name (req), :op {:= :gcp.storage/DefaultAclUpdate} (opt), :storage :gcp.storage/client (opt)}

See Also:
  Validate:     (gcp.storage/discover :validate 'update-default-acl [...])
  Schemas:      (gcp.storage/discover :schema :gcp.storage/Acl {:depth 2})
                (gcp.storage/discover :schema :gcp.storage/DefaultAclUpdate {:depth 2})
                (gcp.storage/discover :schema :gcp.storage/bucket-name {:depth 2})
                (gcp.storage/discover :schema :gcp.storage/client {:depth 2})
                (gcp.global/get-schema :gcp.storage/DefaultAclUpdate)
                (gcp.global/explain :gcp.storage/DefaultAclUpdate <args>)
  Dev Knowledge API (if gcp/developer-knowledge is on classpath):
                (gcp.developer-knowledge/search-document-chunks
                  {:query \"update-default-acl\"
                   :filter \"uri = \\\"https://docs.cloud.google.com/storage/*\\\"\"})"
  [& args]
  (core/execute! (core/->DefaultAclUpdate (vec args))))

(defn update-hmac-key
  "Invokes gcp.storage/update-hmac-key.

Arities:
  1 arg:
    (gcp.storage/update-hmac-key <cmd>)
  2 args:
    (gcp.storage/update-hmac-key <hmacKeyMetadata> <state>)
  3 args:
    (gcp.storage/update-hmac-key <hmacKeyMetadata> <state> <opts>)
    (gcp.storage/update-hmac-key <client> <hmacKeyMetadata> <state>)
  4 args:
    (gcp.storage/update-hmac-key <client> <hmacKeyMetadata> <state> <opts>)

Parameters:
  <client>          :gcp.storage/client — A Storage client instance, StorageOptions map/instance, or nil for the default client.
  <cmd>             :gcp.storage/HmacKeyUpdate — {:hmacKeyMetadata :gcp.storage/HmacKey.HmacKeyMetadata (req), :op {:= :gcp.storage/HmacKeyUpdate} (opt), :opts :gcp.storage/Storage.UpdateHmacKeyOption (opt), :state :gcp.storage/HmacKey.HmacKeyState (req), :storage :gcp.storage/client (opt)}
  <hmacKeyMetadata> :gcp.storage/HmacKey.HmacKeyMetadata — The metadata for a service account HMAC key.
  <opts>            :gcp.storage/Storage.UpdateHmacKeyOption — Class for specifying updateHmacKey options
                      :extraHeaders {map-of simple-keyword? | :string :string} (opt) — A set of extra headers to be set for all requests performed within the scope of the operation this option is passed to (a get, read, resumable upload etc).
                      :userProject  :string (opt) — Returns an option to specify the project to be billed for this request.
  <state>           :gcp.storage/HmacKey.HmacKeyState

See Also:
  Validate:     (gcp.storage/discover :validate 'update-hmac-key [...])
  Schemas:      (gcp.storage/discover :schema :gcp.storage/HmacKey.HmacKeyMetadata {:depth 2})
                (gcp.storage/discover :schema :gcp.storage/HmacKey.HmacKeyState {:depth 2})
                (gcp.storage/discover :schema :gcp.storage/HmacKeyUpdate {:depth 2})
                (gcp.storage/discover :schema :gcp.storage/Storage.UpdateHmacKeyOption {:depth 2})
                (gcp.storage/discover :schema :gcp.storage/client {:depth 2})
                (gcp.global/get-schema :gcp.storage/HmacKeyUpdate)
                (gcp.global/explain :gcp.storage/HmacKeyUpdate <args>)
  Dev Knowledge API (if gcp/developer-knowledge is on classpath):
                (gcp.developer-knowledge/search-document-chunks
                  {:query \"update-hmac-key\"
                   :filter \"uri = \\\"https://docs.cloud.google.com/storage/*\\\"\"})"
  [& args]
  (core/execute! (core/->HmacKeyUpdate (vec args))))

(defn update-many-blobs
  "Invokes gcp.storage/update-many-blobs.

Arities:
  1 arg:
    (gcp.storage/update-many-blobs <cmd>)
    (gcp.storage/update-many-blobs <blobInfos>)
  2 args:
    (gcp.storage/update-many-blobs <client> <blobInfos>)

Parameters:
  <blobInfos> [:gcp.storage/BlobInfo ...]
  <client>    :gcp.storage/client — A Storage client instance, StorageOptions map/instance, or nil for the default client.
  <cmd>       :gcp.storage/BlobUpdateMany — {:blobInfos [:sequential :gcp.storage/BlobInfo] (req), :op {:= :gcp.storage/BlobUpdateMany} (opt), :storage :gcp.storage/client (opt)}

See Also:
  Validate:     (gcp.storage/discover :validate 'update-many-blobs [...])
  Schemas:      (gcp.storage/discover :schema :gcp.storage/BlobUpdateMany {:depth 2})
                (gcp.storage/discover :schema :gcp.storage/client {:depth 2})
                (gcp.global/get-schema :gcp.storage/BlobUpdateMany)
                (gcp.global/explain :gcp.storage/BlobUpdateMany <args>)
  Dev Knowledge API (if gcp/developer-knowledge is on classpath):
                (gcp.developer-knowledge/search-document-chunks
                  {:query \"update-many-blobs\"
                   :filter \"uri = \\\"https://docs.cloud.google.com/storage/*\\\"\"})"
  [& args]
  (core/execute! (core/->BlobUpdateMany (vec args))))

(defn writer
  "Invokes gcp.storage/writer.

Arities:
  1 arg:
    (gcp.storage/writer <cmd>)
    (gcp.storage/writer <blobInfo>)
    (gcp.storage/writer <signedURL>)
  2 args:
    (gcp.storage/writer <blobInfo> <opts>)
    (gcp.storage/writer <client> <blobInfo>)
    (gcp.storage/writer <client> <signedURL>)
  3 args:
    (gcp.storage/writer <client> <blobInfo> <opts>)

Parameters:
  <blobInfo>  :gcp.storage/BlobInfo — Information about an object in Google Cloud Storage.
  <client>    :gcp.storage/client — A Storage client instance, StorageOptions map/instance, or nil for the default client.
  <cmd>       :gcp.storage/BlobWriter
  <opts>      :gcp.storage/Storage.BlobWriteOption — Class for specifying blob write options.
                :crc32cMatch            :boolean (opt) — Returns an option for blob's data CRC32C checksum match.
                :detectContentType      :boolean (opt) — Returns an option for detecting content type.
                :disableGzipContent     :boolean (opt) — Returns an option that signals automatic gzip compression should not be performed en route to the bucket.
                :doesNotExist           :boolean (opt) — Returns an option that causes an operation to succeed only if the target blob does not exist.
                :encryptionKey          \"not an instance of java.security.Key\" (opt) — Returns an option to set a customer-supplied AES256 key for server-side encryption of the blob.
                :expectedObjectSize     :int (opt) — Set a precondition on the number of bytes that GCS should expect for a resumable upload.
                :extraHeaders           {map-of simple-keyword? | :string :string} (opt) — A set of extra headers to be set for all requests performed within the scope of the operation this option is passed to (a get, read, resumable upload etc).
                :generationMatch        :boolean (opt) — Returns an option for blob's data generation match.
                :generationNotMatch     :boolean (opt) — Returns an option for blob's data generation mismatch.
                :kmsKeyName             :string (opt) — Returns an option to set a customer-managed KMS key for server-side encryption of the blob.
                :metagenerationMatch    :boolean (opt) — Returns an option for blob's metageneration match.
                :metagenerationNotMatch :boolean (opt) — Returns an option for blob's metageneration mismatch.
                :predefinedAcl          enum \"AUTHENTICATED_READ\" | \"ALL_AUTHENTICATED_USERS\" | \"PRIVATE\" | \"PROJECT_PRIVATE\" | \"PUBLIC_READ\" | \"PUBLIC_READ_WRITE\" | \"BUCKET_OWNER_READ\" | \"BUCKET_OWNER_FULL_CONTROL\" (opt) — Returns an option for specifying blob's predefined ACL configuration.
                :userProject            :string (opt) — Returns an option for blob's billing user project.
  <signedURL> :gcp.storage/signed-url — Signed URL as a java.net.URL or http(s) URL string.

See Also:
  Validate:     (gcp.storage/discover :validate 'writer [...])
  Schemas:      (gcp.storage/discover :schema :gcp.storage/BlobInfo {:depth 2})
                (gcp.storage/discover :schema :gcp.storage/BlobWriter {:depth 2})
                (gcp.storage/discover :schema :gcp.storage/Storage.BlobWriteOption {:depth 2})
                (gcp.storage/discover :schema :gcp.storage/client {:depth 2})
                (gcp.storage/discover :schema :gcp.storage/signed-url {:depth 2})
                (gcp.global/get-schema :gcp.storage/BlobWriter)
                (gcp.global/explain :gcp.storage/BlobWriter <args>)
  Dev Knowledge API (if gcp/developer-knowledge is on classpath):
                (gcp.developer-knowledge/search-document-chunks
                  {:query \"writer\"
                   :filter \"uri = \\\"https://docs.cloud.google.com/storage/*\\\"\"})"
  [& args]
  (core/execute! (core/->BlobWriter (vec args))))
