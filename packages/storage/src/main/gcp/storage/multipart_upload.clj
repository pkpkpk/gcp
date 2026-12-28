;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.storage.multipart-upload
  {:gcp.dev/facade-hash "2ff292c7-0a57-5b66-9305-f94afdf9ccaa"}
  (:require
   [gcp.storage.multipart-upload.core :as core]
   [gcp.global :as g]
   [gcp.global.discovery :as discovery]
   [gcp.global.manifest :as manifest]))

(def client core/client)

(defn discover
  "Unified discovery & validation entry point for gcp.storage.multipart-upload."
  ([] (discovery/discover 'gcp.storage.multipart-upload))
  ([action & args] (apply discovery/discover 'gcp.storage.multipart-upload action args)))

(defn build-info
  "Returns build and SDK version metadata for gcp.storage.multipart-upload."
  []
  (manifest/build-info 'gcp.storage.multipart-upload))

#!----------------------------------------------------------------------------------------------------------------------
#! OPERATIONS

(defn abort-multipart-upload
  "Aborts an in-progress multipart upload and frees storage consumed by previously uploaded parts.

Semantics: Sync/Blocking · Destructive

Preferred:
  (gcp.storage.multipart-upload/abort-multipart-upload {:request {:bucket \"my-bucket\" :key \"my-object\" :uploadId \"upload-123\"}})
  (gcp.storage.multipart-upload/abort-multipart-upload nil {:bucket \"my-bucket\" :key \"my-object\" :uploadId \"upload-123\"})

Pitfalls:
  - Aborting an upload invalidates all previously uploaded parts; any parts currently in flight may fail or be orphaned.
  - Request map keys must match camelCase schema specifications (e.g., :uploadId, :userProject).

Arities:
  1 arg:
    (gcp.storage.multipart-upload/abort-multipart-upload <cmd>)
    (gcp.storage.multipart-upload/abort-multipart-upload <request>)
  2 args:
    (gcp.storage.multipart-upload/abort-multipart-upload <client> <request>)

Parameters:
  <client>  :gcp.storage.multipart-upload.core/client — A MultipartUploadClient instance, MultipartUploadSettings map/instance, or nil for the default client.
  <cmd>     :gcp.storage.multipart-upload.core/AbortMultipartUpload — {:client :gcp.storage.multipart-upload.core/client (opt), :op {:= :gcp.storage.multipart-upload.core/AbortMultipartUpload} (opt), :request :gcp.storage.multipartupload.model/AbortMultipartUploadRequest (req)}
  <request> :gcp.storage.multipartupload.model/AbortMultipartUploadRequest

Returns:
  :gcp.storage.multipartupload.model/AbortMultipartUploadResponse.

Examples:
  ;; Abort a multipart upload using the default client
  (gcp.storage.multipart-upload/abort-multipart-upload {:request {:bucket \"my-bucket\" :key \"large-file.zip\" :uploadId \"upload-xyz-789\"}})
  ;; Abort a multipart upload with an explicit client and user project
  (gcp.storage.multipart-upload/abort-multipart-upload nil {:bucket \"my-bucket\" :key \"large-file.zip\" :uploadId \"upload-xyz-789\" :userProject \"billing-project-id\"})

See Also:
  Validate:     (gcp.storage.multipart-upload/discover :validate 'abort-multipart-upload [...])
  Schemas:      (gcp.storage.multipart-upload/discover :schema :gcp.storage.multipart-upload.core/AbortMultipartUpload {:depth 2})
                (gcp.storage.multipart-upload/discover :schema :gcp.storage.multipart-upload.core/client {:depth 2})
                (gcp.storage.multipart-upload/discover :schema :gcp.storage.multipartupload.model/AbortMultipartUploadRequest {:depth 2})
                (gcp.storage.multipart-upload/discover :schema :gcp.storage.multipartupload.model/AbortMultipartUploadResponse {:depth 2})
                (gcp.global/get-schema :gcp.storage.multipart-upload.core/AbortMultipartUpload)
                (gcp.global/explain :gcp.storage.multipart-upload.core/AbortMultipartUpload <args>)
  Dev Knowledge API (if gcp/developer-knowledge is on classpath):
                (gcp.developer-knowledge/search-document-chunks
                  {:query \"abort-multipart-upload\"
                   :filter \"uri = \\\"https://docs.cloud.google.com/storage/*\\\"\"})"
  {:gcp/cmd :gcp.storage.multipart-upload.core/AbortMultipartUpload}
  ([cmd]
   (g/check-return! (:returns core/AbortMultipartUpload-command)
                    (core/execute! (core/->AbortMultipartUpload [cmd]))))
  ([client request]
   (g/check-return! (:returns core/AbortMultipartUpload-command)
                    (core/execute! (core/->AbortMultipartUpload [client request])))))

(defn complete-multipart-upload
  "Completes a Google Cloud Storage multipart upload for a specified bucket, object key, and upload ID.

Semantics: Sync/Blocking · Create/Write

Preferred:
  (gcp.storage.multipart-upload/complete-multipart-upload {:request {:bucket \"my-bucket\" :key \"my-object\" :uploadId \"upload-123\"}})
  (gcp.storage.multipart-upload/complete-multipart-upload {:bucket \"my-bucket\" :key \"my-object\" :uploadId \"upload-123\"})

Pitfalls:
  - Requires a valid uploadId obtained when initiating the multipart upload.
  - All referenced parts must be successfully uploaded prior to completion.

Arities:
  1 arg:
    (gcp.storage.multipart-upload/complete-multipart-upload <cmd>)
    (gcp.storage.multipart-upload/complete-multipart-upload <request>)
  2 args:
    (gcp.storage.multipart-upload/complete-multipart-upload <client> <request>)

Parameters:
  <client>  :gcp.storage.multipart-upload.core/client — A MultipartUploadClient instance, MultipartUploadSettings map/instance, or nil for the default client.
  <cmd>     :gcp.storage.multipart-upload.core/CompleteMultipartUpload — {:client :gcp.storage.multipart-upload.core/client (opt), :op {:= :gcp.storage.multipart-upload.core/CompleteMultipartUpload} (opt), :request :gcp.storage.multipartupload.model/CompleteMultipartUploadRequest (req)}
  <request> :gcp.storage.multipartupload.model/CompleteMultipartUploadRequest

Returns:
  :gcp.storage.multipartupload.model/CompleteMultipartUploadResponse.

Examples:
  ;; Complete a multipart upload using a command map
  (gcp.storage.multipart-upload/complete-multipart-upload {:request {:bucket \"my-bucket\" :key \"data/file.csv\" :uploadId \"upload-123\"}})
  ;; Complete a multipart upload passing the request map directly
  (gcp.storage.multipart-upload/complete-multipart-upload {:bucket \"my-bucket\" :key \"data/file.csv\" :uploadId \"upload-123\"})

See Also:
  Validate:     (gcp.storage.multipart-upload/discover :validate 'complete-multipart-upload [...])
  Schemas:      (gcp.storage.multipart-upload/discover :schema :gcp.storage.multipart-upload.core/CompleteMultipartUpload {:depth 2})
                (gcp.storage.multipart-upload/discover :schema :gcp.storage.multipart-upload.core/client {:depth 2})
                (gcp.storage.multipart-upload/discover :schema :gcp.storage.multipartupload.model/CompleteMultipartUploadRequest {:depth 2})
                (gcp.storage.multipart-upload/discover :schema :gcp.storage.multipartupload.model/CompleteMultipartUploadResponse {:depth 2})
                (gcp.global/get-schema :gcp.storage.multipart-upload.core/CompleteMultipartUpload)
                (gcp.global/explain :gcp.storage.multipart-upload.core/CompleteMultipartUpload <args>)
  Dev Knowledge API (if gcp/developer-knowledge is on classpath):
                (gcp.developer-knowledge/search-document-chunks
                  {:query \"complete-multipart-upload\"
                   :filter \"uri = \\\"https://docs.cloud.google.com/storage/*\\\"\"})"
  {:gcp/cmd :gcp.storage.multipart-upload.core/CompleteMultipartUpload}
  ([cmd]
   (g/check-return! (:returns core/CompleteMultipartUpload-command)
                    (core/execute! (core/->CompleteMultipartUpload [cmd]))))
  ([client request]
   (g/check-return! (:returns core/CompleteMultipartUpload-command)
                    (core/execute! (core/->CompleteMultipartUpload [client request])))))

(defn create-multipart-upload
  "Creates a new multipart upload session for a Cloud Storage object.

Semantics: Sync/Blocking · Create/Write

Preferred:
  (gcp.storage.multipart-upload/create-multipart-upload {:bucket \"my-bucket\", :key \"path/to/file.txt\"})
  (gcp.storage.multipart-upload/create-multipart-upload {:request {:bucket \"my-bucket\", :key \"path/to/file.txt\", :contentType \"text/plain\"}})

Pitfalls:
  - Requires storage.objects.create permission on the target GCS bucket.
  - Must use exact camelCase keys for request configuration maps.

Arities:
  1 arg:
    (gcp.storage.multipart-upload/create-multipart-upload <cmd>)
    (gcp.storage.multipart-upload/create-multipart-upload <request>)
  2 args:
    (gcp.storage.multipart-upload/create-multipart-upload <client> <request>)

Parameters:
  <client>  :gcp.storage.multipart-upload.core/client — A MultipartUploadClient instance, MultipartUploadSettings map/instance, or nil for the default client.
  <cmd>     :gcp.storage.multipart-upload.core/CreateMultipartUpload — {:client :gcp.storage.multipart-upload.core/client (opt), :op {:= :gcp.storage.multipart-upload.core/CreateMultipartUpload} (opt), :request :gcp.storage.multipartupload.model/CreateMultipartUploadRequest (req)}
  <request> :gcp.storage.multipartupload.model/CreateMultipartUploadRequest

Returns:
  :gcp.storage.multipartupload.model/CreateMultipartUploadResponse.

Examples:
  ;; Initiate a multipart upload using a request map
  (gcp.storage.multipart-upload/create-multipart-upload {:bucket \"my-bucket\", :key \"uploads/data.bin\", :contentType \"application/octet-stream\"})

See Also:
  Validate:     (gcp.storage.multipart-upload/discover :validate 'create-multipart-upload [...])
  Schemas:      (gcp.storage.multipart-upload/discover :schema :gcp.storage.multipart-upload.core/CreateMultipartUpload {:depth 2})
                (gcp.storage.multipart-upload/discover :schema :gcp.storage.multipart-upload.core/client {:depth 2})
                (gcp.storage.multipart-upload/discover :schema :gcp.storage.multipartupload.model/CreateMultipartUploadRequest {:depth 2})
                (gcp.storage.multipart-upload/discover :schema :gcp.storage.multipartupload.model/CreateMultipartUploadResponse {:depth 2})
                (gcp.global/get-schema :gcp.storage.multipart-upload.core/CreateMultipartUpload)
                (gcp.global/explain :gcp.storage.multipart-upload.core/CreateMultipartUpload <args>)
  Dev Knowledge API (if gcp/developer-knowledge is on classpath):
                (gcp.developer-knowledge/search-document-chunks
                  {:query \"create-multipart-upload\"
                   :filter \"uri = \\\"https://docs.cloud.google.com/storage/*\\\"\"})"
  {:gcp/cmd :gcp.storage.multipart-upload.core/CreateMultipartUpload}
  ([cmd]
   (g/check-return! (:returns core/CreateMultipartUpload-command)
                    (core/execute! (core/->CreateMultipartUpload [cmd]))))
  ([client request]
   (g/check-return! (:returns core/CreateMultipartUpload-command)
                    (core/execute! (core/->CreateMultipartUpload [client request])))))

(defn list-multipart-uploads
  "Lists all multipart uploads in a bucket. @since 2.61.0

Semantics: Lazy seq · Read-only

Arities:
  1 arg:
    (gcp.storage.multipart-upload/list-multipart-uploads <cmd>)
    (gcp.storage.multipart-upload/list-multipart-uploads <request>)
  2 args:
    (gcp.storage.multipart-upload/list-multipart-uploads <client> <request>)

Parameters:
  <client>  :gcp.storage.multipart-upload.core/client — A MultipartUploadClient instance, MultipartUploadSettings map/instance, or nil for the default client.
  <cmd>     :gcp.storage.multipart-upload.core/ListMultipartUploads — {:client :gcp.storage.multipart-upload.core/client (opt), :op {:= :gcp.storage.multipart-upload.core/ListMultipartUploads} (opt), :request :gcp.storage.multipartupload.model/ListMultipartUploadsRequest (req)}
  <request> :gcp.storage.multipartupload.model/ListMultipartUploadsRequest

Returns:
  :gcp.storage.multipartupload.model/ListMultipartUploadsResponse.

See Also:
  Validate:     (gcp.storage.multipart-upload/discover :validate 'list-multipart-uploads [...])
  Schemas:      (gcp.storage.multipart-upload/discover :schema :gcp.storage.multipart-upload.core/ListMultipartUploads {:depth 2})
                (gcp.storage.multipart-upload/discover :schema :gcp.storage.multipart-upload.core/client {:depth 2})
                (gcp.storage.multipart-upload/discover :schema :gcp.storage.multipartupload.model/ListMultipartUploadsRequest {:depth 2})
                (gcp.storage.multipart-upload/discover :schema :gcp.storage.multipartupload.model/ListMultipartUploadsResponse {:depth 2})
                (gcp.global/get-schema :gcp.storage.multipart-upload.core/ListMultipartUploads)
                (gcp.global/explain :gcp.storage.multipart-upload.core/ListMultipartUploads <args>)
  Dev Knowledge API (if gcp/developer-knowledge is on classpath):
                (gcp.developer-knowledge/search-document-chunks
                  {:query \"list-multipart-uploads\"
                   :filter \"uri = \\\"https://docs.cloud.google.com/storage/*\\\"\"})"
  {:gcp/cmd :gcp.storage.multipart-upload.core/ListMultipartUploads}
  ([cmd]
   (g/check-return! (:returns core/ListMultipartUploads-command)
                    (core/execute! (core/->ListMultipartUploads [cmd]))))
  ([client request]
   (g/check-return! (:returns core/ListMultipartUploads-command)
                    (core/execute! (core/->ListMultipartUploads [client request])))))

(defn list-parts
  "Lists the parts that have been uploaded for a specific multipart upload. @since 2.60.0

Semantics: Lazy seq · Read-only

Arities:
  1 arg:
    (gcp.storage.multipart-upload/list-parts <cmd>)
    (gcp.storage.multipart-upload/list-parts <listPartsRequest>)
  2 args:
    (gcp.storage.multipart-upload/list-parts <client> <listPartsRequest>)

Parameters:
  <client>           :gcp.storage.multipart-upload.core/client — A MultipartUploadClient instance, MultipartUploadSettings map/instance, or nil for the default client.
  <cmd>              :gcp.storage.multipart-upload.core/ListParts — {:client :gcp.storage.multipart-upload.core/client (opt), :listPartsRequest :gcp.storage.multipartupload.model/ListPartsRequest (req), :op {:= :gcp.storage.multipart-upload.core/ListParts} (opt)}
  <listPartsRequest> :gcp.storage.multipartupload.model/ListPartsRequest

Returns:
  :gcp.storage.multipartupload.model/ListPartsResponse.

See Also:
  Validate:     (gcp.storage.multipart-upload/discover :validate 'list-parts [...])
  Schemas:      (gcp.storage.multipart-upload/discover :schema :gcp.storage.multipart-upload.core/ListParts {:depth 2})
                (gcp.storage.multipart-upload/discover :schema :gcp.storage.multipart-upload.core/client {:depth 2})
                (gcp.storage.multipart-upload/discover :schema :gcp.storage.multipartupload.model/ListPartsRequest {:depth 2})
                (gcp.storage.multipart-upload/discover :schema :gcp.storage.multipartupload.model/ListPartsResponse {:depth 2})
                (gcp.global/get-schema :gcp.storage.multipart-upload.core/ListParts)
                (gcp.global/explain :gcp.storage.multipart-upload.core/ListParts <args>)
  Dev Knowledge API (if gcp/developer-knowledge is on classpath):
                (gcp.developer-knowledge/search-document-chunks
                  {:query \"list-parts\"
                   :filter \"uri = \\\"https://docs.cloud.google.com/storage/*\\\"\"})"
  {:gcp/cmd :gcp.storage.multipart-upload.core/ListParts}
  ([cmd]
   (g/check-return! (:returns core/ListParts-command)
                    (core/execute! (core/->ListParts [cmd]))))
  ([client listPartsRequest]
   (g/check-return! (:returns core/ListParts-command)
                    (core/execute! (core/->ListParts [client listPartsRequest])))))

(defn upload-part
  "Uploads a part in a multipart upload.

Semantics: Sync/Blocking · Create/Write

Preferred:
  (gcp.storage.multipart-upload/upload-part {:request {:bucket \"my-bucket\" :key \"my-object\" :uploadId \"upload-id\" :partNumber 1} :requestBody \"part-content\"})
  (gcp.storage.multipart-upload/upload-part {:bucket \"my-bucket\" :key \"my-object\" :uploadId \"upload-id\" :partNumber 1} \"part-content\")

Arities:
  1 arg:
    (gcp.storage.multipart-upload/upload-part <cmd>)
  2 args:
    (gcp.storage.multipart-upload/upload-part <request> <requestBody>)
  3 args:
    (gcp.storage.multipart-upload/upload-part <client> <request> <requestBody>)

Parameters:
  <client>      :gcp.storage.multipart-upload.core/client — A MultipartUploadClient instance, MultipartUploadSettings map/instance, or nil for the default client.
  <cmd>         :gcp.storage.multipart-upload.core/UploadPart — {:client :gcp.storage.multipart-upload.core/client (opt), :op {:= :gcp.storage.multipart-upload.core/UploadPart} (opt), :request :gcp.storage.multipartupload.model/UploadPartRequest (req), :requestBody :gcp.storage/RequestBody (req)}
  <request>     :gcp.storage.multipartupload.model/UploadPartRequest
  <requestBody> :gcp.storage/RequestBody — Payload for MultipartUploadClient.uploadPart

Returns:
  :gcp.storage.multipartupload.model/UploadPartResponse.

Examples:
  ;; Upload a part in a multipart upload
  (gcp.storage.multipart-upload/upload-part
    {:request {:bucket \"my-bucket\"
               :key \"my-object\"
               :uploadId \"upload-id\"
               :partNumber 1}
     :requestBody \"payload-bytes-or-string\"})

See Also:
  Validate:     (gcp.storage.multipart-upload/discover :validate 'upload-part [...])
  Schemas:      (gcp.storage.multipart-upload/discover :schema :gcp.storage/RequestBody {:depth 2})
                (gcp.storage.multipart-upload/discover :schema :gcp.storage.multipart-upload.core/UploadPart {:depth 2})
                (gcp.storage.multipart-upload/discover :schema :gcp.storage.multipart-upload.core/client {:depth 2})
                (gcp.storage.multipart-upload/discover :schema :gcp.storage.multipartupload.model/UploadPartRequest {:depth 2})
                (gcp.storage.multipart-upload/discover :schema :gcp.storage.multipartupload.model/UploadPartResponse {:depth 2})
                (gcp.global/get-schema :gcp.storage.multipart-upload.core/UploadPart)
                (gcp.global/explain :gcp.storage.multipart-upload.core/UploadPart <args>)
  Dev Knowledge API (if gcp/developer-knowledge is on classpath):
                (gcp.developer-knowledge/search-document-chunks
                  {:query \"upload-part\"
                   :filter \"uri = \\\"https://docs.cloud.google.com/storage/*\\\"\"})"
  {:gcp/cmd :gcp.storage.multipart-upload.core/UploadPart}
  ([cmd]
   (g/check-return! (:returns core/UploadPart-command)
                    (core/execute! (core/->UploadPart [cmd]))))
  ([request requestBody]
   (g/check-return! (:returns core/UploadPart-command)
                    (core/execute! (core/->UploadPart [request requestBody]))))
  ([client request requestBody]
   (g/check-return! (:returns core/UploadPart-command)
                    (core/execute! (core/->UploadPart [client request requestBody])))))
