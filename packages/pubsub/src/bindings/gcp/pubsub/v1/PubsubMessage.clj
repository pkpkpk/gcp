;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.pubsub.v1.PubsubMessage
  {:doc
     "A message that is published by publishers and consumed by subscribers. The\nmessage must contain either a non-empty data field or at least one attribute.\nNote that client libraries represent this object differently\ndepending on the language. See the corresponding [client library\ndocumentation](https://cloud.google.com/pubsub/docs/reference/libraries) for\nmore information. See [quotas and limits]\n(https://cloud.google.com/pubsub/quotas) for more information about message\nlimits.\n\nProtobuf type `google.pubsub.v1.PubsubMessage`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.pubsub.v1.PubsubMessage"
   :gcp.dev/certification
     {:base-seed 1798842876423
      :manifest "335c97eb-c593-5906-b928-c6d4add7b16d"
      :passed-stages
        {:smoke 1798842876423 :standard 1798842876424 :stress 1798842876425}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:34:36.445603147Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let not= seq simple-keyword?
                   some->> some? when])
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
      (.putAllAttributes builder (global/stringify-keys (get arg :attributes))))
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
  (when arg
    (let [res (cond-> {}
                (seq (.getAttributesMap arg)) (assoc :attributes
                                                (global/keywordize-keys
                                                  (.getAttributesMap arg)))
                (.getData arg) (assoc :data
                                 (protobuf/ByteString-to-edn (.getData arg)))
                (some->> (.getMessageId arg)
                         (not= ""))
                  (assoc :messageId (.getMessageId arg))
                (some->> (.getOrderingKey arg)
                         (not= ""))
                  (assoc :orderingKey (.getOrderingKey arg))
                (.hasPublishTime arg) (assoc :publishTime
                                        (protobuf/Timestamp-to-edn
                                          (.getPublishTime arg))))]
      (global/strict! :gcp.pubsub.v1/PubsubMessage res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "A message that is published by publishers and consumed by subscribers. The\nmessage must contain either a non-empty data field or at least one attribute.\nNote that client libraries represent this object differently\ndepending on the language. See the corresponding [client library\ndocumentation](https://cloud.google.com/pubsub/docs/reference/libraries) for\nmore information. See [quotas and limits]\n(https://cloud.google.com/pubsub/quotas) for more information about message\nlimits.\n\nProtobuf type `google.pubsub.v1.PubsubMessage`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.pubsub.v1/PubsubMessage}
   [:attributes
    {:optional true,
     :doc
       "Optional. Attributes for this message. If this field is empty, the message\nmust contain non-empty data. This can be used to filter messages on the\nsubscription.\n\n`map<string, string> attributes = 2 [(.google.api.field_behavior) = OPTIONAL];`"}
    [:map-of [:or simple-keyword? [:string {:min 1}]]
     [:string {:min 1, :gen/max 1}]]]
   [:data
    {:optional true,
     :doc
       "Optional. The message data field. If this field is empty, the message must\ncontain at least one attribute.\n\n`bytes data = 1 [(.google.api.field_behavior) = OPTIONAL];`"}
    :gcp.foreign.com.google.protobuf/ByteString]
   [:messageId
    {:optional true,
     :doc
       "ID of this message, assigned by the server when the message is published.\nGuaranteed to be unique within the topic. This value may be read by a\nsubscriber that receives a `PubsubMessage` via a `Pull` call or a push\ndelivery. It must not be populated by the publisher in a `Publish` call.\n\n`string message_id = 3;`"}
    [:string {:min 1, :gen/max 1}]]
   [:orderingKey
    {:optional true,
     :doc
       "Optional. If non-empty, identifies related messages for which publish order\nshould be respected. If a `Subscription` has `enable_message_ordering` set\nto `true`, messages published with the same non-empty `ordering_key` value\nwill be delivered to subscribers in the order in which they are received by\nthe Pub/Sub system. All `PubsubMessage`s published in a given\n`PublishRequest` must specify the same `ordering_key` value. For more\ninformation, see [ordering\nmessages](https://cloud.google.com/pubsub/docs/ordering).\n\n`string ordering_key = 5 [(.google.api.field_behavior) = OPTIONAL];`"}
    [:string {:min 1, :gen/max 1}]]
   [:publishTime
    {:optional true,
     :doc
       "The time at which the message was published, populated by the server when\nit receives the `Publish` call. It must not be populated by the\npublisher in a `Publish` call.\n\n`.google.protobuf.Timestamp publish_time = 4;`"}
    :gcp.foreign.com.google.protobuf/Timestamp]])

(global/include-registry! "gcp.pubsub.v1.PubsubMessage"
                          {:gcp.pubsub.v1/PubsubMessage schema})