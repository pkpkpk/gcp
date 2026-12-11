;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.pubsub.v1.GetTopicRequest
  {:doc
     "<pre>\nRequest for the GetTopic method.\n</pre>\n\nProtobuf type {@code google.pubsub.v1.GetTopicRequest}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.pubsub.v1.GetTopicRequest"
   :gcp.dev/certification
     {:base-seed 1797003897911
      :manifest "086e6190-7195-5c7c-9be9-edb37e240f17"
      :passed-stages
        {:smoke 1797003897911 :standard 1797003897912 :stress 1797003897913}
      :protocol-hash
        "c34adfccf0ff859bfde15de5a914b89adc9f93c0b0f9c8c6cd3b8022fa8810b4"
      :timestamp "2026-12-11T15:44:58.892722542Z"}}
  (:require [gcp.global :as global])
  (:import [com.google.pubsub.v1 GetTopicRequest GetTopicRequest$Builder]))

(declare from-edn to-edn)

(defn ^GetTopicRequest from-edn
  [arg]
  (global/strict! :gcp.pubsub.v1/GetTopicRequest arg :from-edn)
  (let [builder (GetTopicRequest/newBuilder)]
    (when (some? (get arg :topic)) (.setTopic builder (get arg :topic)))
    (.build builder)))

(defn to-edn
  [^GetTopicRequest arg]
  {:post [(global/strict! :gcp.pubsub.v1/GetTopicRequest % :to-edn)]}
  (when arg (cond-> {:topic (.getTopic arg)})))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nRequest for the GetTopic method.\n</pre>\n\nProtobuf type {@code google.pubsub.v1.GetTopicRequest}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.pubsub.v1/GetTopicRequest}
   [:topic
    {:getter-doc
       "<pre>\nRequired. The name of the topic to get.\nFormat is `projects/{project}/topics/{topic}`.\n</pre>\n\n<code>\nstring topic = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }\n</code>\n\n@return The topic.",
     :setter-doc
       "<pre>\nRequired. The name of the topic to get.\nFormat is `projects/{project}/topics/{topic}`.\n</pre>\n\n<code>\nstring topic = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }\n</code>\n\n@param value The topic to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.pubsub.v1.GetTopicRequest"
                          {:gcp.pubsub.v1/GetTopicRequest schema})