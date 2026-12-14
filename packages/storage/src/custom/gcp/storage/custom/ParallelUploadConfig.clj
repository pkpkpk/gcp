(ns gcp.storage.custom.ParallelUploadConfig
  {:fqcn "com.google.cloud.storage.transfermanager.ParallelUploadConfig"}
  (:require
   [gcp.global :as g]
   [gcp.storage.BlobInfo :as BlobInfo]
   [gcp.storage.Storage :as Storage])
  (:import
   (com.google.cloud.storage.transfermanager
     ParallelUploadConfig
     ParallelUploadConfig$UploadBlobInfoFactory)))

(def upload-blob-info-factory-schema
  [:or
   {:gcp/key :gcp.storage.transfermanager/ParallelUploadConfig.UploadBlobInfoFactory}
   (g/instance-schema com.google.cloud.storage.transfermanager.ParallelUploadConfig$UploadBlobInfoFactory)
   'ifn?])

(def schema
  [:or
   {:closed       true
    :doc          "Configuration for performing Parallel Uploads with TransferManager."
    :gcp/category :accessor-with-builder
    :gcp/key      :gcp.storage.transfermanager/ParallelUploadConfig}
   (g/instance-schema com.google.cloud.storage.transfermanager.ParallelUploadConfig)
   [:map {:closed true}
    [:bucketName [:string {:min 1}]]
    [:prefix {:optional true} :string]
    [:skipIfExists {:optional true} :boolean]
    [:writeOptsPerRequest {:optional true} [:ref :gcp.storage/Storage.BlobWriteOption]]
    [:uploadBlobInfoFactory {:optional true} upload-blob-info-factory-schema]]])

(defn ^ParallelUploadConfig$UploadBlobInfoFactory ->upload-blob-info-factory
  [arg]
  (cond
    (instance? ParallelUploadConfig$UploadBlobInfoFactory arg)
    arg

    (ifn? arg)
    (reify ParallelUploadConfig$UploadBlobInfoFactory
      (apply [_ bucket-name file-name]
        (let [res (arg bucket-name file-name)]
          (if (instance? com.google.cloud.storage.BlobInfo res)
            res
            (BlobInfo/from-edn res)))))

    :else
    (throw (ex-info "Invalid uploadBlobInfoFactory" {:arg arg}))))

(defn ^ParallelUploadConfig from-edn
  [arg]
  (g/strict! :gcp.storage.transfermanager/ParallelUploadConfig arg :from-edn)
  (if (instance? ParallelUploadConfig arg)
    arg
    (let [builder (doto (ParallelUploadConfig/newBuilder)
                    (.setBucketName (:bucketName arg)))]
      (when (some? (:prefix arg))
        (.setPrefix builder (:prefix arg)))
      (when (some? (:skipIfExists arg))
        (.setSkipIfExists builder (boolean (:skipIfExists arg))))
      (when (seq (:writeOptsPerRequest arg))
        (.setWriteOptsPerRequest builder (vec (Storage/BlobWriteOption-Array-from-edn (:writeOptsPerRequest arg)))))
      (when-let [factory (:uploadBlobInfoFactory arg)]
        (.setUploadBlobInfoFactory builder (->upload-blob-info-factory factory)))
      (.build builder))))

(defn to-edn
  [^ParallelUploadConfig arg]
  (when arg
    (cond-> {:bucketName   (.getBucketName arg)
             :skipIfExists (.isSkipIfExists arg)}
      (seq (.getPrefix arg))
      (assoc :prefix (.getPrefix arg)))))

(g/include-registry! "gcp.storage.custom.ParallelUploadConfig"
  {:gcp.storage.transfermanager/ParallelUploadConfig                       schema
   :gcp.storage.transfermanager/ParallelUploadConfig.UploadBlobInfoFactory upload-blob-info-factory-schema})
