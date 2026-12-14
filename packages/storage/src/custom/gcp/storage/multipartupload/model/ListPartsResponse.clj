(ns gcp.storage.multipartupload.model.ListPartsResponse
  {:fqcn "com.google.cloud.storage.multipartupload.model.ListPartsResponse"}
  (:require [gcp.global :as g]
            [gcp.storage.multipartupload.model.Part :as Part])
  (:import (com.google.cloud.storage StorageClass)
           (com.google.cloud.storage.multipartupload.model ListPartsResponse)))

(def schema
  [:or
   {:gcp/category :accessor-with-builder
    :gcp/key      :gcp.storage.multipartupload.model/ListPartsResponse}
   (g/instance-schema com.google.cloud.storage.multipartupload.model.ListPartsResponse)
   [:map {:closed true}
     [:bucket {:optional true} :string]
     [:key {:optional true} :string]
     [:uploadId {:optional true} :string]
     [:maxParts {:optional true} :int]
     [:nextPartNumberMarker {:optional true} :int]
     [:partNumberMarker {:optional true} :int]
     [:parts {:optional true} [:sequential :gcp.storage.multipartupload.model/Part]]
     [:storageClass {:optional true} [:or (g/instance-schema com.google.cloud.storage.StorageClass) :string :keyword]]
     [:truncated {:optional true} :boolean]]])

(defn ^ListPartsResponse from-edn [arg]
  (if (instance? ListPartsResponse arg)
    arg
    (let [b (ListPartsResponse/builder)]
      (when-some [v (:bucket arg)] (.bucket b v))
      (when-some [v (:key arg)] (.key b v))
      (when-some [v (:uploadId arg)] (.uploadId b v))
      (when-some [v (:maxParts arg)] (.maxParts b v))
      (when-some [v (:nextPartNumberMarker arg)] (.nextPartNumberMarker b v))
      (when-some [v (:partNumberMarker arg)] (.partNumberMarker b v))
      (when-let [v (:parts arg)] (.parts b (mapv Part/from-edn v)))
      (when-some [v (:storageClass arg)] (.storageClass b (#(if (instance? StorageClass %) % (StorageClass/valueOf (name %))) v)))
      (when-some [v (:truncated arg)] (.truncated b v))
      (.build b))))

(defn to-edn [^ListPartsResponse arg]
  (when arg
    (cond-> {}
      (some? (.bucket arg)) (assoc :bucket (.bucket arg))
      (some? (.key arg)) (assoc :key (.key arg))
      (some? (.uploadId arg)) (assoc :uploadId (.uploadId arg))
      (some? (.maxParts arg)) (assoc :maxParts (.maxParts arg))
      (some? (.nextPartNumberMarker arg)) (assoc :nextPartNumberMarker (.nextPartNumberMarker arg))
      (some? (.partNumberMarker arg)) (assoc :partNumberMarker (.partNumberMarker arg))
      (some? (.parts arg)) (assoc :parts (mapv Part/to-edn (.parts arg)))
      (some? (.storageClass arg)) (assoc :storageClass (#(.name ^StorageClass %) (.storageClass arg)))
      (some? (.truncated arg)) (assoc :truncated (.truncated arg)))))

(g/include-registry! "gcp.storage.multipartupload.model.ListPartsResponse"
  {:gcp.storage.multipartupload.model/ListPartsResponse schema})
