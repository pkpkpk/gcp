;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.pubsub.v1.GetTopicRequest
  {:doc
     "<pre>\nRequest for the GetTopic method.\n</pre>\n\nProtobuf type {@code google.pubsub.v1.GetTopicRequest}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.pubsub.v1.GetTopicRequest"
   :gcp.dev/certification
     {:base-seed 1798407528599
      :manifest "335c97eb-c593-5906-b928-c6d4add7b16d"
      :passed-stages
        {:smoke 1798407528599 :standard 1798407528600 :stress 1798407528601}
      :protocol-hash
        "d7f465afe14d283333d0b500bc76bec60270d776c51cc012968b75af9ed60136"
      :timestamp "2026-12-27T21:38:51.385747621Z"}}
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