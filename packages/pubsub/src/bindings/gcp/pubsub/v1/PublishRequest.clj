;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.pubsub.v1.PublishRequest
  {:doc
     "Request for the Publish method.\n\nProtobuf type `google.pubsub.v1.PublishRequest`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.pubsub.v1.PublishRequest"
   :gcp.dev/certification
     {:base-seed 1798842879609
      :manifest "335c97eb-c593-5906-b928-c6d4add7b16d"
      :passed-stages
        {:smoke 1798842879609 :standard 1798842879610 :stress 1798842879611}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:34:39.638818817Z"}}
  (:refer-clojure :only [cond-> declare defn get let mapv seq some? when])
  (:require [gcp.global :as global]
            [gcp.pubsub.v1.PubsubMessage :as PubsubMessage])
  (:import [com.google.pubsub.v1 PublishRequest PublishRequest$Builder]))

(declare from-edn to-edn)

(defn ^PublishRequest from-edn
  [arg]
  (global/strict! :gcp.pubsub.v1/PublishRequest arg :from-edn)
  (let [builder (PublishRequest/newBuilder)]
    (when (seq (get arg :messages))
      (.addAllMessages builder
                       (mapv PubsubMessage/from-edn (get arg :messages))))
    (when (some? (get arg :topic)) (.setTopic builder (get arg :topic)))
    (.build builder)))

(defn to-edn
  [^PublishRequest arg]
  (when arg
    (let [res (cond-> {:messages (mapv PubsubMessage/to-edn
                                   (.getMessagesList arg)),
                       :topic (.getTopic arg)})]
      (global/strict! :gcp.pubsub.v1/PublishRequest res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Request for the Publish method.\n\nProtobuf type `google.pubsub.v1.PublishRequest`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.pubsub.v1/PublishRequest}
   [:messages
    {:doc
       "Required. The messages to publish.\n\n`repeated .google.pubsub.v1.PubsubMessage messages = 2 [(.google.api.field_behavior) = REQUIRED];`"}
    [:sequential {:min 1, :gen/max 2} :gcp.pubsub.v1/PubsubMessage]]
   [:topic
    {:doc
       "Required. The messages in the request will be published on this topic.\nFormat is `projects/{project}/topics/{topic}`.\n\n`string topic = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }`"}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.pubsub.v1.PublishRequest"
                          {:gcp.pubsub.v1/PublishRequest schema})