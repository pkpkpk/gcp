;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.compute.v1.ResourceStatus
  {:doc
     "<pre>\nContains output only fields.\nUse this sub-message for actual values set on Instance attributes as compared\nto the value requested by the user (intent) in their instance CRUD calls.\n</pre>\n\nProtobuf type {@code google.cloud.compute.v1.ResourceStatus}"
   :file-git-sha "9337a93a7e9f73494d23fbc2fae05df2d4318f11"
   :fqcn "com.google.cloud.compute.v1.ResourceStatus"
   :gcp.dev/certification
     {:base-seed 1798810100414
      :manifest "0d7d1630-c692-5ac3-a86c-a90a31a782c7"
      :passed-stages
        {:smoke 1798810100414 :standard 1798810100415 :stress 1798810100416}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T13:28:20.431979969Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let some? when])
  (:require [gcp.compute.v1.ResourceStatusEffectiveInstanceMetadata :as
             ResourceStatusEffectiveInstanceMetadata]
            [gcp.compute.v1.ResourceStatusPhysicalHostTopology :as
             ResourceStatusPhysicalHostTopology]
            [gcp.compute.v1.ResourceStatusReservationConsumptionInfo :as
             ResourceStatusReservationConsumptionInfo]
            [gcp.compute.v1.ResourceStatusScheduling :as
             ResourceStatusScheduling]
            [gcp.compute.v1.ResourceStatusShutdownDetails :as
             ResourceStatusShutdownDetails]
            [gcp.compute.v1.UpcomingMaintenance :as UpcomingMaintenance]
            [gcp.global :as global])
  (:import [com.google.cloud.compute.v1 ResourceStatus ResourceStatus$Builder]))

(declare from-edn to-edn)

(defn ^ResourceStatus from-edn
  [arg]
  (global/strict! :gcp.compute.v1/ResourceStatus arg :from-edn)
  (let [builder (ResourceStatus/newBuilder)]
    (when (some? (get arg :effectiveInstanceMetadata))
      (.setEffectiveInstanceMetadata
        builder
        (ResourceStatusEffectiveInstanceMetadata/from-edn
          (get arg :effectiveInstanceMetadata))))
    (when (some? (get arg :physicalHost))
      (.setPhysicalHost builder (get arg :physicalHost)))
    (when (some? (get arg :physicalHostTopology))
      (.setPhysicalHostTopology builder
                                (ResourceStatusPhysicalHostTopology/from-edn
                                  (get arg :physicalHostTopology))))
    (when (some? (get arg :reservationConsumptionInfo))
      (.setReservationConsumptionInfo
        builder
        (ResourceStatusReservationConsumptionInfo/from-edn
          (get arg :reservationConsumptionInfo))))
    (when (some? (get arg :scheduling))
      (.setScheduling builder
                      (ResourceStatusScheduling/from-edn (get arg
                                                              :scheduling))))
    (when (some? (get arg :shutdownDetails))
      (.setShutdownDetails builder
                           (ResourceStatusShutdownDetails/from-edn
                             (get arg :shutdownDetails))))
    (when (some? (get arg :upcomingMaintenance))
      (.setUpcomingMaintenance builder
                               (UpcomingMaintenance/from-edn
                                 (get arg :upcomingMaintenance))))
    (.build builder)))

(defn to-edn
  [^ResourceStatus arg]
  (when arg
    (let [res
            (cond-> {}
              (.hasEffectiveInstanceMetadata arg)
                (assoc :effectiveInstanceMetadata
                  (ResourceStatusEffectiveInstanceMetadata/to-edn
                    (.getEffectiveInstanceMetadata arg)))
              (.hasPhysicalHost arg) (assoc :physicalHost
                                       (.getPhysicalHost arg))
              (.hasPhysicalHostTopology arg)
                (assoc :physicalHostTopology
                  (ResourceStatusPhysicalHostTopology/to-edn
                    (.getPhysicalHostTopology arg)))
              (.hasReservationConsumptionInfo arg)
                (assoc :reservationConsumptionInfo
                  (ResourceStatusReservationConsumptionInfo/to-edn
                    (.getReservationConsumptionInfo arg)))
              (.hasScheduling arg) (assoc :scheduling
                                     (ResourceStatusScheduling/to-edn
                                       (.getScheduling arg)))
              (.hasShutdownDetails arg) (assoc :shutdownDetails
                                          (ResourceStatusShutdownDetails/to-edn
                                            (.getShutdownDetails arg)))
              (.hasUpcomingMaintenance arg)
                (assoc :upcomingMaintenance
                  (UpcomingMaintenance/to-edn (.getUpcomingMaintenance arg))))]
      (global/strict! :gcp.compute.v1/ResourceStatus res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nContains output only fields.\nUse this sub-message for actual values set on Instance attributes as compared\nto the value requested by the user (intent) in their instance CRUD calls.\n</pre>\n\nProtobuf type {@code google.cloud.compute.v1.ResourceStatus}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.compute.v1/ResourceStatus}
   [:effectiveInstanceMetadata
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. [Output Only] Effective metadata is a field that consolidates project,\nzonal instance settings, and instance-level predefined metadata keys to\nprovide the overridden value for those metadata keys at the instance level.\n</pre>\n\n<code>\noptional .google.cloud.compute.v1.ResourceStatusEffectiveInstanceMetadata effective_instance_metadata = 55052033;\n</code>\n\n@return The effectiveInstanceMetadata."}
    :gcp.compute.v1/ResourceStatusEffectiveInstanceMetadata]
   [:physicalHost
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. [Output Only] The precise location of your instance within the zone's data\ncenter, including the block, sub-block, and host. The field is formatted as\nfollows: blockId/subBlockId/hostId.\n</pre>\n\n<code>optional string physical_host = 464370704;</code>\n\n@return The physicalHost."}
    [:string {:gen/max 1}]]
   [:physicalHostTopology
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. [Output Only] A series of fields containing the global name of the Compute\nEngine cluster, as well as the ID of the block, sub-block, and host on\nwhich the running instance is located.\n</pre>\n\n<code>\noptional .google.cloud.compute.v1.ResourceStatusPhysicalHostTopology physical_host_topology = 390842814;\n</code>\n\n@return The physicalHostTopology."}
    :gcp.compute.v1/ResourceStatusPhysicalHostTopology]
   [:reservationConsumptionInfo
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. [Output Only] Reservation information that the instance is consuming from.\n</pre>\n\n<code>\noptional .google.cloud.compute.v1.ResourceStatusReservationConsumptionInfo reservation_consumption_info = 201056997;\n</code>\n\n@return The reservationConsumptionInfo."}
    :gcp.compute.v1/ResourceStatusReservationConsumptionInfo]
   [:scheduling
    {:optional true,
     :getter-doc
       "<code>optional .google.cloud.compute.v1.ResourceStatusScheduling scheduling = 386688404;</code>\n\n@return The scheduling.",
     :setter-doc
       "<code>optional .google.cloud.compute.v1.ResourceStatusScheduling scheduling = 386688404;\n</code>"}
    :gcp.compute.v1/ResourceStatusScheduling]
   [:shutdownDetails
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. [Output Only] Details about the instance stopping state.\n</pre>\n\n<code>\noptional .google.cloud.compute.v1.ResourceStatusShutdownDetails shutdown_details = 15198553;\n</code>\n\n@return The shutdownDetails."}
    :gcp.compute.v1/ResourceStatusShutdownDetails]
   [:upcomingMaintenance
    {:optional true,
     :getter-doc
       "<code>optional .google.cloud.compute.v1.UpcomingMaintenance upcoming_maintenance = 227348592;\n</code>\n\n@return The upcomingMaintenance.",
     :setter-doc
       "<code>optional .google.cloud.compute.v1.UpcomingMaintenance upcoming_maintenance = 227348592;\n</code>"}
    :gcp.compute.v1/UpcomingMaintenance]])

(global/include-registry! "gcp.compute.v1.ResourceStatus"
                          {:gcp.compute.v1/ResourceStatus schema})