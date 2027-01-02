;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.pubsub.v1.ListTopicSubscriptionsRequest
  {:doc
     "Request for the `ListTopicSubscriptions` method.\n\nProtobuf type `google.pubsub.v1.ListTopicSubscriptionsRequest`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.pubsub.v1.ListTopicSubscriptionsRequest"
   :gcp.dev/certification
     {:base-seed 1798842876477
      :manifest "335c97eb-c593-5906-b928-c6d4add7b16d"
      :passed-stages
        {:smoke 1798842876477 :standard 1798842876478 :stress 1798842876479}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:34:36.481674226Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get int let not= some->> some?
                   when])
  (:require [gcp.global :as global])
  (:import [com.google.pubsub.v1 ListTopicSubscriptionsRequest
            ListTopicSubscriptionsRequest$Builder]))

(declare from-edn to-edn)

(defn ^ListTopicSubscriptionsRequest from-edn
  [arg]
  (global/strict! :gcp.pubsub.v1/ListTopicSubscriptionsRequest arg :from-edn)
  (let [builder (ListTopicSubscriptionsRequest/newBuilder)]
    (when (some? (get arg :pageSize))
      (.setPageSize builder (int (get arg :pageSize))))
    (when (some? (get arg :pageToken))
      (.setPageToken builder (get arg :pageToken)))
    (when (some? (get arg :topic)) (.setTopic builder (get arg :topic)))
    (.build builder)))

(defn to-edn
  [^ListTopicSubscriptionsRequest arg]
  (when arg
    (let [res (cond-> {:topic (.getTopic arg)}
                (.getPageSize arg) (assoc :pageSize (.getPageSize arg))
                (some->> (.getPageToken arg)
                         (not= ""))
                  (assoc :pageToken (.getPageToken arg)))]
      (global/strict! :gcp.pubsub.v1/ListTopicSubscriptionsRequest res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Request for the `ListTopicSubscriptions` method.\n\nProtobuf type `google.pubsub.v1.ListTopicSubscriptionsRequest`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.pubsub.v1/ListTopicSubscriptionsRequest}
   [:pageSize
    {:optional true,
     :doc
       "Optional. Maximum number of subscription names to return.\n\n`int32 page_size = 2 [(.google.api.field_behavior) = OPTIONAL];`"}
    :i32]
   [:pageToken
    {:optional true,
     :doc
       "Optional. The value returned by the last `ListTopicSubscriptionsResponse`;\nindicates that this is a continuation of a prior `ListTopicSubscriptions`\ncall, and that the system should return the next page of data.\n\n`string page_token = 3 [(.google.api.field_behavior) = OPTIONAL];`"}
    [:string {:min 1, :gen/max 1}]]
   [:topic
    {:doc
       "Required. The name of the topic that subscriptions are attached to.\nFormat is `projects/{project}/topics/{topic}`.\n\n`string topic = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }`"}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.pubsub.v1.ListTopicSubscriptionsRequest"
                          {:gcp.pubsub.v1/ListTopicSubscriptionsRequest schema})