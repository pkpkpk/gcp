;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.compute.v1.Image
  {:doc
     "Represents an Image resource.\n\nYou can use images to create boot disks for your VM instances.\nFor more information, read Images.\n\nProtobuf type `google.cloud.compute.v1.Image`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.compute.v1.Image"
   :gcp.dev/certification
     {:base-seed 1798842822750
      :manifest "0d7d1630-c692-5ac3-a86c-a90a31a782c7"
      :passed-stages
        {:smoke 1798842822750 :standard 1798842822751 :stress 1798842822752}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:33:42.806458722Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let long mapv seq
                   simple-keyword? some? when])
  (:require [gcp.compute.v1.CustomerEncryptionKey :as CustomerEncryptionKey]
            [gcp.compute.v1.DeprecationStatus :as DeprecationStatus]
            [gcp.compute.v1.GuestOsFeature :as GuestOsFeature]
            [gcp.compute.v1.ImageParams :as ImageParams]
            [gcp.compute.v1.InitialStateConfig :as InitialStateConfig]
            [gcp.compute.v1.RawDisk :as RawDisk]
            [gcp.foreign.com.google.protobuf :as protobuf]
            [gcp.global :as global])
  (:import [com.google.cloud.compute.v1 Image Image$Architecture Image$Builder
            Image$SourceType Image$Status]
           [com.google.protobuf ProtocolStringList]))

(declare from-edn
         to-edn
         Architecture-from-edn
         Architecture-to-edn
         SourceType-from-edn
         SourceType-to-edn
         Status-from-edn
         Status-to-edn)

(def Architecture-schema
  [:enum
   {:closed true,
    :doc
      "The architecture of the image. Valid values are\nARM64 or X86_64.\n\nProtobuf enum `google.cloud.compute.v1.Image.Architecture`",
    :gcp/category :nested/enum,
    :gcp/key :gcp.compute.v1/Image.Architecture} "UNDEFINED_ARCHITECTURE"
   "ARCHITECTURE_UNSPECIFIED" "ARM64" "X86_64"])

(def SourceType-schema
  [:enum
   {:closed true,
    :doc
      "The type of the image used to create this disk. The\ndefault and only valid value is RAW.\n\nProtobuf enum `google.cloud.compute.v1.Image.SourceType`",
    :gcp/category :nested/enum,
    :gcp/key :gcp.compute.v1/Image.SourceType} "UNDEFINED_SOURCE_TYPE" "RAW"])

(def Status-schema
  [:enum
   {:closed true,
    :doc
      "Output only. [Output Only] The status of the image. An image can be used to create other\nresources, such as instances, only after the image has been successfully\ncreated and the status is set to READY. Possible\nvalues are FAILED, PENDING, orREADY.\n\nProtobuf enum `google.cloud.compute.v1.Image.Status`",
    :gcp/category :nested/enum,
    :gcp/key :gcp.compute.v1/Image.Status} "UNDEFINED_STATUS" "DELETING"
   "FAILED" "PENDING" "READY"])

(defn ^Image from-edn
  [arg]
  (global/strict! :gcp.compute.v1/Image arg :from-edn)
  (let [builder (Image/newBuilder)]
    (when (some? (get arg :architecture))
      (.setArchitecture builder (get arg :architecture)))
    (when (some? (get arg :archiveSizeBytes))
      (.setArchiveSizeBytes builder (long (get arg :archiveSizeBytes))))
    (when (some? (get arg :creationTimestamp))
      (.setCreationTimestamp builder (get arg :creationTimestamp)))
    (when (some? (get arg :deprecated))
      (.setDeprecated builder
                      (DeprecationStatus/from-edn (get arg :deprecated))))
    (when (some? (get arg :description))
      (.setDescription builder (get arg :description)))
    (when (some? (get arg :diskSizeGb))
      (.setDiskSizeGb builder (long (get arg :diskSizeGb))))
    (when (some? (get arg :enableConfidentialCompute))
      (.setEnableConfidentialCompute builder
                                     (get arg :enableConfidentialCompute)))
    (when (some? (get arg :family)) (.setFamily builder (get arg :family)))
    (when (seq (get arg :guestOsFeatures))
      (.addAllGuestOsFeatures builder
                              (mapv GuestOsFeature/from-edn
                                (get arg :guestOsFeatures))))
    (when (some? (get arg :id)) (.setId builder (long (get arg :id))))
    (when (some? (get arg :imageEncryptionKey))
      (.setImageEncryptionKey builder
                              (CustomerEncryptionKey/from-edn
                                (get arg :imageEncryptionKey))))
    (when (some? (get arg :kind)) (.setKind builder (get arg :kind)))
    (when (some? (get arg :labelFingerprint))
      (.setLabelFingerprint builder (get arg :labelFingerprint)))
    (when (seq (get arg :labels))
      (.putAllLabels builder (global/stringify-keys (get arg :labels))))
    (when (seq (get arg :licenseCodes))
      (.addAllLicenseCodes builder (seq (get arg :licenseCodes))))
    (when (seq (get arg :licenses))
      (.addAllLicenses builder (seq (get arg :licenses))))
    (when (some? (get arg :name)) (.setName builder (get arg :name)))
    (when (some? (get arg :params))
      (.setParams builder (ImageParams/from-edn (get arg :params))))
    (when (some? (get arg :rawDisk))
      (.setRawDisk builder (RawDisk/from-edn (get arg :rawDisk))))
    (when (some? (get arg :satisfiesPzi))
      (.setSatisfiesPzi builder (get arg :satisfiesPzi)))
    (when (some? (get arg :satisfiesPzs))
      (.setSatisfiesPzs builder (get arg :satisfiesPzs)))
    (when (some? (get arg :selfLink))
      (.setSelfLink builder (get arg :selfLink)))
    (when (some? (get arg :shieldedInstanceInitialState))
      (.setShieldedInstanceInitialState
        builder
        (InitialStateConfig/from-edn (get arg :shieldedInstanceInitialState))))
    (when (some? (get arg :sourceDisk))
      (.setSourceDisk builder (get arg :sourceDisk)))
    (when (some? (get arg :sourceDiskEncryptionKey))
      (.setSourceDiskEncryptionKey builder
                                   (CustomerEncryptionKey/from-edn
                                     (get arg :sourceDiskEncryptionKey))))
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
    (when (some? (get arg :sourceSnapshot))
      (.setSourceSnapshot builder (get arg :sourceSnapshot)))
    (when (some? (get arg :sourceSnapshotEncryptionKey))
      (.setSourceSnapshotEncryptionKey builder
                                       (CustomerEncryptionKey/from-edn
                                         (get arg
                                              :sourceSnapshotEncryptionKey))))
    (when (some? (get arg :sourceSnapshotId))
      (.setSourceSnapshotId builder (get arg :sourceSnapshotId)))
    (when (some? (get arg :sourceType))
      (.setSourceType builder (get arg :sourceType)))
    (when (some? (get arg :status)) (.setStatus builder (get arg :status)))
    (when (seq (get arg :storageLocations))
      (.addAllStorageLocations builder (seq (get arg :storageLocations))))
    (.build builder)))

(defn to-edn
  [^Image arg]
  (when arg
    (let [res (cond-> {}
                (.hasArchitecture arg) (assoc :architecture
                                         (.getArchitecture arg))
                (.hasArchiveSizeBytes arg) (assoc :archiveSizeBytes
                                             (.getArchiveSizeBytes arg))
                (.hasCreationTimestamp arg) (assoc :creationTimestamp
                                              (.getCreationTimestamp arg))
                (.hasDeprecated arg) (assoc :deprecated
                                       (DeprecationStatus/to-edn (.getDeprecated
                                                                   arg)))
                (.hasDescription arg) (assoc :description (.getDescription arg))
                (.hasDiskSizeGb arg) (assoc :diskSizeGb (.getDiskSizeGb arg))
                (.hasEnableConfidentialCompute arg)
                  (assoc :enableConfidentialCompute
                    (.getEnableConfidentialCompute arg))
                (.hasFamily arg) (assoc :family (.getFamily arg))
                (seq (.getGuestOsFeaturesList arg))
                  (assoc :guestOsFeatures
                    (mapv GuestOsFeature/to-edn (.getGuestOsFeaturesList arg)))
                (.hasId arg) (assoc :id (.getId arg))
                (.hasImageEncryptionKey arg) (assoc :imageEncryptionKey
                                               (CustomerEncryptionKey/to-edn
                                                 (.getImageEncryptionKey arg)))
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
                (.hasName arg) (assoc :name (.getName arg))
                (.hasParams arg) (assoc :params
                                   (ImageParams/to-edn (.getParams arg)))
                (.hasRawDisk arg) (assoc :rawDisk
                                    (RawDisk/to-edn (.getRawDisk arg)))
                (.hasSatisfiesPzi arg) (assoc :satisfiesPzi
                                         (.getSatisfiesPzi arg))
                (.hasSatisfiesPzs arg) (assoc :satisfiesPzs
                                         (.getSatisfiesPzs arg))
                (.hasSelfLink arg) (assoc :selfLink (.getSelfLink arg))
                (.hasShieldedInstanceInitialState arg)
                  (assoc :shieldedInstanceInitialState
                    (InitialStateConfig/to-edn (.getShieldedInstanceInitialState
                                                 arg)))
                (.hasSourceDisk arg) (assoc :sourceDisk (.getSourceDisk arg))
                (.hasSourceDiskEncryptionKey arg)
                  (assoc :sourceDiskEncryptionKey
                    (CustomerEncryptionKey/to-edn (.getSourceDiskEncryptionKey
                                                    arg)))
                (.hasSourceDiskId arg) (assoc :sourceDiskId
                                         (.getSourceDiskId arg))
                (.hasSourceImage arg) (assoc :sourceImage (.getSourceImage arg))
                (.hasSourceImageEncryptionKey arg)
                  (assoc :sourceImageEncryptionKey
                    (CustomerEncryptionKey/to-edn (.getSourceImageEncryptionKey
                                                    arg)))
                (.hasSourceImageId arg) (assoc :sourceImageId
                                          (.getSourceImageId arg))
                (.hasSourceSnapshot arg) (assoc :sourceSnapshot
                                           (.getSourceSnapshot arg))
                (.hasSourceSnapshotEncryptionKey arg)
                  (assoc :sourceSnapshotEncryptionKey
                    (CustomerEncryptionKey/to-edn
                      (.getSourceSnapshotEncryptionKey arg)))
                (.hasSourceSnapshotId arg) (assoc :sourceSnapshotId
                                             (.getSourceSnapshotId arg))
                (.hasSourceType arg) (assoc :sourceType (.getSourceType arg))
                (.hasStatus arg) (assoc :status (.getStatus arg))
                (seq (.getStorageLocationsList arg))
                  (assoc :storageLocations
                    (protobuf/ProtocolStringList-to-edn
                      (.getStorageLocationsList arg))))]
      (global/strict! :gcp.compute.v1/Image res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Represents an Image resource.\n\nYou can use images to create boot disks for your VM instances.\nFor more information, read Images.\n\nProtobuf type `google.cloud.compute.v1.Image`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.compute.v1/Image}
   [:architecture
    {:optional true,
     :doc
       "The architecture of the image. Valid values are\nARM64 or X86_64.\nCheck the Architecture enum for the list of possible values.\n\n`optional string architecture = 302803283;`"}
    [:string {:gen/max 1}]]
   [:archiveSizeBytes
    {:optional true,
     :doc
       "Size of the image tar.gz archive stored in Google Cloud\nStorage (in bytes).\n\n`optional int64 archive_size_bytes = 381093450;`"}
    :i64]
   [:creationTimestamp
    {:optional true,
     :read-only true,
     :doc
       "Output only. [Output Only] Creation timestamp inRFC3339\ntext format.\n\n`optional string creation_timestamp = 30525366;`"}
    [:string {:gen/max 1}]]
   [:deprecated
    {:optional true,
     :read-only true,
     :doc
       "Output only. The deprecation status associated with this image.\n\n`optional .google.cloud.compute.v1.DeprecationStatus deprecated = 515138995;`"}
    :gcp.compute.v1/DeprecationStatus]
   [:description
    {:optional true,
     :doc
       "An optional description of this resource. Provide this property when you\ncreate the resource.\n\n`optional string description = 422937596;`"}
    [:string {:gen/max 1}]]
   [:diskSizeGb
    {:optional true,
     :doc
       "Size of the image when restored onto a persistent disk (in GB).\n\n`optional int64 disk_size_gb = 316263735;`"}
    :i64]
   [:enableConfidentialCompute
    {:optional true,
     :read-only true,
     :doc
       "Output only. Whether this image is created from a confidential compute mode disk.\n[Output Only]: This field is not set by user, but from source disk.\n\n`optional bool enable_confidential_compute = 102135228;`"}
    :boolean]
   [:family
    {:optional true,
     :doc
       "The name of the image family to which this image belongs. The image\nfamily name can be from a publicly managed image family provided by\nCompute Engine, or from a custom image family you create. For example,centos-stream-9 is a publicly available image family.\nFor more information, see Image\nfamily best practices.\n\nWhen creating disks, you can specify an image family instead of a specific\nimage name. The image family always returns its latest image that is not\ndeprecated. The name of the image family must comply with RFC1035.\n\n`optional string family = 328751972;`"}
    [:string {:gen/max 1}]]
   [:guestOsFeatures
    {:optional true,
     :doc
       "A list of features to enable on the guest operating system. Applicable\nonly for bootable images. To see a list of available options, see theguestOSfeatures[].type parameter.\n\n`repeated .google.cloud.compute.v1.GuestOsFeature guest_os_features = 79294545;`"}
    [:sequential {:min 1, :gen/max 2} :gcp.compute.v1/GuestOsFeature]]
   [:id
    {:optional true,
     :read-only true,
     :doc
       "Output only. [Output Only] The unique identifier for the resource. This identifier is\ndefined by the server.\n\n`optional uint64 id = 3355;`"}
    :i64]
   [:imageEncryptionKey
    {:optional true,
     :doc
       "Encrypts the image using acustomer-supplied\nencryption key.\n\nAfter you encrypt an image with a customer-supplied key, you must provide\nthe same key if you use the image later (e.g. to create a disk from\nthe image).\n\nCustomer-supplied encryption keys do not protect access to metadata\nof the disk.\n\nIf you do not provide an encryption key when creating the image, then the\ndisk will be encrypted using an automatically generated key and you do not\nneed to provide a key to use the image later.\n\n`optional .google.cloud.compute.v1.CustomerEncryptionKey image_encryption_key = 379512583;`"}
    :gcp.compute.v1/CustomerEncryptionKey]
   [:kind
    {:optional true,
     :read-only true,
     :doc
       "Output only. [Output Only] Type of the resource. Always compute#image for\nimages.\n\n`optional string kind = 3292052;`"}
    [:string {:gen/max 1}]]
   [:labelFingerprint
    {:optional true,
     :doc
       "A fingerprint for the labels being applied to this image, which is\nessentially a hash of the labels used for optimistic locking. The\nfingerprint is initially generated by Compute Engine and changes after\nevery request to modify or update labels. You must always provide an\nup-to-date fingerprint hash in order to update or change labels,\notherwise the request will fail with error412 conditionNotMet.\n\nTo see the latest fingerprint, make a get() request to\nretrieve an image.\n\n`optional string label_fingerprint = 178124825;`"}
    [:string {:gen/max 1}]]
   [:labels
    {:optional true,
     :doc
       "Labels to apply to this image. These can be later modified by\nthe setLabels method.\n\n`map<string, string> labels = 500195327;`"}
    [:map-of [:or simple-keyword? [:string {:min 1}]]
     [:string {:min 1, :gen/max 1}]]]
   [:licenseCodes
    {:optional true,
     :doc
       "Integer license codes indicating which licenses are attached to this image.\n\n`repeated int64 license_codes = 45482664;`"}
    [:sequential {:min 1, :gen/max 2} :i64]]
   [:licenses
    {:optional true,
     :doc
       "Any applicable license URI.\n\n`repeated string licenses = 337642578;`"}
    :gcp.foreign.com.google.protobuf/ProtocolStringList]
   [:name
    {:optional true,
     :doc
       "Name of the resource; provided by the client when the resource is created.\nThe name must be 1-63 characters long, and comply withRFC1035.\nSpecifically, the name must be 1-63 characters long and match the regular\nexpression `[a-z]([-a-z0-9]*[a-z0-9])?` which means the first\ncharacter must be a lowercase letter, and all following characters must be\na dash, lowercase letter, or digit, except the last character, which cannot\nbe a dash.\n\n`optional string name = 3373707;`"}
    [:string {:gen/max 1}]]
   [:params
    {:optional true,
     :doc
       "Input only. [Input Only] Additional params passed with the request, but not persisted\nas part of resource payload.\n\n`optional .google.cloud.compute.v1.ImageParams params = 78313862;`"}
    :gcp.compute.v1/ImageParams]
   [:rawDisk
    {:optional true,
     :doc
       "The parameters of the raw disk image.\n\n`optional .google.cloud.compute.v1.RawDisk raw_disk = 503113556;`"}
    :gcp.compute.v1/RawDisk]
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
       "Output only. [Output Only] Server-defined URL for the resource.\n\n`optional string self_link = 456214797;`"}
    [:string {:gen/max 1}]]
   [:shieldedInstanceInitialState
    {:optional true,
     :doc
       "Set the secure boot keys of shielded instance.\n\n`optional .google.cloud.compute.v1.InitialStateConfig shielded_instance_initial_state = 192356867;`"}
    :gcp.compute.v1/InitialStateConfig]
   [:sourceDisk
    {:optional true,
     :doc
       "URL of the source disk used to create this image.\nFor example, the following are valid values:\n\n- https://www.googleapis.com/compute/v1/projects/project/zones/zone/disks/disk\n- projects/project/zones/zone/disks/disk\n- zones/zone/disks/disk\n\nIn order to create an image, you must provide the full or partial URL of\none of the following:\n\n- The rawDisk.source URL\n- The sourceDisk URL\n- The sourceImage URL\n- The sourceSnapshot URL\n\n`optional string source_disk = 451753793;`"}
    [:string {:gen/max 1}]]
   [:sourceDiskEncryptionKey
    {:optional true,
     :doc
       "Thecustomer-supplied\nencryption key of the source disk. Required if the source disk is\nprotected by a customer-supplied encryption key.\n\n`optional .google.cloud.compute.v1.CustomerEncryptionKey source_disk_encryption_key = 531501153;`"}
    :gcp.compute.v1/CustomerEncryptionKey]
   [:sourceDiskId
    {:optional true,
     :read-only true,
     :doc
       "Output only. [Output Only]\nThe ID value of the disk used to create this image. This value may be used\nto determine whether the image was taken from the current or a previous\ninstance of a given disk name.\n\n`optional string source_disk_id = 454190809;`"}
    [:string {:gen/max 1}]]
   [:sourceImage
    {:optional true,
     :doc
       "URL of the source image used to create this image.\nThe following are valid formats for the URL:\n\n- https://www.googleapis.com/compute/v1/projects/project_id/global/\nimages/image_name\n- projects/project_id/global/images/image_name\n\nIn order to create an image, you must provide the full or partial URL of\none of the following:\n\n- The rawDisk.source URL\n- The sourceDisk URL\n- The sourceImage URL\n- The sourceSnapshot URL\n\n`optional string source_image = 50443319;`"}
    [:string {:gen/max 1}]]
   [:sourceImageEncryptionKey
    {:optional true,
     :doc
       "The customer-supplied encryption key of the source image. Required if the\nsource image is protected by a customer-supplied encryption key.\n\n`optional .google.cloud.compute.v1.CustomerEncryptionKey source_image_encryption_key = 381503659;`"}
    :gcp.compute.v1/CustomerEncryptionKey]
   [:sourceImageId
    {:optional true,
     :read-only true,
     :doc
       "Output only. [Output Only]\nThe ID value of the image used to create this image. This value may be used\nto determine whether the image was taken from the current or a previous\ninstance of a given image name.\n\n`optional string source_image_id = 55328291;`"}
    [:string {:gen/max 1}]]
   [:sourceSnapshot
    {:optional true,
     :doc
       "URL of the source snapshot used to create this image.\nThe following are valid formats for the URL:\n\n- https://www.googleapis.com/compute/v1/projects/project_id/global/\nsnapshots/snapshot_name\n- projects/project_id/global/snapshots/snapshot_name\n\nIn order to create an image, you must provide the full or partial URL of\none of the following:\n\n- The rawDisk.source URL\n- The sourceDisk URL\n- The sourceImage URL\n- The sourceSnapshot URL\n\n`optional string source_snapshot = 126061928;`"}
    [:string {:gen/max 1}]]
   [:sourceSnapshotEncryptionKey
    {:optional true,
     :doc
       "The customer-supplied encryption key of the source snapshot. Required if\nthe source snapshot is protected by a customer-supplied encryption key.\n\n`optional .google.cloud.compute.v1.CustomerEncryptionKey source_snapshot_encryption_key = 303679322;`"}
    :gcp.compute.v1/CustomerEncryptionKey]
   [:sourceSnapshotId
    {:optional true,
     :read-only true,
     :doc
       "Output only. [Output Only]\nThe ID value of the snapshot used to create this image. This value may be\nused to determine whether the snapshot was taken from the current or a\nprevious instance of a given snapshot name.\n\n`optional string source_snapshot_id = 98962258;`"}
    [:string {:gen/max 1}]]
   [:sourceType
    {:optional true,
     :doc
       "The type of the image used to create this disk. The\ndefault and only valid value is RAW.\nCheck the SourceType enum for the list of possible values.\n\n`optional string source_type = 452245726;`"}
    [:string {:gen/max 1}]]
   [:status
    {:optional true,
     :read-only true,
     :doc
       "Output only. [Output Only] The status of the image. An image can be used to create other\nresources, such as instances, only after the image has been successfully\ncreated and the status is set to READY. Possible\nvalues are FAILED, PENDING, orREADY.\nCheck the Status enum for the list of possible values.\n\n`optional string status = 181260274;`"}
    [:string {:gen/max 1}]]
   [:storageLocations
    {:optional true,
     :doc
       "Cloud Storage bucket storage location of the image (regional or\nmulti-regional).\n\n`repeated string storage_locations = 328005274;`"}
    :gcp.foreign.com.google.protobuf/ProtocolStringList]])

(global/include-registry! "gcp.compute.v1.Image"
                          {:gcp.compute.v1/Image schema,
                           :gcp.compute.v1/Image.Architecture
                             Architecture-schema,
                           :gcp.compute.v1/Image.SourceType SourceType-schema,
                           :gcp.compute.v1/Image.Status Status-schema})