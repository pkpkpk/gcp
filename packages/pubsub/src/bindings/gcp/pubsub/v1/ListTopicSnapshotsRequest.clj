;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.pubsub.v1.ListTopicSnapshotsRequest
  {:doc
     "Request for the `ListTopicSnapshots` method.\n\nProtobuf type `google.pubsub.v1.ListTopicSnapshotsRequest`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.pubsub.v1.ListTopicSnapshotsRequest"
   :gcp.dev/certification
     {:base-seed 1798842880134
      :manifest "335c97eb-c593-5906-b928-c6d4add7b16d"
      :passed-stages
        {:smoke 1798842880134 :standard 1798842880135 :stress 1798842880136}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:34:40.139037595Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get int let not= some->> some?
                   when])
  (:require [gcp.global :as global])
  (:import [com.google.pubsub.v1 ListTopicSnapshotsRequest
            ListTopicSnapshotsRequest$Builder]))

(declare from-edn to-edn)

(defn ^ListTopicSnapshotsRequest from-edn
  [arg]
  (global/strict! :gcp.pubsub.v1/ListTopicSnapshotsRequest arg :from-edn)
  (let [builder (ListTopicSnapshotsRequest/newBuilder)]
    (when (some? (get arg :pageSize))
      (.setPageSize builder (int (get arg :pageSize))))
    (when (some? (get arg :pageToken))
      (.setPageToken builder (get arg :pageToken)))
    (when (some? (get arg :topic)) (.setTopic builder (get arg :topic)))
    (.build builder)))

(defn to-edn
  [^ListTopicSnapshotsRequest arg]
  (when arg
    (let [res (cond-> {:topic (.getTopic arg)}
                (.getPageSize arg) (assoc :pageSize (.getPageSize arg))
                (some->> (.getPageToken arg)
                         (not= ""))
                  (assoc :pageToken (.getPageToken arg)))]
      (global/strict! :gcp.pubsub.v1/ListTopicSnapshotsRequest res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Request for the `ListTopicSnapshots` method.\n\nProtobuf type `google.pubsub.v1.ListTopicSnapshotsRequest`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.pubsub.v1/ListTopicSnapshotsRequest}
   [:pageSize
    {:optional true,
     :doc
       "Optional. Maximum number of snapshot names to return.\n\n`int32 page_size = 2 [(.google.api.field_behavior) = OPTIONAL];`"}
    :i32]
   [:pageToken
    {:optional true,
     :doc
       "Optional. The value returned by the last `ListTopicSnapshotsResponse`;\nindicates that this is a continuation of a prior `ListTopicSnapshots` call,\nand that the system should return the next page of data.\n\n`string page_token = 3 [(.google.api.field_behavior) = OPTIONAL];`"}
    [:string {:min 1, :gen/max 1}]]
   [:topic
    {:doc
       "Required. The name of the topic that snapshots are attached to.\nFormat is `projects/{project}/topics/{topic}`.\n\n`string topic = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }`"}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.pubsub.v1.ListTopicSnapshotsRequest"
                          {:gcp.pubsub.v1/ListTopicSnapshotsRequest schema})