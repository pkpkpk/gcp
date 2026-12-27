;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.pubsub.v1.ValidateSchemaResponse
  {:doc
     "<pre>\nResponse for the `ValidateSchema` method.\nEmpty for now.\n</pre>\n\nProtobuf type {@code google.pubsub.v1.ValidateSchemaResponse}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.pubsub.v1.ValidateSchemaResponse"
   :gcp.dev/certification
     {:base-seed 1798407512661
      :manifest "335c97eb-c593-5906-b928-c6d4add7b16d"
      :passed-stages
        {:smoke 1798407512661 :standard 1798407512662 :stress 1798407512663}
      :protocol-hash
        "d7f465afe14d283333d0b500bc76bec60270d776c51cc012968b75af9ed60136"
      :timestamp "2026-12-27T21:38:35.743616510Z"}}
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