;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.scheduler.v1.PubsubTarget
  {:doc
     "<pre>\nPub/Sub target. The job will be delivered by publishing a message to\nthe given Pub/Sub topic.\n</pre>\n\nProtobuf type {@code google.cloud.scheduler.v1.PubsubTarget}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.scheduler.v1.PubsubTarget"
   :gcp.dev/certification
     {:base-seed 1798637263939
      :manifest "1437b3c6-d027-566e-be0c-8d9f3459a3d0"
      :passed-stages
        {:smoke 1798637263939 :standard 1798637263940 :stress 1798637263941}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:43.962341457Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let seq simple-keyword? some?
                   when])
  (:require [gcp.foreign.com.google.protobuf :as protobuf]
            [gcp.global :as global])
  (:import [com.google.cloud.scheduler.v1 PubsubTarget PubsubTarget$Builder]
           [com.google.protobuf ByteString]))

(declare from-edn to-edn)

(defn ^PubsubTarget from-edn
  [arg]
  (global/strict! :gcp.scheduler.v1/PubsubTarget arg :from-edn)
  (let [builder (PubsubTarget/newBuilder)]
    (when (seq (get arg :attributes))
      (.putAllAttributes builder (global/stringify-keys (get arg :attributes))))
    (when (some? (get arg :data))
      (.setData builder (protobuf/ByteString-from-edn (get arg :data))))
    (when (some? (get arg :topicName))
      (.setTopicName builder (get arg :topicName)))
    (.build builder)))

(defn to-edn
  [^PubsubTarget arg]
  (when arg
    (let [res (cond-> {:topicName (.getTopicName arg)}
                (seq (.getAttributesMap arg)) (assoc :attributes
                                                (global/keywordize-keys
                                                  (.getAttributesMap arg)))
                (.getData arg) (assoc :data
                                 (protobuf/ByteString-to-edn (.getData arg))))]
      (global/strict! :gcp.scheduler.v1/PubsubTarget res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nPub/Sub target. The job will be delivered by publishing a message to\nthe given Pub/Sub topic.\n</pre>\n\nProtobuf type {@code google.cloud.scheduler.v1.PubsubTarget}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.scheduler.v1/PubsubTarget}
   [:attributes
    {:optional true,
     :getter-doc
       "<pre>\nAttributes for PubsubMessage.\n\nPubsub message must contain either non-empty data, or at least one\nattribute.\n</pre>\n\n<code>map&lt;string, string&gt; attributes = 4;</code>",
     :setter-doc
       "<pre>\nAttributes for PubsubMessage.\n\nPubsub message must contain either non-empty data, or at least one\nattribute.\n</pre>\n\n<code>map&lt;string, string&gt; attributes = 4;</code>"}
    [:map-of [:or simple-keyword? [:string {:min 1}]]
     [:string {:min 1, :gen/max 1}]]]
   [:data
    {:optional true,
     :getter-doc
       "<pre>\nThe message payload for PubsubMessage.\n\nPubsub message must contain either non-empty data, or at least one\nattribute.\n</pre>\n\n<code>bytes data = 3;</code>\n\n@return The data.",
     :setter-doc
       "<pre>\nThe message payload for PubsubMessage.\n\nPubsub message must contain either non-empty data, or at least one\nattribute.\n</pre>\n\n<code>bytes data = 3;</code>\n\n@param value The data to set.\n@return This builder for chaining."}
    :gcp.foreign.com.google.protobuf/ByteString]
   [:topicName
    {:getter-doc
       "<pre>\nRequired. The name of the Cloud Pub/Sub topic to which messages will\nbe published when a job is delivered. The topic name must be in the\nsame format as required by Pub/Sub's\n[PublishRequest.name](https://cloud.google.com/pubsub/docs/reference/rpc/google.pubsub.v1#publishrequest),\nfor example `projects/PROJECT_ID/topics/TOPIC_ID`.\n\nThe topic must be in the same project as the Cloud Scheduler job.\n</pre>\n\n<code>string topic_name = 1 [(.google.api.resource_reference) = { ... }</code>\n\n@return The topicName.",
     :setter-doc
       "<pre>\nRequired. The name of the Cloud Pub/Sub topic to which messages will\nbe published when a job is delivered. The topic name must be in the\nsame format as required by Pub/Sub's\n[PublishRequest.name](https://cloud.google.com/pubsub/docs/reference/rpc/google.pubsub.v1#publishrequest),\nfor example `projects/PROJECT_ID/topics/TOPIC_ID`.\n\nThe topic must be in the same project as the Cloud Scheduler job.\n</pre>\n\n<code>string topic_name = 1 [(.google.api.resource_reference) = { ... }</code>\n\n@param value The topicName to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.scheduler.v1.PubsubTarget"
                          {:gcp.scheduler.v1/PubsubTarget schema})