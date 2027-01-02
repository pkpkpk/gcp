;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.compute.v1.Disk
  {:doc
     "Represents a Persistent Disk resource.\n\nGoogle Compute Engine has two Disk resources:\n\n* [Zonal](/compute/docs/reference/rest/v1/disks)\n* [Regional](/compute/docs/reference/rest/v1/regionDisks)\n\nPersistent disks are required for running your VM instances.\nCreate both boot and non-boot (data) persistent disks. For more information,\nread Persistent Disks. For more\nstorage options, read Storage options.\n\nThe disks resource represents a zonal persistent disk.\nFor more information, readZonal persistent disks.\n\nThe regionDisks resource represents a\nregional persistent disk.  For more information, read\nRegional resources.\n\nProtobuf type `google.cloud.compute.v1.Disk`"
   :file-git-sha "75944f3ef3597403f76da765f8eb1091b0401537"
   :fqcn "com.google.cloud.compute.v1.Disk"
   :gcp.dev/certification
     {:base-seed 1798842825848
      :manifest "0d7d1630-c692-5ac3-a86c-a90a31a782c7"
      :passed-stages
        {:smoke 1798842825848 :standard 1798842825849 :stress 1798842825850}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:33:45.925378561Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let long mapv seq
                   simple-keyword? some? when])
  (:require [gcp.compute.v1.CustomerEncryptionKey :as CustomerEncryptionKey]
            [gcp.compute.v1.DiskAsyncReplication :as DiskAsyncReplication]
            [gcp.compute.v1.DiskAsyncReplicationList :as
             DiskAsyncReplicationList]
            [gcp.compute.v1.DiskParams :as DiskParams]
            [gcp.compute.v1.DiskResourceStatus :as DiskResourceStatus]
            [gcp.compute.v1.GuestOsFeature :as GuestOsFeature]
            [gcp.foreign.com.google.protobuf :as protobuf]
            [gcp.global :as global])
  (:import [com.google.cloud.compute.v1 Disk Disk$AccessMode Disk$Architecture
            Disk$Builder Disk$Status]
           [com.google.protobuf ProtocolStringList]))

(declare from-edn
         to-edn
         AccessMode-from-edn
         AccessMode-to-edn
         Architecture-from-edn
         Architecture-to-edn
         Status-from-edn
         Status-to-edn)

(def AccessMode-schema
  [:enum
   {:closed true,
    :doc
      "The access mode of the disk.\n\n- READ_WRITE_SINGLE: The default AccessMode, means the\ndisk can be attached to single instance in RW mode.\n- READ_WRITE_MANY: The AccessMode means the disk can be\nattached to multiple instances in RW mode.\n- READ_ONLY_MANY: The AccessMode means the disk can be\nattached to multiple instances in RO mode.\n\nThe AccessMode is only valid for Hyperdisk disk types.\n\nProtobuf enum `google.cloud.compute.v1.Disk.AccessMode`",
    :gcp/category :nested/enum,
    :gcp/key :gcp.compute.v1/Disk.AccessMode} "UNDEFINED_ACCESS_MODE"
   "READ_ONLY_MANY" "READ_WRITE_MANY" "READ_WRITE_SINGLE"])

(def Architecture-schema
  [:enum
   {:closed true,
    :doc
      "The architecture of the disk. Valid values are\nARM64 or X86_64.\n\nProtobuf enum `google.cloud.compute.v1.Disk.Architecture`",
    :gcp/category :nested/enum,
    :gcp/key :gcp.compute.v1/Disk.Architecture} "UNDEFINED_ARCHITECTURE"
   "ARCHITECTURE_UNSPECIFIED" "ARM64" "X86_64"])

(def Status-schema
  [:enum
   {:closed true,
    :doc
      "Output only. [Output Only] The status of disk creation.\n\n- CREATING: Disk is provisioning.\n- RESTORING: Source data is being copied into the\ndisk.\n- FAILED: Disk creation failed.\n- READY: Disk is ready for use.\n- DELETING: Disk is deleting.\n\nProtobuf enum `google.cloud.compute.v1.Disk.Status`",
    :gcp/category :nested/enum,
    :gcp/key :gcp.compute.v1/Disk.Status} "UNDEFINED_STATUS" "CREATING"
   "DELETING" "FAILED" "READY" "RESTORING" "UNAVAILABLE"])

(defn ^Disk from-edn
  [arg]
  (global/strict! :gcp.compute.v1/Disk arg :from-edn)
  (let [builder (Disk/newBuilder)]
    (when (some? (get arg :accessMode))
      (.setAccessMode builder (get arg :accessMode)))
    (when (some? (get arg :architecture))
      (.setArchitecture builder (get arg :architecture)))
    (when (some? (get arg :asyncPrimaryDisk))
      (.setAsyncPrimaryDisk builder
                            (DiskAsyncReplication/from-edn
                              (get arg :asyncPrimaryDisk))))
    (when (seq (get arg :asyncSecondaryDisks))
      (.putAllAsyncSecondaryDisks builder
                                  (global/stringify-keys
                                    (get arg :asyncSecondaryDisks)
                                    DiskAsyncReplicationList/from-edn)))
    (when (some? (get arg :creationTimestamp))
      (.setCreationTimestamp builder (get arg :creationTimestamp)))
    (when (some? (get arg :description))
      (.setDescription builder (get arg :description)))
    (when (some? (get arg :diskEncryptionKey))
      (.setDiskEncryptionKey builder
                             (CustomerEncryptionKey/from-edn
                               (get arg :diskEncryptionKey))))
    (when (some? (get arg :enableConfidentialCompute))
      (.setEnableConfidentialCompute builder
                                     (get arg :enableConfidentialCompute)))
    (when (seq (get arg :guestOsFeatures))
      (.addAllGuestOsFeatures builder
                              (mapv GuestOsFeature/from-edn
                                (get arg :guestOsFeatures))))
    (when (some? (get arg :id)) (.setId builder (long (get arg :id))))
    (when (some? (get arg :kind)) (.setKind builder (get arg :kind)))
    (when (some? (get arg :labelFingerprint))
      (.setLabelFingerprint builder (get arg :labelFingerprint)))
    (when (seq (get arg :labels))
      (.putAllLabels builder (global/stringify-keys (get arg :labels))))
    (when (some? (get arg :lastAttachTimestamp))
      (.setLastAttachTimestamp builder (get arg :lastAttachTimestamp)))
    (when (some? (get arg :lastDetachTimestamp))
      (.setLastDetachTimestamp builder (get arg :lastDetachTimestamp)))
    (when (seq (get arg :licenseCodes))
      (.addAllLicenseCodes builder (seq (get arg :licenseCodes))))
    (when (seq (get arg :licenses))
      (.addAllLicenses builder (seq (get arg :licenses))))
    (when (some? (get arg :locationHint))
      (.setLocationHint builder (get arg :locationHint)))
    (when (some? (get arg :name)) (.setName builder (get arg :name)))
    (when (some? (get arg :options)) (.setOptions builder (get arg :options)))
    (when (some? (get arg :params))
      (.setParams builder (DiskParams/from-edn (get arg :params))))
    (when (some? (get arg :physicalBlockSizeBytes))
      (.setPhysicalBlockSizeBytes builder
                                  (long (get arg :physicalBlockSizeBytes))))
    (when (some? (get arg :provisionedIops))
      (.setProvisionedIops builder (long (get arg :provisionedIops))))
    (when (some? (get arg :provisionedThroughput))
      (.setProvisionedThroughput builder
                                 (long (get arg :provisionedThroughput))))
    (when (some? (get arg :region)) (.setRegion builder (get arg :region)))
    (when (seq (get arg :replicaZones))
      (.addAllReplicaZones builder (seq (get arg :replicaZones))))
    (when (seq (get arg :resourcePolicies))
      (.addAllResourcePolicies builder (seq (get arg :resourcePolicies))))
    (when (some? (get arg :resourceStatus))
      (.setResourceStatus builder
                          (DiskResourceStatus/from-edn (get arg
                                                            :resourceStatus))))
    (when (some? (get arg :satisfiesPzi))
      (.setSatisfiesPzi builder (get arg :satisfiesPzi)))
    (when (some? (get arg :satisfiesPzs))
      (.setSatisfiesPzs builder (get arg :satisfiesPzs)))
    (when (some? (get arg :selfLink))
      (.setSelfLink builder (get arg :selfLink)))
    (when (some? (get arg :sizeGb))
      (.setSizeGb builder (long (get arg :sizeGb))))
    (when (some? (get arg :sourceConsistencyGroupPolicy))
      (.setSourceConsistencyGroupPolicy builder
                                        (get arg
                                             :sourceConsistencyGroupPolicy)))
    (when (some? (get arg :sourceConsistencyGroupPolicyId))
      (.setSourceConsistencyGroupPolicyId
        builder
        (get arg :sourceConsistencyGroupPolicyId)))
    (when (some? (get arg :sourceDisk))
      (.setSourceDisk builder (get arg :sourceDisk)))
    (when (some? (get arg :sourceDiskId))
      (.setSourceDiskId builder (get arg :sourceDiskId)))
    (when (some? (get arg :sourceImage))
      (.setSourceImage builder (get arg :sourceImage)))
    (when (some? (get arg :sourceImageEncryptionKey))
      (.setSourceImageEncryptionKey builder
                                    (CustomerEncryptionKey/from-edn
                                      (get arg :sourceImageEncryptionKey))))
    (when (some? (get arg :sourceImageId))
      (.setSourceImageId builder (get arg :sourceImageId)))
    (when (some? (get arg :sourceInstantSnapshot))
      (.setSourceInstantSnapshot builder (get arg :sourceInstantSnapshot)))
    (when (some? (get arg :sourceInstantSnapshotId))
      (.setSourceInstantSnapshotId builder (get arg :sourceInstantSnapshotId)))
    (when (some? (get arg :sourceMachineImage))
      (.setSourceMachineImage builder (get arg :sourceMachineImage)))
    (when (some? (get arg :sourceMachineImageDiskDeviceName))
      (.setSourceMachineImageDiskDeviceName
        builder
        (get arg :sourceMachineImageDiskDeviceName)))
    (when (some? (get arg :sourceMachineImageEncryptionKey))
      (.setSourceMachineImageEncryptionKey
        builder
        (CustomerEncryptionKey/from-edn
          (get arg :sourceMachineImageEncryptionKey))))
    (when (some? (get arg :sourceMachineImageId))
      (.setSourceMachineImageId builder (get arg :sourceMachineImageId)))
    (when (some? (get arg :sourceSnapshot))
      (.setSourceSnapshot builder (get arg :sourceSnapshot)))
    (when (some? (get arg :sourceSnapshotEncryptionKey))
      (.setSourceSnapshotEncryptionKey builder
                                       (CustomerEncryptionKey/from-edn
                                         (get arg
                                              :sourceSnapshotEncryptionKey))))
    (when (some? (get arg :sourceSnapshotId))
      (.setSourceSnapshotId builder (get arg :sourceSnapshotId)))
    (when (some? (get arg :sourceStorageObject))
      (.setSourceStorageObject builder (get arg :sourceStorageObject)))
    (when (some? (get arg :status)) (.setStatus builder (get arg :status)))
    (when (some? (get arg :storagePool))
      (.setStoragePool builder (get arg :storagePool)))
    (when (some? (get arg :type)) (.setType builder (get arg :type)))
    (when (seq (get arg :users)) (.addAllUsers builder (seq (get arg :users))))
    (when (some? (get arg :zone)) (.setZone builder (get arg :zone)))
    (.build builder)))

(defn to-edn
  [^Disk arg]
  (when arg
    (let [res (cond-> {}
                (.hasAccessMode arg) (assoc :accessMode (.getAccessMode arg))
                (.hasArchitecture arg) (assoc :architecture
                                         (.getArchitecture arg))
                (.hasAsyncPrimaryDisk arg) (assoc :asyncPrimaryDisk
                                             (DiskAsyncReplication/to-edn
                                               (.getAsyncPrimaryDisk arg)))
                (seq (.getAsyncSecondaryDisksMap arg))
                  (assoc :asyncSecondaryDisks
                    (global/keywordize-keys (.getAsyncSecondaryDisksMap arg)
                                            DiskAsyncReplicationList/to-edn))
                (.hasCreationTimestamp arg) (assoc :creationTimestamp
                                              (.getCreationTimestamp arg))
                (.hasDescription arg) (assoc :description (.getDescription arg))
                (.hasDiskEncryptionKey arg) (assoc :diskEncryptionKey
                                              (CustomerEncryptionKey/to-edn
                                                (.getDiskEncryptionKey arg)))
                (.hasEnableConfidentialCompute arg)
                  (assoc :enableConfidentialCompute
                    (.getEnableConfidentialCompute arg))
                (seq (.getGuestOsFeaturesList arg))
                  (assoc :guestOsFeatures
                    (mapv GuestOsFeature/to-edn (.getGuestOsFeaturesList arg)))
                (.hasId arg) (assoc :id (.getId arg))
                (.hasKind arg) (assoc :kind (.getKind arg))
                (.hasLabelFingerprint arg) (assoc :labelFingerprint
                                             (.getLabelFingerprint arg))
                (seq (.getLabelsMap arg))
                  (assoc :labels (global/keywordize-keys (.getLabelsMap arg)))
                (.hasLastAttachTimestamp arg) (assoc :lastAttachTimestamp
                                                (.getLastAttachTimestamp arg))
                (.hasLastDetachTimestamp arg) (assoc :lastDetachTimestamp
                                                (.getLastDetachTimestamp arg))
                (seq (.getLicenseCodesList arg))
                  (assoc :licenseCodes (seq (.getLicenseCodesList arg)))
                (seq (.getLicensesList arg))
                  (assoc :licenses
                    (protobuf/ProtocolStringList-to-edn (.getLicensesList arg)))
                (.hasLocationHint arg) (assoc :locationHint
                                         (.getLocationHint arg))
                (.hasName arg) (assoc :name (.getName arg))
                (.hasOptions arg) (assoc :options (.getOptions arg))
                (.hasParams arg) (assoc :params
                                   (DiskParams/to-edn (.getParams arg)))
                (.hasPhysicalBlockSizeBytes arg) (assoc :physicalBlockSizeBytes
                                                   (.getPhysicalBlockSizeBytes
                                                     arg))
                (.hasProvisionedIops arg) (assoc :provisionedIops
                                            (.getProvisionedIops arg))
                (.hasProvisionedThroughput arg)
                  (assoc :provisionedThroughput (.getProvisionedThroughput arg))
                (.hasRegion arg) (assoc :region (.getRegion arg))
                (seq (.getReplicaZonesList arg))
                  (assoc :replicaZones
                    (protobuf/ProtocolStringList-to-edn (.getReplicaZonesList
                                                          arg)))
                (seq (.getResourcePoliciesList arg))
                  (assoc :resourcePolicies
                    (protobuf/ProtocolStringList-to-edn
                      (.getResourcePoliciesList arg)))
                (.hasResourceStatus arg) (assoc :resourceStatus
                                           (DiskResourceStatus/to-edn
                                             (.getResourceStatus arg)))
                (.hasSatisfiesPzi arg) (assoc :satisfiesPzi
                                         (.getSatisfiesPzi arg))
                (.hasSatisfiesPzs arg) (assoc :satisfiesPzs
                                         (.getSatisfiesPzs arg))
                (.hasSelfLink arg) (assoc :selfLink (.getSelfLink arg))
                (.hasSizeGb arg) (assoc :sizeGb (.getSizeGb arg))
                (.hasSourceConsistencyGroupPolicy arg)
                  (assoc :sourceConsistencyGroupPolicy
                    (.getSourceConsistencyGroupPolicy arg))
                (.hasSourceConsistencyGroupPolicyId arg)
                  (assoc :sourceConsistencyGroupPolicyId
                    (.getSourceConsistencyGroupPolicyId arg))
                (.hasSourceDisk arg) (assoc :sourceDisk (.getSourceDisk arg))
                (.hasSourceDiskId arg) (assoc :sourceDiskId
                                         (.getSourceDiskId arg))
                (.hasSourceImage arg) (assoc :sourceImage (.getSourceImage arg))
                (.hasSourceImageEncryptionKey arg)
                  (assoc :sourceImageEncryptionKey
                    (CustomerEncryptionKey/to-edn (.getSourceImageEncryptionKey
                                                    arg)))
                (.hasSourceImageId arg) (assoc :sourceImageId
                                          (.getSourceImageId arg))
                (.hasSourceInstantSnapshot arg)
                  (assoc :sourceInstantSnapshot (.getSourceInstantSnapshot arg))
                (.hasSourceInstantSnapshotId arg)
                  (assoc :sourceInstantSnapshotId
                    (.getSourceInstantSnapshotId arg))
                (.hasSourceMachineImage arg) (assoc :sourceMachineImage
                                               (.getSourceMachineImage arg))
                (.hasSourceMachineImageDiskDeviceName arg)
                  (assoc :sourceMachineImageDiskDeviceName
                    (.getSourceMachineImageDiskDeviceName arg))
                (.hasSourceMachineImageEncryptionKey arg)
                  (assoc :sourceMachineImageEncryptionKey
                    (CustomerEncryptionKey/to-edn
                      (.getSourceMachineImageEncryptionKey arg)))
                (.hasSourceMachineImageId arg) (assoc :sourceMachineImageId
                                                 (.getSourceMachineImageId arg))
                (.hasSourceSnapshot arg) (assoc :sourceSnapshot
                                           (.getSourceSnapshot arg))
                (.hasSourceSnapshotEncryptionKey arg)
                  (assoc :sourceSnapshotEncryptionKey
                    (CustomerEncryptionKey/to-edn
                      (.getSourceSnapshotEncryptionKey arg)))
                (.hasSourceSnapshotId arg) (assoc :sourceSnapshotId
                                             (.getSourceSnapshotId arg))
                (.hasSourceStorageObject arg) (assoc :sourceStorageObject
                                                (.getSourceStorageObject arg))
                (.hasStatus arg) (assoc :status (.getStatus arg))
                (.hasStoragePool arg) (assoc :storagePool (.getStoragePool arg))
                (.hasType arg) (assoc :type (.getType arg))
                (seq (.getUsersList arg)) (assoc :users
                                            (protobuf/ProtocolStringList-to-edn
                                              (.getUsersList arg)))
                (.hasZone arg) (assoc :zone (.getZone arg)))]
      (global/strict! :gcp.compute.v1/Disk res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Represents a Persistent Disk resource.\n\nGoogle Compute Engine has two Disk resources:\n\n* [Zonal](/compute/docs/reference/rest/v1/disks)\n* [Regional](/compute/docs/reference/rest/v1/regionDisks)\n\nPersistent disks are required for running your VM instances.\nCreate both boot and non-boot (data) persistent disks. For more information,\nread Persistent Disks. For more\nstorage options, read Storage options.\n\nThe disks resource represents a zonal persistent disk.\nFor more information, readZonal persistent disks.\n\nThe regionDisks resource represents a\nregional persistent disk.  For more information, read\nRegional resources.\n\nProtobuf type `google.cloud.compute.v1.Disk`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.compute.v1/Disk}
   [:accessMode
    {:optional true,
     :doc
       "The access mode of the disk.\n\n- READ_WRITE_SINGLE: The default AccessMode, means the\ndisk can be attached to single instance in RW mode.\n- READ_WRITE_MANY: The AccessMode means the disk can be\nattached to multiple instances in RW mode.\n- READ_ONLY_MANY: The AccessMode means the disk can be\nattached to multiple instances in RO mode.\n\nThe AccessMode is only valid for Hyperdisk disk types.\nCheck the AccessMode enum for the list of possible values.\n\n`optional string access_mode = 41155486;`"}
    [:string {:gen/max 1}]]
   [:architecture
    {:optional true,
     :doc
       "The architecture of the disk. Valid values are\nARM64 or X86_64.\nCheck the Architecture enum for the list of possible values.\n\n`optional string architecture = 302803283;`"}
    [:string {:gen/max 1}]]
   [:asyncPrimaryDisk
    {:optional true,
     :doc
       "Disk asynchronously replicated into this disk.\n\n`optional .google.cloud.compute.v1.DiskAsyncReplication async_primary_disk = 180517533;`"}
    :gcp.compute.v1/DiskAsyncReplication]
   [:asyncSecondaryDisks
    {:optional true,
     :read-only true,
     :doc
       "Output only. [Output Only] A list of disks this disk is asynchronously replicated to.\n\n`map<string, .google.cloud.compute.v1.DiskAsyncReplicationList> async_secondary_disks = 322925608;`"}
    [:map-of [:or simple-keyword? [:string {:min 1}]]
     :gcp.compute.v1/DiskAsyncReplicationList]]
   [:creationTimestamp
    {:optional true,
     :read-only true,
     :doc
       "Output only. [Output Only] Creation timestamp inRFC3339\ntext format.\n\n`optional string creation_timestamp = 30525366;`"}
    [:string {:gen/max 1}]]
   [:description
    {:optional true,
     :doc
       "An optional description of this resource. Provide this property when you\ncreate the resource.\n\n`optional string description = 422937596;`"}
    [:string {:gen/max 1}]]
   [:diskEncryptionKey
    {:optional true,
     :doc
       "Encrypts the disk using a\ncustomer-supplied encryption key or a\ncustomer-managed encryption key.\n\nEncryption keys do not protect access to metadata of the disk.\n\nAfter you encrypt a disk with a customer-supplied key, you must provide the\nsame key if you use the disk later. For example, to create a disk snapshot,\nto create a disk image, to create a machine image, or to attach the disk to\na virtual machine.\n\nAfter you encrypt a disk with a customer-managed key, thediskEncryptionKey.kmsKeyName is set to a key *version*\nname once the disk is created. The disk is encrypted with this version of\nthe key. In the response, diskEncryptionKey.kmsKeyName appears\nin the following format:\n\n\"diskEncryptionKey.kmsKeyName\":\n\"projects/kms_project_id/locations/region/keyRings/\nkey_region/cryptoKeys/key\n/cryptoKeysVersions/version\n\nIf you do not provide an encryption key when creating the disk, then the\ndisk is encrypted using an automatically generated key and you don't need\nto provide a key to use the disk later.\n\n`optional .google.cloud.compute.v1.CustomerEncryptionKey disk_encryption_key = 271660677;`"}
    :gcp.compute.v1/CustomerEncryptionKey]
   [:enableConfidentialCompute
    {:optional true,
     :doc
       "Whether this disk is using confidential compute mode.\n\n`optional bool enable_confidential_compute = 102135228;`"}
    :boolean]
   [:guestOsFeatures
    {:optional true,
     :doc
       "A list of features to enable on the guest operating system. Applicable\nonly for bootable images. Read\nEnabling guest operating system features to see a list of available\noptions.\n\n`repeated .google.cloud.compute.v1.GuestOsFeature guest_os_features = 79294545;`"}
    [:sequential {:min 1, :gen/max 2} :gcp.compute.v1/GuestOsFeature]]
   [:id
    {:optional true,
     :read-only true,
     :doc
       "Output only. [Output Only] The unique identifier for the resource. This identifier is\ndefined by the server.\n\n`optional uint64 id = 3355;`"}
    :i64]
   [:kind
    {:optional true,
     :read-only true,
     :doc
       "Output only. [Output Only] Type of the resource. Always compute#disk for\ndisks.\n\n`optional string kind = 3292052;`"}
    [:string {:gen/max 1}]]
   [:labelFingerprint
    {:optional true,
     :doc
       "A fingerprint for the labels being applied to this disk, which is\nessentially a hash of the labels set used for optimistic locking. The\nfingerprint is initially generated by Compute Engine and changes after\nevery request to modify or update labels. You must always provide an\nup-to-date fingerprint hash in order to update or change labels,\notherwise the request will fail with error412 conditionNotMet.\n\nTo see the latest fingerprint, make a get() request to\nretrieve a disk.\n\n`optional string label_fingerprint = 178124825;`"}
    [:string {:gen/max 1}]]
   [:labels
    {:optional true,
     :doc
       "Labels to apply to this disk. These can be later modified by\nthe setLabels method.\n\n`map<string, string> labels = 500195327;`"}
    [:map-of [:or simple-keyword? [:string {:min 1}]]
     [:string {:min 1, :gen/max 1}]]]
   [:lastAttachTimestamp
    {:optional true,
     :read-only true,
     :doc
       "Output only. [Output Only] Last attach timestamp inRFC3339\ntext format.\n\n`optional string last_attach_timestamp = 42159653;`"}
    [:string {:gen/max 1}]]
   [:lastDetachTimestamp
    {:optional true,
     :read-only true,
     :doc
       "Output only. [Output Only] Last detach timestamp inRFC3339\ntext format.\n\n`optional string last_detach_timestamp = 56471027;`"}
    [:string {:gen/max 1}]]
   [:licenseCodes
    {:optional true,
     :doc
       "Integer license codes indicating which licenses are attached to this disk.\n\n`repeated int64 license_codes = 45482664;`"}
    [:sequential {:min 1, :gen/max 2} :i64]]
   [:licenses
    {:optional true,
     :doc
       "A list of publicly visible licenses. Reserved for Google's use.\n\n`repeated string licenses = 337642578;`"}
    :gcp.foreign.com.google.protobuf/ProtocolStringList]
   [:locationHint
    {:optional true,
     :doc
       "An opaque location hint used to place the disk close to other resources.\nThis field is for use by internal tools that use the public API.\n\n`optional string location_hint = 350519505;`"}
    [:string {:gen/max 1}]]
   [:name
    {:optional true,
     :doc
       "Name of the resource. Provided by the client when the resource is created.\nThe name must be 1-63 characters long, and comply withRFC1035.\nSpecifically, the name must be 1-63 characters long and match the regular\nexpression `[a-z]([-a-z0-9]*[a-z0-9])?`\nwhich means the first character must be a lowercase letter, and all\nfollowing characters must be a dash, lowercase letter, or digit, except\nthe last character, which cannot be a dash.\n\n`optional string name = 3373707;`"}
    [:string {:gen/max 1}]]
   [:options
    {:optional true,
     :doc "Internal use only.\n\n`optional string options = 361137822;`"}
    [:string {:gen/max 1}]]
   [:params
    {:optional true,
     :doc
       "Input only. [Input Only] Additional params passed with the request, but not persisted\nas part of resource payload.\n\n`optional .google.cloud.compute.v1.DiskParams params = 78313862;`"}
    :gcp.compute.v1/DiskParams]
   [:physicalBlockSizeBytes
    {:optional true,
     :doc
       "Physical block size of the persistent disk, in bytes.\nIf not present in a request, a default value is used.\nThe currently supported size is 4096, other sizes may be added in\nthe future.\nIf an unsupported value is requested, the error message will list\nthe supported values for the caller's project.\n\n`optional int64 physical_block_size_bytes = 420007943;`"}
    :i64]
   [:provisionedIops
    {:optional true,
     :doc
       "Indicates how many IOPS to provision for the disk. This sets the number\nof I/O operations per second that the disk can handle. Values must be\nbetween 10,000 and 120,000. For more details, see theExtreme persistent\ndisk documentation.\n\n`optional int64 provisioned_iops = 186769108;`"}
    :i64]
   [:provisionedThroughput
    {:optional true,
     :doc
       "Indicates how much throughput to provision for the disk. This sets the\nnumber of throughput mb per second that the disk can handle. Values must be\ngreater than or equal to 1.\n\n`optional int64 provisioned_throughput = 526524181;`"}
    :i64]
   [:region
    {:optional true,
     :read-only true,
     :doc
       "Output only. [Output Only] URL of the region where the disk resides. Only applicable for\nregional resources.\nYou must specify this field as part of the HTTP request URL. It is\nnot settable as a field in the request body.\n\n`optional string region = 138946292;`"}
    [:string {:gen/max 1}]]
   [:replicaZones
    {:optional true,
     :doc
       "URLs of the zones where the disk should be replicated to. Only applicable\nfor regional resources.\n\n`repeated string replica_zones = 48438272;`"}
    :gcp.foreign.com.google.protobuf/ProtocolStringList]
   [:resourcePolicies
    {:optional true,
     :doc
       "Resource policies applied to this disk for automatic snapshot creations.\n\n`repeated string resource_policies = 22220385;`"}
    :gcp.foreign.com.google.protobuf/ProtocolStringList]
   [:resourceStatus
    {:optional true,
     :read-only true,
     :doc
       "Output only. [Output Only] Status information for the disk resource.\n\n`optional .google.cloud.compute.v1.DiskResourceStatus resource_status = 249429315;`"}
    :gcp.compute.v1/DiskResourceStatus]
   [:satisfiesPzi
    {:optional true,
     :read-only true,
     :doc
       "Output only. Reserved for future use.\n\n`optional bool satisfies_pzi = 480964257;`"}
    :boolean]
   [:satisfiesPzs
    {:optional true,
     :read-only true,
     :doc
       "Output only. [Output Only] Reserved for future use.\n\n`optional bool satisfies_pzs = 480964267;`"}
    :boolean]
   [:selfLink
    {:optional true,
     :read-only true,
     :doc
       "Output only. [Output Only] Server-defined fully-qualified URL for this resource.\n\n`optional string self_link = 456214797;`"}
    [:string {:gen/max 1}]]
   [:sizeGb
    {:optional true,
     :doc
       "Size, in GB, of the persistent disk. You can specify\nthis field when creating a persistent disk using thesourceImage, sourceSnapshot, orsourceDisk parameter, or specify it alone to create an empty\npersistent disk.\n\nIf you specify this field along with a source, the value ofsizeGb must not be less than the size of the\nsource.\nAcceptable values are greater than 0.\n\n`optional int64 size_gb = 494929369;`"}
    :i64]
   [:sourceConsistencyGroupPolicy
    {:optional true,
     :read-only true,
     :doc
       "Output only. [Output Only] URL of the DiskConsistencyGroupPolicy for a secondary disk\nthat was created using a consistency group.\n\n`optional string source_consistency_group_policy = 19616093;`"}
    [:string {:gen/max 1}]]
   [:sourceConsistencyGroupPolicyId
    {:optional true,
     :read-only true,
     :doc
       "Output only. [Output Only] ID of the DiskConsistencyGroupPolicy for a secondary disk\nthat was created using a consistency group.\n\n`optional string source_consistency_group_policy_id = 267568957;`"}
    [:string {:gen/max 1}]]
   [:sourceDisk
    {:optional true,
     :doc
       "The source disk used to create this disk. You can provide this as a\npartial or full URL to the resource. For example, the following are valid\nvalues:\n\n-\nhttps://www.googleapis.com/compute/v1/projects/project/zones/zone/disks/disk\n\n-\nhttps://www.googleapis.com/compute/v1/projects/project/regions/region/disks/disk\n\n-\nprojects/project/zones/zone/disks/disk\n\n-\nprojects/project/regions/region/disks/disk\n\n-\nzones/zone/disks/disk\n\n-\nregions/region/disks/disk\n\n`optional string source_disk = 451753793;`"}
    [:string {:gen/max 1}]]
   [:sourceDiskId
    {:optional true,
     :read-only true,
     :doc
       "Output only. [Output Only] The unique ID of the disk used to create this disk. This\nvalue identifies the exact disk that was used to create this persistent\ndisk. For example, if you created the persistent disk from a disk that\nwas later deleted and recreated under the same name, the source disk ID\nwould identify the exact version of the disk that was used.\n\n`optional string source_disk_id = 454190809;`"}
    [:string {:gen/max 1}]]
   [:sourceImage
    {:optional true,
     :doc
       "The source image used to create this disk. If the source image is\ndeleted, this field will not be set.\n\nTo create a disk with one of the public operating system images, specify\nthe image by its family name. For example, specifyfamily/debian-9 to use the latest Debian 9 image:\n\nprojects/debian-cloud/global/images/family/debian-9\n\nAlternatively, use a specific version of a public operating system image:\n\nprojects/debian-cloud/global/images/debian-9-stretch-vYYYYMMDD\n\nTo create a disk with a custom image that you created, specify the\nimage name in the following format:\n\nglobal/images/my-custom-image\n\nYou can also specify a custom image by its image family, which returns\nthe latest version of the image in that family. Replace the image name\nwith family/family-name:\n\nglobal/images/family/my-image-family\n\n`optional string source_image = 50443319;`"}
    [:string {:gen/max 1}]]
   [:sourceImageEncryptionKey
    {:optional true,
     :doc
       "Thecustomer-supplied\nencryption key of the source image. Required if the source image is\nprotected by a customer-supplied encryption key.\n\n`optional .google.cloud.compute.v1.CustomerEncryptionKey source_image_encryption_key = 381503659;`"}
    :gcp.compute.v1/CustomerEncryptionKey]
   [:sourceImageId
    {:optional true,
     :read-only true,
     :doc
       "Output only. [Output Only] The ID value of the image used to create this disk. This\nvalue identifies the exact image that was used to create this persistent\ndisk. For example, if you created the persistent disk from an image that\nwas later deleted and recreated under the same name, the source image ID\nwould identify the exact version of the image that was used.\n\n`optional string source_image_id = 55328291;`"}
    [:string {:gen/max 1}]]
   [:sourceInstantSnapshot
    {:optional true,
     :doc
       "The source instant snapshot used to create this disk. You can provide\nthis as a partial or full URL to the resource. For example, the following\nare valid values:\n\n- https://www.googleapis.com/compute/v1/projects/project/zones/zone/instantSnapshots/instantSnapshot\n- projects/project/zones/zone/instantSnapshots/instantSnapshot\n- zones/zone/instantSnapshots/instantSnapshot\n\n`optional string source_instant_snapshot = 219202054;`"}
    [:string {:gen/max 1}]]
   [:sourceInstantSnapshotId
    {:optional true,
     :read-only true,
     :doc
       "Output only. [Output Only] The unique ID of the instant snapshot used to create this\ndisk. This value identifies the exact instant snapshot that was used to\ncreate this persistent disk. For example, if you created the persistent\ndisk from an instant snapshot that was later deleted and recreated under\nthe same name, the source instant snapshot ID would identify the exact\nversion of the instant snapshot that was used.\n\n`optional string source_instant_snapshot_id = 287582708;`"}
    [:string {:gen/max 1}]]
   [:sourceMachineImage
    {:optional true,
     :doc
       "The machine image to create the disk from. You can provide this as a\npartial or full URL to the resource. For example, the following are valid\nvalues:\n\n- https://www.googleapis.com/compute/v1/projects/project/global/machineImages/machineImage\n- projects/project/global/machineImages/machineImage\n- global/machineImages/machineImage\n\n`optional string source_machine_image = 21769791;`"}
    [:string {:gen/max 1}]]
   [:sourceMachineImageDiskDeviceName
    {:optional true,
     :doc
       "The device name of a disk within a given machine image. The\nsource_machine_image must be specified.\n\n`optional string source_machine_image_disk_device_name = 68623666;`"}
    [:string {:gen/max 1}]]
   [:sourceMachineImageEncryptionKey
    {:optional true,
     :doc
       "Thecustomer-supplied\nencryption key of the source machine image. Required if the source\nmachine image is protected by a customer-supplied encryption key.\n\n`optional .google.cloud.compute.v1.CustomerEncryptionKey source_machine_image_encryption_key = 192839075;`"}
    :gcp.compute.v1/CustomerEncryptionKey]
   [:sourceMachineImageId
    {:optional true,
     :read-only true,
     :doc
       "Output only. [Output Only] The unique ID of the machine image used to create this disk.\nThis value identifies the exact machine image that was used to create this\npersistent disk. For example, if you created the persistent disk from a\nmachine image that was later deleted and recreated under the same name, the\nsource machine image ID would identify the exact version of the machine\nimage that was used.\n\n`optional string source_machine_image_id = 3876635;`"}
    [:string {:gen/max 1}]]
   [:sourceSnapshot
    {:optional true,
     :doc
       "The source snapshot used to create this disk. You can provide this as a\npartial or full URL to the resource. For example, the following are valid\nvalues:\n\n- https://www.googleapis.com/compute/v1/projects/project/global/snapshots/snapshot\n- projects/project/global/snapshots/snapshot\n- global/snapshots/snapshot\n\n`optional string source_snapshot = 126061928;`"}
    [:string {:gen/max 1}]]
   [:sourceSnapshotEncryptionKey
    {:optional true,
     :doc
       "Thecustomer-supplied\nencryption key of the source snapshot. Required if the source snapshot\nis protected by a customer-supplied encryption key.\n\n`optional .google.cloud.compute.v1.CustomerEncryptionKey source_snapshot_encryption_key = 303679322;`"}
    :gcp.compute.v1/CustomerEncryptionKey]
   [:sourceSnapshotId
    {:optional true,
     :read-only true,
     :doc
       "Output only. [Output Only] The unique ID of the snapshot used to create this disk. This\nvalue identifies the exact snapshot that was used to create this persistent\ndisk. For example, if you created the persistent disk from a snapshot that\nwas later deleted and recreated under the same name, the source snapshot ID\nwould identify the exact version of the snapshot that was used.\n\n`optional string source_snapshot_id = 98962258;`"}
    [:string {:gen/max 1}]]
   [:sourceStorageObject
    {:optional true,
     :doc
       "The full Google Cloud Storage URI where the disk image is stored. This file\nmust be a gzip-compressed tarball whose name ends in .tar.gz or virtual\nmachine disk whose name ends in vmdk. Valid URIs may start with gs:// or\nhttps://storage.googleapis.com/. This flag is not optimized for creating\nmultiple disks from a source storage object. To create many disks from a\nsource storage object, use gcloud compute images\nimport instead.\n\n`optional string source_storage_object = 233052711;`"}
    [:string {:gen/max 1}]]
   [:status
    {:optional true,
     :read-only true,
     :doc
       "Output only. [Output Only] The status of disk creation.\n\n- CREATING: Disk is provisioning.\n- RESTORING: Source data is being copied into the\ndisk.\n- FAILED: Disk creation failed.\n- READY: Disk is ready for use.\n- DELETING: Disk is deleting.\nCheck the Status enum for the list of possible values.\n\n`optional string status = 181260274;`"}
    [:string {:gen/max 1}]]
   [:storagePool
    {:optional true,
     :doc
       "The storage pool in which the new disk is created. You can provide\nthis as a partial or full URL to the resource. For example, the following\nare valid values:\n\n- https://www.googleapis.com/compute/v1/projects/project/zones/zone/storagePools/storagePool\n- projects/project/zones/zone/storagePools/storagePool\n- zones/zone/storagePools/storagePool\n\n`optional string storage_pool = 360473440;`"}
    [:string {:gen/max 1}]]
   [:type
    {:optional true,
     :doc
       "URL of the disk type resource describing which disk type to use to create\nthe disk. Provide this when creating the disk. For example:projects/project/zones/zone/diskTypes/pd-ssd. See Persistent disk\ntypes.\n\n`optional string type = 3575610;`"}
    [:string {:gen/max 1}]]
   [:users
    {:optional true,
     :read-only true,
     :doc
       "Output only. [Output Only] Links to the users of the disk (attached instances)\nin form:projects/project/zones/zone/instances/instance\n\n`repeated string users = 111578632;`"}
    :gcp.foreign.com.google.protobuf/ProtocolStringList]
   [:zone
    {:optional true,
     :read-only true,
     :doc
       "Output only. [Output Only] URL of the zone where the disk resides.\nYou must specify this field as part of the HTTP request URL. It is\nnot settable as a field in the request body.\n\n`optional string zone = 3744684;`"}
    [:string {:gen/max 1}]]])

(global/include-registry! "gcp.compute.v1.Disk"
                          {:gcp.compute.v1/Disk schema,
                           :gcp.compute.v1/Disk.AccessMode AccessMode-schema,
                           :gcp.compute.v1/Disk.Architecture
                             Architecture-schema,
                           :gcp.compute.v1/Disk.Status Status-schema})