;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.pubsub.v1.PublishResponse
  {:doc
     "<pre>\nResponse for the `Publish` method.\n</pre>\n\nProtobuf type {@code google.pubsub.v1.PublishResponse}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.pubsub.v1.PublishResponse"
   :gcp.dev/certification
     {:base-seed 1797003960110
      :manifest "086e6190-7195-5c7c-9be9-edb37e240f17"
      :passed-stages
        {:smoke 1797003960110 :standard 1797003960111 :stress 1797003960112}
      :protocol-hash
        "c34adfccf0ff859bfde15de5a914b89adc9f93c0b0f9c8c6cd3b8022fa8810b4"
      :timestamp "2026-12-11T15:46:01.082297180Z"}}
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
  {:post [(global/strict! :gcp.pubsub.v1/PublishResponse % :to-edn)]}
  (when arg
    (cond-> {}
      (seq (.getMessageIdsList arg)) (assoc :messageIds
                                       (protobuf/ProtocolStringList-to-edn
                                         (.getMessageIdsList arg))))))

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