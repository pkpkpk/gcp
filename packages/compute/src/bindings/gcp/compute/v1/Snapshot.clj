;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.compute.v1.Snapshot
  {:doc
     "<pre>\nRepresents a Persistent Disk Snapshot resource.\n\nYou can use snapshots to back up data on a regular interval. For more\ninformation, read  Creating\npersistent disk snapshots.\n</pre>\n\nProtobuf type {@code google.cloud.compute.v1.Snapshot}"
   :file-git-sha "75944f3ef3597403f76da765f8eb1091b0401537"
   :fqcn "com.google.cloud.compute.v1.Snapshot"
   :gcp.dev/certification
     {:base-seed 1798810105149
      :manifest "0d7d1630-c692-5ac3-a86c-a90a31a782c7"
      :passed-stages
        {:smoke 1798810105149 :standard 1798810105150 :stress 1798810105151}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T13:28:25.187457792Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let long mapv seq
                   simple-keyword? some? when])
  (:require [gcp.compute.v1.CustomerEncryptionKey :as CustomerEncryptionKey]
            [gcp.compute.v1.GuestOsFeature :as GuestOsFeature]
            [gcp.compute.v1.SnapshotParams :as SnapshotParams]
            [gcp.foreign.com.google.protobuf :as protobuf]
            [gcp.global :as global])
  (:import [com.google.cloud.compute.v1 Snapshot Snapshot$Architecture
            Snapshot$Builder Snapshot$SnapshotType Snapshot$Status
            Snapshot$StorageBytesStatus]
           [com.google.protobuf ProtocolStringList]))

(declare from-edn
         to-edn
         Architecture-from-edn
         Architecture-to-edn
         SnapshotType-from-edn
         SnapshotType-to-edn
         Status-from-edn
         Status-to-edn
         StorageBytesStatus-from-edn
         StorageBytesStatus-to-edn)

(def Architecture-schema
  [:enum
   {:closed true,
    :doc
      "<pre>\nOutput only. [Output Only] The architecture of the snapshot. Valid values are\nARM64 or X86_64.\n</pre>\n\nProtobuf enum {@code google.cloud.compute.v1.Snapshot.Architecture}",
    :gcp/category :nested/enum,
    :gcp/key :gcp.compute.v1/Snapshot.Architecture} "UNDEFINED_ARCHITECTURE"
   "ARCHITECTURE_UNSPECIFIED" "ARM64" "X86_64"])

(def SnapshotType-schema
  [:enum
   {:closed true,
    :doc
      "<pre>\nIndicates the type of the snapshot. Valid values are ARCHIVE\nor STANDARD. The default is STANDARD.\n</pre>\n\nProtobuf enum {@code google.cloud.compute.v1.Snapshot.SnapshotType}",
    :gcp/category :nested/enum,
    :gcp/key :gcp.compute.v1/Snapshot.SnapshotType} "UNDEFINED_SNAPSHOT_TYPE"
   "ARCHIVE" "STANDARD"])

(def Status-schema
  [:enum
   {:closed true,
    :doc
      "<pre>\nOutput only. [Output Only] The status of the snapshot. This can beCREATING, DELETING, FAILED,READY, or UPLOADING.\n</pre>\n\nProtobuf enum {@code google.cloud.compute.v1.Snapshot.Status}",
    :gcp/category :nested/enum,
    :gcp/key :gcp.compute.v1/Snapshot.Status} "UNDEFINED_STATUS" "CREATING"
   "DELETING" "FAILED" "READY" "UPLOADING"])

(def StorageBytesStatus-schema
  [:enum
   {:closed true,
    :doc
      "<pre>\nOutput only. [Deprecated] Instead, check the storageBytes field. After\nsnapshot creation, the storageBytesStatus field is alwaysUP_TO_DATE.\n[Output Only] An indicator whether storageBytes is in a\nstable state or it is being adjusted as a result of shared storage\nreallocation. This status can either be unset, meaning the snapshot is\nbeing created, or UP_TO_DATE, meaning the size of the snapshot\nis up-to-date.\n</pre>\n\nProtobuf enum {@code google.cloud.compute.v1.Snapshot.StorageBytesStatus}",
    :gcp/category :nested/enum,
    :gcp/key :gcp.compute.v1/Snapshot.StorageBytesStatus}
   "UNDEFINED_STORAGE_BYTES_STATUS" "UPDATING" "UP_TO_DATE"])

(defn ^Snapshot from-edn
  [arg]
  (global/strict! :gcp.compute.v1/Snapshot arg :from-edn)
  (let [builder (Snapshot/newBuilder)]
    (when (some? (get arg :architecture))
      (.setArchitecture builder (get arg :architecture)))
    (when (some? (get arg :autoCreated))
      (.setAutoCreated builder (get arg :autoCreated)))
    (when (some? (get arg :chainName))
      (.setChainName builder (get arg :chainName)))
    (when (some? (get arg :creationSizeBytes))
      (.setCreationSizeBytes builder (long (get arg :creationSizeBytes))))
    (when (some? (get arg :creationTimestamp))
      (.setCreationTimestamp builder (get arg :creationTimestamp)))
    (when (some? (get arg :description))
      (.setDescription builder (get arg :description)))
    (when (some? (get arg :diskSizeGb))
      (.setDiskSizeGb builder (long (get arg :diskSizeGb))))
    (when (some? (get arg :downloadBytes))
      (.setDownloadBytes builder (long (get arg :downloadBytes))))
    (when (some? (get arg :enableConfidentialCompute))
      (.setEnableConfidentialCompute builder
                                     (get arg :enableConfidentialCompute)))
    (when (some? (get arg :guestFlush))
      (.setGuestFlush builder (get arg :guestFlush)))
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
    (when (seq (get arg :licenseCodes))
      (.addAllLicenseCodes builder (seq (get arg :licenseCodes))))
    (when (seq (get arg :licenses))
      (.addAllLicenses builder (seq (get arg :licenses))))
    (when (some? (get arg :locationHint))
      (.setLocationHint builder (get arg :locationHint)))
    (when (some? (get arg :name)) (.setName builder (get arg :name)))
    (when (some? (get arg :params))
      (.setParams builder (SnapshotParams/from-edn (get arg :params))))
    (when (some? (get arg :region)) (.setRegion builder (get arg :region)))
    (when (some? (get arg :satisfiesPzi))
      (.setSatisfiesPzi builder (get arg :satisfiesPzi)))
    (when (some? (get arg :satisfiesPzs))
      (.setSatisfiesPzs builder (get arg :satisfiesPzs)))
    (when (some? (get arg :selfLink))
      (.setSelfLink builder (get arg :selfLink)))
    (when (some? (get arg :snapshotEncryptionKey))
      (.setSnapshotEncryptionKey builder
                                 (CustomerEncryptionKey/from-edn
                                   (get arg :snapshotEncryptionKey))))
    (when (some? (get arg :snapshotGroupId))
      (.setSnapshotGroupId builder (get arg :snapshotGroupId)))
    (when (some? (get arg :snapshotGroupName))
      (.setSnapshotGroupName builder (get arg :snapshotGroupName)))
    (when (some? (get arg :snapshotType))
      (.setSnapshotType builder (get arg :snapshotType)))
    (when (some? (get arg :sourceDisk))
      (.setSourceDisk builder (get arg :sourceDisk)))
    (when (some? (get arg :sourceDiskEncryptionKey))
      (.setSourceDiskEncryptionKey builder
                                   (CustomerEncryptionKey/from-edn
                                     (get arg :sourceDiskEncryptionKey))))
    (when (some? (get arg :sourceDiskForRecoveryCheckpoint))
      (.setSourceDiskForRecoveryCheckpoint
        builder
        (get arg :sourceDiskForRecoveryCheckpoint)))
    (when (some? (get arg :sourceDiskId))
      (.setSourceDiskId builder (get arg :sourceDiskId)))
    (when (some? (get arg :sourceInstantSnapshot))
      (.setSourceInstantSnapshot builder (get arg :sourceInstantSnapshot)))
    (when (some? (get arg :sourceInstantSnapshotEncryptionKey))
      (.setSourceInstantSnapshotEncryptionKey
        builder
        (CustomerEncryptionKey/from-edn
          (get arg :sourceInstantSnapshotEncryptionKey))))
    (when (some? (get arg :sourceInstantSnapshotId))
      (.setSourceInstantSnapshotId builder (get arg :sourceInstantSnapshotId)))
    (when (some? (get arg :sourceSnapshotSchedulePolicy))
      (.setSourceSnapshotSchedulePolicy builder
                                        (get arg
                                             :sourceSnapshotSchedulePolicy)))
    (when (some? (get arg :sourceSnapshotSchedulePolicyId))
      (.setSourceSnapshotSchedulePolicyId
        builder
        (get arg :sourceSnapshotSchedulePolicyId)))
    (when (some? (get arg :status)) (.setStatus builder (get arg :status)))
    (when (some? (get arg :storageBytes))
      (.setStorageBytes builder (long (get arg :storageBytes))))
    (when (some? (get arg :storageBytesStatus))
      (.setStorageBytesStatus builder (get arg :storageBytesStatus)))
    (when (seq (get arg :storageLocations))
      (.addAllStorageLocations builder (seq (get arg :storageLocations))))
    (.build builder)))

(defn to-edn
  [^Snapshot arg]
  (when arg
    (let [res (cond-> {}
                (.hasArchitecture arg) (assoc :architecture
                                         (.getArchitecture arg))
                (.hasAutoCreated arg) (assoc :autoCreated (.getAutoCreated arg))
                (.hasChainName arg) (assoc :chainName (.getChainName arg))
                (.hasCreationSizeBytes arg) (assoc :creationSizeBytes
                                              (.getCreationSizeBytes arg))
                (.hasCreationTimestamp arg) (assoc :creationTimestamp
                                              (.getCreationTimestamp arg))
                (.hasDescription arg) (assoc :description (.getDescription arg))
                (.hasDiskSizeGb arg) (assoc :diskSizeGb (.getDiskSizeGb arg))
                (.hasDownloadBytes arg) (assoc :downloadBytes
                                          (.getDownloadBytes arg))
                (.hasEnableConfidentialCompute arg)
                  (assoc :enableConfidentialCompute
                    (.getEnableConfidentialCompute arg))
                (.hasGuestFlush arg) (assoc :guestFlush (.getGuestFlush arg))
                (seq (.getGuestOsFeaturesList arg))
                  (assoc :guestOsFeatures
                    (mapv GuestOsFeature/to-edn (.getGuestOsFeaturesList arg)))
                (.hasId arg) (assoc :id (.getId arg))
                (.hasKind arg) (assoc :kind (.getKind arg))
                (.hasLabelFingerprint arg) (assoc :labelFingerprint
                                             (.getLabelFingerprint arg))
                (seq (.getLabelsMap arg))
                  (assoc :labels (global/keywordize-keys (.getLabelsMap arg)))
                (seq (.getLicenseCodesList arg))
                  (assoc :licenseCodes (seq (.getLicenseCodesList arg)))
                (seq (.getLicensesList arg))
                  (assoc :licenses
                    (protobuf/ProtocolStringList-to-edn (.getLicensesList arg)))
                (.hasLocationHint arg) (assoc :locationHint
                                         (.getLocationHint arg))
                (.hasName arg) (assoc :name (.getName arg))
                (.hasParams arg) (assoc :params
                                   (SnapshotParams/to-edn (.getParams arg)))
                (.hasRegion arg) (assoc :region (.getRegion arg))
                (.hasSatisfiesPzi arg) (assoc :satisfiesPzi
                                         (.getSatisfiesPzi arg))
                (.hasSatisfiesPzs arg) (assoc :satisfiesPzs
                                         (.getSatisfiesPzs arg))
                (.hasSelfLink arg) (assoc :selfLink (.getSelfLink arg))
                (.hasSnapshotEncryptionKey arg) (assoc :snapshotEncryptionKey
                                                  (CustomerEncryptionKey/to-edn
                                                    (.getSnapshotEncryptionKey
                                                      arg)))
                (.hasSnapshotGroupId arg) (assoc :snapshotGroupId
                                            (.getSnapshotGroupId arg))
                (.hasSnapshotGroupName arg) (assoc :snapshotGroupName
                                              (.getSnapshotGroupName arg))
                (.hasSnapshotType arg) (assoc :snapshotType
                                         (.getSnapshotType arg))
                (.hasSourceDisk arg) (assoc :sourceDisk (.getSourceDisk arg))
                (.hasSourceDiskEncryptionKey arg)
                  (assoc :sourceDiskEncryptionKey
                    (CustomerEncryptionKey/to-edn (.getSourceDiskEncryptionKey
                                                    arg)))
                (.hasSourceDiskForRecoveryCheckpoint arg)
                  (assoc :sourceDiskForRecoveryCheckpoint
                    (.getSourceDiskForRecoveryCheckpoint arg))
                (.hasSourceDiskId arg) (assoc :sourceDiskId
                                         (.getSourceDiskId arg))
                (.hasSourceInstantSnapshot arg)
                  (assoc :sourceInstantSnapshot (.getSourceInstantSnapshot arg))
                (.hasSourceInstantSnapshotEncryptionKey arg)
                  (assoc :sourceInstantSnapshotEncryptionKey
                    (CustomerEncryptionKey/to-edn
                      (.getSourceInstantSnapshotEncryptionKey arg)))
                (.hasSourceInstantSnapshotId arg)
                  (assoc :sourceInstantSnapshotId
                    (.getSourceInstantSnapshotId arg))
                (.hasSourceSnapshotSchedulePolicy arg)
                  (assoc :sourceSnapshotSchedulePolicy
                    (.getSourceSnapshotSchedulePolicy arg))
                (.hasSourceSnapshotSchedulePolicyId arg)
                  (assoc :sourceSnapshotSchedulePolicyId
                    (.getSourceSnapshotSchedulePolicyId arg))
                (.hasStatus arg) (assoc :status (.getStatus arg))
                (.hasStorageBytes arg) (assoc :storageBytes
                                         (.getStorageBytes arg))
                (.hasStorageBytesStatus arg) (assoc :storageBytesStatus
                                               (.getStorageBytesStatus arg))
                (seq (.getStorageLocationsList arg))
                  (assoc :storageLocations
                    (protobuf/ProtocolStringList-to-edn
                      (.getStorageLocationsList arg))))]
      (global/strict! :gcp.compute.v1/Snapshot res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nRepresents a Persistent Disk Snapshot resource.\n\nYou can use snapshots to back up data on a regular interval. For more\ninformation, read  Creating\npersistent disk snapshots.\n</pre>\n\nProtobuf type {@code google.cloud.compute.v1.Snapshot}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.compute.v1/Snapshot}
   [:architecture
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. [Output Only] The architecture of the snapshot. Valid values are\nARM64 or X86_64.\nCheck the Architecture enum for the list of possible values.\n</pre>\n\n<code>optional string architecture = 302803283;</code>\n\n@return The architecture."}
    [:string {:gen/max 1}]]
   [:autoCreated
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. [Output Only] Set to true if snapshots are automatically created by\napplying resource policy on the target disk.\n</pre>\n\n<code>optional bool auto_created = 463922264;</code>\n\n@return The autoCreated."}
    :boolean]
   [:chainName
    {:optional true,
     :getter-doc
       "<pre>\nCreates the new snapshot in the snapshot chain labeled with the\nspecified name. The chain name must be 1-63 characters long and comply\nwith RFC1035. This is an uncommon option only for advanced service\nowners who needs to create separate snapshot chains, for example,\nfor chargeback tracking. When you describe your snapshot resource, this\nfield is visible only if it has a non-empty value.\n</pre>\n\n<code>optional string chain_name = 68644169;</code>\n\n@return The chainName.",
     :setter-doc
       "<pre>\nCreates the new snapshot in the snapshot chain labeled with the\nspecified name. The chain name must be 1-63 characters long and comply\nwith RFC1035. This is an uncommon option only for advanced service\nowners who needs to create separate snapshot chains, for example,\nfor chargeback tracking. When you describe your snapshot resource, this\nfield is visible only if it has a non-empty value.\n</pre>\n\n<code>optional string chain_name = 68644169;</code>\n\n@param value The chainName to set.\n@return This builder for chaining."}
    [:string {:gen/max 1}]]
   [:creationSizeBytes
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. [Output Only] Size in bytes of the snapshot at creation time.\n</pre>\n\n<code>optional int64 creation_size_bytes = 125400077;</code>\n\n@return The creationSizeBytes."}
    :i64]
   [:creationTimestamp
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. [Output Only] Creation timestamp inRFC3339\ntext format.\n</pre>\n\n<code>optional string creation_timestamp = 30525366;</code>\n\n@return The creationTimestamp."}
    [:string {:gen/max 1}]]
   [:description
    {:optional true,
     :getter-doc
       "<pre>\nAn optional description of this resource. Provide this property when you\ncreate the resource.\n</pre>\n\n<code>optional string description = 422937596;</code>\n\n@return The description.",
     :setter-doc
       "<pre>\nAn optional description of this resource. Provide this property when you\ncreate the resource.\n</pre>\n\n<code>optional string description = 422937596;</code>\n\n@param value The description to set.\n@return This builder for chaining."}
    [:string {:gen/max 1}]]
   [:diskSizeGb
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. [Output Only] Size of the source disk, specified in GB.\n</pre>\n\n<code>optional int64 disk_size_gb = 316263735;</code>\n\n@return The diskSizeGb."}
    :i64]
   [:downloadBytes
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. [Output Only] Number of bytes downloaded to restore a snapshot to a disk.\n</pre>\n\n<code>optional int64 download_bytes = 435054068;</code>\n\n@return The downloadBytes."}
    :i64]
   [:enableConfidentialCompute
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. Whether this snapshot is created from a confidential compute mode disk.\n[Output Only]: This field is not set by user, but from source disk.\n</pre>\n\n<code>optional bool enable_confidential_compute = 102135228;</code>\n\n@return The enableConfidentialCompute."}
    :boolean]
   [:guestFlush
    {:optional true,
     :getter-doc
       "<pre>\n[Input Only] Whether to attempt an application consistent snapshot by\ninforming the OS to prepare for the snapshot process.\n</pre>\n\n<code>optional bool guest_flush = 385550813;</code>\n\n@return The guestFlush.",
     :setter-doc
       "<pre>\n[Input Only] Whether to attempt an application consistent snapshot by\ninforming the OS to prepare for the snapshot process.\n</pre>\n\n<code>optional bool guest_flush = 385550813;</code>\n\n@param value The guestFlush to set.\n@return This builder for chaining."}
    :boolean]
   [:guestOsFeatures
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. [Output Only] A list of features to enable on the guest operating system.\nApplicable only for bootable images. Read\nEnabling guest operating system features to see a list of available\noptions.\n</pre>\n\n<code>repeated .google.cloud.compute.v1.GuestOsFeature guest_os_features = 79294545;</code>"}
    [:sequential {:min 1, :gen/max 2} :gcp.compute.v1/GuestOsFeature]]
   [:id
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. [Output Only] The unique identifier for the resource. This identifier is\ndefined by the server.\n</pre>\n\n<code>optional uint64 id = 3355;</code>\n\n@return The id."}
    :i64]
   [:kind
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. [Output Only] Type of the resource. Always compute#snapshot\nfor Snapshot resources.\n</pre>\n\n<code>optional string kind = 3292052;</code>\n\n@return The kind."}
    [:string {:gen/max 1}]]
   [:labelFingerprint
    {:optional true,
     :getter-doc
       "<pre>\nA fingerprint for the labels being applied to this snapshot, which is\nessentially a hash of the labels set used for optimistic locking. The\nfingerprint is initially generated by Compute Engine and changes after\nevery request to modify or update labels. You must always provide an\nup-to-date fingerprint hash in order to update or change labels,\notherwise the request will fail with error412 conditionNotMet.\n\nTo see the latest fingerprint, make a get() request to\nretrieve a snapshot.\n</pre>\n\n<code>optional string label_fingerprint = 178124825;</code>\n\n@return The labelFingerprint.",
     :setter-doc
       "<pre>\nA fingerprint for the labels being applied to this snapshot, which is\nessentially a hash of the labels set used for optimistic locking. The\nfingerprint is initially generated by Compute Engine and changes after\nevery request to modify or update labels. You must always provide an\nup-to-date fingerprint hash in order to update or change labels,\notherwise the request will fail with error412 conditionNotMet.\n\nTo see the latest fingerprint, make a get() request to\nretrieve a snapshot.\n</pre>\n\n<code>optional string label_fingerprint = 178124825;</code>\n\n@param value The labelFingerprint to set.\n@return This builder for chaining."}
    [:string {:gen/max 1}]]
   [:labels
    {:optional true,
     :getter-doc
       "<pre>\nLabels to apply to this snapshot. These can be later modified by\nthe setLabels method.\nLabel values may be empty.\n</pre>\n\n<code>map&lt;string, string&gt; labels = 500195327;</code>",
     :setter-doc
       "<pre>\nLabels to apply to this snapshot. These can be later modified by\nthe setLabels method.\nLabel values may be empty.\n</pre>\n\n<code>map&lt;string, string&gt; labels = 500195327;</code>"}
    [:map-of [:or simple-keyword? [:string {:min 1}]]
     [:string {:min 1, :gen/max 1}]]]
   [:licenseCodes
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. [Output Only] Integer license codes indicating which licenses are attached\nto this snapshot.\n</pre>\n\n<code>repeated int64 license_codes = 45482664;</code>\n\n@return A list containing the licenseCodes."}
    [:sequential {:min 1, :gen/max 2} :i64]]
   [:licenses
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. [Output Only] A list of public visible licenses that apply to this\nsnapshot. This can be because the original image had licenses attached\n(such as a Windows image).\n</pre>\n\n<code>repeated string licenses = 337642578;</code>\n\n@return A list containing the licenses."}
    :gcp.foreign.com.google.protobuf/ProtocolStringList]
   [:locationHint
    {:optional true,
     :getter-doc
       "<pre>\nAn opaque location hint used to place the snapshot close to other\nresources.\nThis field is for use by internal tools that use the public API.\n</pre>\n\n<code>optional string location_hint = 350519505;</code>\n\n@return The locationHint.",
     :setter-doc
       "<pre>\nAn opaque location hint used to place the snapshot close to other\nresources.\nThis field is for use by internal tools that use the public API.\n</pre>\n\n<code>optional string location_hint = 350519505;</code>\n\n@param value The locationHint to set.\n@return This builder for chaining."}
    [:string {:gen/max 1}]]
   [:name
    {:optional true,
     :getter-doc
       "<pre>\nName of the resource; provided by the client when the resource is created.\nThe name must be 1-63 characters long, and comply withRFC1035.\nSpecifically, the name must be 1-63 characters long and match the regular\nexpression `[a-z]([-a-z0-9]*[a-z0-9])?` which means the first\ncharacter must be a lowercase letter, and all following characters must be\na dash, lowercase letter, or digit, except the last character, which cannot\nbe a dash.\n</pre>\n\n<code>optional string name = 3373707;</code>\n\n@return The name.",
     :setter-doc
       "<pre>\nName of the resource; provided by the client when the resource is created.\nThe name must be 1-63 characters long, and comply withRFC1035.\nSpecifically, the name must be 1-63 characters long and match the regular\nexpression `[a-z]([-a-z0-9]*[a-z0-9])?` which means the first\ncharacter must be a lowercase letter, and all following characters must be\na dash, lowercase letter, or digit, except the last character, which cannot\nbe a dash.\n</pre>\n\n<code>optional string name = 3373707;</code>\n\n@param value The name to set.\n@return This builder for chaining."}
    [:string {:gen/max 1}]]
   [:params
    {:optional true,
     :getter-doc
       "<pre>\nInput only. [Input Only] Additional params passed with the request, but not persisted\nas part of resource payload.\n</pre>\n\n<code>optional .google.cloud.compute.v1.SnapshotParams params = 78313862;</code>\n\n@return The params.",
     :setter-doc
       "<pre>\nInput only. [Input Only] Additional params passed with the request, but not persisted\nas part of resource payload.\n</pre>\n\n<code>optional .google.cloud.compute.v1.SnapshotParams params = 78313862;</code>"}
    :gcp.compute.v1/SnapshotParams]
   [:region
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. [Output Only] URL of the region where the snapshot resides. Only applicable\nfor regional snapshots.\n</pre>\n\n<code>optional string region = 138946292;</code>\n\n@return The region."}
    [:string {:gen/max 1}]]
   [:satisfiesPzi
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. Reserved for future use.\n</pre>\n\n<code>optional bool satisfies_pzi = 480964257;</code>\n\n@return The satisfiesPzi."}
    :boolean]
   [:satisfiesPzs
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. [Output Only] Reserved for future use.\n</pre>\n\n<code>optional bool satisfies_pzs = 480964267;</code>\n\n@return The satisfiesPzs."}
    :boolean]
   [:selfLink
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. [Output Only] Server-defined URL for the resource.\n</pre>\n\n<code>optional string self_link = 456214797;</code>\n\n@return The selfLink."}
    [:string {:gen/max 1}]]
   [:snapshotEncryptionKey
    {:optional true,
     :getter-doc
       "<pre>\nEncrypts the snapshot using acustomer-supplied\nencryption key.\n\nAfter you encrypt a snapshot using a customer-supplied key, you must\nprovide the same key if you use the snapshot later. For example, you must\nprovide the encryption key when you create a disk from the encrypted\nsnapshot in a future request.\n\nCustomer-supplied encryption keys do not protect access to metadata\nof the snapshot.\n\nIf you do not provide an encryption key when creating the snapshot, then\nthe snapshot will be encrypted using an automatically generated key and you\ndo not need to provide a key to use the snapshot later.\n</pre>\n\n<code>\noptional .google.cloud.compute.v1.CustomerEncryptionKey snapshot_encryption_key = 43334526;\n</code>\n\n@return The snapshotEncryptionKey.",
     :setter-doc
       "<pre>\nEncrypts the snapshot using acustomer-supplied\nencryption key.\n\nAfter you encrypt a snapshot using a customer-supplied key, you must\nprovide the same key if you use the snapshot later. For example, you must\nprovide the encryption key when you create a disk from the encrypted\nsnapshot in a future request.\n\nCustomer-supplied encryption keys do not protect access to metadata\nof the snapshot.\n\nIf you do not provide an encryption key when creating the snapshot, then\nthe snapshot will be encrypted using an automatically generated key and you\ndo not need to provide a key to use the snapshot later.\n</pre>\n\n<code>\noptional .google.cloud.compute.v1.CustomerEncryptionKey snapshot_encryption_key = 43334526;\n</code>"}
    :gcp.compute.v1/CustomerEncryptionKey]
   [:snapshotGroupId
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. [Output Only] The unique ID of the snapshot group that this snapshot\nbelongs to. The usage of snapshot group feature is restricted.\n</pre>\n\n<code>optional string snapshot_group_id = 255004406;</code>\n\n@return The snapshotGroupId."}
    [:string {:gen/max 1}]]
   [:snapshotGroupName
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. [Output only] The snapshot group that this snapshot belongs to. The usage\nof snapshot group feature is restricted.\n</pre>\n\n<code>optional string snapshot_group_name = 246247846;</code>\n\n@return The snapshotGroupName."}
    [:string {:gen/max 1}]]
   [:snapshotType
    {:optional true,
     :getter-doc
       "<pre>\nIndicates the type of the snapshot. Valid values are ARCHIVE\nor STANDARD. The default is STANDARD.\nCheck the SnapshotType enum for the list of possible values.\n</pre>\n\n<code>optional string snapshot_type = 124349653;</code>\n\n@return The snapshotType.",
     :setter-doc
       "<pre>\nIndicates the type of the snapshot. Valid values are ARCHIVE\nor STANDARD. The default is STANDARD.\nCheck the SnapshotType enum for the list of possible values.\n</pre>\n\n<code>optional string snapshot_type = 124349653;</code>\n\n@param value The snapshotType to set.\n@return This builder for chaining."}
    [:string {:gen/max 1}]]
   [:sourceDisk
    {:optional true,
     :getter-doc
       "<pre>\nThe source disk used to create this snapshot.\n</pre>\n\n<code>optional string source_disk = 451753793;</code>\n\n@return The sourceDisk.",
     :setter-doc
       "<pre>\nThe source disk used to create this snapshot.\n</pre>\n\n<code>optional string source_disk = 451753793;</code>\n\n@param value The sourceDisk to set.\n@return This builder for chaining."}
    [:string {:gen/max 1}]]
   [:sourceDiskEncryptionKey
    {:optional true,
     :getter-doc
       "<pre>\nThe customer-supplied\nencryption key of the source disk. Required if the source disk is\nprotected by a customer-supplied encryption key.\n</pre>\n\n<code>\noptional .google.cloud.compute.v1.CustomerEncryptionKey source_disk_encryption_key = 531501153;\n</code>\n\n@return The sourceDiskEncryptionKey.",
     :setter-doc
       "<pre>\nThe customer-supplied\nencryption key of the source disk. Required if the source disk is\nprotected by a customer-supplied encryption key.\n</pre>\n\n<code>\noptional .google.cloud.compute.v1.CustomerEncryptionKey source_disk_encryption_key = 531501153;\n</code>"}
    :gcp.compute.v1/CustomerEncryptionKey]
   [:sourceDiskForRecoveryCheckpoint
    {:optional true,
     :getter-doc
       "<pre>\nThe source disk whose recovery checkpoint will be used to create this\nsnapshot.\n</pre>\n\n<code>optional string source_disk_for_recovery_checkpoint = 359837950;</code>\n\n@return The sourceDiskForRecoveryCheckpoint.",
     :setter-doc
       "<pre>\nThe source disk whose recovery checkpoint will be used to create this\nsnapshot.\n</pre>\n\n<code>optional string source_disk_for_recovery_checkpoint = 359837950;</code>\n\n@param value The sourceDiskForRecoveryCheckpoint to set.\n@return This builder for chaining."}
    [:string {:gen/max 1}]]
   [:sourceDiskId
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. [Output Only] The ID value of the disk used to create this snapshot. This\nvalue may be used to determine whether the snapshot was taken from the\ncurrent or a previous instance of a given disk name.\n</pre>\n\n<code>optional string source_disk_id = 454190809;</code>\n\n@return The sourceDiskId."}
    [:string {:gen/max 1}]]
   [:sourceInstantSnapshot
    {:optional true,
     :getter-doc
       "<pre>\nThe source instant snapshot used to create this snapshot. You can provide\nthis as a partial or full URL to the resource. For example, the following\nare valid values:\n\n\n- https://www.googleapis.com/compute/v1/projects/project/zones/zone/instantSnapshots/instantSnapshot\n- projects/project/zones/zone/instantSnapshots/instantSnapshot\n- zones/zone/instantSnapshots/instantSnapshot\n</pre>\n\n<code>optional string source_instant_snapshot = 219202054;</code>\n\n@return The sourceInstantSnapshot.",
     :setter-doc
       "<pre>\nThe source instant snapshot used to create this snapshot. You can provide\nthis as a partial or full URL to the resource. For example, the following\nare valid values:\n\n\n- https://www.googleapis.com/compute/v1/projects/project/zones/zone/instantSnapshots/instantSnapshot\n- projects/project/zones/zone/instantSnapshots/instantSnapshot\n- zones/zone/instantSnapshots/instantSnapshot\n</pre>\n\n<code>optional string source_instant_snapshot = 219202054;</code>\n\n@param value The sourceInstantSnapshot to set.\n@return This builder for chaining."}
    [:string {:gen/max 1}]]
   [:sourceInstantSnapshotEncryptionKey
    {:optional true,
     :getter-doc
       "<pre>\nCustomer provided encryption key when creating Snapshot from Instant\nSnapshot.\n</pre>\n\n<code>\noptional .google.cloud.compute.v1.CustomerEncryptionKey source_instant_snapshot_encryption_key = 436536060;\n</code>\n\n@return The sourceInstantSnapshotEncryptionKey.",
     :setter-doc
       "<pre>\nCustomer provided encryption key when creating Snapshot from Instant\nSnapshot.\n</pre>\n\n<code>\noptional .google.cloud.compute.v1.CustomerEncryptionKey source_instant_snapshot_encryption_key = 436536060;\n</code>"}
    :gcp.compute.v1/CustomerEncryptionKey]
   [:sourceInstantSnapshotId
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. [Output Only] The unique ID of the instant snapshot used to create this\nsnapshot. This value identifies the exact instant snapshot that was used to\ncreate this snapshot. For example, if you created the snapshot from an\ninstant snapshot that was later deleted and recreated under the same name,\nthe source instant snapshot ID would identify the exact instant snapshot\nthat was used.\n</pre>\n\n<code>optional string source_instant_snapshot_id = 287582708;</code>\n\n@return The sourceInstantSnapshotId."}
    [:string {:gen/max 1}]]
   [:sourceSnapshotSchedulePolicy
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. [Output Only] URL of the resource policy which created this\nscheduled snapshot.\n</pre>\n\n<code>optional string source_snapshot_schedule_policy = 235756291;</code>\n\n@return The sourceSnapshotSchedulePolicy."}
    [:string {:gen/max 1}]]
   [:sourceSnapshotSchedulePolicyId
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. [Output Only] ID of the resource policy which created this\nscheduled snapshot.\n</pre>\n\n<code>optional string source_snapshot_schedule_policy_id = 70489047;</code>\n\n@return The sourceSnapshotSchedulePolicyId."}
    [:string {:gen/max 1}]]
   [:status
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. [Output Only] The status of the snapshot. This can beCREATING, DELETING, FAILED,READY, or UPLOADING.\nCheck the Status enum for the list of possible values.\n</pre>\n\n<code>optional string status = 181260274;</code>\n\n@return The status."}
    [:string {:gen/max 1}]]
   [:storageBytes
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. [Output Only] A size of the storage used by the snapshot. As snapshots\nshare storage, this number is expected to change with snapshot\ncreation/deletion.\n</pre>\n\n<code>optional int64 storage_bytes = 424631719;</code>\n\n@return The storageBytes."}
    :i64]
   [:storageBytesStatus
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. [Deprecated] Instead, check the storageBytes field. After\nsnapshot creation, the storageBytesStatus field is alwaysUP_TO_DATE.\n[Output Only] An indicator whether storageBytes is in a\nstable state or it is being adjusted as a result of shared storage\nreallocation. This status can either be unset, meaning the snapshot is\nbeing created, or UP_TO_DATE, meaning the size of the snapshot\nis up-to-date.\nCheck the StorageBytesStatus enum for the list of possible values.\n</pre>\n\n<code>optional string storage_bytes_status = 490739082;</code>\n\n@return The storageBytesStatus."}
    [:string {:gen/max 1}]]
   [:storageLocations
    {:optional true,
     :getter-doc
       "<pre>\nCloud Storage bucket storage location of the snapshot (regional or\nmulti-regional).\n</pre>\n\n<code>repeated string storage_locations = 328005274;</code>\n\n@return A list containing the storageLocations.",
     :setter-doc
       "<pre>\nCloud Storage bucket storage location of the snapshot (regional or\nmulti-regional).\n</pre>\n\n<code>repeated string storage_locations = 328005274;</code>\n\n@param values The storageLocations to add.\n@return This builder for chaining."}
    :gcp.foreign.com.google.protobuf/ProtocolStringList]])

(global/include-registry!
  "gcp.compute.v1.Snapshot"
  {:gcp.compute.v1/Snapshot schema,
   :gcp.compute.v1/Snapshot.Architecture Architecture-schema,
   :gcp.compute.v1/Snapshot.SnapshotType SnapshotType-schema,
   :gcp.compute.v1/Snapshot.Status Status-schema,
   :gcp.compute.v1/Snapshot.StorageBytesStatus StorageBytesStatus-schema})