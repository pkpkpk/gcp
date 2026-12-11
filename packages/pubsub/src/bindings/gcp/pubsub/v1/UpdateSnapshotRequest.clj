;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.pubsub.v1.UpdateSnapshotRequest
  {:doc
     "<pre>\nRequest for the UpdateSnapshot method.\n</pre>\n\nProtobuf type {@code google.pubsub.v1.UpdateSnapshotRequest}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.pubsub.v1.UpdateSnapshotRequest"
   :gcp.dev/certification
     {:base-seed 1797003971263
      :manifest "086e6190-7195-5c7c-9be9-edb37e240f17"
      :passed-stages
        {:smoke 1797003971263 :standard 1797003971264 :stress 1797003971265}
      :protocol-hash
        "c34adfccf0ff859bfde15de5a914b89adc9f93c0b0f9c8c6cd3b8022fa8810b4"
      :timestamp "2026-12-11T15:46:12.276688336Z"}}
  (:require [gcp.global :as global]
            [gcp.pubsub.v1.Snapshot :as Snapshot])
  (:import [com.google.pubsub.v1 UpdateSnapshotRequest
            UpdateSnapshotRequest$Builder]))

(declare from-edn to-edn)

(defn ^UpdateSnapshotRequest from-edn
  [arg]
  (global/strict! :gcp.pubsub.v1/UpdateSnapshotRequest arg :from-edn)
  (let [builder (UpdateSnapshotRequest/newBuilder)]
    (when (some? (get arg :snapshot))
      (.setSnapshot builder (Snapshot/from-edn (get arg :snapshot))))
    (.build builder)))

(defn to-edn
  [^UpdateSnapshotRequest arg]
  {:post [(global/strict! :gcp.pubsub.v1/UpdateSnapshotRequest % :to-edn)]}
  (when arg (cond-> {:snapshot (Snapshot/to-edn (.getSnapshot arg))})))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nRequest for the UpdateSnapshot method.\n</pre>\n\nProtobuf type {@code google.pubsub.v1.UpdateSnapshotRequest}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.pubsub.v1/UpdateSnapshotRequest}
   [:snapshot
    {:getter-doc
       "<pre>\nRequired. The updated snapshot object.\n</pre>\n\n<code>.google.pubsub.v1.Snapshot snapshot = 1 [(.google.api.field_behavior) = REQUIRED];</code>\n\n@return The snapshot.",
     :setter-doc
       "<pre>\nRequired. The updated snapshot object.\n</pre>\n\n<code>.google.pubsub.v1.Snapshot snapshot = 1 [(.google.api.field_behavior) = REQUIRED];\n</code>"}
    :gcp.pubsub.v1/Snapshot]])

(global/include-registry! "gcp.pubsub.v1.UpdateSnapshotRequest"
                          {:gcp.pubsub.v1/UpdateSnapshotRequest schema})