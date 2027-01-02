;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.storage.BlobWriteSessionConfigs
  {:doc
     "Factory class to select and construct `BlobWriteSessionConfig`s.\n\nThere are several strategies which can be used to upload a `Blob` to Google Cloud\nStorage. This class provides factories which allow you to select the appropriate strategy for\nyour workload.\n\n  Comparison of Strategies\n\n    Strategy\n    Factory Method(s)\n    Description\n    Transport(s) Supported\n    Considerations\n    Retry Support\n    Cloud Storage API used\n\n    Default (Chunk based upload)\n    `#getDefault()`\n\n      Buffer up to a configurable amount of bytes in memory, write to Cloud Storage when\n      full or close. Buffer size is configurable via\n      `DefaultBlobWriteSessionConfig#withChunkSize(int)`\n\n    gRPC, HTTP\n    The network will only be used for the following operations:\n\n- Creating the Resumable Upload Session\n\n- Transmitting zero or more incremental chunks\n\n- Transmitting the final chunk and finalizing the Resumable Upload Session\n\n-\n        If any of the above are interrupted with a retryable error, the Resumable Upload Session\n        will be queried to reconcile client side state with Cloud Storage\n\n      Each chunk is retried up to the limitations specified in\n      `StorageOptions#getRetrySettings()`\n\n    Resumable Upload (https://cloud.google.com/storage/docs/resumable-uploads)\n\n    Buffer to disk then upload\n\n- `#bufferToDiskThenUpload(Path)`\n\n- `#bufferToDiskThenUpload(Collection) bufferToDiskThenUpload(Collection<Path>)`\n\n- `#bufferToTempDirThenUpload()`\n\n      Buffer bytes to a temporary file on disk. On `WritableByteChannel#close() close()`\n      upload the entire files contents to Cloud Storage. Delete the temporary file.\n\n    gRPC, HTTP\n\n- A Resumable Upload Session will be used to upload the file on disk.\n\n-\n          If the upload is interrupted with a retryable error, the Resumable Upload Session will\n          be queried to restart the upload from Cloud Storage's last received byte\n\n      Upload the file in the fewest number of RPC possible retrying within the limitations\n      specified in `StorageOptions#getRetrySettings()`\n\n    Resumable Upload (https://cloud.google.com/storage/docs/resumable-uploads)\n\n    Journal to disk while uploading\n    `#journaling(Collection) journaling(Collection<Path>)`\n\n      Create a Resumable Upload Session, before transmitting bytes to Cloud Storage write\n      to a recovery file on disk. If the stream to Cloud Storage is interrupted with a\n      retryable error query the offset of the Resumable Upload Session, then open the recovery\n      file from the offset and transmit the bytes to Cloud Storage.\n\n    gRPC\n\n-\n          The stream to Cloud Storage will be held open until a) the write is complete\n          b) the stream is interrupted\n\n-\n          Because the bytes are journaled to disk, the upload to Cloud Storage can only\n          be as fast as the disk.\n\n-\n          The use of Compute Engine Local NVMe SSD (https://cloud.google.com/compute/docs/disks/local-ssd#nvme) is strongly encouraged compared to Compute Engine Persistent\n          Disk.\n\n      Opening the stream for upload will be retried up to the limitations specified in `StorageOptions#getRetrySettings()`\n      All bytes are buffered to disk and allow for recovery from any arbitrary offset.\n\n    Resumable Upload (https://cloud.google.com/storage/docs/resumable-uploads)\n\n    Parallel Composite Upload\n    `#parallelCompositeUpload()`\n\n      Break the stream of bytes into smaller part objects uploading each part in parallel. Then\n      composing the parts together to make the ultimate object.\n\n    gRPC, HTTP\n\n-\n          Performing parallel composite uploads costs more money.\n          Class A (https://cloud.google.com/storage/pricing#operations-by-class)\n          operations are performed to create each part and to perform each compose. If a storage\n          tier other than\n          `STANDARD` (https://cloud.google.com/storage/docs/storage-classes)\n          is used, early deletion fees apply to deletion of the parts.\n\nAn illustrative example. Upload a 5GiB object using 64MiB as the max size per part.\n\n- 80 Parts will be created (Class A)\n\n- 3 compose calls will be performed (Class A)\n\n- Delete 80 Parts along with 2 intermediary Compose objects (Free tier as long as `STANDARD` class)\n\n          Once the parts and intermediary compose objects are deleted, there will be no storage charges related to those temporary objects.\n\n-\n          The service account/credentials used to perform the parallel composite upload require\n          `storage.objects.delete` (https://cloud.google.com/storage/docs/access-control/iam-permissions#object_permissions)\n          in order to cleanup the temporary part and intermediary compose objects.\n\nTo handle handle part and intermediary compose object deletion out of band\n          passing `PartCleanupStrategy#never()` to `ParallelCompositeUploadBlobWriteSessionConfig#withPartCleanupStrategy(PartCleanupStrategy)`\n          will prevent automatic cleanup.\n\n-\n          Please see the Parallel composite uploads (https://cloud.google.com/storage/docs/parallel-composite-uploads) documentation for a more in depth explanation of the\n          limitations of Parallel composite uploads.\n\n-\n          A failed upload can leave part and intermediary compose objects behind which will count\n          as storage usage, and you will be billed for it.\n\nBy default if an upload fails, an attempt to cleanup the part and intermediary compose\n          will be made. However if the program were to crash there is no means for the client to\n          perform the cleanup.\n\nEvery part and intermediary compose object will be created with a name which ends in\n          `.part`. An Object Lifecycle Management rule can be setup on your bucket to automatically\n          cleanup objects with the suffix after some period of time. See\n          Object Lifecycle Management (https://cloud.google.com/storage/docs/lifecycle)\n          for full details and a guide on how to setup a Delete (https://cloud.google.com/storage/docs/lifecycle#delete)\n          rule with a suffix match (https://cloud.google.com/storage/docs/lifecycle#matchesprefix-suffix) condition.\n\n-\n          Using parallel composite uploads are not a one size fits all solution. They have very\n          real overhead until uploading a large enough object. The inflection point is dependent\n          upon many factors, and there is no one size fits all value. You will need to experiment\n          with your deployment and workload to determine if parallel composite uploads are useful\n          to you.\n\n      Automatic retires will be applied for the following:\n\n- Creation of each individual part\n\n- Performing an intermediary compose\n\n- Performing a delete to cleanup each part and intermediary compose object\n\n      Retrying the creation of the final object is contingent upon if an appropriate precondition\n      is supplied when calling `Storage#blobWriteSession(BlobInfo, BlobWriteOption...)`.\n      Either `BlobTargetOption#doesNotExist()` or `Storage.BlobTargetOption#generationMatch(long)`\n      should be specified in order to make the final request idempotent.\n\nEach operation will be retried up to the limitations specified in `StorageOptions#getRetrySettings()`\n\n- Parallel composite uploads (https://cloud.google.com/storage/docs/parallel-composite-uploads)\n\n- Direct uploads (https://cloud.google.com/storage/docs/uploading-objects-from-memory)\n\n- Compose (https://cloud.google.com/storage/docs/composite-objects)\n\n- Object delete (https://cloud.google.com/storage/docs/deleting-objects)\n\n@since 2.26.0 This new api is in preview and is subject to breaking changes."
   :file-git-sha "d5105689f526a3c4f83bc61baa149b774a6c5b44"
   :fqcn "com.google.cloud.storage.BlobWriteSessionConfigs"
   :gcp.dev/certification
     {:base-seed 0
      :manifest "0e0fcd0d-ebed-578c-ba0a-092ef600a6af"
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :reason :write-only
      :skipped true
      :timestamp "2027-01-01T22:34:58.703444961Z"}}
  (:refer-clojure :only
                  [case cond-> declare defn first get int keys let seq some?])
  (:require [gcp.global :as global]
            [gcp.storage.ParallelCompositeUploadBlobWriteSessionConfig :as
             ParallelCompositeUploadBlobWriteSessionConfig])
  (:import [com.google.cloud.storage BlobWriteSessionConfigs]))

(declare from-edn to-edn)

(defn ^BlobWriteSessionConfigs from-edn
  [arg]
  (global/strict! :gcp.storage/BlobWriteSessionConfigs arg :from-edn)
  (case (first (keys arg))
    :getDefault (let [cfg2030315 (:getDefault arg)]
                  (cond-> (BlobWriteSessionConfigs/getDefault)
                    (some? (:chunkSize cfg2030315))
                      (.withChunkSize (int (:chunkSize cfg2030315)))))
    :bidiWrite (let [cfg2030316 (:bidiWrite arg)]
                 (cond-> (BlobWriteSessionConfigs/bidiWrite)
                   (some? (:bufferSize cfg2030316))
                     (.withBufferSize (int (:bufferSize cfg2030316)))))
    :bufferToTempDirThenUpload
      (BlobWriteSessionConfigs/bufferToTempDirThenUpload)
    :parallelCompositeUpload
      (let [cfg2030317 (:parallelCompositeUpload arg)]
        (cond-> (BlobWriteSessionConfigs/parallelCompositeUpload)
          (some? (:bufferAllocationStrategy cfg2030317))
            (.withBufferAllocationStrategy
              (ParallelCompositeUploadBlobWriteSessionConfig/BufferAllocationStrategy-from-edn
                (:bufferAllocationStrategy cfg2030317)))
          (some? (:executorSupplier cfg2030317))
            (.withExecutorSupplier
              (ParallelCompositeUploadBlobWriteSessionConfig/ExecutorSupplier-from-edn
                (:executorSupplier cfg2030317)))
          (some? (:partCleanupStrategy cfg2030317))
            (.withPartCleanupStrategy
              (ParallelCompositeUploadBlobWriteSessionConfig/PartCleanupStrategy-from-edn
                (:partCleanupStrategy cfg2030317)))
          (some? (:partMetadataFieldDecorator cfg2030317))
            (.withPartMetadataFieldDecorator
              (ParallelCompositeUploadBlobWriteSessionConfig/PartMetadataFieldDecorator-from-edn
                (:partMetadataFieldDecorator cfg2030317)))
          (some? (:partNamingStrategy cfg2030317))
            (.withPartNamingStrategy
              (ParallelCompositeUploadBlobWriteSessionConfig/PartNamingStrategy-from-edn
                (:partNamingStrategy cfg2030317)))))
    :bufferToDiskThenUpload (if (some? (get arg :bufferToDiskThenUpload))
                              (BlobWriteSessionConfigs/bufferToDiskThenUpload
                                (get arg :bufferToDiskThenUpload))
                              (BlobWriteSessionConfigs/bufferToDiskThenUpload
                                (seq (get arg :bufferToDiskThenUpload))))
    :journaling (BlobWriteSessionConfigs/journaling (seq (get arg
                                                              :journaling)))))

(def schema
  [:or
   {:closed true,
    :doc
      "Factory class to select and construct `BlobWriteSessionConfig`s.\n\nThere are several strategies which can be used to upload a `Blob` to Google Cloud\nStorage. This class provides factories which allow you to select the appropriate strategy for\nyour workload.\n\n  Comparison of Strategies\n\n    Strategy\n    Factory Method(s)\n    Description\n    Transport(s) Supported\n    Considerations\n    Retry Support\n    Cloud Storage API used\n\n    Default (Chunk based upload)\n    `#getDefault()`\n\n      Buffer up to a configurable amount of bytes in memory, write to Cloud Storage when\n      full or close. Buffer size is configurable via\n      `DefaultBlobWriteSessionConfig#withChunkSize(int)`\n\n    gRPC, HTTP\n    The network will only be used for the following operations:\n\n- Creating the Resumable Upload Session\n\n- Transmitting zero or more incremental chunks\n\n- Transmitting the final chunk and finalizing the Resumable Upload Session\n\n-\n        If any of the above are interrupted with a retryable error, the Resumable Upload Session\n        will be queried to reconcile client side state with Cloud Storage\n\n      Each chunk is retried up to the limitations specified in\n      `StorageOptions#getRetrySettings()`\n\n    Resumable Upload (https://cloud.google.com/storage/docs/resumable-uploads)\n\n    Buffer to disk then upload\n\n- `#bufferToDiskThenUpload(Path)`\n\n- `#bufferToDiskThenUpload(Collection) bufferToDiskThenUpload(Collection<Path>)`\n\n- `#bufferToTempDirThenUpload()`\n\n      Buffer bytes to a temporary file on disk. On `WritableByteChannel#close() close()`\n      upload the entire files contents to Cloud Storage. Delete the temporary file.\n\n    gRPC, HTTP\n\n- A Resumable Upload Session will be used to upload the file on disk.\n\n-\n          If the upload is interrupted with a retryable error, the Resumable Upload Session will\n          be queried to restart the upload from Cloud Storage's last received byte\n\n      Upload the file in the fewest number of RPC possible retrying within the limitations\n      specified in `StorageOptions#getRetrySettings()`\n\n    Resumable Upload (https://cloud.google.com/storage/docs/resumable-uploads)\n\n    Journal to disk while uploading\n    `#journaling(Collection) journaling(Collection<Path>)`\n\n      Create a Resumable Upload Session, before transmitting bytes to Cloud Storage write\n      to a recovery file on disk. If the stream to Cloud Storage is interrupted with a\n      retryable error query the offset of the Resumable Upload Session, then open the recovery\n      file from the offset and transmit the bytes to Cloud Storage.\n\n    gRPC\n\n-\n          The stream to Cloud Storage will be held open until a) the write is complete\n          b) the stream is interrupted\n\n-\n          Because the bytes are journaled to disk, the upload to Cloud Storage can only\n          be as fast as the disk.\n\n-\n          The use of Compute Engine Local NVMe SSD (https://cloud.google.com/compute/docs/disks/local-ssd#nvme) is strongly encouraged compared to Compute Engine Persistent\n          Disk.\n\n      Opening the stream for upload will be retried up to the limitations specified in `StorageOptions#getRetrySettings()`\n      All bytes are buffered to disk and allow for recovery from any arbitrary offset.\n\n    Resumable Upload (https://cloud.google.com/storage/docs/resumable-uploads)\n\n    Parallel Composite Upload\n    `#parallelCompositeUpload()`\n\n      Break the stream of bytes into smaller part objects uploading each part in parallel. Then\n      composing the parts together to make the ultimate object.\n\n    gRPC, HTTP\n\n-\n          Performing parallel composite uploads costs more money.\n          Class A (https://cloud.google.com/storage/pricing#operations-by-class)\n          operations are performed to create each part and to perform each compose. If a storage\n          tier other than\n          `STANDARD` (https://cloud.google.com/storage/docs/storage-classes)\n          is used, early deletion fees apply to deletion of the parts.\n\nAn illustrative example. Upload a 5GiB object using 64MiB as the max size per part.\n\n- 80 Parts will be created (Class A)\n\n- 3 compose calls will be performed (Class A)\n\n- Delete 80 Parts along with 2 intermediary Compose objects (Free tier as long as `STANDARD` class)\n\n          Once the parts and intermediary compose objects are deleted, there will be no storage charges related to those temporary objects.\n\n-\n          The service account/credentials used to perform the parallel composite upload require\n          `storage.objects.delete` (https://cloud.google.com/storage/docs/access-control/iam-permissions#object_permissions)\n          in order to cleanup the temporary part and intermediary compose objects.\n\nTo handle handle part and intermediary compose object deletion out of band\n          passing `PartCleanupStrategy#never()` to `ParallelCompositeUploadBlobWriteSessionConfig#withPartCleanupStrategy(PartCleanupStrategy)`\n          will prevent automatic cleanup.\n\n-\n          Please see the Parallel composite uploads (https://cloud.google.com/storage/docs/parallel-composite-uploads) documentation for a more in depth explanation of the\n          limitations of Parallel composite uploads.\n\n-\n          A failed upload can leave part and intermediary compose objects behind which will count\n          as storage usage, and you will be billed for it.\n\nBy default if an upload fails, an attempt to cleanup the part and intermediary compose\n          will be made. However if the program were to crash there is no means for the client to\n          perform the cleanup.\n\nEvery part and intermediary compose object will be created with a name which ends in\n          `.part`. An Object Lifecycle Management rule can be setup on your bucket to automatically\n          cleanup objects with the suffix after some period of time. See\n          Object Lifecycle Management (https://cloud.google.com/storage/docs/lifecycle)\n          for full details and a guide on how to setup a Delete (https://cloud.google.com/storage/docs/lifecycle#delete)\n          rule with a suffix match (https://cloud.google.com/storage/docs/lifecycle#matchesprefix-suffix) condition.\n\n-\n          Using parallel composite uploads are not a one size fits all solution. They have very\n          real overhead until uploading a large enough object. The inflection point is dependent\n          upon many factors, and there is no one size fits all value. You will need to experiment\n          with your deployment and workload to determine if parallel composite uploads are useful\n          to you.\n\n      Automatic retires will be applied for the following:\n\n- Creation of each individual part\n\n- Performing an intermediary compose\n\n- Performing a delete to cleanup each part and intermediary compose object\n\n      Retrying the creation of the final object is contingent upon if an appropriate precondition\n      is supplied when calling `Storage#blobWriteSession(BlobInfo, BlobWriteOption...)`.\n      Either `BlobTargetOption#doesNotExist()` or `Storage.BlobTargetOption#generationMatch(long)`\n      should be specified in order to make the final request idempotent.\n\nEach operation will be retried up to the limitations specified in `StorageOptions#getRetrySettings()`\n\n- Parallel composite uploads (https://cloud.google.com/storage/docs/parallel-composite-uploads)\n\n- Direct uploads (https://cloud.google.com/storage/docs/uploading-objects-from-memory)\n\n- Compose (https://cloud.google.com/storage/docs/composite-objects)\n\n- Object delete (https://cloud.google.com/storage/docs/deleting-objects)\n\n@since 2.26.0 This new api is in preview and is subject to breaking changes.",
    :gcp/category :fluent-config-factory,
    :gcp/key :gcp.storage/BlobWriteSessionConfigs}
   [:map
    {:closed true,
     :doc
       "Factory to produce the default configuration for uploading an object to Cloud Storage.\n\nConfiguration of the chunk size can be performed via `DefaultBlobWriteSessionConfig#withChunkSize(int)`.\n\n@since 2.26.0 This new api is in preview and is subject to breaking changes."}
    [:getDefault
     [:maybe [:map {:closed true} [:chunkSize {:optional true} :i32]]]]]
   [:map
    {:closed true,
     :doc
       "Factory to produce a resumable upload using a bi-directional stream. This should provide a\nsmall performance increase compared to a regular resumable upload.\n\nConfiguration of the buffer size can be performed via `BidiBlobWriteSessionConfig#withBufferSize(int)`.\n\n@since 2.34.0 This new api is in preview and is subject to breaking changes."}
    [:bidiWrite
     [:maybe [:map {:closed true} [:bufferSize {:optional true} :i32]]]]]
   [:map
    {:closed true,
     :doc
       "Create a new `BlobWriteSessionConfig` which will first buffer the content of the object\nto a temporary file under `java.io.tmpdir`.\n\nOnce the file on disk is closed, the entire file will then be uploaded to Cloud Storage.\n\n@since 2.26.0 This new api is in preview and is subject to breaking changes."}
    [:bufferToTempDirThenUpload :nil]]
   [:map
    {:closed true,
     :doc
       "Create a new `BlobWriteSessionConfig` which will perform a Parallel Composite Upload (https://cloud.google.com/storage/docs/parallel-composite-uploads) by breaking the stream into parts and composing the parts together to make the\nultimate object.\n\n@since 2.28.0 This new api is in preview and is subject to breaking changes."}
    [:parallelCompositeUpload
     [:maybe
      [:map {:closed true}
       [:bufferAllocationStrategy {:optional true}
        :gcp.storage/ParallelCompositeUploadBlobWriteSessionConfig.BufferAllocationStrategy]
       [:executorSupplier {:optional true}
        :gcp.storage/ParallelCompositeUploadBlobWriteSessionConfig.ExecutorSupplier]
       [:partCleanupStrategy {:optional true}
        :gcp.storage/ParallelCompositeUploadBlobWriteSessionConfig.PartCleanupStrategy]
       [:partMetadataFieldDecorator {:optional true}
        :gcp.storage/ParallelCompositeUploadBlobWriteSessionConfig.PartMetadataFieldDecorator]
       [:partNamingStrategy {:optional true}
        :gcp.storage/ParallelCompositeUploadBlobWriteSessionConfig.PartNamingStrategy]]]]]
   [:map
    {:closed true,
     :doc
       "Create a new `BlobWriteSessionConfig` which will first buffer the content of the object\nto a temporary file under the specified `path`.\n\nOnce the file on disk is closed, the entire file will then be uploaded to Cloud Storage.\n\n@since 2.26.0 This new api is in preview and is subject to breaking changes."}
    [:bufferToDiskThenUpload (gcp.global/instance-schema java.nio.file.Path)]]
   [:map
    {:closed true,
     :doc
       "Create a new `BlobWriteSessionConfig` which will first buffer the content of the object\nto a temporary file under one of the specified `paths`.\n\nOnce the file on disk is closed, the entire file will then be uploaded to Cloud Storage.\n\nThe specifics of how the work is spread across multiple paths is undefined and subject to\nchange.\n\n@since 2.26.0 This new api is in preview and is subject to breaking changes."}
    [:bufferToDiskThenUpload
     [:sequential {:min 1, :gen/max 2}
      (gcp.global/instance-schema java.nio.file.Path)]]]
   [:map
    {:closed true,
     :doc
       "Create a new `BlobWriteSessionConfig` which will journal writes to a temporary file under\none of the specified `paths` before transmitting the bytes to Cloud Storage.\n\nThe specifics of how the work is spread across multiple paths is undefined and subject to\nchange.\n\n@since 2.27.0 This new api is in preview and is subject to breaking changes."}
    [:journaling
     [:sequential {:min 1, :gen/max 2}
      (gcp.global/instance-schema java.nio.file.Path)]]]])

(global/include-registry! "gcp.storage.BlobWriteSessionConfigs"
                          {:gcp.storage/BlobWriteSessionConfigs schema})