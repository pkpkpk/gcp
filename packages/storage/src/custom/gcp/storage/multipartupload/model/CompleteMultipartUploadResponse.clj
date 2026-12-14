(ns gcp.storage.multipartupload.model.CompleteMultipartUploadResponse
  {:fqcn "com.google.cloud.storage.multipartupload.model.CompleteMultipartUploadResponse"}
  (:require [gcp.global :as g])
  (:import (com.google.cloud.storage.multipartupload.model CompleteMultipartUploadResponse)))

(def schema
  [:or
   {:gcp/category :accessor-with-builder
    :gcp/key      :gcp.storage.multipartupload.model/CompleteMultipartUploadResponse}
   (g/instance-schema com.google.cloud.storage.multipartupload.model.CompleteMultipartUploadResponse)
   [:map {:closed true}
     [:bucket {:optional true} :string]
     [:key {:optional true} :string]
     [:location {:optional true} :string]
     [:etag {:optional true} :string]
     [:crc32c {:optional true} :string]]])

(defn ^CompleteMultipartUploadResponse from-edn [arg]
  (if (instance? CompleteMultipartUploadResponse arg)
    arg
    (let [b (CompleteMultipartUploadResponse/builder)]
      (when-some [v (:bucket arg)] (.bucket b v))
      (when-some [v (:key arg)] (.key b v))
      (when-some [v (:location arg)] (.location b v))
      (when-some [v (:etag arg)] (.etag b v))
      (when-some [v (:crc32c arg)] (.crc32c b v))
      (.build b))))

(defn to-edn [^CompleteMultipartUploadResponse arg]
  (when arg
    (cond-> {}
      (some? (.bucket arg)) (assoc :bucket (.bucket arg))
      (some? (.key arg)) (assoc :key (.key arg))
      (some? (.location arg)) (assoc :location (.location arg))
      (some? (.etag arg)) (assoc :etag (.etag arg))
      (some? (.crc32c arg)) (assoc :crc32c (.crc32c arg)))))

(g/include-registry! "gcp.storage.multipartupload.model.CompleteMultipartUploadResponse"
  {:gcp.storage.multipartupload.model/CompleteMultipartUploadResponse schema})
