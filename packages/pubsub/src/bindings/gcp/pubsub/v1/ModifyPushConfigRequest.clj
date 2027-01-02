;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.pubsub.v1.ModifyPushConfigRequest
  {:doc
     "Request for the ModifyPushConfig method.\n\nProtobuf type `google.pubsub.v1.ModifyPushConfigRequest`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.pubsub.v1.ModifyPushConfigRequest"
   :gcp.dev/certification
     {:base-seed 1798842877125
      :manifest "335c97eb-c593-5906-b928-c6d4add7b16d"
      :passed-stages
        {:smoke 1798842877125 :standard 1798842877126 :stress 1798842877127}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:34:37.171649442Z"}}
  (:refer-clojure :only [cond-> declare defn get let some? when])
  (:require [gcp.global :as global]
            [gcp.pubsub.v1.PushConfig :as PushConfig])
  (:import [com.google.pubsub.v1 ModifyPushConfigRequest
            ModifyPushConfigRequest$Builder]))

(declare from-edn to-edn)

(defn ^ModifyPushConfigRequest from-edn
  [arg]
  (global/strict! :gcp.pubsub.v1/ModifyPushConfigRequest arg :from-edn)
  (let [builder (ModifyPushConfigRequest/newBuilder)]
    (when (some? (get arg :pushConfig))
      (.setPushConfig builder (PushConfig/from-edn (get arg :pushConfig))))
    (when (some? (get arg :subscription))
      (.setSubscription builder (get arg :subscription)))
    (.build builder)))

(defn to-edn
  [^ModifyPushConfigRequest arg]
  (when arg
    (let [res (cond-> {:pushConfig (PushConfig/to-edn (.getPushConfig arg)),
                       :subscription (.getSubscription arg)})]
      (global/strict! :gcp.pubsub.v1/ModifyPushConfigRequest res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Request for the ModifyPushConfig method.\n\nProtobuf type `google.pubsub.v1.ModifyPushConfigRequest`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.pubsub.v1/ModifyPushConfigRequest}
   [:pushConfig
    {:doc
       "Required. The push configuration for future deliveries.\n\nAn empty `pushConfig` indicates that the Pub/Sub system should\nstop pushing messages from the given subscription and allow\nmessages to be pulled and acknowledged - effectively pausing\nthe subscription if `Pull` or `StreamingPull` is not called.\n\n`.google.pubsub.v1.PushConfig push_config = 2 [(.google.api.field_behavior) = REQUIRED];`"}
    :gcp.pubsub.v1/PushConfig]
   [:subscription
    {:doc
       "Required. The name of the subscription.\nFormat is `projects/{project}/subscriptions/{sub}`.\n\n`string subscription = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }`"}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.pubsub.v1.ModifyPushConfigRequest"
                          {:gcp.pubsub.v1/ModifyPushConfigRequest schema})