;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.pubsub.v1.DeleteTopicRequest
  {:doc
     "<pre>\nRequest for the `DeleteTopic` method.\n</pre>\n\nProtobuf type {@code google.pubsub.v1.DeleteTopicRequest}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.pubsub.v1.DeleteTopicRequest"
   :gcp.dev/certification
     {:base-seed 1796999145898
      :manifest "086e6190-7195-5c7c-9be9-edb37e240f17"
      :passed-stages
        {:smoke 1796999145898 :standard 1796999145899 :stress 1796999145900}
      :protocol-hash
        "c34adfccf0ff859bfde15de5a914b89adc9f93c0b0f9c8c6cd3b8022fa8810b4"
      :timestamp "2026-12-11T14:25:46.524992150Z"}}
  (:require [gcp.global :as global])
  (:import [com.google.pubsub.v1 DeleteTopicRequest
            DeleteTopicRequest$Builder]))

(declare from-edn to-edn)

(defn ^DeleteTopicRequest from-edn
  [arg]
  (global/strict! :gcp.pubsub.v1/DeleteTopicRequest arg :from-edn)
  (let [builder (DeleteTopicRequest/newBuilder)]
    (when (some? (get arg :topic)) (.setTopic builder (get arg :topic)))
    (.build builder)))

(defn to-edn
  [^DeleteTopicRequest arg]
  {:post [(global/strict! :gcp.pubsub.v1/DeleteTopicRequest % :to-edn)]}
  (when arg (cond-> {:topic (.getTopic arg)})))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nRequest for the `DeleteTopic` method.\n</pre>\n\nProtobuf type {@code google.pubsub.v1.DeleteTopicRequest}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.pubsub.v1/DeleteTopicRequest}
   [:topic
    {:getter-doc
       "<pre>\nRequired. Name of the topic to delete.\nFormat is `projects/{project}/topics/{topic}`.\n</pre>\n\n<code>\nstring topic = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }\n</code>\n\n@return The topic.",
     :setter-doc
       "<pre>\nRequired. Name of the topic to delete.\nFormat is `projects/{project}/topics/{topic}`.\n</pre>\n\n<code>\nstring topic = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }\n</code>\n\n@param value The topic to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.pubsub.v1.DeleteTopicRequest"
                          {:gcp.pubsub.v1/DeleteTopicRequest schema})