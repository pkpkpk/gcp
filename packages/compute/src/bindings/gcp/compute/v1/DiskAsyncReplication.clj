;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.compute.v1.DiskAsyncReplication
  {:doc
     "<pre>\n</pre>\n\nProtobuf type {@code google.cloud.compute.v1.DiskAsyncReplication}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.compute.v1.DiskAsyncReplication"
   :gcp.dev/certification
     {:base-seed 1798810099253
      :manifest "0d7d1630-c692-5ac3-a86c-a90a31a782c7"
      :passed-stages
        {:smoke 1798810099253 :standard 1798810099254 :stress 1798810099255}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T13:28:19.257266522Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let some? when])
  (:require [gcp.global :as global])
  (:import [com.google.cloud.compute.v1 DiskAsyncReplication
            DiskAsyncReplication$Builder]))

(declare from-edn to-edn)

(defn ^DiskAsyncReplication from-edn
  [arg]
  (global/strict! :gcp.compute.v1/DiskAsyncReplication arg :from-edn)
  (let [builder (DiskAsyncReplication/newBuilder)]
    (when (some? (get arg :consistencyGroupPolicy))
      (.setConsistencyGroupPolicy builder (get arg :consistencyGroupPolicy)))
    (when (some? (get arg :consistencyGroupPolicyId))
      (.setConsistencyGroupPolicyId builder
                                    (get arg :consistencyGroupPolicyId)))
    (when (some? (get arg :disk)) (.setDisk builder (get arg :disk)))
    (when (some? (get arg :diskId)) (.setDiskId builder (get arg :diskId)))
    (.build builder)))

(defn to-edn
  [^DiskAsyncReplication arg]
  (when arg
    (let [res (cond-> {}
                (.hasConsistencyGroupPolicy arg) (assoc :consistencyGroupPolicy
                                                   (.getConsistencyGroupPolicy
                                                     arg))
                (.hasConsistencyGroupPolicyId arg)
                  (assoc :consistencyGroupPolicyId
                    (.getConsistencyGroupPolicyId arg))
                (.hasDisk arg) (assoc :disk (.getDisk arg))
                (.hasDiskId arg) (assoc :diskId (.getDiskId arg)))]
      (global/strict! :gcp.compute.v1/DiskAsyncReplication res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\n</pre>\n\nProtobuf type {@code google.cloud.compute.v1.DiskAsyncReplication}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.compute.v1/DiskAsyncReplication}
   [:consistencyGroupPolicy
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. [Output Only] URL of the DiskConsistencyGroupPolicy if replication was\nstarted on the disk as a member of a group.\n</pre>\n\n<code>optional string consistency_group_policy = 1991097;</code>\n\n@return The consistencyGroupPolicy."}
    [:string {:gen/max 1}]]
   [:consistencyGroupPolicyId
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. [Output Only] ID of the DiskConsistencyGroupPolicy if replication was\nstarted on the disk as a member of a group.\n</pre>\n\n<code>optional string consistency_group_policy_id = 261065057;</code>\n\n@return The consistencyGroupPolicyId."}
    [:string {:gen/max 1}]]
   [:disk
    {:optional true,
     :getter-doc
       "<pre>\nThe other disk asynchronously replicated to or from the current disk.\nYou can provide this as a partial or full URL to the resource.\nFor example, the following are valid values:\n\n\n- https://www.googleapis.com/compute/v1/projects/project/zones/zone/disks/disk\n- projects/project/zones/zone/disks/disk\n- zones/zone/disks/disk\n</pre>\n\n<code>optional string disk = 3083677;</code>\n\n@return The disk.",
     :setter-doc
       "<pre>\nThe other disk asynchronously replicated to or from the current disk.\nYou can provide this as a partial or full URL to the resource.\nFor example, the following are valid values:\n\n\n- https://www.googleapis.com/compute/v1/projects/project/zones/zone/disks/disk\n- projects/project/zones/zone/disks/disk\n- zones/zone/disks/disk\n</pre>\n\n<code>optional string disk = 3083677;</code>\n\n@param value The disk to set.\n@return This builder for chaining."}
    [:string {:gen/max 1}]]
   [:diskId
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. [Output Only] The unique ID of the other disk asynchronously replicated\nto or from the current disk. This value identifies the exact disk that\nwas used to create this replication. For example, if you started\nreplicating the persistent disk from a disk that was later deleted and\nrecreated under the same name, the disk ID would identify the exact\nversion of the disk that was used.\n</pre>\n\n<code>optional string disk_id = 60990205;</code>\n\n@return The diskId."}
    [:string {:gen/max 1}]]])

(global/include-registry! "gcp.compute.v1.DiskAsyncReplication"
                          {:gcp.compute.v1/DiskAsyncReplication schema})