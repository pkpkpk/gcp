;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.pubsub.v1.PubsubMessage
  {:doc
     "<pre>\nA message that is published by publishers and consumed by subscribers. The\nmessage must contain either a non-empty data field or at least one attribute.\nNote that client libraries represent this object differently\ndepending on the language. See the corresponding [client library\ndocumentation](https://cloud.google.com/pubsub/docs/reference/libraries) for\nmore information. See [quotas and limits]\n(https://cloud.google.com/pubsub/quotas) for more information about message\nlimits.\n</pre>\n\nProtobuf type {@code google.pubsub.v1.PubsubMessage}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.pubsub.v1.PubsubMessage"
   :gcp.dev/certification
     {:base-seed 1797003887988
      :manifest "086e6190-7195-5c7c-9be9-edb37e240f17"
      :passed-stages
        {:smoke 1797003887988 :standard 1797003887989 :stress 1797003887990}
      :protocol-hash
        "c34adfccf0ff859bfde15de5a914b89adc9f93c0b0f9c8c6cd3b8022fa8810b4"
      :timestamp "2026-12-11T15:44:49.181157566Z"}}
  (:require [gcp.foreign.com.google.protobuf :as protobuf]
            [gcp.global :as global])
  (:import [com.google.protobuf ByteString Timestamp]
           [com.google.pubsub.v1 PubsubMessage PubsubMessage$Builder]))

(declare from-edn to-edn)

(defn ^PubsubMessage from-edn
  [arg]
  (global/strict! :gcp.pubsub.v1/PubsubMessage arg :from-edn)
  (let [builder (PubsubMessage/newBuilder)]
    (when (seq (get arg :attributes))
      (.putAllAttributes
        builder
        (into {} (map (fn [[k v]] [(name k) v])) (get arg :attributes))))
    (when (some? (get arg :data))
      (.setData builder (protobuf/ByteString-from-edn (get arg :data))))
    (when (some? (get arg :messageId))
      (.setMessageId builder (get arg :messageId)))
    (when (some? (get arg :orderingKey))
      (.setOrderingKey builder (get arg :orderingKey)))
    (when (some? (get arg :publishTime))
      (.setPublishTime builder
                       (protobuf/Timestamp-from-edn (get arg :publishTime))))
    (.build builder)))

(defn to-edn
  [^PubsubMessage arg]
  {:post [(global/strict! :gcp.pubsub.v1/PubsubMessage % :to-edn)]}
  (when arg
    (cond-> {}
      (seq (.getAttributesMap arg))
        (assoc :attributes
          (into {} (map (fn [[k v]] [(keyword k) v])) (.getAttributesMap arg)))
      (.getData arg) (assoc :data (protobuf/ByteString-to-edn (.getData arg)))
      (some->> (.getMessageId arg)
               (not= ""))
        (assoc :messageId (.getMessageId arg))
      (some->> (.getOrderingKey arg)
               (not= ""))
        (assoc :orderingKey (.getOrderingKey arg))
      (.hasPublishTime arg) (assoc :publishTime
                              (protobuf/Timestamp-to-edn (.getPublishTime
                                                           arg))))))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nA message that is published by publishers and consumed by subscribers. The\nmessage must contain either a non-empty data field or at least one attribute.\nNote that client libraries represent this object differently\ndepending on the language. See the corresponding [client library\ndocumentation](https://cloud.google.com/pubsub/docs/reference/libraries) for\nmore information. See [quotas and limits]\n(https://cloud.google.com/pubsub/quotas) for more information about message\nlimits.\n</pre>\n\nProtobuf type {@code google.pubsub.v1.PubsubMessage}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.pubsub.v1/PubsubMessage}
   [:attributes
    {:optional true,
     :getter-doc
       "<pre>\nOptional. Attributes for this message. If this field is empty, the message\nmust contain non-empty data. This can be used to filter messages on the\nsubscription.\n</pre>\n\n<code>map&lt;string, string&gt; attributes = 2 [(.google.api.field_behavior) = OPTIONAL];\n</code>",
     :setter-doc
       "<pre>\nOptional. Attributes for this message. If this field is empty, the message\nmust contain non-empty data. This can be used to filter messages on the\nsubscription.\n</pre>\n\n<code>map&lt;string, string&gt; attributes = 2 [(.google.api.field_behavior) = OPTIONAL];\n</code>"}
    [:map-of [:or simple-keyword? [:string {:min 1}]]
     [:string {:min 1, :gen/max 1}]]]
   [:data
    {:optional true,
     :getter-doc
       "<pre>\nOptional. The message data field. If this field is empty, the message must\ncontain at least one attribute.\n</pre>\n\n<code>bytes data = 1 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@return The data.",
     :setter-doc
       "<pre>\nOptional. The message data field. If this field is empty, the message must\ncontain at least one attribute.\n</pre>\n\n<code>bytes data = 1 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@param value The data to set.\n@return This builder for chaining."}
    :gcp.foreign.com.google.protobuf/ByteString]
   [:messageId
    {:optional true,
     :getter-doc
       "<pre>\nID of this message, assigned by the server when the message is published.\nGuaranteed to be unique within the topic. This value may be read by a\nsubscriber that receives a `PubsubMessage` via a `Pull` call or a push\ndelivery. It must not be populated by the publisher in a `Publish` call.\n</pre>\n\n<code>string message_id = 3;</code>\n\n@return The messageId.",
     :setter-doc
       "<pre>\nID of this message, assigned by the server when the message is published.\nGuaranteed to be unique within the topic. This value may be read by a\nsubscriber that receives a `PubsubMessage` via a `Pull` call or a push\ndelivery. It must not be populated by the publisher in a `Publish` call.\n</pre>\n\n<code>string message_id = 3;</code>\n\n@param value The messageId to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]
   [:orderingKey
    {:optional true,
     :getter-doc
       "<pre>\nOptional. If non-empty, identifies related messages for which publish order\nshould be respected. If a `Subscription` has `enable_message_ordering` set\nto `true`, messages published with the same non-empty `ordering_key` value\nwill be delivered to subscribers in the order in which they are received by\nthe Pub/Sub system. All `PubsubMessage`s published in a given\n`PublishRequest` must specify the same `ordering_key` value. For more\ninformation, see [ordering\nmessages](https://cloud.google.com/pubsub/docs/ordering).\n</pre>\n\n<code>string ordering_key = 5 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@return The orderingKey.",
     :setter-doc
       "<pre>\nOptional. If non-empty, identifies related messages for which publish order\nshould be respected. If a `Subscription` has `enable_message_ordering` set\nto `true`, messages published with the same non-empty `ordering_key` value\nwill be delivered to subscribers in the order in which they are received by\nthe Pub/Sub system. All `PubsubMessage`s published in a given\n`PublishRequest` must specify the same `ordering_key` value. For more\ninformation, see [ordering\nmessages](https://cloud.google.com/pubsub/docs/ordering).\n</pre>\n\n<code>string ordering_key = 5 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@param value The orderingKey to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]
   [:publishTime
    {:optional true,
     :getter-doc
       "<pre>\nThe time at which the message was published, populated by the server when\nit receives the `Publish` call. It must not be populated by the\npublisher in a `Publish` call.\n</pre>\n\n<code>.google.protobuf.Timestamp publish_time = 4;</code>\n\n@return The publishTime.",
     :setter-doc
       "<pre>\nThe time at which the message was published, populated by the server when\nit receives the `Publish` call. It must not be populated by the\npublisher in a `Publish` call.\n</pre>\n\n<code>.google.protobuf.Timestamp publish_time = 4;</code>"}
    :gcp.foreign.com.google.protobuf/Timestamp]])

(global/include-registry! "gcp.pubsub.v1.PubsubMessage"
                          {:gcp.pubsub.v1/PubsubMessage schema})