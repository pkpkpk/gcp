;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.pubsub.v1.GetSnapshotRequest
  {:doc
     "<pre>\nRequest for the GetSnapshot method.\n</pre>\n\nProtobuf type {@code google.pubsub.v1.GetSnapshotRequest}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.pubsub.v1.GetSnapshotRequest"
   :gcp.dev/certification
     {:base-seed 1798637203989
      :manifest "335c97eb-c593-5906-b928-c6d4add7b16d"
      :passed-stages
        {:smoke 1798637203989 :standard 1798637203990 :stress 1798637203991}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:26:43.992570373Z"}}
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
      "<pre>\nRequest for the GetSnapshot method.\n</pre>\n\nProtobuf type {@code google.pubsub.v1.GetSnapshotRequest}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.pubsub.v1/GetSnapshotRequest}
   [:snapshot
    {:getter-doc
       "<pre>\nRequired. The name of the snapshot to get.\nFormat is `projects/{project}/snapshots/{snap}`.\n</pre>\n\n<code>\nstring snapshot = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }\n</code>\n\n@return The snapshot.",
     :setter-doc
       "<pre>\nRequired. The name of the snapshot to get.\nFormat is `projects/{project}/snapshots/{snap}`.\n</pre>\n\n<code>\nstring snapshot = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }\n</code>\n\n@param value The snapshot to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.pubsub.v1.GetSnapshotRequest"
                          {:gcp.pubsub.v1/GetSnapshotRequest schema})