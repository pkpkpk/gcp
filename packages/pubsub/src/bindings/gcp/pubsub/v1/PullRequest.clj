;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.pubsub.v1.PullRequest
  {:doc
     "<pre>\nRequest for the `Pull` method.\n</pre>\n\nProtobuf type {@code google.pubsub.v1.PullRequest}"
   :file-git-sha "75944f3ef3597403f76da765f8eb1091b0401537"
   :fqcn "com.google.pubsub.v1.PullRequest"
   :gcp.dev/certification
     {:base-seed 1798637203940
      :manifest "335c97eb-c593-5906-b928-c6d4add7b16d"
      :passed-stages
        {:smoke 1798637203940 :standard 1798637203941 :stress 1798637203942}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:26:43.943280051Z"}}
  (:refer-clojure :only [cond-> declare defn get int let some? when])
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
  (when arg
    (let [res (cond-> {:maxMessages (.getMaxMessages arg),
                       :subscription (.getSubscription arg)})]
      (global/strict! :gcp.pubsub.v1/PullRequest res :to-edn)
      res)))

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