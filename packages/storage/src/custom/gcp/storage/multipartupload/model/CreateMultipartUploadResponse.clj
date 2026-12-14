(ns gcp.storage.multipartupload.model.CreateMultipartUploadResponse
  {:fqcn "com.google.cloud.storage.multipartupload.model.CreateMultipartUploadResponse"}
  (:require [gcp.global :as g])
  (:import (com.google.cloud.storage.multipartupload.model CreateMultipartUploadResponse)))

(def schema
  [:or
   {:gcp/category :accessor-with-builder
    :gcp/key      :gcp.storage.multipartupload.model/CreateMultipartUploadResponse}
   (g/instance-schema com.google.cloud.storage.multipartupload.model.CreateMultipartUploadResponse)
   [:map {:closed true}
     [:bucket {:optional true} :string]
     [:key {:optional true} :string]
     [:uploadId {:optional true} :string]]])

(defn ^CreateMultipartUploadResponse from-edn [arg]
  (if (instance? CreateMultipartUploadResponse arg)
    arg
    (let [b (CreateMultipartUploadResponse/builder)]
      (when-some [v (:bucket arg)] (.bucket b v))
      (when-some [v (:key arg)] (.key b v))
      (when-some [v (:uploadId arg)] (.uploadId b v))
      (.build b))))

(defn to-edn [^CreateMultipartUploadResponse arg]
  (when arg
    (cond-> {}
      (some? (.bucket arg)) (assoc :bucket (.bucket arg))
      (some? (.key arg)) (assoc :key (.key arg))
      (some? (.uploadId arg)) (assoc :uploadId (.uploadId arg)))))

(g/include-registry! "gcp.storage.multipartupload.model.CreateMultipartUploadResponse"
  {:gcp.storage.multipartupload.model/CreateMultipartUploadResponse schema})
