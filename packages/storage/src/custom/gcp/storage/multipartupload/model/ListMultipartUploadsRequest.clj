(ns gcp.storage.multipartupload.model.ListMultipartUploadsRequest
  {:fqcn "com.google.cloud.storage.multipartupload.model.ListMultipartUploadsRequest"}
  (:require [gcp.global :as g])
  (:import (com.google.cloud.storage.multipartupload.model ListMultipartUploadsRequest)))

(def schema
  [:or
   {:gcp/category :accessor-with-builder
    :gcp/key      :gcp.storage.multipartupload.model/ListMultipartUploadsRequest}
   (g/instance-schema com.google.cloud.storage.multipartupload.model.ListMultipartUploadsRequest)
   [:map {:closed true}
     [:bucket {:optional true} :string]
     [:delimiter {:optional true} :string]
     [:encodingType {:optional true} :string]
     [:keyMarker {:optional true} :string]
     [:maxUploads {:optional true} :int]
     [:prefix {:optional true} :string]
     [:uploadIdMarker {:optional true} :string]
     [:userProject {:optional true} :string]]])

(defn ^ListMultipartUploadsRequest from-edn [arg]
  (if (instance? ListMultipartUploadsRequest arg)
    arg
    (let [b (ListMultipartUploadsRequest/builder)]
      (when-some [v (:bucket arg)] (.bucket b v))
      (when-some [v (:delimiter arg)] (.delimiter b v))
      (when-some [v (:encodingType arg)] (.encodingType b v))
      (when-some [v (:keyMarker arg)] (.keyMarker b v))
      (when-some [v (:maxUploads arg)] (.maxUploads b v))
      (when-some [v (:prefix arg)] (.prefix b v))
      (when-some [v (:uploadIdMarker arg)] (.uploadIdMarker b v))
      (when-some [v (:userProject arg)] (.userProject b v))
      (.build b))))

(defn to-edn [^ListMultipartUploadsRequest arg]
  (when arg
    (cond-> {}
      (some? (.bucket arg)) (assoc :bucket (.bucket arg))
      (some? (.delimiter arg)) (assoc :delimiter (.delimiter arg))
      (some? (.encodingType arg)) (assoc :encodingType (.encodingType arg))
      (some? (.keyMarker arg)) (assoc :keyMarker (.keyMarker arg))
      (some? (.maxUploads arg)) (assoc :maxUploads (.maxUploads arg))
      (some? (.prefix arg)) (assoc :prefix (.prefix arg))
      (some? (.uploadIdMarker arg)) (assoc :uploadIdMarker (.uploadIdMarker arg))
      (some? (.userProject arg)) (assoc :userProject (.userProject arg)))))

(g/include-registry! "gcp.storage.multipartupload.model.ListMultipartUploadsRequest"
  {:gcp.storage.multipartupload.model/ListMultipartUploadsRequest schema})
