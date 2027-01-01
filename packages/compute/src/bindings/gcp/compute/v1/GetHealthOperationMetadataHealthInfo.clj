;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.compute.v1.GetHealthOperationMetadataHealthInfo
  {:doc
     "<pre>\nHealth information.\n</pre>\n\nProtobuf type {@code google.cloud.compute.v1.GetHealthOperationMetadataHealthInfo}"
   :file-git-sha "99530c7cbc0754ddced3354182492c6be6d49785"
   :fqcn "com.google.cloud.compute.v1.GetHealthOperationMetadataHealthInfo"
   :gcp.dev/certification
     {:base-seed 1798810101555
      :manifest "0d7d1630-c692-5ac3-a86c-a90a31a782c7"
      :passed-stages
        {:smoke 1798810101555 :standard 1798810101556 :stress 1798810101557}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T13:28:21.559910250Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let some? when])
  (:require [gcp.global :as global])
  (:import [com.google.cloud.compute.v1 GetHealthOperationMetadataHealthInfo
            GetHealthOperationMetadataHealthInfo$AvailabilitySloStatus
            GetHealthOperationMetadataHealthInfo$Builder
            GetHealthOperationMetadataHealthInfo$HealthStatus
            GetHealthOperationMetadataHealthInfo$RepairCategory
            GetHealthOperationMetadataHealthInfo$UnhealthyReason]))

(declare from-edn
         to-edn
         AvailabilitySloStatus-from-edn
         AvailabilitySloStatus-to-edn
         HealthStatus-from-edn
         HealthStatus-to-edn
         RepairCategory-from-edn
         RepairCategory-to-edn
         UnhealthyReason-from-edn
         UnhealthyReason-to-edn)

(def AvailabilitySloStatus-schema
  [:enum
   {:closed true,
    :doc
      "<pre>\nOutput only. The availability SLO status.\n</pre>\n\nProtobuf enum {@code\ngoogle.cloud.compute.v1.GetHealthOperationMetadataHealthInfo.AvailabilitySloStatus}",
    :gcp/category :nested/enum,
    :gcp/key
      :gcp.compute.v1/GetHealthOperationMetadataHealthInfo.AvailabilitySloStatus}
   "UNDEFINED_AVAILABILITY_SLO_STATUS" "AVAILABILITY_SLO_STATUS_IN_SLO"
   "AVAILABILITY_SLO_STATUS_OUT_OF_SLO" "AVAILABILITY_SLO_STATUS_SLO_UNKNOWN"
   "AVAILABILITY_SLO_STATUS_UNSPECIFIED"])

(def HealthStatus-schema
  [:enum
   {:closed true,
    :doc
      "<pre>\nOutput only. The health status.\n</pre>\n\nProtobuf enum {@code google.cloud.compute.v1.GetHealthOperationMetadataHealthInfo.HealthStatus}",
    :gcp/category :nested/enum,
    :gcp/key :gcp.compute.v1/GetHealthOperationMetadataHealthInfo.HealthStatus}
   "UNDEFINED_HEALTH_STATUS" "HEALTH_STATUS_HEALTHY" "HEALTH_STATUS_UNHEALTHY"
   "HEALTH_STATUS_UNSPECIFIED"])

(def RepairCategory-schema
  [:enum
   {:closed true,
    :doc
      "<pre>\nOutput only. The repair category.\n</pre>\n\nProtobuf enum {@code\ngoogle.cloud.compute.v1.GetHealthOperationMetadataHealthInfo.RepairCategory}",
    :gcp/category :nested/enum,
    :gcp/key
      :gcp.compute.v1/GetHealthOperationMetadataHealthInfo.RepairCategory}
   "UNDEFINED_REPAIR_CATEGORY" "REPAIR_CATEGORY_CRITICAL_FAILURE"
   "REPAIR_CATEGORY_EMERGENT_MAINTENANCE" "REPAIR_CATEGORY_PLANNED_MAINTENANCE"
   "REPAIR_CATEGORY_UNSPECIFIED" "REPAIR_CATEGORY_USER_REPORTED_FAULT"])

(def UnhealthyReason-schema
  [:enum
   {:closed true,
    :doc
      "<pre>\nOutput only. The reason for unhealthy status.\n</pre>\n\nProtobuf enum {@code\ngoogle.cloud.compute.v1.GetHealthOperationMetadataHealthInfo.UnhealthyReason}",
    :gcp/category :nested/enum,
    :gcp/key
      :gcp.compute.v1/GetHealthOperationMetadataHealthInfo.UnhealthyReason}
   "UNDEFINED_UNHEALTHY_REASON" "UNHEALTHY_REASON_PENDING_USER_APPROVAL"
   "UNHEALTHY_REASON_REPAIRING" "UNHEALTHY_REASON_UNSCHEDULABLE"
   "UNHEALTHY_REASON_UNSPECIFIED"])

(defn ^GetHealthOperationMetadataHealthInfo from-edn
  [arg]
  (global/strict! :gcp.compute.v1/GetHealthOperationMetadataHealthInfo
                  arg
                  :from-edn)
  (let [builder (GetHealthOperationMetadataHealthInfo/newBuilder)]
    (when (some? (get arg :availabilitySloStatus))
      (.setAvailabilitySloStatus builder (get arg :availabilitySloStatus)))
    (when (some? (get arg :healthStatus))
      (.setHealthStatus builder (get arg :healthStatus)))
    (when (some? (get arg :repairCategory))
      (.setRepairCategory builder (get arg :repairCategory)))
    (when (some? (get arg :unhealthyReason))
      (.setUnhealthyReason builder (get arg :unhealthyReason)))
    (when (some? (get arg :updateTime))
      (.setUpdateTime builder (get arg :updateTime)))
    (.build builder)))

(defn to-edn
  [^GetHealthOperationMetadataHealthInfo arg]
  (when arg
    (let [res (cond-> {}
                (.hasAvailabilitySloStatus arg)
                  (assoc :availabilitySloStatus (.getAvailabilitySloStatus arg))
                (.hasHealthStatus arg) (assoc :healthStatus
                                         (.getHealthStatus arg))
                (.hasRepairCategory arg) (assoc :repairCategory
                                           (.getRepairCategory arg))
                (.hasUnhealthyReason arg) (assoc :unhealthyReason
                                            (.getUnhealthyReason arg))
                (.hasUpdateTime arg) (assoc :updateTime (.getUpdateTime arg)))]
      (global/strict! :gcp.compute.v1/GetHealthOperationMetadataHealthInfo
                      res
                      :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nHealth information.\n</pre>\n\nProtobuf type {@code google.cloud.compute.v1.GetHealthOperationMetadataHealthInfo}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.compute.v1/GetHealthOperationMetadataHealthInfo}
   [:availabilitySloStatus
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. The availability SLO status.\nCheck the AvailabilitySloStatus enum for the list of possible values.\n</pre>\n\n<code>optional string availability_slo_status = 255971455;</code>\n\n@return The availabilitySloStatus."}
    [:string {:gen/max 1}]]
   [:healthStatus
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. The health status.\nCheck the HealthStatus enum for the list of possible values.\n</pre>\n\n<code>optional string health_status = 380545845;</code>\n\n@return The healthStatus."}
    [:string {:gen/max 1}]]
   [:repairCategory
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. The repair category.\nCheck the RepairCategory enum for the list of possible values.\n</pre>\n\n<code>optional string repair_category = 113376624;</code>\n\n@return The repairCategory."}
    [:string {:gen/max 1}]]
   [:unhealthyReason
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. The reason for unhealthy status.\nCheck the UnhealthyReason enum for the list of possible values.\n</pre>\n\n<code>optional string unhealthy_reason = 448838143;</code>\n\n@return The unhealthyReason."}
    [:string {:gen/max 1}]]
   [:updateTime
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. The time when health info was updated.\n</pre>\n\n<code>optional string update_time = 500295811;</code>\n\n@return The updateTime."}
    [:string {:gen/max 1}]]])

(global/include-registry!
  "gcp.compute.v1.GetHealthOperationMetadataHealthInfo"
  {:gcp.compute.v1/GetHealthOperationMetadataHealthInfo schema,
   :gcp.compute.v1/GetHealthOperationMetadataHealthInfo.AvailabilitySloStatus
     AvailabilitySloStatus-schema,
   :gcp.compute.v1/GetHealthOperationMetadataHealthInfo.HealthStatus
     HealthStatus-schema,
   :gcp.compute.v1/GetHealthOperationMetadataHealthInfo.RepairCategory
     RepairCategory-schema,
   :gcp.compute.v1/GetHealthOperationMetadataHealthInfo.UnhealthyReason
     UnhealthyReason-schema})