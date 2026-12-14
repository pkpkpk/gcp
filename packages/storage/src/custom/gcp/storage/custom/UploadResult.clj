(ns gcp.storage.custom.UploadResult
  {:fqcn "com.google.cloud.storage.transfermanager.UploadResult"}
  (:require
   [gcp.global :as g]
   [gcp.storage.BlobInfo :as BlobInfo]
   [gcp.storage.transfermanager.TransferStatus :as TS])
  (:import
   (com.google.cloud.storage.transfermanager TransferStatus UploadResult)))

(def schema
  [:map
   {:closed       true
    :doc          "Result for a single upload performed by TransferManager."
    :gcp/category :read-only
    :gcp/key      :gcp.storage.transfermanager/UploadResult}
   [:input :gcp.storage/BlobInfo]
   [:status :gcp.storage.transfermanager/TransferStatus]
   [:uploadedBlob {:optional true} :gcp.storage/BlobInfo]
   [:exception {:optional true} :map]])

(defn from-edn
  [_arg]
  (throw (Exception. "Class com.google.cloud.storage.transfermanager.UploadResult is read-only")))

(defn to-edn
  [^UploadResult arg]
  (when arg
    (let [status (.getStatus arg)]
      (cond-> {:input  (BlobInfo/to-edn (.getInput arg))
               :status (.name status)}
        (= TransferStatus/SUCCESS status)
        (assoc :uploadedBlob (BlobInfo/to-edn (.getUploadedBlob arg)))

        (or (= TransferStatus/FAILED_TO_START status)
            (= TransferStatus/FAILED_TO_FINISH status))
        (assoc :exception (Throwable->map (.getException arg)))))))

(g/include-registry! "gcp.storage.custom.UploadResult"
  {:gcp.storage.transfermanager/UploadResult schema})
