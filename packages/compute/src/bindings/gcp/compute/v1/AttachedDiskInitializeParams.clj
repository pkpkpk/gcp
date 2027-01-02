;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.compute.v1.AttachedDiskInitializeParams
  {:doc
     "[Input Only] Specifies the parameters for a new disk that will be created\nalongside the new instance. Use initialization parameters to create boot\ndisks or local SSDs attached to the new instance.\n\nThis field is persisted and returned for instanceTemplate and not returned\nin the context of instance.\n\nThis property is mutually exclusive with the source property;\nyou can only define one or the other, but not both.\n\nProtobuf type `google.cloud.compute.v1.AttachedDiskInitializeParams`"
   :file-git-sha "9337a93a7e9f73494d23fbc2fae05df2d4318f11"
   :fqcn "com.google.cloud.compute.v1.AttachedDiskInitializeParams"
   :gcp.dev/certification
     {:base-seed 1798842824267
      :manifest "0d7d1630-c692-5ac3-a86c-a90a31a782c7"
      :passed-stages
        {:smoke 1798842824267 :standard 1798842824268 :stress 1798842824269}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:33:44.300452909Z"}}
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
      "The architecture of the attached disk. Valid values are\narm64 or x86_64.\n\nProtobuf enum `google.cloud.compute.v1.AttachedDiskInitializeParams.Architecture`",
    :gcp/category :nested/enum,
    :gcp/key :gcp.compute.v1/AttachedDiskInitializeParams.Architecture}
   "UNDEFINED_ARCHITECTURE" "ARCHITECTURE_UNSPECIFIED" "ARM64" "X86_64"])

(def OnUpdateAction-schema
  [:enum
   {:closed true,
    :doc
      "Specifies which action to take on instance update with this disk. Default\nis to use the existing disk.\n\nProtobuf enum `google.cloud.compute.v1.AttachedDiskInitializeParams.OnUpdateAction`",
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
      "[Input Only] Specifies the parameters for a new disk that will be created\nalongside the new instance. Use initialization parameters to create boot\ndisks or local SSDs attached to the new instance.\n\nThis field is persisted and returned for instanceTemplate and not returned\nin the context of instance.\n\nThis property is mutually exclusive with the source property;\nyou can only define one or the other, but not both.\n\nProtobuf type `google.cloud.compute.v1.AttachedDiskInitializeParams`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.compute.v1/AttachedDiskInitializeParams}
   [:architecture
    {:optional true,
     :doc
       "The architecture of the attached disk. Valid values are\narm64 or x86_64.\nCheck the Architecture enum for the list of possible values.\n\n`optional string architecture = 302803283;`"}
    [:string {:gen/max 1}]]
   [:description
    {:optional true,
     :doc
       "An optional description. Provide this property when creating the disk.\n\n`optional string description = 422937596;`"}
    [:string {:gen/max 1}]]
   [:diskName
    {:optional true,
     :doc
       "Specifies the disk name. If not specified, the default is to use the name\nof the instance. If a disk with the same name already exists in the given\nregion, the existing disk is attached to the new instance and the\nnew disk is not created.\n\n`optional string disk_name = 92807149;`"}
    [:string {:gen/max 1}]]
   [:diskSizeGb
    {:optional true,
     :doc
       "Specifies the size of the disk in base-2 GB. The size must be at least\n10 GB. If you specify a sourceImage, which is required for\nboot disks, the default size is the size of the sourceImage.\nIf you do not specify a sourceImage, the default disk size\nis 500 GB.\n\n`optional int64 disk_size_gb = 316263735;`"}
    :i64]
   [:diskType
    {:optional true,
     :doc
       "Specifies the disk type used for the boot disk or an additional data\ndisk. For valid disk type values, see\nSupported types for Hyperdisk volumes and\nPersistent Disk type variables.\n\nWhen creating a single instance, you must provide either the full or\npartial URL of the disk type. For example, the following values are\nvalid:\n\n- https://www.googleapis.com/compute/v1/projects/project/zones/zone/diskTypes/diskType\n- projects/project/zones/zone/diskTypes/diskType\n- zones/zone/diskTypes/diskType\n\nWhen creating an instance template, instance flexibility policy, or when\ncreating or updating an all-instances configuration, you specify the\ndisk type without a URL, for example, hyperdisk-balanced.\n\nIf you omit this field for a disk, the default disk type depends on\nthe instance's machine series, as follows.\n\n- For first- and second-generation machine series like N1, N2, T2, and\nM1, the\ndefault disk type is Standard Persistent Disk\n(pd-standard).\n- For C3, C3D, and M3 the default is Balanced Persistent Disk\n(pd-balanced).\n- For other third-generation machine\nseries like A3, H3, Z3, all\nfourth-generation types like C4, N4, M4, and newer machine series,\nthe default is Hyperdisk Balanced\n(hyperdisk-balanced).\n\nThe disk type you specify must be compatible with the instance's machine\nseries. For a list of machine series that support Persistent Disk, see Machine\nseries support for Persistent Disk.\n\nFor a list of machine series that support Hyperdisk, seeMachine\nseries support for Hyperdisk.\n\n`optional string disk_type = 93009052;`"}
    [:string {:gen/max 1}]]
   [:enableConfidentialCompute
    {:optional true,
     :doc
       "Whether this disk is using confidential compute mode.\n\n`optional bool enable_confidential_compute = 102135228;`"}
    :boolean]
   [:labels
    {:optional true,
     :doc
       "Labels to apply to this disk. These can be later modified by thedisks.setLabels method. This field is only applicable for\npersistent disks.\n\n`map<string, string> labels = 500195327;`"}
    [:map-of [:or simple-keyword? [:string {:min 1}]]
     [:string {:min 1, :gen/max 1}]]]
   [:licenses
    {:optional true,
     :doc
       "A list of publicly visible licenses. Reserved for Google's use.\n\n`repeated string licenses = 337642578;`"}
    :gcp.foreign.com.google.protobuf/ProtocolStringList]
   [:onUpdateAction
    {:optional true,
     :doc
       "Specifies which action to take on instance update with this disk. Default\nis to use the existing disk.\nCheck the OnUpdateAction enum for the list of possible values.\n\n`optional string on_update_action = 202451980;`"}
    [:string {:gen/max 1}]]
   [:provisionedIops
    {:optional true,
     :doc
       "Indicates how many IOPS to provision for the disk. This sets the number\nof I/O operations per second that the disk can handle. Values must be\nbetween 10,000 and 120,000. For more details, see theExtreme persistent\ndisk documentation.\n\n`optional int64 provisioned_iops = 186769108;`"}
    :i64]
   [:provisionedThroughput
    {:optional true,
     :doc
       "Indicates how much throughput to provision for the disk. This sets the\nnumber of throughput mb per second that the disk can handle. Values must\ngreater than or equal to 1.\n\n`optional int64 provisioned_throughput = 526524181;`"}
    :i64]
   [:replicaZones
    {:optional true,
     :doc
       "Required for each regional disk associated with the instance. Specify\nthe URLs of the zones where the disk should be replicated to.\nYou must provide exactly two replica zones, and one zone must be the same\nas the instance zone.\n\n`repeated string replica_zones = 48438272;`"}
    :gcp.foreign.com.google.protobuf/ProtocolStringList]
   [:resourceManagerTags
    {:optional true,
     :doc
       "Input only. Resource manager tags to be bound to the disk. Tag keys and values\nhave the same definition as resource\nmanager tags. Keys and values can be either in numeric format,\nsuch as `tagKeys/{tag_key_id}` and `tagValues/{tag_value_id}` or in\nnamespaced format such as `{org_id|project_id}/{tag_key_short_name}` and\n`{tag_value_short_name}`. The field is ignored (both PUT & PATCH) when\nempty.\n\n`map<string, string> resource_manager_tags = 377671164;`"}
    [:map-of [:or simple-keyword? [:string {:min 1}]]
     [:string {:min 1, :gen/max 1}]]]
   [:resourcePolicies
    {:optional true,
     :doc
       "Resource policies applied to this disk for automatic snapshot creations.\nSpecified using the full or partial URL. For instance template, specify\nonly the resource policy name.\n\n`repeated string resource_policies = 22220385;`"}
    :gcp.foreign.com.google.protobuf/ProtocolStringList]
   [:sourceImage
    {:optional true,
     :doc
       "The source image to create this disk. When creating a new instance boot\ndisk, one of initializeParams.sourceImage orinitializeParams.sourceSnapshot or disks.source\nis required.\n\nTo create a disk with one of the public operating system\nimages, specify the image by its family name. For example, specifyfamily/debian-9 to use the latest Debian 9 image:\n\nprojects/debian-cloud/global/images/family/debian-9\n\nAlternatively, use a specific version of a public operating system image:\n\nprojects/debian-cloud/global/images/debian-9-stretch-vYYYYMMDD\n\nTo create a disk with a custom image that you created, specify the\nimage name in the following format:\n\nglobal/images/my-custom-image\n\nYou can also specify a custom image by its image family, which returns\nthe latest version of the image in that family. Replace the image name\nwith family/family-name:\n\nglobal/images/family/my-image-family\n\nIf the source image is deleted later, this field will not be set.\n\n`optional string source_image = 50443319;`"}
    [:string {:gen/max 1}]]
   [:sourceImageEncryptionKey
    {:optional true,
     :doc
       "Thecustomer-supplied\nencryption key of the source image. Required if the source image is\nprotected by a customer-supplied encryption key.\n\nInstanceTemplate and InstancePropertiesPatch do not storecustomer-supplied\nencryption keys, so you cannot create disks for instances in a managed instance group if the\nsource images are encrypted with your own keys.\n\n`optional .google.cloud.compute.v1.CustomerEncryptionKey source_image_encryption_key = 381503659;`"}
    :gcp.compute.v1/CustomerEncryptionKey]
   [:sourceSnapshot
    {:optional true,
     :doc
       "The source snapshot to create this disk. When creating a new instance\nboot disk, one of initializeParams.sourceSnapshot orinitializeParams.sourceImage or disks.source\nis required.\n\nTo create a disk with a snapshot that you created, specify the\nsnapshot name in the following format:\n\nglobal/snapshots/my-backup\n\nIf the source snapshot is deleted later, this field will not be set.\n\nNote: You cannot create VMs in bulk using a snapshot as the source. Use\nan image instead when you create VMs using\nthe bulk\ninsert method.\n\n`optional string source_snapshot = 126061928;`"}
    [:string {:gen/max 1}]]
   [:sourceSnapshotEncryptionKey
    {:optional true,
     :doc
       "Thecustomer-supplied\nencryption key of the source snapshot.\n\n`optional .google.cloud.compute.v1.CustomerEncryptionKey source_snapshot_encryption_key = 303679322;`"}
    :gcp.compute.v1/CustomerEncryptionKey]
   [:storagePool
    {:optional true,
     :doc
       "The storage pool in which the new disk is created. You can provide\nthis as a partial or full URL to the resource. For example, the following\nare valid values:\n\n- https://www.googleapis.com/compute/v1/projects/project/zones/zone/storagePools/storagePool\n- projects/project/zones/zone/storagePools/storagePool\n- zones/zone/storagePools/storagePool\n\n`optional string storage_pool = 360473440;`"}
    [:string {:gen/max 1}]]])

(global/include-registry!
  "gcp.compute.v1.AttachedDiskInitializeParams"
  {:gcp.compute.v1/AttachedDiskInitializeParams schema,
   :gcp.compute.v1/AttachedDiskInitializeParams.Architecture
     Architecture-schema,
   :gcp.compute.v1/AttachedDiskInitializeParams.OnUpdateAction
     OnUpdateAction-schema})