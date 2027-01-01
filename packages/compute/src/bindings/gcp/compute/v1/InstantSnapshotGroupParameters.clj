;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.compute.v1.InstantSnapshotGroupParameters
  {:doc
     "<pre>\n</pre>\n\nProtobuf type {@code google.cloud.compute.v1.InstantSnapshotGroupParameters}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.compute.v1.InstantSnapshotGroupParameters"
   :gcp.dev/certification
     {:base-seed 1798810102889
      :manifest "0d7d1630-c692-5ac3-a86c-a90a31a782c7"
      :passed-stages
        {:smoke 1798810102889 :standard 1798810102890 :stress 1798810102891}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T13:28:22.892454193Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let some? when])
  (:require [gcp.global :as global])
  (:import [com.google.cloud.compute.v1 InstantSnapshotGroupParameters
            InstantSnapshotGroupParameters$Builder]))

(declare from-edn to-edn)

(defn ^InstantSnapshotGroupParameters from-edn
  [arg]
  (global/strict! :gcp.compute.v1/InstantSnapshotGroupParameters arg :from-edn)
  (let [builder (InstantSnapshotGroupParameters/newBuilder)]
    (when (some? (get arg :sourceInstantSnapshotGroup))
      (.setSourceInstantSnapshotGroup builder
                                      (get arg :sourceInstantSnapshotGroup)))
    (.build builder)))

(defn to-edn
  [^InstantSnapshotGroupParameters arg]
  (when arg
    (let [res (cond-> {}
                (.hasSourceInstantSnapshotGroup arg)
                  (assoc :sourceInstantSnapshotGroup
                    (.getSourceInstantSnapshotGroup arg)))]
      (global/strict! :gcp.compute.v1/InstantSnapshotGroupParameters
                      res
                      :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\n</pre>\n\nProtobuf type {@code google.cloud.compute.v1.InstantSnapshotGroupParameters}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.compute.v1/InstantSnapshotGroupParameters}
   [:sourceInstantSnapshotGroup
    {:optional true,
     :getter-doc
       "<pre>\nThe source instant snapshot group used to create disks. You can provide\nthis as a partial or full URL to the resource. For example, the following\nare valid values:\n\n\n- https://www.googleapis.com/compute/v1/projects/project/zones/zone/instantSnapshotGroups/instantSnapshotGroup\n- projects/project/zones/zone/instantSnapshotGroups/instantSnapshotGroup\n- zones/zone/instantSnapshotGroups/instantSnapshotGroup\n</pre>\n\n<code>optional string source_instant_snapshot_group = 525991686;</code>\n\n@return The sourceInstantSnapshotGroup.",
     :setter-doc
       "<pre>\nThe source instant snapshot group used to create disks. You can provide\nthis as a partial or full URL to the resource. For example, the following\nare valid values:\n\n\n- https://www.googleapis.com/compute/v1/projects/project/zones/zone/instantSnapshotGroups/instantSnapshotGroup\n- projects/project/zones/zone/instantSnapshotGroups/instantSnapshotGroup\n- zones/zone/instantSnapshotGroups/instantSnapshotGroup\n</pre>\n\n<code>optional string source_instant_snapshot_group = 525991686;</code>\n\n@param value The sourceInstantSnapshotGroup to set.\n@return This builder for chaining."}
    [:string {:gen/max 1}]]])

(global/include-registry! "gcp.compute.v1.InstantSnapshotGroupParameters"
                          {:gcp.compute.v1/InstantSnapshotGroupParameters
                             schema})