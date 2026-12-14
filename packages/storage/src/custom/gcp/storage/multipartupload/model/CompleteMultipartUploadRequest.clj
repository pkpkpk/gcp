(ns gcp.storage.multipartupload.model.CompleteMultipartUploadRequest
  {:fqcn "com.google.cloud.storage.multipartupload.model.CompleteMultipartUploadRequest"}
  (:require [gcp.global :as g]
            [gcp.storage.multipartupload.model.CompletedMultipartUpload :as CompletedMultipartUpload])
  (:import (com.google.cloud.storage.multipartupload.model CompleteMultipartUploadRequest)))

(def schema
  [:or
   {:gcp/category :accessor-with-builder
    :gcp/key      :gcp.storage.multipartupload.model/CompleteMultipartUploadRequest}
   (g/instance-schema com.google.cloud.storage.multipartupload.model.CompleteMultipartUploadRequest)
   [:map {:closed true}
     [:bucket {:optional true} :string]
     [:key {:optional true} :string]
     [:uploadId {:optional true} :string]
     [:multipartUpload {:optional true} :gcp.storage.multipartupload.model/CompletedMultipartUpload]
     [:userProject {:optional true} :string]]])

(defn ^CompleteMultipartUploadRequest from-edn [arg]
  (if (instance? CompleteMultipartUploadRequest arg)
    arg
    (let [b (CompleteMultipartUploadRequest/builder)]
      (when-some [v (:bucket arg)] (.bucket b v))
      (when-some [v (:key arg)] (.key b v))
      (when-some [v (:uploadId arg)] (.uploadId b v))
      (when-some [v (:multipartUpload arg)] (.multipartUpload b (CompletedMultipartUpload/from-edn v)))
      (when-some [v (:userProject arg)] (.userProject b v))
      (.build b))))

(defn to-edn [^CompleteMultipartUploadRequest arg]
  (when arg
    (cond-> {}
      (some? (.bucket arg)) (assoc :bucket (.bucket arg))
      (some? (.key arg)) (assoc :key (.key arg))
      (some? (.uploadId arg)) (assoc :uploadId (.uploadId arg))
      (some? (.multipartUpload arg)) (assoc :multipartUpload (CompletedMultipartUpload/to-edn (.multipartUpload arg)))
      (some? (.userProject arg)) (assoc :userProject (.userProject arg)))))

(g/include-registry! "gcp.storage.multipartupload.model.CompleteMultipartUploadRequest"
  {:gcp.storage.multipartupload.model/CompleteMultipartUploadRequest schema})
