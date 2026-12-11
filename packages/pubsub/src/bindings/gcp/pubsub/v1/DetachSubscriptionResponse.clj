;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.pubsub.v1.DetachSubscriptionResponse
  {:doc
     "<pre>\nResponse for the DetachSubscription method.\nReserved for future use.\n</pre>\n\nProtobuf type {@code google.pubsub.v1.DetachSubscriptionResponse}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.pubsub.v1.DetachSubscriptionResponse"
   :gcp.dev/certification
     {:base-seed 1797003981409
      :manifest "086e6190-7195-5c7c-9be9-edb37e240f17"
      :passed-stages
        {:smoke 1797003981409 :standard 1797003981410 :stress 1797003981411}
      :protocol-hash
        "c34adfccf0ff859bfde15de5a914b89adc9f93c0b0f9c8c6cd3b8022fa8810b4"
      :timestamp "2026-12-11T15:46:22.380898237Z"}}
  (:require [gcp.global :as global])
  (:import [com.google.pubsub.v1 DetachSubscriptionResponse
            DetachSubscriptionResponse$Builder]))

(declare from-edn to-edn)

(defn ^DetachSubscriptionResponse from-edn
  [arg]
  (global/strict! :gcp.pubsub.v1/DetachSubscriptionResponse arg :from-edn)
  (let [builder (DetachSubscriptionResponse/newBuilder)] (.build builder)))

(defn to-edn
  [^DetachSubscriptionResponse arg]
  {:post [(global/strict! :gcp.pubsub.v1/DetachSubscriptionResponse % :to-edn)]}
  (when arg (cond-> {})))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nResponse for the DetachSubscription method.\nReserved for future use.\n</pre>\n\nProtobuf type {@code google.pubsub.v1.DetachSubscriptionResponse}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.pubsub.v1/DetachSubscriptionResponse}])

(global/include-registry! "gcp.pubsub.v1.DetachSubscriptionResponse"
                          {:gcp.pubsub.v1/DetachSubscriptionResponse schema})