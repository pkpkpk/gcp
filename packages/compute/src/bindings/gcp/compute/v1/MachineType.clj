;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.compute.v1.MachineType
  {:doc
     "Represents a Machine Type resource.\n\nYou can use specific machine types for your VM instances based on performance\nand pricing requirements. For more information, readMachine Types.\n\nProtobuf type `google.cloud.compute.v1.MachineType`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.compute.v1.MachineType"
   :gcp.dev/certification
     {:base-seed 1798842826268
      :manifest "0d7d1630-c692-5ac3-a86c-a90a31a782c7"
      :passed-stages
        {:smoke 1798842826268 :standard 1798842826269 :stress 1798842826270}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:33:46.282897115Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get int let long mapv seq some?
                   when])
  (:require [gcp.compute.v1.Accelerators :as Accelerators]
            [gcp.compute.v1.BundledLocalSsds :as BundledLocalSsds]
            [gcp.compute.v1.DeprecationStatus :as DeprecationStatus]
            [gcp.global :as global])
  (:import [com.google.cloud.compute.v1 MachineType MachineType$Architecture
            MachineType$Builder]))

(declare from-edn to-edn Architecture-from-edn Architecture-to-edn)

(def Architecture-schema
  [:enum
   {:closed true,
    :doc
      "[Output Only] The architecture of the machine type.\n\nProtobuf enum `google.cloud.compute.v1.MachineType.Architecture`",
    :gcp/category :nested/enum,
    :gcp/key :gcp.compute.v1/MachineType.Architecture} "UNDEFINED_ARCHITECTURE"
   "ARCHITECTURE_UNSPECIFIED" "ARM64" "X86_64"])

(defn ^MachineType from-edn
  [arg]
  (global/strict! :gcp.compute.v1/MachineType arg :from-edn)
  (let [builder (MachineType/newBuilder)]
    (when (seq (get arg :accelerators))
      (.addAllAccelerators builder
                           (mapv Accelerators/from-edn
                             (get arg :accelerators))))
    (when (some? (get arg :architecture))
      (.setArchitecture builder (get arg :architecture)))
    (when (some? (get arg :bundledLocalSsds))
      (.setBundledLocalSsds builder
                            (BundledLocalSsds/from-edn
                              (get arg :bundledLocalSsds))))
    (when (some? (get arg :creationTimestamp))
      (.setCreationTimestamp builder (get arg :creationTimestamp)))
    (when (some? (get arg :deprecated))
      (.setDeprecated builder
                      (DeprecationStatus/from-edn (get arg :deprecated))))
    (when (some? (get arg :description))
      (.setDescription builder (get arg :description)))
    (when (some? (get arg :guestCpus))
      (.setGuestCpus builder (int (get arg :guestCpus))))
    (when (some? (get arg :id)) (.setId builder (long (get arg :id))))
    (when (some? (get arg :imageSpaceGb))
      (.setImageSpaceGb builder (int (get arg :imageSpaceGb))))
    (when (some? (get arg :isSharedCpu))
      (.setIsSharedCpu builder (get arg :isSharedCpu)))
    (when (some? (get arg :kind)) (.setKind builder (get arg :kind)))
    (when (some? (get arg :maximumPersistentDisks))
      (.setMaximumPersistentDisks builder
                                  (int (get arg :maximumPersistentDisks))))
    (when (some? (get arg :maximumPersistentDisksSizeGb))
      (.setMaximumPersistentDisksSizeGb
        builder
        (long (get arg :maximumPersistentDisksSizeGb))))
    (when (some? (get arg :memoryMb))
      (.setMemoryMb builder (int (get arg :memoryMb))))
    (when (some? (get arg :name)) (.setName builder (get arg :name)))
    (when (some? (get arg :selfLink))
      (.setSelfLink builder (get arg :selfLink)))
    (when (some? (get arg :zone)) (.setZone builder (get arg :zone)))
    (.build builder)))

(defn to-edn
  [^MachineType arg]
  (when arg
    (let [res (cond-> {}
                (seq (.getAcceleratorsList arg))
                  (assoc :accelerators
                    (mapv Accelerators/to-edn (.getAcceleratorsList arg)))
                (.hasArchitecture arg) (assoc :architecture
                                         (.getArchitecture arg))
                (.hasBundledLocalSsds arg) (assoc :bundledLocalSsds
                                             (BundledLocalSsds/to-edn
                                               (.getBundledLocalSsds arg)))
                (.hasCreationTimestamp arg) (assoc :creationTimestamp
                                              (.getCreationTimestamp arg))
                (.hasDeprecated arg) (assoc :deprecated
                                       (DeprecationStatus/to-edn (.getDeprecated
                                                                   arg)))
                (.hasDescription arg) (assoc :description (.getDescription arg))
                (.hasGuestCpus arg) (assoc :guestCpus (.getGuestCpus arg))
                (.hasId arg) (assoc :id (.getId arg))
                (.hasImageSpaceGb arg) (assoc :imageSpaceGb
                                         (.getImageSpaceGb arg))
                (.hasIsSharedCpu arg) (assoc :isSharedCpu (.getIsSharedCpu arg))
                (.hasKind arg) (assoc :kind (.getKind arg))
                (.hasMaximumPersistentDisks arg) (assoc :maximumPersistentDisks
                                                   (.getMaximumPersistentDisks
                                                     arg))
                (.hasMaximumPersistentDisksSizeGb arg)
                  (assoc :maximumPersistentDisksSizeGb
                    (.getMaximumPersistentDisksSizeGb arg))
                (.hasMemoryMb arg) (assoc :memoryMb (.getMemoryMb arg))
                (.hasName arg) (assoc :name (.getName arg))
                (.hasSelfLink arg) (assoc :selfLink (.getSelfLink arg))
                (.hasZone arg) (assoc :zone (.getZone arg)))]
      (global/strict! :gcp.compute.v1/MachineType res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Represents a Machine Type resource.\n\nYou can use specific machine types for your VM instances based on performance\nand pricing requirements. For more information, readMachine Types.\n\nProtobuf type `google.cloud.compute.v1.MachineType`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.compute.v1/MachineType}
   [:accelerators
    {:optional true,
     :doc
       "[Output Only] A list of accelerator configurations assigned to this\nmachine type.\n\n`repeated .google.cloud.compute.v1.Accelerators accelerators = 269577064;`"}
    [:sequential {:min 1, :gen/max 2} :gcp.compute.v1/Accelerators]]
   [:architecture
    {:optional true,
     :doc
       "[Output Only] The architecture of the machine type.\nCheck the Architecture enum for the list of possible values.\n\n`optional string architecture = 302803283;`"}
    [:string {:gen/max 1}]]
   [:bundledLocalSsds
    {:optional true,
     :doc
       "[Output Only] The configuration of bundled local SSD for the machine type.\n\n`optional .google.cloud.compute.v1.BundledLocalSsds bundled_local_ssds = 387462016;`"}
    :gcp.compute.v1/BundledLocalSsds]
   [:creationTimestamp
    {:optional true,
     :doc
       "[Output Only] Creation timestamp inRFC3339\ntext format.\n\n`optional string creation_timestamp = 30525366;`"}
    [:string {:gen/max 1}]]
   [:deprecated
    {:optional true,
     :doc
       "[Output Only] The deprecation status associated with this machine type.\nOnly applicable if the machine type is unavailable.\n\n`optional .google.cloud.compute.v1.DeprecationStatus deprecated = 515138995;`"}
    :gcp.compute.v1/DeprecationStatus]
   [:description
    {:optional true,
     :doc
       "[Output Only] An optional textual description of the resource.\n\n`optional string description = 422937596;`"}
    [:string {:gen/max 1}]]
   [:guestCpus
    {:optional true,
     :doc
       "[Output Only] The number of virtual CPUs that are available to the\ninstance.\n\n`optional int32 guest_cpus = 393356754;`"}
    :i32]
   [:id
    {:optional true,
     :doc
       "[Output Only] The unique identifier for the resource. This identifier is\ndefined by the server.\n\n`optional uint64 id = 3355;`"}
    :i64]
   [:imageSpaceGb
    {:optional true,
     :doc
       "[Deprecated] This property is deprecated and will never be populated with\nany relevant values.\n\n`optional int32 image_space_gb = 75331864;`"}
    :i32]
   [:isSharedCpu
    {:optional true,
     :doc
       "[Output Only] Whether this machine type has a shared CPU. SeeShared-core machine\ntypes for more information.\n\n`optional bool is_shared_cpu = 521399555;`"}
    :boolean]
   [:kind
    {:optional true,
     :read-only true,
     :doc
       "Output only. [Output Only] The type of the resource. Alwayscompute#machineType for machine types.\n\n`optional string kind = 3292052;`"}
    [:string {:gen/max 1}]]
   [:maximumPersistentDisks
    {:optional true,
     :doc
       "[Output Only] Maximum persistent disks allowed.\n\n`optional int32 maximum_persistent_disks = 496220941;`"}
    :i32]
   [:maximumPersistentDisksSizeGb
    {:optional true,
     :doc
       "[Output Only] Maximum total persistent disks size (GB) allowed.\n\n`optional int64 maximum_persistent_disks_size_gb = 154274471;`"}
    :i64]
   [:memoryMb
    {:optional true,
     :doc
       "[Output Only] The amount of physical memory available to the instance,\ndefined in MB.\n\n`optional int32 memory_mb = 116001171;`"}
    :i32]
   [:name
    {:optional true,
     :doc
       "[Output Only] Name of the resource.\n\n`optional string name = 3373707;`"}
    [:string {:gen/max 1}]]
   [:selfLink
    {:optional true,
     :doc
       "[Output Only] Server-defined URL for the resource.\n\n`optional string self_link = 456214797;`"}
    [:string {:gen/max 1}]]
   [:zone
    {:optional true,
     :doc
       "[Output Only] The name of the zone where the machine type resides,\nsuch as us-central1-a.\n\n`optional string zone = 3744684;`"}
    [:string {:gen/max 1}]]])

(global/include-registry! "gcp.compute.v1.MachineType"
                          {:gcp.compute.v1/MachineType schema,
                           :gcp.compute.v1/MachineType.Architecture
                             Architecture-schema})