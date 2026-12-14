(ns gcp.storage.multipartupload.model.Part
  {:fqcn "com.google.cloud.storage.multipartupload.model.Part"}
  (:require [gcp.global :as g])
  (:import (com.google.cloud.storage.multipartupload.model Part)))

(def schema
  [:or
   {:gcp/category :accessor-with-builder
    :gcp/key      :gcp.storage.multipartupload.model/Part}
   (g/instance-schema com.google.cloud.storage.multipartupload.model.Part)
   [:map {:closed true}
     [:eTag {:optional true} :string]
     [:lastModified {:optional true} (g/instance-schema java.time.OffsetDateTime)]
     [:partNumber {:optional true} :int]
     [:size {:optional true} :int]]])

(defn ^Part from-edn [arg]
  (if (instance? Part arg)
    arg
    (let [b (Part/builder)]
      (when-some [v (:eTag arg)] (.eTag b v))
      (when-some [v (:lastModified arg)] (.lastModified b v))
      (when-some [v (:partNumber arg)] (.partNumber b v))
      (when-some [v (:size arg)] (.size b v))
      (.build b))))

(defn to-edn [^Part arg]
  (when arg
    (cond-> {}
      (some? (.eTag arg)) (assoc :eTag (.eTag arg))
      (some? (.lastModified arg)) (assoc :lastModified (.lastModified arg))
      (some? (.partNumber arg)) (assoc :partNumber (.partNumber arg))
      (some? (.size arg)) (assoc :size (.size arg)))))

(g/include-registry! "gcp.storage.multipartupload.model.Part"
  {:gcp.storage.multipartupload.model/Part schema})
