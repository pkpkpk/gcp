;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.compute.v1.AttachedDisk
  {:doc
     "<pre>\nAn instance-attached disk resource.\n</pre>\n\nProtobuf type {@code google.cloud.compute.v1.AttachedDisk}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.compute.v1.AttachedDisk"
   :gcp.dev/certification
     {:base-seed 1798810098087
      :manifest "0d7d1630-c692-5ac3-a86c-a90a31a782c7"
      :passed-stages
        {:smoke 1798810098087 :standard 1798810098088 :stress 1798810098089}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T13:28:18.126658041Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get int let long mapv seq some?
                   when])
  (:require [gcp.compute.v1.AttachedDiskInitializeParams :as
             AttachedDiskInitializeParams]
            [gcp.compute.v1.CustomerEncryptionKey :as CustomerEncryptionKey]
            [gcp.compute.v1.GuestOsFeature :as GuestOsFeature]
            [gcp.compute.v1.InitialStateConfig :as InitialStateConfig]
            [gcp.foreign.com.google.protobuf :as protobuf]
            [gcp.global :as global])
  (:import [com.google.cloud.compute.v1 AttachedDisk AttachedDisk$Architecture
            AttachedDisk$Builder AttachedDisk$Interface AttachedDisk$Mode
            AttachedDisk$SavedState AttachedDisk$Type]
           [com.google.protobuf ProtocolStringList]))

(declare from-edn
         to-edn
         Architecture-from-edn
         Architecture-to-edn
         Interface-from-edn
         Interface-to-edn
         Mode-from-edn
         Mode-to-edn
         SavedState-from-edn
         SavedState-to-edn
         Type-from-edn
         Type-to-edn)

(def Architecture-schema
  [:enum
   {:closed true,
    :doc
      "<pre>\nOutput only. [Output Only] The architecture of the attached disk. Valid values are ARM64\nor X86_64.\n</pre>\n\nProtobuf enum {@code google.cloud.compute.v1.AttachedDisk.Architecture}",
    :gcp/category :nested/enum,
    :gcp/key :gcp.compute.v1/AttachedDisk.Architecture} "UNDEFINED_ARCHITECTURE"
   "ARCHITECTURE_UNSPECIFIED" "ARM64" "X86_64"])

(def Interface-schema
  [:enum
   {:closed true,
    :doc
      "<pre>\nSpecifies the disk interface to use for attaching this disk, which is\neither SCSI or NVME. For most machine types, the\ndefault is SCSI. Local SSDs can use either NVME or SCSI.\nIn certain configurations, persistent disks can use NVMe. For more\ninformation, seeAbout\npersistent disks.\n</pre>\n\nProtobuf enum {@code google.cloud.compute.v1.AttachedDisk.Interface}",
    :gcp/category :nested/enum,
    :gcp/key :gcp.compute.v1/AttachedDisk.Interface} "UNDEFINED_INTERFACE"
   "NVME" "SCSI"])

(def Mode-schema
  [:enum
   {:closed true,
    :doc
      "<pre>\nThe mode in which to attach this disk, either READ_WRITE orREAD_ONLY. If not specified, the default is to attach the disk\nin READ_WRITE mode.\n</pre>\n\nProtobuf enum {@code google.cloud.compute.v1.AttachedDisk.Mode}",
    :gcp/category :nested/enum,
    :gcp/key :gcp.compute.v1/AttachedDisk.Mode} "UNDEFINED_MODE" "READ_ONLY"
   "READ_WRITE"])

(def SavedState-schema
  [:enum
   {:closed true,
    :doc
      "<pre>\nOutput only. For LocalSSD disks on VM Instances in STOPPED or SUSPENDED state, this\nfield is set to PRESERVED if the LocalSSD data has been saved\nto a persistent location by customer request.  (see the\ndiscard_local_ssd option on Stop/Suspend).\nRead-only in the api.\n</pre>\n\nProtobuf enum {@code google.cloud.compute.v1.AttachedDisk.SavedState}",
    :gcp/category :nested/enum,
    :gcp/key :gcp.compute.v1/AttachedDisk.SavedState} "UNDEFINED_SAVED_STATE"
   "DISK_SAVED_STATE_UNSPECIFIED" "PRESERVED"])

(def Type-schema
  [:enum
   {:closed true,
    :doc
      "<pre>\nSpecifies the type of the disk, either SCRATCH orPERSISTENT. If not specified, the default isPERSISTENT.\n</pre>\n\nProtobuf enum {@code google.cloud.compute.v1.AttachedDisk.Type}",
    :gcp/category :nested/enum,
    :gcp/key :gcp.compute.v1/AttachedDisk.Type} "UNDEFINED_TYPE" "PERSISTENT"
   "SCRATCH"])

(defn ^AttachedDisk from-edn
  [arg]
  (global/strict! :gcp.compute.v1/AttachedDisk arg :from-edn)
  (let [builder (AttachedDisk/newBuilder)]
    (when (some? (get arg :architecture))
      (.setArchitecture builder (get arg :architecture)))
    (when (some? (get arg :autoDelete))
      (.setAutoDelete builder (get arg :autoDelete)))
    (when (some? (get arg :boot)) (.setBoot builder (get arg :boot)))
    (when (some? (get arg :deviceName))
      (.setDeviceName builder (get arg :deviceName)))
    (when (some? (get arg :diskEncryptionKey))
      (.setDiskEncryptionKey builder
                             (CustomerEncryptionKey/from-edn
                               (get arg :diskEncryptionKey))))
    (when (some? (get arg :diskSizeGb))
      (.setDiskSizeGb builder (long (get arg :diskSizeGb))))
    (when (some? (get arg :forceAttach))
      (.setForceAttach builder (get arg :forceAttach)))
    (when (seq (get arg :guestOsFeatures))
      (.addAllGuestOsFeatures builder
                              (mapv GuestOsFeature/from-edn
                                (get arg :guestOsFeatures))))
    (when (some? (get arg :index)) (.setIndex builder (int (get arg :index))))
    (when (some? (get arg :initializeParams))
      (.setInitializeParams builder
                            (AttachedDiskInitializeParams/from-edn
                              (get arg :initializeParams))))
    (when (some? (get arg :interface))
      (.setInterface builder (get arg :interface)))
    (when (some? (get arg :kind)) (.setKind builder (get arg :kind)))
    (when (seq (get arg :licenses))
      (.addAllLicenses builder (seq (get arg :licenses))))
    (when (some? (get arg :mode)) (.setMode builder (get arg :mode)))
    (when (some? (get arg :savedState))
      (.setSavedState builder (get arg :savedState)))
    (when (some? (get arg :shieldedInstanceInitialState))
      (.setShieldedInstanceInitialState
        builder
        (InitialStateConfig/from-edn (get arg :shieldedInstanceInitialState))))
    (when (some? (get arg :source)) (.setSource builder (get arg :source)))
    (when (some? (get arg :type)) (.setType builder (get arg :type)))
    (.build builder)))

(defn to-edn
  [^AttachedDisk arg]
  (when arg
    (let [res (cond-> {}
                (.hasArchitecture arg) (assoc :architecture
                                         (.getArchitecture arg))
                (.hasAutoDelete arg) (assoc :autoDelete (.getAutoDelete arg))
                (.hasBoot arg) (assoc :boot (.getBoot arg))
                (.hasDeviceName arg) (assoc :deviceName (.getDeviceName arg))
                (.hasDiskEncryptionKey arg) (assoc :diskEncryptionKey
                                              (CustomerEncryptionKey/to-edn
                                                (.getDiskEncryptionKey arg)))
                (.hasDiskSizeGb arg) (assoc :diskSizeGb (.getDiskSizeGb arg))
                (.hasForceAttach arg) (assoc :forceAttach (.getForceAttach arg))
                (seq (.getGuestOsFeaturesList arg))
                  (assoc :guestOsFeatures
                    (mapv GuestOsFeature/to-edn (.getGuestOsFeaturesList arg)))
                (.hasIndex arg) (assoc :index (.getIndex arg))
                (.hasInitializeParams arg)
                  (assoc :initializeParams
                    (AttachedDiskInitializeParams/to-edn (.getInitializeParams
                                                           arg)))
                (.hasInterface arg) (assoc :interface (.getInterface arg))
                (.hasKind arg) (assoc :kind (.getKind arg))
                (seq (.getLicensesList arg))
                  (assoc :licenses
                    (protobuf/ProtocolStringList-to-edn (.getLicensesList arg)))
                (.hasMode arg) (assoc :mode (.getMode arg))
                (.hasSavedState arg) (assoc :savedState (.getSavedState arg))
                (.hasShieldedInstanceInitialState arg)
                  (assoc :shieldedInstanceInitialState
                    (InitialStateConfig/to-edn (.getShieldedInstanceInitialState
                                                 arg)))
                (.hasSource arg) (assoc :source (.getSource arg))
                (.hasType arg) (assoc :type (.getType arg)))]
      (global/strict! :gcp.compute.v1/AttachedDisk res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nAn instance-attached disk resource.\n</pre>\n\nProtobuf type {@code google.cloud.compute.v1.AttachedDisk}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.compute.v1/AttachedDisk}
   [:architecture
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. [Output Only] The architecture of the attached disk. Valid values are ARM64\nor X86_64.\nCheck the Architecture enum for the list of possible values.\n</pre>\n\n<code>optional string architecture = 302803283;</code>\n\n@return The architecture."}
    [:string {:gen/max 1}]]
   [:autoDelete
    {:optional true,
     :getter-doc
       "<pre>\nSpecifies whether the disk will be auto-deleted when the instance is\ndeleted (but not when the disk is detached from the instance).\n</pre>\n\n<code>optional bool auto_delete = 464761403;</code>\n\n@return The autoDelete.",
     :setter-doc
       "<pre>\nSpecifies whether the disk will be auto-deleted when the instance is\ndeleted (but not when the disk is detached from the instance).\n</pre>\n\n<code>optional bool auto_delete = 464761403;</code>\n\n@param value The autoDelete to set.\n@return This builder for chaining."}
    :boolean]
   [:boot
    {:optional true,
     :getter-doc
       "<pre>\nIndicates that this is a boot disk. The virtual machine will use the first\npartition of the disk for its root filesystem.\n</pre>\n\n<code>optional bool boot = 3029746;</code>\n\n@return The boot.",
     :setter-doc
       "<pre>\nIndicates that this is a boot disk. The virtual machine will use the first\npartition of the disk for its root filesystem.\n</pre>\n\n<code>optional bool boot = 3029746;</code>\n\n@param value The boot to set.\n@return This builder for chaining."}
    :boolean]
   [:deviceName
    {:optional true,
     :getter-doc
       "<pre>\nSpecifies a unique device name of your choice that is reflected into the/dev/disk/by-id/google-* tree of a Linux operating system\nrunning within the instance. This name can be used to reference the device\nfor mounting, resizing, and so on, from within the instance.\n\nIf not specified, the server chooses a default device name to apply to this\ndisk, in the form persistent-disk-x, where x is a number\nassigned by Google Compute Engine. This field is only applicable for\npersistent disks.\n</pre>\n\n<code>optional string device_name = 67541716;</code>\n\n@return The deviceName.",
     :setter-doc
       "<pre>\nSpecifies a unique device name of your choice that is reflected into the/dev/disk/by-id/google-* tree of a Linux operating system\nrunning within the instance. This name can be used to reference the device\nfor mounting, resizing, and so on, from within the instance.\n\nIf not specified, the server chooses a default device name to apply to this\ndisk, in the form persistent-disk-x, where x is a number\nassigned by Google Compute Engine. This field is only applicable for\npersistent disks.\n</pre>\n\n<code>optional string device_name = 67541716;</code>\n\n@param value The deviceName to set.\n@return This builder for chaining."}
    [:string {:gen/max 1}]]
   [:diskEncryptionKey
    {:optional true,
     :getter-doc
       "<pre>\nEncrypts or decrypts a disk using acustomer-supplied\nencryption key.\n\nIf you are creating a new disk, this field encrypts the new disk using\nan encryption key that you provide. If you are attaching an existing\ndisk that is already encrypted, this field decrypts the disk using\nthe customer-supplied encryption key.\n\nIf you encrypt a disk using a customer-supplied key, you must provide the\nsame key again when you attempt to use this resource at a later time. For\nexample, you must provide the key when you create a snapshot or an image\nfrom the disk or when you attach the disk to a virtual machine instance.\n\nIf you do not provide an encryption key, then the disk will be encrypted\nusing an automatically generated key and you do not need to provide a key\nto use the disk later.\n\nNote:\n\nInstance templates do not storecustomer-supplied\nencryption keys, so you cannot use your own keys to encrypt disks in amanaged instance group.\n\nYou cannot create VMs that have disks with customer-supplied keys using\nthe bulk\ninsert method.\n</pre>\n\n<code>optional .google.cloud.compute.v1.CustomerEncryptionKey disk_encryption_key = 271660677;\n</code>\n\n@return The diskEncryptionKey.",
     :setter-doc
       "<pre>\nEncrypts or decrypts a disk using acustomer-supplied\nencryption key.\n\nIf you are creating a new disk, this field encrypts the new disk using\nan encryption key that you provide. If you are attaching an existing\ndisk that is already encrypted, this field decrypts the disk using\nthe customer-supplied encryption key.\n\nIf you encrypt a disk using a customer-supplied key, you must provide the\nsame key again when you attempt to use this resource at a later time. For\nexample, you must provide the key when you create a snapshot or an image\nfrom the disk or when you attach the disk to a virtual machine instance.\n\nIf you do not provide an encryption key, then the disk will be encrypted\nusing an automatically generated key and you do not need to provide a key\nto use the disk later.\n\nNote:\n\nInstance templates do not storecustomer-supplied\nencryption keys, so you cannot use your own keys to encrypt disks in amanaged instance group.\n\nYou cannot create VMs that have disks with customer-supplied keys using\nthe bulk\ninsert method.\n</pre>\n\n<code>\noptional .google.cloud.compute.v1.CustomerEncryptionKey disk_encryption_key = 271660677;\n</code>"}
    :gcp.compute.v1/CustomerEncryptionKey]
   [:diskSizeGb
    {:optional true,
     :getter-doc
       "<pre>\nThe size of the disk in GB.\n</pre>\n\n<code>optional int64 disk_size_gb = 316263735;</code>\n\n@return The diskSizeGb.",
     :setter-doc
       "<pre>\nThe size of the disk in GB.\n</pre>\n\n<code>optional int64 disk_size_gb = 316263735;</code>\n\n@param value The diskSizeGb to set.\n@return This builder for chaining."}
    :i64]
   [:forceAttach
    {:optional true,
     :getter-doc
       "<pre>\n[Input Only] Whether to force attach the regional disk even if it's\ncurrently attached to another instance. If you try to force attach a zonal\ndisk to an instance, you will receive an error.\n</pre>\n\n<code>optional bool force_attach = 142758425;</code>\n\n@return The forceAttach.",
     :setter-doc
       "<pre>\n[Input Only] Whether to force attach the regional disk even if it's\ncurrently attached to another instance. If you try to force attach a zonal\ndisk to an instance, you will receive an error.\n</pre>\n\n<code>optional bool force_attach = 142758425;</code>\n\n@param value The forceAttach to set.\n@return This builder for chaining."}
    :boolean]
   [:guestOsFeatures
    {:optional true,
     :getter-doc
       "<pre>\nA list of features to enable on the guest operating system. Applicable\nonly for bootable images. Read\nEnabling guest operating system features to see a list of available\noptions.\n</pre>\n\n<code>repeated .google.cloud.compute.v1.GuestOsFeature guest_os_features = 79294545;</code>",
     :setter-doc
       "<pre>\nA list of features to enable on the guest operating system. Applicable\nonly for bootable images. Read\nEnabling guest operating system features to see a list of available\noptions.\n</pre>\n\n<code>repeated .google.cloud.compute.v1.GuestOsFeature guest_os_features = 79294545;</code>"}
    [:sequential {:min 1, :gen/max 2} :gcp.compute.v1/GuestOsFeature]]
   [:index
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. [Output Only] A zero-based index to this disk, where 0 is reserved for the\nboot disk. If you have many disks attached to an instance, each\ndisk would have a unique index number.\n</pre>\n\n<code>optional int32 index = 100346066;</code>\n\n@return The index."}
    :i32]
   [:initializeParams
    {:optional true,
     :getter-doc
       "<pre>\n[Input Only] Specifies the parameters for a new disk that will be created\nalongside the new instance. Use initialization parameters to create boot\ndisks or local SSDs attached to the new instance.\n\nThis property is mutually exclusive with the source property;\nyou can only define one or the other, but not both.\n</pre>\n\n<code>\noptional .google.cloud.compute.v1.AttachedDiskInitializeParams initialize_params = 17697045;\n</code>\n\n@return The initializeParams.",
     :setter-doc
       "<pre>\n[Input Only] Specifies the parameters for a new disk that will be created\nalongside the new instance. Use initialization parameters to create boot\ndisks or local SSDs attached to the new instance.\n\nThis property is mutually exclusive with the source property;\nyou can only define one or the other, but not both.\n</pre>\n\n<code>\noptional .google.cloud.compute.v1.AttachedDiskInitializeParams initialize_params = 17697045;\n</code>"}
    :gcp.compute.v1/AttachedDiskInitializeParams]
   [:interface
    {:optional true,
     :getter-doc
       "<pre>\nSpecifies the disk interface to use for attaching this disk, which is\neither SCSI or NVME. For most machine types, the\ndefault is SCSI. Local SSDs can use either NVME or SCSI.\nIn certain configurations, persistent disks can use NVMe. For more\ninformation, seeAbout\npersistent disks.\nCheck the Interface enum for the list of possible values.\n</pre>\n\n<code>optional string interface = 502623545;</code>\n\n@return The interface.",
     :setter-doc
       "<pre>\nSpecifies the disk interface to use for attaching this disk, which is\neither SCSI or NVME. For most machine types, the\ndefault is SCSI. Local SSDs can use either NVME or SCSI.\nIn certain configurations, persistent disks can use NVMe. For more\ninformation, seeAbout\npersistent disks.\nCheck the Interface enum for the list of possible values.\n</pre>\n\n<code>optional string interface = 502623545;</code>\n\n@param value The interface to set.\n@return This builder for chaining."}
    [:string {:gen/max 1}]]
   [:kind
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. [Output Only] Type of the resource. Alwayscompute#attachedDisk for attached disks.\n</pre>\n\n<code>optional string kind = 3292052;</code>\n\n@return The kind."}
    [:string {:gen/max 1}]]
   [:licenses
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. [Output Only] Any valid publicly visible licenses.\n</pre>\n\n<code>repeated string licenses = 337642578;</code>\n\n@return A list containing the licenses."}
    :gcp.foreign.com.google.protobuf/ProtocolStringList]
   [:mode
    {:optional true,
     :getter-doc
       "<pre>\nThe mode in which to attach this disk, either READ_WRITE orREAD_ONLY. If not specified, the default is to attach the disk\nin READ_WRITE mode.\nCheck the Mode enum for the list of possible values.\n</pre>\n\n<code>optional string mode = 3357091;</code>\n\n@return The mode.",
     :setter-doc
       "<pre>\nThe mode in which to attach this disk, either READ_WRITE orREAD_ONLY. If not specified, the default is to attach the disk\nin READ_WRITE mode.\nCheck the Mode enum for the list of possible values.\n</pre>\n\n<code>optional string mode = 3357091;</code>\n\n@param value The mode to set.\n@return This builder for chaining."}
    [:string {:gen/max 1}]]
   [:savedState
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. For LocalSSD disks on VM Instances in STOPPED or SUSPENDED state, this\nfield is set to PRESERVED if the LocalSSD data has been saved\nto a persistent location by customer request.  (see the\ndiscard_local_ssd option on Stop/Suspend).\nRead-only in the api.\nCheck the SavedState enum for the list of possible values.\n</pre>\n\n<code>optional string saved_state = 411587801;</code>\n\n@return The savedState."}
    [:string {:gen/max 1}]]
   [:shieldedInstanceInitialState
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. [Output Only] shielded vm initial state stored on disk\n</pre>\n\n<code>\noptional .google.cloud.compute.v1.InitialStateConfig shielded_instance_initial_state = 192356867;\n</code>\n\n@return The shieldedInstanceInitialState."}
    :gcp.compute.v1/InitialStateConfig]
   [:source
    {:optional true,
     :getter-doc
       "<pre>\nSpecifies a valid partial or full URL to an existing Persistent Disk\nresource. When creating a new instance boot disk, one ofinitializeParams.sourceImage orinitializeParams.sourceSnapshot or disks.source\nis required.\n\nIf desired, you can also attach existing non-root persistent disks using\nthis property. This field is only applicable for persistent disks.\n\nNote that for InstanceTemplate, specify the disk name for zonal disk,\nand the URL for regional disk.\n</pre>\n\n<code>optional string source = 177235995;</code>\n\n@return The source.",
     :setter-doc
       "<pre>\nSpecifies a valid partial or full URL to an existing Persistent Disk\nresource. When creating a new instance boot disk, one ofinitializeParams.sourceImage orinitializeParams.sourceSnapshot or disks.source\nis required.\n\nIf desired, you can also attach existing non-root persistent disks using\nthis property. This field is only applicable for persistent disks.\n\nNote that for InstanceTemplate, specify the disk name for zonal disk,\nand the URL for regional disk.\n</pre>\n\n<code>optional string source = 177235995;</code>\n\n@param value The source to set.\n@return This builder for chaining."}
    [:string {:gen/max 1}]]
   [:type
    {:optional true,
     :getter-doc
       "<pre>\nSpecifies the type of the disk, either SCRATCH orPERSISTENT. If not specified, the default isPERSISTENT.\nCheck the Type enum for the list of possible values.\n</pre>\n\n<code>optional string type = 3575610;</code>\n\n@return The type.",
     :setter-doc
       "<pre>\nSpecifies the type of the disk, either SCRATCH orPERSISTENT. If not specified, the default isPERSISTENT.\nCheck the Type enum for the list of possible values.\n</pre>\n\n<code>optional string type = 3575610;</code>\n\n@param value The type to set.\n@return This builder for chaining."}
    [:string {:gen/max 1}]]])

(global/include-registry!
  "gcp.compute.v1.AttachedDisk"
  {:gcp.compute.v1/AttachedDisk schema,
   :gcp.compute.v1/AttachedDisk.Architecture Architecture-schema,
   :gcp.compute.v1/AttachedDisk.Interface Interface-schema,
   :gcp.compute.v1/AttachedDisk.Mode Mode-schema,
   :gcp.compute.v1/AttachedDisk.SavedState SavedState-schema,
   :gcp.compute.v1/AttachedDisk.Type Type-schema})