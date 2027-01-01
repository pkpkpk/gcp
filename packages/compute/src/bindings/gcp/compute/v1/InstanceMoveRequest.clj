;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.compute.v1.InstanceMoveRequest
  {:doc
     "<pre>\n</pre>\n\nProtobuf type {@code google.cloud.compute.v1.InstanceMoveRequest}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.compute.v1.InstanceMoveRequest"
   :gcp.dev/certification
     {:base-seed 1798810104648
      :manifest "0d7d1630-c692-5ac3-a86c-a90a31a782c7"
      :passed-stages
        {:smoke 1798810104648 :standard 1798810104649 :stress 1798810104650}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T13:28:24.652391704Z"}}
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
    :doc
      "<pre>\n</pre>\n\nProtobuf type {@code google.cloud.compute.v1.InstanceMoveRequest}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.compute.v1/InstanceMoveRequest}
   [:destinationZone
    {:optional true,
     :getter-doc
       "<pre>\nThe URL of the destination zone to move the instance. This can be a full or\npartial URL. For example, the following are all valid URLs to a zone:\n\n- https://www.googleapis.com/compute/v1/projects/project/zones/zone\n- projects/project/zones/zone\n- zones/zone\n</pre>\n\n<code>optional string destination_zone = 131854653;</code>\n\n@return The destinationZone.",
     :setter-doc
       "<pre>\nThe URL of the destination zone to move the instance. This can be a full or\npartial URL. For example, the following are all valid URLs to a zone:\n\n- https://www.googleapis.com/compute/v1/projects/project/zones/zone\n- projects/project/zones/zone\n- zones/zone\n</pre>\n\n<code>optional string destination_zone = 131854653;</code>\n\n@param value The destinationZone to set.\n@return This builder for chaining."}
    [:string {:gen/max 1}]]
   [:targetInstance
    {:optional true,
     :getter-doc
       "<pre>\nThe URL of the target instance to move. This can be a full or partial URL.\nFor example, the following are all valid URLs to an instance:\n\n- https://www.googleapis.com/compute/v1/projects/project/zones/zone/instances/instance\n- projects/project/zones/zone/instances/instance\n- zones/zone/instances/instance\n</pre>\n\n<code>optional string target_instance = 289769347;</code>\n\n@return The targetInstance.",
     :setter-doc
       "<pre>\nThe URL of the target instance to move. This can be a full or partial URL.\nFor example, the following are all valid URLs to an instance:\n\n- https://www.googleapis.com/compute/v1/projects/project/zones/zone/instances/instance\n- projects/project/zones/zone/instances/instance\n- zones/zone/instances/instance\n</pre>\n\n<code>optional string target_instance = 289769347;</code>\n\n@param value The targetInstance to set.\n@return This builder for chaining."}
    [:string {:gen/max 1}]]])

(global/include-registry! "gcp.compute.v1.InstanceMoveRequest"
                          {:gcp.compute.v1/InstanceMoveRequest schema})