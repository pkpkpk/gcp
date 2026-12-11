;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.pubsub.v1.PullRequest
  {:doc
     "<pre>\nRequest for the `Pull` method.\n</pre>\n\nProtobuf type {@code google.pubsub.v1.PullRequest}"
   :file-git-sha "75944f3ef3597403f76da765f8eb1091b0401537"
   :fqcn "com.google.pubsub.v1.PullRequest"
   :gcp.dev/certification
     {:base-seed 1797003956021
      :manifest "086e6190-7195-5c7c-9be9-edb37e240f17"
      :passed-stages
        {:smoke 1797003956021 :standard 1797003956022 :stress 1797003956023}
      :protocol-hash
        "c34adfccf0ff859bfde15de5a914b89adc9f93c0b0f9c8c6cd3b8022fa8810b4"
      :timestamp "2026-12-11T15:45:56.979801284Z"}}
  (:require [gcp.global :as global])
  (:import [com.google.pubsub.v1 PullRequest PullRequest$Builder]))

(declare from-edn to-edn)

(defn ^PullRequest from-edn
  [arg]
  (global/strict! :gcp.pubsub.v1/PullRequest arg :from-edn)
  (let [builder (PullRequest/newBuilder)]
    (when (some? (get arg :maxMessages))
      (.setMaxMessages builder (int (get arg :maxMessages))))
    (when (some? (get arg :subscription))
      (.setSubscription builder (get arg :subscription)))
    (.build builder)))

(defn to-edn
  [^PullRequest arg]
  {:post [(global/strict! :gcp.pubsub.v1/PullRequest % :to-edn)]}
  (when arg
    (cond-> {:maxMessages (.getMaxMessages arg),
             :subscription (.getSubscription arg)})))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nRequest for the `Pull` method.\n</pre>\n\nProtobuf type {@code google.pubsub.v1.PullRequest}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.pubsub.v1/PullRequest}
   [:maxMessages
    {:getter-doc
       "<pre>\nRequired. The maximum number of messages to return for this request. Must\nbe a positive integer. The Pub/Sub system may return fewer than the number\nspecified.\n</pre>\n\n<code>int32 max_messages = 3 [(.google.api.field_behavior) = REQUIRED];</code>\n\n@return The maxMessages.",
     :setter-doc
       "<pre>\nRequired. The maximum number of messages to return for this request. Must\nbe a positive integer. The Pub/Sub system may return fewer than the number\nspecified.\n</pre>\n\n<code>int32 max_messages = 3 [(.google.api.field_behavior) = REQUIRED];</code>\n\n@param value The maxMessages to set.\n@return This builder for chaining."}
    :i32]
   [:subscription
    {:getter-doc
       "<pre>\nRequired. The subscription from which messages should be pulled.\nFormat is `projects/{project}/subscriptions/{sub}`.\n</pre>\n\n<code>\nstring subscription = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }\n</code>\n\n@return The subscription.",
     :setter-doc
       "<pre>\nRequired. The subscription from which messages should be pulled.\nFormat is `projects/{project}/subscriptions/{sub}`.\n</pre>\n\n<code>\nstring subscription = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }\n</code>\n\n@param value The subscription to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.pubsub.v1.PullRequest"
                          {:gcp.pubsub.v1/PullRequest schema})