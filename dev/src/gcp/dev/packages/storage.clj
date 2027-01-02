(ns gcp.dev.packages.storage
  "Package definition, REPL workflow, and 3-tier update protocol for gcp.storage."
  (:require
   [clojure.java.io :as io]
   [gcp.dev.pkg :as p]
   [gcp.dev.pkg.layout :as layout]
   [gcp.dev.pkg.registry :as reg]
   [gcp.dev.pkg.sync :as sync]
   [gcp.dev.pkg.update :as upd]))

(def pkg-key :storage)

(def main-namespaces
  ['gcp.storage.core
   'gcp.storage.aux
   'gcp.storage.aux.fressian
   'gcp.storage.aux.hive-writer
   'gcp.storage
   'gcp.storage.transfer-manager.core
   'gcp.storage.transfer-manager
   'gcp.storage.multipart-upload.core
   'gcp.storage.multipart-upload])

(def package
  {:name                      'gcp.storage
   :lib                       'com.github.pkpkpk/gcp.storage
   :description               "edn bindings for the google-cloud-storage sdk"
   :package-root              (io/file layout/packages-root "storage")
   :bindings-target-root      (io/file layout/packages-root "storage/src/bindings")
   :state-root                (io/file layout/state-root "storage")
   :type                      :static
   :monorepo?                 true
   :discovery-url             "https://storage.googleapis.com/$discovery/rest?version=v1"
   :googleapis/mvn-org        "com.google.cloud"
   :googleapis/mvn-artifact   "google-cloud-storage"
   :googleapis/git-repo       "google-cloud-java"
   :googleapis/git-repo-root  "java-storage"
   :main-namespaces           main-namespaces
   :optional-deps             [{:lib     'org.clojure/data.fressian
                                :version "1.0.0"
                                :for     ['gcp.storage.aux.fressian]
                                :reason  "Required only for Fressian-encoded GCS blobs and streams via gcp.storage.aux.fressian."}]
   :facades                   [{:facade-ns   'gcp.storage
                                :core-ns     'gcp.storage.core
                                :client-fqcn "com.google.cloud.storage.Storage"
                                :dk-filter   "uri = \"https://docs.cloud.google.com/storage/*\""
                                :groups      [{:id :aux
                                               :title "Aux Helpers (JSONL, Fressian, Hive-Writer)"
                                               :doc "Streaming/gzipped JSONL, CRC32C-verified Fressian blobs/streams, and Hive-partitioned GCS telemetry writer."
                                               :url "https://docs.cloud.google.com/storage/docs"}]
                                :ops-overrides
                                {'gcp.storage.aux/open-blob-input-stream
                                 {:group :aux :summary "Returns a streaming java.io.InputStream over a GCS blob via gcp.storage/reader." :semantics #{:streaming :read-only}}
                                 'gcp.storage.aux/with-jsonl-stream
                                 {:group :aux :summary "Streams a plain or gzipped JSONL blob (auto-detected via magic bytes) as a lazy EDN seq to (f records)." :semantics #{:streaming :read-only}}
                                 'gcp.storage.aux/read-gzip-bytes
                                 {:group :aux :summary "Reads and decompresses a GZIP blob into a byte array." :semantics #{:sync :read-only :blocking}}
                                 'gcp.storage.aux/read-jsonl
                                 {:group :aux :summary "Reads a plain or gzipped JSONL blob into memory as EDN maps." :semantics #{:sync :read-only :blocking}}
                                 'gcp.storage.aux/read-gzipped-jsonl
                                 {:group :aux :summary "Reads a gzipped JSONL blob into memory as EDN maps." :semantics #{:sync :read-only :blocking}}
                                 'gcp.storage.aux.fressian/create-write-channel
                                 {:group :aux :summary "Creates a GCS WriteChannel with configurable doesNotExist, disableGzipContent, and contentType options." :semantics #{:streaming :create}}
                                 'gcp.storage.aux.fressian/create-fressian-blob-stream
                                 {:group :aux :summary "Creates an IFressianBlobStream with zero-padded CRC32C verification on finish-stream." :semantics #{:streaming :create}}
                                 'gcp.storage.aux.fressian/write-fressian-blob
                                 {:group :aux :summary "Serializes an object to tightly sliced Fressian bytes and uploads it as a GCS blob." :semantics #{:sync :create :blocking}}
                                 'gcp.storage.aux.fressian/read-fressian-blob
                                 {:group :aux :summary "Reads and deserializes a Fressian GCS blob." :semantics #{:sync :read-only :blocking}}
                                 'gcp.storage.aux.hive-writer/create-hive-writer
                                 {:group :aux :summary "Creates a non-blocking Hive-partitioned GCS JSONL telemetry writer with Malli-validated options." :semantics #{:pure-local}}
                                 'gcp.storage.aux.hive-writer/run-loop!
                                 {:group :aux :summary "Runs the background GCS write/rotation loop with lazy open, byte reset on rotation, recovery backoff, and :onError callback." :semantics #{:streaming :create}}
                                 'gcp.storage.aux.hive-writer/offer!
                                 {:group :aux :summary "Non-blockingly enqueues a telemetry event; returns false if the bounded queue is full." :semantics #{:pure-local}}
                                 'gcp.storage.aux.hive-writer/stop!
                                 {:group :aux :summary "Signals the hive-writer loop to flush pending events and stop." :semantics #{:pure-local}}}}
                               {:facade-ns   'gcp.storage.transfer-manager
                                :core-ns     'gcp.storage.transfer-manager.core
                                :client-fqcn "com.google.cloud.storage.transfermanager.TransferManager"
                                :dk-filter   "uri = \"https://docs.cloud.google.com/storage/*\""}
                               {:facade-ns   'gcp.storage.multipart-upload
                                :core-ns     'gcp.storage.multipart-upload.core
                                :client-fqcn "com.google.cloud.storage.MultipartUploadClient"
                                :dk-filter   "uri = \"https://docs.cloud.google.com/storage/*\""}]
   :support-packages          [:storage-services]
   :api-roots                 ["com.google.cloud.storage.Storage"]
   :certify-roots             ["com.google.cloud.storage.BlobInfo"
                               "com.google.cloud.storage.BucketInfo"
                               "com.google.cloud.storage.NotificationInfo"
                               "com.google.cloud.storage.BlobWriteSessionConfigs"
                               "com.google.cloud.storage.BlobAppendableUploadConfig"
                               "com.google.cloud.storage.FlushPolicy"
                               "com.google.cloud.storage.RangeSpec"
                               "com.google.cloud.storage.HmacKey"
                               "com.google.cloud.storage.ReadProjectionConfigs"
                               "com.google.cloud.storage.StorageRoles"
                               "com.google.cloud.storage.Storage"
                               "com.google.cloud.storage.transfermanager.BucketNameMismatchException"
                               "com.google.cloud.storage.transfermanager.PathTraversalBlockedException"
                               "com.google.cloud.storage.transfermanager.TransferManager"
                               "com.google.cloud.storage.multipartupload.model.MultipartUpload"]
   :include                   ["/google-cloud-storage/src/main/java/com/google/cloud/storage"
                               "/google-cloud-storage/src/main/java/com/google/cloud/storage/multipartupload/model"
                               "/google-cloud-storage/src/main/java/com/google/cloud/storage/transfermanager"]
   :custom-namespace-mappings '{com.google.cloud.storage.PostPolicyV4 gcp.storage.custom.PostPolicyV4
                                com.google.cloud.storage.Cors gcp.storage.custom.Cors
                                com.google.cloud.storage.StorageRetryStrategy gcp.storage.custom.StorageRetryStrategy
                                com.google.cloud.storage.StorageOptions gcp.storage.custom.StorageOptions
                                com.google.cloud.storage.HttpStorageOptions gcp.storage.HttpStorageOptions
                                com.google.cloud.storage.MultipartUploadSettings gcp.storage.MultipartUploadSettings
                                com.google.cloud.storage.RangeSpecFunction gcp.storage.custom.RangeSpecFunction
                                com.google.cloud.storage.transfermanager.TransferManagerConfig gcp.storage.custom.TransferManagerConfig
                                com.google.cloud.storage.transfermanager.ParallelUploadConfig gcp.storage.custom.ParallelUploadConfig
                                com.google.cloud.storage.transfermanager.ParallelDownloadConfig gcp.storage.custom.ParallelDownloadConfig
                                com.google.cloud.storage.transfermanager.UploadResult gcp.storage.custom.UploadResult
                                com.google.cloud.storage.transfermanager.DownloadResult gcp.storage.custom.DownloadResult
                                com.google.cloud.storage.transfermanager.UploadJob gcp.storage.custom.UploadJob
                                com.google.cloud.storage.transfermanager.DownloadJob gcp.storage.custom.DownloadJob
                                com.google.cloud.storage.transfermanager.TransferStatus gcp.storage.transfermanager.TransferStatus}
   :exempt-types              #{"com.google.cloud.storage.ApiFutureUtils"
                                "com.google.cloud.storage.Backoff"
                                "com.google.cloud.storage.BlobInfo.ImmutableEmptyMap"
                                "com.google.cloud.storage.BidiWriteCtx"
                                "com.google.cloud.storage.BufferedReadableByteChannelSession"
                                "com.google.cloud.storage.BufferedWritableByteChannelSession"
                                "com.google.cloud.storage.ChannelSession"
                                "com.google.cloud.storage.OpenTelemetryBootstrappingUtils"
                                "com.google.cloud.storage.StorageV2ProtoUtils"
                                "com.google.cloud.storage.WriteCtx"
                                "com.google.cloud.storage.UnbufferedWritableByteChannelSession"
                                "com.google.cloud.storage.UnbufferedReadableByteChannelSession"
                                "com.google.cloud.storage.Conversions"
                                "com.google.cloud.storage.RecoveryFileManager"
                                "com.google.cloud.storage.HttpContentRange"
                                "com.google.cloud.storage.Retrying"
                                "com.google.cloud.storage.ThroughputSink"
                                "com.google.cloud.storage.UnifiedOpts"
                                "com.google.cloud.storage.multipartupload.model.ListMultipartUploadsResponse.CommonPrefixHelper"
                                "com.google.cloud.storage.ParallelCompositeUploadBlobWriteSessionConfig.PartMetadataFieldDecoratorInstance"}
   :exclude                   ["/google-cloud-storage/src/main/java/com/google/cloud/storage/ZeroCopySupport.java"
                               "/google-cloud-storage/src/main/java/com/google/cloud/storage/spi"
                               "/google-cloud-storage/src/main/java/com/google/cloud/storage/testing"]
   :package-prefixes          #{"com.google.cloud.storage"}})

(def services-package
  {:name                      'gcp.storage-services
   :lib                       'com.github.pkpkpk/gcp.storage-services
   :description               "edn bindings for the google-api-services-storage model"
   :package-root              (io/file layout/packages-root "storage-services")
   :bindings-target-root      (io/file layout/packages-root "storage/src/bindings")
   :state-root                (io/file layout/state-root "storage-services")
   :type                      :static
   :googleapis/mvn-org        "com.google.apis"
   :googleapis/mvn-artifact   "google-api-services-storage"
   :googleapis/git-repo       "google-api-java-client-services"
   ;; This repository does not use git tags for releases; pin to main to allow sync-to-release to function.
   :pinned-tag                "main"
   :include                   ["/clients/google-api-services-storage/v2/2.0.0"]
   :package-prefixes          #{"com.google.api.services.storage"}})

(reg/register! :storage package)
(reg/register! :storage-services services-package)

#!----------------------------------------------------------------------------------------------------------------------

(defn fetch!
  "Fetches all upstream commits and tags for gcp.storage."
  []
  (p/fetch-all-upstream pkg-key))

(defn status
  "Returns sync, manifest, runtime SDK, and worktree status for gcp.storage."
  []
  (p/status pkg-key))

(defn releases
  "Lists google-cloud-storage releases and resolved monorepo tags,
   optionally sliced to [from-ver .. to-ver] inclusive."
  ([] (sync/releases (p/as-pkg pkg-key)))
  ([from-ver to-ver] (sync/releases (p/as-pkg pkg-key) from-ver to-ver)))

(defn delta
  "Returns SDK-scoped commits and raw file changes for gcp.storage."
  ([] (p/delta pkg-key))
  ([new-rev] (p/delta pkg-key new-rev))
  ([old-rev new-rev] (p/delta pkg-key old-rev new-rev)))

(defn summary
  "Returns classified commits, AST-analyzed Java changes, and 3-tier triage for gcp.storage."
  ([] (p/summary pkg-key))
  ([new-rev] (p/summary pkg-key new-rev))
  ([old-rev new-rev] (p/summary pkg-key old-rev new-rev)))

(defn tier
  "Returns :superficial, :regenerate, or :interpret for gcp.storage."
  ([] (tier (summary)))
  ([summary-or-delta] (sync/update-tier (p/as-pkg pkg-key) summary-or-delta)))

(defn needs-interpretation?
  "Returns true if the update is tier :interpret (requires human/LLM review)."
  ([] (needs-interpretation? (summary)))
  ([summary-or-delta] (p/needs-interpretation? pkg-key summary-or-delta)))

(defn handoff
  "Builds a structured handoff report mapping upstream changes onto local gcp.storage files."
  ([] (sync/handoff (p/as-pkg pkg-key)))
  ([summary-map] (sync/handoff (p/as-pkg pkg-key) summary-map)))

(defn patch
  "Returns the unified diff patch for gcp.storage.
   Supports (patch), (patch opts), (patch summary-or-delta), or (patch summary-or-delta opts)."
  ([] (p/patch pkg-key (summary)))
  ([arg]
   (if (or (contains? arg :package) (contains? arg :files) (contains? arg :triage) (contains? arg :error))
     (p/patch pkg-key arg)
     (p/patch pkg-key (summary) arg)))
  ([summary-or-delta opts]
   (p/patch pkg-key summary-or-delta opts)))

(defn class-patch
  "Returns the unified git diff for a single Storage class (FQCN or simple class name)."
  ([fqcn-or-name] (upd/class-patch pkg-key fqcn-or-name))
  ([fqcn-or-name summary-map] (upd/class-patch pkg-key fqcn-or-name summary-map)))

(defn inspect
  "Inspects gcp.storage update status, 3-tier classification, local custom files, and next steps."
  [& opts]
  (apply upd/inspect pkg-key opts))

(defn sync!
  "Syncs gcp.storage manifest.edn, deps.edn, and worktree to the latest Maven release."
  []
  (upd/sync! pkg-key))

(defn regenerate!
  "Regenerates and fuzz-certifies bindings for gcp.storage per the 3-tier gate."
  [& opts]
  (apply upd/regenerate! pkg-key opts))

(defn verify!
  "Verifies runtime SDK, certification freshness, and reloads main Storage namespaces."
  []
  (upd/verify! pkg-key main-namespaces))

(defn release-status
  "Returns read-only release readiness, next version, and global status for gcp.storage."
  []
  (upd/release-status pkg-key))

(defn remaining
  "Returns uncertified Storage API types grouped by category."
  []
  (upd/remaining-by-category pkg-key))

(defn user-types
  "Returns topologically ordered peer types reachable from client-fqcns (defaults to Storage client)."
  ([] (user-types "com.google.cloud.storage.Storage"))
  ([& client-fqcns] (apply upd/user-types client-fqcns)))

(defn client-methods
  "Returns cleaned method signatures for client-fqcn (defaults to com.google.cloud.storage.Storage)."
  ([] (client-methods "com.google.cloud.storage.Storage"))
  ([client-fqcn] (map upd/clean-method (:methods (p/lookup-class pkg-key client-fqcn)))))

(comment
  ;; 3-tier Storage update protocol:
  (fetch!)
  (inspect)
  (sync!)
  ;; If manifest advanced and JVM had an older SDK loaded, restart REPL now.
  ;; Tier :superficial -> done (or verify!)
  ;; Tier :regenerate  -> (regenerate!) then (verify!)
  ;; Tier :interpret   -> review (handoff) / (class-patch "Blob"), update custom/main/definitions,
  ;;                      then (regenerate! :force? true) and (verify!)
  )
