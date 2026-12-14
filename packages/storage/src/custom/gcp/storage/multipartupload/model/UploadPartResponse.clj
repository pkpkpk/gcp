(ns gcp.storage.multipartupload.model.UploadPartResponse
  {:fqcn "com.google.cloud.storage.multipartupload.model.UploadPartResponse"}
  (:require [gcp.global :as g])
  (:import (com.google.cloud.storage.multipartupload.model UploadPartResponse)))

(def schema
  [:or
   {:gcp/category :accessor-with-builder
    :gcp/key      :gcp.storage.multipartupload.model/UploadPartResponse}
   (g/instance-schema com.google.cloud.storage.multipartupload.model.UploadPartResponse)
   [:map {:closed true}
     [:crc32c {:optional true} :string]
     [:eTag {:optional true} :string]
     [:md5 {:optional true} :string]]])

(defn ^UploadPartResponse from-edn [arg]
  (if (instance? UploadPartResponse arg)
    arg
    (let [b (UploadPartResponse/builder)]
      (when-some [v (:crc32c arg)] (.crc32c b v))
      (when-some [v (:eTag arg)] (.eTag b v))
      (when-some [v (:md5 arg)] (.md5 b v))
      (.build b))))

(defn to-edn [^UploadPartResponse arg]
  (when arg
    (cond-> {}
      (some? (.crc32c arg)) (assoc :crc32c (.crc32c arg))
      (some? (.eTag arg)) (assoc :eTag (.eTag arg))
      (some? (.md5 arg)) (assoc :md5 (.md5 arg)))))

(g/include-registry! "gcp.storage.multipartupload.model.UploadPartResponse"
  {:gcp.storage.multipartupload.model/UploadPartResponse schema})
