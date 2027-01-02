;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.compute.v1.DiskAsyncReplicationList
  {:doc "Protobuf type `google.cloud.compute.v1.DiskAsyncReplicationList`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.compute.v1.DiskAsyncReplicationList"
   :gcp.dev/certification
     {:base-seed 1798842825640
      :manifest "0d7d1630-c692-5ac3-a86c-a90a31a782c7"
      :passed-stages
        {:smoke 1798842825640 :standard 1798842825641 :stress 1798842825642}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:33:45.644765090Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let some? when])
  (:require [gcp.compute.v1.DiskAsyncReplication :as DiskAsyncReplication]
            [gcp.global :as global])
  (:import [com.google.cloud.compute.v1 DiskAsyncReplicationList
            DiskAsyncReplicationList$Builder]))

(declare from-edn to-edn)

(defn ^DiskAsyncReplicationList from-edn
  [arg]
  (global/strict! :gcp.compute.v1/DiskAsyncReplicationList arg :from-edn)
  (let [builder (DiskAsyncReplicationList/newBuilder)]
    (when (some? (get arg :asyncReplicationDisk))
      (.setAsyncReplicationDisk builder
                                (DiskAsyncReplication/from-edn
                                  (get arg :asyncReplicationDisk))))
    (.build builder)))

(defn to-edn
  [^DiskAsyncReplicationList arg]
  (when arg
    (let [res (cond-> {}
                (.hasAsyncReplicationDisk arg) (assoc :asyncReplicationDisk
                                                 (DiskAsyncReplication/to-edn
                                                   (.getAsyncReplicationDisk
                                                     arg))))]
      (global/strict! :gcp.compute.v1/DiskAsyncReplicationList res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc "Protobuf type `google.cloud.compute.v1.DiskAsyncReplicationList`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.compute.v1/DiskAsyncReplicationList}
   [:asyncReplicationDisk
    {:optional true,
     :doc
       "`optional .google.cloud.compute.v1.DiskAsyncReplication async_replication_disk = 231794067;`"}
    :gcp.compute.v1/DiskAsyncReplication]])

(global/include-registry! "gcp.compute.v1.DiskAsyncReplicationList"
                          {:gcp.compute.v1/DiskAsyncReplicationList schema})