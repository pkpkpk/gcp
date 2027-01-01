;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.compute.v1.AdvancedMachineFeatures
  {:doc
     "<pre>\nSpecifies options for controlling advanced machine features.\nOptions that would traditionally be configured in a BIOS belong\nhere. Features that require operating system support may have\ncorresponding entries in the GuestOsFeatures of anImage (e.g., whether or not the OS in theImage supports nested virtualization being enabled or\ndisabled).\n</pre>\n\nProtobuf type {@code google.cloud.compute.v1.AdvancedMachineFeatures}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.compute.v1.AdvancedMachineFeatures"
   :gcp.dev/certification
     {:base-seed 1798810097942
      :manifest "0d7d1630-c692-5ac3-a86c-a90a31a782c7"
      :passed-stages
        {:smoke 1798810097942 :standard 1798810097943 :stress 1798810097944}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T13:28:17.946631546Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get int let some? when])
  (:require [gcp.global :as global])
  (:import [com.google.cloud.compute.v1 AdvancedMachineFeatures
            AdvancedMachineFeatures$Builder
            AdvancedMachineFeatures$PerformanceMonitoringUnit]))

(declare from-edn
         to-edn
         PerformanceMonitoringUnit-from-edn
         PerformanceMonitoringUnit-to-edn)

(def PerformanceMonitoringUnit-schema
  [:enum
   {:closed true,
    :doc
      "<pre>\nType of Performance Monitoring Unit requested on instance.\n</pre>\n\nProtobuf enum {@code google.cloud.compute.v1.AdvancedMachineFeatures.PerformanceMonitoringUnit}",
    :gcp/category :nested/enum,
    :gcp/key :gcp.compute.v1/AdvancedMachineFeatures.PerformanceMonitoringUnit}
   "UNDEFINED_PERFORMANCE_MONITORING_UNIT" "ARCHITECTURAL" "ENHANCED"
   "PERFORMANCE_MONITORING_UNIT_UNSPECIFIED" "STANDARD"])

(defn ^AdvancedMachineFeatures from-edn
  [arg]
  (global/strict! :gcp.compute.v1/AdvancedMachineFeatures arg :from-edn)
  (let [builder (AdvancedMachineFeatures/newBuilder)]
    (when (some? (get arg :enableNestedVirtualization))
      (.setEnableNestedVirtualization builder
                                      (get arg :enableNestedVirtualization)))
    (when (some? (get arg :enableUefiNetworking))
      (.setEnableUefiNetworking builder (get arg :enableUefiNetworking)))
    (when (some? (get arg :performanceMonitoringUnit))
      (.setPerformanceMonitoringUnit builder
                                     (get arg :performanceMonitoringUnit)))
    (when (some? (get arg :threadsPerCore))
      (.setThreadsPerCore builder (int (get arg :threadsPerCore))))
    (when (some? (get arg :turboMode))
      (.setTurboMode builder (get arg :turboMode)))
    (when (some? (get arg :visibleCoreCount))
      (.setVisibleCoreCount builder (int (get arg :visibleCoreCount))))
    (.build builder)))

(defn to-edn
  [^AdvancedMachineFeatures arg]
  (when arg
    (let [res (cond-> {}
                (.hasEnableNestedVirtualization arg)
                  (assoc :enableNestedVirtualization
                    (.getEnableNestedVirtualization arg))
                (.hasEnableUefiNetworking arg) (assoc :enableUefiNetworking
                                                 (.getEnableUefiNetworking arg))
                (.hasPerformanceMonitoringUnit arg)
                  (assoc :performanceMonitoringUnit
                    (.getPerformanceMonitoringUnit arg))
                (.hasThreadsPerCore arg) (assoc :threadsPerCore
                                           (.getThreadsPerCore arg))
                (.hasTurboMode arg) (assoc :turboMode (.getTurboMode arg))
                (.hasVisibleCoreCount arg) (assoc :visibleCoreCount
                                             (.getVisibleCoreCount arg)))]
      (global/strict! :gcp.compute.v1/AdvancedMachineFeatures res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nSpecifies options for controlling advanced machine features.\nOptions that would traditionally be configured in a BIOS belong\nhere. Features that require operating system support may have\ncorresponding entries in the GuestOsFeatures of anImage (e.g., whether or not the OS in theImage supports nested virtualization being enabled or\ndisabled).\n</pre>\n\nProtobuf type {@code google.cloud.compute.v1.AdvancedMachineFeatures}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.compute.v1/AdvancedMachineFeatures}
   [:enableNestedVirtualization
    {:optional true,
     :getter-doc
       "<pre>\nWhether to enable nested virtualization or not (default is false).\n</pre>\n\n<code>optional bool enable_nested_virtualization = 16639365;</code>\n\n@return The enableNestedVirtualization.",
     :setter-doc
       "<pre>\nWhether to enable nested virtualization or not (default is false).\n</pre>\n\n<code>optional bool enable_nested_virtualization = 16639365;</code>\n\n@param value The enableNestedVirtualization to set.\n@return This builder for chaining."}
    :boolean]
   [:enableUefiNetworking
    {:optional true,
     :getter-doc
       "<pre>\nWhether to enable UEFI networking for instance creation.\n</pre>\n\n<code>optional bool enable_uefi_networking = 334485668;</code>\n\n@return The enableUefiNetworking.",
     :setter-doc
       "<pre>\nWhether to enable UEFI networking for instance creation.\n</pre>\n\n<code>optional bool enable_uefi_networking = 334485668;</code>\n\n@param value The enableUefiNetworking to set.\n@return This builder for chaining."}
    :boolean]
   [:performanceMonitoringUnit
    {:optional true,
     :getter-doc
       "<pre>\nType of Performance Monitoring Unit requested on instance.\nCheck the PerformanceMonitoringUnit enum for the list of possible values.\n</pre>\n\n<code>optional string performance_monitoring_unit = 533618956;</code>\n\n@return The performanceMonitoringUnit.",
     :setter-doc
       "<pre>\nType of Performance Monitoring Unit requested on instance.\nCheck the PerformanceMonitoringUnit enum for the list of possible values.\n</pre>\n\n<code>optional string performance_monitoring_unit = 533618956;</code>\n\n@param value The performanceMonitoringUnit to set.\n@return This builder for chaining."}
    [:string {:gen/max 1}]]
   [:threadsPerCore
    {:optional true,
     :getter-doc
       "<pre>\nThe number of threads per physical core. To disable simultaneous\nmultithreading (SMT) set this to 1. If unset, the maximum number\nof threads supported per core by the underlying processor is\nassumed.\n</pre>\n\n<code>optional int32 threads_per_core = 352611671;</code>\n\n@return The threadsPerCore.",
     :setter-doc
       "<pre>\nThe number of threads per physical core. To disable simultaneous\nmultithreading (SMT) set this to 1. If unset, the maximum number\nof threads supported per core by the underlying processor is\nassumed.\n</pre>\n\n<code>optional int32 threads_per_core = 352611671;</code>\n\n@param value The threadsPerCore to set.\n@return This builder for chaining."}
    :i32]
   [:turboMode
    {:optional true,
     :getter-doc
       "<pre>\nTurbo frequency mode to use for the instance.\nSupported modes include:\n* ALL_CORE_MAX\n\nUsing empty string or not setting this field will use the platform-specific\ndefault turbo mode.\n</pre>\n\n<code>optional string turbo_mode = 432965412;</code>\n\n@return The turboMode.",
     :setter-doc
       "<pre>\nTurbo frequency mode to use for the instance.\nSupported modes include:\n* ALL_CORE_MAX\n\nUsing empty string or not setting this field will use the platform-specific\ndefault turbo mode.\n</pre>\n\n<code>optional string turbo_mode = 432965412;</code>\n\n@param value The turboMode to set.\n@return This builder for chaining."}
    [:string {:gen/max 1}]]
   [:visibleCoreCount
    {:optional true,
     :getter-doc
       "<pre>\nThe number of physical cores to expose to an instance. Multiply by\nthe number of threads per core to compute the total number of virtual\nCPUs to expose to the instance. If unset, the number of cores is\ninferred from the instance's nominal CPU count and the underlying\nplatform's SMT width.\n</pre>\n\n<code>optional int32 visible_core_count = 193198684;</code>\n\n@return The visibleCoreCount.",
     :setter-doc
       "<pre>\nThe number of physical cores to expose to an instance. Multiply by\nthe number of threads per core to compute the total number of virtual\nCPUs to expose to the instance. If unset, the number of cores is\ninferred from the instance's nominal CPU count and the underlying\nplatform's SMT width.\n</pre>\n\n<code>optional int32 visible_core_count = 193198684;</code>\n\n@param value The visibleCoreCount to set.\n@return This builder for chaining."}
    :i32]])

(global/include-registry!
  "gcp.compute.v1.AdvancedMachineFeatures"
  {:gcp.compute.v1/AdvancedMachineFeatures schema,
   :gcp.compute.v1/AdvancedMachineFeatures.PerformanceMonitoringUnit
     PerformanceMonitoringUnit-schema})