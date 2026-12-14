(ns gcp.storage.multipartupload.model.AbortMultipartUploadResponse
  {:fqcn "com.google.cloud.storage.multipartupload.model.AbortMultipartUploadResponse"}
  (:require [gcp.global :as g])
  (:import (com.google.cloud.storage.multipartupload.model AbortMultipartUploadResponse)))

(def schema
  [:or
   {:gcp/category :accessor-with-builder
    :gcp/key      :gcp.storage.multipartupload.model/AbortMultipartUploadResponse}
   (g/instance-schema com.google.cloud.storage.multipartupload.model.AbortMultipartUploadResponse)
   [:map {:closed true}]])

(defn ^AbortMultipartUploadResponse from-edn [arg]
  (when (instance? AbortMultipartUploadResponse arg)
    arg))

(defn to-edn [^AbortMultipartUploadResponse arg]
  (when arg {}))

(g/include-registry! "gcp.storage.multipartupload.model.AbortMultipartUploadResponse"
  {:gcp.storage.multipartupload.model/AbortMultipartUploadResponse schema})
