;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.run.v2.CpuScaling
  {:doc
     "Represents CPU-related scaling settings.\n\nProtobuf type `google.cloud.run.v2.CpuScaling`"
   :file-git-sha "3608a7545e1fa9b1094ae19c3397e292e4d43982"
   :fqcn "com.google.cloud.run.v2.CpuScaling"
   :gcp.dev/certification
     {:base-seed 1798842885013
      :manifest "2ad371e3-8fca-5274-85f8-56b6923093d1"
      :passed-stages
        {:smoke 1798842885013 :standard 1798842885014 :stress 1798842885015}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:34:45.027636249Z"}}
  (:refer-clojure :only [assoc cond-> declare defn float get let some? when])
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
  (when arg
    (let [res (cond-> {}
                (.hasCpuUtilization arg) (assoc :cpuUtilization
                                           (.getCpuUtilization arg)))]
      (global/strict! :gcp.run.v2/CpuScaling res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Represents CPU-related scaling settings.\n\nProtobuf type `google.cloud.run.v2.CpuScaling`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.run.v2/CpuScaling}
   [:cpuUtilization
    {:optional true,
     :doc
       "Optional. Determines a threshold for CPU utilization before scaling begins.\nAccepted values are between `0.1` and `0.90` (inclusive).\n\n`optional float cpu_utilization = 1 [(.google.api.field_behavior) = OPTIONAL];`"}
    :f32]])

(global/include-registry! "gcp.run.v2.CpuScaling"
                          {:gcp.run.v2/CpuScaling schema})