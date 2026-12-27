;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.pubsub.v1.DeleteSnapshotRequest
  {:doc
     "<pre>\nRequest for the `DeleteSnapshot` method.\n</pre>\n\nProtobuf type {@code google.pubsub.v1.DeleteSnapshotRequest}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.pubsub.v1.DeleteSnapshotRequest"
   :gcp.dev/certification
     {:base-seed 1798407599356
      :manifest "335c97eb-c593-5906-b928-c6d4add7b16d"
      :passed-stages
        {:smoke 1798407599356 :standard 1798407599357 :stress 1798407599358}
      :protocol-hash
        "d7f465afe14d283333d0b500bc76bec60270d776c51cc012968b75af9ed60136"
      :timestamp "2026-12-27T21:40:01.887513976Z"}}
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
  {:post [(global/strict! :gcp.pubsub.v1/DeleteSnapshotRequest % :to-edn)]}
  (when arg (cond-> {:snapshot (.getSnapshot arg)})))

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