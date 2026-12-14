(ns gcp.storage.custom.DownloadJob
  {:fqcn "com.google.cloud.storage.transfermanager.DownloadJob"}
  (:require
   [gcp.global :as g]
   [gcp.storage.custom.DownloadResult :as DownloadResult]
   [gcp.storage.custom.ParallelDownloadConfig :as ParallelDownloadConfig])
  (:import
   (com.google.cloud.storage.transfermanager DownloadJob)))

(def schema
  [:map
   {:closed       true
    :doc          "A parallel download job sent to TransferManager."
    :gcp/category :read-only
    :gcp/key      :gcp.storage.transfermanager/DownloadJob}
   [:downloadResults [:sequential :gcp.storage.transfermanager/DownloadResult]]
   [:parallelDownloadConfig :gcp.storage.transfermanager/ParallelDownloadConfig]])

(defn from-edn
  [_arg]
  (throw (Exception. "Class com.google.cloud.storage.transfermanager.DownloadJob is read-only")))

(defn to-edn
  [^DownloadJob arg]
  (when arg
    {:downloadResults        (mapv DownloadResult/to-edn (.getDownloadResults arg))
     :parallelDownloadConfig (ParallelDownloadConfig/to-edn (.getParallelDownloadConfig arg))}))

(g/include-registry! "gcp.storage.custom.DownloadJob"
  {:gcp.storage.transfermanager/DownloadJob schema})
