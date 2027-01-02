;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.pubsub.v1.UpdateSnapshotRequest
  {:doc
     "Request for the UpdateSnapshot method.\n\nProtobuf type `google.pubsub.v1.UpdateSnapshotRequest`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.pubsub.v1.UpdateSnapshotRequest"
   :gcp.dev/certification
     {:base-seed 1798842879890
      :manifest "335c97eb-c593-5906-b928-c6d4add7b16d"
      :passed-stages
        {:smoke 1798842879890 :standard 1798842879891 :stress 1798842879892}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:34:39.901480935Z"}}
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
      "Request for the UpdateSnapshot method.\n\nProtobuf type `google.pubsub.v1.UpdateSnapshotRequest`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.pubsub.v1/UpdateSnapshotRequest}
   [:snapshot
    {:doc
       "Required. The updated snapshot object.\n\n`.google.pubsub.v1.Snapshot snapshot = 1 [(.google.api.field_behavior) = REQUIRED];`"}
    :gcp.pubsub.v1/Snapshot]
   [:updateMask
    {:doc
       "Required. Indicates which fields in the provided snapshot to update.\nMust be specified and non-empty.\n\n`.google.protobuf.FieldMask update_mask = 2 [(.google.api.field_behavior) = REQUIRED];`"}
    :gcp.foreign.com.google.protobuf/FieldMask]])

(global/include-registry! "gcp.pubsub.v1.UpdateSnapshotRequest"
                          {:gcp.pubsub.v1/UpdateSnapshotRequest schema})