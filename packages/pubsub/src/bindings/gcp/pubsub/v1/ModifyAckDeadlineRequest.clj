;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.pubsub.v1.ModifyAckDeadlineRequest
  {:doc
     "Request for the ModifyAckDeadline method.\n\nProtobuf type `google.pubsub.v1.ModifyAckDeadlineRequest`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.pubsub.v1.ModifyAckDeadlineRequest"
   :gcp.dev/certification
     {:base-seed 1798842879713
      :manifest "335c97eb-c593-5906-b928-c6d4add7b16d"
      :passed-stages
        {:smoke 1798842879713 :standard 1798842879714 :stress 1798842879715}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:34:39.727821697Z"}}
  (:refer-clojure :only [cond-> declare defn get int let seq some? when])
  (:require [gcp.foreign.com.google.protobuf :as protobuf]
            [gcp.global :as global])
  (:import [com.google.protobuf ProtocolStringList]
           [com.google.pubsub.v1 ModifyAckDeadlineRequest
            ModifyAckDeadlineRequest$Builder]))

(declare from-edn to-edn)

(defn ^ModifyAckDeadlineRequest from-edn
  [arg]
  (global/strict! :gcp.pubsub.v1/ModifyAckDeadlineRequest arg :from-edn)
  (let [builder (ModifyAckDeadlineRequest/newBuilder)]
    (when (some? (get arg :ackDeadlineSeconds))
      (.setAckDeadlineSeconds builder (int (get arg :ackDeadlineSeconds))))
    (when (seq (get arg :ackIds))
      (.addAllAckIds builder (seq (get arg :ackIds))))
    (when (some? (get arg :subscription))
      (.setSubscription builder (get arg :subscription)))
    (.build builder)))

(defn to-edn
  [^ModifyAckDeadlineRequest arg]
  (when arg
    (let [res (cond-> {:ackDeadlineSeconds (.getAckDeadlineSeconds arg),
                       :ackIds (protobuf/ProtocolStringList-to-edn
                                 (.getAckIdsList arg)),
                       :subscription (.getSubscription arg)})]
      (global/strict! :gcp.pubsub.v1/ModifyAckDeadlineRequest res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Request for the ModifyAckDeadline method.\n\nProtobuf type `google.pubsub.v1.ModifyAckDeadlineRequest`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.pubsub.v1/ModifyAckDeadlineRequest}
   [:ackDeadlineSeconds
    {:doc
       "Required. The new ack deadline with respect to the time this request was\nsent to the Pub/Sub system. For example, if the value is 10, the new ack\ndeadline will expire 10 seconds after the `ModifyAckDeadline` call was\nmade. Specifying zero might immediately make the message available for\ndelivery to another subscriber client. This typically results in an\nincrease in the rate of message redeliveries (that is, duplicates).\nThe minimum deadline you can specify is 0 seconds.\nThe maximum deadline you can specify in a single request is 600 seconds\n(10 minutes).\n\n`int32 ack_deadline_seconds = 3 [(.google.api.field_behavior) = REQUIRED];`"}
    :i32]
   [:ackIds
    {:doc
       "Required. List of acknowledgment IDs.\n\n`repeated string ack_ids = 4 [(.google.api.field_behavior) = REQUIRED];`"}
    :gcp.foreign.com.google.protobuf/ProtocolStringList]
   [:subscription
    {:doc
       "Required. The name of the subscription.\nFormat is `projects/{project}/subscriptions/{sub}`.\n\n`string subscription = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }`"}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.pubsub.v1.ModifyAckDeadlineRequest"
                          {:gcp.pubsub.v1/ModifyAckDeadlineRequest schema})