;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.pubsub.v1.PublishRequest
  {:doc
     "<pre>\nRequest for the Publish method.\n</pre>\n\nProtobuf type {@code google.pubsub.v1.PublishRequest}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.pubsub.v1.PublishRequest"
   :gcp.dev/certification
     {:base-seed 1797003961481
      :manifest "086e6190-7195-5c7c-9be9-edb37e240f17"
      :passed-stages
        {:smoke 1797003961481 :standard 1797003961482 :stress 1797003961483}
      :protocol-hash
        "c34adfccf0ff859bfde15de5a914b89adc9f93c0b0f9c8c6cd3b8022fa8810b4"
      :timestamp "2026-12-11T15:46:02.550331219Z"}}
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
  {:post [(global/strict! :gcp.pubsub.v1/PublishRequest % :to-edn)]}
  (when arg
    (cond-> {:messages (mapv PubsubMessage/to-edn (.getMessagesList arg)),
             :topic (.getTopic arg)})))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nRequest for the Publish method.\n</pre>\n\nProtobuf type {@code google.pubsub.v1.PublishRequest}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.pubsub.v1/PublishRequest}
   [:messages
    {:getter-doc
       "<pre>\nRequired. The messages to publish.\n</pre>\n\n<code>\nrepeated .google.pubsub.v1.PubsubMessage messages = 2 [(.google.api.field_behavior) = REQUIRED];\n</code>",
     :setter-doc
       "<pre>\nRequired. The messages to publish.\n</pre>\n\n<code>\nrepeated .google.pubsub.v1.PubsubMessage messages = 2 [(.google.api.field_behavior) = REQUIRED];\n</code>"}
    [:sequential {:min 1, :gen/max 2} :gcp.pubsub.v1/PubsubMessage]]
   [:topic
    {:getter-doc
       "<pre>\nRequired. The messages in the request will be published on this topic.\nFormat is `projects/{project}/topics/{topic}`.\n</pre>\n\n<code>\nstring topic = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }\n</code>\n\n@return The topic.",
     :setter-doc
       "<pre>\nRequired. The messages in the request will be published on this topic.\nFormat is `projects/{project}/topics/{topic}`.\n</pre>\n\n<code>\nstring topic = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }\n</code>\n\n@param value The topic to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.pubsub.v1.PublishRequest"
                          {:gcp.pubsub.v1/PublishRequest schema})