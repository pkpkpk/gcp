;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.pubsub.v1.ReceivedMessage
  {:doc
     "<pre>\nA message and its corresponding acknowledgment ID.\n</pre>\n\nProtobuf type {@code google.pubsub.v1.ReceivedMessage}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.pubsub.v1.ReceivedMessage"
   :gcp.dev/certification
     {:base-seed 1797003931272
      :manifest "086e6190-7195-5c7c-9be9-edb37e240f17"
      :passed-stages
        {:smoke 1797003931272 :standard 1797003931273 :stress 1797003931274}
      :protocol-hash
        "c34adfccf0ff859bfde15de5a914b89adc9f93c0b0f9c8c6cd3b8022fa8810b4"
      :timestamp "2026-12-11T15:45:32.328847723Z"}}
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
  {:post [(global/strict! :gcp.pubsub.v1/ReceivedMessage % :to-edn)]}
  (when arg
    (cond-> {}
      (some->> (.getAckId arg)
               (not= ""))
        (assoc :ackId (.getAckId arg))
      (.getDeliveryAttempt arg) (assoc :deliveryAttempt
                                  (.getDeliveryAttempt arg))
      (.hasMessage arg) (assoc :message
                          (PubsubMessage/to-edn (.getMessage arg))))))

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