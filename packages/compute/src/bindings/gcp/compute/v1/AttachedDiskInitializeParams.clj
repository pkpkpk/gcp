;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.compute.v1.AttachedDiskInitializeParams
  {:doc
     "<pre>\n[Input Only] Specifies the parameters for a new disk that will be created\nalongside the new instance. Use initialization parameters to create boot\ndisks or local SSDs attached to the new instance.\n\nThis field is persisted and returned for instanceTemplate and not returned\nin the context of instance.\n\nThis property is mutually exclusive with the source property;\nyou can only define one or the other, but not both.\n</pre>\n\nProtobuf type {@code google.cloud.compute.v1.AttachedDiskInitializeParams}"
   :file-git-sha "9337a93a7e9f73494d23fbc2fae05df2d4318f11"
   :fqcn "com.google.cloud.compute.v1.AttachedDiskInitializeParams"
   :gcp.dev/certification
     {:base-seed 1798810097999
      :manifest "0d7d1630-c692-5ac3-a86c-a90a31a782c7"
      :passed-stages
        {:smoke 1798810097999 :standard 1798810098000 :stress 1798810098001}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T13:28:18.032833769Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let long seq simple-keyword?
                   some? when])
  (:require [gcp.compute.v1.CustomerEncryptionKey :as CustomerEncryptionKey]
            [gcp.foreign.com.google.protobuf :as protobuf]
            [gcp.global :as global])
  (:import [com.google.cloud.compute.v1 AttachedDiskInitializeParams
            AttachedDiskInitializeParams$Architecture
            AttachedDiskInitializeParams$Builder
            AttachedDiskInitializeParams$OnUpdateAction]
           [com.google.protobuf ProtocolStringList]))

(declare from-edn
         to-edn
         Architecture-from-edn
         Architecture-to-edn
         OnUpdateAction-from-edn
         OnUpdateAction-to-edn)

(def Architecture-schema
  [:enum
   {:closed true,
    :doc
      "<pre>\nThe architecture of the attached disk. Valid values are\narm64 or x86_64.\n</pre>\n\nProtobuf enum {@code google.cloud.compute.v1.AttachedDiskInitializeParams.Architecture}",
    :gcp/category :nested/enum,
    :gcp/key :gcp.compute.v1/AttachedDiskInitializeParams.Architecture}
   "UNDEFINED_ARCHITECTURE" "ARCHITECTURE_UNSPECIFIED" "ARM64" "X86_64"])

(def OnUpdateAction-schema
  [:enum
   {:closed true,
    :doc
      "<pre>\nSpecifies which action to take on instance update with this disk. Default\nis to use the existing disk.\n</pre>\n\nProtobuf enum {@code google.cloud.compute.v1.AttachedDiskInitializeParams.OnUpdateAction}",
    :gcp/category :nested/enum,
    :gcp/key :gcp.compute.v1/AttachedDiskInitializeParams.OnUpdateAction}
   "UNDEFINED_ON_UPDATE_ACTION" "RECREATE_DISK"
   "RECREATE_DISK_IF_SOURCE_CHANGED" "USE_EXISTING_DISK"])

(defn ^AttachedDiskInitializeParams from-edn
  [arg]
  (global/strict! :gcp.compute.v1/AttachedDiskInitializeParams arg :from-edn)
  (let [builder (AttachedDiskInitializeParams/newBuilder)]
    (when (some? (get arg :architecture))
      (.setArchitecture builder (get arg :architecture)))
    (when (some? (get arg :description))
      (.setDescription builder (get arg :description)))
    (when (some? (get arg :diskName))
      (.setDiskName builder (get arg :diskName)))
    (when (some? (get arg :diskSizeGb))
      (.setDiskSizeGb builder (long (get arg :diskSizeGb))))
    (when (some? (get arg :diskType))
      (.setDiskType builder (get arg :diskType)))
    (when (some? (get arg :enableConfidentialCompute))
      (.setEnableConfidentialCompute builder
                                     (get arg :enableConfidentialCompute)))
    (when (seq (get arg :labels))
      (.putAllLabels builder (global/stringify-keys (get arg :labels))))
    (when (seq (get arg :licenses))
      (.addAllLicenses builder (seq (get arg :licenses))))
    (when (some? (get arg :onUpdateAction))
      (.setOnUpdateAction builder (get arg :onUpdateAction)))
    (when (some? (get arg :provisionedIops))
      (.setProvisionedIops builder (long (get arg :provisionedIops))))
    (when (some? (get arg :provisionedThroughput))
      (.setProvisionedThroughput builder
                                 (long (get arg :provisionedThroughput))))
    (when (seq (get arg :replicaZones))
      (.addAllReplicaZones builder (seq (get arg :replicaZones))))
    (when (seq (get arg :resourceManagerTags))
      (.putAllResourceManagerTags builder
                                  (global/stringify-keys
                                    (get arg :resourceManagerTags))))
    (when (seq (get arg :resourcePolicies))
      (.addAllResourcePolicies builder (seq (get arg :resourcePolicies))))
    (when (some? (get arg :sourceImage))
      (.setSourceImage builder (get arg :sourceImage)))
    (when (some? (get arg :sourceImageEncryptionKey))
      (.setSourceImageEncryptionKey builder
                                    (CustomerEncryptionKey/from-edn
                                      (get arg :sourceImageEncryptionKey))))
    (when (some? (get arg :sourceSnapshot))
      (.setSourceSnapshot builder (get arg :sourceSnapshot)))
    (when (some? (get arg :sourceSnapshotEncryptionKey))
      (.setSourceSnapshotEncryptionKey builder
                                       (CustomerEncryptionKey/from-edn
                                         (get arg
                                              :sourceSnapshotEncryptionKey))))
    (when (some? (get arg :storagePool))
      (.setStoragePool builder (get arg :storagePool)))
    (.build builder)))

(defn to-edn
  [^AttachedDiskInitializeParams arg]
  (when arg
    (let [res (cond-> {}
                (.hasArchitecture arg) (assoc :architecture
                                         (.getArchitecture arg))
                (.hasDescription arg) (assoc :description (.getDescription arg))
                (.hasDiskName arg) (assoc :diskName (.getDiskName arg))
                (.hasDiskSizeGb arg) (assoc :diskSizeGb (.getDiskSizeGb arg))
                (.hasDiskType arg) (assoc :diskType (.getDiskType arg))
                (.hasEnableConfidentialCompute arg)
                  (assoc :enableConfidentialCompute
                    (.getEnableConfidentialCompute arg))
                (seq (.getLabelsMap arg))
                  (assoc :labels (global/keywordize-keys (.getLabelsMap arg)))
                (seq (.getLicensesList arg))
                  (assoc :licenses
                    (protobuf/ProtocolStringList-to-edn (.getLicensesList arg)))
                (.hasOnUpdateAction arg) (assoc :onUpdateAction
                                           (.getOnUpdateAction arg))
                (.hasProvisionedIops arg) (assoc :provisionedIops
                                            (.getProvisionedIops arg))
                (.hasProvisionedThroughput arg)
                  (assoc :provisionedThroughput (.getProvisionedThroughput arg))
                (seq (.getReplicaZonesList arg))
                  (assoc :replicaZones
                    (protobuf/ProtocolStringList-to-edn (.getReplicaZonesList
                                                          arg)))
                (seq (.getResourceManagerTagsMap arg))
                  (assoc :resourceManagerTags
                    (global/keywordize-keys (.getResourceManagerTagsMap arg)))
                (seq (.getResourcePoliciesList arg))
                  (assoc :resourcePolicies
                    (protobuf/ProtocolStringList-to-edn
                      (.getResourcePoliciesList arg)))
                (.hasSourceImage arg) (assoc :sourceImage (.getSourceImage arg))
                (.hasSourceImageEncryptionKey arg)
                  (assoc :sourceImageEncryptionKey
                    (CustomerEncryptionKey/to-edn (.getSourceImageEncryptionKey
                                                    arg)))
                (.hasSourceSnapshot arg) (assoc :sourceSnapshot
                                           (.getSourceSnapshot arg))
                (.hasSourceSnapshotEncryptionKey arg)
                  (assoc :sourceSnapshotEncryptionKey
                    (CustomerEncryptionKey/to-edn
                      (.getSourceSnapshotEncryptionKey arg)))
                (.hasStoragePool arg) (assoc :storagePool
                                        (.getStoragePool arg)))]
      (global/strict! :gcp.compute.v1/AttachedDiskInitializeParams res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\n[Input Only] Specifies the parameters for a new disk that will be created\nalongside the new instance. Use initialization parameters to create boot\ndisks or local SSDs attached to the new instance.\n\nThis field is persisted and returned for instanceTemplate and not returned\nin the context of instance.\n\nThis property is mutually exclusive with the source property;\nyou can only define one or the other, but not both.\n</pre>\n\nProtobuf type {@code google.cloud.compute.v1.AttachedDiskInitializeParams}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.compute.v1/AttachedDiskInitializeParams}
   [:architecture
    {:optional true,
     :getter-doc
       "<pre>\nThe architecture of the attached disk. Valid values are\narm64 or x86_64.\nCheck the Architecture enum for the list of possible values.\n</pre>\n\n<code>optional string architecture = 302803283;</code>\n\n@return The architecture.",
     :setter-doc
       "<pre>\nThe architecture of the attached disk. Valid values are\narm64 or x86_64.\nCheck the Architecture enum for the list of possible values.\n</pre>\n\n<code>optional string architecture = 302803283;</code>\n\n@param value The architecture to set.\n@return This builder for chaining."}
    [:string {:gen/max 1}]]
   [:description
    {:optional true,
     :getter-doc
       "<pre>\nAn optional description. Provide this property when creating the disk.\n</pre>\n\n<code>optional string description = 422937596;</code>\n\n@return The description.",
     :setter-doc
       "<pre>\nAn optional description. Provide this property when creating the disk.\n</pre>\n\n<code>optional string description = 422937596;</code>\n\n@param value The description to set.\n@return This builder for chaining."}
    [:string {:gen/max 1}]]
   [:diskName
    {:optional true,
     :getter-doc
       "<pre>\nSpecifies the disk name. If not specified, the default is to use the name\nof the instance. If a disk with the same name already exists in the given\nregion, the existing disk is attached to the new instance and the\nnew disk is not created.\n</pre>\n\n<code>optional string disk_name = 92807149;</code>\n\n@return The diskName.",
     :setter-doc
       "<pre>\nSpecifies the disk name. If not specified, the default is to use the name\nof the instance. If a disk with the same name already exists in the given\nregion, the existing disk is attached to the new instance and the\nnew disk is not created.\n</pre>\n\n<code>optional string disk_name = 92807149;</code>\n\n@param value The diskName to set.\n@return This builder for chaining."}
    [:string {:gen/max 1}]]
   [:diskSizeGb
    {:optional true,
     :getter-doc
       "<pre>\nSpecifies the size of the disk in base-2 GB. The size must be at least\n10 GB. If you specify a sourceImage, which is required for\nboot disks, the default size is the size of the sourceImage.\nIf you do not specify a sourceImage, the default disk size\nis 500 GB.\n</pre>\n\n<code>optional int64 disk_size_gb = 316263735;</code>\n\n@return The diskSizeGb.",
     :setter-doc
       "<pre>\nSpecifies the size of the disk in base-2 GB. The size must be at least\n10 GB. If you specify a sourceImage, which is required for\nboot disks, the default size is the size of the sourceImage.\nIf you do not specify a sourceImage, the default disk size\nis 500 GB.\n</pre>\n\n<code>optional int64 disk_size_gb = 316263735;</code>\n\n@param value The diskSizeGb to set.\n@return This builder for chaining."}
    :i64]
   [:diskType
    {:optional true,
     :getter-doc
       "<pre>\nSpecifies the disk type used for the boot disk or an additional data\ndisk. For valid disk type values, see\nSupported types for Hyperdisk volumes and\nPersistent Disk type variables.\n\nWhen creating a single instance, you must provide either the full or\npartial URL of the disk type. For example, the following values are\nvalid:\n\n\n- https://www.googleapis.com/compute/v1/projects/project/zones/zone/diskTypes/diskType\n- projects/project/zones/zone/diskTypes/diskType\n- zones/zone/diskTypes/diskType\n\n\n\nWhen creating an instance template, instance flexibility policy, or when\ncreating or updating an all-instances configuration, you specify the\ndisk type without a URL, for example, hyperdisk-balanced.\n\nIf you omit this field for a disk, the default disk type depends on\nthe instance's machine series, as follows.\n\n\n- For first- and second-generation machine series like N1, N2, T2, and\nM1, the\ndefault disk type is Standard Persistent Disk\n(pd-standard).\n- For C3, C3D, and M3 the default is Balanced Persistent Disk\n(pd-balanced).\n- For other third-generation machine\nseries like A3, H3, Z3, all\nfourth-generation types like C4, N4, M4, and newer machine series,\nthe default is Hyperdisk Balanced\n(hyperdisk-balanced).\n\n\n\nThe disk type you specify must be compatible with the instance's machine\nseries. For a list of machine series that support Persistent Disk, see Machine\nseries support for Persistent Disk.\n\nFor a list of machine series that support Hyperdisk, seeMachine\nseries support for Hyperdisk.\n</pre>\n\n<code>optional string disk_type = 93009052;</code>\n\n@return The diskType.",
     :setter-doc
       "<pre>\nSpecifies the disk type used for the boot disk or an additional data\ndisk. For valid disk type values, see\nSupported types for Hyperdisk volumes and\nPersistent Disk type variables.\n\nWhen creating a single instance, you must provide either the full or\npartial URL of the disk type. For example, the following values are\nvalid:\n\n\n- https://www.googleapis.com/compute/v1/projects/project/zones/zone/diskTypes/diskType\n- projects/project/zones/zone/diskTypes/diskType\n- zones/zone/diskTypes/diskType\n\n\n\nWhen creating an instance template, instance flexibility policy, or when\ncreating or updating an all-instances configuration, you specify the\ndisk type without a URL, for example, hyperdisk-balanced.\n\nIf you omit this field for a disk, the default disk type depends on\nthe instance's machine series, as follows.\n\n\n- For first- and second-generation machine series like N1, N2, T2, and\nM1, the\ndefault disk type is Standard Persistent Disk\n(pd-standard).\n- For C3, C3D, and M3 the default is Balanced Persistent Disk\n(pd-balanced).\n- For other third-generation machine\nseries like A3, H3, Z3, all\nfourth-generation types like C4, N4, M4, and newer machine series,\nthe default is Hyperdisk Balanced\n(hyperdisk-balanced).\n\n\n\nThe disk type you specify must be compatible with the instance's machine\nseries. For a list of machine series that support Persistent Disk, see Machine\nseries support for Persistent Disk.\n\nFor a list of machine series that support Hyperdisk, seeMachine\nseries support for Hyperdisk.\n</pre>\n\n<code>optional string disk_type = 93009052;</code>\n\n@param value The diskType to set.\n@return This builder for chaining."}
    [:string {:gen/max 1}]]
   [:enableConfidentialCompute
    {:optional true,
     :getter-doc
       "<pre>\nWhether this disk is using confidential compute mode.\n</pre>\n\n<code>optional bool enable_confidential_compute = 102135228;</code>\n\n@return The enableConfidentialCompute.",
     :setter-doc
       "<pre>\nWhether this disk is using confidential compute mode.\n</pre>\n\n<code>optional bool enable_confidential_compute = 102135228;</code>\n\n@param value The enableConfidentialCompute to set.\n@return This builder for chaining."}
    :boolean]
   [:labels
    {:optional true,
     :getter-doc
       "<pre>\nLabels to apply to this disk. These can be later modified by thedisks.setLabels method. This field is only applicable for\npersistent disks.\n</pre>\n\n<code>map&lt;string, string&gt; labels = 500195327;</code>",
     :setter-doc
       "<pre>\nLabels to apply to this disk. These can be later modified by thedisks.setLabels method. This field is only applicable for\npersistent disks.\n</pre>\n\n<code>map&lt;string, string&gt; labels = 500195327;</code>"}
    [:map-of [:or simple-keyword? [:string {:min 1}]]
     [:string {:min 1, :gen/max 1}]]]
   [:licenses
    {:optional true,
     :getter-doc
       "<pre>\nA list of publicly visible licenses. Reserved for Google's use.\n</pre>\n\n<code>repeated string licenses = 337642578;</code>\n\n@return A list containing the licenses.",
     :setter-doc
       "<pre>\nA list of publicly visible licenses. Reserved for Google's use.\n</pre>\n\n<code>repeated string licenses = 337642578;</code>\n\n@param values The licenses to add.\n@return This builder for chaining."}
    :gcp.foreign.com.google.protobuf/ProtocolStringList]
   [:onUpdateAction
    {:optional true,
     :getter-doc
       "<pre>\nSpecifies which action to take on instance update with this disk. Default\nis to use the existing disk.\nCheck the OnUpdateAction enum for the list of possible values.\n</pre>\n\n<code>optional string on_update_action = 202451980;</code>\n\n@return The onUpdateAction.",
     :setter-doc
       "<pre>\nSpecifies which action to take on instance update with this disk. Default\nis to use the existing disk.\nCheck the OnUpdateAction enum for the list of possible values.\n</pre>\n\n<code>optional string on_update_action = 202451980;</code>\n\n@param value The onUpdateAction to set.\n@return This builder for chaining."}
    [:string {:gen/max 1}]]
   [:provisionedIops
    {:optional true,
     :getter-doc
       "<pre>\nIndicates how many IOPS to provision for the disk. This sets the number\nof I/O operations per second that the disk can handle. Values must be\nbetween 10,000 and 120,000. For more details, see theExtreme persistent\ndisk documentation.\n</pre>\n\n<code>optional int64 provisioned_iops = 186769108;</code>\n\n@return The provisionedIops.",
     :setter-doc
       "<pre>\nIndicates how many IOPS to provision for the disk. This sets the number\nof I/O operations per second that the disk can handle. Values must be\nbetween 10,000 and 120,000. For more details, see theExtreme persistent\ndisk documentation.\n</pre>\n\n<code>optional int64 provisioned_iops = 186769108;</code>\n\n@param value The provisionedIops to set.\n@return This builder for chaining."}
    :i64]
   [:provisionedThroughput
    {:optional true,
     :getter-doc
       "<pre>\nIndicates how much throughput to provision for the disk. This sets the\nnumber of throughput mb per second that the disk can handle. Values must\ngreater than or equal to 1.\n</pre>\n\n<code>optional int64 provisioned_throughput = 526524181;</code>\n\n@return The provisionedThroughput.",
     :setter-doc
       "<pre>\nIndicates how much throughput to provision for the disk. This sets the\nnumber of throughput mb per second that the disk can handle. Values must\ngreater than or equal to 1.\n</pre>\n\n<code>optional int64 provisioned_throughput = 526524181;</code>\n\n@param value The provisionedThroughput to set.\n@return This builder for chaining."}
    :i64]
   [:replicaZones
    {:optional true,
     :getter-doc
       "<pre>\nRequired for each regional disk associated with the instance. Specify\nthe URLs of the zones where the disk should be replicated to.\nYou must provide exactly two replica zones, and one zone must be the same\nas the instance zone.\n</pre>\n\n<code>repeated string replica_zones = 48438272;</code>\n\n@return A list containing the replicaZones.",
     :setter-doc
       "<pre>\nRequired for each regional disk associated with the instance. Specify\nthe URLs of the zones where the disk should be replicated to.\nYou must provide exactly two replica zones, and one zone must be the same\nas the instance zone.\n</pre>\n\n<code>repeated string replica_zones = 48438272;</code>\n\n@param values The replicaZones to add.\n@return This builder for chaining."}
    :gcp.foreign.com.google.protobuf/ProtocolStringList]
   [:resourceManagerTags
    {:optional true,
     :getter-doc
       "<pre>\nInput only. Resource manager tags to be bound to the disk. Tag keys and values\nhave the same definition as resource\nmanager tags. Keys and values can be either in numeric format,\nsuch as `tagKeys/{tag_key_id}` and `tagValues/{tag_value_id}` or in\nnamespaced format such as `{org_id|project_id}/{tag_key_short_name}` and\n`{tag_value_short_name}`. The field is ignored (both PUT &amp; PATCH) when\nempty.\n</pre>\n\n<code>map&lt;string, string&gt; resource_manager_tags = 377671164;</code>",
     :setter-doc
       "<pre>\nInput only. Resource manager tags to be bound to the disk. Tag keys and values\nhave the same definition as resource\nmanager tags. Keys and values can be either in numeric format,\nsuch as `tagKeys/{tag_key_id}` and `tagValues/{tag_value_id}` or in\nnamespaced format such as `{org_id|project_id}/{tag_key_short_name}` and\n`{tag_value_short_name}`. The field is ignored (both PUT &amp; PATCH) when\nempty.\n</pre>\n\n<code>map&lt;string, string&gt; resource_manager_tags = 377671164;</code>"}
    [:map-of [:or simple-keyword? [:string {:min 1}]]
     [:string {:min 1, :gen/max 1}]]]
   [:resourcePolicies
    {:optional true,
     :getter-doc
       "<pre>\nResource policies applied to this disk for automatic snapshot creations.\nSpecified using the full or partial URL. For instance template, specify\nonly the resource policy name.\n</pre>\n\n<code>repeated string resource_policies = 22220385;</code>\n\n@return A list containing the resourcePolicies.",
     :setter-doc
       "<pre>\nResource policies applied to this disk for automatic snapshot creations.\nSpecified using the full or partial URL. For instance template, specify\nonly the resource policy name.\n</pre>\n\n<code>repeated string resource_policies = 22220385;</code>\n\n@param values The resourcePolicies to add.\n@return This builder for chaining."}
    :gcp.foreign.com.google.protobuf/ProtocolStringList]
   [:sourceImage
    {:optional true,
     :getter-doc
       "<pre>\nThe source image to create this disk. When creating a new instance boot\ndisk, one of initializeParams.sourceImage orinitializeParams.sourceSnapshot or disks.source\nis required.\n\nTo create a disk with one of the public operating system\nimages, specify the image by its family name. For example, specifyfamily/debian-9 to use the latest Debian 9 image:\n\nprojects/debian-cloud/global/images/family/debian-9\n\n\nAlternatively, use a specific version of a public operating system image:\n\nprojects/debian-cloud/global/images/debian-9-stretch-vYYYYMMDD\n\n\nTo create a disk with a custom image that you created, specify the\nimage name in the following format:\n\nglobal/images/my-custom-image\n\n\nYou can also specify a custom image by its image family, which returns\nthe latest version of the image in that family. Replace the image name\nwith family/family-name:\n\nglobal/images/family/my-image-family\n\n\nIf the source image is deleted later, this field will not be set.\n</pre>\n\n<code>optional string source_image = 50443319;</code>\n\n@return The sourceImage.",
     :setter-doc
       "<pre>\nThe source image to create this disk. When creating a new instance boot\ndisk, one of initializeParams.sourceImage orinitializeParams.sourceSnapshot or disks.source\nis required.\n\nTo create a disk with one of the public operating system\nimages, specify the image by its family name. For example, specifyfamily/debian-9 to use the latest Debian 9 image:\n\nprojects/debian-cloud/global/images/family/debian-9\n\n\nAlternatively, use a specific version of a public operating system image:\n\nprojects/debian-cloud/global/images/debian-9-stretch-vYYYYMMDD\n\n\nTo create a disk with a custom image that you created, specify the\nimage name in the following format:\n\nglobal/images/my-custom-image\n\n\nYou can also specify a custom image by its image family, which returns\nthe latest version of the image in that family. Replace the image name\nwith family/family-name:\n\nglobal/images/family/my-image-family\n\n\nIf the source image is deleted later, this field will not be set.\n</pre>\n\n<code>optional string source_image = 50443319;</code>\n\n@param value The sourceImage to set.\n@return This builder for chaining."}
    [:string {:gen/max 1}]]
   [:sourceImageEncryptionKey
    {:optional true,
     :getter-doc
       "<pre>\nThecustomer-supplied\nencryption key of the source image. Required if the source image is\nprotected by a customer-supplied encryption key.\n\nInstanceTemplate and InstancePropertiesPatch do not storecustomer-supplied\nencryption keys, so you cannot create disks for instances in a managed instance group if the\nsource images are encrypted with your own keys.\n</pre>\n\n<code>\noptional .google.cloud.compute.v1.CustomerEncryptionKey source_image_encryption_key = 381503659;\n</code>\n\n@return The sourceImageEncryptionKey.",
     :setter-doc
       "<pre>\nThecustomer-supplied\nencryption key of the source image. Required if the source image is\nprotected by a customer-supplied encryption key.\n\nInstanceTemplate and InstancePropertiesPatch do not storecustomer-supplied\nencryption keys, so you cannot create disks for instances in a managed instance group if the\nsource images are encrypted with your own keys.\n</pre>\n\n<code>\noptional .google.cloud.compute.v1.CustomerEncryptionKey source_image_encryption_key = 381503659;\n</code>"}
    :gcp.compute.v1/CustomerEncryptionKey]
   [:sourceSnapshot
    {:optional true,
     :getter-doc
       "<pre>\nThe source snapshot to create this disk. When creating a new instance\nboot disk, one of initializeParams.sourceSnapshot orinitializeParams.sourceImage or disks.source\nis required.\n\nTo create a disk with a snapshot that you created, specify the\nsnapshot name in the following format:\n\nglobal/snapshots/my-backup\n\n\nIf the source snapshot is deleted later, this field will not be set.\n\nNote: You cannot create VMs in bulk using a snapshot as the source. Use\nan image instead when you create VMs using\nthe bulk\ninsert method.\n</pre>\n\n<code>optional string source_snapshot = 126061928;</code>\n\n@return The sourceSnapshot.",
     :setter-doc
       "<pre>\nThe source snapshot to create this disk. When creating a new instance\nboot disk, one of initializeParams.sourceSnapshot orinitializeParams.sourceImage or disks.source\nis required.\n\nTo create a disk with a snapshot that you created, specify the\nsnapshot name in the following format:\n\nglobal/snapshots/my-backup\n\n\nIf the source snapshot is deleted later, this field will not be set.\n\nNote: You cannot create VMs in bulk using a snapshot as the source. Use\nan image instead when you create VMs using\nthe bulk\ninsert method.\n</pre>\n\n<code>optional string source_snapshot = 126061928;</code>\n\n@param value The sourceSnapshot to set.\n@return This builder for chaining."}
    [:string {:gen/max 1}]]
   [:sourceSnapshotEncryptionKey
    {:optional true,
     :getter-doc
       "<pre>\nThecustomer-supplied\nencryption key of the source snapshot.\n</pre>\n\n<code>\noptional .google.cloud.compute.v1.CustomerEncryptionKey source_snapshot_encryption_key = 303679322;\n</code>\n\n@return The sourceSnapshotEncryptionKey.",
     :setter-doc
       "<pre>\nThecustomer-supplied\nencryption key of the source snapshot.\n</pre>\n\n<code>\noptional .google.cloud.compute.v1.CustomerEncryptionKey source_snapshot_encryption_key = 303679322;\n</code>"}
    :gcp.compute.v1/CustomerEncryptionKey]
   [:storagePool
    {:optional true,
     :getter-doc
       "<pre>\nThe storage pool in which the new disk is created. You can provide\nthis as a partial or full URL to the resource. For example, the following\nare valid values:\n\n\n- https://www.googleapis.com/compute/v1/projects/project/zones/zone/storagePools/storagePool\n- projects/project/zones/zone/storagePools/storagePool\n- zones/zone/storagePools/storagePool\n</pre>\n\n<code>optional string storage_pool = 360473440;</code>\n\n@return The storagePool.",
     :setter-doc
       "<pre>\nThe storage pool in which the new disk is created. You can provide\nthis as a partial or full URL to the resource. For example, the following\nare valid values:\n\n\n- https://www.googleapis.com/compute/v1/projects/project/zones/zone/storagePools/storagePool\n- projects/project/zones/zone/storagePools/storagePool\n- zones/zone/storagePools/storagePool\n</pre>\n\n<code>optional string storage_pool = 360473440;</code>\n\n@param value The storagePool to set.\n@return This builder for chaining."}
    [:string {:gen/max 1}]]])

(global/include-registry!
  "gcp.compute.v1.AttachedDiskInitializeParams"
  {:gcp.compute.v1/AttachedDiskInitializeParams schema,
   :gcp.compute.v1/AttachedDiskInitializeParams.Architecture
     Architecture-schema,
   :gcp.compute.v1/AttachedDiskInitializeParams.OnUpdateAction
     OnUpdateAction-schema})