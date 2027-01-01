;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.pubsub.v1.ModifyAckDeadlineRequest
  {:doc
     "<pre>\nRequest for the ModifyAckDeadline method.\n</pre>\n\nProtobuf type {@code google.pubsub.v1.ModifyAckDeadlineRequest}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.pubsub.v1.ModifyAckDeadlineRequest"
   :gcp.dev/certification
     {:base-seed 1798637204132
      :manifest "335c97eb-c593-5906-b928-c6d4add7b16d"
      :passed-stages
        {:smoke 1798637204132 :standard 1798637204133 :stress 1798637204134}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:26:44.147391218Z"}}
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
      "<pre>\nRequest for the ModifyAckDeadline method.\n</pre>\n\nProtobuf type {@code google.pubsub.v1.ModifyAckDeadlineRequest}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.pubsub.v1/ModifyAckDeadlineRequest}
   [:ackDeadlineSeconds
    {:getter-doc
       "<pre>\nRequired. The new ack deadline with respect to the time this request was\nsent to the Pub/Sub system. For example, if the value is 10, the new ack\ndeadline will expire 10 seconds after the `ModifyAckDeadline` call was\nmade. Specifying zero might immediately make the message available for\ndelivery to another subscriber client. This typically results in an\nincrease in the rate of message redeliveries (that is, duplicates).\nThe minimum deadline you can specify is 0 seconds.\nThe maximum deadline you can specify in a single request is 600 seconds\n(10 minutes).\n</pre>\n\n<code>int32 ack_deadline_seconds = 3 [(.google.api.field_behavior) = REQUIRED];</code>\n\n@return The ackDeadlineSeconds.",
     :setter-doc
       "<pre>\nRequired. The new ack deadline with respect to the time this request was\nsent to the Pub/Sub system. For example, if the value is 10, the new ack\ndeadline will expire 10 seconds after the `ModifyAckDeadline` call was\nmade. Specifying zero might immediately make the message available for\ndelivery to another subscriber client. This typically results in an\nincrease in the rate of message redeliveries (that is, duplicates).\nThe minimum deadline you can specify is 0 seconds.\nThe maximum deadline you can specify in a single request is 600 seconds\n(10 minutes).\n</pre>\n\n<code>int32 ack_deadline_seconds = 3 [(.google.api.field_behavior) = REQUIRED];</code>\n\n@param value The ackDeadlineSeconds to set.\n@return This builder for chaining."}
    :i32]
   [:ackIds
    {:getter-doc
       "<pre>\nRequired. List of acknowledgment IDs.\n</pre>\n\n<code>repeated string ack_ids = 4 [(.google.api.field_behavior) = REQUIRED];</code>\n\n@return A list containing the ackIds.",
     :setter-doc
       "<pre>\nRequired. List of acknowledgment IDs.\n</pre>\n\n<code>repeated string ack_ids = 4 [(.google.api.field_behavior) = REQUIRED];</code>\n\n@param values The ackIds to add.\n@return This builder for chaining."}
    :gcp.foreign.com.google.protobuf/ProtocolStringList]
   [:subscription
    {:getter-doc
       "<pre>\nRequired. The name of the subscription.\nFormat is `projects/{project}/subscriptions/{sub}`.\n</pre>\n\n<code>\nstring subscription = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }\n</code>\n\n@return The subscription.",
     :setter-doc
       "<pre>\nRequired. The name of the subscription.\nFormat is `projects/{project}/subscriptions/{sub}`.\n</pre>\n\n<code>\nstring subscription = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }\n</code>\n\n@param value The subscription to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.pubsub.v1.ModifyAckDeadlineRequest"
                          {:gcp.pubsub.v1/ModifyAckDeadlineRequest schema})