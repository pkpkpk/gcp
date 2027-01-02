;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.pubsub.v1.UpdateSubscriptionRequest
  {:doc
     "Request for the UpdateSubscription method.\n\nProtobuf type `google.pubsub.v1.UpdateSubscriptionRequest`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.pubsub.v1.UpdateSubscriptionRequest"
   :gcp.dev/certification
     {:base-seed 1798842879044
      :manifest "335c97eb-c593-5906-b928-c6d4add7b16d"
      :passed-stages
        {:smoke 1798842879044 :standard 1798842879045 :stress 1798842879046}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:34:39.206614253Z"}}
  (:refer-clojure :only [cond-> declare defn get let some? when])
  (:require [gcp.foreign.com.google.protobuf :as protobuf]
            [gcp.global :as global]
            [gcp.pubsub.v1.Subscription :as Subscription])
  (:import [com.google.protobuf FieldMask]
           [com.google.pubsub.v1 UpdateSubscriptionRequest
            UpdateSubscriptionRequest$Builder]))

(declare from-edn to-edn)

(defn ^UpdateSubscriptionRequest from-edn
  [arg]
  (global/strict! :gcp.pubsub.v1/UpdateSubscriptionRequest arg :from-edn)
  (let [builder (UpdateSubscriptionRequest/newBuilder)]
    (when (some? (get arg :subscription))
      (.setSubscription builder
                        (Subscription/from-edn (get arg :subscription))))
    (when (some? (get arg :updateMask))
      (.setUpdateMask builder
                      (protobuf/FieldMask-from-edn (get arg :updateMask))))
    (.build builder)))

(defn to-edn
  [^UpdateSubscriptionRequest arg]
  (when arg
    (let [res (cond->
                {:subscription (Subscription/to-edn (.getSubscription arg)),
                 :updateMask (protobuf/FieldMask-to-edn (.getUpdateMask arg))})]
      (global/strict! :gcp.pubsub.v1/UpdateSubscriptionRequest res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Request for the UpdateSubscription method.\n\nProtobuf type `google.pubsub.v1.UpdateSubscriptionRequest`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.pubsub.v1/UpdateSubscriptionRequest}
   [:subscription
    {:doc
       "Required. The updated subscription object.\n\n`.google.pubsub.v1.Subscription subscription = 1 [(.google.api.field_behavior) = REQUIRED];`"}
    :gcp.pubsub.v1/Subscription]
   [:updateMask
    {:doc
       "Required. Indicates which fields in the provided subscription to update.\nMust be specified and non-empty.\n\n`.google.protobuf.FieldMask update_mask = 2 [(.google.api.field_behavior) = REQUIRED];`"}
    :gcp.foreign.com.google.protobuf/FieldMask]])

(global/include-registry! "gcp.pubsub.v1.UpdateSubscriptionRequest"
                          {:gcp.pubsub.v1/UpdateSubscriptionRequest schema})