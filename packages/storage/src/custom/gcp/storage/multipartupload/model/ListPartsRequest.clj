(ns gcp.storage.multipartupload.model.ListPartsRequest
  {:fqcn "com.google.cloud.storage.multipartupload.model.ListPartsRequest"}
  (:require [gcp.global :as g])
  (:import (com.google.cloud.storage.multipartupload.model ListPartsRequest)))

(def schema
  [:or
   {:gcp/category :accessor-with-builder
    :gcp/key      :gcp.storage.multipartupload.model/ListPartsRequest}
   (g/instance-schema com.google.cloud.storage.multipartupload.model.ListPartsRequest)
   [:map {:closed true}
     [:bucket {:optional true} :string]
     [:key {:optional true} :string]
     [:uploadId {:optional true} :string]
     [:maxParts {:optional true} :int]
     [:partNumberMarker {:optional true} :int]
     [:userProject {:optional true} :string]]])

(defn ^ListPartsRequest from-edn [arg]
  (if (instance? ListPartsRequest arg)
    arg
    (let [b (ListPartsRequest/builder)]
      (when-some [v (:bucket arg)] (.bucket b v))
      (when-some [v (:key arg)] (.key b v))
      (when-some [v (:uploadId arg)] (.uploadId b v))
      (when-some [v (:maxParts arg)] (.maxParts b v))
      (when-some [v (:partNumberMarker arg)] (.partNumberMarker b v))
      (when-some [v (:userProject arg)] (.userProject b v))
      (.build b))))

(defn to-edn [^ListPartsRequest arg]
  (when arg
    (cond-> {}
      (some? (.bucket arg)) (assoc :bucket (.bucket arg))
      (some? (.key arg)) (assoc :key (.key arg))
      (some? (.uploadId arg)) (assoc :uploadId (.uploadId arg))
      (some? (.maxParts arg)) (assoc :maxParts (.maxParts arg))
      (some? (.partNumberMarker arg)) (assoc :partNumberMarker (.partNumberMarker arg))
      (some? (.userProject arg)) (assoc :userProject (.userProject arg)))))

(g/include-registry! "gcp.storage.multipartupload.model.ListPartsRequest"
  {:gcp.storage.multipartupload.model/ListPartsRequest schema})
