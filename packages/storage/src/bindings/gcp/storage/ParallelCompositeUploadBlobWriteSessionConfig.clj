;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.storage.ParallelCompositeUploadBlobWriteSessionConfig
  {:doc
     "Immutable config builder to configure BlobWriteSession instances to perform Parallel Composite\nUploads.\n\n<p>Parallel Composite Uploads can yield higher throughput when uploading large objects. However,\nthere are some things which must be kept in mind when choosing to use this strategy.\n\n<ol>\n  <li>Performing parallel composite uploads costs more money. <a\n      href=\"https://cloud.google.com/storage/pricing#operations-by-class\">Class A</a> operations\n      are performed to create each part and to perform each compose. If a storage tier other than\n      <a href=\"https://cloud.google.com/storage/docs/storage-classes\"><code>STANDARD</code></a>\n      is used, early deletion fees apply to deletion of the parts.\n      <p>An illustrative example. Upload a 5GiB object using 64MiB as the max size per part. <br>\n      <ol>\n        <li>80 Parts will be created (Class A)\n        <li>3 compose calls will be performed (Class A)\n        <li>Delete 80 Parts along with 2 intermediary Compose objects (Free tier as long as\n            {@code STANDARD} class)\n      </ol>\n      Once the parts and intermediary compose objects are deleted, there will be no storage\n      charges related to those temporary objects.\n  <li>The service account/credentials used to perform the parallel composite upload require <a\n      href=\"https://cloud.google.com/storage/docs/access-control/iam-permissions#object_permissions\">{@code\n      storage.objects.delete}</a> in order to cleanup the temporary part and intermediary compose\n      objects. <br>\n      <i>To handle handle part and intermediary compose object deletion out of band</i> passing\n      {@link PartCleanupStrategy#never()} to {@link\n      ParallelCompositeUploadBlobWriteSessionConfig#withPartCleanupStrategy(PartCleanupStrategy)}\n      will prevent automatic cleanup.\n  <li>Please see the <a href=\"https://cloud.google.com/storage/docs/parallel-composite-uploads\">\n      Parallel composite uploads</a> documentation for a more in depth explanation of the\n      limitations of Parallel composite uploads.\n  <li>A failed upload can leave part and intermediary compose objects behind which will count as\n      storage usage, and you will be billed for it. <br>\n      By default if an upload fails, an attempt to cleanup the part and intermediary compose will\n      be made. However if the program were to crash there is no means for the client to perform\n      the cleanup. <br>\n      Every part and intermediary compose object will be created with a name which ends in {@code\n      .part}. An Object Lifecycle Management rule can be setup on your bucket to automatically\n      cleanup objects with the suffix after some period of time. See <a\n      href=\"https://cloud.google.com/storage/docs/lifecycle\">Object Lifecycle Management</a> for\n      full details and a guide on how to setup a <a\n      href=\"https://cloud.google.com/storage/docs/lifecycle#delete\">Delete</a> rule with a <a\n      href=\"https://cloud.google.com/storage/docs/lifecycle#matchesprefix-suffix\">suffix\n      match</a> condition.\n  <li>Using parallel composite uploads are not a a one size fits all solution. They have very\n      real overhead until uploading a large enough object. The inflection point is dependent upon\n      many factors, and there is no one size fits all value. You will need to experiment with\n      your deployment and workload to determine if parallel composite uploads are useful to you.\n</ol>\n\n<p>In general if you object sizes are smaller than several hundred megabytes it is unlikely\nparallel composite uploads will be beneficial to overall throughput.\n\n@see GrpcStorageOptions.Builder#setBlobWriteSessionConfig(BlobWriteSessionConfig)\n@see BlobWriteSessionConfigs#parallelCompositeUpload()\n@see Storage#blobWriteSession(BlobInfo, BlobWriteOption...)\n@see <a\n    href=\"https://cloud.google.com/storage/docs/parallel-composite-uploads\">https://cloud.google.com/storage/docs/parallel-composite-uploads</a>\n@since 2.28.0 This new api is in preview and is subject to breaking changes."
   :file-git-sha "123d9fe4967953485b440dd66150c30bd62842c6"
   :fqcn "com.google.cloud.storage.ParallelCompositeUploadBlobWriteSessionConfig"
   :gcp.dev/certification
     {:base-seed 0
      :manifest "0e0fcd0d-ebed-578c-ba0a-092ef600a6af"
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :reason :read-only
      :skipped true
      :timestamp "2026-12-30T13:25:19.869906192Z"}}
  (:refer-clojure :only
                  [and case cond cond-> contains? declare defn empty? ex-info
                   first get int int? keys let map? nil? or some? when])
  (:require [gcp.global :as global])
  (:import
    [com.google.cloud.storage ParallelCompositeUploadBlobWriteSessionConfig
     ParallelCompositeUploadBlobWriteSessionConfig$BufferAllocationStrategy
     ParallelCompositeUploadBlobWriteSessionConfig$ExecutorSupplier
     ParallelCompositeUploadBlobWriteSessionConfig$PartCleanupStrategy
     ParallelCompositeUploadBlobWriteSessionConfig$PartMetadataFieldDecorator
     ParallelCompositeUploadBlobWriteSessionConfig$PartNamingStrategy
     ParallelCompositeUploadBlobWriteSessionConfig$PartNamingStrategy$NoPrefix
     ParallelCompositeUploadBlobWriteSessionConfig$PartNamingStrategy$WithObjectLevelPrefix
     ParallelCompositeUploadBlobWriteSessionConfig$PartNamingStrategy$WithPrefix]))

(declare from-edn
         to-edn
         BufferAllocationStrategy-from-edn
         BufferAllocationStrategy-to-edn
         ExecutorSupplier-from-edn
         ExecutorSupplier-to-edn
         PartNamingStrategy$WithPrefix-from-edn
         PartNamingStrategy$WithPrefix-to-edn
         PartNamingStrategy$WithObjectLevelPrefix-from-edn
         PartNamingStrategy$WithObjectLevelPrefix-to-edn
         PartNamingStrategy$NoPrefix-from-edn
         PartNamingStrategy$NoPrefix-to-edn
         PartNamingStrategy-from-edn
         PartNamingStrategy-to-edn
         PartMetadataFieldDecorator-from-edn
         PartMetadataFieldDecorator-to-edn
         PartCleanupStrategy-from-edn
         PartCleanupStrategy-to-edn)

(defn
  ^ParallelCompositeUploadBlobWriteSessionConfig$BufferAllocationStrategy BufferAllocationStrategy-from-edn
  [arg]
  (cond
    (and (get arg :bufferCount) (get arg :bufferCapacity))
      (ParallelCompositeUploadBlobWriteSessionConfig$BufferAllocationStrategy/fixedPool
        (int (get arg :bufferCount))
        (int (get arg :bufferCapacity)))
    (int? arg)
      (ParallelCompositeUploadBlobWriteSessionConfig$BufferAllocationStrategy/simple
        (int arg))
    (and (map? arg) (contains? arg :capacity) (int? (get arg :capacity)))
      (ParallelCompositeUploadBlobWriteSessionConfig$BufferAllocationStrategy/simple
        (int (get arg :capacity)))
    true
      (ex-info
        "failed to match edn for static-factory cond body"
        {:arg arg,
         :key
           :gcp.storage/ParallelCompositeUploadBlobWriteSessionConfig.BufferAllocationStrategy})))

(defn
  BufferAllocationStrategy-to-edn
  [^ParallelCompositeUploadBlobWriteSessionConfig$BufferAllocationStrategy arg]
  (throw
    (Exception.
      "to-edn is not supported for type com.google.cloud.storage.ParallelCompositeUploadBlobWriteSessionConfig.BufferAllocationStrategy")))

(def BufferAllocationStrategy-schema
  [:or
   {:closed true,
    :doc
      "A strategy which dictates how buffers are to be used for individual parts. The chosen strategy\nwill apply to all instances of {@link BlobWriteSession} created from a single instance of\n{@link Storage}.\n\n@see #withBufferAllocationStrategy(BufferAllocationStrategy)\n@since 2.28.0 This new api is in preview and is subject to breaking changes.",
    :gcp/category :nested/static-factory,
    :gcp/key
      :gcp.storage/ParallelCompositeUploadBlobWriteSessionConfig.BufferAllocationStrategy}
   [:int {:min 1, :max 2147483647}]
   [:map
    {:closed true,
     :doc
       "Create a buffer strategy which will rely upon standard garbage collection. Each buffer will\nbe used once and then garbage collected.\n\n@param capacity the number of bytes each buffer should be\n@see #withBufferAllocationStrategy(BufferAllocationStrategy)\n@since 2.28.0 This new api is in preview and is subject to breaking changes."}
    [:capacity [:int {:min 1, :max 2147483647}]]]
   [:map
    {:closed true,
     :doc
       "Create a buffer strategy which will have a fixed size pool of buffers. Each buffer will be\nlazily allocated.\n\n@param bufferCount the number of buffers the pool will be\n@param bufferCapacity the number of bytes each buffer should be\n@see #withBufferAllocationStrategy(BufferAllocationStrategy)\n@since 2.28.0 This new api is in preview and is subject to breaking changes."}
    [:bufferCount [:int {:min 1, :max 2147483647}]]
    [:bufferCapacity [:int {:min 1, :max 2147483647}]]]])

(defn
  ^ParallelCompositeUploadBlobWriteSessionConfig$ExecutorSupplier ExecutorSupplier-from-edn
  [arg]
  (cond
    (int? arg)
      (ParallelCompositeUploadBlobWriteSessionConfig$ExecutorSupplier/fixedPool
        (int arg))
    (and (map? arg) (contains? arg :poolSize) (int? (get arg :poolSize)))
      (ParallelCompositeUploadBlobWriteSessionConfig$ExecutorSupplier/fixedPool
        (int (get arg :poolSize)))
    (some? arg)
      (ParallelCompositeUploadBlobWriteSessionConfig$ExecutorSupplier/useExecutor
        arg)
    (and (map? arg) (contains? arg :executor) (some? (get arg :executor)))
      (ParallelCompositeUploadBlobWriteSessionConfig$ExecutorSupplier/useExecutor
        (get arg :executor))
    (or (nil? arg) (and (map? arg) (empty? arg)))
      (ParallelCompositeUploadBlobWriteSessionConfig$ExecutorSupplier/cachedPool)
    true
      (ex-info
        "failed to match edn for static-factory cond body"
        {:arg arg,
         :key
           :gcp.storage/ParallelCompositeUploadBlobWriteSessionConfig.ExecutorSupplier})))

(defn
  ExecutorSupplier-to-edn
  [^ParallelCompositeUploadBlobWriteSessionConfig$ExecutorSupplier arg]
  (throw
    (Exception.
      "to-edn is not supported for type com.google.cloud.storage.ParallelCompositeUploadBlobWriteSessionConfig.ExecutorSupplier")))

(def ExecutorSupplier-schema
  [:or
   {:closed true,
    :doc
      "Class which will be used to supply an Executor where work will be submitted when performing a\nparallel composite upload.\n\n@see #withExecutorSupplier(ExecutorSupplier)\n@since 2.28.0 This new api is in preview and is subject to breaking changes.",
    :gcp/category :nested/static-factory,
    :gcp/key
      :gcp.storage/ParallelCompositeUploadBlobWriteSessionConfig.ExecutorSupplier}
   [:maybe
    [:map
     {:closed true,
      :doc
        "Create a cached thread pool for submitting work\n\n@see #withExecutorSupplier(ExecutorSupplier)\n@since 2.28.0 This new api is in preview and is subject to breaking changes."}]]
   [:int {:min 1, :max 2147483647}]
   [:map
    {:closed true,
     :doc
       "Create a fixed size thread pool for submitting work\n\n@param poolSize the number of threads in the pool\n@see #withExecutorSupplier(ExecutorSupplier)\n@since 2.28.0 This new api is in preview and is subject to breaking changes."}
    [:poolSize [:int {:min 1, :max 2147483647}]]]
   (gcp.global/instance-schema java.util.concurrent.Executor)
   [:map
    {:closed true,
     :doc
       "Wrap an existing executor instance which will be used for submitting work\n\n<p><b><i>Choosing to use this supplier type will make your instance of {@link StorageOptions}\nunable to be serialized.</i></b>\n\n@param executor the executor to use\n@see #withExecutorSupplier(ExecutorSupplier)\n@since 2.28.0 This new api is in preview and is subject to breaking changes."}
    [:executor (gcp.global/instance-schema java.util.concurrent.Executor)]]])

(defn
  ^ParallelCompositeUploadBlobWriteSessionConfig$PartNamingStrategy$WithPrefix PartNamingStrategy$WithPrefix-from-edn
  [arg]
  (throw
    (Exception.
      "Class com.google.cloud.storage.ParallelCompositeUploadBlobWriteSessionConfig.PartNamingStrategy.WithPrefix is read-only")))

(defn
  PartNamingStrategy$WithPrefix-to-edn
  [^ParallelCompositeUploadBlobWriteSessionConfig$PartNamingStrategy$WithPrefix arg]
  (when arg (cond-> {})))

(def PartNamingStrategy$WithPrefix-schema
  [:map
   {:closed true,
    :doc nil,
    :gcp/category :nested/read-only,
    :gcp/key
      :gcp.storage/ParallelCompositeUploadBlobWriteSessionConfig.PartNamingStrategy.WithPrefix}])

(defn
  ^ParallelCompositeUploadBlobWriteSessionConfig$PartNamingStrategy$WithObjectLevelPrefix PartNamingStrategy$WithObjectLevelPrefix-from-edn
  [arg]
  (throw
    (Exception.
      "Class com.google.cloud.storage.ParallelCompositeUploadBlobWriteSessionConfig.PartNamingStrategy.WithObjectLevelPrefix is read-only")))

(defn
  PartNamingStrategy$WithObjectLevelPrefix-to-edn
  [^ParallelCompositeUploadBlobWriteSessionConfig$PartNamingStrategy$WithObjectLevelPrefix arg]
  (when arg (cond-> {})))

(def PartNamingStrategy$WithObjectLevelPrefix-schema
  [:map
   {:closed true,
    :doc nil,
    :gcp/category :nested/read-only,
    :gcp/key
      :gcp.storage/ParallelCompositeUploadBlobWriteSessionConfig.PartNamingStrategy.WithObjectLevelPrefix}])

(defn
  ^ParallelCompositeUploadBlobWriteSessionConfig$PartNamingStrategy$NoPrefix PartNamingStrategy$NoPrefix-from-edn
  [arg]
  (cond
    (contains? arg :rand)
      (new
        ParallelCompositeUploadBlobWriteSessionConfig$PartNamingStrategy$NoPrefix
        (get arg :rand))
    :else
      (throw
        (ex-info
          "No matching constructor found for com.google.cloud.storage.ParallelCompositeUploadBlobWriteSessionConfig.PartNamingStrategy.NoPrefix"
          {:arg arg}))))

(defn
  PartNamingStrategy$NoPrefix-to-edn
  [^ParallelCompositeUploadBlobWriteSessionConfig$PartNamingStrategy$NoPrefix arg]
  (when arg {}))

(def PartNamingStrategy$NoPrefix-schema
  [:map
   {:closed true,
    :doc nil,
    :gcp/category :nested/pojo,
    :gcp/key
      :gcp.storage/ParallelCompositeUploadBlobWriteSessionConfig.PartNamingStrategy.NoPrefix}])

(defn
  ^ParallelCompositeUploadBlobWriteSessionConfig$PartNamingStrategy PartNamingStrategy-from-edn
  [arg]
  (case (first (keys arg))
    :noPrefix
      (ParallelCompositeUploadBlobWriteSessionConfig$PartNamingStrategy/noPrefix)
    :useObjectNameAsPrefix
      (ParallelCompositeUploadBlobWriteSessionConfig$PartNamingStrategy/useObjectNameAsPrefix)
    :prefix
      (ParallelCompositeUploadBlobWriteSessionConfig$PartNamingStrategy/prefix
        (get arg :prefix))))

(def PartNamingStrategy-schema
  [:or
   {:closed true,
    :doc
      "A naming strategy which will be used to generate a name for a part or intermediary compose\nobject.\n\n@see #withPartNamingStrategy(PartNamingStrategy)\n@since 2.28.0 This new api is in preview and is subject to breaking changes.",
    :gcp/category :nested/factory,
    :gcp/key
      :gcp.storage/ParallelCompositeUploadBlobWriteSessionConfig.PartNamingStrategy}
   [:map
    {:closed true,
     :doc
       "Default strategy in which no stable prefix is defined.\n\n<p>General format is\n\n<pre><code>\n  {randomKeyDigest};{objectInfoDigest};{partIndex}.part\n</code></pre>\n\n<p>{@code {objectInfoDigest}} will be fixed for an individual {@link BlobWriteSession}.\n\n<p><b><i>NOTE:</i></b>The way in which both {@code randomKeyDigest} and {@code\nobjectInfoDigest} are generated is undefined and subject to change at any time.\n\n@see #withPartNamingStrategy(PartNamingStrategy)\n@since 2.28.0 This new api is in preview and is subject to breaking changes."}
    [:noPrefix :nil]]
   [:map
    {:closed true,
     :doc
       "Strategy in which the end object name is the prefix included and is present on each part and\nintermediary compose object.\n\n<p>General format is\n\n<pre><code>\n  {objectName}-{randomKeyDigest};{objectInfoDigest};{partIndex}.part\n</code></pre>\n\n<p>{@code {objectInfoDigest}} will be fixed for an individual {@link BlobWriteSession}.\n\n<p><b><i>NOTE:</i></b>The way in which both {@code randomKeyDigest} and {@code\nobjectInfoDigest} are generated is undefined and subject to change at any time.\n\n@see #withPartNamingStrategy(PartNamingStrategy)\n@since 2.30.2 This new api is in preview and is subject to breaking changes."}
    [:useObjectNameAsPrefix :nil]]
   [:map
    {:closed true,
     :doc
       "Strategy in which an explicit stable prefix is present on each part and intermediary compose\nobject.\n\n<p>General format is\n\n<pre><code>\n  {prefixPattern}/{randomKeyDigest};{objectInfoDigest};{partIndex}.part\n</code></pre>\n\n<p>{@code {objectInfoDigest}} will be fixed for an individual {@link BlobWriteSession}.\n\n<p><b><i>NOTE:</i></b>The way in which both {@code randomKeyDigest} and {@code\nobjectInfoDigest} are generated is undefined and subject to change at any time.\n\n<p>Care must be taken when choosing to specify a stable prefix as this can create hotspots in\nthe keyspace for object names. See <a\nhref=\"https://cloud.google.com/storage/docs/request-rate#naming-convention\">Object Naming\nConvention Guidelines</a> for more details.\n\n@see #withPartNamingStrategy(PartNamingStrategy)\n@since 2.28.0 This new api is in preview and is subject to breaking changes."}
    [:prefix [:string {:min 1, :gen/max 1}]]]])

(defn
  ^ParallelCompositeUploadBlobWriteSessionConfig$PartMetadataFieldDecorator PartMetadataFieldDecorator-from-edn
  [arg]
  (cond
    (some? arg)
      (ParallelCompositeUploadBlobWriteSessionConfig$PartMetadataFieldDecorator/setCustomTimeInFuture
        arg)
    (and (map? arg)
         (contains? arg :timeInFuture)
         (some? (get arg :timeInFuture)))
      (ParallelCompositeUploadBlobWriteSessionConfig$PartMetadataFieldDecorator/setCustomTimeInFuture
        (get arg :timeInFuture))
    (or (nil? arg) (and (map? arg) (empty? arg)))
      (ParallelCompositeUploadBlobWriteSessionConfig$PartMetadataFieldDecorator/noOp)
    true
      (ex-info
        "failed to match edn for static-factory cond body"
        {:arg arg,
         :key
           :gcp.storage/ParallelCompositeUploadBlobWriteSessionConfig.PartMetadataFieldDecorator})))

(defn
  PartMetadataFieldDecorator-to-edn
  [^ParallelCompositeUploadBlobWriteSessionConfig$PartMetadataFieldDecorator arg]
  (throw
    (Exception.
      "to-edn is not supported for type com.google.cloud.storage.ParallelCompositeUploadBlobWriteSessionConfig.PartMetadataFieldDecorator")))

(def PartMetadataFieldDecorator-schema
  [:or
   {:closed true,
    :doc
      "A Decorator which is used to manipulate metadata fields, specifically on the part objects\ncreated in a Parallel Composite Upload\n\n@see #withPartMetadataFieldDecorator(PartMetadataFieldDecorator)\n@since 2.36.0 This new api is in preview and is subject to breaking changes.",
    :gcp/category :nested/static-factory,
    :gcp/key
      :gcp.storage/ParallelCompositeUploadBlobWriteSessionConfig.PartMetadataFieldDecorator}
   [:maybe [:map {:closed true}]] :Duration
   [:map
    {:closed true,
     :doc
       "A decorator that is used to manipulate the Custom Time Metadata field of part files. {@link\nBlobInfo#getCustomTimeOffsetDateTime()}\n\n<p>When provided with a duration, a time in the future will be calculated for each part\nobject upon upload, this new value can be used in OLM rules to cleanup abandoned part files.\n\n<p>See [CustomTime OLM\ndocumentation](https://cloud.google.com/storage/docs/lifecycle#dayssincecustomtime)\n\n@see #withPartMetadataFieldDecorator(PartMetadataFieldDecorator)\n@since 2.36.0 This new api is in preview and is subject to breaking changes."}
    [:timeInFuture :Duration]]])

(defn
  ^ParallelCompositeUploadBlobWriteSessionConfig$PartCleanupStrategy PartCleanupStrategy-from-edn
  [arg]
  (case (first (keys arg))
    :always
      (ParallelCompositeUploadBlobWriteSessionConfig$PartCleanupStrategy/always)
    :onlyOnSuccess
      (ParallelCompositeUploadBlobWriteSessionConfig$PartCleanupStrategy/onlyOnSuccess)
    :never
      (ParallelCompositeUploadBlobWriteSessionConfig$PartCleanupStrategy/never)))

(def PartCleanupStrategy-schema
  [:or
   {:closed true,
    :doc
      "A cleanup strategy which will dictate what cleanup operations are performed automatically when\nperforming a parallel composite upload.\n\n@see #withPartCleanupStrategy(PartCleanupStrategy)\n@since 2.28.0 This new api is in preview and is subject to breaking changes.",
    :gcp/category :nested/factory,
    :gcp/key
      :gcp.storage/ParallelCompositeUploadBlobWriteSessionConfig.PartCleanupStrategy}
   [:map
    {:closed true,
     :doc
       "Cleanup strategy which will always attempt to clean up part and intermediary compose objects\neither on success or on error.\n\n@see #withPartCleanupStrategy(PartCleanupStrategy)\n@since 2.28.0 This new api is in preview and is subject to breaking changes."}
    [:always :nil]]
   [:map
    {:closed true,
     :doc
       "Cleanup strategy which will only attempt to clean up parts and intermediary compose objects\neither on success.\n\n@see #withPartCleanupStrategy(PartCleanupStrategy)\n@since 2.28.0 This new api is in preview and is subject to breaking changes."}
    [:onlyOnSuccess :nil]]
   [:map
    {:closed true,
     :doc
       "Cleanup strategy which will never attempt to clean up parts or intermediary compose objects\neither on success or on error.\n\n@see #withPartCleanupStrategy(PartCleanupStrategy)\n@since 2.28.0 This new api is in preview and is subject to breaking changes."}
    [:never :nil]]])

(defn ^ParallelCompositeUploadBlobWriteSessionConfig from-edn
  [arg]
  (throw
    (Exception.
      "Class com.google.cloud.storage.ParallelCompositeUploadBlobWriteSessionConfig is read-only")))

(defn to-edn
  [^ParallelCompositeUploadBlobWriteSessionConfig arg]
  (when arg
    (let [res (cond-> {})]
      (global/strict! :gcp.storage/ParallelCompositeUploadBlobWriteSessionConfig
                      res
                      :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Immutable config builder to configure BlobWriteSession instances to perform Parallel Composite\nUploads.\n\n<p>Parallel Composite Uploads can yield higher throughput when uploading large objects. However,\nthere are some things which must be kept in mind when choosing to use this strategy.\n\n<ol>\n  <li>Performing parallel composite uploads costs more money. <a\n      href=\"https://cloud.google.com/storage/pricing#operations-by-class\">Class A</a> operations\n      are performed to create each part and to perform each compose. If a storage tier other than\n      <a href=\"https://cloud.google.com/storage/docs/storage-classes\"><code>STANDARD</code></a>\n      is used, early deletion fees apply to deletion of the parts.\n      <p>An illustrative example. Upload a 5GiB object using 64MiB as the max size per part. <br>\n      <ol>\n        <li>80 Parts will be created (Class A)\n        <li>3 compose calls will be performed (Class A)\n        <li>Delete 80 Parts along with 2 intermediary Compose objects (Free tier as long as\n            {@code STANDARD} class)\n      </ol>\n      Once the parts and intermediary compose objects are deleted, there will be no storage\n      charges related to those temporary objects.\n  <li>The service account/credentials used to perform the parallel composite upload require <a\n      href=\"https://cloud.google.com/storage/docs/access-control/iam-permissions#object_permissions\">{@code\n      storage.objects.delete}</a> in order to cleanup the temporary part and intermediary compose\n      objects. <br>\n      <i>To handle handle part and intermediary compose object deletion out of band</i> passing\n      {@link PartCleanupStrategy#never()} to {@link\n      ParallelCompositeUploadBlobWriteSessionConfig#withPartCleanupStrategy(PartCleanupStrategy)}\n      will prevent automatic cleanup.\n  <li>Please see the <a href=\"https://cloud.google.com/storage/docs/parallel-composite-uploads\">\n      Parallel composite uploads</a> documentation for a more in depth explanation of the\n      limitations of Parallel composite uploads.\n  <li>A failed upload can leave part and intermediary compose objects behind which will count as\n      storage usage, and you will be billed for it. <br>\n      By default if an upload fails, an attempt to cleanup the part and intermediary compose will\n      be made. However if the program were to crash there is no means for the client to perform\n      the cleanup. <br>\n      Every part and intermediary compose object will be created with a name which ends in {@code\n      .part}. An Object Lifecycle Management rule can be setup on your bucket to automatically\n      cleanup objects with the suffix after some period of time. See <a\n      href=\"https://cloud.google.com/storage/docs/lifecycle\">Object Lifecycle Management</a> for\n      full details and a guide on how to setup a <a\n      href=\"https://cloud.google.com/storage/docs/lifecycle#delete\">Delete</a> rule with a <a\n      href=\"https://cloud.google.com/storage/docs/lifecycle#matchesprefix-suffix\">suffix\n      match</a> condition.\n  <li>Using parallel composite uploads are not a a one size fits all solution. They have very\n      real overhead until uploading a large enough object. The inflection point is dependent upon\n      many factors, and there is no one size fits all value. You will need to experiment with\n      your deployment and workload to determine if parallel composite uploads are useful to you.\n</ol>\n\n<p>In general if you object sizes are smaller than several hundred megabytes it is unlikely\nparallel composite uploads will be beneficial to overall throughput.\n\n@see GrpcStorageOptions.Builder#setBlobWriteSessionConfig(BlobWriteSessionConfig)\n@see BlobWriteSessionConfigs#parallelCompositeUpload()\n@see Storage#blobWriteSession(BlobInfo, BlobWriteOption...)\n@see <a\n    href=\"https://cloud.google.com/storage/docs/parallel-composite-uploads\">https://cloud.google.com/storage/docs/parallel-composite-uploads</a>\n@since 2.28.0 This new api is in preview and is subject to breaking changes.",
    :gcp/category :read-only,
    :gcp/key :gcp.storage/ParallelCompositeUploadBlobWriteSessionConfig}])

(global/include-registry!
  "gcp.storage.ParallelCompositeUploadBlobWriteSessionConfig"
  {:gcp.storage/ParallelCompositeUploadBlobWriteSessionConfig schema,
   :gcp.storage/ParallelCompositeUploadBlobWriteSessionConfig.BufferAllocationStrategy
     BufferAllocationStrategy-schema,
   :gcp.storage/ParallelCompositeUploadBlobWriteSessionConfig.ExecutorSupplier
     ExecutorSupplier-schema,
   :gcp.storage/ParallelCompositeUploadBlobWriteSessionConfig.PartCleanupStrategy
     PartCleanupStrategy-schema,
   :gcp.storage/ParallelCompositeUploadBlobWriteSessionConfig.PartMetadataFieldDecorator
     PartMetadataFieldDecorator-schema,
   :gcp.storage/ParallelCompositeUploadBlobWriteSessionConfig.PartNamingStrategy
     PartNamingStrategy-schema,
   :gcp.storage/ParallelCompositeUploadBlobWriteSessionConfig.PartNamingStrategy.NoPrefix
     PartNamingStrategy$NoPrefix-schema,
   :gcp.storage/ParallelCompositeUploadBlobWriteSessionConfig.PartNamingStrategy.WithObjectLevelPrefix
     PartNamingStrategy$WithObjectLevelPrefix-schema,
   :gcp.storage/ParallelCompositeUploadBlobWriteSessionConfig.PartNamingStrategy.WithPrefix
     PartNamingStrategy$WithPrefix-schema})