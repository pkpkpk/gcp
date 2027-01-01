;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.pubsub.v1.ReceivedMessage
  {:doc
     "<pre>\nA message and its corresponding acknowledgment ID.\n</pre>\n\nProtobuf type {@code google.pubsub.v1.ReceivedMessage}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.pubsub.v1.ReceivedMessage"
   :gcp.dev/certification
     {:base-seed 1798637202855
      :manifest "335c97eb-c593-5906-b928-c6d4add7b16d"
      :passed-stages
        {:smoke 1798637202855 :standard 1798637202856 :stress 1798637202857}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:26:42.879646059Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get int let not= some->> some?
                   when])
  (:require [gcp.global :as global]
            [gcp.pubsub.v1.PubsubMessage :as PubsubMessage])
  (:import [com.google.pubsub.v1 ReceivedMessage ReceivedMessage$Builder]))

(declare from-edn to-edn)

(defn ^ReceivedMessage from-edn
  [arg]
  (global/strict! :gcp.pubsub.v1/ReceivedMessage arg :from-edn)
  (let [builder (ReceivedMessage/newBuilder)]
    (when (some? (get arg :ackId)) (.setAckId builder (get arg :ackId)))
    (when (some? (get arg :deliveryAttempt))
      (.setDeliveryAttempt builder (int (get arg :deliveryAttempt))))
    (when (some? (get arg :message))
      (.setMessage builder (PubsubMessage/from-edn (get arg :message))))
    (.build builder)))

(defn to-edn
  [^ReceivedMessage arg]
  (when arg
    (let [res (cond-> {}
                (some->> (.getAckId arg)
                         (not= ""))
                  (assoc :ackId (.getAckId arg))
                (.getDeliveryAttempt arg) (assoc :deliveryAttempt
                                            (.getDeliveryAttempt arg))
                (.hasMessage arg) (assoc :message
                                    (PubsubMessage/to-edn (.getMessage arg))))]
      (global/strict! :gcp.pubsub.v1/ReceivedMessage res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nA message and its corresponding acknowledgment ID.\n</pre>\n\nProtobuf type {@code google.pubsub.v1.ReceivedMessage}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.pubsub.v1/ReceivedMessage}
   [:ackId
    {:optional true,
     :getter-doc
       "<pre>\nOptional. This ID can be used to acknowledge the received message.\n</pre>\n\n<code>string ack_id = 1 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@return The ackId.",
     :setter-doc
       "<pre>\nOptional. This ID can be used to acknowledge the received message.\n</pre>\n\n<code>string ack_id = 1 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@param value The ackId to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]
   [:deliveryAttempt
    {:optional true,
     :getter-doc
       "<pre>\nOptional. The approximate number of times that Pub/Sub has attempted to\ndeliver the associated message to a subscriber.\n\nMore precisely, this is 1 + (number of NACKs) +\n(number of ack_deadline exceeds) for this message.\n\nA NACK is any call to ModifyAckDeadline with a 0 deadline. An ack_deadline\nexceeds event is whenever a message is not acknowledged within\nack_deadline. Note that ack_deadline is initially\nSubscription.ackDeadlineSeconds, but may get extended automatically by\nthe client library.\n\nUpon the first delivery of a given message, `delivery_attempt` will have a\nvalue of 1. The value is calculated at best effort and is approximate.\n\nIf a DeadLetterPolicy is not set on the subscription, this will be 0.\n</pre>\n\n<code>int32 delivery_attempt = 3 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@return The deliveryAttempt.",
     :setter-doc
       "<pre>\nOptional. The approximate number of times that Pub/Sub has attempted to\ndeliver the associated message to a subscriber.\n\nMore precisely, this is 1 + (number of NACKs) +\n(number of ack_deadline exceeds) for this message.\n\nA NACK is any call to ModifyAckDeadline with a 0 deadline. An ack_deadline\nexceeds event is whenever a message is not acknowledged within\nack_deadline. Note that ack_deadline is initially\nSubscription.ackDeadlineSeconds, but may get extended automatically by\nthe client library.\n\nUpon the first delivery of a given message, `delivery_attempt` will have a\nvalue of 1. The value is calculated at best effort and is approximate.\n\nIf a DeadLetterPolicy is not set on the subscription, this will be 0.\n</pre>\n\n<code>int32 delivery_attempt = 3 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@param value The deliveryAttempt to set.\n@return This builder for chaining."}
    :i32]
   [:message
    {:optional true,
     :getter-doc
       "<pre>\nOptional. The message.\n</pre>\n\n<code>.google.pubsub.v1.PubsubMessage message = 2 [(.google.api.field_behavior) = OPTIONAL];\n</code>\n\n@return The message.",
     :setter-doc
       "<pre>\nOptional. The message.\n</pre>\n\n<code>.google.pubsub.v1.PubsubMessage message = 2 [(.google.api.field_behavior) = OPTIONAL];\n</code>"}
    :gcp.pubsub.v1/PubsubMessage]])

(global/include-registry! "gcp.pubsub.v1.ReceivedMessage"
                          {:gcp.pubsub.v1/ReceivedMessage schema})