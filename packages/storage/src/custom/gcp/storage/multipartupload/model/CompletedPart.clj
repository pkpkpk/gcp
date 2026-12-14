(ns gcp.storage.multipartupload.model.CompletedPart
  {:fqcn "com.google.cloud.storage.multipartupload.model.CompletedPart"}
  (:require [gcp.global :as g])
  (:import (com.google.cloud.storage.multipartupload.model CompletedPart)))

(def schema
  [:or
   {:gcp/category :accessor-with-builder
    :gcp/key      :gcp.storage.multipartupload.model/CompletedPart}
   (g/instance-schema com.google.cloud.storage.multipartupload.model.CompletedPart)
   [:map {:closed true}
     [:eTag {:optional true} :string]
     [:partNumber {:optional true} :int]]])

(defn ^CompletedPart from-edn [arg]
  (if (instance? CompletedPart arg)
    arg
    (let [b (CompletedPart/builder)]
      (when-some [v (:eTag arg)] (.eTag b v))
      (when-some [v (:partNumber arg)] (.partNumber b v))
      (.build b))))

(defn to-edn [^CompletedPart arg]
  (when arg
    (cond-> {}
      (some? (.eTag arg)) (assoc :eTag (.eTag arg))
      (some? (.partNumber arg)) (assoc :partNumber (.partNumber arg)))))

(g/include-registry! "gcp.storage.multipartupload.model.CompletedPart"
  {:gcp.storage.multipartupload.model/CompletedPart schema})
