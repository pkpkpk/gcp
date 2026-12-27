;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.pubsub.v1.UpdateSubscriptionRequest
  {:doc
     "<pre>\nRequest for the UpdateSubscription method.\n</pre>\n\nProtobuf type {@code google.pubsub.v1.UpdateSubscriptionRequest}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.pubsub.v1.UpdateSubscriptionRequest"
   :gcp.dev/certification
     {:base-seed 1798407761766
      :manifest "335c97eb-c593-5906-b928-c6d4add7b16d"
      :passed-stages
        {:smoke 1798407761766 :standard 1798407761767 :stress 1798407761768}
      :protocol-hash
        "d7f465afe14d283333d0b500bc76bec60270d776c51cc012968b75af9ed60136"
      :timestamp "2026-12-27T21:42:52.180549241Z"}}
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
  {:post [(global/strict! :gcp.pubsub.v1/UpdateSubscriptionRequest % :to-edn)]}
  (when arg
    (cond-> {:subscription (Subscription/to-edn (.getSubscription arg)),
             :updateMask (protobuf/FieldMask-to-edn (.getUpdateMask arg))})))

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
    :gcp.pubsub.v1/Subscription]
   [:updateMask
    {:getter-doc
       "<pre>\nRequired. Indicates which fields in the provided subscription to update.\nMust be specified and non-empty.\n</pre>\n\n<code>.google.protobuf.FieldMask update_mask = 2 [(.google.api.field_behavior) = REQUIRED];\n</code>\n\n@return The updateMask.",
     :setter-doc
       "<pre>\nRequired. Indicates which fields in the provided subscription to update.\nMust be specified and non-empty.\n</pre>\n\n<code>.google.protobuf.FieldMask update_mask = 2 [(.google.api.field_behavior) = REQUIRED];\n</code>"}
    :gcp.foreign.com.google.protobuf/FieldMask]])

(global/include-registry! "gcp.pubsub.v1.UpdateSubscriptionRequest"
                          {:gcp.pubsub.v1/UpdateSubscriptionRequest schema})