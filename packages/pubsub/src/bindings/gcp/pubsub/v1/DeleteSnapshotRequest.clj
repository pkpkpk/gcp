;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.pubsub.v1.DeleteSnapshotRequest
  {:doc
     "<pre>\nRequest for the `DeleteSnapshot` method.\n</pre>\n\nProtobuf type {@code google.pubsub.v1.DeleteSnapshotRequest}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.pubsub.v1.DeleteSnapshotRequest"
   :gcp.dev/certification
     {:base-seed 1798637202828
      :manifest "335c97eb-c593-5906-b928-c6d4add7b16d"
      :passed-stages
        {:smoke 1798637202828 :standard 1798637202829 :stress 1798637202830}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:26:42.831555651Z"}}
  (:refer-clojure :only [cond-> declare defn get let some? when])
  (:require [gcp.global :as global])
  (:import [com.google.pubsub.v1 DeleteSnapshotRequest
            DeleteSnapshotRequest$Builder]))

(declare from-edn to-edn)

(defn ^DeleteSnapshotRequest from-edn
  [arg]
  (global/strict! :gcp.pubsub.v1/DeleteSnapshotRequest arg :from-edn)
  (let [builder (DeleteSnapshotRequest/newBuilder)]
    (when (some? (get arg :snapshot))
      (.setSnapshot builder (get arg :snapshot)))
    (.build builder)))

(defn to-edn
  [^DeleteSnapshotRequest arg]
  (when arg
    (let [res (cond-> {:snapshot (.getSnapshot arg)})]
      (global/strict! :gcp.pubsub.v1/DeleteSnapshotRequest res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nRequest for the `DeleteSnapshot` method.\n</pre>\n\nProtobuf type {@code google.pubsub.v1.DeleteSnapshotRequest}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.pubsub.v1/DeleteSnapshotRequest}
   [:snapshot
    {:getter-doc
       "<pre>\nRequired. The name of the snapshot to delete.\nFormat is `projects/{project}/snapshots/{snap}`.\n</pre>\n\n<code>\nstring snapshot = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }\n</code>\n\n@return The snapshot.",
     :setter-doc
       "<pre>\nRequired. The name of the snapshot to delete.\nFormat is `projects/{project}/snapshots/{snap}`.\n</pre>\n\n<code>\nstring snapshot = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }\n</code>\n\n@param value The snapshot to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.pubsub.v1.DeleteSnapshotRequest"
                          {:gcp.pubsub.v1/DeleteSnapshotRequest schema})