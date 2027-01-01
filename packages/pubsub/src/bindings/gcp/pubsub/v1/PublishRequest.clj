;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.pubsub.v1.PublishRequest
  {:doc
     "<pre>\nRequest for the Publish method.\n</pre>\n\nProtobuf type {@code google.pubsub.v1.PublishRequest}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.pubsub.v1.PublishRequest"
   :gcp.dev/certification
     {:base-seed 1798637204046
      :manifest "335c97eb-c593-5906-b928-c6d4add7b16d"
      :passed-stages
        {:smoke 1798637204046 :standard 1798637204047 :stress 1798637204048}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:26:44.076446368Z"}}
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