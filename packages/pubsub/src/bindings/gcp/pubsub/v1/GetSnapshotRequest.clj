;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.pubsub.v1.GetSnapshotRequest
  {:doc
     "<pre>\nRequest for the GetSnapshot method.\n</pre>\n\nProtobuf type {@code google.pubsub.v1.GetSnapshotRequest}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.pubsub.v1.GetSnapshotRequest"
   :gcp.dev/certification
     {:base-seed 1797003958749
      :manifest "086e6190-7195-5c7c-9be9-edb37e240f17"
      :passed-stages
        {:smoke 1797003958749 :standard 1797003958750 :stress 1797003958751}
      :protocol-hash
        "c34adfccf0ff859bfde15de5a914b89adc9f93c0b0f9c8c6cd3b8022fa8810b4"
      :timestamp "2026-12-11T15:45:59.716076019Z"}}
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
  {:post [(global/strict! :gcp.pubsub.v1/GetSnapshotRequest % :to-edn)]}
  (when arg (cond-> {:snapshot (.getSnapshot arg)})))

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