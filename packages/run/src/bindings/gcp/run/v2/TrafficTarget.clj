;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.run.v2.TrafficTarget
  {:doc
     "<pre>\nHolds a single traffic routing entry for the Service. Allocations can be done\nto a specific Revision name, or pointing to the latest Ready Revision.\n</pre>\n\nProtobuf type {@code google.cloud.run.v2.TrafficTarget}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.run.v2.TrafficTarget"
   :gcp.dev/certification
     {:base-seed 1798408359525
      :manifest "2ad371e3-8fca-5274-85f8-56b6923093d1"
      :passed-stages
        {:smoke 1798408359525 :standard 1798408359526 :stress 1798408359527}
      :protocol-hash
        "d7f465afe14d283333d0b500bc76bec60270d776c51cc012968b75af9ed60136"
      :timestamp "2026-12-27T21:52:42.364482990Z"}}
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
  {:post [(global/strict! :gcp.run.v2/TrafficTarget % :to-edn)]}
  (when arg
    (cond-> {}
      (.getPercent arg) (assoc :percent (.getPercent arg))
      (some->> (.getRevision arg)
               (not= ""))
        (assoc :revision (.getRevision arg))
      (some->> (.getTag arg)
               (not= ""))
        (assoc :tag (.getTag arg))
      (.getType arg) (assoc :type (.name (.getType arg))))))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nHolds a single traffic routing entry for the Service. Allocations can be done\nto a specific Revision name, or pointing to the latest Ready Revision.\n</pre>\n\nProtobuf type {@code google.cloud.run.v2.TrafficTarget}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.run.v2/TrafficTarget}
   [:percent
    {:optional true,
     :getter-doc
       "<pre>\nSpecifies percent of the traffic to this Revision.\nThis defaults to zero if unspecified.\n</pre>\n\n<code>int32 percent = 3;</code>\n\n@return The percent.",
     :setter-doc
       "<pre>\nSpecifies percent of the traffic to this Revision.\nThis defaults to zero if unspecified.\n</pre>\n\n<code>int32 percent = 3;</code>\n\n@param value The percent to set.\n@return This builder for chaining."}
    :i32]
   [:revision
    {:optional true,
     :getter-doc
       "<pre>\nRevision to which to send this portion of traffic, if traffic allocation is\nby revision.\n</pre>\n\n<code>string revision = 2 [(.google.api.resource_reference) = { ... }</code>\n\n@return The revision.",
     :setter-doc
       "<pre>\nRevision to which to send this portion of traffic, if traffic allocation is\nby revision.\n</pre>\n\n<code>string revision = 2 [(.google.api.resource_reference) = { ... }</code>\n\n@param value The revision to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]
   [:tag
    {:optional true,
     :getter-doc
       "<pre>\nIndicates a string to be part of the URI to exclusively reference this\ntarget.\n</pre>\n\n<code>string tag = 4;</code>\n\n@return The tag.",
     :setter-doc
       "<pre>\nIndicates a string to be part of the URI to exclusively reference this\ntarget.\n</pre>\n\n<code>string tag = 4;</code>\n\n@param value The tag to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]
   [:type
    {:optional true,
     :getter-doc
       "<pre>\nThe allocation type for this traffic target.\n</pre>\n\n<code>.google.cloud.run.v2.TrafficTargetAllocationType type = 1;</code>\n\n@return The type.",
     :setter-doc
       "<pre>\nThe allocation type for this traffic target.\n</pre>\n\n<code>.google.cloud.run.v2.TrafficTargetAllocationType type = 1;</code>\n\n@param value The type to set.\n@return This builder for chaining."}
    [:enum {:closed true} "TRAFFIC_TARGET_ALLOCATION_TYPE_UNSPECIFIED"
     "TRAFFIC_TARGET_ALLOCATION_TYPE_LATEST"
     "TRAFFIC_TARGET_ALLOCATION_TYPE_REVISION"]]])

(global/include-registry! "gcp.run.v2.TrafficTarget"
                          {:gcp.run.v2/TrafficTarget schema})