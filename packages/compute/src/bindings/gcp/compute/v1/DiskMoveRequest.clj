;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.compute.v1.DiskMoveRequest
  {:doc "Protobuf type `google.cloud.compute.v1.DiskMoveRequest`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.compute.v1.DiskMoveRequest"
   :gcp.dev/certification
     {:base-seed 1798842825350
      :manifest "0d7d1630-c692-5ac3-a86c-a90a31a782c7"
      :passed-stages
        {:smoke 1798842825350 :standard 1798842825351 :stress 1798842825352}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:33:45.354398509Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let some? when])
  (:require [gcp.global :as global])
  (:import [com.google.cloud.compute.v1 DiskMoveRequest
            DiskMoveRequest$Builder]))

(declare from-edn to-edn)

(defn ^DiskMoveRequest from-edn
  [arg]
  (global/strict! :gcp.compute.v1/DiskMoveRequest arg :from-edn)
  (let [builder (DiskMoveRequest/newBuilder)]
    (when (some? (get arg :destinationZone))
      (.setDestinationZone builder (get arg :destinationZone)))
    (when (some? (get arg :targetDisk))
      (.setTargetDisk builder (get arg :targetDisk)))
    (.build builder)))

(defn to-edn
  [^DiskMoveRequest arg]
  (when arg
    (let [res (cond-> {}
                (.hasDestinationZone arg) (assoc :destinationZone
                                            (.getDestinationZone arg))
                (.hasTargetDisk arg) (assoc :targetDisk (.getTargetDisk arg)))]
      (global/strict! :gcp.compute.v1/DiskMoveRequest res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc "Protobuf type `google.cloud.compute.v1.DiskMoveRequest`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.compute.v1/DiskMoveRequest}
   [:destinationZone
    {:optional true,
     :doc
       "The URL of the destination zone to move the disk. This can be a full or\npartial URL. For example, the following are all valid URLs to a zone:\n\n- https://www.googleapis.com/compute/v1/projects/project/zones/zone\n- projects/project/zones/zone\n- zones/zone\n\n`optional string destination_zone = 131854653;`"}
    [:string {:gen/max 1}]]
   [:targetDisk
    {:optional true,
     :doc
       "The URL of the target disk to move. This can be a full or partial URL.\nFor example, the following are all valid URLs to a disk:\n\n- https://www.googleapis.com/compute/v1/projects/project/zones/zone/disks/disk\n- projects/project/zones/zone/disks/disk\n- zones/zone/disks/disk\n\n`optional string target_disk = 62433163;`"}
    [:string {:gen/max 1}]]])

(global/include-registry! "gcp.compute.v1.DiskMoveRequest"
                          {:gcp.compute.v1/DiskMoveRequest schema})