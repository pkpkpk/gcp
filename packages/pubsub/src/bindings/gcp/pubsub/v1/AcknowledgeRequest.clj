;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.pubsub.v1.AcknowledgeRequest
  {:doc
     "<pre>\nRequest for the Acknowledge method.\n</pre>\n\nProtobuf type {@code google.pubsub.v1.AcknowledgeRequest}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.pubsub.v1.AcknowledgeRequest"
   :gcp.dev/certification
     {:base-seed 1798407550832
      :manifest "335c97eb-c593-5906-b928-c6d4add7b16d"
      :passed-stages
        {:smoke 1798407550832 :standard 1798407550833 :stress 1798407550834}
      :protocol-hash
        "d7f465afe14d283333d0b500bc76bec60270d776c51cc012968b75af9ed60136"
      :timestamp "2026-12-27T21:39:13.465293703Z"}}
  (:require [gcp.foreign.com.google.protobuf :as protobuf]
            [gcp.global :as global])
  (:import [com.google.protobuf ProtocolStringList]
           [com.google.pubsub.v1 AcknowledgeRequest
            AcknowledgeRequest$Builder]))

(declare from-edn to-edn)

(defn ^AcknowledgeRequest from-edn
  [arg]
  (global/strict! :gcp.pubsub.v1/AcknowledgeRequest arg :from-edn)
  (let [builder (AcknowledgeRequest/newBuilder)]
    (when (seq (get arg :ackIds))
      (.addAllAckIds builder (seq (get arg :ackIds))))
    (when (some? (get arg :subscription))
      (.setSubscription builder (get arg :subscription)))
    (.build builder)))

(defn to-edn
  [^AcknowledgeRequest arg]
  {:post [(global/strict! :gcp.pubsub.v1/AcknowledgeRequest % :to-edn)]}
  (when arg
    (cond-> {:ackIds (protobuf/ProtocolStringList-to-edn (.getAckIdsList arg)),
             :subscription (.getSubscription arg)})))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nRequest for the Acknowledge method.\n</pre>\n\nProtobuf type {@code google.pubsub.v1.AcknowledgeRequest}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.pubsub.v1/AcknowledgeRequest}
   [:ackIds
    {:getter-doc
       "<pre>\nRequired. The acknowledgment ID for the messages being acknowledged that\nwas returned by the Pub/Sub system in the `Pull` response. Must not be\nempty.\n</pre>\n\n<code>repeated string ack_ids = 2 [(.google.api.field_behavior) = REQUIRED];</code>\n\n@return A list containing the ackIds.",
     :setter-doc
       "<pre>\nRequired. The acknowledgment ID for the messages being acknowledged that\nwas returned by the Pub/Sub system in the `Pull` response. Must not be\nempty.\n</pre>\n\n<code>repeated string ack_ids = 2 [(.google.api.field_behavior) = REQUIRED];</code>\n\n@param values The ackIds to add.\n@return This builder for chaining."}
    :gcp.foreign.com.google.protobuf/ProtocolStringList]
   [:subscription
    {:getter-doc
       "<pre>\nRequired. The subscription whose message is being acknowledged.\nFormat is `projects/{project}/subscriptions/{sub}`.\n</pre>\n\n<code>\nstring subscription = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }\n</code>\n\n@return The subscription.",
     :setter-doc
       "<pre>\nRequired. The subscription whose message is being acknowledged.\nFormat is `projects/{project}/subscriptions/{sub}`.\n</pre>\n\n<code>\nstring subscription = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }\n</code>\n\n@param value The subscription to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.pubsub.v1.AcknowledgeRequest"
                          {:gcp.pubsub.v1/AcknowledgeRequest schema})