;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.run.v2.TrafficTargetStatus
  {:doc
     "<pre>\nRepresents the observed state of a single `TrafficTarget` entry.\n</pre>\n\nProtobuf type {@code google.cloud.run.v2.TrafficTargetStatus}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.run.v2.TrafficTargetStatus"
   :gcp.dev/certification
     {:base-seed 1798637207974
      :manifest "2ad371e3-8fca-5274-85f8-56b6923093d1"
      :passed-stages
        {:smoke 1798637207974 :standard 1798637207975 :stress 1798637207976}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:26:47.979647860Z"}}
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
      "<pre>\nRepresents the observed state of a single `TrafficTarget` entry.\n</pre>\n\nProtobuf type {@code google.cloud.run.v2.TrafficTargetStatus}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.run.v2/TrafficTargetStatus}
   [:percent
    {:optional true,
     :getter-doc
       "<pre>\nSpecifies percent of the traffic to this Revision.\n</pre>\n\n<code>int32 percent = 3;</code>\n\n@return The percent.",
     :setter-doc
       "<pre>\nSpecifies percent of the traffic to this Revision.\n</pre>\n\n<code>int32 percent = 3;</code>\n\n@param value The percent to set.\n@return This builder for chaining."}
    :i32]
   [:revision
    {:optional true,
     :getter-doc
       "<pre>\nRevision to which this traffic is sent.\n</pre>\n\n<code>string revision = 2 [(.google.api.resource_reference) = { ... }</code>\n\n@return The revision.",
     :setter-doc
       "<pre>\nRevision to which this traffic is sent.\n</pre>\n\n<code>string revision = 2 [(.google.api.resource_reference) = { ... }</code>\n\n@param value The revision to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]
   [:tag
    {:optional true,
     :getter-doc
       "<pre>\nIndicates the string used in the URI to exclusively reference this target.\n</pre>\n\n<code>string tag = 4;</code>\n\n@return The tag.",
     :setter-doc
       "<pre>\nIndicates the string used in the URI to exclusively reference this target.\n</pre>\n\n<code>string tag = 4;</code>\n\n@param value The tag to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]
   [:type
    {:optional true,
     :getter-doc
       "<pre>\nThe allocation type for this traffic target.\n</pre>\n\n<code>.google.cloud.run.v2.TrafficTargetAllocationType type = 1;</code>\n\n@return The type.",
     :setter-doc
       "<pre>\nThe allocation type for this traffic target.\n</pre>\n\n<code>.google.cloud.run.v2.TrafficTargetAllocationType type = 1;</code>\n\n@param value The type to set.\n@return This builder for chaining."}
    [:enum {:closed true} "TRAFFIC_TARGET_ALLOCATION_TYPE_UNSPECIFIED"
     "TRAFFIC_TARGET_ALLOCATION_TYPE_LATEST"
     "TRAFFIC_TARGET_ALLOCATION_TYPE_REVISION"]]
   [:uri
    {:optional true,
     :getter-doc
       "<pre>\nDisplays the target URI.\n</pre>\n\n<code>string uri = 5;</code>\n\n@return The uri.",
     :setter-doc
       "<pre>\nDisplays the target URI.\n</pre>\n\n<code>string uri = 5;</code>\n\n@param value The uri to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.run.v2.TrafficTargetStatus"
                          {:gcp.run.v2/TrafficTargetStatus schema})