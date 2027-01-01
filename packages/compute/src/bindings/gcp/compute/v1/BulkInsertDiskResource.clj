;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.compute.v1.BulkInsertDiskResource
  {:doc
     "<pre>\nA transient resource used in compute.disks.bulkInsert and\ncompute.regionDisks.bulkInsert. It is only used to process\nrequests and is not persisted.\n</pre>\n\nProtobuf type {@code google.cloud.compute.v1.BulkInsertDiskResource}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.compute.v1.BulkInsertDiskResource"
   :gcp.dev/certification
     {:base-seed 1798810102960
      :manifest "0d7d1630-c692-5ac3-a86c-a90a31a782c7"
      :passed-stages
        {:smoke 1798810102960 :standard 1798810102961 :stress 1798810102962}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T13:28:22.969093535Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let some? when])
  (:require [gcp.compute.v1.InstantSnapshotGroupParameters :as
             InstantSnapshotGroupParameters]
            [gcp.compute.v1.SnapshotGroupParameters :as SnapshotGroupParameters]
            [gcp.global :as global])
  (:import [com.google.cloud.compute.v1 BulkInsertDiskResource
            BulkInsertDiskResource$Builder]))

(declare from-edn to-edn)

(defn ^BulkInsertDiskResource from-edn
  [arg]
  (global/strict! :gcp.compute.v1/BulkInsertDiskResource arg :from-edn)
  (let [builder (BulkInsertDiskResource/newBuilder)]
    (when (some? (get arg :instantSnapshotGroupParameters))
      (.setInstantSnapshotGroupParameters
        builder
        (InstantSnapshotGroupParameters/from-edn
          (get arg :instantSnapshotGroupParameters))))
    (when (some? (get arg :snapshotGroupParameters))
      (.setSnapshotGroupParameters builder
                                   (SnapshotGroupParameters/from-edn
                                     (get arg :snapshotGroupParameters))))
    (when (some? (get arg :sourceConsistencyGroupPolicy))
      (.setSourceConsistencyGroupPolicy builder
                                        (get arg
                                             :sourceConsistencyGroupPolicy)))
    (.build builder)))

(defn to-edn
  [^BulkInsertDiskResource arg]
  (when arg
    (let [res (cond-> {}
                (.hasInstantSnapshotGroupParameters arg)
                  (assoc :instantSnapshotGroupParameters
                    (InstantSnapshotGroupParameters/to-edn
                      (.getInstantSnapshotGroupParameters arg)))
                (.hasSnapshotGroupParameters arg)
                  (assoc :snapshotGroupParameters
                    (SnapshotGroupParameters/to-edn (.getSnapshotGroupParameters
                                                      arg)))
                (.hasSourceConsistencyGroupPolicy arg)
                  (assoc :sourceConsistencyGroupPolicy
                    (.getSourceConsistencyGroupPolicy arg)))]
      (global/strict! :gcp.compute.v1/BulkInsertDiskResource res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nA transient resource used in compute.disks.bulkInsert and\ncompute.regionDisks.bulkInsert. It is only used to process\nrequests and is not persisted.\n</pre>\n\nProtobuf type {@code google.cloud.compute.v1.BulkInsertDiskResource}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.compute.v1/BulkInsertDiskResource}
   [:instantSnapshotGroupParameters
    {:optional true,
     :getter-doc
       "<pre>\nThe parameters for the instant snapshot group.\n</pre>\n\n<code>\noptional .google.cloud.compute.v1.InstantSnapshotGroupParameters instant_snapshot_group_parameters = 17051623;\n</code>\n\n@return The instantSnapshotGroupParameters.",
     :setter-doc
       "<pre>\nThe parameters for the instant snapshot group.\n</pre>\n\n<code>\noptional .google.cloud.compute.v1.InstantSnapshotGroupParameters instant_snapshot_group_parameters = 17051623;\n</code>"}
    :gcp.compute.v1/InstantSnapshotGroupParameters]
   [:snapshotGroupParameters
    {:optional true,
     :getter-doc
       "<pre>\nThe parameters for the snapshot group. The usage of snapshot group feature\nis restricted.\n</pre>\n\n<code>\noptional .google.cloud.compute.v1.SnapshotGroupParameters snapshot_group_parameters = 42252485;\n</code>\n\n@return The snapshotGroupParameters.",
     :setter-doc
       "<pre>\nThe parameters for the snapshot group. The usage of snapshot group feature\nis restricted.\n</pre>\n\n<code>\noptional .google.cloud.compute.v1.SnapshotGroupParameters snapshot_group_parameters = 42252485;\n</code>"}
    :gcp.compute.v1/SnapshotGroupParameters]
   [:sourceConsistencyGroupPolicy
    {:optional true,
     :getter-doc
       "<pre>\nThe URL of the DiskConsistencyGroupPolicy for the group of disks to clone.\nThis may be a full or partial URL, such as:\n\n\n-\nhttps://www.googleapis.com/compute/v1/projects/project/regions/region/resourcePolicies/resourcePolicy\n\n-\nprojects/project/regions/region/resourcePolicies/resourcePolicy\n\n-\nregions/region/resourcePolicies/resourcePolicy\n</pre>\n\n<code>optional string source_consistency_group_policy = 19616093;</code>\n\n@return The sourceConsistencyGroupPolicy.",
     :setter-doc
       "<pre>\nThe URL of the DiskConsistencyGroupPolicy for the group of disks to clone.\nThis may be a full or partial URL, such as:\n\n\n-\nhttps://www.googleapis.com/compute/v1/projects/project/regions/region/resourcePolicies/resourcePolicy\n\n-\nprojects/project/regions/region/resourcePolicies/resourcePolicy\n\n-\nregions/region/resourcePolicies/resourcePolicy\n</pre>\n\n<code>optional string source_consistency_group_policy = 19616093;</code>\n\n@param value The sourceConsistencyGroupPolicy to set.\n@return This builder for chaining."}
    [:string {:gen/max 1}]]])

(global/include-registry! "gcp.compute.v1.BulkInsertDiskResource"
                          {:gcp.compute.v1/BulkInsertDiskResource schema})