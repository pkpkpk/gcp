;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.compute.v1.DisksStopGroupAsyncReplicationResource
  {:doc
     "<pre>\nA transient resource used in compute.disks.stopGroupAsyncReplication and\ncompute.regionDisks.stopGroupAsyncReplication. It is only used to process\nrequests and is not persisted.\n</pre>\n\nProtobuf type {@code google.cloud.compute.v1.DisksStopGroupAsyncReplicationResource}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.compute.v1.DisksStopGroupAsyncReplicationResource"
   :gcp.dev/certification
     {:base-seed 1798810102092
      :manifest "0d7d1630-c692-5ac3-a86c-a90a31a782c7"
      :passed-stages
        {:smoke 1798810102092 :standard 1798810102093 :stress 1798810102094}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T13:28:22.095258633Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let some? when])
  (:require [gcp.global :as global])
  (:import [com.google.cloud.compute.v1 DisksStopGroupAsyncReplicationResource
            DisksStopGroupAsyncReplicationResource$Builder]))

(declare from-edn to-edn)

(defn ^DisksStopGroupAsyncReplicationResource from-edn
  [arg]
  (global/strict! :gcp.compute.v1/DisksStopGroupAsyncReplicationResource
                  arg
                  :from-edn)
  (let [builder (DisksStopGroupAsyncReplicationResource/newBuilder)]
    (when (some? (get arg :resourcePolicy))
      (.setResourcePolicy builder (get arg :resourcePolicy)))
    (.build builder)))

(defn to-edn
  [^DisksStopGroupAsyncReplicationResource arg]
  (when arg
    (let [res (cond-> {}
                (.hasResourcePolicy arg) (assoc :resourcePolicy
                                           (.getResourcePolicy arg)))]
      (global/strict! :gcp.compute.v1/DisksStopGroupAsyncReplicationResource
                      res
                      :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nA transient resource used in compute.disks.stopGroupAsyncReplication and\ncompute.regionDisks.stopGroupAsyncReplication. It is only used to process\nrequests and is not persisted.\n</pre>\n\nProtobuf type {@code google.cloud.compute.v1.DisksStopGroupAsyncReplicationResource}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.compute.v1/DisksStopGroupAsyncReplicationResource}
   [:resourcePolicy
    {:optional true,
     :getter-doc
       "<pre>\nThe URL of the DiskConsistencyGroupPolicy for the group of disks to stop.\nThis may be a full or partial URL, such as:\n\n\n-\nhttps://www.googleapis.com/compute/v1/projects/project/regions/region/resourcePolicies/resourcePolicy\n\n-\nprojects/project/regions/region/resourcePolicies/resourcePolicy\n\n-\nregions/region/resourcePolicies/resourcePolicy\n</pre>\n\n<code>optional string resource_policy = 159240835;</code>\n\n@return The resourcePolicy.",
     :setter-doc
       "<pre>\nThe URL of the DiskConsistencyGroupPolicy for the group of disks to stop.\nThis may be a full or partial URL, such as:\n\n\n-\nhttps://www.googleapis.com/compute/v1/projects/project/regions/region/resourcePolicies/resourcePolicy\n\n-\nprojects/project/regions/region/resourcePolicies/resourcePolicy\n\n-\nregions/region/resourcePolicies/resourcePolicy\n</pre>\n\n<code>optional string resource_policy = 159240835;</code>\n\n@param value The resourcePolicy to set.\n@return This builder for chaining."}
    [:string {:gen/max 1}]]])

(global/include-registry!
  "gcp.compute.v1.DisksStopGroupAsyncReplicationResource"
  {:gcp.compute.v1/DisksStopGroupAsyncReplicationResource schema})