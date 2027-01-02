;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.pubsub.v1.ListSnapshotsRequest
  {:doc
     "Request for the `ListSnapshots` method.\n\nProtobuf type `google.pubsub.v1.ListSnapshotsRequest`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.pubsub.v1.ListSnapshotsRequest"
   :gcp.dev/certification
     {:base-seed 1798842879761
      :manifest "335c97eb-c593-5906-b928-c6d4add7b16d"
      :passed-stages
        {:smoke 1798842879761 :standard 1798842879762 :stress 1798842879763}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:34:39.765802304Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get int let not= some->> some?
                   when])
  (:require [gcp.global :as global])
  (:import [com.google.pubsub.v1 ListSnapshotsRequest
            ListSnapshotsRequest$Builder]))

(declare from-edn to-edn)

(defn ^ListSnapshotsRequest from-edn
  [arg]
  (global/strict! :gcp.pubsub.v1/ListSnapshotsRequest arg :from-edn)
  (let [builder (ListSnapshotsRequest/newBuilder)]
    (when (some? (get arg :pageSize))
      (.setPageSize builder (int (get arg :pageSize))))
    (when (some? (get arg :pageToken))
      (.setPageToken builder (get arg :pageToken)))
    (when (some? (get arg :project)) (.setProject builder (get arg :project)))
    (.build builder)))

(defn to-edn
  [^ListSnapshotsRequest arg]
  (when arg
    (let [res (cond-> {:project (.getProject arg)}
                (.getPageSize arg) (assoc :pageSize (.getPageSize arg))
                (some->> (.getPageToken arg)
                         (not= ""))
                  (assoc :pageToken (.getPageToken arg)))]
      (global/strict! :gcp.pubsub.v1/ListSnapshotsRequest res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Request for the `ListSnapshots` method.\n\nProtobuf type `google.pubsub.v1.ListSnapshotsRequest`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.pubsub.v1/ListSnapshotsRequest}
   [:pageSize
    {:optional true,
     :doc
       "Optional. Maximum number of snapshots to return.\n\n`int32 page_size = 2 [(.google.api.field_behavior) = OPTIONAL];`"}
    :i32]
   [:pageToken
    {:optional true,
     :doc
       "Optional. The value returned by the last `ListSnapshotsResponse`; indicates\nthat this is a continuation of a prior `ListSnapshots` call, and that the\nsystem should return the next page of data.\n\n`string page_token = 3 [(.google.api.field_behavior) = OPTIONAL];`"}
    [:string {:min 1, :gen/max 1}]]
   [:project
    {:doc
       "Required. The name of the project in which to list snapshots.\nFormat is `projects/{project-id}`.\n\n`string project = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }`"}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.pubsub.v1.ListSnapshotsRequest"
                          {:gcp.pubsub.v1/ListSnapshotsRequest schema})