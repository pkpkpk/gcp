;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.run.v2.TrafficTargetStatus
  {:doc
     "Represents the observed state of a single `TrafficTarget` entry.\n\nProtobuf type `google.cloud.run.v2.TrafficTargetStatus`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.run.v2.TrafficTargetStatus"
   :gcp.dev/certification
     {:base-seed 1798842882672
      :manifest "2ad371e3-8fca-5274-85f8-56b6923093d1"
      :passed-stages
        {:smoke 1798842882672 :standard 1798842882673 :stress 1798842882674}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:34:42.678279024Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get int let not= some->> some?
                   when])
  (:require [gcp.global :as global])
  (:import [com.google.cloud.run.v2 TrafficTargetAllocationType
            TrafficTargetStatus TrafficTargetStatus$Builder]))

(declare from-edn to-edn)

(defn ^TrafficTargetStatus from-edn
  [arg]
  (global/strict! :gcp.run.v2/TrafficTargetStatus arg :from-edn)
  (let [builder (TrafficTargetStatus/newBuilder)]
    (when (some? (get arg :percent))
      (.setPercent builder (int (get arg :percent))))
    (when (some? (get arg :revision))
      (.setRevision builder (get arg :revision)))
    (when (some? (get arg :tag)) (.setTag builder (get arg :tag)))
    (when (some? (get arg :type))
      (.setType builder (TrafficTargetAllocationType/valueOf (get arg :type))))
    (when (some? (get arg :uri)) (.setUri builder (get arg :uri)))
    (.build builder)))

(defn to-edn
  [^TrafficTargetStatus arg]
  (when arg
    (let [res (cond-> {}
                (.getPercent arg) (assoc :percent (.getPercent arg))
                (some->> (.getRevision arg)
                         (not= ""))
                  (assoc :revision (.getRevision arg))
                (some->> (.getTag arg)
                         (not= ""))
                  (assoc :tag (.getTag arg))
                (.getType arg) (assoc :type (.name (.getType arg)))
                (some->> (.getUri arg)
                         (not= ""))
                  (assoc :uri (.getUri arg)))]
      (global/strict! :gcp.run.v2/TrafficTargetStatus res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Represents the observed state of a single `TrafficTarget` entry.\n\nProtobuf type `google.cloud.run.v2.TrafficTargetStatus`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.run.v2/TrafficTargetStatus}
   [:percent
    {:optional true,
     :doc
       "Specifies percent of the traffic to this Revision.\n\n`int32 percent = 3;`"}
    :i32]
   [:revision
    {:optional true,
     :doc
       "Revision to which this traffic is sent.\n\n`string revision = 2 [(.google.api.resource_reference) = { ... }`"}
    [:string {:min 1, :gen/max 1}]]
   [:tag
    {:optional true,
     :doc
       "Indicates the string used in the URI to exclusively reference this target.\n\n`string tag = 4;`"}
    [:string {:min 1, :gen/max 1}]]
   [:type
    {:optional true,
     :doc
       "The allocation type for this traffic target.\n\n`.google.cloud.run.v2.TrafficTargetAllocationType type = 1;`"}
    [:enum {:closed true} "TRAFFIC_TARGET_ALLOCATION_TYPE_UNSPECIFIED"
     "TRAFFIC_TARGET_ALLOCATION_TYPE_LATEST"
     "TRAFFIC_TARGET_ALLOCATION_TYPE_REVISION"]]
   [:uri {:optional true, :doc "Displays the target URI.\n\n`string uri = 5;`"}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.run.v2.TrafficTargetStatus"
                          {:gcp.run.v2/TrafficTargetStatus schema})