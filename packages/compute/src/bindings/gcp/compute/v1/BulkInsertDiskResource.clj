;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.compute.v1.BulkInsertDiskResource
  {:doc
     "A transient resource used in compute.disks.bulkInsert and\ncompute.regionDisks.bulkInsert. It is only used to process\nrequests and is not persisted.\n\nProtobuf type `google.cloud.compute.v1.BulkInsertDiskResource`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.compute.v1.BulkInsertDiskResource"
   :gcp.dev/certification
     {:base-seed 1798842829536
      :manifest "0d7d1630-c692-5ac3-a86c-a90a31a782c7"
      :passed-stages
        {:smoke 1798842829536 :standard 1798842829537 :stress 1798842829538}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:33:49.546276258Z"}}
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
      "A transient resource used in compute.disks.bulkInsert and\ncompute.regionDisks.bulkInsert. It is only used to process\nrequests and is not persisted.\n\nProtobuf type `google.cloud.compute.v1.BulkInsertDiskResource`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.compute.v1/BulkInsertDiskResource}
   [:instantSnapshotGroupParameters
    {:optional true,
     :doc
       "The parameters for the instant snapshot group.\n\n`optional .google.cloud.compute.v1.InstantSnapshotGroupParameters instant_snapshot_group_parameters = 17051623;`"}
    :gcp.compute.v1/InstantSnapshotGroupParameters]
   [:snapshotGroupParameters
    {:optional true,
     :doc
       "The parameters for the snapshot group. The usage of snapshot group feature\nis restricted.\n\n`optional .google.cloud.compute.v1.SnapshotGroupParameters snapshot_group_parameters = 42252485;`"}
    :gcp.compute.v1/SnapshotGroupParameters]
   [:sourceConsistencyGroupPolicy
    {:optional true,
     :doc
       "The URL of the DiskConsistencyGroupPolicy for the group of disks to clone.\nThis may be a full or partial URL, such as:\n\n-\nhttps://www.googleapis.com/compute/v1/projects/project/regions/region/resourcePolicies/resourcePolicy\n\n-\nprojects/project/regions/region/resourcePolicies/resourcePolicy\n\n-\nregions/region/resourcePolicies/resourcePolicy\n\n`optional string source_consistency_group_policy = 19616093;`"}
    [:string {:gen/max 1}]]])

(global/include-registry! "gcp.compute.v1.BulkInsertDiskResource"
                          {:gcp.compute.v1/BulkInsertDiskResource schema})