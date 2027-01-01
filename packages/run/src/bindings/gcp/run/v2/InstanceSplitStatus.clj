;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.run.v2.InstanceSplitStatus
  {:doc
     "<pre>\nRepresents the observed state of a single `InstanceSplit` entry.\n</pre>\n\nProtobuf type {@code google.cloud.run.v2.InstanceSplitStatus}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.run.v2.InstanceSplitStatus"
   :gcp.dev/certification
     {:base-seed 1798637210085
      :manifest "2ad371e3-8fca-5274-85f8-56b6923093d1"
      :passed-stages
        {:smoke 1798637210085 :standard 1798637210086 :stress 1798637210087}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:26:50.089957873Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get int let not= some->> some?
                   when])
  (:require [gcp.global :as global])
  (:import [com.google.cloud.run.v2 InstanceSplitAllocationType
            InstanceSplitStatus InstanceSplitStatus$Builder]))

(declare from-edn to-edn)

(defn ^InstanceSplitStatus from-edn
  [arg]
  (global/strict! :gcp.run.v2/InstanceSplitStatus arg :from-edn)
  (let [builder (InstanceSplitStatus/newBuilder)]
    (when (some? (get arg :percent))
      (.setPercent builder (int (get arg :percent))))
    (when (some? (get arg :revision))
      (.setRevision builder (get arg :revision)))
    (when (some? (get arg :type))
      (.setType builder (InstanceSplitAllocationType/valueOf (get arg :type))))
    (.build builder)))

(defn to-edn
  [^InstanceSplitStatus arg]
  (when arg
    (let [res (cond-> {}
                (.getPercent arg) (assoc :percent (.getPercent arg))
                (some->> (.getRevision arg)
                         (not= ""))
                  (assoc :revision (.getRevision arg))
                (.getType arg) (assoc :type (.name (.getType arg))))]
      (global/strict! :gcp.run.v2/InstanceSplitStatus res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nRepresents the observed state of a single `InstanceSplit` entry.\n</pre>\n\nProtobuf type {@code google.cloud.run.v2.InstanceSplitStatus}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.run.v2/InstanceSplitStatus}
   [:percent
    {:optional true,
     :getter-doc
       "<pre>\nSpecifies percent of the instance split to this Revision.\n</pre>\n\n<code>int32 percent = 3;</code>\n\n@return The percent.",
     :setter-doc
       "<pre>\nSpecifies percent of the instance split to this Revision.\n</pre>\n\n<code>int32 percent = 3;</code>\n\n@param value The percent to set.\n@return This builder for chaining."}
    :i32]
   [:revision
    {:optional true,
     :getter-doc
       "<pre>\nRevision to which this instance split is assigned.\n</pre>\n\n<code>string revision = 2 [(.google.api.resource_reference) = { ... }</code>\n\n@return The revision.",
     :setter-doc
       "<pre>\nRevision to which this instance split is assigned.\n</pre>\n\n<code>string revision = 2 [(.google.api.resource_reference) = { ... }</code>\n\n@param value The revision to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]
   [:type
    {:optional true,
     :getter-doc
       "<pre>\nThe allocation type for this instance split.\n</pre>\n\n<code>.google.cloud.run.v2.InstanceSplitAllocationType type = 1;</code>\n\n@return The type.",
     :setter-doc
       "<pre>\nThe allocation type for this instance split.\n</pre>\n\n<code>.google.cloud.run.v2.InstanceSplitAllocationType type = 1;</code>\n\n@param value The type to set.\n@return This builder for chaining."}
    [:enum {:closed true} "INSTANCE_SPLIT_ALLOCATION_TYPE_UNSPECIFIED"
     "INSTANCE_SPLIT_ALLOCATION_TYPE_LATEST"
     "INSTANCE_SPLIT_ALLOCATION_TYPE_REVISION"]]])

(global/include-registry! "gcp.run.v2.InstanceSplitStatus"
                          {:gcp.run.v2/InstanceSplitStatus schema})