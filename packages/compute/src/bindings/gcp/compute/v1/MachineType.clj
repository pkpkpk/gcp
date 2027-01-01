;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.compute.v1.MachineType
  {:doc
     "<pre>\nRepresents a Machine Type resource.\n\nYou can use specific machine types for your VM instances based on performance\nand pricing requirements. For more information, readMachine Types.\n</pre>\n\nProtobuf type {@code google.cloud.compute.v1.MachineType}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.compute.v1.MachineType"
   :gcp.dev/certification
     {:base-seed 1798810099865
      :manifest "0d7d1630-c692-5ac3-a86c-a90a31a782c7"
      :passed-stages
        {:smoke 1798810099865 :standard 1798810099866 :stress 1798810099867}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T13:28:19.881829771Z"}}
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
      "<pre>\n[Output Only] The architecture of the machine type.\n</pre>\n\nProtobuf enum {@code google.cloud.compute.v1.MachineType.Architecture}",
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
      "<pre>\nRepresents a Machine Type resource.\n\nYou can use specific machine types for your VM instances based on performance\nand pricing requirements. For more information, readMachine Types.\n</pre>\n\nProtobuf type {@code google.cloud.compute.v1.MachineType}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.compute.v1/MachineType}
   [:accelerators
    {:optional true,
     :getter-doc
       "<pre>\n[Output Only] A list of accelerator configurations assigned to this\nmachine type.\n</pre>\n\n<code>repeated .google.cloud.compute.v1.Accelerators accelerators = 269577064;</code>",
     :setter-doc
       "<pre>\n[Output Only] A list of accelerator configurations assigned to this\nmachine type.\n</pre>\n\n<code>repeated .google.cloud.compute.v1.Accelerators accelerators = 269577064;</code>"}
    [:sequential {:min 1, :gen/max 2} :gcp.compute.v1/Accelerators]]
   [:architecture
    {:optional true,
     :getter-doc
       "<pre>\n[Output Only] The architecture of the machine type.\nCheck the Architecture enum for the list of possible values.\n</pre>\n\n<code>optional string architecture = 302803283;</code>\n\n@return The architecture.",
     :setter-doc
       "<pre>\n[Output Only] The architecture of the machine type.\nCheck the Architecture enum for the list of possible values.\n</pre>\n\n<code>optional string architecture = 302803283;</code>\n\n@param value The architecture to set.\n@return This builder for chaining."}
    [:string {:gen/max 1}]]
   [:bundledLocalSsds
    {:optional true,
     :getter-doc
       "<pre>\n[Output Only] The configuration of bundled local SSD for the machine type.\n</pre>\n\n<code>optional .google.cloud.compute.v1.BundledLocalSsds bundled_local_ssds = 387462016;</code>\n\n@return The bundledLocalSsds.",
     :setter-doc
       "<pre>\n[Output Only] The configuration of bundled local SSD for the machine type.\n</pre>\n\n<code>optional .google.cloud.compute.v1.BundledLocalSsds bundled_local_ssds = 387462016;\n</code>"}
    :gcp.compute.v1/BundledLocalSsds]
   [:creationTimestamp
    {:optional true,
     :getter-doc
       "<pre>\n[Output Only] Creation timestamp inRFC3339\ntext format.\n</pre>\n\n<code>optional string creation_timestamp = 30525366;</code>\n\n@return The creationTimestamp.",
     :setter-doc
       "<pre>\n[Output Only] Creation timestamp inRFC3339\ntext format.\n</pre>\n\n<code>optional string creation_timestamp = 30525366;</code>\n\n@param value The creationTimestamp to set.\n@return This builder for chaining."}
    [:string {:gen/max 1}]]
   [:deprecated
    {:optional true,
     :getter-doc
       "<pre>\n[Output Only] The deprecation status associated with this machine type.\nOnly applicable if the machine type is unavailable.\n</pre>\n\n<code>optional .google.cloud.compute.v1.DeprecationStatus deprecated = 515138995;</code>\n\n@return The deprecated.",
     :setter-doc
       "<pre>\n[Output Only] The deprecation status associated with this machine type.\nOnly applicable if the machine type is unavailable.\n</pre>\n\n<code>optional .google.cloud.compute.v1.DeprecationStatus deprecated = 515138995;</code>"}
    :gcp.compute.v1/DeprecationStatus]
   [:description
    {:optional true,
     :getter-doc
       "<pre>\n[Output Only] An optional textual description of the resource.\n</pre>\n\n<code>optional string description = 422937596;</code>\n\n@return The description.",
     :setter-doc
       "<pre>\n[Output Only] An optional textual description of the resource.\n</pre>\n\n<code>optional string description = 422937596;</code>\n\n@param value The description to set.\n@return This builder for chaining."}
    [:string {:gen/max 1}]]
   [:guestCpus
    {:optional true,
     :getter-doc
       "<pre>\n[Output Only] The number of virtual CPUs that are available to the\ninstance.\n</pre>\n\n<code>optional int32 guest_cpus = 393356754;</code>\n\n@return The guestCpus.",
     :setter-doc
       "<pre>\n[Output Only] The number of virtual CPUs that are available to the\ninstance.\n</pre>\n\n<code>optional int32 guest_cpus = 393356754;</code>\n\n@param value The guestCpus to set.\n@return This builder for chaining."}
    :i32]
   [:id
    {:optional true,
     :getter-doc
       "<pre>\n[Output Only] The unique identifier for the resource. This identifier is\ndefined by the server.\n</pre>\n\n<code>optional uint64 id = 3355;</code>\n\n@return The id.",
     :setter-doc
       "<pre>\n[Output Only] The unique identifier for the resource. This identifier is\ndefined by the server.\n</pre>\n\n<code>optional uint64 id = 3355;</code>\n\n@param value The id to set.\n@return This builder for chaining."}
    :i64]
   [:imageSpaceGb
    {:optional true,
     :getter-doc
       "<pre>\n[Deprecated] This property is deprecated and will never be populated with\nany relevant values.\n</pre>\n\n<code>optional int32 image_space_gb = 75331864;</code>\n\n@return The imageSpaceGb.",
     :setter-doc
       "<pre>\n[Deprecated] This property is deprecated and will never be populated with\nany relevant values.\n</pre>\n\n<code>optional int32 image_space_gb = 75331864;</code>\n\n@param value The imageSpaceGb to set.\n@return This builder for chaining."}
    :i32]
   [:isSharedCpu
    {:optional true,
     :getter-doc
       "<pre>\n[Output Only] Whether this machine type has a shared CPU. SeeShared-core machine\ntypes for more information.\n</pre>\n\n<code>optional bool is_shared_cpu = 521399555;</code>\n\n@return The isSharedCpu.",
     :setter-doc
       "<pre>\n[Output Only] Whether this machine type has a shared CPU. SeeShared-core machine\ntypes for more information.\n</pre>\n\n<code>optional bool is_shared_cpu = 521399555;</code>\n\n@param value The isSharedCpu to set.\n@return This builder for chaining."}
    :boolean]
   [:kind
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. [Output Only] The type of the resource. Alwayscompute#machineType for machine types.\n</pre>\n\n<code>optional string kind = 3292052;</code>\n\n@return The kind."}
    [:string {:gen/max 1}]]
   [:maximumPersistentDisks
    {:optional true,
     :getter-doc
       "<pre>\n[Output Only] Maximum persistent disks allowed.\n</pre>\n\n<code>optional int32 maximum_persistent_disks = 496220941;</code>\n\n@return The maximumPersistentDisks.",
     :setter-doc
       "<pre>\n[Output Only] Maximum persistent disks allowed.\n</pre>\n\n<code>optional int32 maximum_persistent_disks = 496220941;</code>\n\n@param value The maximumPersistentDisks to set.\n@return This builder for chaining."}
    :i32]
   [:maximumPersistentDisksSizeGb
    {:optional true,
     :getter-doc
       "<pre>\n[Output Only] Maximum total persistent disks size (GB) allowed.\n</pre>\n\n<code>optional int64 maximum_persistent_disks_size_gb = 154274471;</code>\n\n@return The maximumPersistentDisksSizeGb.",
     :setter-doc
       "<pre>\n[Output Only] Maximum total persistent disks size (GB) allowed.\n</pre>\n\n<code>optional int64 maximum_persistent_disks_size_gb = 154274471;</code>\n\n@param value The maximumPersistentDisksSizeGb to set.\n@return This builder for chaining."}
    :i64]
   [:memoryMb
    {:optional true,
     :getter-doc
       "<pre>\n[Output Only] The amount of physical memory available to the instance,\ndefined in MB.\n</pre>\n\n<code>optional int32 memory_mb = 116001171;</code>\n\n@return The memoryMb.",
     :setter-doc
       "<pre>\n[Output Only] The amount of physical memory available to the instance,\ndefined in MB.\n</pre>\n\n<code>optional int32 memory_mb = 116001171;</code>\n\n@param value The memoryMb to set.\n@return This builder for chaining."}
    :i32]
   [:name
    {:optional true,
     :getter-doc
       "<pre>\n[Output Only] Name of the resource.\n</pre>\n\n<code>optional string name = 3373707;</code>\n\n@return The name.",
     :setter-doc
       "<pre>\n[Output Only] Name of the resource.\n</pre>\n\n<code>optional string name = 3373707;</code>\n\n@param value The name to set.\n@return This builder for chaining."}
    [:string {:gen/max 1}]]
   [:selfLink
    {:optional true,
     :getter-doc
       "<pre>\n[Output Only] Server-defined URL for the resource.\n</pre>\n\n<code>optional string self_link = 456214797;</code>\n\n@return The selfLink.",
     :setter-doc
       "<pre>\n[Output Only] Server-defined URL for the resource.\n</pre>\n\n<code>optional string self_link = 456214797;</code>\n\n@param value The selfLink to set.\n@return This builder for chaining."}
    [:string {:gen/max 1}]]
   [:zone
    {:optional true,
     :getter-doc
       "<pre>\n[Output Only] The name of the zone where the machine type resides,\nsuch as us-central1-a.\n</pre>\n\n<code>optional string zone = 3744684;</code>\n\n@return The zone.",
     :setter-doc
       "<pre>\n[Output Only] The name of the zone where the machine type resides,\nsuch as us-central1-a.\n</pre>\n\n<code>optional string zone = 3744684;</code>\n\n@param value The zone to set.\n@return This builder for chaining."}
    [:string {:gen/max 1}]]])

(global/include-registry! "gcp.compute.v1.MachineType"
                          {:gcp.compute.v1/MachineType schema,
                           :gcp.compute.v1/MachineType.Architecture
                             Architecture-schema})