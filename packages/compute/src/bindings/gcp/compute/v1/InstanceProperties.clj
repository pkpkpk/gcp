;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.compute.v1.InstanceProperties
  {:doc "Protobuf type `google.cloud.compute.v1.InstanceProperties`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.compute.v1.InstanceProperties"
   :gcp.dev/certification
     {:base-seed 1798842825102
      :manifest "0d7d1630-c692-5ac3-a86c-a90a31a782c7"
      :passed-stages
        {:smoke 1798842825102 :standard 1798842825103 :stress 1798842825104}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:33:45.217510457Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let mapv seq simple-keyword?
                   some? when])
  (:require
    [gcp.compute.v1.AcceleratorConfig :as AcceleratorConfig]
    [gcp.compute.v1.AdvancedMachineFeatures :as AdvancedMachineFeatures]
    [gcp.compute.v1.AttachedDisk :as AttachedDisk]
    [gcp.compute.v1.ConfidentialInstanceConfig :as ConfidentialInstanceConfig]
    [gcp.compute.v1.Metadata :as Metadata]
    [gcp.compute.v1.NetworkInterface :as NetworkInterface]
    [gcp.compute.v1.NetworkPerformanceConfig :as NetworkPerformanceConfig]
    [gcp.compute.v1.ReservationAffinity :as ReservationAffinity]
    [gcp.compute.v1.Scheduling :as Scheduling]
    [gcp.compute.v1.ServiceAccount :as ServiceAccount]
    [gcp.compute.v1.ShieldedInstanceConfig :as ShieldedInstanceConfig]
    [gcp.compute.v1.Tags :as Tags]
    [gcp.compute.v1.WorkloadIdentityConfig :as WorkloadIdentityConfig]
    [gcp.foreign.com.google.protobuf :as protobuf]
    [gcp.global :as global])
  (:import [com.google.cloud.compute.v1 InstanceProperties
            InstanceProperties$Builder
            InstanceProperties$KeyRevocationActionType
            InstanceProperties$LocalSsdEncryptionMode
            InstanceProperties$PrivateIpv6GoogleAccess]
           [com.google.protobuf ProtocolStringList]))

(declare from-edn
         to-edn
         KeyRevocationActionType-from-edn
         KeyRevocationActionType-to-edn
         LocalSsdEncryptionMode-from-edn
         LocalSsdEncryptionMode-to-edn
         PrivateIpv6GoogleAccess-from-edn
         PrivateIpv6GoogleAccess-to-edn)

(def KeyRevocationActionType-schema
  [:enum
   {:closed true,
    :doc
      "KeyRevocationActionType of the instance. Supported options are \"STOP\" and\n\"NONE\". The default value is \"NONE\" if it is not specified.\n\nProtobuf enum `google.cloud.compute.v1.InstanceProperties.KeyRevocationActionType`",
    :gcp/category :nested/enum,
    :gcp/key :gcp.compute.v1/InstanceProperties.KeyRevocationActionType}
   "UNDEFINED_KEY_REVOCATION_ACTION_TYPE"
   "KEY_REVOCATION_ACTION_TYPE_UNSPECIFIED" "NONE" "STOP"])

(def LocalSsdEncryptionMode-schema
  [:enum
   {:closed true,
    :doc
      "Specifies which method should be used for encrypting the\nLocal SSDs attached to the VM.\n\nProtobuf enum `google.cloud.compute.v1.InstanceProperties.LocalSsdEncryptionMode`",
    :gcp/category :nested/enum,
    :gcp/key :gcp.compute.v1/InstanceProperties.LocalSsdEncryptionMode}
   "UNDEFINED_LOCAL_SSD_ENCRYPTION_MODE" "EPHEMERAL_KEY_ENCRYPTION"
   "LOCAL_SSD_ENCRYPTION_MODE_UNSPECIFIED" "STANDARD_ENCRYPTION"])

(def PrivateIpv6GoogleAccess-schema
  [:enum
   {:closed true,
    :doc
      "The private IPv6 google access type for VMs.\nIf not specified, use  INHERIT_FROM_SUBNETWORK as default.\nNote that for MachineImage, this is not supported yet.\n\nProtobuf enum `google.cloud.compute.v1.InstanceProperties.PrivateIpv6GoogleAccess`",
    :gcp/category :nested/enum,
    :gcp/key :gcp.compute.v1/InstanceProperties.PrivateIpv6GoogleAccess}
   "UNDEFINED_PRIVATE_IPV6_GOOGLE_ACCESS"
   "ENABLE_BIDIRECTIONAL_ACCESS_TO_GOOGLE" "ENABLE_OUTBOUND_VM_ACCESS_TO_GOOGLE"
   "INHERIT_FROM_SUBNETWORK"])

(defn ^InstanceProperties from-edn
  [arg]
  (global/strict! :gcp.compute.v1/InstanceProperties arg :from-edn)
  (let [builder (InstanceProperties/newBuilder)]
    (when (some? (get arg :advancedMachineFeatures))
      (.setAdvancedMachineFeatures builder
                                   (AdvancedMachineFeatures/from-edn
                                     (get arg :advancedMachineFeatures))))
    (when (some? (get arg :canIpForward))
      (.setCanIpForward builder (get arg :canIpForward)))
    (when (some? (get arg :confidentialInstanceConfig))
      (.setConfidentialInstanceConfig builder
                                      (ConfidentialInstanceConfig/from-edn
                                        (get arg :confidentialInstanceConfig))))
    (when (some? (get arg :description))
      (.setDescription builder (get arg :description)))
    (when (seq (get arg :disks))
      (.addAllDisks builder (mapv AttachedDisk/from-edn (get arg :disks))))
    (when (seq (get arg :guestAccelerators))
      (.addAllGuestAccelerators builder
                                (mapv AcceleratorConfig/from-edn
                                  (get arg :guestAccelerators))))
    (when (some? (get arg :keyRevocationActionType))
      (.setKeyRevocationActionType builder (get arg :keyRevocationActionType)))
    (when (seq (get arg :labels))
      (.putAllLabels builder (global/stringify-keys (get arg :labels))))
    (when (some? (get arg :localSsdEncryptionMode))
      (.setLocalSsdEncryptionMode builder (get arg :localSsdEncryptionMode)))
    (when (some? (get arg :machineType))
      (.setMachineType builder (get arg :machineType)))
    (when (some? (get arg :metadata))
      (.setMetadata builder (Metadata/from-edn (get arg :metadata))))
    (when (some? (get arg :minCpuPlatform))
      (.setMinCpuPlatform builder (get arg :minCpuPlatform)))
    (when (seq (get arg :networkInterfaces))
      (.addAllNetworkInterfaces builder
                                (mapv NetworkInterface/from-edn
                                  (get arg :networkInterfaces))))
    (when (some? (get arg :networkPerformanceConfig))
      (.setNetworkPerformanceConfig builder
                                    (NetworkPerformanceConfig/from-edn
                                      (get arg :networkPerformanceConfig))))
    (when (some? (get arg :privateIpv6GoogleAccess))
      (.setPrivateIpv6GoogleAccess builder (get arg :privateIpv6GoogleAccess)))
    (when (some? (get arg :reservationAffinity))
      (.setReservationAffinity builder
                               (ReservationAffinity/from-edn
                                 (get arg :reservationAffinity))))
    (when (seq (get arg :resourceManagerTags))
      (.putAllResourceManagerTags builder
                                  (global/stringify-keys
                                    (get arg :resourceManagerTags))))
    (when (seq (get arg :resourcePolicies))
      (.addAllResourcePolicies builder (seq (get arg :resourcePolicies))))
    (when (some? (get arg :scheduling))
      (.setScheduling builder (Scheduling/from-edn (get arg :scheduling))))
    (when (seq (get arg :serviceAccounts))
      (.addAllServiceAccounts builder
                              (mapv ServiceAccount/from-edn
                                (get arg :serviceAccounts))))
    (when (some? (get arg :shieldedInstanceConfig))
      (.setShieldedInstanceConfig builder
                                  (ShieldedInstanceConfig/from-edn
                                    (get arg :shieldedInstanceConfig))))
    (when (some? (get arg :tags))
      (.setTags builder (Tags/from-edn (get arg :tags))))
    (when (some? (get arg :workloadIdentityConfig))
      (.setWorkloadIdentityConfig builder
                                  (WorkloadIdentityConfig/from-edn
                                    (get arg :workloadIdentityConfig))))
    (.build builder)))

(defn to-edn
  [^InstanceProperties arg]
  (when arg
    (let [res (cond-> {}
                (.hasAdvancedMachineFeatures arg)
                  (assoc :advancedMachineFeatures
                    (AdvancedMachineFeatures/to-edn (.getAdvancedMachineFeatures
                                                      arg)))
                (.hasCanIpForward arg) (assoc :canIpForward
                                         (.getCanIpForward arg))
                (.hasConfidentialInstanceConfig arg)
                  (assoc :confidentialInstanceConfig
                    (ConfidentialInstanceConfig/to-edn
                      (.getConfidentialInstanceConfig arg)))
                (.hasDescription arg) (assoc :description (.getDescription arg))
                (seq (.getDisksList arg))
                  (assoc :disks (mapv AttachedDisk/to-edn (.getDisksList arg)))
                (seq (.getGuestAcceleratorsList arg))
                  (assoc :guestAccelerators
                    (mapv AcceleratorConfig/to-edn
                      (.getGuestAcceleratorsList arg)))
                (.hasKeyRevocationActionType arg)
                  (assoc :keyRevocationActionType
                    (.getKeyRevocationActionType arg))
                (seq (.getLabelsMap arg))
                  (assoc :labels (global/keywordize-keys (.getLabelsMap arg)))
                (.hasLocalSsdEncryptionMode arg) (assoc :localSsdEncryptionMode
                                                   (.getLocalSsdEncryptionMode
                                                     arg))
                (.hasMachineType arg) (assoc :machineType (.getMachineType arg))
                (.hasMetadata arg) (assoc :metadata
                                     (Metadata/to-edn (.getMetadata arg)))
                (.hasMinCpuPlatform arg) (assoc :minCpuPlatform
                                           (.getMinCpuPlatform arg))
                (seq (.getNetworkInterfacesList arg))
                  (assoc :networkInterfaces
                    (mapv NetworkInterface/to-edn
                      (.getNetworkInterfacesList arg)))
                (.hasNetworkPerformanceConfig arg)
                  (assoc :networkPerformanceConfig
                    (NetworkPerformanceConfig/to-edn
                      (.getNetworkPerformanceConfig arg)))
                (.hasPrivateIpv6GoogleAccess arg)
                  (assoc :privateIpv6GoogleAccess
                    (.getPrivateIpv6GoogleAccess arg))
                (.hasReservationAffinity arg)
                  (assoc :reservationAffinity
                    (ReservationAffinity/to-edn (.getReservationAffinity arg)))
                (seq (.getResourceManagerTagsMap arg))
                  (assoc :resourceManagerTags
                    (global/keywordize-keys (.getResourceManagerTagsMap arg)))
                (seq (.getResourcePoliciesList arg))
                  (assoc :resourcePolicies
                    (protobuf/ProtocolStringList-to-edn
                      (.getResourcePoliciesList arg)))
                (.hasScheduling arg) (assoc :scheduling
                                       (Scheduling/to-edn (.getScheduling arg)))
                (seq (.getServiceAccountsList arg))
                  (assoc :serviceAccounts
                    (mapv ServiceAccount/to-edn (.getServiceAccountsList arg)))
                (.hasShieldedInstanceConfig arg)
                  (assoc :shieldedInstanceConfig
                    (ShieldedInstanceConfig/to-edn (.getShieldedInstanceConfig
                                                     arg)))
                (.hasTags arg) (assoc :tags (Tags/to-edn (.getTags arg)))
                (.hasWorkloadIdentityConfig arg)
                  (assoc :workloadIdentityConfig
                    (WorkloadIdentityConfig/to-edn (.getWorkloadIdentityConfig
                                                     arg))))]
      (global/strict! :gcp.compute.v1/InstanceProperties res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc "Protobuf type `google.cloud.compute.v1.InstanceProperties`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.compute.v1/InstanceProperties}
   [:advancedMachineFeatures
    {:optional true,
     :doc
       "Controls for advanced machine-related behavior features.\nNote that for MachineImage, this is not supported yet.\n\n`optional .google.cloud.compute.v1.AdvancedMachineFeatures advanced_machine_features = 409646002;`"}
    :gcp.compute.v1/AdvancedMachineFeatures]
   [:canIpForward
    {:optional true,
     :doc
       "Enables instances created based on these properties to send packets with\nsource IP addresses other than their own and receive packets with\ndestination IP addresses other than their own. If these instances will be\nused as an IP gateway or it will be set as the next-hop in a Route\nresource, specify true. If unsure, leave this set tofalse. See theEnable IP forwarding\ndocumentation for more information.\n\n`optional bool can_ip_forward = 467731324;`"}
    :boolean]
   [:confidentialInstanceConfig
    {:optional true,
     :doc
       "Specifies the Confidential Instance options.\nNote that for MachineImage, this is not supported yet.\n\n`optional .google.cloud.compute.v1.ConfidentialInstanceConfig confidential_instance_config = 490637685;`"}
    :gcp.compute.v1/ConfidentialInstanceConfig]
   [:description
    {:optional true,
     :doc
       "An optional text description for the instances that are created from these\nproperties.\n\n`optional string description = 422937596;`"}
    [:string {:gen/max 1}]]
   [:disks
    {:optional true,
     :doc
       "An array of disks that are associated with the instances that are created\nfrom these properties.\n\n`repeated .google.cloud.compute.v1.AttachedDisk disks = 95594102;`"}
    [:sequential {:min 1, :gen/max 2} :gcp.compute.v1/AttachedDisk]]
   [:guestAccelerators
    {:optional true,
     :doc
       "A list of guest accelerator cards' type and count to use for instances\ncreated from these properties.\n\n`repeated .google.cloud.compute.v1.AcceleratorConfig guest_accelerators = 463595119;`"}
    [:sequential {:min 1, :gen/max 2} :gcp.compute.v1/AcceleratorConfig]]
   [:keyRevocationActionType
    {:optional true,
     :doc
       "KeyRevocationActionType of the instance. Supported options are \"STOP\" and\n\"NONE\". The default value is \"NONE\" if it is not specified.\nCheck the KeyRevocationActionType enum for the list of possible values.\n\n`optional string key_revocation_action_type = 235941474;`"}
    [:string {:gen/max 1}]]
   [:labels
    {:optional true,
     :doc
       "Labels to apply to instances that are created from these properties.\n\n`map<string, string> labels = 500195327;`"}
    [:map-of [:or simple-keyword? [:string {:min 1}]]
     [:string {:min 1, :gen/max 1}]]]
   [:localSsdEncryptionMode
    {:optional true,
     :doc
       "Specifies which method should be used for encrypting the\nLocal SSDs attached to the VM.\nCheck the LocalSsdEncryptionMode enum for the list of possible values.\n\n`optional string local_ssd_encryption_mode = 121582032;`"}
    [:string {:gen/max 1}]]
   [:machineType
    {:optional true,
     :doc
       "The machine type to use for instances that are created from these\nproperties.\nThis field only accepts a machine type name, for example `n2-standard-4`.\nIf you use the machine type full or partial URL, for example\n`projects/my-l7ilb-project/zones/us-central1-a/machineTypes/n2-standard-4`,\nthe request will result in an `INTERNAL_ERROR`.\n\n`optional string machine_type = 227711026;`"}
    [:string {:gen/max 1}]]
   [:metadata
    {:optional true,
     :doc
       "The metadata key/value pairs to assign to instances that are created from\nthese properties. These pairs can consist of custom metadata or predefined\nkeys. SeeProject and\ninstance metadata for more information.\n\n`optional .google.cloud.compute.v1.Metadata metadata = 86866735;`"}
    :gcp.compute.v1/Metadata]
   [:minCpuPlatform
    {:optional true,
     :doc
       "Minimum cpu/platform to be used by instances. The instance may be\nscheduled on the specified or newer cpu/platform. Applicable values are the\nfriendly names of CPU platforms, such asminCpuPlatform: \"Intel Haswell\" orminCpuPlatform: \"Intel Sandy Bridge\". For more\ninformation, read Specifying a\nMinimum CPU Platform.\n\n`optional string min_cpu_platform = 242912759;`"}
    [:string {:gen/max 1}]]
   [:networkInterfaces
    {:optional true,
     :doc
       "An array of network access configurations for this interface.\n\n`repeated .google.cloud.compute.v1.NetworkInterface network_interfaces = 52735243;`"}
    [:sequential {:min 1, :gen/max 2} :gcp.compute.v1/NetworkInterface]]
   [:networkPerformanceConfig
    {:optional true,
     :doc
       "Note that for MachineImage, this is not supported yet.\n\n`optional .google.cloud.compute.v1.NetworkPerformanceConfig network_performance_config = 398330850;`"}
    :gcp.compute.v1/NetworkPerformanceConfig]
   [:privateIpv6GoogleAccess
    {:optional true,
     :doc
       "The private IPv6 google access type for VMs.\nIf not specified, use  INHERIT_FROM_SUBNETWORK as default.\nNote that for MachineImage, this is not supported yet.\nCheck the PrivateIpv6GoogleAccess enum for the list of possible values.\n\n`optional string private_ipv6_google_access = 48277006;`"}
    [:string {:gen/max 1}]]
   [:reservationAffinity
    {:optional true,
     :doc
       "Specifies the reservations that instances can consume from.\nNote that for MachineImage, this is not supported yet.\n\n`optional .google.cloud.compute.v1.ReservationAffinity reservation_affinity = 157850683;`"}
    :gcp.compute.v1/ReservationAffinity]
   [:resourceManagerTags
    {:optional true,
     :doc
       "Input only. Resource manager tags to be bound to the instance. Tag keys and values\nhave the same definition as resource\nmanager tags. Keys and values can be either in numeric format,\nsuch as `tagKeys/{tag_key_id}` and `tagValues/{tag_value_id}` or in\nnamespaced format such as `{org_id|project_id}/{tag_key_short_name}` and\n`{tag_value_short_name}`. The field is ignored (both PUT &\nPATCH) when empty.\n\n`map<string, string> resource_manager_tags = 377671164;`"}
    [:map-of [:or simple-keyword? [:string {:min 1}]]
     [:string {:min 1, :gen/max 1}]]]
   [:resourcePolicies
    {:optional true,
     :doc
       "Resource policies (names, not URLs) applied to instances created from\nthese properties.\nNote that for MachineImage, this is not supported yet.\n\n`repeated string resource_policies = 22220385;`"}
    :gcp.foreign.com.google.protobuf/ProtocolStringList]
   [:scheduling
    {:optional true,
     :doc
       "Specifies the scheduling options for the instances that are created from\nthese properties.\n\n`optional .google.cloud.compute.v1.Scheduling scheduling = 386688404;`"}
    :gcp.compute.v1/Scheduling]
   [:serviceAccounts
    {:optional true,
     :doc
       "A list of service accounts with specified scopes. Access tokens for these\nservice accounts are available to the instances that are created from\nthese properties. Use metadata queries to obtain the access tokens for\nthese instances.\n\n`repeated .google.cloud.compute.v1.ServiceAccount service_accounts = 277537328;`"}
    [:sequential {:min 1, :gen/max 2} :gcp.compute.v1/ServiceAccount]]
   [:shieldedInstanceConfig
    {:optional true,
     :doc
       "Note that for MachineImage, this is not supported yet.\n\n`optional .google.cloud.compute.v1.ShieldedInstanceConfig shielded_instance_config = 12862901;`"}
    :gcp.compute.v1/ShieldedInstanceConfig]
   [:tags
    {:optional true,
     :doc
       "A list of tags to apply to the instances that are created from these\nproperties. The tags identify valid sources or targets for network\nfirewalls. The setTags method can modify this list of tags. Each tag within\nthe list must comply with RFC1035.\n\n`optional .google.cloud.compute.v1.Tags tags = 3552281;`"}
    :gcp.compute.v1/Tags]
   [:workloadIdentityConfig
    {:optional true,
     :doc
       "`optional .google.cloud.compute.v1.WorkloadIdentityConfig workload_identity_config = 338198811;`"}
    :gcp.compute.v1/WorkloadIdentityConfig]])

(global/include-registry!
  "gcp.compute.v1.InstanceProperties"
  {:gcp.compute.v1/InstanceProperties schema,
   :gcp.compute.v1/InstanceProperties.KeyRevocationActionType
     KeyRevocationActionType-schema,
   :gcp.compute.v1/InstanceProperties.LocalSsdEncryptionMode
     LocalSsdEncryptionMode-schema,
   :gcp.compute.v1/InstanceProperties.PrivateIpv6GoogleAccess
     PrivateIpv6GoogleAccess-schema})