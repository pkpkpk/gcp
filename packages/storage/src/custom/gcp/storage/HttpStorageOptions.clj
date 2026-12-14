(ns gcp.storage.HttpStorageOptions
  {:fqcn "com.google.cloud.storage.HttpStorageOptions"}
  (:require [gcp.global :as g]
            [gcp.storage.custom.StorageOptions :as StorageOptions])
  (:import (com.google.cloud.storage HttpStorageOptions)))

(def schema
  [:or
   {:closed       true
    :doc          nil
    :gcp/category :accessor-with-builder
    :gcp/key      :gcp.storage/HttpStorageOptions}
   (g/instance-schema com.google.cloud.storage.HttpStorageOptions)
   :gcp.storage/StorageOptions])

(defn ^HttpStorageOptions from-edn
  [arg]
  (if (instance? HttpStorageOptions arg)
    arg
    (let [opts (if (map? arg) (assoc arg :transport :http) arg)]
      (StorageOptions/from-edn opts))))

(defn to-edn
  [^HttpStorageOptions arg]
  (StorageOptions/to-edn arg))

(g/include-registry! "gcp.storage.HttpStorageOptions" {:gcp.storage/HttpStorageOptions schema})
