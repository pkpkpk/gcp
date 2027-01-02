;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.compute.v1.InstancesSetMinCpuPlatformRequest
  {:doc
     "Protobuf type `google.cloud.compute.v1.InstancesSetMinCpuPlatformRequest`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.compute.v1.InstancesSetMinCpuPlatformRequest"
   :gcp.dev/certification
     {:base-seed 1798842827668
      :manifest "0d7d1630-c692-5ac3-a86c-a90a31a782c7"
      :passed-stages
        {:smoke 1798842827668 :standard 1798842827669 :stress 1798842827670}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:33:47.671347048Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let some? when])
  (:require [gcp.global :as global])
  (:import [com.google.cloud.compute.v1 InstancesSetMinCpuPlatformRequest
            InstancesSetMinCpuPlatformRequest$Builder]))

(declare from-edn to-edn)

(defn ^InstancesSetMinCpuPlatformRequest from-edn
  [arg]
  (global/strict! :gcp.compute.v1/InstancesSetMinCpuPlatformRequest
                  arg
                  :from-edn)
  (let [builder (InstancesSetMinCpuPlatformRequest/newBuilder)]
    (when (some? (get arg :minCpuPlatform))
      (.setMinCpuPlatform builder (get arg :minCpuPlatform)))
    (.build builder)))

(defn to-edn
  [^InstancesSetMinCpuPlatformRequest arg]
  (when arg
    (let [res (cond-> {}
                (.hasMinCpuPlatform arg) (assoc :minCpuPlatform
                                           (.getMinCpuPlatform arg)))]
      (global/strict! :gcp.compute.v1/InstancesSetMinCpuPlatformRequest
                      res
                      :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Protobuf type `google.cloud.compute.v1.InstancesSetMinCpuPlatformRequest`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.compute.v1/InstancesSetMinCpuPlatformRequest}
   [:minCpuPlatform
    {:optional true,
     :doc
       "Minimum cpu/platform this instance should be started at.\n\n`optional string min_cpu_platform = 242912759;`"}
    [:string {:gen/max 1}]]])

(global/include-registry! "gcp.compute.v1.InstancesSetMinCpuPlatformRequest"
                          {:gcp.compute.v1/InstancesSetMinCpuPlatformRequest
                             schema})