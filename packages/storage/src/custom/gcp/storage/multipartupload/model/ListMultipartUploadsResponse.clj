(ns gcp.storage.multipartupload.model.ListMultipartUploadsResponse
  {:fqcn "com.google.cloud.storage.multipartupload.model.ListMultipartUploadsResponse"}
  (:require [gcp.global :as g]
            [gcp.storage.multipartupload.model.MultipartUpload :as MultipartUpload])
  (:import (com.google.cloud.storage.multipartupload.model ListMultipartUploadsResponse)))

(def schema
  [:or
   {:gcp/category :accessor-with-builder
    :gcp/key      :gcp.storage.multipartupload.model/ListMultipartUploadsResponse}
   (g/instance-schema com.google.cloud.storage.multipartupload.model.ListMultipartUploadsResponse)
   [:map {:closed true}
     [:bucket {:optional true} :string]
     [:commonPrefixes {:optional true} [:sequential :string]]
     [:delimiter {:optional true} :string]
     [:encodingType {:optional true} :string]
     [:keyMarker {:optional true} :string]
     [:maxUploads {:optional true} :int]
     [:nextKeyMarker {:optional true} :string]
     [:nextUploadIdMarker {:optional true} :string]
     [:prefix {:optional true} :string]
     [:truncated {:optional true} :boolean]
     [:uploadIdMarker {:optional true} :string]
     [:uploads {:optional true} [:sequential :gcp.storage.multipartupload.model/MultipartUpload]]]])

(defn ^ListMultipartUploadsResponse from-edn [arg]
  (if (instance? ListMultipartUploadsResponse arg)
    arg
    (let [b (ListMultipartUploadsResponse/builder)]
      (when-some [v (:bucket arg)] (.bucket b v))
      (when-some [v (:commonPrefixes arg)] (.commonPrefixes b v))
      (when-some [v (:delimiter arg)] (.delimiter b v))
      (when-some [v (:encodingType arg)] (.encodingType b v))
      (when-some [v (:keyMarker arg)] (.keyMarker b v))
      (when-some [v (:maxUploads arg)] (.maxUploads b v))
      (when-some [v (:nextKeyMarker arg)] (.nextKeyMarker b v))
      (when-some [v (:nextUploadIdMarker arg)] (.nextUploadIdMarker b v))
      (when-some [v (:prefix arg)] (.prefix b v))
      (when-some [v (:truncated arg)] (.truncated b v))
      (when-some [v (:uploadIdMarker arg)] (.uploadIdMarker b v))
      (when-let [v (:uploads arg)] (.uploads b (mapv MultipartUpload/from-edn v)))
      (.build b))))

(defn to-edn [^ListMultipartUploadsResponse arg]
  (when arg
    (cond-> {}
      (some? (.bucket arg)) (assoc :bucket (.bucket arg))
      (some? (.commonPrefixes arg)) (assoc :commonPrefixes (.commonPrefixes arg))
      (some? (.delimiter arg)) (assoc :delimiter (.delimiter arg))
      (some? (.encodingType arg)) (assoc :encodingType (.encodingType arg))
      (some? (.keyMarker arg)) (assoc :keyMarker (.keyMarker arg))
      (some? (.maxUploads arg)) (assoc :maxUploads (.maxUploads arg))
      (some? (.nextKeyMarker arg)) (assoc :nextKeyMarker (.nextKeyMarker arg))
      (some? (.nextUploadIdMarker arg)) (assoc :nextUploadIdMarker (.nextUploadIdMarker arg))
      (some? (.prefix arg)) (assoc :prefix (.prefix arg))
      (some? (.truncated arg)) (assoc :truncated (.truncated arg))
      (some? (.uploadIdMarker arg)) (assoc :uploadIdMarker (.uploadIdMarker arg))
      (some? (.uploads arg)) (assoc :uploads (mapv MultipartUpload/to-edn (.uploads arg))))))

(g/include-registry! "gcp.storage.multipartupload.model.ListMultipartUploadsResponse"
  {:gcp.storage.multipartupload.model/ListMultipartUploadsResponse schema})
