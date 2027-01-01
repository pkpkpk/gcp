;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.compute.v1.ZoneResourceStatus
  {:doc
     "<pre>\n</pre>\n\nProtobuf type {@code google.cloud.compute.v1.ZoneResourceStatus}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.compute.v1.ZoneResourceStatus"
   :gcp.dev/certification
     {:base-seed 1798810101999
      :manifest "0d7d1630-c692-5ac3-a86c-a90a31a782c7"
      :passed-stages
        {:smoke 1798810101999 :standard 1798810102000 :stress 1798810102001}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T13:28:22.008076693Z"}}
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
    :doc
      "<pre>\n</pre>\n\nProtobuf type {@code google.cloud.compute.v1.ZoneResourceStatus}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.compute.v1/ZoneResourceStatus}
   [:upcomingMaintenances
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. [Output Only] The upcoming maintenance schedule.\n</pre>\n\n<code>\nrepeated .google.cloud.compute.v1.PeriodicPartialMaintenanceSchedule upcoming_maintenances = 68484611;\n</code>"}
    [:sequential {:min 1, :gen/max 2}
     :gcp.compute.v1/PeriodicPartialMaintenanceSchedule]]])

(global/include-registry! "gcp.compute.v1.ZoneResourceStatus"
                          {:gcp.compute.v1/ZoneResourceStatus schema})