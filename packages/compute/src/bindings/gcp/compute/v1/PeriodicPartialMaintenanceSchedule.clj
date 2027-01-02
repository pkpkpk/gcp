;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.compute.v1.PeriodicPartialMaintenanceSchedule
  {:doc
     "The periodic partial maintenance schedule includes 52 weeks worth of\nmaintenance windows.\nLINT.IfChange(PeriodicPartialMaintenanceSchedule)\n\nProtobuf type `google.cloud.compute.v1.PeriodicPartialMaintenanceSchedule`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.compute.v1.PeriodicPartialMaintenanceSchedule"
   :gcp.dev/certification
     {:base-seed 1798842828468
      :manifest "0d7d1630-c692-5ac3-a86c-a90a31a782c7"
      :passed-stages
        {:smoke 1798842828468 :standard 1798842828469 :stress 1798842828470}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:33:48.479007459Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let some? when])
  (:require [gcp.compute.v1.DateTime :as DateTime]
            [gcp.global :as global])
  (:import [com.google.cloud.compute.v1 PeriodicPartialMaintenanceSchedule
            PeriodicPartialMaintenanceSchedule$Builder
            PeriodicPartialMaintenanceSchedule$SubType
            PeriodicPartialMaintenanceSchedule$Type]))

(declare from-edn
         to-edn
         SubType-from-edn
         SubType-to-edn
         Type-from-edn
         Type-to-edn)

(def SubType-schema
  [:enum
   {:closed true,
    :doc
      "The maintenance type in which the zone is during the given window.\n\nProtobuf enum `google.cloud.compute.v1.PeriodicPartialMaintenanceSchedule.SubType`",
    :gcp/category :nested/enum,
    :gcp/key :gcp.compute.v1/PeriodicPartialMaintenanceSchedule.SubType}
   "UNDEFINED_SUB_TYPE" "MAINTENANCE_SUBTYPE_UNSPECIFIED"
   "MAINTENANCE_TYPE_CUSTOMER_MAINTENANCE" "MAINTENANCE_TYPE_DISRUPTIVE_UPGRADE"
   "MAINTENANCE_TYPE_STABLE" "MAINTENANCE_TYPE_TRANSITION"])

(def Type-schema
  [:enum
   {:closed true,
    :doc
      "Protobuf enum `google.cloud.compute.v1.PeriodicPartialMaintenanceSchedule.Type`",
    :gcp/category :nested/enum,
    :gcp/key :gcp.compute.v1/PeriodicPartialMaintenanceSchedule.Type}
   "UNDEFINED_TYPE" "MAINTENANCE_TYPE_UNSPECIFIED" "PRIVATE_ZONE_MAINTENANCE"])

(defn ^PeriodicPartialMaintenanceSchedule from-edn
  [arg]
  (global/strict! :gcp.compute.v1/PeriodicPartialMaintenanceSchedule
                  arg
                  :from-edn)
  (let [builder (PeriodicPartialMaintenanceSchedule/newBuilder)]
    (when (some? (get arg :subType)) (.setSubType builder (get arg :subType)))
    (when (some? (get arg :targetResource))
      (.setTargetResource builder (get arg :targetResource)))
    (when (some? (get arg :type)) (.setType builder (get arg :type)))
    (when (some? (get arg :windowEndTime))
      (.setWindowEndTime builder (DateTime/from-edn (get arg :windowEndTime))))
    (when (some? (get arg :windowStartTime))
      (.setWindowStartTime builder
                           (DateTime/from-edn (get arg :windowStartTime))))
    (.build builder)))

(defn to-edn
  [^PeriodicPartialMaintenanceSchedule arg]
  (when arg
    (let [res (cond-> {}
                (.hasSubType arg) (assoc :subType (.getSubType arg))
                (.hasTargetResource arg) (assoc :targetResource
                                           (.getTargetResource arg))
                (.hasType arg) (assoc :type (.getType arg))
                (.hasWindowEndTime arg) (assoc :windowEndTime
                                          (DateTime/to-edn (.getWindowEndTime
                                                             arg)))
                (.hasWindowStartTime arg) (assoc :windowStartTime
                                            (DateTime/to-edn
                                              (.getWindowStartTime arg))))]
      (global/strict! :gcp.compute.v1/PeriodicPartialMaintenanceSchedule
                      res
                      :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "The periodic partial maintenance schedule includes 52 weeks worth of\nmaintenance windows.\nLINT.IfChange(PeriodicPartialMaintenanceSchedule)\n\nProtobuf type `google.cloud.compute.v1.PeriodicPartialMaintenanceSchedule`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.compute.v1/PeriodicPartialMaintenanceSchedule}
   [:subType
    {:optional true,
     :doc
       "The maintenance type in which the zone is during the given window.\nCheck the SubType enum for the list of possible values.\n\n`optional string sub_type = 67924441;`"}
    [:string {:gen/max 1}]]
   [:targetResource
    {:optional true,
     :doc
       "The target resource that the maintenance window is for.\nFor example, \"projects/my-project/zones/us-central1-a\".\n\n`optional string target_resource = 467318524;`"}
    [:string {:gen/max 1}]]
   [:type
    {:optional true,
     :doc
       "Check the Type enum for the list of possible values.\n\n`optional string type = 3575610;`"}
    [:string {:gen/max 1}]]
   [:windowEndTime
    {:optional true,
     :doc
       "The end civil timestamp of the window (not inclusive).\nThis contains a time zone.\n\n`optional .google.cloud.compute.v1.DateTime window_end_time = 271816480;`"}
    :gcp.compute.v1/DateTime]
   [:windowStartTime
    {:optional true,
     :doc
       "The start civil timestamp of the window.\nThis contains a time zone.\n\n`optional .google.cloud.compute.v1.DateTime window_start_time = 473061433;`"}
    :gcp.compute.v1/DateTime]])

(global/include-registry!
  "gcp.compute.v1.PeriodicPartialMaintenanceSchedule"
  {:gcp.compute.v1/PeriodicPartialMaintenanceSchedule schema,
   :gcp.compute.v1/PeriodicPartialMaintenanceSchedule.SubType SubType-schema,
   :gcp.compute.v1/PeriodicPartialMaintenanceSchedule.Type Type-schema})