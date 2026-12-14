(ns gcp.storage.transfermanager.TransferStatus
  {:doc
     "The status of a Upload/Download operation performed by Transfer Manager.",
   :fqcn "com.google.cloud.storage.transfermanager.TransferStatus"}
  (:require [gcp.global :as global])
  (:import [com.google.cloud.storage.transfermanager TransferStatus]))

(declare from-edn to-edn)

(def schema
  [:enum
   {:closed true,
    :doc
      "The status of a Upload/Download operation performed by Transfer Manager.",
    :gcp/category :enum,
    :gcp/key :gcp.storage.transfermanager/TransferStatus} "FAILED_TO_START"
   "FAILED_TO_FINISH" "SKIPPED" "SUCCESS"])

(global/include-registry! "gcp.storage.transfermanager.TransferStatus"
                          {:gcp.storage.transfermanager/TransferStatus schema})
