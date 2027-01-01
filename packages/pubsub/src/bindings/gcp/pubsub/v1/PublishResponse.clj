;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.pubsub.v1.PublishResponse
  {:doc
     "<pre>\nResponse for the `Publish` method.\n</pre>\n\nProtobuf type {@code google.pubsub.v1.PublishResponse}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.pubsub.v1.PublishResponse"
   :gcp.dev/certification
     {:base-seed 1798637204014
      :manifest "335c97eb-c593-5906-b928-c6d4add7b16d"
      :passed-stages
        {:smoke 1798637204014 :standard 1798637204015 :stress 1798637204016}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:26:44.022641825Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let seq when])
  (:require [gcp.foreign.com.google.protobuf :as protobuf]
            [gcp.global :as global])
  (:import [com.google.protobuf ProtocolStringList]
           [com.google.pubsub.v1 PublishResponse PublishResponse$Builder]))

(declare from-edn to-edn)

(defn ^PublishResponse from-edn
  [arg]
  (global/strict! :gcp.pubsub.v1/PublishResponse arg :from-edn)
  (let [builder (PublishResponse/newBuilder)]
    (when (seq (get arg :messageIds))
      (.addAllMessageIds builder (seq (get arg :messageIds))))
    (.build builder)))

(defn to-edn
  [^PublishResponse arg]
  (when arg
    (let [res (cond-> {}
                (seq (.getMessageIdsList arg))
                  (assoc :messageIds
                    (protobuf/ProtocolStringList-to-edn (.getMessageIdsList
                                                          arg))))]
      (global/strict! :gcp.pubsub.v1/PublishResponse res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nResponse for the `Publish` method.\n</pre>\n\nProtobuf type {@code google.pubsub.v1.PublishResponse}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.pubsub.v1/PublishResponse}
   [:messageIds
    {:optional true,
     :getter-doc
       "<pre>\nOptional. The server-assigned ID of each published message, in the same\norder as the messages in the request. IDs are guaranteed to be unique\nwithin the topic.\n</pre>\n\n<code>repeated string message_ids = 1 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@return A list containing the messageIds.",
     :setter-doc
       "<pre>\nOptional. The server-assigned ID of each published message, in the same\norder as the messages in the request. IDs are guaranteed to be unique\nwithin the topic.\n</pre>\n\n<code>repeated string message_ids = 1 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@param values The messageIds to add.\n@return This builder for chaining."}
    :gcp.foreign.com.google.protobuf/ProtocolStringList]])

(global/include-registry! "gcp.pubsub.v1.PublishResponse"
                          {:gcp.pubsub.v1/PublishResponse schema})