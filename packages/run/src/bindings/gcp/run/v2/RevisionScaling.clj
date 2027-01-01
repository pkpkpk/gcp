;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.run.v2.RevisionScaling
  {:doc
     "<pre>\nSettings for revision-level scaling settings.\n</pre>\n\nProtobuf type {@code google.cloud.run.v2.RevisionScaling}"
   :file-git-sha "75944f3ef3597403f76da765f8eb1091b0401537"
   :fqcn "com.google.cloud.run.v2.RevisionScaling"
   :gcp.dev/certification
     {:base-seed 1798637207096
      :manifest "2ad371e3-8fca-5274-85f8-56b6923093d1"
      :passed-stages
        {:smoke 1798637207096 :standard 1798637207097 :stress 1798637207098}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:26:47.121099748Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn float get int let some? when])
  (:require [gcp.global :as global])
  (:import [com.google.cloud.run.v2 RevisionScaling RevisionScaling$Builder]))

(declare from-edn to-edn)

(defn ^RevisionScaling from-edn
  [arg]
  (global/strict! :gcp.run.v2/RevisionScaling arg :from-edn)
  (let [builder (RevisionScaling/newBuilder)]
    (when (some? (get arg :concurrencyUtilization))
      (.setConcurrencyUtilization builder
                                  (float (get arg :concurrencyUtilization))))
    (when (some? (get arg :cpuUtilization))
      (.setCpuUtilization builder (float (get arg :cpuUtilization))))
    (when (some? (get arg :maxInstanceCount))
      (.setMaxInstanceCount builder (int (get arg :maxInstanceCount))))
    (when (some? (get arg :minInstanceCount))
      (.setMinInstanceCount builder (int (get arg :minInstanceCount))))
    (.build builder)))

(defn to-edn
  [^RevisionScaling arg]
  (when arg
    (let [res (cond-> {}
                (.hasConcurrencyUtilization arg) (assoc :concurrencyUtilization
                                                   (.getConcurrencyUtilization
                                                     arg))
                (.hasCpuUtilization arg) (assoc :cpuUtilization
                                           (.getCpuUtilization arg))
                (.getMaxInstanceCount arg) (assoc :maxInstanceCount
                                             (.getMaxInstanceCount arg))
                (.getMinInstanceCount arg) (assoc :minInstanceCount
                                             (.getMinInstanceCount arg)))]
      (global/strict! :gcp.run.v2/RevisionScaling res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nSettings for revision-level scaling settings.\n</pre>\n\nProtobuf type {@code google.cloud.run.v2.RevisionScaling}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.run.v2/RevisionScaling}
   [:concurrencyUtilization
    {:optional true,
     :getter-doc
       "<pre>\nOptional. Determines a threshold for concurrency utilization before scaling\nbegins. Accepted values are between `0.1` and `0.95` (inclusive) or `0.0`\nto disable concurrency utilization as threshold for scaling. CPU and\nconcurrency scaling cannot both be disabled.\n</pre>\n\n<code>optional float concurrency_utilization = 5 [(.google.api.field_behavior) = OPTIONAL];\n</code>\n\n@return The concurrencyUtilization.",
     :setter-doc
       "<pre>\nOptional. Determines a threshold for concurrency utilization before scaling\nbegins. Accepted values are between `0.1` and `0.95` (inclusive) or `0.0`\nto disable concurrency utilization as threshold for scaling. CPU and\nconcurrency scaling cannot both be disabled.\n</pre>\n\n<code>optional float concurrency_utilization = 5 [(.google.api.field_behavior) = OPTIONAL];\n</code>\n\n@param value The concurrencyUtilization to set.\n@return This builder for chaining."}
    :f32]
   [:cpuUtilization
    {:optional true,
     :getter-doc
       "<pre>\nOptional. Determines a threshold for CPU utilization before scaling begins.\nAccepted values are between `0.1` and `0.90` (inclusive) or `0.0` to\ndisable CPU utilization as threshold for scaling. CPU and concurrency\nscaling cannot both be disabled.\n</pre>\n\n<code>optional float cpu_utilization = 4 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@return The cpuUtilization.",
     :setter-doc
       "<pre>\nOptional. Determines a threshold for CPU utilization before scaling begins.\nAccepted values are between `0.1` and `0.90` (inclusive) or `0.0` to\ndisable CPU utilization as threshold for scaling. CPU and concurrency\nscaling cannot both be disabled.\n</pre>\n\n<code>optional float cpu_utilization = 4 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@param value The cpuUtilization to set.\n@return This builder for chaining."}
    :f32]
   [:maxInstanceCount
    {:optional true,
     :getter-doc
       "<pre>\nOptional. Maximum number of serving instances that this resource should\nhave. When unspecified, the field is set to the server default value of\n100. For more information see\nhttps://cloud.google.com/run/docs/configuring/max-instances\n</pre>\n\n<code>int32 max_instance_count = 2 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@return The maxInstanceCount.",
     :setter-doc
       "<pre>\nOptional. Maximum number of serving instances that this resource should\nhave. When unspecified, the field is set to the server default value of\n100. For more information see\nhttps://cloud.google.com/run/docs/configuring/max-instances\n</pre>\n\n<code>int32 max_instance_count = 2 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@param value The maxInstanceCount to set.\n@return This builder for chaining."}
    :i32]
   [:minInstanceCount
    {:optional true,
     :getter-doc
       "<pre>\nOptional. Minimum number of serving instances that this resource should\nhave.\n</pre>\n\n<code>int32 min_instance_count = 1 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@return The minInstanceCount.",
     :setter-doc
       "<pre>\nOptional. Minimum number of serving instances that this resource should\nhave.\n</pre>\n\n<code>int32 min_instance_count = 1 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@param value The minInstanceCount to set.\n@return This builder for chaining."}
    :i32]])

(global/include-registry! "gcp.run.v2.RevisionScaling"
                          {:gcp.run.v2/RevisionScaling schema})