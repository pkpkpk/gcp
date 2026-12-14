(ns gcp.storage.multipartupload.model.CompletedMultipartUpload
  {:fqcn "com.google.cloud.storage.multipartupload.model.CompletedMultipartUpload"}
  (:require [gcp.global :as g]
            [gcp.storage.multipartupload.model.CompletedPart :as CompletedPart])
  (:import (com.google.cloud.storage.multipartupload.model CompletedMultipartUpload)))

(def schema
  [:or
   {:gcp/category :accessor-with-builder
    :gcp/key      :gcp.storage.multipartupload.model/CompletedMultipartUpload}
   (g/instance-schema com.google.cloud.storage.multipartupload.model.CompletedMultipartUpload)
   [:map {:closed true}
     [:parts {:optional true} [:sequential :gcp.storage.multipartupload.model/CompletedPart]]]])

(defn ^CompletedMultipartUpload from-edn [arg]
  (if (instance? CompletedMultipartUpload arg)
    arg
    (let [b (CompletedMultipartUpload/builder)]
      (when-let [v (:parts arg)] (.parts b (mapv CompletedPart/from-edn v)))
      (.build b))))

(defn to-edn [^CompletedMultipartUpload arg]
  (when arg
    (cond-> {}
      (some? (.parts arg)) (assoc :parts (mapv CompletedPart/to-edn (.parts arg))))))

(g/include-registry! "gcp.storage.multipartupload.model.CompletedMultipartUpload"
  {:gcp.storage.multipartupload.model/CompletedMultipartUpload schema})
