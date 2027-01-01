;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.compute.v1.UpcomingMaintenance
  {:doc
     "<pre>\nUpcoming Maintenance notification information.\n</pre>\n\nProtobuf type {@code google.cloud.compute.v1.UpcomingMaintenance}"
   :file-git-sha "75944f3ef3597403f76da765f8eb1091b0401537"
   :fqcn "com.google.cloud.compute.v1.UpcomingMaintenance"
   :gcp.dev/certification
     {:base-seed 1798810100362
      :manifest "0d7d1630-c692-5ac3-a86c-a90a31a782c7"
      :passed-stages
        {:smoke 1798810100362 :standard 1798810100363 :stress 1798810100364}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T13:28:20.373943171Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let seq some? when])
  (:require [gcp.foreign.com.google.protobuf :as protobuf]
            [gcp.global :as global])
  (:import [com.google.cloud.compute.v1 UpcomingMaintenance
            UpcomingMaintenance$Builder UpcomingMaintenance$MaintenanceReasons
            UpcomingMaintenance$MaintenanceStatus UpcomingMaintenance$Type]
           [com.google.protobuf ProtocolStringList]))

(declare from-edn
         to-edn
         MaintenanceReasons-from-edn
         MaintenanceReasons-to-edn
         MaintenanceStatus-from-edn
         MaintenanceStatus-to-edn
         Type-from-edn
         Type-to-edn)

(def MaintenanceReasons-schema
  [:enum
   {:closed true,
    :doc
      "<pre>\n</pre>\n\nProtobuf enum {@code google.cloud.compute.v1.UpcomingMaintenance.MaintenanceReasons}",
    :gcp/category :nested/enum,
    :gcp/key :gcp.compute.v1/UpcomingMaintenance.MaintenanceReasons}
   "UNDEFINED_MAINTENANCE_REASONS" "FAILURE_CUSTOMER_REPORTED" "FAILURE_DISK"
   "FAILURE_GPU" "FAILURE_GPU_MULTIPLE_FAULTY_HOSTS_CUSTOMER_REPORTED"
   "FAILURE_GPU_NVLINK_SWITCH_CUSTOMER_REPORTED" "FAILURE_GPU_TEMPERATURE"
   "FAILURE_GPU_XID" "FAILURE_INFRA" "FAILURE_INTERFACE" "FAILURE_MEMORY"
   "FAILURE_NETWORK" "FAILURE_NVLINK" "FAILURE_REDUNDANT_HARDWARE_FAULT"
   "FAILURE_TPU" "INFRASTRUCTURE_RELOCATION" "MAINTENANCE_REASON_UNKNOWN"
   "PLANNED_NETWORK_UPDATE" "PLANNED_UPDATE"])

(def MaintenanceStatus-schema
  [:enum
   {:closed true,
    :doc
      "<pre>\n</pre>\n\nProtobuf enum {@code google.cloud.compute.v1.UpcomingMaintenance.MaintenanceStatus}",
    :gcp/category :nested/enum,
    :gcp/key :gcp.compute.v1/UpcomingMaintenance.MaintenanceStatus}
   "UNDEFINED_MAINTENANCE_STATUS" "ONGOING" "PENDING" "UNKNOWN"])

(def Type-schema
  [:enum
   {:closed true,
    :doc
      "<pre>\nDefines the type of maintenance.\n</pre>\n\nProtobuf enum {@code google.cloud.compute.v1.UpcomingMaintenance.Type}",
    :gcp/category :nested/enum,
    :gcp/key :gcp.compute.v1/UpcomingMaintenance.Type} "UNDEFINED_TYPE"
   "MULTIPLE" "SCHEDULED" "UNKNOWN_TYPE" "UNSCHEDULED"])

(defn ^UpcomingMaintenance from-edn
  [arg]
  (global/strict! :gcp.compute.v1/UpcomingMaintenance arg :from-edn)
  (let [builder (UpcomingMaintenance/newBuilder)]
    (when (some? (get arg :canReschedule))
      (.setCanReschedule builder (get arg :canReschedule)))
    (when (some? (get arg :latestWindowStartTime))
      (.setLatestWindowStartTime builder (get arg :latestWindowStartTime)))
    (when (some? (get arg :maintenanceOnShutdown))
      (.setMaintenanceOnShutdown builder (get arg :maintenanceOnShutdown)))
    (when (seq (get arg :maintenanceReasons))
      (.addAllMaintenanceReasons builder (seq (get arg :maintenanceReasons))))
    (when (some? (get arg :maintenanceStatus))
      (.setMaintenanceStatus builder (get arg :maintenanceStatus)))
    (when (some? (get arg :type)) (.setType builder (get arg :type)))
    (when (some? (get arg :windowEndTime))
      (.setWindowEndTime builder (get arg :windowEndTime)))
    (when (some? (get arg :windowStartTime))
      (.setWindowStartTime builder (get arg :windowStartTime)))
    (.build builder)))

(defn to-edn
  [^UpcomingMaintenance arg]
  (when arg
    (let [res (cond-> {}
                (.hasCanReschedule arg) (assoc :canReschedule
                                          (.getCanReschedule arg))
                (.hasLatestWindowStartTime arg)
                  (assoc :latestWindowStartTime (.getLatestWindowStartTime arg))
                (.hasMaintenanceOnShutdown arg)
                  (assoc :maintenanceOnShutdown (.getMaintenanceOnShutdown arg))
                (seq (.getMaintenanceReasonsList arg))
                  (assoc :maintenanceReasons
                    (protobuf/ProtocolStringList-to-edn
                      (.getMaintenanceReasonsList arg)))
                (.hasMaintenanceStatus arg) (assoc :maintenanceStatus
                                              (.getMaintenanceStatus arg))
                (.hasType arg) (assoc :type (.getType arg))
                (.hasWindowEndTime arg) (assoc :windowEndTime
                                          (.getWindowEndTime arg))
                (.hasWindowStartTime arg) (assoc :windowStartTime
                                            (.getWindowStartTime arg)))]
      (global/strict! :gcp.compute.v1/UpcomingMaintenance res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nUpcoming Maintenance notification information.\n</pre>\n\nProtobuf type {@code google.cloud.compute.v1.UpcomingMaintenance}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.compute.v1/UpcomingMaintenance}
   [:canReschedule
    {:optional true,
     :getter-doc
       "<pre>\nIndicates if the maintenance can be customer triggered.\n</pre>\n\n<code>optional bool can_reschedule = 95981977;</code>\n\n@return The canReschedule.",
     :setter-doc
       "<pre>\nIndicates if the maintenance can be customer triggered.\n</pre>\n\n<code>optional bool can_reschedule = 95981977;</code>\n\n@param value The canReschedule to set.\n@return This builder for chaining."}
    :boolean]
   [:latestWindowStartTime
    {:optional true,
     :getter-doc
       "<pre>\nThe latest time for the planned maintenance window to start.\nThis timestamp value is in RFC3339 text format.\n</pre>\n\n<code>optional string latest_window_start_time = 128032129;</code>\n\n@return The latestWindowStartTime.",
     :setter-doc
       "<pre>\nThe latest time for the planned maintenance window to start.\nThis timestamp value is in RFC3339 text format.\n</pre>\n\n<code>optional string latest_window_start_time = 128032129;</code>\n\n@param value The latestWindowStartTime to set.\n@return This builder for chaining."}
    [:string {:gen/max 1}]]
   [:maintenanceOnShutdown
    {:optional true,
     :getter-doc
       "<pre>\nIndicates whether the UpcomingMaintenance will be triggered on VM shutdown.\n</pre>\n\n<code>optional bool maintenance_on_shutdown = 231055754;</code>\n\n@return The maintenanceOnShutdown.",
     :setter-doc
       "<pre>\nIndicates whether the UpcomingMaintenance will be triggered on VM shutdown.\n</pre>\n\n<code>optional bool maintenance_on_shutdown = 231055754;</code>\n\n@param value The maintenanceOnShutdown to set.\n@return This builder for chaining."}
    :boolean]
   [:maintenanceReasons
    {:optional true,
     :getter-doc
       "<pre>\nThe reasons for the maintenance. Only valid for vms.\nCheck the MaintenanceReasons enum for the list of possible values.\n</pre>\n\n<code>repeated string maintenance_reasons = 140283267;</code>\n\n@return A list containing the maintenanceReasons.",
     :setter-doc
       "<pre>\nThe reasons for the maintenance. Only valid for vms.\nCheck the MaintenanceReasons enum for the list of possible values.\n</pre>\n\n<code>repeated string maintenance_reasons = 140283267;</code>\n\n@param values The maintenanceReasons to add.\n@return This builder for chaining."}
    :gcp.foreign.com.google.protobuf/ProtocolStringList]
   [:maintenanceStatus
    {:optional true,
     :getter-doc
       "<pre>\n\nCheck the MaintenanceStatus enum for the list of possible values.\n</pre>\n\n<code>optional string maintenance_status = 81645214;</code>\n\n@return The maintenanceStatus.",
     :setter-doc
       "<pre>\n\nCheck the MaintenanceStatus enum for the list of possible values.\n</pre>\n\n<code>optional string maintenance_status = 81645214;</code>\n\n@param value The maintenanceStatus to set.\n@return This builder for chaining."}
    [:string {:gen/max 1}]]
   [:type
    {:optional true,
     :getter-doc
       "<pre>\nDefines the type of maintenance.\nCheck the Type enum for the list of possible values.\n</pre>\n\n<code>optional string type = 3575610;</code>\n\n@return The type.",
     :setter-doc
       "<pre>\nDefines the type of maintenance.\nCheck the Type enum for the list of possible values.\n</pre>\n\n<code>optional string type = 3575610;</code>\n\n@param value The type to set.\n@return This builder for chaining."}
    [:string {:gen/max 1}]]
   [:windowEndTime
    {:optional true,
     :getter-doc
       "<pre>\nThe time by which the maintenance disruption will be completed.\nThis timestamp value is in RFC3339 text format.\n</pre>\n\n<code>optional string window_end_time = 271816480;</code>\n\n@return The windowEndTime.",
     :setter-doc
       "<pre>\nThe time by which the maintenance disruption will be completed.\nThis timestamp value is in RFC3339 text format.\n</pre>\n\n<code>optional string window_end_time = 271816480;</code>\n\n@param value The windowEndTime to set.\n@return This builder for chaining."}
    [:string {:gen/max 1}]]
   [:windowStartTime
    {:optional true,
     :getter-doc
       "<pre>\nThe current start time of the maintenance window.\nThis timestamp value is in RFC3339 text format.\n</pre>\n\n<code>optional string window_start_time = 473061433;</code>\n\n@return The windowStartTime.",
     :setter-doc
       "<pre>\nThe current start time of the maintenance window.\nThis timestamp value is in RFC3339 text format.\n</pre>\n\n<code>optional string window_start_time = 473061433;</code>\n\n@param value The windowStartTime to set.\n@return This builder for chaining."}
    [:string {:gen/max 1}]]])

(global/include-registry!
  "gcp.compute.v1.UpcomingMaintenance"
  {:gcp.compute.v1/UpcomingMaintenance schema,
   :gcp.compute.v1/UpcomingMaintenance.MaintenanceReasons
     MaintenanceReasons-schema,
   :gcp.compute.v1/UpcomingMaintenance.MaintenanceStatus
     MaintenanceStatus-schema,
   :gcp.compute.v1/UpcomingMaintenance.Type Type-schema})