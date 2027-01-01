;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.pubsub.v1.DetachSubscriptionResponse
  {:doc
     "<pre>\nResponse for the DetachSubscription method.\nReserved for future use.\n</pre>\n\nProtobuf type {@code google.pubsub.v1.DetachSubscriptionResponse}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.pubsub.v1.DetachSubscriptionResponse"
   :gcp.dev/certification
     {:base-seed 1798637204678
      :manifest "335c97eb-c593-5906-b928-c6d4add7b16d"
      :passed-stages
        {:smoke 1798637204678 :standard 1798637204679 :stress 1798637204680}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:26:44.680752652Z"}}
  (:refer-clojure :only [cond-> declare defn let when])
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
  (when arg
    (let [res (cond-> {})]
      (global/strict! :gcp.pubsub.v1/DetachSubscriptionResponse res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nResponse for the DetachSubscription method.\nReserved for future use.\n</pre>\n\nProtobuf type {@code google.pubsub.v1.DetachSubscriptionResponse}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.pubsub.v1/DetachSubscriptionResponse}])

(global/include-registry! "gcp.pubsub.v1.DetachSubscriptionResponse"
                          {:gcp.pubsub.v1/DetachSubscriptionResponse schema})