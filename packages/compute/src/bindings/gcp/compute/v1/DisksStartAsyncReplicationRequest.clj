;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.compute.v1.DisksStartAsyncReplicationRequest
  {:doc
     "Protobuf type `google.cloud.compute.v1.DisksStartAsyncReplicationRequest`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.compute.v1.DisksStartAsyncReplicationRequest"
   :gcp.dev/certification
     {:base-seed 1798842829889
      :manifest "0d7d1630-c692-5ac3-a86c-a90a31a782c7"
      :passed-stages
        {:smoke 1798842829889 :standard 1798842829890 :stress 1798842829891}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:33:49.892946735Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let some? when])
  (:require [gcp.global :as global])
  (:import [com.google.cloud.compute.v1 DisksStartAsyncReplicationRequest
            DisksStartAsyncReplicationRequest$Builder]))

(declare from-edn to-edn)

(defn ^DisksStartAsyncReplicationRequest from-edn
  [arg]
  (global/strict! :gcp.compute.v1/DisksStartAsyncReplicationRequest
                  arg
                  :from-edn)
  (let [builder (DisksStartAsyncReplicationRequest/newBuilder)]
    (when (some? (get arg :asyncSecondaryDisk))
      (.setAsyncSecondaryDisk builder (get arg :asyncSecondaryDisk)))
    (.build builder)))

(defn to-edn
  [^DisksStartAsyncReplicationRequest arg]
  (when arg
    (let [res (cond-> {}
                (.hasAsyncSecondaryDisk arg) (assoc :asyncSecondaryDisk
                                               (.getAsyncSecondaryDisk arg)))]
      (global/strict! :gcp.compute.v1/DisksStartAsyncReplicationRequest
                      res
                      :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Protobuf type `google.cloud.compute.v1.DisksStartAsyncReplicationRequest`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.compute.v1/DisksStartAsyncReplicationRequest}
   [:asyncSecondaryDisk
    {:optional true,
     :doc
       "The secondary disk to start asynchronous replication to.\nYou can provide this as a partial or full URL to the resource. For example,\nthe following are valid values:\n\n-\nhttps://www.googleapis.com/compute/v1/projects/project/zones/zone/disks/disk\n\n-\nhttps://www.googleapis.com/compute/v1/projects/project/regions/region/disks/disk\n\n-\nprojects/project/zones/zone/disks/disk\n\n-\nprojects/project/regions/region/disks/disk\n\n-\nzones/zone/disks/disk\n\n-\nregions/region/disks/disk\n\n`optional string async_secondary_disk = 131645867;`"}
    [:string {:gen/max 1}]]])

(global/include-registry! "gcp.compute.v1.DisksStartAsyncReplicationRequest"
                          {:gcp.compute.v1/DisksStartAsyncReplicationRequest
                             schema})