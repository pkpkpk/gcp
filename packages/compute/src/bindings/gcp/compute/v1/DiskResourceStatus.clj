;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.compute.v1.DiskResourceStatus
  {:doc
     "<pre>\n</pre>\n\nProtobuf type {@code google.cloud.compute.v1.DiskResourceStatus}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.compute.v1.DiskResourceStatus"
   :gcp.dev/certification
     {:base-seed 1798810099378
      :manifest "0d7d1630-c692-5ac3-a86c-a90a31a782c7"
      :passed-stages
        {:smoke 1798810099378 :standard 1798810099379 :stress 1798810099380}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T13:28:19.387533687Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let seq simple-keyword? some?
                   when])
  (:require [gcp.compute.v1.DiskResourceStatusAsyncReplicationStatus :as
             DiskResourceStatusAsyncReplicationStatus]
            [gcp.global :as global])
  (:import [com.google.cloud.compute.v1 DiskResourceStatus
            DiskResourceStatus$Builder]))

(declare from-edn to-edn)

(defn ^DiskResourceStatus from-edn
  [arg]
  (global/strict! :gcp.compute.v1/DiskResourceStatus arg :from-edn)
  (let [builder (DiskResourceStatus/newBuilder)]
    (when (some? (get arg :asyncPrimaryDisk))
      (.setAsyncPrimaryDisk builder
                            (DiskResourceStatusAsyncReplicationStatus/from-edn
                              (get arg :asyncPrimaryDisk))))
    (when (seq (get arg :asyncSecondaryDisks))
      (.putAllAsyncSecondaryDisks
        builder
        (global/stringify-keys
          (get arg :asyncSecondaryDisks)
          DiskResourceStatusAsyncReplicationStatus/from-edn)))
    (.build builder)))

(defn to-edn
  [^DiskResourceStatus arg]
  (when arg
    (let [res (cond-> {}
                (.hasAsyncPrimaryDisk arg)
                  (assoc :asyncPrimaryDisk
                    (DiskResourceStatusAsyncReplicationStatus/to-edn
                      (.getAsyncPrimaryDisk arg)))
                (seq (.getAsyncSecondaryDisksMap arg))
                  (assoc :asyncSecondaryDisks
                    (global/keywordize-keys
                      (.getAsyncSecondaryDisksMap arg)
                      DiskResourceStatusAsyncReplicationStatus/to-edn)))]
      (global/strict! :gcp.compute.v1/DiskResourceStatus res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\n</pre>\n\nProtobuf type {@code google.cloud.compute.v1.DiskResourceStatus}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.compute.v1/DiskResourceStatus}
   [:asyncPrimaryDisk
    {:optional true,
     :getter-doc
       "<code>\noptional .google.cloud.compute.v1.DiskResourceStatusAsyncReplicationStatus async_primary_disk = 180517533;\n</code>\n\n@return The asyncPrimaryDisk.",
     :setter-doc
       "<code>\noptional .google.cloud.compute.v1.DiskResourceStatusAsyncReplicationStatus async_primary_disk = 180517533;\n</code>"}
    :gcp.compute.v1/DiskResourceStatusAsyncReplicationStatus]
   [:asyncSecondaryDisks
    {:optional true,
     :getter-doc
       "<pre>\nKey: disk, value: AsyncReplicationStatus message\n</pre>\n\n<code>\nmap&lt;string, .google.cloud.compute.v1.DiskResourceStatusAsyncReplicationStatus&gt; async_secondary_disks = 322925608;\n</code>",
     :setter-doc
       "<pre>\nKey: disk, value: AsyncReplicationStatus message\n</pre>\n\n<code>\nmap&lt;string, .google.cloud.compute.v1.DiskResourceStatusAsyncReplicationStatus&gt; async_secondary_disks = 322925608;\n</code>"}
    [:map-of [:or simple-keyword? [:string {:min 1}]]
     :gcp.compute.v1/DiskResourceStatusAsyncReplicationStatus]]])

(global/include-registry! "gcp.compute.v1.DiskResourceStatus"
                          {:gcp.compute.v1/DiskResourceStatus schema})