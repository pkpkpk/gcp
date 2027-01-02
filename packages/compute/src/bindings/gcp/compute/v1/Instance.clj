;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.compute.v1.Instance
  {:doc
     "Represents an Instance resource.\n\nAn instance is a virtual machine that is hosted on Google Cloud Platform.\nFor more information, readVirtual Machine Instances.\n\nProtobuf type `google.cloud.compute.v1.Instance`"
   :file-git-sha "f07e1a4f8e35c9d4b91a7b08dfa57c8d42f09fde"
   :fqcn "com.google.cloud.compute.v1.Instance"
   :gcp.dev/certification
     {:base-seed 1798842827023
      :manifest "0d7d1630-c692-5ac3-a86c-a90a31a782c7"
      :passed-stages
        {:smoke 1798842827023 :standard 1798842827024 :stress 1798842827025}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:33:47.207447037Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let long mapv seq
                   simple-keyword? some? when])
  (:require
    [gcp.compute.v1.AcceleratorConfig :as AcceleratorConfig]
    [gcp.compute.v1.AdvancedMachineFeatures :as AdvancedMachineFeatures]
    [gcp.compute.v1.AttachedDisk :as AttachedDisk]
    [gcp.compute.v1.ConfidentialInstanceConfig :as ConfidentialInstanceConfig]
    [gcp.compute.v1.CustomerEncryptionKey :as CustomerEncryptionKey]
    [gcp.compute.v1.DisplayDevice :as DisplayDevice]
    [gcp.compute.v1.InstanceParams :as InstanceParams]
    [gcp.compute.v1.Metadata :as Metadata]
    [gcp.compute.v1.NetworkInterface :as NetworkInterface]
    [gcp.compute.v1.NetworkPerformanceConfig :as NetworkPerformanceConfig]
    [gcp.compute.v1.ReservationAffinity :as ReservationAffinity]
    [gcp.compute.v1.ResourceStatus :as ResourceStatus]
    [gcp.compute.v1.Scheduling :as Scheduling]
    [gcp.compute.v1.ServiceAccount :as ServiceAccount]
    [gcp.compute.v1.ShieldedInstanceConfig :as ShieldedInstanceConfig]
    [gcp.compute.v1.ShieldedInstanceIntegrityPolicy :as
     ShieldedInstanceIntegrityPolicy]
    [gcp.compute.v1.Tags :as Tags]
    [gcp.compute.v1.WorkloadIdentityConfig :as WorkloadIdentityConfig]
    [gcp.foreign.com.google.protobuf :as protobuf]
    [gcp.global :as global])
  (:import [com.google.cloud.compute.v1 Instance Instance$Builder
            Instance$KeyRevocationActionType Instance$LocalSsdEncryptionMode
            Instance$PrivateIpv6GoogleAccess Instance$Status]
           [com.google.protobuf ProtocolStringList]))

(declare from-edn
         to-edn
         KeyRevocationActionType-from-edn
         KeyRevocationActionType-to-edn
         LocalSsdEncryptionMode-from-edn
         LocalSsdEncryptionMode-to-edn
         PrivateIpv6GoogleAccess-from-edn
         PrivateIpv6GoogleAccess-to-edn
         Status-from-edn
         Status-to-edn)

(def KeyRevocationActionType-schema
  [:enum
   {:closed true,
    :doc
      "KeyRevocationActionType of the instance. Supported options are \"STOP\" and\n\"NONE\". The default value is \"NONE\" if it is not specified.\n\nProtobuf enum `google.cloud.compute.v1.Instance.KeyRevocationActionType`",
    :gcp/category :nested/enum,
    :gcp/key :gcp.compute.v1/Instance.KeyRevocationActionType}
   "UNDEFINED_KEY_REVOCATION_ACTION_TYPE"
   "KEY_REVOCATION_ACTION_TYPE_UNSPECIFIED" "NONE" "STOP"])

(def LocalSsdEncryptionMode-schema
  [:enum
   {:closed true,
    :doc
      "Specifies which method should be used for encrypting the\nLocal SSDs attached to the VM.\n\nProtobuf enum `google.cloud.compute.v1.Instance.LocalSsdEncryptionMode`",
    :gcp/category :nested/enum,
    :gcp/key :gcp.compute.v1/Instance.LocalSsdEncryptionMode}
   "UNDEFINED_LOCAL_SSD_ENCRYPTION_MODE" "EPHEMERAL_KEY_ENCRYPTION"
   "LOCAL_SSD_ENCRYPTION_MODE_UNSPECIFIED" "STANDARD_ENCRYPTION"])

(def PrivateIpv6GoogleAccess-schema
  [:enum
   {:closed true,
    :doc
      "The private IPv6 google access type for the VM.\nIf not specified, use  INHERIT_FROM_SUBNETWORK as default.\n\nProtobuf enum `google.cloud.compute.v1.Instance.PrivateIpv6GoogleAccess`",
    :gcp/category :nested/enum,
    :gcp/key :gcp.compute.v1/Instance.PrivateIpv6GoogleAccess}
   "UNDEFINED_PRIVATE_IPV6_GOOGLE_ACCESS"
   "ENABLE_BIDIRECTIONAL_ACCESS_TO_GOOGLE" "ENABLE_OUTBOUND_VM_ACCESS_TO_GOOGLE"
   "INHERIT_FROM_SUBNETWORK"])

(def Status-schema
  [:enum
   {:closed true,
    :doc
      "Output only. [Output Only] The status of the instance. One of the\nfollowing values: PROVISIONING, STAGING,RUNNING, STOPPING, SUSPENDING,SUSPENDED, REPAIRING, andTERMINATED. For more information about the status of the\ninstance, see\nInstance life cycle.\n\nProtobuf enum `google.cloud.compute.v1.Instance.Status`",
    :gcp/category :nested/enum,
    :gcp/key :gcp.compute.v1/Instance.Status} "UNDEFINED_STATUS"
   "DEPROVISIONING" "PENDING" "PENDING_STOP" "PROVISIONING" "REPAIRING"
   "RUNNING" "STAGING" "STOPPED" "STOPPING" "SUSPENDED" "SUSPENDING"
   "TERMINATED"])

(defn ^Instance from-edn
  [arg]
  (global/strict! :gcp.compute.v1/Instance arg :from-edn)
  (let [builder (Instance/newBuilder)]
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
    (when (some? (get arg :cpuPlatform))
      (.setCpuPlatform builder (get arg :cpuPlatform)))
    (when (some? (get arg :creationTimestamp))
      (.setCreationTimestamp builder (get arg :creationTimestamp)))
    (when (some? (get arg :deletionProtection))
      (.setDeletionProtection builder (get arg :deletionProtection)))
    (when (some? (get arg :description))
      (.setDescription builder (get arg :description)))
    (when (seq (get arg :disks))
      (.addAllDisks builder (mapv AttachedDisk/from-edn (get arg :disks))))
    (when (some? (get arg :displayDevice))
      (.setDisplayDevice builder
                         (DisplayDevice/from-edn (get arg :displayDevice))))
    (when (some? (get arg :fingerprint))
      (.setFingerprint builder (get arg :fingerprint)))
    (when (seq (get arg :guestAccelerators))
      (.addAllGuestAccelerators builder
                                (mapv AcceleratorConfig/from-edn
                                  (get arg :guestAccelerators))))
    (when (some? (get arg :hostname))
      (.setHostname builder (get arg :hostname)))
    (when (some? (get arg :id)) (.setId builder (long (get arg :id))))
    (when (some? (get arg :instanceEncryptionKey))
      (.setInstanceEncryptionKey builder
                                 (CustomerEncryptionKey/from-edn
                                   (get arg :instanceEncryptionKey))))
    (when (some? (get arg :keyRevocationActionType))
      (.setKeyRevocationActionType builder (get arg :keyRevocationActionType)))
    (when (some? (get arg :kind)) (.setKind builder (get arg :kind)))
    (when (some? (get arg :labelFingerprint))
      (.setLabelFingerprint builder (get arg :labelFingerprint)))
    (when (seq (get arg :labels))
      (.putAllLabels builder (global/stringify-keys (get arg :labels))))
    (when (some? (get arg :lastStartTimestamp))
      (.setLastStartTimestamp builder (get arg :lastStartTimestamp)))
    (when (some? (get arg :lastStopTimestamp))
      (.setLastStopTimestamp builder (get arg :lastStopTimestamp)))
    (when (some? (get arg :lastSuspendedTimestamp))
      (.setLastSuspendedTimestamp builder (get arg :lastSuspendedTimestamp)))
    (when (some? (get arg :localSsdEncryptionMode))
      (.setLocalSsdEncryptionMode builder (get arg :localSsdEncryptionMode)))
    (when (some? (get arg :machineType))
      (.setMachineType builder (get arg :machineType)))
    (when (some? (get arg :metadata))
      (.setMetadata builder (Metadata/from-edn (get arg :metadata))))
    (when (some? (get arg :minCpuPlatform))
      (.setMinCpuPlatform builder (get arg :minCpuPlatform)))
    (when (some? (get arg :name)) (.setName builder (get arg :name)))
    (when (seq (get arg :networkInterfaces))
      (.addAllNetworkInterfaces builder
                                (mapv NetworkInterface/from-edn
                                  (get arg :networkInterfaces))))
    (when (some? (get arg :networkPerformanceConfig))
      (.setNetworkPerformanceConfig builder
                                    (NetworkPerformanceConfig/from-edn
                                      (get arg :networkPerformanceConfig))))
    (when (some? (get arg :params))
      (.setParams builder (InstanceParams/from-edn (get arg :params))))
    (when (some? (get arg :privateIpv6GoogleAccess))
      (.setPrivateIpv6GoogleAccess builder (get arg :privateIpv6GoogleAccess)))
    (when (some? (get arg :reservationAffinity))
      (.setReservationAffinity builder
                               (ReservationAffinity/from-edn
                                 (get arg :reservationAffinity))))
    (when (seq (get arg :resourcePolicies))
      (.addAllResourcePolicies builder (seq (get arg :resourcePolicies))))
    (when (some? (get arg :resourceStatus))
      (.setResourceStatus builder
                          (ResourceStatus/from-edn (get arg :resourceStatus))))
    (when (some? (get arg :satisfiesPzi))
      (.setSatisfiesPzi builder (get arg :satisfiesPzi)))
    (when (some? (get arg :satisfiesPzs))
      (.setSatisfiesPzs builder (get arg :satisfiesPzs)))
    (when (some? (get arg :scheduling))
      (.setScheduling builder (Scheduling/from-edn (get arg :scheduling))))
    (when (some? (get arg :selfLink))
      (.setSelfLink builder (get arg :selfLink)))
    (when (seq (get arg :serviceAccounts))
      (.addAllServiceAccounts builder
                              (mapv ServiceAccount/from-edn
                                (get arg :serviceAccounts))))
    (when (some? (get arg :shieldedInstanceConfig))
      (.setShieldedInstanceConfig builder
                                  (ShieldedInstanceConfig/from-edn
                                    (get arg :shieldedInstanceConfig))))
    (when (some? (get arg :shieldedInstanceIntegrityPolicy))
      (.setShieldedInstanceIntegrityPolicy
        builder
        (ShieldedInstanceIntegrityPolicy/from-edn
          (get arg :shieldedInstanceIntegrityPolicy))))
    (when (some? (get arg :sourceMachineImage))
      (.setSourceMachineImage builder (get arg :sourceMachineImage)))
    (when (some? (get arg :sourceMachineImageEncryptionKey))
      (.setSourceMachineImageEncryptionKey
        builder
        (CustomerEncryptionKey/from-edn
          (get arg :sourceMachineImageEncryptionKey))))
    (when (some? (get arg :startRestricted))
      (.setStartRestricted builder (get arg :startRestricted)))
    (when (some? (get arg :status)) (.setStatus builder (get arg :status)))
    (when (some? (get arg :statusMessage))
      (.setStatusMessage builder (get arg :statusMessage)))
    (when (some? (get arg :tags))
      (.setTags builder (Tags/from-edn (get arg :tags))))
    (when (some? (get arg :workloadIdentityConfig))
      (.setWorkloadIdentityConfig builder
                                  (WorkloadIdentityConfig/from-edn
                                    (get arg :workloadIdentityConfig))))
    (when (some? (get arg :zone)) (.setZone builder (get arg :zone)))
    (.build builder)))

(defn to-edn
  [^Instance arg]
  (when arg
    (let [res
            (cond-> {}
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
              (.hasCpuPlatform arg) (assoc :cpuPlatform (.getCpuPlatform arg))
              (.hasCreationTimestamp arg) (assoc :creationTimestamp
                                            (.getCreationTimestamp arg))
              (.hasDeletionProtection arg) (assoc :deletionProtection
                                             (.getDeletionProtection arg))
              (.hasDescription arg) (assoc :description (.getDescription arg))
              (seq (.getDisksList arg))
                (assoc :disks (mapv AttachedDisk/to-edn (.getDisksList arg)))
              (.hasDisplayDevice arg) (assoc :displayDevice
                                        (DisplayDevice/to-edn (.getDisplayDevice
                                                                arg)))
              (.hasFingerprint arg) (assoc :fingerprint (.getFingerprint arg))
              (seq (.getGuestAcceleratorsList arg))
                (assoc :guestAccelerators
                  (mapv AcceleratorConfig/to-edn
                    (.getGuestAcceleratorsList arg)))
              (.hasHostname arg) (assoc :hostname (.getHostname arg))
              (.hasId arg) (assoc :id (.getId arg))
              (.hasInstanceEncryptionKey arg) (assoc :instanceEncryptionKey
                                                (CustomerEncryptionKey/to-edn
                                                  (.getInstanceEncryptionKey
                                                    arg)))
              (.hasKeyRevocationActionType arg) (assoc :keyRevocationActionType
                                                  (.getKeyRevocationActionType
                                                    arg))
              (.hasKind arg) (assoc :kind (.getKind arg))
              (.hasLabelFingerprint arg) (assoc :labelFingerprint
                                           (.getLabelFingerprint arg))
              (seq (.getLabelsMap arg))
                (assoc :labels (global/keywordize-keys (.getLabelsMap arg)))
              (.hasLastStartTimestamp arg) (assoc :lastStartTimestamp
                                             (.getLastStartTimestamp arg))
              (.hasLastStopTimestamp arg) (assoc :lastStopTimestamp
                                            (.getLastStopTimestamp arg))
              (.hasLastSuspendedTimestamp arg)
                (assoc :lastSuspendedTimestamp (.getLastSuspendedTimestamp arg))
              (.hasLocalSsdEncryptionMode arg)
                (assoc :localSsdEncryptionMode (.getLocalSsdEncryptionMode arg))
              (.hasMachineType arg) (assoc :machineType (.getMachineType arg))
              (.hasMetadata arg) (assoc :metadata
                                   (Metadata/to-edn (.getMetadata arg)))
              (.hasMinCpuPlatform arg) (assoc :minCpuPlatform
                                         (.getMinCpuPlatform arg))
              (.hasName arg) (assoc :name (.getName arg))
              (seq (.getNetworkInterfacesList arg))
                (assoc :networkInterfaces
                  (mapv NetworkInterface/to-edn
                    (.getNetworkInterfacesList arg)))
              (.hasNetworkPerformanceConfig arg)
                (assoc :networkPerformanceConfig
                  (NetworkPerformanceConfig/to-edn (.getNetworkPerformanceConfig
                                                     arg)))
              (.hasParams arg) (assoc :params
                                 (InstanceParams/to-edn (.getParams arg)))
              (.hasPrivateIpv6GoogleAccess arg) (assoc :privateIpv6GoogleAccess
                                                  (.getPrivateIpv6GoogleAccess
                                                    arg))
              (.hasReservationAffinity arg) (assoc :reservationAffinity
                                              (ReservationAffinity/to-edn
                                                (.getReservationAffinity arg)))
              (seq (.getResourcePoliciesList arg))
                (assoc :resourcePolicies
                  (protobuf/ProtocolStringList-to-edn (.getResourcePoliciesList
                                                        arg)))
              (.hasResourceStatus arg) (assoc :resourceStatus
                                         (ResourceStatus/to-edn
                                           (.getResourceStatus arg)))
              (.hasSatisfiesPzi arg) (assoc :satisfiesPzi
                                       (.getSatisfiesPzi arg))
              (.hasSatisfiesPzs arg) (assoc :satisfiesPzs
                                       (.getSatisfiesPzs arg))
              (.hasScheduling arg) (assoc :scheduling
                                     (Scheduling/to-edn (.getScheduling arg)))
              (.hasSelfLink arg) (assoc :selfLink (.getSelfLink arg))
              (seq (.getServiceAccountsList arg))
                (assoc :serviceAccounts
                  (mapv ServiceAccount/to-edn (.getServiceAccountsList arg)))
              (.hasShieldedInstanceConfig arg) (assoc :shieldedInstanceConfig
                                                 (ShieldedInstanceConfig/to-edn
                                                   (.getShieldedInstanceConfig
                                                     arg)))
              (.hasShieldedInstanceIntegrityPolicy arg)
                (assoc :shieldedInstanceIntegrityPolicy
                  (ShieldedInstanceIntegrityPolicy/to-edn
                    (.getShieldedInstanceIntegrityPolicy arg)))
              (.hasSourceMachineImage arg) (assoc :sourceMachineImage
                                             (.getSourceMachineImage arg))
              (.hasSourceMachineImageEncryptionKey arg)
                (assoc :sourceMachineImageEncryptionKey
                  (CustomerEncryptionKey/to-edn
                    (.getSourceMachineImageEncryptionKey arg)))
              (.hasStartRestricted arg) (assoc :startRestricted
                                          (.getStartRestricted arg))
              (.hasStatus arg) (assoc :status (.getStatus arg))
              (.hasStatusMessage arg) (assoc :statusMessage
                                        (.getStatusMessage arg))
              (.hasTags arg) (assoc :tags (Tags/to-edn (.getTags arg)))
              (.hasWorkloadIdentityConfig arg) (assoc :workloadIdentityConfig
                                                 (WorkloadIdentityConfig/to-edn
                                                   (.getWorkloadIdentityConfig
                                                     arg)))
              (.hasZone arg) (assoc :zone (.getZone arg)))]
      (global/strict! :gcp.compute.v1/Instance res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Represents an Instance resource.\n\nAn instance is a virtual machine that is hosted on Google Cloud Platform.\nFor more information, readVirtual Machine Instances.\n\nProtobuf type `google.cloud.compute.v1.Instance`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.compute.v1/Instance}
   [:advancedMachineFeatures
    {:optional true,
     :doc
       "Controls for advanced machine-related behavior features.\n\n`optional .google.cloud.compute.v1.AdvancedMachineFeatures advanced_machine_features = 409646002;`"}
    :gcp.compute.v1/AdvancedMachineFeatures]
   [:canIpForward
    {:optional true,
     :doc
       "Allows this instance to send and receive packets with non-matching\ndestination or source IPs. This is required if you plan to use this\ninstance to forward routes. For more information, seeEnabling IP Forwarding.\n\n`optional bool can_ip_forward = 467731324;`"}
    :boolean]
   [:confidentialInstanceConfig
    {:optional true,
     :doc
       "`optional .google.cloud.compute.v1.ConfidentialInstanceConfig confidential_instance_config = 490637685;`"}
    :gcp.compute.v1/ConfidentialInstanceConfig]
   [:cpuPlatform
    {:optional true,
     :read-only true,
     :doc
       "Output only. [Output Only] The CPU platform used by this instance.\n\n`optional string cpu_platform = 410285354;`"}
    [:string {:gen/max 1}]]
   [:creationTimestamp
    {:optional true,
     :read-only true,
     :doc
       "Output only. [Output Only] Creation timestamp inRFC3339 text format.\n\n`optional string creation_timestamp = 30525366;`"}
    [:string {:gen/max 1}]]
   [:deletionProtection
    {:optional true,
     :doc
       "Whether the resource should be protected against deletion.\n\n`optional bool deletion_protection = 458014698;`"}
    :boolean]
   [:description
    {:optional true,
     :doc
       "An optional description of this resource. Provide this property when you\ncreate the resource.\n\n`optional string description = 422937596;`"}
    [:string {:gen/max 1}]]
   [:disks
    {:optional true,
     :doc
       "Array of disks associated with this instance. Persistent disks must be\ncreated before you can assign them.\n\n`repeated .google.cloud.compute.v1.AttachedDisk disks = 95594102;`"}
    [:sequential {:min 1, :gen/max 2} :gcp.compute.v1/AttachedDisk]]
   [:displayDevice
    {:optional true,
     :doc
       "Enables display device for the instance.\n\n`optional .google.cloud.compute.v1.DisplayDevice display_device = 258933875;`"}
    :gcp.compute.v1/DisplayDevice]
   [:fingerprint
    {:optional true,
     :doc
       "Specifies a fingerprint for this resource, which is essentially a hash of\nthe instance's contents and used for optimistic locking. The\nfingerprint is initially generated by Compute Engine and changes after\nevery request to modify or update the instance. You must always provide an\nup-to-date fingerprint hash in order to update the instance.\n\nTo see the latest fingerprint, make get() request to the\ninstance.\n\n`optional string fingerprint = 234678500;`"}
    [:string {:gen/max 1}]]
   [:guestAccelerators
    {:optional true,
     :doc
       "A list of the type and count of accelerator cards attached to the instance.\n\n`repeated .google.cloud.compute.v1.AcceleratorConfig guest_accelerators = 463595119;`"}
    [:sequential {:min 1, :gen/max 2} :gcp.compute.v1/AcceleratorConfig]]
   [:hostname
    {:optional true,
     :doc
       "Specifies the hostname of the instance. The specified hostname must be\nRFC1035 compliant. If hostname is not specified, the default hostname is\n[INSTANCE_NAME].c.[PROJECT_ID].internal when using the global DNS, and\n[INSTANCE_NAME].[ZONE].c.[PROJECT_ID].internal when using zonal DNS.\n\n`optional string hostname = 237067315;`"}
    [:string {:gen/max 1}]]
   [:id
    {:optional true,
     :read-only true,
     :doc
       "Output only. [Output Only] The unique identifier for the resource. This identifier is\ndefined by the server.\n\n`optional uint64 id = 3355;`"}
    :i64]
   [:instanceEncryptionKey
    {:optional true,
     :doc
       "Encrypts suspended data for an instance with acustomer-managed\nencryption key.\n\nIf you are creating a new instance, this field will encrypt the local SSD\nand in-memory contents of the instance during the suspend operation.\n\nIf you do not provide an encryption key when creating the instance, then\nthe local SSD and in-memory contents will be encrypted using\nan automatically generated key during the suspend operation.\n\n`optional .google.cloud.compute.v1.CustomerEncryptionKey instance_encryption_key = 64741517;`"}
    :gcp.compute.v1/CustomerEncryptionKey]
   [:keyRevocationActionType
    {:optional true,
     :doc
       "KeyRevocationActionType of the instance. Supported options are \"STOP\" and\n\"NONE\". The default value is \"NONE\" if it is not specified.\nCheck the KeyRevocationActionType enum for the list of possible values.\n\n`optional string key_revocation_action_type = 235941474;`"}
    [:string {:gen/max 1}]]
   [:kind
    {:optional true,
     :read-only true,
     :doc
       "Output only. [Output Only] Type of the resource. Always compute#instance\nfor instances.\n\n`optional string kind = 3292052;`"}
    [:string {:gen/max 1}]]
   [:labelFingerprint
    {:optional true,
     :doc
       "A fingerprint for this request, which is essentially a hash of\nthe label's contents and used for optimistic locking. The\nfingerprint is initially generated by Compute Engine and changes after\nevery request to modify or update labels. You must always provide an\nup-to-date fingerprint hash in order to update or change labels.\n\nTo see the latest fingerprint, make get() request to the\ninstance.\n\n`optional string label_fingerprint = 178124825;`"}
    [:string {:gen/max 1}]]
   [:labels
    {:optional true,
     :doc
       "Labels to apply to this instance. These can be later modified by\nthe setLabels method.\n\n`map<string, string> labels = 500195327;`"}
    [:map-of [:or simple-keyword? [:string {:min 1}]]
     [:string {:min 1, :gen/max 1}]]]
   [:lastStartTimestamp
    {:optional true,
     :read-only true,
     :doc
       "Output only. [Output Only] Last start timestamp inRFC3339 text format.\n\n`optional string last_start_timestamp = 443830736;`"}
    [:string {:gen/max 1}]]
   [:lastStopTimestamp
    {:optional true,
     :read-only true,
     :doc
       "Output only. [Output Only] Last stop timestamp inRFC3339 text format.\n\n`optional string last_stop_timestamp = 412823010;`"}
    [:string {:gen/max 1}]]
   [:lastSuspendedTimestamp
    {:optional true,
     :read-only true,
     :doc
       "Output only. [Output Only] Last suspended timestamp inRFC3339 text format.\n\n`optional string last_suspended_timestamp = 356275337;`"}
    [:string {:gen/max 1}]]
   [:localSsdEncryptionMode
    {:optional true,
     :doc
       "Specifies which method should be used for encrypting the\nLocal SSDs attached to the VM.\nCheck the LocalSsdEncryptionMode enum for the list of possible values.\n\n`optional string local_ssd_encryption_mode = 121582032;`"}
    [:string {:gen/max 1}]]
   [:machineType
    {:optional true,
     :doc
       "Full or partial URL of the machine type resource to use for this instance,\nin the format:zones/zone/machineTypes/machine-type. This is provided by the client\nwhen the instance is created. For example, the following is a valid partial\nurl to a predefined\nmachine type:\n\nzones/us-central1-f/machineTypes/n1-standard-1\n\nTo create acustom\nmachine type, provide a URL to a machine type in the following format,\nwhere CPUS is 1 or an even number up to 32 (2,\n4, 6, ... 24, etc), and MEMORY is the total\nmemory for this instance. Memory must be a multiple of 256 MB and must\nbe supplied in MB (e.g. 5 GB of memory is 5120 MB):\n\nzones/zone/machineTypes/custom-CPUS-MEMORY\n\nFor example: zones/us-central1-f/machineTypes/custom-4-5120\n\nFor a full list of restrictions, read theSpecifications\nfor custom machine types.\n\n`optional string machine_type = 227711026;`"}
    [:string {:gen/max 1}]]
   [:metadata
    {:optional true,
     :doc
       "The metadata key/value pairs assigned\nto this instance. This includes metadata keys that were explicitly defined\nfor the instance.\n\n`optional .google.cloud.compute.v1.Metadata metadata = 86866735;`"}
    :gcp.compute.v1/Metadata]
   [:minCpuPlatform
    {:optional true,
     :doc
       "Specifies aminimum CPU\nplatform for the VM instance. Applicable values are the friendly names\nof CPU platforms, such as minCpuPlatform: \"Intel\nHaswell\" or minCpuPlatform: \"Intel Sandy\nBridge\".\n\n`optional string min_cpu_platform = 242912759;`"}
    [:string {:gen/max 1}]]
   [:name
    {:optional true,
     :doc
       "The name of the resource, provided by the client when initially creating\nthe resource. The resource name must be 1-63 characters long, and comply\nwithRFC1035.\nSpecifically, the name must be 1-63 characters long and match the regular\nexpression `[a-z]([-a-z0-9]*[a-z0-9])?` which means the first\ncharacter must be a lowercase letter, and all following characters must be\na dash, lowercase letter, or digit, except the last character, which cannot\nbe a dash.\n\n`optional string name = 3373707;`"}
    [:string {:gen/max 1}]]
   [:networkInterfaces
    {:optional true,
     :doc
       "An array of network configurations for this instance. These specify how\ninterfaces are configured to interact with other network services, such as\nconnecting to the internet. Multiple interfaces are supported\nper instance.\n\n`repeated .google.cloud.compute.v1.NetworkInterface network_interfaces = 52735243;`"}
    [:sequential {:min 1, :gen/max 2} :gcp.compute.v1/NetworkInterface]]
   [:networkPerformanceConfig
    {:optional true,
     :doc
       "`optional .google.cloud.compute.v1.NetworkPerformanceConfig network_performance_config = 398330850;`"}
    :gcp.compute.v1/NetworkPerformanceConfig]
   [:params
    {:optional true,
     :doc
       "Input only. [Input Only] Additional params passed with the request, but not persisted\nas part of resource payload.\n\n`optional .google.cloud.compute.v1.InstanceParams params = 78313862;`"}
    :gcp.compute.v1/InstanceParams]
   [:privateIpv6GoogleAccess
    {:optional true,
     :doc
       "The private IPv6 google access type for the VM.\nIf not specified, use  INHERIT_FROM_SUBNETWORK as default.\nCheck the PrivateIpv6GoogleAccess enum for the list of possible values.\n\n`optional string private_ipv6_google_access = 48277006;`"}
    [:string {:gen/max 1}]]
   [:reservationAffinity
    {:optional true,
     :doc
       "Specifies the reservations that this instance can consume from.\n\n`optional .google.cloud.compute.v1.ReservationAffinity reservation_affinity = 157850683;`"}
    :gcp.compute.v1/ReservationAffinity]
   [:resourcePolicies
    {:optional true,
     :doc
       "Resource policies applied to this instance.\n\n`repeated string resource_policies = 22220385;`"}
    :gcp.foreign.com.google.protobuf/ProtocolStringList]
   [:resourceStatus
    {:optional true,
     :read-only true,
     :doc
       "Output only. [Output Only] Specifies values set for instance attributes as\ncompared to the values requested by user in the corresponding input only\nfield.\n\n`optional .google.cloud.compute.v1.ResourceStatus resource_status = 249429315;`"}
    :gcp.compute.v1/ResourceStatus]
   [:satisfiesPzi
    {:optional true,
     :read-only true,
     :doc
       "Output only. [Output Only] Reserved for future use.\n\n`optional bool satisfies_pzi = 480964257;`"}
    :boolean]
   [:satisfiesPzs
    {:optional true,
     :read-only true,
     :doc
       "Output only. [Output Only] Reserved for future use.\n\n`optional bool satisfies_pzs = 480964267;`"}
    :boolean]
   [:scheduling
    {:optional true,
     :doc
       "Sets the scheduling options for this instance.\n\n`optional .google.cloud.compute.v1.Scheduling scheduling = 386688404;`"}
    :gcp.compute.v1/Scheduling]
   [:selfLink
    {:optional true,
     :read-only true,
     :doc
       "Output only. [Output Only] Server-defined URL for this resource.\n\n`optional string self_link = 456214797;`"}
    [:string {:gen/max 1}]]
   [:serviceAccounts
    {:optional true,
     :doc
       "A list of service accounts, with their specified scopes, authorized for\nthis instance. Only one service account per VM instance is supported.\n\nService accounts generate access tokens that can be accessed\nthrough the metadata server and used to authenticate applications on the\ninstance. SeeService Accounts\nfor more information.\n\n`repeated .google.cloud.compute.v1.ServiceAccount service_accounts = 277537328;`"}
    [:sequential {:min 1, :gen/max 2} :gcp.compute.v1/ServiceAccount]]
   [:shieldedInstanceConfig
    {:optional true,
     :doc
       "`optional .google.cloud.compute.v1.ShieldedInstanceConfig shielded_instance_config = 12862901;`"}
    :gcp.compute.v1/ShieldedInstanceConfig]
   [:shieldedInstanceIntegrityPolicy
    {:optional true,
     :doc
       "`optional .google.cloud.compute.v1.ShieldedInstanceIntegrityPolicy shielded_instance_integrity_policy = 163696919;`"}
    :gcp.compute.v1/ShieldedInstanceIntegrityPolicy]
   [:sourceMachineImage
    {:optional true,
     :doc
       "Source machine image\n\n`optional string source_machine_image = 21769791;`"}
    [:string {:gen/max 1}]]
   [:sourceMachineImageEncryptionKey
    {:optional true,
     :doc
       "Source machine image encryption key when creating an instance from a\nmachine image.\n\n`optional .google.cloud.compute.v1.CustomerEncryptionKey source_machine_image_encryption_key = 192839075;`"}
    :gcp.compute.v1/CustomerEncryptionKey]
   [:startRestricted
    {:optional true,
     :read-only true,
     :doc
       "Output only. [Output Only] Whether a VM has been restricted for start because Compute\nEngine has detected suspicious activity.\n\n`optional bool start_restricted = 123693144;`"}
    :boolean]
   [:status
    {:optional true,
     :read-only true,
     :doc
       "Output only. [Output Only] The status of the instance. One of the\nfollowing values: PROVISIONING, STAGING,RUNNING, STOPPING, SUSPENDING,SUSPENDED, REPAIRING, andTERMINATED. For more information about the status of the\ninstance, see\nInstance life cycle.\nCheck the Status enum for the list of possible values.\n\n`optional string status = 181260274;`"}
    [:string {:gen/max 1}]]
   [:statusMessage
    {:optional true,
     :read-only true,
     :doc
       "Output only. [Output Only] An optional, human-readable explanation of the status.\n\n`optional string status_message = 297428154;`"}
    [:string {:gen/max 1}]]
   [:tags
    {:optional true,
     :doc
       "Tags to apply to this instance. Tags are used to identify valid\nsources or targets for network firewalls and are specified by the client\nduring instance creation. The tags can be later modified by the setTags\nmethod. Each tag within the list must comply withRFC1035.\nMultiple tags can be specified via the 'tags.items' field.\n\n`optional .google.cloud.compute.v1.Tags tags = 3552281;`"}
    :gcp.compute.v1/Tags]
   [:workloadIdentityConfig
    {:optional true,
     :doc
       "`optional .google.cloud.compute.v1.WorkloadIdentityConfig workload_identity_config = 338198811;`"}
    :gcp.compute.v1/WorkloadIdentityConfig]
   [:zone
    {:optional true,
     :read-only true,
     :doc
       "Output only. [Output Only] URL of the zone where the instance resides.\nYou must specify this field as part of the HTTP request URL. It is\nnot settable as a field in the request body.\n\n`optional string zone = 3744684;`"}
    [:string {:gen/max 1}]]])

(global/include-registry! "gcp.compute.v1.Instance"
                          {:gcp.compute.v1/Instance schema,
                           :gcp.compute.v1/Instance.KeyRevocationActionType
                             KeyRevocationActionType-schema,
                           :gcp.compute.v1/Instance.LocalSsdEncryptionMode
                             LocalSsdEncryptionMode-schema,
                           :gcp.compute.v1/Instance.PrivateIpv6GoogleAccess
                             PrivateIpv6GoogleAccess-schema,
                           :gcp.compute.v1/Instance.Status Status-schema})