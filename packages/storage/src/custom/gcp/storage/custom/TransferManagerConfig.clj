(ns gcp.storage.custom.TransferManagerConfig
  {:fqcn "com.google.cloud.storage.transfermanager.TransferManagerConfig"}
  (:require
   [gcp.global :as g]
   [gcp.storage.ParallelCompositeUploadBlobWriteSessionConfig :as PCU]
   [gcp.storage.custom.StorageOptions :as SO])
  (:import
   (com.google.cloud.storage.transfermanager TransferManager TransferManagerConfig)))

(def schema
  [:or
   {:closed       true
    :doc          "Configuration for an instance of TransferManager."
    :gcp/category :accessor-with-builder
    :gcp/key      :gcp.storage.transfermanager/TransferManagerConfig}
   (g/instance-schema com.google.cloud.storage.transfermanager.TransferManagerConfig)
   [:maybe
    [:map {:closed true}
     [:maxWorkers {:optional true} :i32]
     [:perWorkerBufferSize {:optional true} :i32]
     [:allowDivideAndConquerDownload {:optional true} :boolean]
     [:allowParallelCompositeUpload {:optional true} :boolean]
     [:storageOptions {:optional true} :gcp.storage/StorageOptions]
     [:parallelCompositeUploadPartNamingStrategy {:optional true}
      :gcp.storage/ParallelCompositeUploadBlobWriteSessionConfig.PartNamingStrategy]]]])

(defn ^TransferManagerConfig from-edn
  ([] (from-edn nil))
  ([arg]
   (g/strict! :gcp.storage.transfermanager/TransferManagerConfig arg :from-edn)
   (if (instance? TransferManagerConfig arg)
     arg
     (let [builder (TransferManagerConfig/newBuilder)]
       (when (some? (:maxWorkers arg))
         (.setMaxWorkers builder (int (:maxWorkers arg))))
       (when (some? (:perWorkerBufferSize arg))
         (.setPerWorkerBufferSize builder (int (:perWorkerBufferSize arg))))
       (when (some? (:allowDivideAndConquerDownload arg))
         (.setAllowDivideAndConquerDownload builder (boolean (:allowDivideAndConquerDownload arg))))
       (when (some? (:allowParallelCompositeUpload arg))
         (.setAllowParallelCompositeUpload builder (boolean (:allowParallelCompositeUpload arg))))
       (when (contains? arg :storageOptions)
         (.setStorageOptions builder (SO/from-edn (:storageOptions arg))))
       (when-let [strategy (:parallelCompositeUploadPartNamingStrategy arg)]
         (.setParallelCompositeUploadPartNamingStrategy
           builder
           (PCU/PartNamingStrategy-from-edn strategy)))
       (.build builder)))))

(defn to-edn
  [^TransferManagerConfig arg]
  {:post [(g/strict! :gcp.storage.transfermanager/TransferManagerConfig % :to-edn)]}
  (when arg
    (cond-> {:maxWorkers                    (.getMaxWorkers arg)
             :perWorkerBufferSize           (.getPerWorkerBufferSize arg)
             :allowDivideAndConquerDownload (.isAllowDivideAndConquerDownload arg)
             :allowParallelCompositeUpload  (.isAllowParallelCompositeUpload arg)}
      (.getStorageOptions arg)
      (assoc :storageOptions (SO/to-edn (.getStorageOptions arg))))))

(defn ^TransferManager get-service
  [arg]
  (if (instance? TransferManager arg)
    arg
    (.getService (from-edn arg))))

(g/include-registry! "gcp.storage.custom.TransferManagerConfig"
  {:gcp.storage.transfermanager/TransferManagerConfig schema})
