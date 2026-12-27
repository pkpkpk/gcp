;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.pubsub.v1.DetachSubscriptionResponse
  {:doc
     "<pre>\nResponse for the DetachSubscription method.\nReserved for future use.\n</pre>\n\nProtobuf type {@code google.pubsub.v1.DetachSubscriptionResponse}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.pubsub.v1.DetachSubscriptionResponse"
   :gcp.dev/certification
     {:base-seed 1798408000699
      :manifest "335c97eb-c593-5906-b928-c6d4add7b16d"
      :passed-stages
        {:smoke 1798408000699 :standard 1798408000700 :stress 1798408000701}
      :protocol-hash
        "d7f465afe14d283333d0b500bc76bec60270d776c51cc012968b75af9ed60136"
      :timestamp "2026-12-27T21:46:49.182627864Z"}}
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