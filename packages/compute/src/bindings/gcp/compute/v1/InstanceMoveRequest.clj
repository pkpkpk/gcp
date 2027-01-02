;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.compute.v1.InstanceMoveRequest
  {:doc "Protobuf type `google.cloud.compute.v1.InstanceMoveRequest`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.compute.v1.InstanceMoveRequest"
   :gcp.dev/certification
     {:base-seed 1798842831404
      :manifest "0d7d1630-c692-5ac3-a86c-a90a31a782c7"
      :passed-stages
        {:smoke 1798842831404 :standard 1798842831405 :stress 1798842831406}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:33:51.407502804Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let some? when])
  (:require [gcp.global :as global])
  (:import [com.google.cloud.compute.v1 InstanceMoveRequest
            InstanceMoveRequest$Builder]))

(declare from-edn to-edn)

(defn ^InstanceMoveRequest from-edn
  [arg]
  (global/strict! :gcp.compute.v1/InstanceMoveRequest arg :from-edn)
  (let [builder (InstanceMoveRequest/newBuilder)]
    (when (some? (get arg :destinationZone))
      (.setDestinationZone builder (get arg :destinationZone)))
    (when (some? (get arg :targetInstance))
      (.setTargetInstance builder (get arg :targetInstance)))
    (.build builder)))

(defn to-edn
  [^InstanceMoveRequest arg]
  (when arg
    (let [res (cond-> {}
                (.hasDestinationZone arg) (assoc :destinationZone
                                            (.getDestinationZone arg))
                (.hasTargetInstance arg) (assoc :targetInstance
                                           (.getTargetInstance arg)))]
      (global/strict! :gcp.compute.v1/InstanceMoveRequest res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc "Protobuf type `google.cloud.compute.v1.InstanceMoveRequest`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.compute.v1/InstanceMoveRequest}
   [:destinationZone
    {:optional true,
     :doc
       "The URL of the destination zone to move the instance. This can be a full or\npartial URL. For example, the following are all valid URLs to a zone:\n\n- https://www.googleapis.com/compute/v1/projects/project/zones/zone\n- projects/project/zones/zone\n- zones/zone\n\n`optional string destination_zone = 131854653;`"}
    [:string {:gen/max 1}]]
   [:targetInstance
    {:optional true,
     :doc
       "The URL of the target instance to move. This can be a full or partial URL.\nFor example, the following are all valid URLs to an instance:\n\n- https://www.googleapis.com/compute/v1/projects/project/zones/zone/instances/instance\n- projects/project/zones/zone/instances/instance\n- zones/zone/instances/instance\n\n`optional string target_instance = 289769347;`"}
    [:string {:gen/max 1}]]])

(global/include-registry! "gcp.compute.v1.InstanceMoveRequest"
                          {:gcp.compute.v1/InstanceMoveRequest schema})