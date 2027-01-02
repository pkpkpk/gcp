;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.cloudbuild.v1.PrivatePoolV1Config
  {:doc
     "Configuration for a V1 `PrivatePool`.\n\nProtobuf type `google.devtools.cloudbuild.v1.PrivatePoolV1Config`"
   :file-git-sha "36e4b2f7581f4901b0838a6f5465bad49b202f44"
   :fqcn "com.google.cloudbuild.v1.PrivatePoolV1Config"
   :gcp.dev/certification
     {:base-seed 1798854188016
      :manifest "1f0a8878-b554-5159-9a7a-dff860ef9274"
      :passed-stages
        {:smoke 1798854188016 :standard 1798854188017 :stress 1798854188018}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-02T01:43:08.028113912Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn fn get let long mapv not= seq
                   some->> some? when])
  (:require [gcp.global :as global])
  (:import [com.google.cloudbuild.v1 MachineSeries PrivatePoolV1Config
            PrivatePoolV1Config$Builder PrivatePoolV1Config$NetworkConfig
            PrivatePoolV1Config$NetworkConfig$Builder
            PrivatePoolV1Config$NetworkConfig$EgressOption
            PrivatePoolV1Config$PrivateServiceConnect
            PrivatePoolV1Config$PrivateServiceConnect$Builder
            PrivatePoolV1Config$WorkerConfig
            PrivatePoolV1Config$WorkerConfig$Builder]))

(declare from-edn
         to-edn
         WorkerConfig-from-edn
         WorkerConfig-to-edn
         NetworkConfig$EgressOption-from-edn
         NetworkConfig$EgressOption-to-edn
         NetworkConfig-from-edn
         NetworkConfig-to-edn
         PrivateServiceConnect-from-edn
         PrivateServiceConnect-to-edn)

(defn ^PrivatePoolV1Config$WorkerConfig WorkerConfig-from-edn
  [arg]
  (let [builder (PrivatePoolV1Config$WorkerConfig/newBuilder)]
    (when (some? (get arg :diskSizeGb))
      (.setDiskSizeGb builder (long (get arg :diskSizeGb))))
    (when (some? (get arg :enableNestedVirtualization))
      (.setEnableNestedVirtualization builder
                                      (get arg :enableNestedVirtualization)))
    (when (some? (get arg :machineType))
      (.setMachineType builder (get arg :machineType)))
    (when (seq (get arg :rankedMachineSeries))
      (.addAllRankedMachineSeries builder
                                  (mapv MachineSeries/valueOf
                                    (get arg :rankedMachineSeries))))
    (when (some? (get arg :workerRelease))
      (.setWorkerRelease builder (get arg :workerRelease)))
    (.build builder)))

(defn WorkerConfig-to-edn
  [^PrivatePoolV1Config$WorkerConfig arg]
  (when arg
    (cond-> {}
      (.getDiskSizeGb arg) (assoc :diskSizeGb (.getDiskSizeGb arg))
      (.hasEnableNestedVirtualization arg)
        (assoc :enableNestedVirtualization (.getEnableNestedVirtualization arg))
      (some->> (.getMachineType arg)
               (not= ""))
        (assoc :machineType (.getMachineType arg))
      (seq (.getRankedMachineSeriesList arg))
        (assoc :rankedMachineSeries
          (mapv MachineSeries/.name (.getRankedMachineSeriesList arg)))
      (some->> (.getWorkerRelease arg)
               (not= ""))
        (assoc :workerRelease (.getWorkerRelease arg)))))

(def WorkerConfig-schema
  [:map
   {:closed true,
    :doc
      "Defines the configuration to be used for creating workers in\nthe pool.\n\nProtobuf type `google.devtools.cloudbuild.v1.PrivatePoolV1Config.WorkerConfig`",
    :gcp/category :nested/protobuf-message,
    :gcp/key :gcp.cloudbuild.v1/PrivatePoolV1Config.WorkerConfig}
   [:diskSizeGb
    {:optional true,
     :doc
       "Size of the disk attached to the worker, in GB.\nSee [Worker pool config\nfile](https://cloud.google.com/build/docs/private-pools/worker-pool-config-file-schema).\nSpecify a value of up to 4000. If `0` is specified, Cloud Build will use\na standard disk size.\n\n`int64 disk_size_gb = 2;`"}
    :i64]
   [:enableNestedVirtualization
    {:optional true,
     :doc
       "Optional. Enable nested virtualization on the worker, if supported by the\nmachine type. By default, nested virtualization is disabled.\n\n`optional bool enable_nested_virtualization = 3 [(.google.api.field_behavior) = OPTIONAL];`"}
    :boolean]
   [:machineType
    {:optional true,
     :doc
       "Optional. Machine type of a worker, such as `e2-medium`.\nSee [Worker pool config\nfile](https://cloud.google.com/build/docs/private-pools/worker-pool-config-file-schema).\nIf left blank, Cloud Build will use a sensible default.\n\n`string machine_type = 1 [(.google.api.field_behavior) = OPTIONAL];`"}
    [:string {:min 1, :gen/max 1}]]
   [:rankedMachineSeries
    {:optional true,
     :doc
       "Optional. Ranked list (earlier items have higher priority) of Machine\nSeries to consider when provisioning worker VMs. The pool's requirements\nwill be matched to a [pre-sized machine\ntype](/compute/docs/general-purpose-machines)\nwhich is available in the pool's region. If left blank, Cloud Build will\nuse a sensible default.\n\n`repeated .google.devtools.cloudbuild.v1.MachineSeries ranked_machine_series = 6 [(.google.api.field_behavior) = OPTIONAL];`"}
    [:sequential {:min 1, :gen/max 2}
     [:enum {:closed true} "MACHINE_SERIES_UNSPECIFIED" "MACHINE_SERIES_E"
      "MACHINE_SERIES_N" "MACHINE_SERIES_C"]]]
   [:workerRelease
    {:optional true,
     :doc
       "Optional. Option to specify which release or release channel\n(rapid|regular|stable) to use to run this build.\n\n`string worker_release = 4 [(.google.api.field_behavior) = OPTIONAL];`"}
    [:string {:min 1, :gen/max 1}]]])

(def NetworkConfig$EgressOption-schema
  [:enum
   {:closed true,
    :doc
      "Defines the egress option for the pool.\n\nProtobuf enum `google.devtools.cloudbuild.v1.PrivatePoolV1Config.NetworkConfig.EgressOption`",
    :gcp/category :nested/enum,
    :gcp/key :gcp.cloudbuild.v1/PrivatePoolV1Config.NetworkConfig.EgressOption}
   "EGRESS_OPTION_UNSPECIFIED" "NO_PUBLIC_EGRESS" "PUBLIC_EGRESS"])

(defn ^PrivatePoolV1Config$NetworkConfig NetworkConfig-from-edn
  [arg]
  (let [builder (PrivatePoolV1Config$NetworkConfig/newBuilder)]
    (when (some? (get arg :egressOption))
      (.setEgressOption builder
                        (PrivatePoolV1Config$NetworkConfig$EgressOption/valueOf
                          (get arg :egressOption))))
    (when (some? (get arg :peeredNetwork))
      (.setPeeredNetwork builder (get arg :peeredNetwork)))
    (when (some? (get arg :peeredNetworkIpRange))
      (.setPeeredNetworkIpRange builder (get arg :peeredNetworkIpRange)))
    (.build builder)))

(defn NetworkConfig-to-edn
  [^PrivatePoolV1Config$NetworkConfig arg]
  (when arg
    (cond-> {:peeredNetwork (.getPeeredNetwork arg)}
      (.getEgressOption arg) (assoc :egressOption
                               (.name (.getEgressOption arg)))
      (some->> (.getPeeredNetworkIpRange arg)
               (not= ""))
        (assoc :peeredNetworkIpRange (.getPeeredNetworkIpRange arg)))))

(def NetworkConfig-schema
  [:map
   {:closed true,
    :doc
      "Defines the network configuration for the pool.\n\nProtobuf type `google.devtools.cloudbuild.v1.PrivatePoolV1Config.NetworkConfig`",
    :gcp/category :nested/protobuf-message,
    :gcp/key :gcp.cloudbuild.v1/PrivatePoolV1Config.NetworkConfig}
   [:egressOption
    {:optional true,
     :doc
       "Option to configure network egress for the workers.\n\n`.google.devtools.cloudbuild.v1.PrivatePoolV1Config.NetworkConfig.EgressOption egress_option = 2;`"}
    [:enum {:closed true} "EGRESS_OPTION_UNSPECIFIED" "NO_PUBLIC_EGRESS"
     "PUBLIC_EGRESS"]]
   [:peeredNetwork
    {:doc
       "Required. Immutable. The network definition that the workers are peered\nto. If this section is left empty, the workers will be peered to\n`WorkerPool.project_id` on the service producer network. Must be in the\nformat `projects/{project}/global/networks/{network}`, where `{project}`\nis a project number, such as `12345`, and `{network}` is the name of a\nVPC network in the project. See\n[Understanding network configuration\noptions](https://cloud.google.com/build/docs/private-pools/set-up-private-pool-environment)\n\n`string peered_network = 1 [(.google.api.field_behavior) = IMMUTABLE, (.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }`"}
    [:string {:min 1, :gen/max 1}]]
   [:peeredNetworkIpRange
    {:optional true,
     :doc
       "Immutable. Subnet IP range within the peered network. This is specified\nin CIDR notation with a slash and the subnet prefix size. You can\noptionally specify an IP address before the subnet prefix value. e.g.\n`192.168.0.0/29` would specify an IP range starting at 192.168.0.0 with a\nprefix size of 29 bits.\n`/16` would specify a prefix size of 16 bits, with an automatically\ndetermined IP within the peered VPC.\nIf unspecified, a value of `/24` will be used.\n\n`string peered_network_ip_range = 3 [(.google.api.field_behavior) = IMMUTABLE];`"}
    [:string {:min 1, :gen/max 1}]]])

(defn
  ^PrivatePoolV1Config$PrivateServiceConnect PrivateServiceConnect-from-edn
  [arg]
  (let [builder (PrivatePoolV1Config$PrivateServiceConnect/newBuilder)]
    (when (some? (get arg :networkAttachment))
      (.setNetworkAttachment builder (get arg :networkAttachment)))
    (when (some? (get arg :publicIpAddressDisabled))
      (.setPublicIpAddressDisabled builder (get arg :publicIpAddressDisabled)))
    (when (some? (get arg :routeAllTraffic))
      (.setRouteAllTraffic builder (get arg :routeAllTraffic)))
    (.build builder)))

(defn
  PrivateServiceConnect-to-edn
  [^PrivatePoolV1Config$PrivateServiceConnect arg]
  (when arg
    (cond-> {:networkAttachment (.getNetworkAttachment arg),
             :publicIpAddressDisabled (.getPublicIpAddressDisabled arg)}
      (.getRouteAllTraffic arg) (assoc :routeAllTraffic
                                  (.getRouteAllTraffic arg)))))

(def PrivateServiceConnect-schema
  [:map
   {:closed true,
    :doc
      "Deprecated: Private Service Connect is no longer supported.\nDefines the Private Service Connect network configuration for the pool.\n\nProtobuf type `google.devtools.cloudbuild.v1.PrivatePoolV1Config.PrivateServiceConnect`",
    :gcp/category :nested/protobuf-message,
    :gcp/key :gcp.cloudbuild.v1/PrivatePoolV1Config.PrivateServiceConnect}
   [:networkAttachment
    {:doc
       "Required. Immutable. The network attachment that the worker network\ninterface is peered to. Must be in the format\n`projects/{project}/regions/{region}/networkAttachments/{networkAttachment}`.\nThe region of network attachment must be the same as the worker pool.\nSee [Network\nAttachments](https://cloud.google.com/vpc/docs/about-network-attachments)\n\n`string network_attachment = 1 [(.google.api.field_behavior) = IMMUTABLE, (.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }`"}
    [:string {:min 1, :gen/max 1}]]
   [:publicIpAddressDisabled
    {:doc
       "Required. Immutable. Disable public IP on the primary network interface.\n\nIf true, workers are created without any public address, which prevents\nnetwork egress to public IPs unless a network proxy is configured.\nIf false, workers are created with a public address which allows for\npublic internet egress. The public address only applies to traffic\nthrough the primary network interface.\nIf `route_all_traffic` is set to true, all traffic will go through the\nnon-primary network interface, this boolean has no effect.\n\n`bool public_ip_address_disabled = 2 [(.google.api.field_behavior) = REQUIRED, (.google.api.field_behavior) = IMMUTABLE];`"}
    :boolean]
   [:routeAllTraffic
    {:optional true,
     :doc
       "Immutable. Route all traffic through PSC interface. Enable this if you\nwant full control of traffic in the private pool. Configure Cloud NAT for\nthe subnet of network attachment if you need to access public Internet.\n\nIf false, Only route RFC 1918 (10.0.0.0/8, 172.16.0.0/12, and\n192.168.0.0/16) and RFC 6598 (100.64.0.0/10) through PSC interface.\n\n`bool route_all_traffic = 3 [(.google.api.field_behavior) = IMMUTABLE];`"}
    :boolean]])

(defn ^PrivatePoolV1Config from-edn
  [arg]
  (global/strict! :gcp.cloudbuild.v1/PrivatePoolV1Config arg :from-edn)
  (let [builder (PrivatePoolV1Config/newBuilder)]
    (when (some? (get arg :networkConfig))
      (.setNetworkConfig builder
                         (NetworkConfig-from-edn (get arg :networkConfig))))
    (when (some? (get arg :workerConfig))
      (.setWorkerConfig builder
                        (WorkerConfig-from-edn (get arg :workerConfig))))
    (.build builder)))

(defn to-edn
  [^PrivatePoolV1Config arg]
  (when arg
    (let [res (cond-> {}
                (.hasNetworkConfig arg) (assoc :networkConfig
                                          (NetworkConfig-to-edn
                                            (.getNetworkConfig arg)))
                (.hasWorkerConfig arg) (assoc :workerConfig
                                         (WorkerConfig-to-edn (.getWorkerConfig
                                                                arg))))]
      (global/strict! :gcp.cloudbuild.v1/PrivatePoolV1Config res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Configuration for a V1 `PrivatePool`.\n\nProtobuf type `google.devtools.cloudbuild.v1.PrivatePoolV1Config`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.cloudbuild.v1/PrivatePoolV1Config}
   [:networkConfig
    {:optional true,
     :doc
       "Network configuration for the pool.\n\n`.google.devtools.cloudbuild.v1.PrivatePoolV1Config.NetworkConfig network_config = 2;`"}
    [:ref :gcp.cloudbuild.v1/PrivatePoolV1Config.NetworkConfig]]
   [:workerConfig
    {:optional true,
     :doc
       "Machine configuration for the workers in the pool.\n\n`.google.devtools.cloudbuild.v1.PrivatePoolV1Config.WorkerConfig worker_config = 1;`"}
    [:ref :gcp.cloudbuild.v1/PrivatePoolV1Config.WorkerConfig]]])

(global/include-registry!
  "gcp.cloudbuild.v1.PrivatePoolV1Config"
  {:gcp.cloudbuild.v1/PrivatePoolV1Config schema,
   :gcp.cloudbuild.v1/PrivatePoolV1Config.NetworkConfig NetworkConfig-schema,
   :gcp.cloudbuild.v1/PrivatePoolV1Config.NetworkConfig.EgressOption
     NetworkConfig$EgressOption-schema,
   :gcp.cloudbuild.v1/PrivatePoolV1Config.PrivateServiceConnect
     PrivateServiceConnect-schema,
   :gcp.cloudbuild.v1/PrivatePoolV1Config.WorkerConfig WorkerConfig-schema})