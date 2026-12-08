(ns gcp.storage.custom.StorageRetryStrategy
  {:fqcn "com.google.cloud.storage.StorageRetryStrategy"}
  (:require [gcp.global :as g])
  (:import (com.google.cloud.storage StorageRetryStrategy)))

(defn ^StorageRetryStrategy from-edn [arg]
  (g/strict! :gcp.storage/StorageRetryStrategy arg)
  (if (instance? StorageRetryStrategy arg)
    arg
    (case (get arg :strategy)
      :uniform (StorageRetryStrategy/getUniformStorageRetryStrategy)
      :legacy  (StorageRetryStrategy/getLegacyStorageRetryStrategy)
      (StorageRetryStrategy/getDefaultStorageRetryStrategy))))

(defn to-edn [_] (throw (Exception. "StorageRetryStrategy is write-only")))

(def schema
  [:or
   {:gcp/key     :gcp.storage/StorageRetryStrategy
    :write-only? true}
   (g/instance-schema com.google.cloud.storage.StorageRetryStrategy)
   [:maybe
    [:map {:closed true}
     [:strategy {:optional true} [:enum :uniform :default :legacy]]]]])

(g/include-registry! "gcp.storage.custom.StorageRetryStrategy"
                     {:gcp.storage/StorageRetryStrategy schema})
