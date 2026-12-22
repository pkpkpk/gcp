;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.storage.multipart-upload
  {:gcp.dev/facade-hash "1dd5cbab-2680-5b56-8924-3f51ece5f19b"}
  (:require
   [gcp.storage.multipart-upload.core :as core]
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
  "Invokes gcp.storage.multipart-upload/abort-multipart-upload.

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

See Also:
  Validate:     (gcp.storage.multipart-upload/discover :validate 'abort-multipart-upload [...])
  Schemas:      (gcp.storage.multipart-upload/discover :schema :gcp.storage.multipart-upload.core/AbortMultipartUpload {:depth 2})
                (gcp.storage.multipart-upload/discover :schema :gcp.storage.multipart-upload.core/client {:depth 2})
                (gcp.storage.multipart-upload/discover :schema :gcp.storage.multipartupload.model/AbortMultipartUploadRequest {:depth 2})
                (gcp.global/get-schema :gcp.storage.multipart-upload.core/AbortMultipartUpload)
                (gcp.global/explain :gcp.storage.multipart-upload.core/AbortMultipartUpload <args>)
  Dev Knowledge API (if gcp/developer-knowledge is on classpath):
                (gcp.developer-knowledge/search-document-chunks
                  {:query \"abort-multipart-upload\"
                   :filter \"uri = \\\"https://docs.cloud.google.com/storage/*\\\"\"})"
  [& args]
  (core/execute! (core/->AbortMultipartUpload (vec args))))

(defn complete-multipart-upload
  "Invokes gcp.storage.multipart-upload/complete-multipart-upload.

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

See Also:
  Validate:     (gcp.storage.multipart-upload/discover :validate 'complete-multipart-upload [...])
  Schemas:      (gcp.storage.multipart-upload/discover :schema :gcp.storage.multipart-upload.core/CompleteMultipartUpload {:depth 2})
                (gcp.storage.multipart-upload/discover :schema :gcp.storage.multipart-upload.core/client {:depth 2})
                (gcp.storage.multipart-upload/discover :schema :gcp.storage.multipartupload.model/CompleteMultipartUploadRequest {:depth 2})
                (gcp.global/get-schema :gcp.storage.multipart-upload.core/CompleteMultipartUpload)
                (gcp.global/explain :gcp.storage.multipart-upload.core/CompleteMultipartUpload <args>)
  Dev Knowledge API (if gcp/developer-knowledge is on classpath):
                (gcp.developer-knowledge/search-document-chunks
                  {:query \"complete-multipart-upload\"
                   :filter \"uri = \\\"https://docs.cloud.google.com/storage/*\\\"\"})"
  [& args]
  (core/execute! (core/->CompleteMultipartUpload (vec args))))

(defn create-multipart-upload
  "Invokes gcp.storage.multipart-upload/create-multipart-upload.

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

See Also:
  Validate:     (gcp.storage.multipart-upload/discover :validate 'create-multipart-upload [...])
  Schemas:      (gcp.storage.multipart-upload/discover :schema :gcp.storage.multipart-upload.core/CreateMultipartUpload {:depth 2})
                (gcp.storage.multipart-upload/discover :schema :gcp.storage.multipart-upload.core/client {:depth 2})
                (gcp.storage.multipart-upload/discover :schema :gcp.storage.multipartupload.model/CreateMultipartUploadRequest {:depth 2})
                (gcp.global/get-schema :gcp.storage.multipart-upload.core/CreateMultipartUpload)
                (gcp.global/explain :gcp.storage.multipart-upload.core/CreateMultipartUpload <args>)
  Dev Knowledge API (if gcp/developer-knowledge is on classpath):
                (gcp.developer-knowledge/search-document-chunks
                  {:query \"create-multipart-upload\"
                   :filter \"uri = \\\"https://docs.cloud.google.com/storage/*\\\"\"})"
  [& args]
  (core/execute! (core/->CreateMultipartUpload (vec args))))

(defn list-multipart-uploads
  "Invokes gcp.storage.multipart-upload/list-multipart-uploads.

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

See Also:
  Validate:     (gcp.storage.multipart-upload/discover :validate 'list-multipart-uploads [...])
  Schemas:      (gcp.storage.multipart-upload/discover :schema :gcp.storage.multipart-upload.core/ListMultipartUploads {:depth 2})
                (gcp.storage.multipart-upload/discover :schema :gcp.storage.multipart-upload.core/client {:depth 2})
                (gcp.storage.multipart-upload/discover :schema :gcp.storage.multipartupload.model/ListMultipartUploadsRequest {:depth 2})
                (gcp.global/get-schema :gcp.storage.multipart-upload.core/ListMultipartUploads)
                (gcp.global/explain :gcp.storage.multipart-upload.core/ListMultipartUploads <args>)
  Dev Knowledge API (if gcp/developer-knowledge is on classpath):
                (gcp.developer-knowledge/search-document-chunks
                  {:query \"list-multipart-uploads\"
                   :filter \"uri = \\\"https://docs.cloud.google.com/storage/*\\\"\"})"
  [& args]
  (core/execute! (core/->ListMultipartUploads (vec args))))

(defn list-parts
  "Invokes gcp.storage.multipart-upload/list-parts.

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

See Also:
  Validate:     (gcp.storage.multipart-upload/discover :validate 'list-parts [...])
  Schemas:      (gcp.storage.multipart-upload/discover :schema :gcp.storage.multipart-upload.core/ListParts {:depth 2})
                (gcp.storage.multipart-upload/discover :schema :gcp.storage.multipart-upload.core/client {:depth 2})
                (gcp.storage.multipart-upload/discover :schema :gcp.storage.multipartupload.model/ListPartsRequest {:depth 2})
                (gcp.global/get-schema :gcp.storage.multipart-upload.core/ListParts)
                (gcp.global/explain :gcp.storage.multipart-upload.core/ListParts <args>)
  Dev Knowledge API (if gcp/developer-knowledge is on classpath):
                (gcp.developer-knowledge/search-document-chunks
                  {:query \"list-parts\"
                   :filter \"uri = \\\"https://docs.cloud.google.com/storage/*\\\"\"})"
  [& args]
  (core/execute! (core/->ListParts (vec args))))

(defn upload-part
  "Invokes gcp.storage.multipart-upload/upload-part.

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

See Also:
  Validate:     (gcp.storage.multipart-upload/discover :validate 'upload-part [...])
  Schemas:      (gcp.storage.multipart-upload/discover :schema :gcp.storage/RequestBody {:depth 2})
                (gcp.storage.multipart-upload/discover :schema :gcp.storage.multipart-upload.core/UploadPart {:depth 2})
                (gcp.storage.multipart-upload/discover :schema :gcp.storage.multipart-upload.core/client {:depth 2})
                (gcp.storage.multipart-upload/discover :schema :gcp.storage.multipartupload.model/UploadPartRequest {:depth 2})
                (gcp.global/get-schema :gcp.storage.multipart-upload.core/UploadPart)
                (gcp.global/explain :gcp.storage.multipart-upload.core/UploadPart <args>)
  Dev Knowledge API (if gcp/developer-knowledge is on classpath):
                (gcp.developer-knowledge/search-document-chunks
                  {:query \"upload-part\"
                   :filter \"uri = \\\"https://docs.cloud.google.com/storage/*\\\"\"})"
  [& args]
  (core/execute! (core/->UploadPart (vec args))))
