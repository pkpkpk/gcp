;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.compute.v1.InstantSnapshotGroupParameters
  {:doc "Protobuf type `google.cloud.compute.v1.InstantSnapshotGroupParameters`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.compute.v1.InstantSnapshotGroupParameters"
   :gcp.dev/certification
     {:base-seed 1798842829461
      :manifest "0d7d1630-c692-5ac3-a86c-a90a31a782c7"
      :passed-stages
        {:smoke 1798842829461 :standard 1798842829462 :stress 1798842829463}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:33:49.463526838Z"}}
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
      "Protobuf type `google.cloud.compute.v1.InstantSnapshotGroupParameters`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.compute.v1/InstantSnapshotGroupParameters}
   [:sourceInstantSnapshotGroup
    {:optional true,
     :doc
       "The source instant snapshot group used to create disks. You can provide\nthis as a partial or full URL to the resource. For example, the following\nare valid values:\n\n- https://www.googleapis.com/compute/v1/projects/project/zones/zone/instantSnapshotGroups/instantSnapshotGroup\n- projects/project/zones/zone/instantSnapshotGroups/instantSnapshotGroup\n- zones/zone/instantSnapshotGroups/instantSnapshotGroup\n\n`optional string source_instant_snapshot_group = 525991686;`"}
    [:string {:gen/max 1}]]])

(global/include-registry! "gcp.compute.v1.InstantSnapshotGroupParameters"
                          {:gcp.compute.v1/InstantSnapshotGroupParameters
                             schema})