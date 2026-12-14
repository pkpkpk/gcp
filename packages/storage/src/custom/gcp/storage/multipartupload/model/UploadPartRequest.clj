(ns gcp.storage.multipartupload.model.UploadPartRequest
  {:fqcn "com.google.cloud.storage.multipartupload.model.UploadPartRequest"}
  (:require [gcp.global :as g])
  (:import (com.google.cloud.storage.multipartupload.model UploadPartRequest)))

(def schema
  [:or
   {:gcp/category :accessor-with-builder
    :gcp/key      :gcp.storage.multipartupload.model/UploadPartRequest}
   (g/instance-schema com.google.cloud.storage.multipartupload.model.UploadPartRequest)
   [:map {:closed true}
     [:bucket {:optional true} :string]
     [:key {:optional true} :string]
     [:partNumber {:optional true} :int]
     [:uploadId {:optional true} :string]
     [:crc32c {:optional true} :string]
     [:userProject {:optional true} :string]]])

(defn ^UploadPartRequest from-edn [arg]
  (if (instance? UploadPartRequest arg)
    arg
    (let [b (UploadPartRequest/builder)]
      (when-some [v (:bucket arg)] (.bucket b v))
      (when-some [v (:key arg)] (.key b v))
      (when-some [v (:partNumber arg)] (.partNumber b v))
      (when-some [v (:uploadId arg)] (.uploadId b v))
      (when-some [v (:crc32c arg)] (.crc32c b v))
      (when-some [v (:userProject arg)] (.userProject b v))
      (.build b))))

(defn to-edn [^UploadPartRequest arg]
  (when arg
    (cond-> {}
      (some? (.bucket arg)) (assoc :bucket (.bucket arg))
      (some? (.key arg)) (assoc :key (.key arg))
      (some? (.partNumber arg)) (assoc :partNumber (.partNumber arg))
      (some? (.uploadId arg)) (assoc :uploadId (.uploadId arg))
      (some? (.crc32c arg)) (assoc :crc32c (.crc32c arg))
      (some? (.userProject arg)) (assoc :userProject (.userProject arg)))))

(g/include-registry! "gcp.storage.multipartupload.model.UploadPartRequest"
  {:gcp.storage.multipartupload.model/UploadPartRequest schema})
