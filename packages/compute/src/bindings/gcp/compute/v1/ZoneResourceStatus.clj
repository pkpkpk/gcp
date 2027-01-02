;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.compute.v1.ZoneResourceStatus
  {:doc "Protobuf type `google.cloud.compute.v1.ZoneResourceStatus`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.compute.v1.ZoneResourceStatus"
   :gcp.dev/certification
     {:base-seed 1798842828510
      :manifest "0d7d1630-c692-5ac3-a86c-a90a31a782c7"
      :passed-stages
        {:smoke 1798842828510 :standard 1798842828511 :stress 1798842828512}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:33:48.519674291Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let mapv seq when])
  (:require [gcp.compute.v1.PeriodicPartialMaintenanceSchedule :as
             PeriodicPartialMaintenanceSchedule]
            [gcp.global :as global])
  (:import [com.google.cloud.compute.v1 ZoneResourceStatus
            ZoneResourceStatus$Builder]))

(declare from-edn to-edn)

(defn ^ZoneResourceStatus from-edn
  [arg]
  (global/strict! :gcp.compute.v1/ZoneResourceStatus arg :from-edn)
  (let [builder (ZoneResourceStatus/newBuilder)]
    (when (seq (get arg :upcomingMaintenances))
      (.addAllUpcomingMaintenances builder
                                   (mapv
                                     PeriodicPartialMaintenanceSchedule/from-edn
                                     (get arg :upcomingMaintenances))))
    (.build builder)))

(defn to-edn
  [^ZoneResourceStatus arg]
  (when arg
    (let [res (cond-> {}
                (seq (.getUpcomingMaintenancesList arg))
                  (assoc :upcomingMaintenances
                    (mapv PeriodicPartialMaintenanceSchedule/to-edn
                      (.getUpcomingMaintenancesList arg))))]
      (global/strict! :gcp.compute.v1/ZoneResourceStatus res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc "Protobuf type `google.cloud.compute.v1.ZoneResourceStatus`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.compute.v1/ZoneResourceStatus}
   [:upcomingMaintenances
    {:optional true,
     :read-only true,
     :doc
       "Output only. [Output Only] The upcoming maintenance schedule.\n\n`repeated .google.cloud.compute.v1.PeriodicPartialMaintenanceSchedule upcoming_maintenances = 68484611;`"}
    [:sequential {:min 1, :gen/max 2}
     :gcp.compute.v1/PeriodicPartialMaintenanceSchedule]]])

(global/include-registry! "gcp.compute.v1.ZoneResourceStatus"
                          {:gcp.compute.v1/ZoneResourceStatus schema})