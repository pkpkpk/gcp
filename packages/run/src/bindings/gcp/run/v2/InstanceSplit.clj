;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.run.v2.InstanceSplit
  {:doc
     "Holds a single instance split entry for the Worker. Allocations can be done\nto a specific Revision name, or pointing to the latest Ready Revision.\n\nProtobuf type `google.cloud.run.v2.InstanceSplit`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.run.v2.InstanceSplit"
   :gcp.dev/certification
     {:base-seed 1798842884665
      :manifest "2ad371e3-8fca-5274-85f8-56b6923093d1"
      :passed-stages
        {:smoke 1798842884665 :standard 1798842884666 :stress 1798842884667}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:34:44.670466873Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get int let not= some->> some?
                   when])
  (:require [gcp.global :as global])
  (:import [com.google.cloud.run.v2 InstanceSplit InstanceSplit$Builder
            InstanceSplitAllocationType]))

(declare from-edn to-edn)

(defn ^InstanceSplit from-edn
  [arg]
  (global/strict! :gcp.run.v2/InstanceSplit arg :from-edn)
  (let [builder (InstanceSplit/newBuilder)]
    (when (some? (get arg :percent))
      (.setPercent builder (int (get arg :percent))))
    (when (some? (get arg :revision))
      (.setRevision builder (get arg :revision)))
    (when (some? (get arg :type))
      (.setType builder (InstanceSplitAllocationType/valueOf (get arg :type))))
    (.build builder)))

(defn to-edn
  [^InstanceSplit arg]
  (when arg
    (let [res (cond-> {}
                (.getPercent arg) (assoc :percent (.getPercent arg))
                (some->> (.getRevision arg)
                         (not= ""))
                  (assoc :revision (.getRevision arg))
                (.getType arg) (assoc :type (.name (.getType arg))))]
      (global/strict! :gcp.run.v2/InstanceSplit res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Holds a single instance split entry for the Worker. Allocations can be done\nto a specific Revision name, or pointing to the latest Ready Revision.\n\nProtobuf type `google.cloud.run.v2.InstanceSplit`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.run.v2/InstanceSplit}
   [:percent
    {:optional true,
     :doc
       "Specifies percent of the instance split to this Revision.\nThis defaults to zero if unspecified.\n\n`int32 percent = 3;`"}
    :i32]
   [:revision
    {:optional true,
     :doc
       "Revision to which to assign this portion of instances, if split allocation\nis by revision.\n\n`string revision = 2 [(.google.api.resource_reference) = { ... }`"}
    [:string {:min 1, :gen/max 1}]]
   [:type
    {:optional true,
     :doc
       "The allocation type for this instance split.\n\n`.google.cloud.run.v2.InstanceSplitAllocationType type = 1;`"}
    [:enum {:closed true} "INSTANCE_SPLIT_ALLOCATION_TYPE_UNSPECIFIED"
     "INSTANCE_SPLIT_ALLOCATION_TYPE_LATEST"
     "INSTANCE_SPLIT_ALLOCATION_TYPE_REVISION"]]])

(global/include-registry! "gcp.run.v2.InstanceSplit"
                          {:gcp.run.v2/InstanceSplit schema})