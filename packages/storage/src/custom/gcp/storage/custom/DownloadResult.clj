(ns gcp.storage.custom.DownloadResult
  {:fqcn "com.google.cloud.storage.transfermanager.DownloadResult"}
  (:require
   [gcp.global :as g]
   [gcp.storage.BlobInfo :as BlobInfo]
   [gcp.storage.transfermanager.TransferStatus :as TS])
  (:import
   (com.google.cloud.storage.transfermanager DownloadResult TransferStatus)))

(def schema
  [:map
   {:closed       true
    :doc          "Result for a single download performed by TransferManager."
    :gcp/category :read-only
    :gcp/key      :gcp.storage.transfermanager/DownloadResult}
   [:input :gcp.storage/BlobInfo]
   [:status :gcp.storage.transfermanager/TransferStatus]
   [:outputDestination {:optional true} (g/instance-schema java.nio.file.Path)]
   [:exception {:optional true} :map]])

(defn from-edn
  [_arg]
  (throw (Exception. "Class com.google.cloud.storage.transfermanager.DownloadResult is read-only")))

(defn to-edn
  [^DownloadResult arg]
  (when arg
    (let [status (.getStatus arg)]
      (cond-> {:input  (BlobInfo/to-edn (.getInput arg))
               :status (.name status)}
        (= TransferStatus/SUCCESS status)
        (assoc :outputDestination (.getOutputDestination arg))

        (or (= TransferStatus/FAILED_TO_START status)
            (= TransferStatus/FAILED_TO_FINISH status))
        (assoc :exception (Throwable->map (.getException arg)))))))

(g/include-registry! "gcp.storage.custom.DownloadResult"
  {:gcp.storage.transfermanager/DownloadResult schema})
