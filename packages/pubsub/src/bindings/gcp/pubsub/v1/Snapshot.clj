;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.pubsub.v1.Snapshot
  {:doc
     "<pre>\nA snapshot resource. Snapshots are used in\n[Seek](https://cloud.google.com/pubsub/docs/replay-overview)\noperations, which allow you to manage message acknowledgments in bulk. That\nis, you can set the acknowledgment state of messages in an existing\nsubscription to the state captured by a snapshot.\n</pre>\n\nProtobuf type {@code google.pubsub.v1.Snapshot}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.pubsub.v1.Snapshot"
   :gcp.dev/certification
     {:base-seed 1798637203906
      :manifest "335c97eb-c593-5906-b928-c6d4add7b16d"
      :passed-stages
        {:smoke 1798637203906 :standard 1798637203907 :stress 1798637203908}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:26:43.915076389Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let not= seq simple-keyword?
                   some->> some? when])
  (:require [gcp.foreign.com.google.protobuf :as protobuf]
            [gcp.global :as global])
  (:import [com.google.protobuf Timestamp]
           [com.google.pubsub.v1 Snapshot Snapshot$Builder]))

(declare from-edn to-edn)

(defn ^Snapshot from-edn
  [arg]
  (global/strict! :gcp.pubsub.v1/Snapshot arg :from-edn)
  (let [builder (Snapshot/newBuilder)]
    (when (some? (get arg :expireTime))
      (.setExpireTime builder
                      (protobuf/Timestamp-from-edn (get arg :expireTime))))
    (when (seq (get arg :labels))
      (.putAllLabels builder (global/stringify-keys (get arg :labels))))
    (when (some? (get arg :name)) (.setName builder (get arg :name)))
    (when (some? (get arg :topic)) (.setTopic builder (get arg :topic)))
    (.build builder)))

(defn to-edn
  [^Snapshot arg]
  (when arg
    (let [res (cond-> {}
                (.hasExpireTime arg) (assoc :expireTime
                                       (protobuf/Timestamp-to-edn
                                         (.getExpireTime arg)))
                (seq (.getLabelsMap arg))
                  (assoc :labels (global/keywordize-keys (.getLabelsMap arg)))
                (some->> (.getName arg)
                         (not= ""))
                  (assoc :name (.getName arg))
                (some->> (.getTopic arg)
                         (not= ""))
                  (assoc :topic (.getTopic arg)))]
      (global/strict! :gcp.pubsub.v1/Snapshot res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nA snapshot resource. Snapshots are used in\n[Seek](https://cloud.google.com/pubsub/docs/replay-overview)\noperations, which allow you to manage message acknowledgments in bulk. That\nis, you can set the acknowledgment state of messages in an existing\nsubscription to the state captured by a snapshot.\n</pre>\n\nProtobuf type {@code google.pubsub.v1.Snapshot}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.pubsub.v1/Snapshot}
   [:expireTime
    {:optional true,
     :getter-doc
       "<pre>\nOptional. The snapshot is guaranteed to exist up until this time.\nA newly-created snapshot expires no later than 7 days from the time of its\ncreation. Its exact lifetime is determined at creation by the existing\nbacklog in the source subscription. Specifically, the lifetime of the\nsnapshot is `7 days - (age of oldest unacked message in the subscription)`.\nFor example, consider a subscription whose oldest unacked message is 3 days\nold. If a snapshot is created from this subscription, the snapshot -- which\nwill always capture this 3-day-old backlog as long as the snapshot\nexists -- will expire in 4 days. The service will refuse to create a\nsnapshot that would expire in less than 1 hour after creation.\n</pre>\n\n<code>.google.protobuf.Timestamp expire_time = 3 [(.google.api.field_behavior) = OPTIONAL];\n</code>\n\n@return The expireTime.",
     :setter-doc
       "<pre>\nOptional. The snapshot is guaranteed to exist up until this time.\nA newly-created snapshot expires no later than 7 days from the time of its\ncreation. Its exact lifetime is determined at creation by the existing\nbacklog in the source subscription. Specifically, the lifetime of the\nsnapshot is `7 days - (age of oldest unacked message in the subscription)`.\nFor example, consider a subscription whose oldest unacked message is 3 days\nold. If a snapshot is created from this subscription, the snapshot -- which\nwill always capture this 3-day-old backlog as long as the snapshot\nexists -- will expire in 4 days. The service will refuse to create a\nsnapshot that would expire in less than 1 hour after creation.\n</pre>\n\n<code>.google.protobuf.Timestamp expire_time = 3 [(.google.api.field_behavior) = OPTIONAL];\n</code>"}
    :gcp.foreign.com.google.protobuf/Timestamp]
   [:labels
    {:optional true,
     :getter-doc
       "<pre>\nOptional. See [Creating and managing labels]\n(https://cloud.google.com/pubsub/docs/labels).\n</pre>\n\n<code>map&lt;string, string&gt; labels = 4 [(.google.api.field_behavior) = OPTIONAL];</code>",
     :setter-doc
       "<pre>\nOptional. See [Creating and managing labels]\n(https://cloud.google.com/pubsub/docs/labels).\n</pre>\n\n<code>map&lt;string, string&gt; labels = 4 [(.google.api.field_behavior) = OPTIONAL];</code>"}
    [:map-of [:or simple-keyword? [:string {:min 1}]]
     [:string {:min 1, :gen/max 1}]]]
   [:name
    {:optional true,
     :getter-doc
       "<pre>\nOptional. The name of the snapshot.\n</pre>\n\n<code>string name = 1 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@return The name.",
     :setter-doc
       "<pre>\nOptional. The name of the snapshot.\n</pre>\n\n<code>string name = 1 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@param value The name to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]
   [:topic
    {:optional true,
     :getter-doc
       "<pre>\nOptional. The name of the topic from which this snapshot is retaining\nmessages.\n</pre>\n\n<code>\nstring topic = 2 [(.google.api.field_behavior) = OPTIONAL, (.google.api.resource_reference) = { ... }\n</code>\n\n@return The topic.",
     :setter-doc
       "<pre>\nOptional. The name of the topic from which this snapshot is retaining\nmessages.\n</pre>\n\n<code>\nstring topic = 2 [(.google.api.field_behavior) = OPTIONAL, (.google.api.resource_reference) = { ... }\n</code>\n\n@param value The topic to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.pubsub.v1.Snapshot"
                          {:gcp.pubsub.v1/Snapshot schema})