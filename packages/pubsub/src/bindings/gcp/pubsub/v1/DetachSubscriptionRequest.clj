;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.pubsub.v1.DetachSubscriptionRequest
  {:doc
     "<pre>\nRequest for the DetachSubscription method.\n</pre>\n\nProtobuf type {@code google.pubsub.v1.DetachSubscriptionRequest}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.pubsub.v1.DetachSubscriptionRequest"
   :gcp.dev/certification
     {:base-seed 1797003935648
      :manifest "086e6190-7195-5c7c-9be9-edb37e240f17"
      :passed-stages
        {:smoke 1797003935648 :standard 1797003935649 :stress 1797003935650}
      :protocol-hash
        "c34adfccf0ff859bfde15de5a914b89adc9f93c0b0f9c8c6cd3b8022fa8810b4"
      :timestamp "2026-12-11T15:45:36.635381674Z"}}
  (:require [gcp.global :as global])
  (:import [com.google.pubsub.v1 DetachSubscriptionRequest
            DetachSubscriptionRequest$Builder]))

(declare from-edn to-edn)

(defn ^DetachSubscriptionRequest from-edn
  [arg]
  (global/strict! :gcp.pubsub.v1/DetachSubscriptionRequest arg :from-edn)
  (let [builder (DetachSubscriptionRequest/newBuilder)]
    (when (some? (get arg :subscription))
      (.setSubscription builder (get arg :subscription)))
    (.build builder)))

(defn to-edn
  [^DetachSubscriptionRequest arg]
  {:post [(global/strict! :gcp.pubsub.v1/DetachSubscriptionRequest % :to-edn)]}
  (when arg (cond-> {:subscription (.getSubscription arg)})))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nRequest for the DetachSubscription method.\n</pre>\n\nProtobuf type {@code google.pubsub.v1.DetachSubscriptionRequest}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.pubsub.v1/DetachSubscriptionRequest}
   [:subscription
    {:getter-doc
       "<pre>\nRequired. The subscription to detach.\nFormat is `projects/{project}/subscriptions/{subscription}`.\n</pre>\n\n<code>\nstring subscription = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }\n</code>\n\n@return The subscription.",
     :setter-doc
       "<pre>\nRequired. The subscription to detach.\nFormat is `projects/{project}/subscriptions/{subscription}`.\n</pre>\n\n<code>\nstring subscription = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }\n</code>\n\n@param value The subscription to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.pubsub.v1.DetachSubscriptionRequest"
                          {:gcp.pubsub.v1/DetachSubscriptionRequest schema})