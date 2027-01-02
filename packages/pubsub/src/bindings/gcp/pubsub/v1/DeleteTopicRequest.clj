;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.pubsub.v1.DeleteTopicRequest
  {:doc
     "Request for the `DeleteTopic` method.\n\nProtobuf type `google.pubsub.v1.DeleteTopicRequest`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.pubsub.v1.DeleteTopicRequest"
   :gcp.dev/certification
     {:base-seed 1798842876533
      :manifest "335c97eb-c593-5906-b928-c6d4add7b16d"
      :passed-stages
        {:smoke 1798842876533 :standard 1798842876534 :stress 1798842876535}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:34:36.537420503Z"}}
  (:refer-clojure :only [cond-> declare defn get let some? when])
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
  (when arg
    (let [res (cond-> {:topic (.getTopic arg)})]
      (global/strict! :gcp.pubsub.v1/DeleteTopicRequest res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Request for the `DeleteTopic` method.\n\nProtobuf type `google.pubsub.v1.DeleteTopicRequest`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.pubsub.v1/DeleteTopicRequest}
   [:topic
    {:doc
       "Required. Name of the topic to delete.\nFormat is `projects/{project}/topics/{topic}`.\n\n`string topic = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }`"}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.pubsub.v1.DeleteTopicRequest"
                          {:gcp.pubsub.v1/DeleteTopicRequest schema})