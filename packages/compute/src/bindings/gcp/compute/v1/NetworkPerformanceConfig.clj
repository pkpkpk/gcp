;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.compute.v1.NetworkPerformanceConfig
  {:doc "Protobuf type `google.cloud.compute.v1.NetworkPerformanceConfig`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.compute.v1.NetworkPerformanceConfig"
   :gcp.dev/certification
     {:base-seed 1798842824750
      :manifest "0d7d1630-c692-5ac3-a86c-a90a31a782c7"
      :passed-stages
        {:smoke 1798842824750 :standard 1798842824751 :stress 1798842824752}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:33:44.753190601Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let some? when])
  (:require [gcp.global :as global])
  (:import [com.google.cloud.compute.v1 NetworkPerformanceConfig
            NetworkPerformanceConfig$Builder
            NetworkPerformanceConfig$TotalEgressBandwidthTier]))

(declare from-edn
         to-edn
         TotalEgressBandwidthTier-from-edn
         TotalEgressBandwidthTier-to-edn)

(def TotalEgressBandwidthTier-schema
  [:enum
   {:closed true,
    :doc
      "Protobuf enum `google.cloud.compute.v1.NetworkPerformanceConfig.TotalEgressBandwidthTier`",
    :gcp/category :nested/enum,
    :gcp/key :gcp.compute.v1/NetworkPerformanceConfig.TotalEgressBandwidthTier}
   "UNDEFINED_TOTAL_EGRESS_BANDWIDTH_TIER" "DEFAULT" "TIER_1"])

(defn ^NetworkPerformanceConfig from-edn
  [arg]
  (global/strict! :gcp.compute.v1/NetworkPerformanceConfig arg :from-edn)
  (let [builder (NetworkPerformanceConfig/newBuilder)]
    (when (some? (get arg :totalEgressBandwidthTier))
      (.setTotalEgressBandwidthTier builder
                                    (get arg :totalEgressBandwidthTier)))
    (.build builder)))

(defn to-edn
  [^NetworkPerformanceConfig arg]
  (when arg
    (let [res (cond-> {}
                (.hasTotalEgressBandwidthTier arg)
                  (assoc :totalEgressBandwidthTier
                    (.getTotalEgressBandwidthTier arg)))]
      (global/strict! :gcp.compute.v1/NetworkPerformanceConfig res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc "Protobuf type `google.cloud.compute.v1.NetworkPerformanceConfig`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.compute.v1/NetworkPerformanceConfig}
   [:totalEgressBandwidthTier
    {:optional true,
     :doc
       "Check the TotalEgressBandwidthTier enum for the list of possible values.\n\n`optional string total_egress_bandwidth_tier = 130109439;`"}
    [:string {:gen/max 1}]]])

(global/include-registry!
  "gcp.compute.v1.NetworkPerformanceConfig"
  {:gcp.compute.v1/NetworkPerformanceConfig schema,
   :gcp.compute.v1/NetworkPerformanceConfig.TotalEgressBandwidthTier
     TotalEgressBandwidthTier-schema})