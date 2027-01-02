;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.pubsub.v1.GetSnapshotRequest
  {:doc
     "Request for the GetSnapshot method.\n\nProtobuf type `google.pubsub.v1.GetSnapshotRequest`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.pubsub.v1.GetSnapshotRequest"
   :gcp.dev/certification
     {:base-seed 1798842879533
      :manifest "335c97eb-c593-5906-b928-c6d4add7b16d"
      :passed-stages
        {:smoke 1798842879533 :standard 1798842879534 :stress 1798842879535}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:34:39.537174360Z"}}
  (:refer-clojure :only [cond-> declare defn get let some? when])
  (:require [gcp.global :as global])
  (:import [com.google.pubsub.v1 GetSnapshotRequest
            GetSnapshotRequest$Builder]))

(declare from-edn to-edn)

(defn ^GetSnapshotRequest from-edn
  [arg]
  (global/strict! :gcp.pubsub.v1/GetSnapshotRequest arg :from-edn)
  (let [builder (GetSnapshotRequest/newBuilder)]
    (when (some? (get arg :snapshot))
      (.setSnapshot builder (get arg :snapshot)))
    (.build builder)))

(defn to-edn
  [^GetSnapshotRequest arg]
  (when arg
    (let [res (cond-> {:snapshot (.getSnapshot arg)})]
      (global/strict! :gcp.pubsub.v1/GetSnapshotRequest res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Request for the GetSnapshot method.\n\nProtobuf type `google.pubsub.v1.GetSnapshotRequest`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.pubsub.v1/GetSnapshotRequest}
   [:snapshot
    {:doc
       "Required. The name of the snapshot to get.\nFormat is `projects/{project}/snapshots/{snap}`.\n\n`string snapshot = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }`"}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.pubsub.v1.GetSnapshotRequest"
                          {:gcp.pubsub.v1/GetSnapshotRequest schema})