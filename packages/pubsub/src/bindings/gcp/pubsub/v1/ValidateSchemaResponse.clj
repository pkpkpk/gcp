;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.pubsub.v1.ValidateSchemaResponse
  {:doc
     "<pre>\nResponse for the `ValidateSchema` method.\nEmpty for now.\n</pre>\n\nProtobuf type {@code google.pubsub.v1.ValidateSchemaResponse}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.pubsub.v1.ValidateSchemaResponse"
   :gcp.dev/certification
     {:base-seed 1797003891043
      :manifest "086e6190-7195-5c7c-9be9-edb37e240f17"
      :passed-stages
        {:smoke 1797003891043 :standard 1797003891044 :stress 1797003891045}
      :protocol-hash
        "c34adfccf0ff859bfde15de5a914b89adc9f93c0b0f9c8c6cd3b8022fa8810b4"
      :timestamp "2026-12-11T15:44:51.976766844Z"}}
  (:require [gcp.global :as global])
  (:import [com.google.pubsub.v1 ValidateSchemaResponse
            ValidateSchemaResponse$Builder]))

(declare from-edn to-edn)

(defn ^ValidateSchemaResponse from-edn
  [arg]
  (global/strict! :gcp.pubsub.v1/ValidateSchemaResponse arg :from-edn)
  (let [builder (ValidateSchemaResponse/newBuilder)] (.build builder)))

(defn to-edn
  [^ValidateSchemaResponse arg]
  {:post [(global/strict! :gcp.pubsub.v1/ValidateSchemaResponse % :to-edn)]}
  (when arg (cond-> {})))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nResponse for the `ValidateSchema` method.\nEmpty for now.\n</pre>\n\nProtobuf type {@code google.pubsub.v1.ValidateSchemaResponse}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.pubsub.v1/ValidateSchemaResponse}])

(global/include-registry! "gcp.pubsub.v1.ValidateSchemaResponse"
                          {:gcp.pubsub.v1/ValidateSchemaResponse schema})