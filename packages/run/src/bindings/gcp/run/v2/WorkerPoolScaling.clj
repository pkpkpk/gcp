;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.run.v2.WorkerPoolScaling
  {:doc
     "<pre>\nWorker pool scaling settings.\n</pre>\n\nProtobuf type {@code google.cloud.run.v2.WorkerPoolScaling}"
   :file-git-sha "3608a7545e1fa9b1094ae19c3397e292e4d43982"
   :fqcn "com.google.cloud.run.v2.WorkerPoolScaling"
   :gcp.dev/certification
     {:base-seed 1798637210374
      :manifest "2ad371e3-8fca-5274-85f8-56b6923093d1"
      :passed-stages
        {:smoke 1798637210374 :standard 1798637210375 :stress 1798637210376}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:26:50.392757818Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get int let some? when])
  (:require [gcp.global :as global]
            [gcp.run.v2.CpuScaling :as CpuScaling])
  (:import [com.google.cloud.run.v2 WorkerPoolScaling WorkerPoolScaling$Builder
            WorkerPoolScaling$ScalingMode]))

(declare from-edn to-edn ScalingMode-from-edn ScalingMode-to-edn)

(def ScalingMode-schema
  [:enum
   {:closed true,
    :doc
      "<pre>\nThe scaling mode for the worker pool. If not provided, it defaults to\nAUTOMATIC if `cpu_scaling` is specified, and\nMANUAL otherwise.\n</pre>\n\nProtobuf enum {@code google.cloud.run.v2.WorkerPoolScaling.ScalingMode}",
    :gcp/category :nested/enum,
    :gcp/key :gcp.run.v2/WorkerPoolScaling.ScalingMode}
   "SCALING_MODE_UNSPECIFIED" "AUTOMATIC" "MANUAL"])

(defn ^WorkerPoolScaling from-edn
  [arg]
  (global/strict! :gcp.run.v2/WorkerPoolScaling arg :from-edn)
  (let [builder (WorkerPoolScaling/newBuilder)]
    (when (some? (get arg :cpuScaling))
      (.setCpuScaling builder (CpuScaling/from-edn (get arg :cpuScaling))))
    (when (some? (get arg :manualInstanceCount))
      (.setManualInstanceCount builder (int (get arg :manualInstanceCount))))
    (when (some? (get arg :maxInstanceCount))
      (.setMaxInstanceCount builder (int (get arg :maxInstanceCount))))
    (when (some? (get arg :minInstanceCount))
      (.setMinInstanceCount builder (int (get arg :minInstanceCount))))
    (when (some? (get arg :scalingMode))
      (.setScalingMode builder
                       (WorkerPoolScaling$ScalingMode/valueOf
                         (get arg :scalingMode))))
    (.build builder)))

(defn to-edn
  [^WorkerPoolScaling arg]
  (when arg
    (let [res (cond-> {}
                (.hasCpuScaling arg) (assoc :cpuScaling
                                       (CpuScaling/to-edn (.getCpuScaling arg)))
                (.hasManualInstanceCount arg) (assoc :manualInstanceCount
                                                (.getManualInstanceCount arg))
                (.hasMaxInstanceCount arg) (assoc :maxInstanceCount
                                             (.getMaxInstanceCount arg))
                (.hasMinInstanceCount arg) (assoc :minInstanceCount
                                             (.getMinInstanceCount arg))
                (.getScalingMode arg) (assoc :scalingMode
                                        (.name (.getScalingMode arg))))]
      (global/strict! :gcp.run.v2/WorkerPoolScaling res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nWorker pool scaling settings.\n</pre>\n\nProtobuf type {@code google.cloud.run.v2.WorkerPoolScaling}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.run.v2/WorkerPoolScaling}
   [:cpuScaling
    {:optional true,
     :getter-doc
       "<pre>\nOptional. The CPU scaling settings for the worker pool.\n</pre>\n\n<code>\noptional .google.cloud.run.v2.CpuScaling cpu_scaling = 8 [(.google.api.field_behavior) = OPTIONAL];\n</code>\n\n@return The cpuScaling.",
     :setter-doc
       "<pre>\nOptional. The CPU scaling settings for the worker pool.\n</pre>\n\n<code>\noptional .google.cloud.run.v2.CpuScaling cpu_scaling = 8 [(.google.api.field_behavior) = OPTIONAL];\n</code>"}
    :gcp.run.v2/CpuScaling]
   [:manualInstanceCount
    {:optional true,
     :getter-doc
       "<pre>\nOptional. The total number of instances in manual scaling mode.\n</pre>\n\n<code>optional int32 manual_instance_count = 6 [(.google.api.field_behavior) = OPTIONAL];\n</code>\n\n@return The manualInstanceCount.",
     :setter-doc
       "<pre>\nOptional. The total number of instances in manual scaling mode.\n</pre>\n\n<code>optional int32 manual_instance_count = 6 [(.google.api.field_behavior) = OPTIONAL];\n</code>\n\n@param value The manualInstanceCount to set.\n@return This builder for chaining."}
    :i32]
   [:maxInstanceCount
    {:optional true,
     :getter-doc
       "<pre>\nOptional. The maximum count of instances distributed among revisions based\non the specified instance split percentages.\n</pre>\n\n<code>optional int32 max_instance_count = 2 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@return The maxInstanceCount.",
     :setter-doc
       "<pre>\nOptional. The maximum count of instances distributed among revisions based\non the specified instance split percentages.\n</pre>\n\n<code>optional int32 max_instance_count = 2 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@param value The maxInstanceCount to set.\n@return This builder for chaining."}
    :i32]
   [:minInstanceCount
    {:optional true,
     :getter-doc
       "<pre>\nOptional. The minimum count of instances distributed among revisions based\non the specified instance split percentages.\n</pre>\n\n<code>optional int32 min_instance_count = 1 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@return The minInstanceCount.",
     :setter-doc
       "<pre>\nOptional. The minimum count of instances distributed among revisions based\non the specified instance split percentages.\n</pre>\n\n<code>optional int32 min_instance_count = 1 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@param value The minInstanceCount to set.\n@return This builder for chaining."}
    :i32]
   [:scalingMode
    {:optional true,
     :getter-doc
       "<pre>\nOptional. The scaling mode for the worker pool.\n</pre>\n\n<code>\n.google.cloud.run.v2.WorkerPoolScaling.ScalingMode scaling_mode = 5 [(.google.api.field_behavior) = OPTIONAL];\n</code>\n\n@return The scalingMode.",
     :setter-doc
       "<pre>\nOptional. The scaling mode for the worker pool.\n</pre>\n\n<code>\n.google.cloud.run.v2.WorkerPoolScaling.ScalingMode scaling_mode = 5 [(.google.api.field_behavior) = OPTIONAL];\n</code>\n\n@param value The scalingMode to set.\n@return This builder for chaining."}
    [:enum {:closed true} "SCALING_MODE_UNSPECIFIED" "AUTOMATIC" "MANUAL"]]])

(global/include-registry! "gcp.run.v2.WorkerPoolScaling"
                          {:gcp.run.v2/WorkerPoolScaling schema,
                           :gcp.run.v2/WorkerPoolScaling.ScalingMode
                             ScalingMode-schema})