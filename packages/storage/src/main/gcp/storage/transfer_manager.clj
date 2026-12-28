;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.storage.transfer-manager
  {:gcp.dev/facade-hash "025e8806-0357-550f-85b5-be987f36c277"}
  (:require
   [gcp.storage.transfer-manager.core :as core]
   [gcp.global :as g]
   [gcp.global.discovery :as discovery]
   [gcp.global.manifest :as manifest]))

(def client core/client)

(defn discover
  "Unified discovery & validation entry point for gcp.storage.transfer-manager."
  ([] (discovery/discover 'gcp.storage.transfer-manager))
  ([action & args] (apply discovery/discover 'gcp.storage.transfer-manager action args)))

(defn build-info
  "Returns build and SDK version metadata for gcp.storage.transfer-manager."
  []
  (manifest/build-info 'gcp.storage.transfer-manager))

#!----------------------------------------------------------------------------------------------------------------------
#! OPERATIONS

(defn download-blobs
  "Downloads a list of blobs in parallel asynchronously, returning a DownloadJob without blocking the calling thread.

Semantics: Async · Read-only

Preferred:
  (gcp.storage.transfer-manager/download-blobs {:blobs [{:blobId {:bucket \"my-bucket\" :name \"file.txt\"}}] :config {:bucketName \"my-bucket\" :downloadDirectory \"/tmp/downloads\"}})
  (gcp.storage.transfer-manager/download-blobs [{:blobId {:bucket \"my-bucket\" :name \"file.txt\"}}] {:bucketName \"my-bucket\" :downloadDirectory \"/tmp/downloads\"})

Pitfalls:
  - The returned DownloadJob must be awaited to obtain the final status and results of individual blob downloads.
  - The :config map (ParallelDownloadConfig) requires both :bucketName and :downloadDirectory.

Arities:
  1 arg:
    (gcp.storage.transfer-manager/download-blobs <cmd>)
  2 args:
    (gcp.storage.transfer-manager/download-blobs <blobs> <config>)
  3 args:
    (gcp.storage.transfer-manager/download-blobs <client> <blobs> <config>)

Parameters:
  <blobs>  [:gcp.storage/BlobInfo ...]
  <client> :gcp.storage.transfer-manager.core/client — A TransferManager instance, TransferManagerConfig map/instance, or nil for the default client.
  <cmd>    :gcp.storage.transfer-manager.core/DownloadBlobs — {:blobs [:sequential :gcp.storage/BlobInfo] (req), :client :gcp.storage.transfer-manager.core/client (opt), :config :gcp.storage.transfermanager/ParallelDownloadConfig (req), :op {:= :gcp.storage.transfer-manager.core/DownloadBlobs} (opt)}
  <config> :gcp.storage.transfermanager/ParallelDownloadConfig — Configuration for performing Parallel Downloads with TransferManager.

Returns:
  :gcp.storage.transfermanager/DownloadJob.

Examples:
  ;; Download multiple blobs in parallel using a command map
  (gcp.storage.transfer-manager/download-blobs
    {:blobs [{:blobId {:bucket \"my-bucket\" :name \"file1.txt\"}}
             {:blobId {:bucket \"my-bucket\" :name \"file2.txt\"}}]
     :config {:bucketName \"my-bucket\"
              :downloadDirectory \"/tmp/downloads\"}})
  ;; => #object[com.google.cloud.storage.transfermanager.DownloadJob ...]

See Also:
  Validate:     (gcp.storage.transfer-manager/discover :validate 'download-blobs [...])
  Schemas:      (gcp.storage.transfer-manager/discover :schema :gcp.storage.transfer-manager.core/DownloadBlobs {:depth 2})
                (gcp.storage.transfer-manager/discover :schema :gcp.storage.transfer-manager.core/client {:depth 2})
                (gcp.storage.transfer-manager/discover :schema :gcp.storage.transfermanager/DownloadJob {:depth 2})
                (gcp.storage.transfer-manager/discover :schema :gcp.storage.transfermanager/ParallelDownloadConfig {:depth 2})
                (gcp.global/get-schema :gcp.storage.transfer-manager.core/DownloadBlobs)
                (gcp.global/explain :gcp.storage.transfer-manager.core/DownloadBlobs <args>)
  Dev Knowledge API (if gcp/developer-knowledge is on classpath):
                (gcp.developer-knowledge/search-document-chunks
                  {:query \"download-blobs\"
                   :filter \"uri = \\\"https://docs.cloud.google.com/storage/*\\\"\"})"
  {:gcp/cmd :gcp.storage.transfer-manager.core/DownloadBlobs}
  ([cmd]
   (g/check-return! (:returns core/DownloadBlobs-command)
                    (core/execute! (core/->DownloadBlobs [cmd]))))
  ([blobs config]
   (g/check-return! (:returns core/DownloadBlobs-command)
                    (core/execute! (core/->DownloadBlobs [blobs config]))))
  ([client blobs config]
   (g/check-return! (:returns core/DownloadBlobs-command)
                    (core/execute! (core/->DownloadBlobs [client blobs config])))))

(defn upload-files
  "Uploads a list of files in parallel to Google Cloud Storage, returning an asynchronous UploadJob.

Semantics: Async · Create/Write

Preferred:
  (gcp.storage.transfer-manager/upload-files {:files [\"/path/to/file.txt\"] :config {:bucketName \"my-bucket\"}})
  (gcp.storage.transfer-manager/upload-files [\"/path/to/file.txt\"] {:bucketName \"my-bucket\"})

Pitfalls:
  - Operation does not block the invoking thread; you must await results on the returned UploadJob.
  - Files can be specified as java.nio.file.Path, java.io.File, or string paths.

Arities:
  1 arg:
    (gcp.storage.transfer-manager/upload-files <cmd>)
  2 args:
    (gcp.storage.transfer-manager/upload-files <files> <config>)
  3 args:
    (gcp.storage.transfer-manager/upload-files <client> <files> <config>)

Parameters:
  <client> :gcp.storage.transfer-manager.core/client — A TransferManager instance, TransferManagerConfig map/instance, or nil for the default client.
  <cmd>    :gcp.storage.transfer-manager.core/UploadFiles — {:client :gcp.storage.transfer-manager.core/client (opt), :config :gcp.storage.transfermanager/ParallelUploadConfig (req), :files [:sequential :gcp.storage.transfer-manager.core/file-path] (req), :op {:= :gcp.storage.transfer-manager.core/UploadFiles} (opt)}
  <config> :gcp.storage.transfermanager/ParallelUploadConfig — Configuration for performing Parallel Uploads with TransferManager.
  <files>  [:gcp.storage.transfer-manager.core/file-path ...]

Returns:
  :gcp.storage.transfermanager/UploadJob.

Examples:
  ;; Upload a list of files in parallel using default TransferManager settings
  (gcp.storage.transfer-manager/upload-files [\"/path/to/file.txt\"] {:bucketName \"my-bucket\"})

See Also:
  Validate:     (gcp.storage.transfer-manager/discover :validate 'upload-files [...])
  Schemas:      (gcp.storage.transfer-manager/discover :schema :gcp.storage.transfer-manager.core/UploadFiles {:depth 2})
                (gcp.storage.transfer-manager/discover :schema :gcp.storage.transfer-manager.core/client {:depth 2})
                (gcp.storage.transfer-manager/discover :schema :gcp.storage.transfermanager/ParallelUploadConfig {:depth 2})
                (gcp.storage.transfer-manager/discover :schema :gcp.storage.transfermanager/UploadJob {:depth 2})
                (gcp.global/get-schema :gcp.storage.transfer-manager.core/UploadFiles)
                (gcp.global/explain :gcp.storage.transfer-manager.core/UploadFiles <args>)
  Dev Knowledge API (if gcp/developer-knowledge is on classpath):
                (gcp.developer-knowledge/search-document-chunks
                  {:query \"upload-files\"
                   :filter \"uri = \\\"https://docs.cloud.google.com/storage/*\\\"\"})"
  {:gcp/cmd :gcp.storage.transfer-manager.core/UploadFiles}
  ([cmd]
   (g/check-return! (:returns core/UploadFiles-command)
                    (core/execute! (core/->UploadFiles [cmd]))))
  ([files config]
   (g/check-return! (:returns core/UploadFiles-command)
                    (core/execute! (core/->UploadFiles [files config]))))
  ([client files config]
   (g/check-return! (:returns core/UploadFiles-command)
                    (core/execute! (core/->UploadFiles [client files config])))))
