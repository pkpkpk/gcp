(ns gcp.storage.multipartupload.model.AbortMultipartUploadRequest
  {:fqcn "com.google.cloud.storage.multipartupload.model.AbortMultipartUploadRequest"}
  (:require [gcp.global :as g])
  (:import (com.google.cloud.storage.multipartupload.model AbortMultipartUploadRequest)))

(def schema
  [:or
   {:gcp/category :accessor-with-builder
    :gcp/key      :gcp.storage.multipartupload.model/AbortMultipartUploadRequest}
   (g/instance-schema com.google.cloud.storage.multipartupload.model.AbortMultipartUploadRequest)
   [:map {:closed true}
     [:bucket {:optional true} :string]
     [:key {:optional true} :string]
     [:uploadId {:optional true} :string]
     [:userProject {:optional true} :string]]])

(defn ^AbortMultipartUploadRequest from-edn [arg]
  (if (instance? AbortMultipartUploadRequest arg)
    arg
    (let [b (AbortMultipartUploadRequest/builder)]
      (when-some [v (:bucket arg)] (.bucket b v))
      (when-some [v (:key arg)] (.key b v))
      (when-some [v (:uploadId arg)] (.uploadId b v))
      (when-some [v (:userProject arg)] (.userProject b v))
      (.build b))))

(defn to-edn [^AbortMultipartUploadRequest arg]
  (when arg
    (cond-> {}
      (some? (.bucket arg)) (assoc :bucket (.bucket arg))
      (some? (.key arg)) (assoc :key (.key arg))
      (some? (.uploadId arg)) (assoc :uploadId (.uploadId arg))
      (some? (.userProject arg)) (assoc :userProject (.userProject arg)))))

(g/include-registry! "gcp.storage.multipartupload.model.AbortMultipartUploadRequest"
  {:gcp.storage.multipartupload.model/AbortMultipartUploadRequest schema})
