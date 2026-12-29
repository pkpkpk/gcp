;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.storage
  {:gcp.dev/facade-hash "2030ac6d-1265-5060-9c7c-3a9b70c6b01d"}
  (:require
   [gcp.storage.core :as core]
   [gcp.global :as g]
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
  "Group and execute multiple Storage operations (get, update, delete) in a single RPC batch request.

Semantics: Pure local · Update/Mutate

Preferred:
  (gcp.storage/batch [{:op :delete :blobId {:bucket \"my-bucket\" :name \"file.txt\"}}])
  (gcp.storage/batch {:projectId \"my-project-id\"} [{:op :get :blobId {:bucket \"my-bucket\" :name \"data.json\"}}])

Pitfalls:
  - Batch operations require blobId maps containing both :bucket and :name keys.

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

Returns:
  :any — StorageBatch handle when :ops is empty, otherwise vector of EDN BlobInfo or boolean results..

Examples:
  ;; Batch delete and get operations in a single RPC request
  (gcp.storage/batch [{:op :delete :blobId {:bucket \"my-bucket\" :name \"old.json\"}} {:op :get :blobId {:bucket \"my-bucket\" :name \"new.json\"}}])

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
  {:gcp/cmd :gcp.storage/Batch}
  ([]
   (g/check-return! (:returns core/Batch-command)
                    (core/execute! (core/->Batch []))))
  ([cmd]
   (g/check-return! (:returns core/Batch-command)
                    (core/execute! (core/->Batch [cmd]))))
  ([client ops]
   (g/check-return! (:returns core/Batch-command)
                    (core/execute! (core/->Batch [client ops])))))

(defn blob-appendable-upload
  "Creates a new appendable upload session (`BlobAppendableUpload`) for the specified blob metadata and options.

Semantics: Streaming · Create/Write

Preferred:
  (gcp.storage/blob-appendable-upload {:blobId {:bucket \"my-bucket\" :name \"my-blob\"}})
  (gcp.storage/blob-appendable-upload {:blobInfo {:blobId {:bucket \"my-bucket\" :name \"my-blob\"}} :opts {:doesNotExist true}})

Pitfalls:
  - This API is in preview and subject to breaking changes.
  - Each returned session writes an individual version; a new session must be created for each subsequent version.
  - If the object exists and is in an appendable state, specify its generation in `:blobId` (`:generation`) to enable takeover.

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

Returns:
  handle com.google.cloud.storage.BlobAppendableUpload.

Examples:
  ;; Create an appendable upload session for a blob info map
  (gcp.storage/blob-appendable-upload
    {:blobId {:bucket \"my-bucket\" :name \"my-blob\"}})
  ;; Create an appendable upload using a command map with write options
  (gcp.storage/blob-appendable-upload
    {:blobInfo {:blobId {:bucket \"my-bucket\" :name \"my-blob\"}}
     :opts {:doesNotExist true}})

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
  {:gcp/cmd :gcp.storage/BlobAppendableUpload}
  ([cmd]
   (g/check-return! (:returns core/BlobAppendableUpload-command)
                    (core/execute! (core/->BlobAppendableUpload [cmd]))))
  ([client blobInfo]
   (g/check-return! (:returns core/BlobAppendableUpload-command)
                    (core/execute! (core/->BlobAppendableUpload [client blobInfo]))))
  ([client blobInfo uploadConfig]
   (g/check-return! (:returns core/BlobAppendableUpload-command)
                    (core/execute! (core/->BlobAppendableUpload [client blobInfo uploadConfig]))))
  ([client blobInfo uploadConfig opts]
   (g/check-return! (:returns core/BlobAppendableUpload-command)
                    (core/execute! (core/->BlobAppendableUpload [client blobInfo uploadConfig opts])))))

(defn blob-read-session
  "Asynchronously sets up a new blob read session for the specified object and options, returning a session that can be used to read multiple times from a single object generation.

Semantics: Async · Read-only

Preferred:
  (gcp.storage/blob-read-session \"my-bucket\" \"my-blob\")
  (gcp.storage/blob-read-session nil {:bucket \"my-bucket\" :name \"my-blob\"} {:generationMatch true})

Pitfalls:
  - The returned BlobReadSession is a preview API as of v2.51.0 and is subject to breaking changes.
  - A new session must be created for each object generation.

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

Returns:
  handle com.google.cloud.storage.BlobReadSession.

Examples:
  ;; Read a blob read session using bucket and name strings
  (gcp.storage/blob-read-session \"my-bucket\" \"my-object.txt\")
  ;; Read a session using a blob ID map and source options
  (gcp.storage/blob-read-session {:bucket \"my-bucket\" :name \"my-object.txt\"} {:userProject \"my-project-id\"})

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
  {:gcp/cmd :gcp.storage/BlobReadSession}
  ([cmd]
   (g/check-return! (:returns core/BlobReadSession-command)
                    (core/execute! (core/->BlobReadSession [cmd]))))
  ([bucket name]
   (g/check-return! (:returns core/BlobReadSession-command)
                    (core/execute! (core/->BlobReadSession [bucket name]))))
  ([client bucket name]
   (g/check-return! (:returns core/BlobReadSession-command)
                    (core/execute! (core/->BlobReadSession [client bucket name]))))
  ([client bucket name opts]
   (g/check-return! (:returns core/BlobReadSession-command)
                    (core/execute! (core/->BlobReadSession [client bucket name opts])))))

(defn blob-write-session
  "Creates a new BlobWriteSession to write a single object version to Google Cloud Storage.

Semantics: Streaming · Create/Write

Preferred:
  (gcp.storage/blob-write-session {:blobId {:bucket \"my-bucket\" :name \"my-file.txt\"}})
  (gcp.storage/blob-write-session {:blobId {:bucket \"my-bucket\" :name \"my-file.txt\"}} {:doesNotExist true})

Pitfalls:
  - A BlobWriteSession can only be used to write a single version; a new session must be created for each subsequent write.
  - MD5 and CRC32C checksums in blobInfo are ignored by default unless explicitly matched using write options such as :crc32cMatch.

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

Returns:
  handle com.google.cloud.storage.BlobWriteSession.

Examples:
  ;; Create a write session for a blob with a precondition that it does not exist
  (gcp.storage/blob-write-session
   {:blobId {:bucket \"my-bucket\" :name \"path/to/file.txt\"}}
   {:doesNotExist true})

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
  {:gcp/cmd :gcp.storage/BlobWriteSession}
  ([cmd]
   (g/check-return! (:returns core/BlobWriteSession-command)
                    (core/execute! (core/->BlobWriteSession [cmd]))))
  ([blobInfo opts]
   (g/check-return! (:returns core/BlobWriteSession-command)
                    (core/execute! (core/->BlobWriteSession [blobInfo opts]))))
  ([client blobInfo opts]
   (g/check-return! (:returns core/BlobWriteSession-command)
                    (core/execute! (core/->BlobWriteSession [client blobInfo opts])))))

(defn compose-blobs
  "Composes multiple source blobs in Google Cloud Storage into a single target blob.

Semantics: Sync/Blocking · Create/Write

Preferred:
  (gcp.storage/compose-blobs \"my-bucket\" [\"source1.txt\" \"source2.txt\"] \"combined.txt\")
  (gcp.storage/compose-blobs \"my-bucket\" [\"source1.txt\" \"source2.txt\"] \"combined.txt\" {:detectContentType true})

Pitfalls:
  - All source blobs must reside in the same bucket as the target blob.
  - A single compose request can accept at most 32 source blobs.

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

Returns:
  :gcp.storage/BlobInfo.

Examples:
  ;; Compose two blobs into a single destination blob within the same bucket
  (gcp.storage/compose-blobs \"my-bucket\" [\"part-1.txt\" \"part-2.txt\"] \"merged.txt\")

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
  {:gcp/cmd :gcp.storage/BlobCompose}
  ([cmd]
   (g/check-return! (:returns core/BlobCompose-command)
                    (core/execute! (core/->BlobCompose [cmd]))))
  ([client request]
   (g/check-return! (:returns core/BlobCompose-command)
                    (core/execute! (core/->BlobCompose [client request]))))
  ([client sourceBlobs target]
   (g/check-return! (:returns core/BlobCompose-command)
                    (core/execute! (core/->BlobCompose [client sourceBlobs target]))))
  ([client sourceBlobs target targetOptions]
   (g/check-return! (:returns core/BlobCompose-command)
                    (core/execute! (core/->BlobCompose [client sourceBlobs target targetOptions]))))
  ([client bucket sourceBlobs targetName targetOptions]
   (g/check-return! (:returns core/BlobCompose-command)
                    (core/execute! (core/->BlobCompose [client bucket sourceBlobs targetName targetOptions])))))

(defn copy-blob
  "Sends a copy request to duplicate blob data and metadata within Cloud Storage. Returns a CopyWriter instance to perform or complete the operation.

Semantics: Sync/Blocking · Create/Write

Preferred:
  (gcp.storage/copy-blob {:bucket \"my-bucket\" :name \"source.txt\"} {:bucket \"my-bucket\" :name \"copy.txt\"})
  (gcp.storage/copy-blob \"my-bucket\" \"source.txt\" \"my-bucket\" \"copy.txt\")

Pitfalls:
  - Returns a CopyWriter instance rather than a Blob directly; call `.getResult` or iterate `.copyChunk` on the returned object to finalize the copy.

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

Returns:
  handle com.google.cloud.storage.CopyWriter.

Examples:
  ;; Copy a blob within the same bucket using BlobId maps
  (gcp.storage/copy-blob {:bucket \"my-bucket\" :name \"source.txt\"} {:bucket \"my-bucket\" :name \"copy.txt\"})
  ;; Copy a blob with target options
  (gcp.storage/copy-blob {:bucket \"src-bucket\" :name \"file.txt\"} {:bucket \"dst-bucket\" :name \"file.txt\"} {:doesNotExist true})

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
                   :filter \"uri = \\\"https://docs.cloud.google.com/storage/*\\\"\"})
  Docs:         https://cloud.google.com/storage/docs/json_api/v1/objects/rewrite"
  {:gcp/cmd :gcp.storage/BlobCopy}
  ([cmd]
   (g/check-return! (:returns core/BlobCopy-command)
                    (core/execute! (core/->BlobCopy [cmd]))))
  ([client request]
   (g/check-return! (:returns core/BlobCopy-command)
                    (core/execute! (core/->BlobCopy [client request]))))
  ([client source target]
   (g/check-return! (:returns core/BlobCopy-command)
                    (core/execute! (core/->BlobCopy [client source target]))))
  ([client source target targetOptions]
   (g/check-return! (:returns core/BlobCopy-command)
                    (core/execute! (core/->BlobCopy [client source target targetOptions]))))
  ([client sourceBucket sourceName targetBucket targetName]
   (g/check-return! (:returns core/BlobCopy-command)
                    (core/execute! (core/->BlobCopy [client sourceBucket sourceName targetBucket targetName])))))

(defn create-acl
  "Creates a new Access Control List (ACL) entry on a specified bucket or blob.

Semantics: Sync/Blocking · Admin/IAM

Pitfalls:
  - Throws an exception if the specified bucket or blob does not exist.
  - Requires appropriate storage permissions to modify bucket or blob ACL entries.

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

Returns:
  :gcp.storage/Acl.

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
  {:gcp/cmd :gcp.storage/AclCreate}
  ([cmd]
   (g/check-return! (:returns core/AclCreate-command)
                    (core/execute! (core/->AclCreate [cmd]))))
  ([blobId acl]
   (g/check-return! (:returns core/AclCreate-command)
                    (core/execute! (core/->AclCreate [blobId acl]))))
  ([client blobId acl]
   (g/check-return! (:returns core/AclCreate-command)
                    (core/execute! (core/->AclCreate [client blobId acl]))))
  ([client bucket acl opts]
   (g/check-return! (:returns core/AclCreate-command)
                    (core/execute! (core/->AclCreate [client bucket acl opts])))))

(defn create-blob
  "Creates a blob in Google Cloud Storage from a BlobInfo specification, command map, or byte content.

Semantics: Sync/Blocking · Create/Write

Preferred:
  (gcp.storage/create-blob {:blobId {:bucket \"my-bucket\" :name \"my-blob\"}})
  (gcp.storage/create-blob {:blobInfo {:blobId {:bucket \"my-bucket\" :name \"my-blob\"}}})

Pitfalls:
  - Passing a String directly as content will fail validation; content must be a byte array (e.g. byte-array), java.io.InputStream, or java.nio.file.Path.
  - MD5 and CRC32C checksums in BlobInfo are ignored by default unless write options like md5Match or crc32cMatch are explicitly provided.
  - Non-editable metadata fields (such as generation or metageneration) in BlobInfo are ignored.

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

Returns:
  :gcp.storage/BlobInfo.

Examples:
  ;; Create an empty blob with content-type metadata
  (gcp.storage/create-blob {:blobId {:bucket \"my-bucket\" :name \"my-blob\"} :contentType \"text/plain\"})
  ;; Create a blob with byte array content
  (gcp.storage/create-blob {:blobId {:bucket \"my-bucket\" :name \"my-blob\"}} (byte-array [72 101 108 108 111]))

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
                   :filter \"uri = \\\"https://docs.cloud.google.com/storage/*\\\"\"})
  Docs:         https://cloud.google.com/storage/docs/hashes-etags
                https://cloud.google.com/storage/docs/metadata#fixed"
  {:gcp/cmd :gcp.storage/BlobCreate}
  ([cmd]
   (g/check-return! (:returns core/BlobCreate-command)
                    (core/execute! (core/->BlobCreate [cmd]))))
  ([blobInfo content]
   (g/check-return! (:returns core/BlobCreate-command)
                    (core/execute! (core/->BlobCreate [blobInfo content]))))
  ([client blobInfo content]
   (g/check-return! (:returns core/BlobCreate-command)
                    (core/execute! (core/->BlobCreate [client blobInfo content]))))
  ([client blobInfo content opts]
   (g/check-return! (:returns core/BlobCreate-command)
                    (core/execute! (core/->BlobCreate [client blobInfo content opts]))))
  ([client blobInfo content offset length]
   (g/check-return! (:returns core/BlobCreate-command)
                    (core/execute! (core/->BlobCreate [client blobInfo content offset length]))))
  ([client blobInfo content offset length opts]
   (g/check-return! (:returns core/BlobCreate-command)
                    (core/execute! (core/->BlobCreate [client blobInfo content offset length opts])))))

(defn create-bucket
  "Creates a new Google Cloud Storage bucket with optional target options.

Semantics: Sync/Blocking · Create/Write

Preferred:
  (gcp.storage/create-bucket {:bucketInfo {:name \"my-unique-bucket\"}})
  (gcp.storage/create-bucket {:bucketInfo {:name \"my-unique-bucket\"} :opts {:userProject \"my-billing-project\"}})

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

Returns:
  :gcp.storage/BucketInfo.

Examples:
  ;; Create a basic bucket
  (gcp.storage/create-bucket {:bucketInfo {:name \"my-unique-bucket\"}})
  ;; Create a bucket with specific location and storage class options
  (gcp.storage/create-bucket {:bucketInfo {:name \"my-unique-bucket\" :location \"asia\"} :opts {:userProject \"my-billing-project\"}})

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
                   :filter \"uri = \\\"https://docs.cloud.google.com/storage/*\\\"\"})
  Docs:         http://g.co/cloud/storage/docs/bucket-locations#location-mr
                http://g.co/cloud/storage/docs/storage-classes"
  {:gcp/cmd :gcp.storage/BucketCreate}
  ([cmd]
   (g/check-return! (:returns core/BucketCreate-command)
                    (core/execute! (core/->BucketCreate [cmd]))))
  ([bucketInfo opts]
   (g/check-return! (:returns core/BucketCreate-command)
                    (core/execute! (core/->BucketCreate [bucketInfo opts]))))
  ([client bucketInfo opts]
   (g/check-return! (:returns core/BucketCreate-command)
                    (core/execute! (core/->BucketCreate [client bucketInfo opts])))))

(defn create-default-acl
  "Creates a new default blob ACL entry on the specified bucket.

Semantics: Sync/Blocking · Admin/IAM

Preferred:
  (gcp.storage/create-default-acl \"my-unique-bucket\" {:entity {:type \"USER\", :email \"user@example.com\"}, :role \"READER\"})
  (gcp.storage/create-default-acl nil \"my-unique-bucket\" {:entity {:type \"USER\", :email \"user@example.com\"}, :role \"READER\"})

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

Returns:
  :gcp.storage/Acl.

Examples:
  ;; Create a new default ACL entry on a bucket
  (gcp.storage/create-default-acl \"my-unique-bucket\" {:entity {:type \"USER\", :email \"user@example.com\"}, :role \"READER\"})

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
  {:gcp/cmd :gcp.storage/DefaultAclCreate}
  ([cmd]
   (g/check-return! (:returns core/DefaultAclCreate-command)
                    (core/execute! (core/->DefaultAclCreate [cmd]))))
  ([bucket acl]
   (g/check-return! (:returns core/DefaultAclCreate-command)
                    (core/execute! (core/->DefaultAclCreate [bucket acl]))))
  ([client bucket acl]
   (g/check-return! (:returns core/DefaultAclCreate-command)
                    (core/execute! (core/->DefaultAclCreate [client bucket acl])))))

(defn create-hmac-key
  "Creates a new HMAC key for the provided service account, returning both the key metadata and the secret key (which is only returned upon creation).

Semantics: Sync/Blocking · Create/Write

Preferred:
  (gcp.storage/create-hmac-key \"my-service-account@google.com\")
  (gcp.storage/create-hmac-key \"my-service-account@google.com\" {:projectId \"my-project-id\"})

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

Returns:
  :gcp.storage/HmacKey.

Examples:
  ;; Create an HMAC key for a service account
  (gcp.storage/create-hmac-key \"my-service-account@google.com\")

See Also:
  Validate:     (gcp.storage/discover :validate 'create-hmac-key [...])
  Schemas:      (gcp.storage/discover :schema :gcp.storage/HmacKey {:depth 2})
                (gcp.storage/discover :schema :gcp.storage/HmacKeyCreate {:depth 2})
                (gcp.storage/discover :schema :gcp.storage/ServiceAccount {:depth 2})
                (gcp.storage/discover :schema :gcp.storage/Storage.CreateHmacKeyOption {:depth 2})
                (gcp.storage/discover :schema :gcp.storage/client {:depth 2})
                (gcp.global/get-schema :gcp.storage/HmacKeyCreate)
                (gcp.global/explain :gcp.storage/HmacKeyCreate <args>)
  Dev Knowledge API (if gcp/developer-knowledge is on classpath):
                (gcp.developer-knowledge/search-document-chunks
                  {:query \"create-hmac-key\"
                   :filter \"uri = \\\"https://docs.cloud.google.com/storage/*\\\"\"})"
  {:gcp/cmd :gcp.storage/HmacKeyCreate}
  ([cmd]
   (g/check-return! (:returns core/HmacKeyCreate-command)
                    (core/execute! (core/->HmacKeyCreate [cmd]))))
  ([serviceAccount opts]
   (g/check-return! (:returns core/HmacKeyCreate-command)
                    (core/execute! (core/->HmacKeyCreate [serviceAccount opts]))))
  ([client serviceAccount opts]
   (g/check-return! (:returns core/HmacKeyCreate-command)
                    (core/execute! (core/->HmacKeyCreate [client serviceAccount opts])))))

(defn create-notification
  "Creates a Pub/Sub notification configuration for a Cloud Storage bucket.

Semantics: Sync/Blocking · Create/Write

Preferred:
  (gcp.storage/create-notification {:bucket \"my-bucket\" :notificationInfo {:topic \"projects/my-project/topics/my-topic\" :eventTypes [\"OBJECT_FINALIZE\"] :payloadFormat \"JSON_API_V1\"}})
  (gcp.storage/create-notification \"my-bucket\" {:topic \"projects/my-project/topics/my-topic\" :eventTypes [\"OBJECT_FINALIZE\"]})

Pitfalls:
  - The target Pub/Sub topic must exist prior to creating the notification.
  - The Cloud Storage service account for your project requires pubsub.topics.publish IAM permissions on the specified topic.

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

Returns:
  :gcp.storage/NotificationInfo.

Examples:
  ;; Create a notification configuration on a bucket using a command map
  (gcp.storage/create-notification
    {:bucket \"my-bucket\"
     :notificationInfo {:topic \"projects/my-project/topics/my-topic\"
                        :eventTypes [\"OBJECT_FINALIZE\"]
                        :payloadFormat \"JSON_API_V1\"
                        :customAttributes {\"env\" \"production\"}}})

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
  {:gcp/cmd :gcp.storage/NotificationCreate}
  ([cmd]
   (g/check-return! (:returns core/NotificationCreate-command)
                    (core/execute! (core/->NotificationCreate [cmd]))))
  ([bucket notificationInfo]
   (g/check-return! (:returns core/NotificationCreate-command)
                    (core/execute! (core/->NotificationCreate [bucket notificationInfo]))))
  ([client bucket notificationInfo]
   (g/check-return! (:returns core/NotificationCreate-command)
                    (core/execute! (core/->NotificationCreate [client bucket notificationInfo])))))

(defn delete-acl
  "Deletes the ACL entry for the specified entity on a Cloud Storage bucket or blob.

Semantics: Sync/Blocking · Admin/IAM

Preferred:
  (gcp.storage/delete-acl \"my-unique-bucket\" {:email \"user@example.com\" :type \"USER\"})
  (gcp.storage/delete-acl nil \"my-unique-bucket\" {:email \"user@example.com\" :type \"USER\"} {:userProject \"myProject\"})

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

Returns:
  :boolean.

Examples:
  ;; Delete an ACL entry for all authenticated users on a bucket
  (gcp.storage/delete-acl \"my-unique-bucket\" {:email \"allAuthenticatedUsers\" :type \"GROUP\"})
  ;; Delete an ACL entry for a user on a blob with generation
  (gcp.storage/delete-acl {:bucket \"my-unique-bucket\" :name \"my-blob-name\" :generation 42} {:email \"user@example.com\" :type \"USER\"})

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
  {:gcp/cmd :gcp.storage/AclDelete}
  ([cmd]
   (g/check-return! (:returns core/AclDelete-command)
                    (core/execute! (core/->AclDelete [cmd]))))
  ([blobId entity]
   (g/check-return! (:returns core/AclDelete-command)
                    (core/execute! (core/->AclDelete [blobId entity]))))
  ([client blobId entity]
   (g/check-return! (:returns core/AclDelete-command)
                    (core/execute! (core/->AclDelete [client blobId entity]))))
  ([client bucket entity opts]
   (g/check-return! (:returns core/AclDelete-command)
                    (core/execute! (core/->AclDelete [client bucket entity opts])))))

(defn delete-blob
  "Deletes the specified Cloud Storage blob. Returns true if deleted, or false if the blob was not found.

Semantics: Sync/Blocking · Destructive

Preferred:
  (gcp.storage/delete-blob \"my-bucket\" \"path/to/file.txt\")
  (gcp.storage/delete-blob {:bucket \"my-bucket\", :name \"path/to/file.txt\"} {:generationMatch true})

Pitfalls:
  - Returns false instead of throwing an exception when the specified blob does not exist.
  - Conditional options like :generationMatch throw a StorageException if the generation condition is not met.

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

Returns:
  :boolean.

Examples:
  ;; Delete a blob by bucket and object name
  (gcp.storage/delete-blob \"my-bucket\" \"path/to/file.txt\")
  ;; => true
  ;; Delete a specific blob generation conditionally
  (gcp.storage/delete-blob {:bucket \"my-bucket\", :name \"path/to/file.txt\", :generation 1600000000000000} {:generationMatch true})
  ;; => true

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
  {:gcp/cmd :gcp.storage/BlobDelete}
  ([cmd]
   (g/check-return! (:returns core/BlobDelete-command)
                    (core/execute! (core/->BlobDelete [cmd]))))
  ([bucket name]
   (g/check-return! (:returns core/BlobDelete-command)
                    (core/execute! (core/->BlobDelete [bucket name]))))
  ([client bucket name]
   (g/check-return! (:returns core/BlobDelete-command)
                    (core/execute! (core/->BlobDelete [client bucket name]))))
  ([client bucket name opts]
   (g/check-return! (:returns core/BlobDelete-command)
                    (core/execute! (core/->BlobDelete [client bucket name opts])))))

(defn delete-bucket
  "Deletes the requested Google Cloud Storage bucket.

Semantics: Sync/Blocking · Destructive

Preferred:
  (gcp.storage/delete-bucket \"my-unique-bucket\")
  (gcp.storage/delete-bucket \"my-unique-bucket\" {:metagenerationMatch 42})

Pitfalls:
  - :bucket must be a non-empty string without '/'.
  - Returns false if the bucket was not found.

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

Returns:
  :boolean.

Examples:
  ;; Delete a bucket by name
  (gcp.storage/delete-bucket \"my-unique-bucket\")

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
  {:gcp/cmd :gcp.storage/BucketDelete}
  ([cmd]
   (g/check-return! (:returns core/BucketDelete-command)
                    (core/execute! (core/->BucketDelete [cmd]))))
  ([bucket opts]
   (g/check-return! (:returns core/BucketDelete-command)
                    (core/execute! (core/->BucketDelete [bucket opts]))))
  ([client bucket opts]
   (g/check-return! (:returns core/BucketDelete-command)
                    (core/execute! (core/->BucketDelete [client bucket opts])))))

(defn delete-default-acl
  "Deletes the default object ACL entry for the specified entity on a bucket.

Semantics: Sync/Blocking · Admin/IAM

Preferred:
  (gcp.storage/delete-default-acl \"my-bucket\" {:type \"USER\" :email \"user@example.com\"})
  (gcp.storage/delete-default-acl nil \"my-bucket\" {:type \"USER\" :email \"user@example.com\"})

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

Returns:
  :boolean.

Examples:
  ;; Delete a default object ACL entry for a user email on a bucket
  (gcp.storage/delete-default-acl \"my-unique-bucket\" {:type \"USER\" :email \"user@example.com\"})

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
  {:gcp/cmd :gcp.storage/DefaultAclDelete}
  ([cmd]
   (g/check-return! (:returns core/DefaultAclDelete-command)
                    (core/execute! (core/->DefaultAclDelete [cmd]))))
  ([bucket entity]
   (g/check-return! (:returns core/DefaultAclDelete-command)
                    (core/execute! (core/->DefaultAclDelete [bucket entity]))))
  ([client bucket entity]
   (g/check-return! (:returns core/DefaultAclDelete-command)
                    (core/execute! (core/->DefaultAclDelete [client bucket entity])))))

(defn delete-hmac-key
  "Deletes an HMAC key. Note that only an INACTIVE key can be deleted.

Semantics: Sync/Blocking · Destructive

Preferred:
  (gcp.storage/delete-hmac-key {:hmacKeyMetadata {:serviceAccount \"service-account@my-project.iam.gserviceaccount.com\" :accessId \"GOOG1234567890\"}})
  (gcp.storage/delete-hmac-key {:serviceAccount \"service-account@my-project.iam.gserviceaccount.com\" :accessId \"GOOG1234567890\"} {:userProject \"my-billing-project\"})

Pitfalls:
  - Only an INACTIVE HMAC key can be deleted; attempting to delete an ACTIVE or DELETED key will fail.
  - The hmacKeyMetadata argument requires at least the serviceAccount field, and usually an accessId.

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

Returns:
  :boolean.

Examples:
  ;; Delete an inactive HMAC key
  (gcp.storage/delete-hmac-key {:hmacKeyMetadata {:serviceAccount \"service-account@my-project.iam.gserviceaccount.com\" :accessId \"GOOG1234567890\"}})
  ;; Delete an HMAC key specifying a user project for billing
  (gcp.storage/delete-hmac-key {:serviceAccount \"service-account@my-project.iam.gserviceaccount.com\" :accessId \"GOOG1234567890\"} {:userProject \"my-billing-project\"})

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
  {:gcp/cmd :gcp.storage/HmacKeyDelete}
  ([cmd]
   (g/check-return! (:returns core/HmacKeyDelete-command)
                    (core/execute! (core/->HmacKeyDelete [cmd]))))
  ([hmacKeyMetadata opts]
   (g/check-return! (:returns core/HmacKeyDelete-command)
                    (core/execute! (core/->HmacKeyDelete [hmacKeyMetadata opts]))))
  ([client hmacKeyMetadata opts]
   (g/check-return! (:returns core/HmacKeyDelete-command)
                    (core/execute! (core/->HmacKeyDelete [client hmacKeyMetadata opts])))))

(defn delete-many-blobs
  "Deletes multiple requested blobs in a single batch request, returning a list of booleans indicating success per blob.

Semantics: Sync/Blocking · Destructive

Preferred:
  (gcp.storage/delete-many-blobs [{:bucket \"my-unique-bucket\" :name \"my-blob-name1\"} {:bucket \"my-unique-bucket\" :name \"my-blob-name2\"}])
  (gcp.storage/delete-many-blobs nil [{:bucket \"my-unique-bucket\" :name \"my-blob-name1\"}])

Pitfalls:
  - Individual blob deletion failures (e.g., blob not found or access denied) return false for that item rather than throwing an exception.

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

Returns:
  sequential of :boolean.

Examples:
  ;; Delete multiple blobs using a batch request via default client
  (gcp.storage/delete-many-blobs [{:bucket \"my-unique-bucket\" :name \"my-blob-name1\"}
                                  {:bucket \"my-unique-bucket\" :name \"my-blob-name2\"}])
  ;; => [true true]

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
  {:gcp/cmd :gcp.storage/BlobDeleteMany}
  ([cmd]
   (g/check-return! (:returns core/BlobDeleteMany-command)
                    (core/execute! (core/->BlobDeleteMany [cmd]))))
  ([client blobIds]
   (g/check-return! (:returns core/BlobDeleteMany-command)
                    (core/execute! (core/->BlobDeleteMany [client blobIds])))))

(defn delete-notification
  "Deletes the Cloud Storage bucket notification with the specified ID. Returns true if deleted, or false if the notification was not found.

Semantics: Sync/Blocking · Destructive

Preferred:
  (gcp.storage/delete-notification \"my-unique-bucket\" \"my-unique-notification-id\")
  (gcp.storage/delete-notification {:bucket \"my-unique-bucket\" :notificationId \"my-unique-notification-id\"})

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

Returns:
  :boolean.

Examples:
  ;; Delete a notification by bucket and notification ID
  (gcp.storage/delete-notification \"my-unique-bucket\" \"my-unique-notification-id\")
  ;; => true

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
  {:gcp/cmd :gcp.storage/NotificationDelete}
  ([cmd]
   (g/check-return! (:returns core/NotificationDelete-command)
                    (core/execute! (core/->NotificationDelete [cmd]))))
  ([bucket notificationId]
   (g/check-return! (:returns core/NotificationDelete-command)
                    (core/execute! (core/->NotificationDelete [bucket notificationId]))))
  ([client bucket notificationId]
   (g/check-return! (:returns core/NotificationDelete-command)
                    (core/execute! (core/->NotificationDelete [client bucket notificationId])))))

(defn download-blob
  "Downloads the specified storage blob to a local file path or output stream.

Semantics: Sync/Blocking · Read-only

Preferred:
  (gcp.storage/download-blob {:blobId {:bucket \"my-bucket\" :name \"my-blob.txt\"} :destination (java.nio.file.Paths/get \"local-file.txt\" (into-array String []))})
  (gcp.storage/download-blob {:bucket \"my-bucket\" :name \"my-blob.txt\"} (java.nio.file.Paths/get \"local-file.txt\" (into-array String [])))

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

Returns:
  nil.

Examples:
  (let [dest (java.nio.file.Paths/get \"downloaded.txt\" (into-array String []))]
     (gcp.storage/download-blob {:bucket \"my-bucket\" :name \"my-blob.txt\"} dest))
   ;; => nil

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
  {:gcp/cmd :gcp.storage/BlobDownload}
  ([cmd]
   (g/check-return! (:returns core/BlobDownload-command)
                    (core/execute! (core/->BlobDownload [cmd]))))
  ([blobId destination]
   (g/check-return! (:returns core/BlobDownload-command)
                    (core/execute! (core/->BlobDownload [blobId destination]))))
  ([client blobId destination]
   (g/check-return! (:returns core/BlobDownload-command)
                    (core/execute! (core/->BlobDownload [client blobId destination]))))
  ([client blobId destination opts]
   (g/check-return! (:returns core/BlobDownload-command)
                    (core/execute! (core/->BlobDownload [client blobId destination opts])))))

(defn get-acl
  "Returns the Access Control List (ACL) entry for the specified entity on a bucket or blob, or nil if not found.

Semantics: Sync/Blocking · Read-only

Preferred:
  (gcp.storage/get-acl \"my-bucket\" {:type \"USER\" :email \"user@example.com\"})
  (gcp.storage/get-acl {:bucket \"my-bucket\" :name \"my-blob\"} {:type \"USER\" :email \"user@example.com\"})

Pitfalls:
  - Returns nil if the ACL entry is not found.
  - Uniform bucket-level access enabled on buckets results in different behaviors depending on the transport used (HTTP 400 vs empty/nil response).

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

Returns:
  :gcp.storage/Acl or nil.

Examples:
  ;; Get the ACL entry for all authenticated users on a bucket
  (gcp.storage/get-acl \"my-unique-bucket\" {:type \"DOMAIN\" :domain \"example.com\"})
  ;; => {:entity ...}
  ;; Get the ACL entry for a specific user on a bucket with user project option
  (gcp.storage/get-acl \"my-unique-bucket\" {:type \"USER\" :email \"user@example.com\"} {:userProject \"myProject\"})
  ;; => {:entity ...}

See Also:
  Validate:     (gcp.storage/discover :validate 'get-acl [...])
  Schemas:      (gcp.storage/discover :schema :gcp.storage/Acl {:depth 2})
                (gcp.storage/discover :schema :gcp.storage/Acl.Entity {:depth 2})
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
                   :filter \"uri = \\\"https://docs.cloud.google.com/storage/*\\\"\"})
  Docs:         https://cloud.google.com/storage/docs/uniform-bucket-level-access"
  {:gcp/cmd :gcp.storage/AclGet}
  ([cmd]
   (g/check-return! (:returns core/AclGet-command)
                    (core/execute! (core/->AclGet [cmd]))))
  ([blobId entity]
   (g/check-return! (:returns core/AclGet-command)
                    (core/execute! (core/->AclGet [blobId entity]))))
  ([client blobId entity]
   (g/check-return! (:returns core/AclGet-command)
                    (core/execute! (core/->AclGet [client blobId entity]))))
  ([client bucket entity opts]
   (g/check-return! (:returns core/AclGet-command)
                    (core/execute! (core/->AclGet [client bucket entity opts])))))

(defn get-blob
  "Returns the requested blob, or nil if not found, with optional get options.

Semantics: Sync/Blocking · Read-only

Preferred:
  (gcp.storage/get-blob \"my-bucket\" \"my-blob\")
  (gcp.storage/get-blob \"my-bucket\" \"my-blob\" {:generationMatch true})

Pitfalls:
  - Returns nil if the blob is not found rather than throwing an exception.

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

Returns:
  :gcp.storage/BlobInfo or nil.

Examples:
  ;; Get a blob by bucket and name
  (gcp.storage/get-blob \"my-unique-bucket\" \"my-blob-name\")
  ;; Get a blob with metageneration match option
  (gcp.storage/get-blob \"my-unique-bucket\" \"my-blob-name\" {:metagenerationMatch 42})

See Also:
  Validate:     (gcp.storage/discover :validate 'get-blob [...])
  Schemas:      (gcp.storage/discover :schema :gcp.storage/BlobGet {:depth 2})
                (gcp.storage/discover :schema :gcp.storage/BlobId {:depth 2})
                (gcp.storage/discover :schema :gcp.storage/BlobInfo {:depth 2})
                (gcp.storage/discover :schema :gcp.storage/Storage.BlobGetOption {:depth 2})
                (gcp.storage/discover :schema :gcp.storage/bucket-name {:depth 2})
                (gcp.storage/discover :schema :gcp.storage/client {:depth 2})
                (gcp.global/get-schema :gcp.storage/BlobGet)
                (gcp.global/explain :gcp.storage/BlobGet <args>)
  Dev Knowledge API (if gcp/developer-knowledge is on classpath):
                (gcp.developer-knowledge/search-document-chunks
                  {:query \"get-blob\"
                   :filter \"uri = \\\"https://docs.cloud.google.com/storage/*\\\"\"})
  Docs:         https://cloud.google.com/storage/docs/encryption/customer-supplied-keys#encrypted-elements"
  {:gcp/cmd :gcp.storage/BlobGet}
  ([cmd]
   (g/check-return! (:returns core/BlobGet-command)
                    (core/execute! (core/->BlobGet [cmd]))))
  ([bucket name]
   (g/check-return! (:returns core/BlobGet-command)
                    (core/execute! (core/->BlobGet [bucket name]))))
  ([client bucket name]
   (g/check-return! (:returns core/BlobGet-command)
                    (core/execute! (core/->BlobGet [client bucket name]))))
  ([client bucket name opts]
   (g/check-return! (:returns core/BlobGet-command)
                    (core/execute! (core/->BlobGet [client bucket name opts])))))

(defn get-bucket
  "Returns the requested bucket or nil if not found, accepting optional get options like metageneration matching or user project billing.

Semantics: Sync/Blocking · Read-only

Preferred:
  (gcp.storage/get-bucket \"my-unique-bucket\")
  (gcp.storage/get-bucket \"my-unique-bucket\" {:metagenerationMatch 42})

Pitfalls:
  - Returns nil if the bucket does not exist rather than throwing an exception (unless preconditions fail).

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

Returns:
  :gcp.storage/BucketInfo or nil.

Examples:
  ;; Get a bucket by name
  (gcp.storage/get-bucket \"my-unique-bucket\")
  ;; Get a bucket with metageneration match condition
  (gcp.storage/get-bucket \"my-unique-bucket\" {:metagenerationMatch 42})

See Also:
  Validate:     (gcp.storage/discover :validate 'get-bucket [...])
  Schemas:      (gcp.storage/discover :schema :gcp.storage/BucketGet {:depth 2})
                (gcp.storage/discover :schema :gcp.storage/BucketInfo {:depth 2})
                (gcp.storage/discover :schema :gcp.storage/Storage.BucketGetOption {:depth 2})
                (gcp.storage/discover :schema :gcp.storage/bucket-name {:depth 2})
                (gcp.storage/discover :schema :gcp.storage/client {:depth 2})
                (gcp.global/get-schema :gcp.storage/BucketGet)
                (gcp.global/explain :gcp.storage/BucketGet <args>)
  Dev Knowledge API (if gcp/developer-knowledge is on classpath):
                (gcp.developer-knowledge/search-document-chunks
                  {:query \"get-bucket\"
                   :filter \"uri = \\\"https://docs.cloud.google.com/storage/*\\\"\"})"
  {:gcp/cmd :gcp.storage/BucketGet}
  ([cmd]
   (g/check-return! (:returns core/BucketGet-command)
                    (core/execute! (core/->BucketGet [cmd]))))
  ([bucket opts]
   (g/check-return! (:returns core/BucketGet-command)
                    (core/execute! (core/->BucketGet [bucket opts]))))
  ([client bucket opts]
   (g/check-return! (:returns core/BucketGet-command)
                    (core/execute! (core/->BucketGet [client bucket opts])))))

(defn get-default-acl
  "Returns the default object ACL entry for the specified entity on the given bucket, or nil if not found.

Semantics: Sync/Blocking · Read-only

Preferred:
  (gcp.storage/get-default-acl \"my-bucket\" {:type \"USER\" :email \"user@example.com\"})
  (gcp.storage/get-default-acl nil \"my-bucket\" {:type \"USER\" :email \"user@example.com\"})

Pitfalls:
  - Calling this method on a bucket with uniform bucket-level access enabled throws an HTTP 400 Bad Request error for JSON transport, or returns an empty list/nil for gRPC.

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

Returns:
  :gcp.storage/Acl or nil.

Examples:
  ;; Get default ACL entry for a specific user on a bucket
  (gcp.storage/get-default-acl \"my-unique-bucket\" {:type \"USER\" :email \"user@example.com\"})

See Also:
  Validate:     (gcp.storage/discover :validate 'get-default-acl [...])
  Schemas:      (gcp.storage/discover :schema :gcp.storage/Acl {:depth 2})
                (gcp.storage/discover :schema :gcp.storage/Acl.Entity {:depth 2})
                (gcp.storage/discover :schema :gcp.storage/DefaultAclGet {:depth 2})
                (gcp.storage/discover :schema :gcp.storage/bucket-name {:depth 2})
                (gcp.storage/discover :schema :gcp.storage/client {:depth 2})
                (gcp.global/get-schema :gcp.storage/DefaultAclGet)
                (gcp.global/explain :gcp.storage/DefaultAclGet <args>)
  Dev Knowledge API (if gcp/developer-knowledge is on classpath):
                (gcp.developer-knowledge/search-document-chunks
                  {:query \"get-default-acl\"
                   :filter \"uri = \\\"https://docs.cloud.google.com/storage/*\\\"\"})
  Docs:         https://cloud.google.com/storage/docs/uniform-bucket-level-access"
  {:gcp/cmd :gcp.storage/DefaultAclGet}
  ([cmd]
   (g/check-return! (:returns core/DefaultAclGet-command)
                    (core/execute! (core/->DefaultAclGet [cmd]))))
  ([bucket entity]
   (g/check-return! (:returns core/DefaultAclGet-command)
                    (core/execute! (core/->DefaultAclGet [bucket entity]))))
  ([client bucket entity]
   (g/check-return! (:returns core/DefaultAclGet-command)
                    (core/execute! (core/->DefaultAclGet [client bucket entity])))))

(defn get-hmac-key
  "Gets an HMAC key metadata object given its access ID (does not return the secret key).

Semantics: Sync/Blocking · Read-only

Preferred:
  (gcp.storage/get-hmac-key \"GOOG1EEXAMPLEACCESSID\")
  (gcp.storage/get-hmac-key \"GOOG1EEXAMPLEACCESSID\" {:projectId \"my-project-id\"})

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

Returns:
  :gcp.storage/HmacKey.HmacKeyMetadata or nil.

Examples:
  ;; Get HMAC key metadata by access ID
  (gcp.storage/get-hmac-key \"GOOG1EEXAMPLEACCESSID\")
  ;; Get HMAC key with project override
  (gcp.storage/get-hmac-key \"GOOG1EEXAMPLEACCESSID\" {:projectId \"my-project-id\"})

See Also:
  Validate:     (gcp.storage/discover :validate 'get-hmac-key [...])
  Schemas:      (gcp.storage/discover :schema :gcp.storage/HmacKey.HmacKeyMetadata {:depth 2})
                (gcp.storage/discover :schema :gcp.storage/HmacKeyGet {:depth 2})
                (gcp.storage/discover :schema :gcp.storage/Storage.GetHmacKeyOption {:depth 2})
                (gcp.storage/discover :schema :gcp.storage/client {:depth 2})
                (gcp.global/get-schema :gcp.storage/HmacKeyGet)
                (gcp.global/explain :gcp.storage/HmacKeyGet <args>)
  Dev Knowledge API (if gcp/developer-knowledge is on classpath):
                (gcp.developer-knowledge/search-document-chunks
                  {:query \"get-hmac-key\"
                   :filter \"uri = \\\"https://docs.cloud.google.com/storage/*\\\"\"})"
  {:gcp/cmd :gcp.storage/HmacKeyGet}
  ([cmd]
   (g/check-return! (:returns core/HmacKeyGet-command)
                    (core/execute! (core/->HmacKeyGet [cmd]))))
  ([accessId opts]
   (g/check-return! (:returns core/HmacKeyGet-command)
                    (core/execute! (core/->HmacKeyGet [accessId opts]))))
  ([client accessId opts]
   (g/check-return! (:returns core/HmacKeyGet-command)
                    (core/execute! (core/->HmacKeyGet [client accessId opts])))))

(defn get-iam-policy
  "Gets the IAM policy for the provided Cloud Storage bucket.

Semantics: Sync/Blocking · Read-only

Preferred:
  (gcp.storage/get-iam-policy \"my-bucket\")
  (str \"(gcp.storage/get-iam-policy \\\"my-bucket\\\" \" \"{:requestedPolicyVersion 3})\")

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

Returns:
  :gcp.foreign.com.google.cloud/Policy or nil.

Examples:
  ;; Get the IAM policy for a bucket
  (gcp.storage/get-iam-policy \"my-unique-bucket\")
  ;; Get the IAM policy using an explicit client and options
  (gcp.storage/get-iam-policy nil \"my-unique-bucket\" {:requestedPolicyVersion 3})

See Also:
  Validate:     (gcp.storage/discover :validate 'get-iam-policy [...])
  Schemas:      (gcp.storage/discover :schema :gcp.foreign.com.google.cloud/Policy {:depth 2})
                (gcp.storage/discover :schema :gcp.storage/IamPolicyGet {:depth 2})
                (gcp.storage/discover :schema :gcp.storage/Storage.BucketSourceOption {:depth 2})
                (gcp.storage/discover :schema :gcp.storage/bucket-name {:depth 2})
                (gcp.storage/discover :schema :gcp.storage/client {:depth 2})
                (gcp.global/get-schema :gcp.storage/IamPolicyGet)
                (gcp.global/explain :gcp.storage/IamPolicyGet <args>)
  Dev Knowledge API (if gcp/developer-knowledge is on classpath):
                (gcp.developer-knowledge/search-document-chunks
                  {:query \"get-iam-policy\"
                   :filter \"uri = \\\"https://docs.cloud.google.com/storage/*\\\"\"})"
  {:gcp/cmd :gcp.storage/IamPolicyGet}
  ([cmd]
   (g/check-return! (:returns core/IamPolicyGet-command)
                    (core/execute! (core/->IamPolicyGet [cmd]))))
  ([bucket opts]
   (g/check-return! (:returns core/IamPolicyGet-command)
                    (core/execute! (core/->IamPolicyGet [bucket opts]))))
  ([client bucket opts]
   (g/check-return! (:returns core/IamPolicyGet-command)
                    (core/execute! (core/->IamPolicyGet [client bucket opts])))))

(defn get-many-blobs
  "Gets the requested blobs using a batch request.

Semantics: Sync/Blocking · Read-only

Preferred:
  (gcp.storage/get-many-blobs [{:bucket \"my-bucket\" :name \"blob1\"} {:bucket \"my-bucket\" :name \"blob2\"}])
  (gcp.storage/get-many-blobs nil [{:bucket \"my-bucket\" :name \"blob1\"}])

Pitfalls:
  - Returns a list containing null for any blob that does not exist or access is denied.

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

Returns:
  lazy-seq of :gcp.storage/BlobInfo.

Examples:
  ;; Get multiple blobs via batch request
  (gcp.storage/get-many-blobs [{:bucket \"my-unique-bucket\" :name \"my-blob-name1\"}
                                {:bucket \"my-unique-bucket\" :name \"my-blob-name2\"}])

See Also:
  Validate:     (gcp.storage/discover :validate 'get-many-blobs [...])
  Schemas:      (gcp.storage/discover :schema :gcp.storage/BlobGetMany {:depth 2})
                (gcp.storage/discover :schema :gcp.storage/BlobInfo {:depth 2})
                (gcp.storage/discover :schema :gcp.storage/client {:depth 2})
                (gcp.global/get-schema :gcp.storage/BlobGetMany)
                (gcp.global/explain :gcp.storage/BlobGetMany <args>)
  Dev Knowledge API (if gcp/developer-knowledge is on classpath):
                (gcp.developer-knowledge/search-document-chunks
                  {:query \"get-many-blobs\"
                   :filter \"uri = \\\"https://docs.cloud.google.com/storage/*\\\"\"})"
  {:gcp/cmd :gcp.storage/BlobGetMany}
  ([cmd]
   (g/check-return! (:returns core/BlobGetMany-command)
                    (core/execute! (core/->BlobGetMany [cmd]))))
  ([client blobIds]
   (g/check-return! (:returns core/BlobGetMany-command)
                    (core/execute! (core/->BlobGetMany [client blobIds])))))

(defn get-notification
  "Gets the notification configuration with the specified ID from a Cloud Storage bucket.

Semantics: Sync/Blocking · Read-only

Preferred:
  (gcp.storage/get-notification \"my-unique-bucket\" \"my-unique-notification-id\")
  (gcp.storage/get-notification {:bucket \"my-unique-bucket\" :notificationId \"my-unique-notification-id\"})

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

Returns:
  :gcp.storage/NotificationInfo or nil.

Examples:
  ;; Get a bucket notification configuration by its ID
  (gcp.storage/get-notification \"my-unique-bucket\" \"my-unique-notification-id\")

See Also:
  Validate:     (gcp.storage/discover :validate 'get-notification [...])
  Schemas:      (gcp.storage/discover :schema :gcp.storage/NotificationGet {:depth 2})
                (gcp.storage/discover :schema :gcp.storage/NotificationInfo {:depth 2})
                (gcp.storage/discover :schema :gcp.storage/bucket-name {:depth 2})
                (gcp.storage/discover :schema :gcp.storage/client {:depth 2})
                (gcp.global/get-schema :gcp.storage/NotificationGet)
                (gcp.global/explain :gcp.storage/NotificationGet <args>)
  Dev Knowledge API (if gcp/developer-knowledge is on classpath):
                (gcp.developer-knowledge/search-document-chunks
                  {:query \"get-notification\"
                   :filter \"uri = \\\"https://docs.cloud.google.com/storage/*\\\"\"})"
  {:gcp/cmd :gcp.storage/NotificationGet}
  ([cmd]
   (g/check-return! (:returns core/NotificationGet-command)
                    (core/execute! (core/->NotificationGet [cmd]))))
  ([bucket notificationId]
   (g/check-return! (:returns core/NotificationGet-command)
                    (core/execute! (core/->NotificationGet [bucket notificationId]))))
  ([client bucket notificationId]
   (g/check-return! (:returns core/NotificationGet-command)
                    (core/execute! (core/->NotificationGet [client bucket notificationId])))))

(defn get-service-account
  "Returns the service account associated with the given project.

Semantics: Sync/Blocking · Read-only

Preferred:
  (gcp.storage/get-service-account \"my-project-id\")
  (gcp.storage/get-service-account {:projectId \"my-project-id\"})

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

Returns:
  :gcp.storage/ServiceAccount.

Examples:
  ;; Get service account by project ID string
  (gcp.storage/get-service-account \"my-project-id\")
  ;; Get service account using client instance or options and project ID
  (gcp.storage/get-service-account nil \"my-project-id\")

See Also:
  Validate:     (gcp.storage/discover :validate 'get-service-account [...])
  Schemas:      (gcp.storage/discover :schema :gcp.storage/ServiceAccount {:depth 2})
                (gcp.storage/discover :schema :gcp.storage/ServiceAccountGet {:depth 2})
                (gcp.storage/discover :schema :gcp.storage/client {:depth 2})
                (gcp.global/get-schema :gcp.storage/ServiceAccountGet)
                (gcp.global/explain :gcp.storage/ServiceAccountGet <args>)
  Dev Knowledge API (if gcp/developer-knowledge is on classpath):
                (gcp.developer-knowledge/search-document-chunks
                  {:query \"get-service-account\"
                   :filter \"uri = \\\"https://docs.cloud.google.com/storage/*\\\"\"})"
  {:gcp/cmd :gcp.storage/ServiceAccountGet}
  ([cmd]
   (g/check-return! (:returns core/ServiceAccountGet-command)
                    (core/execute! (core/->ServiceAccountGet [cmd]))))
  ([client projectId]
   (g/check-return! (:returns core/ServiceAccountGet-command)
                    (core/execute! (core/->ServiceAccountGet [client projectId])))))

(defn list-acls
  "Lists the Access Control List (ACL) entries for a specified Cloud Storage bucket or blob.

Semantics: Sync/Blocking · Read-only

Preferred:
  (gcp.storage/list-acls \"my-unique-bucket\")
  (gcp.storage/list-acls \"my-unique-bucket\" {:userProject \"myProject\"})

Pitfalls:
  - Calling this method on a bucket with Uniform Bucket-Level Access enabled returns an HTTP 400 Bad Request via JSON transport, but an empty list via gRPC transport.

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

Returns:
  lazy-seq of :gcp.storage/Acl.

Examples:
  ;; List ACL entries for a bucket
  (gcp.storage/list-acls \"my-unique-bucket\")
  ;; List ACL entries with a user project option
  (gcp.storage/list-acls \"my-unique-bucket\" {:userProject \"myProject\"})

See Also:
  Validate:     (gcp.storage/discover :validate 'list-acls [...])
  Schemas:      (gcp.storage/discover :schema :gcp.storage/Acl {:depth 2})
                (gcp.storage/discover :schema :gcp.storage/AclList {:depth 2})
                (gcp.storage/discover :schema :gcp.storage/BlobId {:depth 2})
                (gcp.storage/discover :schema :gcp.storage/Storage.BucketSourceOption {:depth 2})
                (gcp.storage/discover :schema :gcp.storage/bucket-name {:depth 2})
                (gcp.storage/discover :schema :gcp.storage/client {:depth 2})
                (gcp.global/get-schema :gcp.storage/AclList)
                (gcp.global/explain :gcp.storage/AclList <args>)
  Dev Knowledge API (if gcp/developer-knowledge is on classpath):
                (gcp.developer-knowledge/search-document-chunks
                  {:query \"list-acls\"
                   :filter \"uri = \\\"https://docs.cloud.google.com/storage/*\\\"\"})
  Docs:         https://cloud.google.com/storage/docs/uniform-bucket-level-access"
  {:gcp/cmd :gcp.storage/AclList}
  ([cmd]
   (g/check-return! (:returns core/AclList-command)
                    (core/execute! (core/->AclList [cmd]))))
  ([client blobId]
   (g/check-return! (:returns core/AclList-command)
                    (core/execute! (core/->AclList [client blobId]))))
  ([client bucket opts]
   (g/check-return! (:returns core/AclList-command)
                    (core/execute! (core/->AclList [client bucket opts])))))

(defn list-blobs
  "Lists blobs in a Cloud Storage bucket, supporting optional filtering, pagination, and directory-like grouping.

Semantics: Lazy seq · Read-only

Preferred:
  (gcp.storage/list-blobs \"my-bucket\")
  (gcp.storage/list-blobs \"my-bucket\" {:prefix \"images/\" :pageSize 50})

Pitfalls:
  - Returns a lazy page/iterable of blobs rather than an immediate vector; iteration behavior depends on the client and network.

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

Returns:
  lazy-seq of :gcp.storage/BlobInfo.

Examples:
  ;; List all blobs in a bucket
  (gcp.storage/list-blobs \"my-unique-bucket\")
  ;; List blobs with a prefix and directory mode
  (gcp.storage/list-blobs \"my-unique-bucket\" {:currentDirectory true :prefix \"my_directory/\"})

See Also:
  Validate:     (gcp.storage/discover :validate 'list-blobs [...])
  Schemas:      (gcp.storage/discover :schema :gcp.storage/BlobInfo {:depth 2})
                (gcp.storage/discover :schema :gcp.storage/BlobList {:depth 2})
                (gcp.storage/discover :schema :gcp.storage/Storage.BlobListOption {:depth 2})
                (gcp.storage/discover :schema :gcp.storage/bucket-name {:depth 2})
                (gcp.storage/discover :schema :gcp.storage/client {:depth 2})
                (gcp.global/get-schema :gcp.storage/BlobList)
                (gcp.global/explain :gcp.storage/BlobList <args>)
  Dev Knowledge API (if gcp/developer-knowledge is on classpath):
                (gcp.developer-knowledge/search-document-chunks
                  {:query \"list-blobs\"
                   :filter \"uri = \\\"https://docs.cloud.google.com/storage/*\\\"\"})"
  {:gcp/cmd :gcp.storage/BlobList}
  ([cmd]
   (g/check-return! (:returns core/BlobList-command)
                    (core/execute! (core/->BlobList [cmd]))))
  ([bucket opts]
   (g/check-return! (:returns core/BlobList-command)
                    (core/execute! (core/->BlobList [bucket opts]))))
  ([client bucket opts]
   (g/check-return! (:returns core/BlobList-command)
                    (core/execute! (core/->BlobList [client bucket opts])))))

(defn list-buckets
  "Lists the project's buckets, returning a Page of bucket resources.

Semantics: Lazy seq · Read-only

Preferred:
  (gcp.storage/list-buckets)
  (gcp.storage/list-buckets {:pageSize 100 :prefix \"bucket-\"})

Pitfalls:
  - Returns a Page object (or iterable/lazy structure depending on facade implementation), not a raw Clojure vector.
  - Some fields may be omitted unless explicitly requested via the :fields option.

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

Returns:
  lazy-seq of :gcp.storage/BucketInfo.

Examples:
  ;; List all buckets in the default project
  (gcp.storage/list-buckets)
  ;; List buckets with a prefix and page size limit
  (gcp.storage/list-buckets {:pageSize 50 :prefix \"prod-\"})

See Also:
  Validate:     (gcp.storage/discover :validate 'list-buckets [...])
  Schemas:      (gcp.storage/discover :schema :gcp.storage/BucketInfo {:depth 2})
                (gcp.storage/discover :schema :gcp.storage/BucketList {:depth 2})
                (gcp.storage/discover :schema :gcp.storage/Storage.BucketListOption {:depth 2})
                (gcp.storage/discover :schema :gcp.storage/client {:depth 2})
                (gcp.global/get-schema :gcp.storage/BucketList)
                (gcp.global/explain :gcp.storage/BucketList <args>)
  Dev Knowledge API (if gcp/developer-knowledge is on classpath):
                (gcp.developer-knowledge/search-document-chunks
                  {:query \"list-buckets\"
                   :filter \"uri = \\\"https://docs.cloud.google.com/storage/*\\\"\"})"
  {:gcp/cmd :gcp.storage/BucketList}
  ([]
   (g/check-return! (:returns core/BucketList-command)
                    (core/execute! (core/->BucketList []))))
  ([cmd]
   (g/check-return! (:returns core/BucketList-command)
                    (core/execute! (core/->BucketList [cmd]))))
  ([client opts]
   (g/check-return! (:returns core/BucketList-command)
                    (core/execute! (core/->BucketList [client opts])))))

(defn list-default-acls
  "Lists the default blob ACL entries for the provided Cloud Storage bucket.

Semantics: Sync/Blocking · Read-only

Preferred:
  (gcp.storage/list-default-acls \"my-unique-bucket\")
  (gcp.storage/list-default-acls nil \"my-unique-bucket\")

Pitfalls:
  - Calling this method on a bucket with uniform bucket-level access enabled throws an HTTP 400 error under the HTTP transport, but returns an empty list under gRPC.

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

Returns:
  lazy-seq of :gcp.storage/Acl.

Examples:
  ;; List default ACL entries for a bucket
  (gcp.storage/list-default-acls \"my-unique-bucket\")

See Also:
  Validate:     (gcp.storage/discover :validate 'list-default-acls [...])
  Schemas:      (gcp.storage/discover :schema :gcp.storage/Acl {:depth 2})
                (gcp.storage/discover :schema :gcp.storage/DefaultAclList {:depth 2})
                (gcp.storage/discover :schema :gcp.storage/bucket-name {:depth 2})
                (gcp.storage/discover :schema :gcp.storage/client {:depth 2})
                (gcp.global/get-schema :gcp.storage/DefaultAclList)
                (gcp.global/explain :gcp.storage/DefaultAclList <args>)
  Dev Knowledge API (if gcp/developer-knowledge is on classpath):
                (gcp.developer-knowledge/search-document-chunks
                  {:query \"list-default-acls\"
                   :filter \"uri = \\\"https://docs.cloud.google.com/storage/*\\\"\"})
  Docs:         https://cloud.google.com/storage/docs/uniform-bucket-level-access"
  {:gcp/cmd :gcp.storage/DefaultAclList}
  ([cmd]
   (g/check-return! (:returns core/DefaultAclList-command)
                    (core/execute! (core/->DefaultAclList [cmd]))))
  ([client bucket]
   (g/check-return! (:returns core/DefaultAclList-command)
                    (core/execute! (core/->DefaultAclList [client bucket])))))

(defn list-hmac-keys
  "Lists HMAC key metadata for Google Cloud Storage. Returns a page of metadata objects which do not contain secret keys.

Semantics: Lazy seq · Read-only

Preferred:
  (gcp.storage/list-hmac-keys {:projectId \"my-project-id\", :maxResults 10})
  (gcp.storage/list-hmac-keys nil {:showDeletedKeys true})

Pitfalls:
  - Returns HMAC key metadata objects only; secret keys are not included in list results.
  - Use :maxResults and :pageToken options to navigate paginated results.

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

Returns:
  lazy-seq of :gcp.storage/HmacKey.HmacKeyMetadata.

Examples:
  ;; List HMAC keys for a project, including deleted keys
  (gcp.storage/list-hmac-keys {:projectId \"my-project-id\", :showDeletedKeys true})
  ;; List HMAC key metadata using default client with max results per page
  (gcp.storage/list-hmac-keys {:maxResults 20})

See Also:
  Validate:     (gcp.storage/discover :validate 'list-hmac-keys [...])
  Schemas:      (gcp.storage/discover :schema :gcp.storage/HmacKey.HmacKeyMetadata {:depth 2})
                (gcp.storage/discover :schema :gcp.storage/HmacKeysList {:depth 2})
                (gcp.storage/discover :schema :gcp.storage/Storage.ListHmacKeysOption {:depth 2})
                (gcp.storage/discover :schema :gcp.storage/client {:depth 2})
                (gcp.global/get-schema :gcp.storage/HmacKeysList)
                (gcp.global/explain :gcp.storage/HmacKeysList <args>)
  Dev Knowledge API (if gcp/developer-knowledge is on classpath):
                (gcp.developer-knowledge/search-document-chunks
                  {:query \"list-hmac-keys\"
                   :filter \"uri = \\\"https://docs.cloud.google.com/storage/*\\\"\"})"
  {:gcp/cmd :gcp.storage/HmacKeysList}
  ([]
   (g/check-return! (:returns core/HmacKeysList-command)
                    (core/execute! (core/->HmacKeysList []))))
  ([cmd]
   (g/check-return! (:returns core/HmacKeysList-command)
                    (core/execute! (core/->HmacKeysList [cmd]))))
  ([client opts]
   (g/check-return! (:returns core/HmacKeysList-command)
                    (core/execute! (core/->HmacKeysList [client opts])))))

(defn list-notifications
  "Retrieves the list of Pub/Sub notifications associated with a Cloud Storage bucket.

Semantics: Sync/Blocking · Read-only

Preferred:
  (gcp.storage/list-notifications \"my-unique-bucket\")
  (gcp.storage/list-notifications {:bucket \"my-unique-bucket\"})

Pitfalls:
  - Requires appropriate IAM permissions on the bucket (e.g., storage.buckets.get).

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

Returns:
  lazy-seq of :gcp.storage/NotificationInfo.

Examples:
  ;; List notifications for a bucket by name
  (gcp.storage/list-notifications \"my-unique-bucket\")
  ;; List notifications using a command map
  (gcp.storage/list-notifications {:bucket \"my-unique-bucket\"})

See Also:
  Validate:     (gcp.storage/discover :validate 'list-notifications [...])
  Schemas:      (gcp.storage/discover :schema :gcp.storage/NotificationInfo {:depth 2})
                (gcp.storage/discover :schema :gcp.storage/NotificationsList {:depth 2})
                (gcp.storage/discover :schema :gcp.storage/bucket-name {:depth 2})
                (gcp.storage/discover :schema :gcp.storage/client {:depth 2})
                (gcp.global/get-schema :gcp.storage/NotificationsList)
                (gcp.global/explain :gcp.storage/NotificationsList <args>)
  Dev Knowledge API (if gcp/developer-knowledge is on classpath):
                (gcp.developer-knowledge/search-document-chunks
                  {:query \"list-notifications\"
                   :filter \"uri = \\\"https://docs.cloud.google.com/storage/*\\\"\"})"
  {:gcp/cmd :gcp.storage/NotificationsList}
  ([cmd]
   (g/check-return! (:returns core/NotificationsList-command)
                    (core/execute! (core/->NotificationsList [cmd]))))
  ([client bucket]
   (g/check-return! (:returns core/NotificationsList-command)
                    (core/execute! (core/->NotificationsList [client bucket])))))

(defn lock-retention-policy
  "Locks a Google Cloud Storage bucket retention policy. Once locked, the policy cannot be unlocked, removed, or shortened.

Semantics: Sync/Blocking · Update/Mutate

Preferred:
  (gcp.storage/lock-retention-policy {:name \"my-bucket\" :metageneration 1})

Pitfalls:
  - Once a retention policy is locked, it cannot be unlocked, removed, or shortened.
  - Requires a local metageneration value in the request; otherwise a StorageException is thrown if it does not match.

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

Returns:
  :gcp.storage/BucketInfo.

Examples:
  ;; Lock a retention policy on a bucket using metageneration matching
  (gcp.storage/lock-retention-policy {:name \"my-bucket\" :metageneration 1} {:metagenerationMatch true})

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
  {:gcp/cmd :gcp.storage/BucketLockRetentionPolicy}
  ([cmd]
   (g/check-return! (:returns core/BucketLockRetentionPolicy-command)
                    (core/execute! (core/->LockRetentionPolicy [cmd]))))
  ([bucketInfo opts]
   (g/check-return! (:returns core/BucketLockRetentionPolicy-command)
                    (core/execute! (core/->LockRetentionPolicy [bucketInfo opts]))))
  ([client bucketInfo opts]
   (g/check-return! (:returns core/BucketLockRetentionPolicy-command)
                    (core/execute! (core/->LockRetentionPolicy [client bucketInfo opts])))))

(defn move-blob
  "Atomically moves a Google Cloud Storage object from a source blob ID to a target blob ID.

Semantics: Sync/Blocking · Update/Mutate

Preferred:
  (gcp.storage/move-blob {:source {:bucket \"my-bucket\" :name \"old-file.txt\"} :target {:bucket \"my-bucket\" :name \"new-file.txt\"}})
  (gcp.storage/move-blob nil {:source {:bucket \"my-bucket\" :name \"old-file.txt\"} :target {:bucket \"my-bucket\" :name \"new-file.txt\"}})

Pitfalls:
  - Atomic move does not support modifying object metadata during the move operation.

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

Returns:
  :gcp.storage/BlobInfo.

Examples:
  ;; Atomically move a blob to a new path within a bucket using the default client
  (gcp.storage/move-blob {:source {:bucket \"my-bucket\" :name \"drafts/doc.txt\"}
                          :target {:bucket \"my-bucket\" :name \"published/doc.txt\"}})

See Also:
  Validate:     (gcp.storage/discover :validate 'move-blob [...])
  Schemas:      (gcp.storage/discover :schema :gcp.storage/BlobInfo {:depth 2})
                (gcp.storage/discover :schema :gcp.storage/BlobMove {:depth 2})
                (gcp.storage/discover :schema :gcp.storage/Storage.MoveBlobRequest {:depth 2})
                (gcp.storage/discover :schema :gcp.storage/client {:depth 2})
                (gcp.global/get-schema :gcp.storage/BlobMove)
                (gcp.global/explain :gcp.storage/BlobMove <args>)
  Dev Knowledge API (if gcp/developer-knowledge is on classpath):
                (gcp.developer-knowledge/search-document-chunks
                  {:query \"move-blob\"
                   :filter \"uri = \\\"https://docs.cloud.google.com/storage/*\\\"\"})"
  {:gcp/cmd :gcp.storage/BlobMove}
  ([cmd]
   (g/check-return! (:returns core/BlobMove-command)
                    (core/execute! (core/->BlobMove [cmd]))))
  ([client request]
   (g/check-return! (:returns core/BlobMove-command)
                    (core/execute! (core/->BlobMove [client request])))))

(defn read-blob
  "Reads all the bytes from a storage blob.

Semantics: Sync/Blocking · Read-only

Preferred:
  (gcp.storage/read-blob \"my-bucket\" \"my-blob\")
  (gcp.storage/read-blob {:bucket \"my-bucket\" :name \"my-blob\"} {:generationMatch true})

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

Returns:
  :bytes.

Examples:
  ;; Read all bytes from a blob using bucket and name
  (gcp.storage/read-blob \"my-unique-bucket\" \"my-blob-name\")
  (gcp.storage/read-blob {:bucket \"my-unique-bucket\" :name \"my-blob-name\" :generation 42} {:generationMatch true})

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
  {:gcp/cmd :gcp.storage/BlobRead}
  ([cmd]
   (g/check-return! (:returns core/BlobRead-command)
                    (core/execute! (core/->BlobRead [cmd]))))
  ([bucket name]
   (g/check-return! (:returns core/BlobRead-command)
                    (core/execute! (core/->BlobRead [bucket name]))))
  ([client bucket name]
   (g/check-return! (:returns core/BlobRead-command)
                    (core/execute! (core/->BlobRead [client bucket name]))))
  ([client bucket name opts]
   (g/check-return! (:returns core/BlobRead-command)
                    (core/execute! (core/->BlobRead [client bucket name opts])))))

(defn reader
  "Returns a ReadChannel for reading the blob's content. If generation is set, reads that version; otherwise reads the latest generation.

Semantics: Streaming · Read-only

Preferred:
  (gcp.storage/reader \"my-bucket\" \"my-blob\")
  (gcp.storage/reader {:bucket \"my-bucket\" :name \"my-blob\"})

Pitfalls:
  - Subsequent reads may throw StorageException if the underlying blob changes (e.g. ETag changes) during consumption.
  - Caller is responsible for closing the returned ReadChannel to release underlying resources.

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

Returns:
  handle com.google.cloud.ReadChannel.

Examples:
  ;; Read blob content using bucket and name
  (let [reader (gcp.storage/reader \"my-unique-bucket\" \"my-blob-name\")]
    (.close reader))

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
  {:gcp/cmd :gcp.storage/BlobReader}
  ([cmd]
   (g/check-return! (:returns core/BlobReader-command)
                    (core/execute! (core/->BlobReader [cmd]))))
  ([bucket name]
   (g/check-return! (:returns core/BlobReader-command)
                    (core/execute! (core/->BlobReader [bucket name]))))
  ([client bucket name]
   (g/check-return! (:returns core/BlobReader-command)
                    (core/execute! (core/->BlobReader [client bucket name]))))
  ([client bucket name opts]
   (g/check-return! (:returns core/BlobReader-command)
                    (core/execute! (core/->BlobReader [client bucket name opts])))))

(defn restore-blob
  "Restores a soft-deleted object to full object status, returning the restored blob. Requires specifying a generation.

Semantics: Sync/Blocking · Update/Mutate

Preferred:
  (gcp.storage/restore-blob {:blobId {:bucket \"my-bucket\" :name \"my-blob\" :generation 1234567890}})

Pitfalls:
  - Must specify a generation in the BlobId; calling this without a generation will fail.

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

Returns:
  :gcp.storage/BlobInfo.

Examples:
  ;; Restore a soft-deleted blob specifying generation
  (gcp.storage/restore-blob {:blobId {:bucket \"my-unique-bucket\" :name \"my-blob-name\" :generation 1640995200000}})

See Also:
  Validate:     (gcp.storage/discover :validate 'restore-blob [...])
  Schemas:      (gcp.storage/discover :schema :gcp.storage/BlobId {:depth 2})
                (gcp.storage/discover :schema :gcp.storage/BlobInfo {:depth 2})
                (gcp.storage/discover :schema :gcp.storage/BlobRestore {:depth 2})
                (gcp.storage/discover :schema :gcp.storage/Storage.BlobRestoreOption {:depth 2})
                (gcp.storage/discover :schema :gcp.storage/client {:depth 2})
                (gcp.global/get-schema :gcp.storage/BlobRestore)
                (gcp.global/explain :gcp.storage/BlobRestore <args>)
  Dev Knowledge API (if gcp/developer-knowledge is on classpath):
                (gcp.developer-knowledge/search-document-chunks
                  {:query \"restore-blob\"
                   :filter \"uri = \\\"https://docs.cloud.google.com/storage/*\\\"\"})"
  {:gcp/cmd :gcp.storage/BlobRestore}
  ([cmd]
   (g/check-return! (:returns core/BlobRestore-command)
                    (core/execute! (core/->BlobRestore [cmd]))))
  ([blobId opts]
   (g/check-return! (:returns core/BlobRestore-command)
                    (core/execute! (core/->BlobRestore [blobId opts]))))
  ([client blobId opts]
   (g/check-return! (:returns core/BlobRestore-command)
                    (core/execute! (core/->BlobRestore [client blobId opts])))))

(defn set-iam-policy
  "Updates the IAM policy on a Cloud Storage bucket using optimistic concurrency control with the policy's etag.

Semantics: Sync/Blocking · Admin/IAM

Preferred:
  (gcp.storage/set-iam-policy \"my-bucket\" {:version 3, :etag \"CAE=\", :bindings [{:role \"roles/storage.objectViewer\", :members [\"allUsers\"]}]})
  (gcp.storage/set-iam-policy {:bucket \"my-bucket\", :policy {:version 3, :etag \"CAE=\", :bindings [{:role \"roles/storage.objectViewer\", :members [\"allUsers\"]}]}})

Pitfalls:
  - Omitting :etag in the policy map overwrites the existing policy blindly, which can cause race conditions and overwrite concurrent updates.
  - The :version field is required in the policy map and must be 0, 1, or 3.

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

Returns:
  :gcp.foreign.com.google.cloud/Policy or nil.

Examples:
  ;; Update bucket IAM policy with optimistic concurrency control using etag
  (gcp.storage/set-iam-policy
    \"my-bucket\"
    {:version 3
     :etag \"CAE=\"
     :bindings [{:role \"roles/storage.objectViewer\"
                 :members [\"allUsers\"]}]})
  ;; Update IAM policy for a requester-pays bucket specifying userProject option
  (gcp.storage/set-iam-policy
    \"my-bucket\"
    {:version 3
     :etag \"CAE=\"
     :bindings [{:role \"roles/storage.objectAdmin\"
                 :members [\"user:admin@example.com\"]}]}
    {:userProject \"billing-project-id\"})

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
  {:gcp/cmd :gcp.storage/IamPolicySet}
  ([cmd]
   (g/check-return! (:returns core/IamPolicySet-command)
                    (core/execute! (core/->IamPolicySet [cmd]))))
  ([bucket policy]
   (g/check-return! (:returns core/IamPolicySet-command)
                    (core/execute! (core/->IamPolicySet [bucket policy]))))
  ([bucket policy opts]
   (g/check-return! (:returns core/IamPolicySet-command)
                    (core/execute! (core/->IamPolicySet [bucket policy opts]))))
  ([client bucket policy opts]
   (g/check-return! (:returns core/IamPolicySet-command)
                    (core/execute! (core/->IamPolicySet [client bucket policy opts])))))

(defn sign-blob-url
  "Generates a signed URL for a blob, allowing temporary access without requiring authentication.

Semantics: Pure local · Read-only

Preferred:
  (gcp.storage/sign-blob-url {:blobInfo {:blobId {:bucket \"my-bucket\" :name \"my-blob\"}} :duration 7 :unit java.util.concurrent.TimeUnit/DAYS})
  (gcp.storage/sign-blob-url {:blobId {:bucket \"my-bucket\" :name \"my-blob\"}} 7 java.util.concurrent.TimeUnit/DAYS {:withV4Signature true})

Pitfalls:
  - By default, signUrl uses V2 signing. For stronger security, use :withV4Signature.
  - Requires a ServiceAccountSigner; throws IllegalStateException if credentials do not support it and no signer is provided.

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

Returns:
  handle java.net.URL.

Examples:
  ;; Generate a V4 signed URL valid for 7 days
  (gcp.storage/sign-blob-url
    {:blobId {:bucket \"my-bucket\" :name \"my-blob\"}}
    7
    java.util.concurrent.TimeUnit/DAYS
    {:withV4Signature true})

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
                   :filter \"uri = \\\"https://docs.cloud.google.com/storage/*\\\"\"})
  Docs:         https://cloud.google.com/storage/docs/access-control#Signed-URLs
                https://cloud.google.com/storage/docs/access-control/signed-urls"
  {:gcp/cmd :gcp.storage/BlobSignUrl}
  ([cmd]
   (g/check-return! (:returns core/BlobSignUrl-command)
                    (core/execute! (core/->BlobSignUrl [cmd]))))
  ([blobInfo duration unit]
   (g/check-return! (:returns core/BlobSignUrl-command)
                    (core/execute! (core/->BlobSignUrl [blobInfo duration unit]))))
  ([client blobInfo duration unit]
   (g/check-return! (:returns core/BlobSignUrl-command)
                    (core/execute! (core/->BlobSignUrl [client blobInfo duration unit]))))
  ([client blobInfo duration unit opts]
   (g/check-return! (:returns core/BlobSignUrl-command)
                    (core/execute! (core/->BlobSignUrl [client blobInfo duration unit opts])))))

(defn sign-post-policy-v4
  "Generates a signed V4 POST policy URL and form fields for HTTP POST uploads to Google Cloud Storage.

Semantics: Pure local · Read-only

Preferred:
  (gcp.storage/sign-post-policy-v4 {:blobId {:bucket \"my-bucket\" :name \"my-object\"}} 7 java.util.concurrent.TimeUnit/DAYS)
  (gcp.storage/sign-post-policy-v4 {:blobInfo {:blobId {:bucket \"my-bucket\" :name \"my-object\"}} :duration 7 :unit java.util.concurrent.TimeUnit/DAYS})

Pitfalls:
  - Requires Service Account credentials capable of signing; standard user or SDK credentials throw IllegalStateException unless :signWith is provided in options.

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

Returns:
  :gcp.storage/PostPolicyV4.

Examples:
  ;; Generate a signed V4 POST policy valid for 7 days
  (gcp.storage/sign-post-policy-v4
    {:blobId {:bucket \"my-bucket\" :name \"uploads/file.txt\"}}
    7
    java.util.concurrent.TimeUnit/DAYS)

See Also:
  Validate:     (gcp.storage/discover :validate 'sign-post-policy-v4 [...])
  Schemas:      (gcp.storage/discover :schema :gcp.storage/BlobInfo {:depth 2})
                (gcp.storage/discover :schema :gcp.storage/BlobSignPostPolicyV4 {:depth 2})
                (gcp.storage/discover :schema :gcp.storage/PostPolicyV4 {:depth 2})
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
                   :filter \"uri = \\\"https://docs.cloud.google.com/storage/*\\\"\"})
  Docs:         https://cloud.google.com/storage/docs/xml-api/post-object#usage_and_examples"
  {:gcp/cmd :gcp.storage/BlobSignPostPolicyV4}
  ([cmd]
   (g/check-return! (:returns core/BlobSignPostPolicyV4-command)
                    (core/execute! (core/->BlobSignPostPolicyV4 [cmd]))))
  ([blobInfo duration unit]
   (g/check-return! (:returns core/BlobSignPostPolicyV4-command)
                    (core/execute! (core/->BlobSignPostPolicyV4 [blobInfo duration unit]))))
  ([client blobInfo duration unit]
   (g/check-return! (:returns core/BlobSignPostPolicyV4-command)
                    (core/execute! (core/->BlobSignPostPolicyV4 [client blobInfo duration unit]))))
  ([client blobInfo duration unit fields]
   (g/check-return! (:returns core/BlobSignPostPolicyV4-command)
                    (core/execute! (core/->BlobSignPostPolicyV4 [client blobInfo duration unit fields]))))
  ([client blobInfo duration unit fields conditions]
   (g/check-return! (:returns core/BlobSignPostPolicyV4-command)
                    (core/execute! (core/->BlobSignPostPolicyV4 [client blobInfo duration unit fields conditions]))))
  ([client blobInfo duration unit fields conditions opts]
   (g/check-return! (:returns core/BlobSignPostPolicyV4-command)
                    (core/execute! (core/->BlobSignPostPolicyV4 [client blobInfo duration unit fields conditions opts])))))

(defn test-iam-permissions
  "Tests whether the caller holds the specified IAM permissions on a bucket, returning a list of booleans corresponding to each permission's order.

Semantics: Sync/Blocking · Read-only

Preferred:
  (gcp.storage/test-iam-permissions \"my-bucket\" [\"storage.buckets.get\" \"storage.buckets.getIamPolicy\"])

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

Returns:
  vector of :boolean.

Examples:
  ;; Test IAM permissions on a bucket
  (gcp.storage/test-iam-permissions \"my-bucket\" [\"storage.buckets.get\"])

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
  {:gcp/cmd :gcp.storage/IamPermissionsTest}
  ([cmd]
   (g/check-return! (:returns core/IamPermissionsTest-command)
                    (core/execute! (core/->IamPermissionsTest [cmd]))))
  ([bucket permissions]
   (g/check-return! (:returns core/IamPermissionsTest-command)
                    (core/execute! (core/->IamPermissionsTest [bucket permissions]))))
  ([bucket permissions opts]
   (g/check-return! (:returns core/IamPermissionsTest-command)
                    (core/execute! (core/->IamPermissionsTest [bucket permissions opts]))))
  ([client bucket permissions opts]
   (g/check-return! (:returns core/IamPermissionsTest-command)
                    (core/execute! (core/->IamPermissionsTest [client bucket permissions opts])))))

(defn update-acl
  "Updates an Access Control List (ACL) entry on a specified Cloud Storage bucket or object.

Semantics: Sync/Blocking · Admin/IAM

Pitfalls:
  - ACL updates overwrite existing permissions for the given entity; ensure exact role (\"OWNER\", \"READER\", \"WRITER\") and entity specifications.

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

Returns:
  :gcp.storage/Acl.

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
  {:gcp/cmd :gcp.storage/AclUpdate}
  ([cmd]
   (g/check-return! (:returns core/AclUpdate-command)
                    (core/execute! (core/->AclUpdate [cmd]))))
  ([blobId acl]
   (g/check-return! (:returns core/AclUpdate-command)
                    (core/execute! (core/->AclUpdate [blobId acl]))))
  ([client blobId acl]
   (g/check-return! (:returns core/AclUpdate-command)
                    (core/execute! (core/->AclUpdate [client blobId acl]))))
  ([client bucket acl opts]
   (g/check-return! (:returns core/AclUpdate-command)
                    (core/execute! (core/->AclUpdate [client bucket acl opts])))))

(defn update-blob
  "Updates properties of a Google Cloud Storage blob, optionally enforcing precondition options.

Semantics: Sync/Blocking · Update/Mutate

Preferred:
  (gcp.storage/update-blob {:blobId {:bucket \"my-bucket\" :name \"my-file.txt\"} :contentType \"text/plain\"})
  (gcp.storage/update-blob {:blobId {:bucket \"my-bucket\" :name \"my-file.txt\"} :contentType \"application/json\"} {:metagenerationMatch true})

Pitfalls:
  - Throws StorageException (HTTP 412) if precondition options such as :metagenerationMatch fail.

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

Returns:
  :gcp.storage/BlobInfo.

Examples:
  ;; Update the content type of an existing blob
  (gcp.storage/update-blob
    {:blobId {:bucket \"my-bucket\" :name \"my-file.txt\"}
     :contentType \"application/json\"})
  ;; Update blob properties with preconditions using a command map
  (gcp.storage/update-blob
    {:blobInfo {:blobId {:bucket \"my-bucket\" :name \"my-file.txt\"}
                :contentType \"text/plain\"}
     :opts {:metagenerationMatch true}})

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
                   :filter \"uri = \\\"https://docs.cloud.google.com/storage/*\\\"\"})
  Docs:         https://cloud.google.com/storage/docs/json_api/v1/objects/update
                https://cloud.google.com/storage/docs/json_api/v1/objects/update</a"
  {:gcp/cmd :gcp.storage/BlobUpdate}
  ([cmd]
   (g/check-return! (:returns core/BlobUpdate-command)
                    (core/execute! (core/->BlobUpdate [cmd]))))
  ([blobInfo opts]
   (g/check-return! (:returns core/BlobUpdate-command)
                    (core/execute! (core/->BlobUpdate [blobInfo opts]))))
  ([client blobInfo opts]
   (g/check-return! (:returns core/BlobUpdate-command)
                    (core/execute! (core/->BlobUpdate [client blobInfo opts])))))

(defn update-bucket
  "Updates configuration and metadata for an existing Google Cloud Storage bucket.

Semantics: Sync/Blocking · Update/Mutate

Preferred:
  (gcp.storage/update-bucket {:name \"my-bucket\" :versioningEnabled true})
  (gcp.storage/update-bucket {:name \"my-bucket\" :versioningEnabled true} {:userProject \"my-project\"})

Pitfalls:
  - Metageneration options (:metagenerationMatch, :metagenerationNotMatch) can be used to avoid race conditions during updates.
  - Requires storage.buckets.update IAM permission on the target bucket.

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

Returns:
  :gcp.storage/BucketInfo.

Examples:
  ;; Enable versioning on a bucket
  (gcp.storage/update-bucket {:name \"my-bucket\" :versioningEnabled true})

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
  {:gcp/cmd :gcp.storage/BucketUpdate}
  ([cmd]
   (g/check-return! (:returns core/BucketUpdate-command)
                    (core/execute! (core/->BucketUpdate [cmd]))))
  ([bucketInfo opts]
   (g/check-return! (:returns core/BucketUpdate-command)
                    (core/execute! (core/->BucketUpdate [bucketInfo opts]))))
  ([client bucketInfo opts]
   (g/check-return! (:returns core/BucketUpdate-command)
                    (core/execute! (core/->BucketUpdate [client bucketInfo opts])))))

(defn update-default-acl
  "Updates a default blob ACL entry on the specified Cloud Storage bucket.

Semantics: Sync/Blocking · Admin/IAM

Preferred:
  (gcp.storage/update-default-acl \"my-unique-bucket\" {:entity {:type \"USER\", :email \"user@example.com\"}, :role \"OWNER\"})
  (gcp.storage/update-default-acl nil \"my-unique-bucket\" {:entity {:type \"USER\", :email \"user@example.com\"}, :role \"OWNER\"})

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

Returns:
  :gcp.storage/Acl.

Examples:
  [;; Update a default ACL entry on a bucket
    (gcp.storage/update-default-acl \"my-unique-bucket\" {:entity {:type \"USER\", :email \"user@example.com\"}, :role \"OWNER\"})]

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
  {:gcp/cmd :gcp.storage/DefaultAclUpdate}
  ([cmd]
   (g/check-return! (:returns core/DefaultAclUpdate-command)
                    (core/execute! (core/->DefaultAclUpdate [cmd]))))
  ([bucket acl]
   (g/check-return! (:returns core/DefaultAclUpdate-command)
                    (core/execute! (core/->DefaultAclUpdate [bucket acl]))))
  ([client bucket acl]
   (g/check-return! (:returns core/DefaultAclUpdate-command)
                    (core/execute! (core/->DefaultAclUpdate [client bucket acl])))))

(defn update-hmac-key
  "Updates the state of an HMAC key and returns the updated metadata.

Semantics: Sync/Blocking · Update/Mutate

Preferred:
  (gcp.storage/update-hmac-key {:hmacKeyMetadata {:serviceAccount {:email \"service-account@my-project.iam.gserviceaccount.com\"} :state \"ACTIVE\"} :state \"INACTIVE\"})
  (gcp.storage/update-hmac-key {:hmacKeyMetadata {:serviceAccount {:email \"service-account@my-project.iam.gserviceaccount.com\"}} :state \"INACTIVE\"})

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

Returns:
  :gcp.storage/HmacKey.HmacKeyMetadata.

Examples:
  ;; Update the state of an HMAC key to INACTIVE
  (gcp.storage/update-hmac-key
    {:hmacKeyMetadata {:serviceAccount {:email \"service-account@my-project.iam.gserviceaccount.com\"}
                       :accessId \"GOOG1234567890EXAMPLE\"}
     :state \"INACTIVE\"})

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
  {:gcp/cmd :gcp.storage/HmacKeyUpdate}
  ([cmd]
   (g/check-return! (:returns core/HmacKeyUpdate-command)
                    (core/execute! (core/->HmacKeyUpdate [cmd]))))
  ([hmacKeyMetadata state]
   (g/check-return! (:returns core/HmacKeyUpdate-command)
                    (core/execute! (core/->HmacKeyUpdate [hmacKeyMetadata state]))))
  ([hmacKeyMetadata state opts]
   (g/check-return! (:returns core/HmacKeyUpdate-command)
                    (core/execute! (core/->HmacKeyUpdate [hmacKeyMetadata state opts]))))
  ([client hmacKeyMetadata state opts]
   (g/check-return! (:returns core/HmacKeyUpdate-command)
                    (core/execute! (core/->HmacKeyUpdate [client hmacKeyMetadata state opts])))))

(defn update-many-blobs
  "Updates multiple blobs in a single batch request, merging original properties with the provided BlobInfo objects.

Semantics: Sync/Blocking · Update/Mutate

Preferred:
  (gcp.storage/update-many-blobs [{:blobId {:bucket \"my-unique-bucket\" :name \"my-blob-name1\"} :contentType \"text/plain\"}])
  (gcp.storage/update-many-blobs nil [{:blobId {:bucket \"my-unique-bucket\" :name \"my-blob-name1\"} :contentType \"text/plain\"}])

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

Returns:
  lazy-seq of :gcp.storage/BlobInfo.

Examples:
  ;; Update content type for multiple blobs in bucket my-unique-bucket
  (gcp.storage/update-many-blobs [{:blobId {:bucket \"my-unique-bucket\" :name \"blob1\"} :contentType \"text/plain\"} {:blobId {:bucket \"my-unique-bucket\" :name \"blob2\"} :contentType \"text/plain\"}])

See Also:
  Validate:     (gcp.storage/discover :validate 'update-many-blobs [...])
  Schemas:      (gcp.storage/discover :schema :gcp.storage/BlobInfo {:depth 2})
                (gcp.storage/discover :schema :gcp.storage/BlobUpdateMany {:depth 2})
                (gcp.storage/discover :schema :gcp.storage/client {:depth 2})
                (gcp.global/get-schema :gcp.storage/BlobUpdateMany)
                (gcp.global/explain :gcp.storage/BlobUpdateMany <args>)
  Dev Knowledge API (if gcp/developer-knowledge is on classpath):
                (gcp.developer-knowledge/search-document-chunks
                  {:query \"update-many-blobs\"
                   :filter \"uri = \\\"https://docs.cloud.google.com/storage/*\\\"\"})"
  {:gcp/cmd :gcp.storage/BlobUpdateMany}
  ([cmd]
   (g/check-return! (:returns core/BlobUpdateMany-command)
                    (core/execute! (core/->BlobUpdateMany [cmd]))))
  ([client blobInfos]
   (g/check-return! (:returns core/BlobUpdateMany-command)
                    (core/execute! (core/->BlobUpdateMany [client blobInfos])))))

(defn writer
  "Creates a write channel for uploading content to a Google Cloud Storage blob or via a signed URL.

Semantics: Streaming · Create/Write

Preferred:
  (gcp.storage/writer {:blobId {:bucket \"my-bucket\", :name \"my-file.txt\"}, :contentType \"text/plain\"})
  (gcp.storage/writer {:blobId {:bucket \"my-bucket\", :name \"my-file.txt\"}} {:doesNotExist true, :predefinedAcl \"PRIVATE\"})

Pitfalls:
  - Returns a com.google.cloud.WriteChannel which must be flushed and closed after writing to finalize blob creation.
  - MD5 and CRC32C checksums specified in blobInfo are ignored by default unless explicitly enabled via option maps like :crc32cMatch.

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

Returns:
  handle com.google.cloud.WriteChannel.

Examples:
  ;; Obtain a write channel for creating a new text blob
  (gcp.storage/writer {:blobId {:bucket \"my-bucket\", :name \"logs/app.log\"}, :contentType \"text/plain\"})
  ;; Obtain a write channel ensuring the object does not already exist
  (gcp.storage/writer {:blobId {:bucket \"my-bucket\", :name \"data.csv\"}} {:doesNotExist true, :predefinedAcl \"PRIVATE\"})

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
  {:gcp/cmd :gcp.storage/BlobWriter}
  ([cmd]
   (g/check-return! (:returns core/BlobWriter-command)
                    (core/execute! (core/->BlobWriter [cmd]))))
  ([blobInfo opts]
   (g/check-return! (:returns core/BlobWriter-command)
                    (core/execute! (core/->BlobWriter [blobInfo opts]))))
  ([client blobInfo opts]
   (g/check-return! (:returns core/BlobWriter-command)
                    (core/execute! (core/->BlobWriter [client blobInfo opts])))))
