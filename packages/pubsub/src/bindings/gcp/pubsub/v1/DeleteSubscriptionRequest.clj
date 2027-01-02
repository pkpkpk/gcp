;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.pubsub.v1.DeleteSubscriptionRequest
  {:doc
     "Request for the DeleteSubscription method.\n\nProtobuf type `google.pubsub.v1.DeleteSubscriptionRequest`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.pubsub.v1.DeleteSubscriptionRequest"
   :gcp.dev/certification
     {:base-seed 1798842879855
      :manifest "335c97eb-c593-5906-b928-c6d4add7b16d"
      :passed-stages
        {:smoke 1798842879855 :standard 1798842879856 :stress 1798842879857}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:34:39.858279582Z"}}
  (:refer-clojure :only [cond-> declare defn get let some? when])
  (:require [gcp.global :as global])
  (:import [com.google.pubsub.v1 DeleteSubscriptionRequest
            DeleteSubscriptionRequest$Builder]))

(declare from-edn to-edn)

(defn ^DeleteSubscriptionRequest from-edn
  [arg]
  (global/strict! :gcp.pubsub.v1/DeleteSubscriptionRequest arg :from-edn)
  (let [builder (DeleteSubscriptionRequest/newBuilder)]
    (when (some? (get arg :subscription))
      (.setSubscription builder (get arg :subscription)))
    (.build builder)))

(defn to-edn
  [^DeleteSubscriptionRequest arg]
  (when arg
    (let [res (cond-> {:subscription (.getSubscription arg)})]
      (global/strict! :gcp.pubsub.v1/DeleteSubscriptionRequest res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Request for the DeleteSubscription method.\n\nProtobuf type `google.pubsub.v1.DeleteSubscriptionRequest`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.pubsub.v1/DeleteSubscriptionRequest}
   [:subscription
    {:doc
       "Required. The subscription to delete.\nFormat is `projects/{project}/subscriptions/{sub}`.\n\n`string subscription = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }`"}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.pubsub.v1.DeleteSubscriptionRequest"
                          {:gcp.pubsub.v1/DeleteSubscriptionRequest schema})