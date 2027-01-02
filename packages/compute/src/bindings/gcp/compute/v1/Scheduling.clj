;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.compute.v1.Scheduling
  {:doc
     "Sets the scheduling options for an Instance.\n\nProtobuf type `google.cloud.compute.v1.Scheduling`"
   :file-git-sha "75944f3ef3597403f76da765f8eb1091b0401537"
   :fqcn "com.google.cloud.compute.v1.Scheduling"
   :gcp.dev/certification
     {:base-seed 1798842824869
      :manifest "0d7d1630-c692-5ac3-a86c-a90a31a782c7"
      :passed-stages
        {:smoke 1798842824869 :standard 1798842824870 :stress 1798842824871}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:33:44.890168750Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get int let mapv seq some? when])
  (:require [gcp.compute.v1.Duration :as Duration]
            [gcp.compute.v1.SchedulingGracefulShutdown :as
             SchedulingGracefulShutdown]
            [gcp.compute.v1.SchedulingNodeAffinity :as SchedulingNodeAffinity]
            [gcp.compute.v1.SchedulingOnInstanceStopAction :as
             SchedulingOnInstanceStopAction]
            [gcp.global :as global])
  (:import [com.google.cloud.compute.v1 Scheduling Scheduling$Builder
            Scheduling$InstanceTerminationAction Scheduling$OnHostMaintenance
            Scheduling$ProtectionTier Scheduling$ProvisioningModel]))

(declare from-edn
         to-edn
         InstanceTerminationAction-from-edn
         InstanceTerminationAction-to-edn
         OnHostMaintenance-from-edn
         OnHostMaintenance-to-edn
         ProtectionTier-from-edn
         ProtectionTier-to-edn
         ProvisioningModel-from-edn
         ProvisioningModel-to-edn)

(def InstanceTerminationAction-schema
  [:enum
   {:closed true,
    :doc
      "Specifies the termination action for the instance.\n\nProtobuf enum `google.cloud.compute.v1.Scheduling.InstanceTerminationAction`",
    :gcp/category :nested/enum,
    :gcp/key :gcp.compute.v1/Scheduling.InstanceTerminationAction}
   "UNDEFINED_INSTANCE_TERMINATION_ACTION" "DELETE"
   "INSTANCE_TERMINATION_ACTION_UNSPECIFIED" "STOP"])

(def OnHostMaintenance-schema
  [:enum
   {:closed true,
    :doc
      "Defines the maintenance behavior for this instance. For standard instances,\nthe default behavior is MIGRATE. Forpreemptible instances,\nthe default and only possible behavior is TERMINATE. For more\ninformation, see\nSet\nVM host maintenance policy.\n\nProtobuf enum `google.cloud.compute.v1.Scheduling.OnHostMaintenance`",
    :gcp/category :nested/enum,
    :gcp/key :gcp.compute.v1/Scheduling.OnHostMaintenance}
   "UNDEFINED_ON_HOST_MAINTENANCE" "MIGRATE" "TERMINATE"])

(def ProtectionTier-schema
  [:enum
   {:closed true,
    :doc
      "Protection tier for the workload which specifies the workload\nexpectations in the event of infrastructure failures at data center\n(e.g. power and/or cooling failures).\n\nProtobuf enum `google.cloud.compute.v1.Scheduling.ProtectionTier`",
    :gcp/category :nested/enum,
    :gcp/key :gcp.compute.v1/Scheduling.ProtectionTier}
   "UNDEFINED_PROTECTION_TIER" "PROTECTION_TIER_CAPACITY_OPTIMIZED"
   "PROTECTION_TIER_STANDARD" "PROTECTION_TIER_UNSPECIFIED"])

(def ProvisioningModel-schema
  [:enum
   {:closed true,
    :doc
      "Specifies the provisioning model of the instance.\n\nProtobuf enum `google.cloud.compute.v1.Scheduling.ProvisioningModel`",
    :gcp/category :nested/enum,
    :gcp/key :gcp.compute.v1/Scheduling.ProvisioningModel}
   "UNDEFINED_PROVISIONING_MODEL" "FLEX_START" "RESERVATION_BOUND" "SPOT"
   "STANDARD"])

(defn ^Scheduling from-edn
  [arg]
  (global/strict! :gcp.compute.v1/Scheduling arg :from-edn)
  (let [builder (Scheduling/newBuilder)]
    (when (some? (get arg :automaticRestart))
      (.setAutomaticRestart builder (get arg :automaticRestart)))
    (when (some? (get arg :availabilityDomain))
      (.setAvailabilityDomain builder (int (get arg :availabilityDomain))))
    (when (some? (get arg :exposeHostTopology))
      (.setExposeHostTopology builder (get arg :exposeHostTopology)))
    (when (some? (get arg :gracefulShutdown))
      (.setGracefulShutdown builder
                            (SchedulingGracefulShutdown/from-edn
                              (get arg :gracefulShutdown))))
    (when (some? (get arg :hostErrorTimeoutSeconds))
      (.setHostErrorTimeoutSeconds builder
                                   (int (get arg :hostErrorTimeoutSeconds))))
    (when (some? (get arg :instanceTerminationAction))
      (.setInstanceTerminationAction builder
                                     (get arg :instanceTerminationAction)))
    (when (some? (get arg :localSsdRecoveryTimeout))
      (.setLocalSsdRecoveryTimeout builder
                                   (Duration/from-edn
                                     (get arg :localSsdRecoveryTimeout))))
    (when (some? (get arg :locationHint))
      (.setLocationHint builder (get arg :locationHint)))
    (when (some? (get arg :maxRunDuration))
      (.setMaxRunDuration builder
                          (Duration/from-edn (get arg :maxRunDuration))))
    (when (some? (get arg :minNodeCpus))
      (.setMinNodeCpus builder (int (get arg :minNodeCpus))))
    (when (seq (get arg :nodeAffinities))
      (.addAllNodeAffinities builder
                             (mapv SchedulingNodeAffinity/from-edn
                               (get arg :nodeAffinities))))
    (when (some? (get arg :onHostMaintenance))
      (.setOnHostMaintenance builder (get arg :onHostMaintenance)))
    (when (some? (get arg :onInstanceStopAction))
      (.setOnInstanceStopAction builder
                                (SchedulingOnInstanceStopAction/from-edn
                                  (get arg :onInstanceStopAction))))
    (when (some? (get arg :preemptible))
      (.setPreemptible builder (get arg :preemptible)))
    (when (some? (get arg :preemptionNoticeDuration))
      (.setPreemptionNoticeDuration builder
                                    (Duration/from-edn
                                      (get arg :preemptionNoticeDuration))))
    (when (some? (get arg :protectionTier))
      (.setProtectionTier builder (get arg :protectionTier)))
    (when (some? (get arg :provisioningModel))
      (.setProvisioningModel builder (get arg :provisioningModel)))
    (when (some? (get arg :skipGuestOsShutdown))
      (.setSkipGuestOsShutdown builder (get arg :skipGuestOsShutdown)))
    (when (some? (get arg :terminationTime))
      (.setTerminationTime builder (get arg :terminationTime)))
    (.build builder)))

(defn to-edn
  [^Scheduling arg]
  (when arg
    (let [res (cond-> {}
                (.hasAutomaticRestart arg) (assoc :automaticRestart
                                             (.getAutomaticRestart arg))
                (.hasAvailabilityDomain arg) (assoc :availabilityDomain
                                               (.getAvailabilityDomain arg))
                (.hasExposeHostTopology arg) (assoc :exposeHostTopology
                                               (.getExposeHostTopology arg))
                (.hasGracefulShutdown arg) (assoc :gracefulShutdown
                                             (SchedulingGracefulShutdown/to-edn
                                               (.getGracefulShutdown arg)))
                (.hasHostErrorTimeoutSeconds arg)
                  (assoc :hostErrorTimeoutSeconds
                    (.getHostErrorTimeoutSeconds arg))
                (.hasInstanceTerminationAction arg)
                  (assoc :instanceTerminationAction
                    (.getInstanceTerminationAction arg))
                (.hasLocalSsdRecoveryTimeout arg)
                  (assoc :localSsdRecoveryTimeout
                    (Duration/to-edn (.getLocalSsdRecoveryTimeout arg)))
                (.hasLocationHint arg) (assoc :locationHint
                                         (.getLocationHint arg))
                (.hasMaxRunDuration arg) (assoc :maxRunDuration
                                           (Duration/to-edn (.getMaxRunDuration
                                                              arg)))
                (.hasMinNodeCpus arg) (assoc :minNodeCpus (.getMinNodeCpus arg))
                (seq (.getNodeAffinitiesList arg))
                  (assoc :nodeAffinities
                    (mapv SchedulingNodeAffinity/to-edn
                      (.getNodeAffinitiesList arg)))
                (.hasOnHostMaintenance arg) (assoc :onHostMaintenance
                                              (.getOnHostMaintenance arg))
                (.hasOnInstanceStopAction arg)
                  (assoc :onInstanceStopAction
                    (SchedulingOnInstanceStopAction/to-edn
                      (.getOnInstanceStopAction arg)))
                (.hasPreemptible arg) (assoc :preemptible (.getPreemptible arg))
                (.hasPreemptionNoticeDuration arg)
                  (assoc :preemptionNoticeDuration
                    (Duration/to-edn (.getPreemptionNoticeDuration arg)))
                (.hasProtectionTier arg) (assoc :protectionTier
                                           (.getProtectionTier arg))
                (.hasProvisioningModel arg) (assoc :provisioningModel
                                              (.getProvisioningModel arg))
                (.hasSkipGuestOsShutdown arg) (assoc :skipGuestOsShutdown
                                                (.getSkipGuestOsShutdown arg))
                (.hasTerminationTime arg) (assoc :terminationTime
                                            (.getTerminationTime arg)))]
      (global/strict! :gcp.compute.v1/Scheduling res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Sets the scheduling options for an Instance.\n\nProtobuf type `google.cloud.compute.v1.Scheduling`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.compute.v1/Scheduling}
   [:automaticRestart
    {:optional true,
     :doc
       "Specifies whether the instance should be automatically restarted if it is\nterminated by Compute Engine (not terminated by a user). You can only set\nthe automatic restart option for standard instances.Preemptible instances\ncannot be automatically restarted.\n\nBy default, this is set to true so an instance is\nautomatically restarted if it is terminated by Compute Engine.\n\n`optional bool automatic_restart = 350821371;`"}
    :boolean]
   [:availabilityDomain
    {:optional true,
     :doc
       "Specifies the availability domain to place the instance in. The value\nmust be a number between 1 and the number of availability domains\nspecified in the spread placement policy attached to the instance.\n\n`optional int32 availability_domain = 252514344;`"}
    :i32]
   [:exposeHostTopology
    {:optional true,
     :doc
       "This optional flag exposes the hashed physical host ID in the\nResourceStatus resource of the VM.\n\n`optional bool expose_host_topology = 428530155;`"}
    :boolean]
   [:gracefulShutdown
    {:optional true,
     :doc
       "`optional .google.cloud.compute.v1.SchedulingGracefulShutdown graceful_shutdown = 226325136;`"}
    :gcp.compute.v1/SchedulingGracefulShutdown]
   [:hostErrorTimeoutSeconds
    {:optional true,
     :doc
       "Specify the time in seconds for host error detection, the value must be\nwithin the range of [90, 330] with the increment of 30, if unset, the\ndefault behavior of host error recovery will be used.\n\n`optional int32 host_error_timeout_seconds = 408317459;`"}
    :i32]
   [:instanceTerminationAction
    {:optional true,
     :doc
       "Specifies the termination action for the instance.\nCheck the InstanceTerminationAction enum for the list of possible values.\n\n`optional string instance_termination_action = 107380667;`"}
    [:string {:gen/max 1}]]
   [:localSsdRecoveryTimeout
    {:optional true,
     :doc
       "Specifies the maximum amount of time a Local Ssd Vm should wait while\nrecovery of the Local Ssd state is attempted. Its value should be in\nbetween 0 and 168 hours with hour granularity and the default value being 1\nhour.\n\n`optional .google.cloud.compute.v1.Duration local_ssd_recovery_timeout = 268015590;`"}
    :gcp.compute.v1/Duration]
   [:locationHint
    {:optional true,
     :doc
       "An opaque location hint used to place the instance close to other\nresources.\nThis field is for use by internal tools that use the public API.\n\n`optional string location_hint = 350519505;`"}
    [:string {:gen/max 1}]]
   [:maxRunDuration
    {:optional true,
     :doc
       "Specifies the max run duration for the given instance. If specified,\nthe instance termination action will be performed at the end of the run\nduration.\n\n`optional .google.cloud.compute.v1.Duration max_run_duration = 430839747;`"}
    :gcp.compute.v1/Duration]
   [:minNodeCpus
    {:optional true,
     :doc
       "The minimum number of virtual CPUs this instance will consume when running\non a sole-tenant node.\n\n`optional int32 min_node_cpus = 317231675;`"}
    :i32]
   [:nodeAffinities
    {:optional true,
     :doc
       "A set of node affinity and anti-affinity configurations. Refer toConfiguring node\naffinity for more information.\nOverrides reservationAffinity.\n\n`repeated .google.cloud.compute.v1.SchedulingNodeAffinity node_affinities = 461799971;`"}
    [:sequential {:min 1, :gen/max 2} :gcp.compute.v1/SchedulingNodeAffinity]]
   [:onHostMaintenance
    {:optional true,
     :doc
       "Defines the maintenance behavior for this instance. For standard instances,\nthe default behavior is MIGRATE. Forpreemptible instances,\nthe default and only possible behavior is TERMINATE. For more\ninformation, see\nSet\nVM host maintenance policy.\nCheck the OnHostMaintenance enum for the list of possible values.\n\n`optional string on_host_maintenance = 64616796;`"}
    [:string {:gen/max 1}]]
   [:onInstanceStopAction
    {:optional true,
     :doc
       "`optional .google.cloud.compute.v1.SchedulingOnInstanceStopAction on_instance_stop_action = 529876681;`"}
    :gcp.compute.v1/SchedulingOnInstanceStopAction]
   [:preemptible
    {:optional true,
     :doc
       "Defines whether the instance is preemptible. This can only be set during\ninstance creation or while the instance isstopped and\ntherefore, in a `TERMINATED` state. SeeInstance Life\nCycle for more information on the possible instance states.\n\n`optional bool preemptible = 324203169;`"}
    :boolean]
   [:preemptionNoticeDuration
    {:optional true,
     :doc
       "Specifies the Metadata Service preemption notice duration before the GCE ACPI G2\nSoft Off signal is triggered for Spot VMs only. If not specified,\nthere will be no wait before the G2 Soft Off signal is triggered.\n\n`optional .google.cloud.compute.v1.Duration preemption_notice_duration = 486176437;`"}
    :gcp.compute.v1/Duration]
   [:protectionTier
    {:optional true,
     :doc
       "Protection tier for the workload which specifies the workload\nexpectations in the event of infrastructure failures at data center\n(e.g. power and/or cooling failures).\nCheck the ProtectionTier enum for the list of possible values.\n\n`optional string protection_tier = 503959432;`"}
    [:string {:gen/max 1}]]
   [:provisioningModel
    {:optional true,
     :doc
       "Specifies the provisioning model of the instance.\nCheck the ProvisioningModel enum for the list of possible values.\n\n`optional string provisioning_model = 494423;`"}
    [:string {:gen/max 1}]]
   [:skipGuestOsShutdown
    {:optional true,
     :doc
       "Defines whether GCE ACPI G2 Soft\nOff signal should be skipped during shutdown operation of VM.\n\nDefault is false, meaning there will be 120 seconds between GCE ACPI G2 Soft\nOff and ACPI G3 Mechanical\nOff for Standard VMs and 30 seconds for Spot VMs.\n\n`optional bool skip_guest_os_shutdown = 201662378;`"}
    :boolean]
   [:terminationTime
    {:optional true,
     :doc
       "Specifies the timestamp, when the instance will be terminated, inRFC3339 text format. If specified, the instance\ntermination action will be performed at the termination time.\n\n`optional string termination_time = 428082984;`"}
    [:string {:gen/max 1}]]])

(global/include-registry!
  "gcp.compute.v1.Scheduling"
  {:gcp.compute.v1/Scheduling schema,
   :gcp.compute.v1/Scheduling.InstanceTerminationAction
     InstanceTerminationAction-schema,
   :gcp.compute.v1/Scheduling.OnHostMaintenance OnHostMaintenance-schema,
   :gcp.compute.v1/Scheduling.ProtectionTier ProtectionTier-schema,
   :gcp.compute.v1/Scheduling.ProvisioningModel ProvisioningModel-schema})