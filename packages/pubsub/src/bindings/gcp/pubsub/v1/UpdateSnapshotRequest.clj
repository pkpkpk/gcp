;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.pubsub.v1.UpdateSnapshotRequest
  {:doc
     "<pre>\nRequest for the UpdateSnapshot method.\n</pre>\n\nProtobuf type {@code google.pubsub.v1.UpdateSnapshotRequest}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.pubsub.v1.UpdateSnapshotRequest"
   :gcp.dev/certification
     {:base-seed 1798637204271
      :manifest "335c97eb-c593-5906-b928-c6d4add7b16d"
      :passed-stages
        {:smoke 1798637204271 :standard 1798637204272 :stress 1798637204273}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:26:44.285869394Z"}}
  (:refer-clojure :only [cond-> declare defn get let some? when])
  (:require [gcp.foreign.com.google.protobuf :as protobuf]
            [gcp.global :as global]
            [gcp.pubsub.v1.Snapshot :as Snapshot])
  (:import [com.google.protobuf FieldMask]
           [com.google.pubsub.v1 UpdateSnapshotRequest
            UpdateSnapshotRequest$Builder]))

(declare from-edn to-edn)

(defn ^UpdateSnapshotRequest from-edn
  [arg]
  (global/strict! :gcp.pubsub.v1/UpdateSnapshotRequest arg :from-edn)
  (let [builder (UpdateSnapshotRequest/newBuilder)]
    (when (some? (get arg :snapshot))
      (.setSnapshot builder (Snapshot/from-edn (get arg :snapshot))))
    (when (some? (get arg :updateMask))
      (.setUpdateMask builder
                      (protobuf/FieldMask-from-edn (get arg :updateMask))))
    (.build builder)))

(defn to-edn
  [^UpdateSnapshotRequest arg]
  (when arg
    (let [res (cond-> {:snapshot (Snapshot/to-edn (.getSnapshot arg)),
                       :updateMask (protobuf/FieldMask-to-edn (.getUpdateMask
                                                                arg))})]
      (global/strict! :gcp.pubsub.v1/UpdateSnapshotRequest res :to-edn)
      res)))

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
    :gcp.pubsub.v1/Snapshot]
   [:updateMask
    {:getter-doc
       "<pre>\nRequired. Indicates which fields in the provided snapshot to update.\nMust be specified and non-empty.\n</pre>\n\n<code>.google.protobuf.FieldMask update_mask = 2 [(.google.api.field_behavior) = REQUIRED];\n</code>\n\n@return The updateMask.",
     :setter-doc
       "<pre>\nRequired. Indicates which fields in the provided snapshot to update.\nMust be specified and non-empty.\n</pre>\n\n<code>.google.protobuf.FieldMask update_mask = 2 [(.google.api.field_behavior) = REQUIRED];\n</code>"}
    :gcp.foreign.com.google.protobuf/FieldMask]])

(global/include-registry! "gcp.pubsub.v1.UpdateSnapshotRequest"
                          {:gcp.pubsub.v1/UpdateSnapshotRequest schema})