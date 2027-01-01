;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.compute.v1.SnapshotGroupParameters
  {:doc
     "<pre>\n</pre>\n\nProtobuf type {@code google.cloud.compute.v1.SnapshotGroupParameters}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.compute.v1.SnapshotGroupParameters"
   :gcp.dev/certification
     {:base-seed 1798810102921
      :manifest "0d7d1630-c692-5ac3-a86c-a90a31a782c7"
      :passed-stages
        {:smoke 1798810102921 :standard 1798810102922 :stress 1798810102923}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T13:28:22.929245915Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let seq some? when])
  (:require [gcp.foreign.com.google.protobuf :as protobuf]
            [gcp.global :as global])
  (:import [com.google.cloud.compute.v1 SnapshotGroupParameters
            SnapshotGroupParameters$Builder]
           [com.google.protobuf ProtocolStringList]))

(declare from-edn to-edn)

(defn ^SnapshotGroupParameters from-edn
  [arg]
  (global/strict! :gcp.compute.v1/SnapshotGroupParameters arg :from-edn)
  (let [builder (SnapshotGroupParameters/newBuilder)]
    (when (seq (get arg :replicaZones))
      (.addAllReplicaZones builder (seq (get arg :replicaZones))))
    (when (some? (get arg :sourceSnapshotGroup))
      (.setSourceSnapshotGroup builder (get arg :sourceSnapshotGroup)))
    (when (some? (get arg :type)) (.setType builder (get arg :type)))
    (.build builder)))

(defn to-edn
  [^SnapshotGroupParameters arg]
  (when arg
    (let [res (cond-> {}
                (seq (.getReplicaZonesList arg))
                  (assoc :replicaZones
                    (protobuf/ProtocolStringList-to-edn (.getReplicaZonesList
                                                          arg)))
                (.hasSourceSnapshotGroup arg) (assoc :sourceSnapshotGroup
                                                (.getSourceSnapshotGroup arg))
                (.hasType arg) (assoc :type (.getType arg)))]
      (global/strict! :gcp.compute.v1/SnapshotGroupParameters res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\n</pre>\n\nProtobuf type {@code google.cloud.compute.v1.SnapshotGroupParameters}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.compute.v1/SnapshotGroupParameters}
   [:replicaZones
    {:optional true,
     :getter-doc
       "<pre>\nURLs of the zones where disks should be replicated to. Only applicable\nfor regional resources.\n</pre>\n\n<code>repeated string replica_zones = 48438272;</code>\n\n@return A list containing the replicaZones.",
     :setter-doc
       "<pre>\nURLs of the zones where disks should be replicated to. Only applicable\nfor regional resources.\n</pre>\n\n<code>repeated string replica_zones = 48438272;</code>\n\n@param values The replicaZones to add.\n@return This builder for chaining."}
    :gcp.foreign.com.google.protobuf/ProtocolStringList]
   [:sourceSnapshotGroup
    {:optional true,
     :getter-doc
       "<pre>\nThe source snapshot group used to create disks. You can provide this as a\npartial or full URL to the resource. For example, the following are valid\nvalues:\n\n\n- https://www.googleapis.com/compute/v1/projects/project/global/snapshotGroups/snapshotGroup\n- projects/project/global/snapshotGroups/snapshotGroup\n- global/snapshotGroups/snapshotGroup\n</pre>\n\n<code>optional string source_snapshot_group = 225130728;</code>\n\n@return The sourceSnapshotGroup.",
     :setter-doc
       "<pre>\nThe source snapshot group used to create disks. You can provide this as a\npartial or full URL to the resource. For example, the following are valid\nvalues:\n\n\n- https://www.googleapis.com/compute/v1/projects/project/global/snapshotGroups/snapshotGroup\n- projects/project/global/snapshotGroups/snapshotGroup\n- global/snapshotGroups/snapshotGroup\n</pre>\n\n<code>optional string source_snapshot_group = 225130728;</code>\n\n@param value The sourceSnapshotGroup to set.\n@return This builder for chaining."}
    [:string {:gen/max 1}]]
   [:type
    {:optional true,
     :getter-doc
       "<pre>\nURL of the disk type resource describing which disk type to use to create\ndisks. Provide this when creating the disk. For example:projects/project/zones/zone/diskTypes/pd-ssd. See Persistent disk\ntypes.\n</pre>\n\n<code>optional string type = 3575610;</code>\n\n@return The type.",
     :setter-doc
       "<pre>\nURL of the disk type resource describing which disk type to use to create\ndisks. Provide this when creating the disk. For example:projects/project/zones/zone/diskTypes/pd-ssd. See Persistent disk\ntypes.\n</pre>\n\n<code>optional string type = 3575610;</code>\n\n@param value The type to set.\n@return This builder for chaining."}
    [:string {:gen/max 1}]]])

(global/include-registry! "gcp.compute.v1.SnapshotGroupParameters"
                          {:gcp.compute.v1/SnapshotGroupParameters schema})