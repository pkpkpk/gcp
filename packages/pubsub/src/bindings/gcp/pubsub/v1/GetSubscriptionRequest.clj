;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.pubsub.v1.GetSubscriptionRequest
  {:doc
     "<pre>\nRequest for the GetSubscription method.\n</pre>\n\nProtobuf type {@code google.pubsub.v1.GetSubscriptionRequest}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.pubsub.v1.GetSubscriptionRequest"
   :gcp.dev/certification
     {:base-seed 1798637201967
      :manifest "335c97eb-c593-5906-b928-c6d4add7b16d"
      :passed-stages
        {:smoke 1798637201967 :standard 1798637201968 :stress 1798637201969}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:26:41.970345859Z"}}
  (:refer-clojure :only [cond-> declare defn get let some? when])
  (:require [gcp.global :as global])
  (:import [com.google.pubsub.v1 GetSubscriptionRequest
            GetSubscriptionRequest$Builder]))

(declare from-edn to-edn)

(defn ^GetSubscriptionRequest from-edn
  [arg]
  (global/strict! :gcp.pubsub.v1/GetSubscriptionRequest arg :from-edn)
  (let [builder (GetSubscriptionRequest/newBuilder)]
    (when (some? (get arg :subscription))
      (.setSubscription builder (get arg :subscription)))
    (.build builder)))

(defn to-edn
  [^GetSubscriptionRequest arg]
  (when arg
    (let [res (cond-> {:subscription (.getSubscription arg)})]
      (global/strict! :gcp.pubsub.v1/GetSubscriptionRequest res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nRequest for the GetSubscription method.\n</pre>\n\nProtobuf type {@code google.pubsub.v1.GetSubscriptionRequest}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.pubsub.v1/GetSubscriptionRequest}
   [:subscription
    {:getter-doc
       "<pre>\nRequired. The name of the subscription to get.\nFormat is `projects/{project}/subscriptions/{sub}`.\n</pre>\n\n<code>\nstring subscription = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }\n</code>\n\n@return The subscription.",
     :setter-doc
       "<pre>\nRequired. The name of the subscription to get.\nFormat is `projects/{project}/subscriptions/{sub}`.\n</pre>\n\n<code>\nstring subscription = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }\n</code>\n\n@param value The subscription to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.pubsub.v1.GetSubscriptionRequest"
                          {:gcp.pubsub.v1/GetSubscriptionRequest schema})