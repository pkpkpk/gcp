;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.run.v2.TrafficTarget
  {:doc
     "Holds a single traffic routing entry for the Service. Allocations can be done\nto a specific Revision name, or pointing to the latest Ready Revision.\n\nProtobuf type `google.cloud.run.v2.TrafficTarget`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.run.v2.TrafficTarget"
   :gcp.dev/certification
     {:base-seed 1798842882632
      :manifest "2ad371e3-8fca-5274-85f8-56b6923093d1"
      :passed-stages
        {:smoke 1798842882632 :standard 1798842882633 :stress 1798842882634}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:34:42.637954299Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get int let not= some->> some?
                   when])
  (:require [gcp.global :as global])
  (:import [com.google.cloud.run.v2 TrafficTarget TrafficTarget$Builder
            TrafficTargetAllocationType]))

(declare from-edn to-edn)

(defn ^TrafficTarget from-edn
  [arg]
  (global/strict! :gcp.run.v2/TrafficTarget arg :from-edn)
  (let [builder (TrafficTarget/newBuilder)]
    (when (some? (get arg :percent))
      (.setPercent builder (int (get arg :percent))))
    (when (some? (get arg :revision))
      (.setRevision builder (get arg :revision)))
    (when (some? (get arg :tag)) (.setTag builder (get arg :tag)))
    (when (some? (get arg :type))
      (.setType builder (TrafficTargetAllocationType/valueOf (get arg :type))))
    (.build builder)))

(defn to-edn
  [^TrafficTarget arg]
  (when arg
    (let [res (cond-> {}
                (.getPercent arg) (assoc :percent (.getPercent arg))
                (some->> (.getRevision arg)
                         (not= ""))
                  (assoc :revision (.getRevision arg))
                (some->> (.getTag arg)
                         (not= ""))
                  (assoc :tag (.getTag arg))
                (.getType arg) (assoc :type (.name (.getType arg))))]
      (global/strict! :gcp.run.v2/TrafficTarget res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Holds a single traffic routing entry for the Service. Allocations can be done\nto a specific Revision name, or pointing to the latest Ready Revision.\n\nProtobuf type `google.cloud.run.v2.TrafficTarget`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.run.v2/TrafficTarget}
   [:percent
    {:optional true,
     :doc
       "Specifies percent of the traffic to this Revision.\nThis defaults to zero if unspecified.\n\n`int32 percent = 3;`"}
    :i32]
   [:revision
    {:optional true,
     :doc
       "Revision to which to send this portion of traffic, if traffic allocation is\nby revision.\n\n`string revision = 2 [(.google.api.resource_reference) = { ... }`"}
    [:string {:min 1, :gen/max 1}]]
   [:tag
    {:optional true,
     :doc
       "Indicates a string to be part of the URI to exclusively reference this\ntarget.\n\n`string tag = 4;`"}
    [:string {:min 1, :gen/max 1}]]
   [:type
    {:optional true,
     :doc
       "The allocation type for this traffic target.\n\n`.google.cloud.run.v2.TrafficTargetAllocationType type = 1;`"}
    [:enum {:closed true} "TRAFFIC_TARGET_ALLOCATION_TYPE_UNSPECIFIED"
     "TRAFFIC_TARGET_ALLOCATION_TYPE_LATEST"
     "TRAFFIC_TARGET_ALLOCATION_TYPE_REVISION"]]])

(global/include-registry! "gcp.run.v2.TrafficTarget"
                          {:gcp.run.v2/TrafficTarget schema})