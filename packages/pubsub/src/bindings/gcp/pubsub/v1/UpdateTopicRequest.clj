;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.pubsub.v1.UpdateTopicRequest
  {:doc
     "<pre>\nRequest for the UpdateTopic method.\n</pre>\n\nProtobuf type {@code google.pubsub.v1.UpdateTopicRequest}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.pubsub.v1.UpdateTopicRequest"
   :gcp.dev/certification
     {:base-seed 1797003978444
      :manifest "086e6190-7195-5c7c-9be9-edb37e240f17"
      :passed-stages
        {:smoke 1797003978444 :standard 1797003978445 :stress 1797003978446}
      :protocol-hash
        "c34adfccf0ff859bfde15de5a914b89adc9f93c0b0f9c8c6cd3b8022fa8810b4"
      :timestamp "2026-12-11T15:46:19.636503762Z"}}
  (:require [gcp.global :as global]
            [gcp.pubsub.v1.Topic :as Topic])
  (:import [com.google.pubsub.v1 UpdateTopicRequest
            UpdateTopicRequest$Builder]))

(declare from-edn to-edn)

(defn ^UpdateTopicRequest from-edn
  [arg]
  (global/strict! :gcp.pubsub.v1/UpdateTopicRequest arg :from-edn)
  (let [builder (UpdateTopicRequest/newBuilder)]
    (when (some? (get arg :topic))
      (.setTopic builder (Topic/from-edn (get arg :topic))))
    (.build builder)))

(defn to-edn
  [^UpdateTopicRequest arg]
  {:post [(global/strict! :gcp.pubsub.v1/UpdateTopicRequest % :to-edn)]}
  (when arg (cond-> {:topic (Topic/to-edn (.getTopic arg))})))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nRequest for the UpdateTopic method.\n</pre>\n\nProtobuf type {@code google.pubsub.v1.UpdateTopicRequest}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.pubsub.v1/UpdateTopicRequest}
   [:topic
    {:getter-doc
       "<pre>\nRequired. The updated topic object.\n</pre>\n\n<code>.google.pubsub.v1.Topic topic = 1 [(.google.api.field_behavior) = REQUIRED];</code>\n\n@return The topic.",
     :setter-doc
       "<pre>\nRequired. The updated topic object.\n</pre>\n\n<code>.google.pubsub.v1.Topic topic = 1 [(.google.api.field_behavior) = REQUIRED];</code>"}
    :gcp.pubsub.v1/Topic]])

(global/include-registry! "gcp.pubsub.v1.UpdateTopicRequest"
                          {:gcp.pubsub.v1/UpdateTopicRequest schema})