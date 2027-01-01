;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.pubsub.v1.PullResponse
  {:doc
     "<pre>\nResponse for the `Pull` method.\n</pre>\n\nProtobuf type {@code google.pubsub.v1.PullResponse}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.pubsub.v1.PullResponse"
   :gcp.dev/certification
     {:base-seed 1798637202903
      :manifest "335c97eb-c593-5906-b928-c6d4add7b16d"
      :passed-stages
        {:smoke 1798637202903 :standard 1798637202904 :stress 1798637202905}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:26:42.927226918Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let mapv seq when])
  (:require [gcp.global :as global]
            [gcp.pubsub.v1.ReceivedMessage :as ReceivedMessage])
  (:import [com.google.pubsub.v1 PullResponse PullResponse$Builder]))

(declare from-edn to-edn)

(defn ^PullResponse from-edn
  [arg]
  (global/strict! :gcp.pubsub.v1/PullResponse arg :from-edn)
  (let [builder (PullResponse/newBuilder)]
    (when (seq (get arg :receivedMessages))
      (.addAllReceivedMessages builder
                               (mapv ReceivedMessage/from-edn
                                 (get arg :receivedMessages))))
    (.build builder)))

(defn to-edn
  [^PullResponse arg]
  (when arg
    (let [res (cond-> {}
                (seq (.getReceivedMessagesList arg))
                  (assoc :receivedMessages
                    (mapv ReceivedMessage/to-edn
                      (.getReceivedMessagesList arg))))]
      (global/strict! :gcp.pubsub.v1/PullResponse res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nResponse for the `Pull` method.\n</pre>\n\nProtobuf type {@code google.pubsub.v1.PullResponse}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.pubsub.v1/PullResponse}
   [:receivedMessages
    {:optional true,
     :getter-doc
       "<pre>\nOptional. Received Pub/Sub messages. The list will be empty if there are no\nmore messages available in the backlog, or if no messages could be returned\nbefore the request timeout. For JSON, the response can be entirely\nempty. The Pub/Sub system may return fewer than the `maxMessages` requested\neven if there are more messages available in the backlog.\n</pre>\n\n<code>\nrepeated .google.pubsub.v1.ReceivedMessage received_messages = 1 [(.google.api.field_behavior) = OPTIONAL];\n</code>",
     :setter-doc
       "<pre>\nOptional. Received Pub/Sub messages. The list will be empty if there are no\nmore messages available in the backlog, or if no messages could be returned\nbefore the request timeout. For JSON, the response can be entirely\nempty. The Pub/Sub system may return fewer than the `maxMessages` requested\neven if there are more messages available in the backlog.\n</pre>\n\n<code>\nrepeated .google.pubsub.v1.ReceivedMessage received_messages = 1 [(.google.api.field_behavior) = OPTIONAL];\n</code>"}
    [:sequential {:min 1, :gen/max 2} :gcp.pubsub.v1/ReceivedMessage]]])

(global/include-registry! "gcp.pubsub.v1.PullResponse"
                          {:gcp.pubsub.v1/PullResponse schema})