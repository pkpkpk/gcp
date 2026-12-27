;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.run.v2.CpuScaling
  {:doc
     "<pre>\nRepresents CPU-related scaling settings.\n</pre>\n\nProtobuf type {@code google.cloud.run.v2.CpuScaling}"
   :file-git-sha "3608a7545e1fa9b1094ae19c3397e292e4d43982"
   :fqcn "com.google.cloud.run.v2.CpuScaling"
   :gcp.dev/certification
     {:base-seed 1798408419311
      :manifest "2ad371e3-8fca-5274-85f8-56b6923093d1"
      :passed-stages
        {:smoke 1798408419311 :standard 1798408419312 :stress 1798408419313}
      :protocol-hash
        "d7f465afe14d283333d0b500bc76bec60270d776c51cc012968b75af9ed60136"
      :timestamp "2026-12-27T21:53:42.047287695Z"}}
  (:require [gcp.global :as global])
  (:import [com.google.cloud.run.v2 CpuScaling CpuScaling$Builder]))

(declare from-edn to-edn)

(defn ^CpuScaling from-edn
  [arg]
  (global/strict! :gcp.run.v2/CpuScaling arg :from-edn)
  (let [builder (CpuScaling/newBuilder)]
    (when (some? (get arg :cpuUtilization))
      (.setCpuUtilization builder (float (get arg :cpuUtilization))))
    (.build builder)))

(defn to-edn
  [^CpuScaling arg]
  {:post [(global/strict! :gcp.run.v2/CpuScaling % :to-edn)]}
  (when arg
    (cond-> {}
      (.hasCpuUtilization arg) (assoc :cpuUtilization
                                 (.getCpuUtilization arg)))))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nRepresents CPU-related scaling settings.\n</pre>\n\nProtobuf type {@code google.cloud.run.v2.CpuScaling}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.run.v2/CpuScaling}
   [:cpuUtilization
    {:optional true,
     :getter-doc
       "<pre>\nOptional. Determines a threshold for CPU utilization before scaling begins.\nAccepted values are between `0.1` and `0.90` (inclusive).\n</pre>\n\n<code>optional float cpu_utilization = 1 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@return The cpuUtilization.",
     :setter-doc
       "<pre>\nOptional. Determines a threshold for CPU utilization before scaling begins.\nAccepted values are between `0.1` and `0.90` (inclusive).\n</pre>\n\n<code>optional float cpu_utilization = 1 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@param value The cpuUtilization to set.\n@return This builder for chaining."}
    :f32]])

(global/include-registry! "gcp.run.v2.CpuScaling"
                          {:gcp.run.v2/CpuScaling schema})