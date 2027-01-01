;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.compute.v1.Scheduling
  {:doc
     "<pre>\nSets the scheduling options for an Instance.\n</pre>\n\nProtobuf type {@code google.cloud.compute.v1.Scheduling}"
   :file-git-sha "75944f3ef3597403f76da765f8eb1091b0401537"
   :fqcn "com.google.cloud.compute.v1.Scheduling"
   :gcp.dev/certification
     {:base-seed 1798810098531
      :manifest "0d7d1630-c692-5ac3-a86c-a90a31a782c7"
      :passed-stages
        {:smoke 1798810098531 :standard 1798810098532 :stress 1798810098533}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T13:28:18.553635399Z"}}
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
      "<pre>\nSpecifies the termination action for the instance.\n</pre>\n\nProtobuf enum {@code google.cloud.compute.v1.Scheduling.InstanceTerminationAction}",
    :gcp/category :nested/enum,
    :gcp/key :gcp.compute.v1/Scheduling.InstanceTerminationAction}
   "UNDEFINED_INSTANCE_TERMINATION_ACTION" "DELETE"
   "INSTANCE_TERMINATION_ACTION_UNSPECIFIED" "STOP"])

(def OnHostMaintenance-schema
  [:enum
   {:closed true,
    :doc
      "<pre>\nDefines the maintenance behavior for this instance. For standard instances,\nthe default behavior is MIGRATE. Forpreemptible instances,\nthe default and only possible behavior is TERMINATE. For more\ninformation, see\nSet\nVM host maintenance policy.\n</pre>\n\nProtobuf enum {@code google.cloud.compute.v1.Scheduling.OnHostMaintenance}",
    :gcp/category :nested/enum,
    :gcp/key :gcp.compute.v1/Scheduling.OnHostMaintenance}
   "UNDEFINED_ON_HOST_MAINTENANCE" "MIGRATE" "TERMINATE"])

(def ProtectionTier-schema
  [:enum
   {:closed true,
    :doc
      "<pre>\nProtection tier for the workload which specifies the workload\nexpectations in the event of infrastructure failures at data center\n(e.g. power and/or cooling failures).\n</pre>\n\nProtobuf enum {@code google.cloud.compute.v1.Scheduling.ProtectionTier}",
    :gcp/category :nested/enum,
    :gcp/key :gcp.compute.v1/Scheduling.ProtectionTier}
   "UNDEFINED_PROTECTION_TIER" "PROTECTION_TIER_CAPACITY_OPTIMIZED"
   "PROTECTION_TIER_STANDARD" "PROTECTION_TIER_UNSPECIFIED"])

(def ProvisioningModel-schema
  [:enum
   {:closed true,
    :doc
      "<pre>\nSpecifies the provisioning model of the instance.\n</pre>\n\nProtobuf enum {@code google.cloud.compute.v1.Scheduling.ProvisioningModel}",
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
      "<pre>\nSets the scheduling options for an Instance.\n</pre>\n\nProtobuf type {@code google.cloud.compute.v1.Scheduling}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.compute.v1/Scheduling}
   [:automaticRestart
    {:optional true,
     :getter-doc
       "<pre>\nSpecifies whether the instance should be automatically restarted if it is\nterminated by Compute Engine (not terminated by a user). You can only set\nthe automatic restart option for standard instances.Preemptible instances\ncannot be automatically restarted.\n\nBy default, this is set to true so an instance is\nautomatically restarted if it is terminated by Compute Engine.\n</pre>\n\n<code>optional bool automatic_restart = 350821371;</code>\n\n@return The automaticRestart.",
     :setter-doc
       "<pre>\nSpecifies whether the instance should be automatically restarted if it is\nterminated by Compute Engine (not terminated by a user). You can only set\nthe automatic restart option for standard instances.Preemptible instances\ncannot be automatically restarted.\n\nBy default, this is set to true so an instance is\nautomatically restarted if it is terminated by Compute Engine.\n</pre>\n\n<code>optional bool automatic_restart = 350821371;</code>\n\n@param value The automaticRestart to set.\n@return This builder for chaining."}
    :boolean]
   [:availabilityDomain
    {:optional true,
     :getter-doc
       "<pre>\nSpecifies the availability domain to place the instance in. The value\nmust be a number between 1 and the number of availability domains\nspecified in the spread placement policy attached to the instance.\n</pre>\n\n<code>optional int32 availability_domain = 252514344;</code>\n\n@return The availabilityDomain.",
     :setter-doc
       "<pre>\nSpecifies the availability domain to place the instance in. The value\nmust be a number between 1 and the number of availability domains\nspecified in the spread placement policy attached to the instance.\n</pre>\n\n<code>optional int32 availability_domain = 252514344;</code>\n\n@param value The availabilityDomain to set.\n@return This builder for chaining."}
    :i32]
   [:exposeHostTopology
    {:optional true,
     :getter-doc
       "<pre>\nThis optional flag exposes the hashed physical host ID in the\nResourceStatus resource of the VM.\n</pre>\n\n<code>optional bool expose_host_topology = 428530155;</code>\n\n@return The exposeHostTopology.",
     :setter-doc
       "<pre>\nThis optional flag exposes the hashed physical host ID in the\nResourceStatus resource of the VM.\n</pre>\n\n<code>optional bool expose_host_topology = 428530155;</code>\n\n@param value The exposeHostTopology to set.\n@return This builder for chaining."}
    :boolean]
   [:gracefulShutdown
    {:optional true,
     :getter-doc
       "<code>\noptional .google.cloud.compute.v1.SchedulingGracefulShutdown graceful_shutdown = 226325136;\n</code>\n\n@return The gracefulShutdown.",
     :setter-doc
       "<code>\noptional .google.cloud.compute.v1.SchedulingGracefulShutdown graceful_shutdown = 226325136;\n</code>"}
    :gcp.compute.v1/SchedulingGracefulShutdown]
   [:hostErrorTimeoutSeconds
    {:optional true,
     :getter-doc
       "<pre>\nSpecify the time in seconds for host error detection, the value must be\nwithin the range of [90, 330] with the increment of 30, if unset, the\ndefault behavior of host error recovery will be used.\n</pre>\n\n<code>optional int32 host_error_timeout_seconds = 408317459;</code>\n\n@return The hostErrorTimeoutSeconds.",
     :setter-doc
       "<pre>\nSpecify the time in seconds for host error detection, the value must be\nwithin the range of [90, 330] with the increment of 30, if unset, the\ndefault behavior of host error recovery will be used.\n</pre>\n\n<code>optional int32 host_error_timeout_seconds = 408317459;</code>\n\n@param value The hostErrorTimeoutSeconds to set.\n@return This builder for chaining."}
    :i32]
   [:instanceTerminationAction
    {:optional true,
     :getter-doc
       "<pre>\nSpecifies the termination action for the instance.\nCheck the InstanceTerminationAction enum for the list of possible values.\n</pre>\n\n<code>optional string instance_termination_action = 107380667;</code>\n\n@return The instanceTerminationAction.",
     :setter-doc
       "<pre>\nSpecifies the termination action for the instance.\nCheck the InstanceTerminationAction enum for the list of possible values.\n</pre>\n\n<code>optional string instance_termination_action = 107380667;</code>\n\n@param value The instanceTerminationAction to set.\n@return This builder for chaining."}
    [:string {:gen/max 1}]]
   [:localSsdRecoveryTimeout
    {:optional true,
     :getter-doc
       "<pre>\nSpecifies the maximum amount of time a Local Ssd Vm should wait while\nrecovery of the Local Ssd state is attempted. Its value should be in\nbetween 0 and 168 hours with hour granularity and the default value being 1\nhour.\n</pre>\n\n<code>optional .google.cloud.compute.v1.Duration local_ssd_recovery_timeout = 268015590;</code>\n\n@return The localSsdRecoveryTimeout.",
     :setter-doc
       "<pre>\nSpecifies the maximum amount of time a Local Ssd Vm should wait while\nrecovery of the Local Ssd state is attempted. Its value should be in\nbetween 0 and 168 hours with hour granularity and the default value being 1\nhour.\n</pre>\n\n<code>optional .google.cloud.compute.v1.Duration local_ssd_recovery_timeout = 268015590;\n</code>"}
    :gcp.compute.v1/Duration]
   [:locationHint
    {:optional true,
     :getter-doc
       "<pre>\nAn opaque location hint used to place the instance close to other\nresources.\nThis field is for use by internal tools that use the public API.\n</pre>\n\n<code>optional string location_hint = 350519505;</code>\n\n@return The locationHint.",
     :setter-doc
       "<pre>\nAn opaque location hint used to place the instance close to other\nresources.\nThis field is for use by internal tools that use the public API.\n</pre>\n\n<code>optional string location_hint = 350519505;</code>\n\n@param value The locationHint to set.\n@return This builder for chaining."}
    [:string {:gen/max 1}]]
   [:maxRunDuration
    {:optional true,
     :getter-doc
       "<pre>\nSpecifies the max run duration for the given instance. If specified,\nthe instance termination action will be performed at the end of the run\nduration.\n</pre>\n\n<code>optional .google.cloud.compute.v1.Duration max_run_duration = 430839747;</code>\n\n@return The maxRunDuration.",
     :setter-doc
       "<pre>\nSpecifies the max run duration for the given instance. If specified,\nthe instance termination action will be performed at the end of the run\nduration.\n</pre>\n\n<code>optional .google.cloud.compute.v1.Duration max_run_duration = 430839747;</code>"}
    :gcp.compute.v1/Duration]
   [:minNodeCpus
    {:optional true,
     :getter-doc
       "<pre>\nThe minimum number of virtual CPUs this instance will consume when running\non a sole-tenant node.\n</pre>\n\n<code>optional int32 min_node_cpus = 317231675;</code>\n\n@return The minNodeCpus.",
     :setter-doc
       "<pre>\nThe minimum number of virtual CPUs this instance will consume when running\non a sole-tenant node.\n</pre>\n\n<code>optional int32 min_node_cpus = 317231675;</code>\n\n@param value The minNodeCpus to set.\n@return This builder for chaining."}
    :i32]
   [:nodeAffinities
    {:optional true,
     :getter-doc
       "<pre>\nA set of node affinity and anti-affinity configurations. Refer toConfiguring node\naffinity for more information.\nOverrides reservationAffinity.\n</pre>\n\n<code>repeated .google.cloud.compute.v1.SchedulingNodeAffinity node_affinities = 461799971;\n</code>",
     :setter-doc
       "<pre>\nA set of node affinity and anti-affinity configurations. Refer toConfiguring node\naffinity for more information.\nOverrides reservationAffinity.\n</pre>\n\n<code>repeated .google.cloud.compute.v1.SchedulingNodeAffinity node_affinities = 461799971;\n</code>"}
    [:sequential {:min 1, :gen/max 2} :gcp.compute.v1/SchedulingNodeAffinity]]
   [:onHostMaintenance
    {:optional true,
     :getter-doc
       "<pre>\nDefines the maintenance behavior for this instance. For standard instances,\nthe default behavior is MIGRATE. Forpreemptible instances,\nthe default and only possible behavior is TERMINATE. For more\ninformation, see\nSet\nVM host maintenance policy.\nCheck the OnHostMaintenance enum for the list of possible values.\n</pre>\n\n<code>optional string on_host_maintenance = 64616796;</code>\n\n@return The onHostMaintenance.",
     :setter-doc
       "<pre>\nDefines the maintenance behavior for this instance. For standard instances,\nthe default behavior is MIGRATE. Forpreemptible instances,\nthe default and only possible behavior is TERMINATE. For more\ninformation, see\nSet\nVM host maintenance policy.\nCheck the OnHostMaintenance enum for the list of possible values.\n</pre>\n\n<code>optional string on_host_maintenance = 64616796;</code>\n\n@param value The onHostMaintenance to set.\n@return This builder for chaining."}
    [:string {:gen/max 1}]]
   [:onInstanceStopAction
    {:optional true,
     :getter-doc
       "<code>\noptional .google.cloud.compute.v1.SchedulingOnInstanceStopAction on_instance_stop_action = 529876681;\n</code>\n\n@return The onInstanceStopAction.",
     :setter-doc
       "<code>\noptional .google.cloud.compute.v1.SchedulingOnInstanceStopAction on_instance_stop_action = 529876681;\n</code>"}
    :gcp.compute.v1/SchedulingOnInstanceStopAction]
   [:preemptible
    {:optional true,
     :getter-doc
       "<pre>\nDefines whether the instance is preemptible. This can only be set during\ninstance creation or while the instance isstopped and\ntherefore, in a `TERMINATED` state. SeeInstance Life\nCycle for more information on the possible instance states.\n</pre>\n\n<code>optional bool preemptible = 324203169;</code>\n\n@return The preemptible.",
     :setter-doc
       "<pre>\nDefines whether the instance is preemptible. This can only be set during\ninstance creation or while the instance isstopped and\ntherefore, in a `TERMINATED` state. SeeInstance Life\nCycle for more information on the possible instance states.\n</pre>\n\n<code>optional bool preemptible = 324203169;</code>\n\n@param value The preemptible to set.\n@return This builder for chaining."}
    :boolean]
   [:preemptionNoticeDuration
    {:optional true,
     :getter-doc
       "<pre>\nSpecifies the Metadata Service preemption notice duration before the GCE ACPI G2\nSoft Off signal is triggered for Spot VMs only. If not specified,\nthere will be no wait before the G2 Soft Off signal is triggered.\n</pre>\n\n<code>optional .google.cloud.compute.v1.Duration preemption_notice_duration = 486176437;</code>\n\n@return The preemptionNoticeDuration.",
     :setter-doc
       "<pre>\nSpecifies the Metadata Service preemption notice duration before the GCE ACPI G2\nSoft Off signal is triggered for Spot VMs only. If not specified,\nthere will be no wait before the G2 Soft Off signal is triggered.\n</pre>\n\n<code>optional .google.cloud.compute.v1.Duration preemption_notice_duration = 486176437;\n</code>"}
    :gcp.compute.v1/Duration]
   [:protectionTier
    {:optional true,
     :getter-doc
       "<pre>\nProtection tier for the workload which specifies the workload\nexpectations in the event of infrastructure failures at data center\n(e.g. power and/or cooling failures).\nCheck the ProtectionTier enum for the list of possible values.\n</pre>\n\n<code>optional string protection_tier = 503959432;</code>\n\n@return The protectionTier.",
     :setter-doc
       "<pre>\nProtection tier for the workload which specifies the workload\nexpectations in the event of infrastructure failures at data center\n(e.g. power and/or cooling failures).\nCheck the ProtectionTier enum for the list of possible values.\n</pre>\n\n<code>optional string protection_tier = 503959432;</code>\n\n@param value The protectionTier to set.\n@return This builder for chaining."}
    [:string {:gen/max 1}]]
   [:provisioningModel
    {:optional true,
     :getter-doc
       "<pre>\nSpecifies the provisioning model of the instance.\nCheck the ProvisioningModel enum for the list of possible values.\n</pre>\n\n<code>optional string provisioning_model = 494423;</code>\n\n@return The provisioningModel.",
     :setter-doc
       "<pre>\nSpecifies the provisioning model of the instance.\nCheck the ProvisioningModel enum for the list of possible values.\n</pre>\n\n<code>optional string provisioning_model = 494423;</code>\n\n@param value The provisioningModel to set.\n@return This builder for chaining."}
    [:string {:gen/max 1}]]
   [:skipGuestOsShutdown
    {:optional true,
     :getter-doc
       "<pre>\nDefines whether GCE ACPI G2 Soft\nOff signal should be skipped during shutdown operation of VM.\n\nDefault is false, meaning there will be 120 seconds between GCE ACPI G2 Soft\nOff and ACPI G3 Mechanical\nOff for Standard VMs and 30 seconds for Spot VMs.\n</pre>\n\n<code>optional bool skip_guest_os_shutdown = 201662378;</code>\n\n@return The skipGuestOsShutdown.",
     :setter-doc
       "<pre>\nDefines whether GCE ACPI G2 Soft\nOff signal should be skipped during shutdown operation of VM.\n\nDefault is false, meaning there will be 120 seconds between GCE ACPI G2 Soft\nOff and ACPI G3 Mechanical\nOff for Standard VMs and 30 seconds for Spot VMs.\n</pre>\n\n<code>optional bool skip_guest_os_shutdown = 201662378;</code>\n\n@param value The skipGuestOsShutdown to set.\n@return This builder for chaining."}
    :boolean]
   [:terminationTime
    {:optional true,
     :getter-doc
       "<pre>\nSpecifies the timestamp, when the instance will be terminated, inRFC3339 text format. If specified, the instance\ntermination action will be performed at the termination time.\n</pre>\n\n<code>optional string termination_time = 428082984;</code>\n\n@return The terminationTime.",
     :setter-doc
       "<pre>\nSpecifies the timestamp, when the instance will be terminated, inRFC3339 text format. If specified, the instance\ntermination action will be performed at the termination time.\n</pre>\n\n<code>optional string termination_time = 428082984;</code>\n\n@param value The terminationTime to set.\n@return This builder for chaining."}
    [:string {:gen/max 1}]]])

(global/include-registry!
  "gcp.compute.v1.Scheduling"
  {:gcp.compute.v1/Scheduling schema,
   :gcp.compute.v1/Scheduling.InstanceTerminationAction
     InstanceTerminationAction-schema,
   :gcp.compute.v1/Scheduling.OnHostMaintenance OnHostMaintenance-schema,
   :gcp.compute.v1/Scheduling.ProtectionTier ProtectionTier-schema,
   :gcp.compute.v1/Scheduling.ProvisioningModel ProvisioningModel-schema})