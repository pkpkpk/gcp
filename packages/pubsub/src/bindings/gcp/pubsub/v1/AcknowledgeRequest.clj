;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.pubsub.v1.AcknowledgeRequest
  {:doc
     "Request for the Acknowledge method.\n\nProtobuf type `google.pubsub.v1.AcknowledgeRequest`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.pubsub.v1.AcknowledgeRequest"
   :gcp.dev/certification
     {:base-seed 1798842876951
      :manifest "335c97eb-c593-5906-b928-c6d4add7b16d"
      :passed-stages
        {:smoke 1798842876951 :standard 1798842876952 :stress 1798842876953}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:34:36.964286875Z"}}
  (:refer-clojure :only [cond-> declare defn get let seq some? when])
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
  (when arg
    (let [res (cond-> {:ackIds (protobuf/ProtocolStringList-to-edn
                                 (.getAckIdsList arg)),
                       :subscription (.getSubscription arg)})]
      (global/strict! :gcp.pubsub.v1/AcknowledgeRequest res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Request for the Acknowledge method.\n\nProtobuf type `google.pubsub.v1.AcknowledgeRequest`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.pubsub.v1/AcknowledgeRequest}
   [:ackIds
    {:doc
       "Required. The acknowledgment ID for the messages being acknowledged that\nwas returned by the Pub/Sub system in the `Pull` response. Must not be\nempty.\n\n`repeated string ack_ids = 2 [(.google.api.field_behavior) = REQUIRED];`"}
    :gcp.foreign.com.google.protobuf/ProtocolStringList]
   [:subscription
    {:doc
       "Required. The subscription whose message is being acknowledged.\nFormat is `projects/{project}/subscriptions/{sub}`.\n\n`string subscription = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }`"}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.pubsub.v1.AcknowledgeRequest"
                          {:gcp.pubsub.v1/AcknowledgeRequest schema})