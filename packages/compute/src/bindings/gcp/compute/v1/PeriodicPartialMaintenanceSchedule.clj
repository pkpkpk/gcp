;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.compute.v1.PeriodicPartialMaintenanceSchedule
  {:doc
     "<pre>\nThe periodic partial maintenance schedule includes 52 weeks worth of\nmaintenance windows.\nLINT.IfChange(PeriodicPartialMaintenanceSchedule)\n</pre>\n\nProtobuf type {@code google.cloud.compute.v1.PeriodicPartialMaintenanceSchedule}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.compute.v1.PeriodicPartialMaintenanceSchedule"
   :gcp.dev/certification
     {:base-seed 1798810101961
      :manifest "0d7d1630-c692-5ac3-a86c-a90a31a782c7"
      :passed-stages
        {:smoke 1798810101961 :standard 1798810101962 :stress 1798810101963}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T13:28:21.973843445Z"}}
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
      "<pre>\nThe maintenance type in which the zone is during the given window.\n</pre>\n\nProtobuf enum {@code google.cloud.compute.v1.PeriodicPartialMaintenanceSchedule.SubType}",
    :gcp/category :nested/enum,
    :gcp/key :gcp.compute.v1/PeriodicPartialMaintenanceSchedule.SubType}
   "UNDEFINED_SUB_TYPE" "MAINTENANCE_SUBTYPE_UNSPECIFIED"
   "MAINTENANCE_TYPE_CUSTOMER_MAINTENANCE" "MAINTENANCE_TYPE_DISRUPTIVE_UPGRADE"
   "MAINTENANCE_TYPE_STABLE" "MAINTENANCE_TYPE_TRANSITION"])

(def Type-schema
  [:enum
   {:closed true,
    :doc
      "<pre>\n</pre>\n\nProtobuf enum {@code google.cloud.compute.v1.PeriodicPartialMaintenanceSchedule.Type}",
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
      "<pre>\nThe periodic partial maintenance schedule includes 52 weeks worth of\nmaintenance windows.\nLINT.IfChange(PeriodicPartialMaintenanceSchedule)\n</pre>\n\nProtobuf type {@code google.cloud.compute.v1.PeriodicPartialMaintenanceSchedule}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.compute.v1/PeriodicPartialMaintenanceSchedule}
   [:subType
    {:optional true,
     :getter-doc
       "<pre>\nThe maintenance type in which the zone is during the given window.\nCheck the SubType enum for the list of possible values.\n</pre>\n\n<code>optional string sub_type = 67924441;</code>\n\n@return The subType.",
     :setter-doc
       "<pre>\nThe maintenance type in which the zone is during the given window.\nCheck the SubType enum for the list of possible values.\n</pre>\n\n<code>optional string sub_type = 67924441;</code>\n\n@param value The subType to set.\n@return This builder for chaining."}
    [:string {:gen/max 1}]]
   [:targetResource
    {:optional true,
     :getter-doc
       "<pre>\nThe target resource that the maintenance window is for.\nFor example, \"projects/my-project/zones/us-central1-a\".\n</pre>\n\n<code>optional string target_resource = 467318524;</code>\n\n@return The targetResource.",
     :setter-doc
       "<pre>\nThe target resource that the maintenance window is for.\nFor example, \"projects/my-project/zones/us-central1-a\".\n</pre>\n\n<code>optional string target_resource = 467318524;</code>\n\n@param value The targetResource to set.\n@return This builder for chaining."}
    [:string {:gen/max 1}]]
   [:type
    {:optional true,
     :getter-doc
       "<pre>\n\nCheck the Type enum for the list of possible values.\n</pre>\n\n<code>optional string type = 3575610;</code>\n\n@return The type.",
     :setter-doc
       "<pre>\n\nCheck the Type enum for the list of possible values.\n</pre>\n\n<code>optional string type = 3575610;</code>\n\n@param value The type to set.\n@return This builder for chaining."}
    [:string {:gen/max 1}]]
   [:windowEndTime
    {:optional true,
     :getter-doc
       "<pre>\nThe end civil timestamp of the window (not inclusive).\nThis contains a time zone.\n</pre>\n\n<code>optional .google.cloud.compute.v1.DateTime window_end_time = 271816480;</code>\n\n@return The windowEndTime.",
     :setter-doc
       "<pre>\nThe end civil timestamp of the window (not inclusive).\nThis contains a time zone.\n</pre>\n\n<code>optional .google.cloud.compute.v1.DateTime window_end_time = 271816480;</code>"}
    :gcp.compute.v1/DateTime]
   [:windowStartTime
    {:optional true,
     :getter-doc
       "<pre>\nThe start civil timestamp of the window.\nThis contains a time zone.\n</pre>\n\n<code>optional .google.cloud.compute.v1.DateTime window_start_time = 473061433;</code>\n\n@return The windowStartTime.",
     :setter-doc
       "<pre>\nThe start civil timestamp of the window.\nThis contains a time zone.\n</pre>\n\n<code>optional .google.cloud.compute.v1.DateTime window_start_time = 473061433;</code>"}
    :gcp.compute.v1/DateTime]])

(global/include-registry!
  "gcp.compute.v1.PeriodicPartialMaintenanceSchedule"
  {:gcp.compute.v1/PeriodicPartialMaintenanceSchedule schema,
   :gcp.compute.v1/PeriodicPartialMaintenanceSchedule.SubType SubType-schema,
   :gcp.compute.v1/PeriodicPartialMaintenanceSchedule.Type Type-schema})