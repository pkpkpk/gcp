(ns gcp.storage.custom.UploadJob
  {:fqcn "com.google.cloud.storage.transfermanager.UploadJob"}
  (:require
   [gcp.global :as g]
   [gcp.storage.custom.ParallelUploadConfig :as ParallelUploadConfig]
   [gcp.storage.custom.UploadResult :as UploadResult])
  (:import
   (com.google.cloud.storage.transfermanager UploadJob)))

(def schema
  [:map
   {:closed       true
    :doc          "A parallel upload job sent to TransferManager."
    :gcp/category :read-only
    :gcp/key      :gcp.storage.transfermanager/UploadJob}
   [:uploadResults [:sequential :gcp.storage.transfermanager/UploadResult]]
   [:parallelUploadConfig :gcp.storage.transfermanager/ParallelUploadConfig]])

(defn from-edn
  [_arg]
  (throw (Exception. "Class com.google.cloud.storage.transfermanager.UploadJob is read-only")))

(defn to-edn
  [^UploadJob arg]
  (when arg
    {:uploadResults        (mapv UploadResult/to-edn (.getUploadResults arg))
     :parallelUploadConfig (ParallelUploadConfig/to-edn (.getParallelUploadConfig arg))}))

(g/include-registry! "gcp.storage.custom.UploadJob"
  {:gcp.storage.transfermanager/UploadJob schema})
