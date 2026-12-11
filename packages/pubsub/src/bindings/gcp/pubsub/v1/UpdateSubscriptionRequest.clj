;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.pubsub.v1.UpdateSubscriptionRequest
  {:doc
     "<pre>\nRequest for the UpdateSubscription method.\n</pre>\n\nProtobuf type {@code google.pubsub.v1.UpdateSubscriptionRequest}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.pubsub.v1.UpdateSubscriptionRequest"
   :gcp.dev/certification
     {:base-seed 1797003950007
      :manifest "086e6190-7195-5c7c-9be9-edb37e240f17"
      :passed-stages
        {:smoke 1797003950007 :standard 1797003950008 :stress 1797003950009}
      :protocol-hash
        "c34adfccf0ff859bfde15de5a914b89adc9f93c0b0f9c8c6cd3b8022fa8810b4"
      :timestamp "2026-12-11T15:45:51.248904724Z"}}
  (:require [gcp.global :as global]
            [gcp.pubsub.v1.Subscription :as Subscription])
  (:import [com.google.pubsub.v1 UpdateSubscriptionRequest
            UpdateSubscriptionRequest$Builder]))

(declare from-edn to-edn)

(defn ^UpdateSubscriptionRequest from-edn
  [arg]
  (global/strict! :gcp.pubsub.v1/UpdateSubscriptionRequest arg :from-edn)
  (let [builder (UpdateSubscriptionRequest/newBuilder)]
    (when (some? (get arg :subscription))
      (.setSubscription builder
                        (Subscription/from-edn (get arg :subscription))))
    (.build builder)))

(defn to-edn
  [^UpdateSubscriptionRequest arg]
  {:post [(global/strict! :gcp.pubsub.v1/UpdateSubscriptionRequest % :to-edn)]}
  (when arg
    (cond-> {:subscription (Subscription/to-edn (.getSubscription arg))})))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nRequest for the UpdateSubscription method.\n</pre>\n\nProtobuf type {@code google.pubsub.v1.UpdateSubscriptionRequest}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.pubsub.v1/UpdateSubscriptionRequest}
   [:subscription
    {:getter-doc
       "<pre>\nRequired. The updated subscription object.\n</pre>\n\n<code>\n.google.pubsub.v1.Subscription subscription = 1 [(.google.api.field_behavior) = REQUIRED];\n</code>\n\n@return The subscription.",
     :setter-doc
       "<pre>\nRequired. The updated subscription object.\n</pre>\n\n<code>\n.google.pubsub.v1.Subscription subscription = 1 [(.google.api.field_behavior) = REQUIRED];\n</code>"}
    :gcp.pubsub.v1/Subscription]])

(global/include-registry! "gcp.pubsub.v1.UpdateSubscriptionRequest"
                          {:gcp.pubsub.v1/UpdateSubscriptionRequest schema})