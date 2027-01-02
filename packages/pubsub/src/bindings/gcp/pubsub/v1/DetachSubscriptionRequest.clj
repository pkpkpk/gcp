;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.pubsub.v1.DetachSubscriptionRequest
  {:doc
     "Request for the DetachSubscription method.\n\nProtobuf type `google.pubsub.v1.DetachSubscriptionRequest`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.pubsub.v1.DetachSubscriptionRequest"
   :gcp.dev/certification
     {:base-seed 1798842878260
      :manifest "335c97eb-c593-5906-b928-c6d4add7b16d"
      :passed-stages
        {:smoke 1798842878260 :standard 1798842878261 :stress 1798842878262}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:34:38.263374925Z"}}
  (:refer-clojure :only [cond-> declare defn get let some? when])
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
  (when arg
    (let [res (cond-> {:subscription (.getSubscription arg)})]
      (global/strict! :gcp.pubsub.v1/DetachSubscriptionRequest res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Request for the DetachSubscription method.\n\nProtobuf type `google.pubsub.v1.DetachSubscriptionRequest`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.pubsub.v1/DetachSubscriptionRequest}
   [:subscription
    {:doc
       "Required. The subscription to detach.\nFormat is `projects/{project}/subscriptions/{subscription}`.\n\n`string subscription = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }`"}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.pubsub.v1.DetachSubscriptionRequest"
                          {:gcp.pubsub.v1/DetachSubscriptionRequest schema})