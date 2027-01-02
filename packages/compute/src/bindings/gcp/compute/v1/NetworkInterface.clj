;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.compute.v1.NetworkInterface
  {:doc
     "A network interface resource attached to an instance.\n\nProtobuf type `google.cloud.compute.v1.NetworkInterface`"
   :file-git-sha "e250d1a16e480b91630553dcc8bf9ac823db5b6a"
   :fqcn "com.google.cloud.compute.v1.NetworkInterface"
   :gcp.dev/certification
     {:base-seed 1798842824695
      :manifest "0d7d1630-c692-5ac3-a86c-a90a31a782c7"
      :passed-stages
        {:smoke 1798842824695 :standard 1798842824696 :stress 1798842824697}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:33:44.718825680Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get int let mapv seq some? when])
  (:require [gcp.compute.v1.AccessConfig :as AccessConfig]
            [gcp.compute.v1.AliasIpRange :as AliasIpRange]
            [gcp.global :as global])
  (:import [com.google.cloud.compute.v1 NetworkInterface
            NetworkInterface$Builder NetworkInterface$IgmpQuery
            NetworkInterface$Ipv6AccessType NetworkInterface$NicType
            NetworkInterface$StackType]))

(declare from-edn
         to-edn
         IgmpQuery-from-edn
         IgmpQuery-to-edn
         Ipv6AccessType-from-edn
         Ipv6AccessType-to-edn
         NicType-from-edn
         NicType-to-edn
         StackType-from-edn
         StackType-to-edn)

(def IgmpQuery-schema
  [:enum
   {:closed true,
    :doc
      "Indicate whether igmp query is enabled on the network interface\nor not. If enabled, also indicates the version of IGMP supported.\n\nProtobuf enum `google.cloud.compute.v1.NetworkInterface.IgmpQuery`",
    :gcp/category :nested/enum,
    :gcp/key :gcp.compute.v1/NetworkInterface.IgmpQuery} "UNDEFINED_IGMP_QUERY"
   "IGMP_QUERY_DISABLED" "IGMP_QUERY_V2"])

(def Ipv6AccessType-schema
  [:enum
   {:closed true,
    :doc
      "Output only. [Output Only] One of EXTERNAL, INTERNAL to indicate whether the IP can be\naccessed from the Internet. This field is always inherited from its\nsubnetwork.\n\nValid only if stackType is IPV4_IPV6.\n\nProtobuf enum `google.cloud.compute.v1.NetworkInterface.Ipv6AccessType`",
    :gcp/category :nested/enum,
    :gcp/key :gcp.compute.v1/NetworkInterface.Ipv6AccessType}
   "UNDEFINED_IPV6_ACCESS_TYPE" "EXTERNAL" "INTERNAL"])

(def NicType-schema
  [:enum
   {:closed true,
    :doc
      "The type of vNIC to be used on this interface. This may be gVNIC or\nVirtioNet.\n\nProtobuf enum `google.cloud.compute.v1.NetworkInterface.NicType`",
    :gcp/category :nested/enum,
    :gcp/key :gcp.compute.v1/NetworkInterface.NicType} "UNDEFINED_NIC_TYPE"
   "GVNIC" "IDPF" "IRDMA" "MRDMA" "UNSPECIFIED_NIC_TYPE" "VIRTIO_NET"])

(def StackType-schema
  [:enum
   {:closed true,
    :doc
      "The stack type for this network interface. To assign only IPv4 addresses,\nuse IPV4_ONLY. To assign both IPv4 and IPv6 addresses, useIPV4_IPV6. If not specified, IPV4_ONLY is used.\n\nThis field can be both set at instance creation and update network\ninterface operations.\n\nProtobuf enum `google.cloud.compute.v1.NetworkInterface.StackType`",
    :gcp/category :nested/enum,
    :gcp/key :gcp.compute.v1/NetworkInterface.StackType} "UNDEFINED_STACK_TYPE"
   "IPV4_IPV6" "IPV4_ONLY" "IPV6_ONLY"])

(defn ^NetworkInterface from-edn
  [arg]
  (global/strict! :gcp.compute.v1/NetworkInterface arg :from-edn)
  (let [builder (NetworkInterface/newBuilder)]
    (when (seq (get arg :accessConfigs))
      (.addAllAccessConfigs builder
                            (mapv AccessConfig/from-edn
                              (get arg :accessConfigs))))
    (when (seq (get arg :aliasIpRanges))
      (.addAllAliasIpRanges builder
                            (mapv AliasIpRange/from-edn
                              (get arg :aliasIpRanges))))
    (when (seq (get arg :aliasIpv6Ranges))
      (.addAllAliasIpv6Ranges builder
                              (mapv AliasIpRange/from-edn
                                (get arg :aliasIpv6Ranges))))
    (when (some? (get arg :enableVpcScopedDns))
      (.setEnableVpcScopedDns builder (get arg :enableVpcScopedDns)))
    (when (some? (get arg :fingerprint))
      (.setFingerprint builder (get arg :fingerprint)))
    (when (some? (get arg :igmpQuery))
      (.setIgmpQuery builder (get arg :igmpQuery)))
    (when (some? (get arg :internalIpv6PrefixLength))
      (.setInternalIpv6PrefixLength builder
                                    (int (get arg :internalIpv6PrefixLength))))
    (when (seq (get arg :ipv6AccessConfigs))
      (.addAllIpv6AccessConfigs builder
                                (mapv AccessConfig/from-edn
                                  (get arg :ipv6AccessConfigs))))
    (when (some? (get arg :ipv6AccessType))
      (.setIpv6AccessType builder (get arg :ipv6AccessType)))
    (when (some? (get arg :ipv6Address))
      (.setIpv6Address builder (get arg :ipv6Address)))
    (when (some? (get arg :kind)) (.setKind builder (get arg :kind)))
    (when (some? (get arg :name)) (.setName builder (get arg :name)))
    (when (some? (get arg :network)) (.setNetwork builder (get arg :network)))
    (when (some? (get arg :networkAttachment))
      (.setNetworkAttachment builder (get arg :networkAttachment)))
    (when (some? (get arg :networkIP))
      (.setNetworkIP builder (get arg :networkIP)))
    (when (some? (get arg :nicType)) (.setNicType builder (get arg :nicType)))
    (when (some? (get arg :parentNicName))
      (.setParentNicName builder (get arg :parentNicName)))
    (when (some? (get arg :queueCount))
      (.setQueueCount builder (int (get arg :queueCount))))
    (when (some? (get arg :serviceClassId))
      (.setServiceClassId builder (get arg :serviceClassId)))
    (when (some? (get arg :stackType))
      (.setStackType builder (get arg :stackType)))
    (when (some? (get arg :subnetwork))
      (.setSubnetwork builder (get arg :subnetwork)))
    (when (some? (get arg :vlan)) (.setVlan builder (int (get arg :vlan))))
    (.build builder)))

(defn to-edn
  [^NetworkInterface arg]
  (when arg
    (let [res (cond-> {}
                (seq (.getAccessConfigsList arg))
                  (assoc :accessConfigs
                    (mapv AccessConfig/to-edn (.getAccessConfigsList arg)))
                (seq (.getAliasIpRangesList arg))
                  (assoc :aliasIpRanges
                    (mapv AliasIpRange/to-edn (.getAliasIpRangesList arg)))
                (seq (.getAliasIpv6RangesList arg))
                  (assoc :aliasIpv6Ranges
                    (mapv AliasIpRange/to-edn (.getAliasIpv6RangesList arg)))
                (.hasEnableVpcScopedDns arg) (assoc :enableVpcScopedDns
                                               (.getEnableVpcScopedDns arg))
                (.hasFingerprint arg) (assoc :fingerprint (.getFingerprint arg))
                (.hasIgmpQuery arg) (assoc :igmpQuery (.getIgmpQuery arg))
                (.hasInternalIpv6PrefixLength arg)
                  (assoc :internalIpv6PrefixLength
                    (.getInternalIpv6PrefixLength arg))
                (seq (.getIpv6AccessConfigsList arg))
                  (assoc :ipv6AccessConfigs
                    (mapv AccessConfig/to-edn (.getIpv6AccessConfigsList arg)))
                (.hasIpv6AccessType arg) (assoc :ipv6AccessType
                                           (.getIpv6AccessType arg))
                (.hasIpv6Address arg) (assoc :ipv6Address (.getIpv6Address arg))
                (.hasKind arg) (assoc :kind (.getKind arg))
                (.hasName arg) (assoc :name (.getName arg))
                (.hasNetwork arg) (assoc :network (.getNetwork arg))
                (.hasNetworkAttachment arg) (assoc :networkAttachment
                                              (.getNetworkAttachment arg))
                (.hasNetworkIP arg) (assoc :networkIP (.getNetworkIP arg))
                (.hasNicType arg) (assoc :nicType (.getNicType arg))
                (.hasParentNicName arg) (assoc :parentNicName
                                          (.getParentNicName arg))
                (.hasQueueCount arg) (assoc :queueCount (.getQueueCount arg))
                (.hasServiceClassId arg) (assoc :serviceClassId
                                           (.getServiceClassId arg))
                (.hasStackType arg) (assoc :stackType (.getStackType arg))
                (.hasSubnetwork arg) (assoc :subnetwork (.getSubnetwork arg))
                (.hasVlan arg) (assoc :vlan (.getVlan arg)))]
      (global/strict! :gcp.compute.v1/NetworkInterface res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "A network interface resource attached to an instance.\n\nProtobuf type `google.cloud.compute.v1.NetworkInterface`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.compute.v1/NetworkInterface}
   [:accessConfigs
    {:optional true,
     :doc
       "An array of configurations for this interface. Currently, only one access\nconfig, ONE_TO_ONE_NAT, is supported. If there are noaccessConfigs specified, then this instance will have\nno external internet access.\n\n`repeated .google.cloud.compute.v1.AccessConfig access_configs = 111058326;`"}
    [:sequential {:min 1, :gen/max 2} :gcp.compute.v1/AccessConfig]]
   [:aliasIpRanges
    {:optional true,
     :doc
       "An array of alias IP ranges for this network interface.\nYou can only specify this field for network interfaces in VPC networks.\n\n`repeated .google.cloud.compute.v1.AliasIpRange alias_ip_ranges = 165085631;`"}
    [:sequential {:min 1, :gen/max 2} :gcp.compute.v1/AliasIpRange]]
   [:aliasIpv6Ranges
    {:optional true,
     :doc
       "An array of alias IPv6 ranges for this network interface.\nYou can only specify this field for network interfaces in VPC networks.\n\n`repeated .google.cloud.compute.v1.AliasIpRange alias_ipv6_ranges = 104028351;`"}
    [:sequential {:min 1, :gen/max 2} :gcp.compute.v1/AliasIpRange]]
   [:enableVpcScopedDns
    {:optional true,
     :doc
       "Optional. If true, DNS resolution will be enabled over this interface. Only valid\nwith network_attachment.\n\n`optional bool enable_vpc_scoped_dns = 283425868;`"}
    :boolean]
   [:fingerprint
    {:optional true,
     :doc
       "Fingerprint hash of contents stored in this network interface.\nThis field will be ignored when inserting an Instance or\nadding a NetworkInterface. An up-to-date\nfingerprint must be provided in order to update theNetworkInterface. The request will fail with error400 Bad Request if the fingerprint is not provided, or412 Precondition Failed if the fingerprint is out of date.\n\n`optional string fingerprint = 234678500;`"}
    [:string {:gen/max 1}]]
   [:igmpQuery
    {:optional true,
     :doc
       "Indicate whether igmp query is enabled on the network interface\nor not. If enabled, also indicates the version of IGMP supported.\nCheck the IgmpQuery enum for the list of possible values.\n\n`optional string igmp_query = 30249546;`"}
    [:string {:gen/max 1}]]
   [:internalIpv6PrefixLength
    {:optional true,
     :doc
       "The prefix length of the primary internal IPv6 range.\n\n`optional int32 internal_ipv6_prefix_length = 203833757;`"}
    :i32]
   [:ipv6AccessConfigs
    {:optional true,
     :doc
       "An array of IPv6 access configurations for this interface. Currently, only\none IPv6 access config, DIRECT_IPV6, is supported. If there\nis no ipv6AccessConfig specified, then this instance will\nhave no external IPv6 Internet access.\n\n`repeated .google.cloud.compute.v1.AccessConfig ipv6_access_configs = 483472110;`"}
    [:sequential {:min 1, :gen/max 2} :gcp.compute.v1/AccessConfig]]
   [:ipv6AccessType
    {:optional true,
     :read-only true,
     :doc
       "Output only. [Output Only] One of EXTERNAL, INTERNAL to indicate whether the IP can be\naccessed from the Internet. This field is always inherited from its\nsubnetwork.\n\nValid only if stackType is IPV4_IPV6.\nCheck the Ipv6AccessType enum for the list of possible values.\n\n`optional string ipv6_access_type = 504658653;`"}
    [:string {:gen/max 1}]]
   [:ipv6Address
    {:optional true,
     :doc
       "An IPv6 internal network address for this network interface. To\nuse a static internal IP address, it must be unused and in the same region\nas the instance's zone. If not specified, Google Cloud will automatically\nassign an internal IPv6 address from the instance's subnetwork.\n\n`optional string ipv6_address = 341563804;`"}
    [:string {:gen/max 1}]]
   [:kind
    {:optional true,
     :read-only true,
     :doc
       "Output only. [Output Only] Type of the resource. Alwayscompute#networkInterface for network interfaces.\n\n`optional string kind = 3292052;`"}
    [:string {:gen/max 1}]]
   [:name
    {:optional true,
     :doc
       "[Output Only] The name of the network interface, which is generated by the\nserver. For a VM, the network interface uses the nicN naming\nformat. Where N is a value between 0 and7. The default interface value is nic0.\n\n`optional string name = 3373707;`"}
    [:string {:gen/max 1}]]
   [:network
    {:optional true,
     :doc
       "URL of the VPC network resource for this instance. When creating an\ninstance, if neither the network nor the subnetwork is specified, the\ndefault network global/networks/default is used. If the\nselected project doesn't have the default network, you must specify a\nnetwork or subnet. If the network is not specified but the subnetwork is\nspecified, the network is inferred.\n\nIf you specify this property, you can specify the network as\na full or partial URL. For example, the following are all valid URLs:\n\n- https://www.googleapis.com/compute/v1/projects/project/global/networks/network\n- projects/project/global/networks/network\n- global/networks/default\n\n`optional string network = 232872494;`"}
    [:string {:gen/max 1}]]
   [:networkAttachment
    {:optional true,
     :doc
       "The URL of the network attachment that this interface should connect\nto in the following format:\nprojects/{project_number}/regions/{region_name}/networkAttachments/{network_attachment_name}.\n\n`optional string network_attachment = 224644052;`"}
    [:string {:gen/max 1}]]
   [:networkIP
    {:optional true,
     :doc
       "An IPv4 internal IP address to assign to the instance for this network\ninterface. If not specified by the user, an unused internal IP is\nassigned by the system.\n\n`optional string network_i_p = 207181961;`"}
    [:string {:gen/max 1}]]
   [:nicType
    {:optional true,
     :doc
       "The type of vNIC to be used on this interface. This may be gVNIC or\nVirtioNet.\nCheck the NicType enum for the list of possible values.\n\n`optional string nic_type = 59810577;`"}
    [:string {:gen/max 1}]]
   [:parentNicName
    {:optional true,
     :doc
       "Name of the parent network interface of a dynamic network interface.\n\n`optional string parent_nic_name = 418764375;`"}
    [:string {:gen/max 1}]]
   [:queueCount
    {:optional true,
     :doc
       "The networking queue count that's specified by users for the network\ninterface. Both Rx and Tx queues will be set to this number. It'll be empty\nif not specified by the users.\n\n`optional int32 queue_count = 503708769;`"}
    :i32]
   [:serviceClassId
    {:optional true,
     :doc
       "Optional. Producer Service's Service class Id for the region of this network\ninterface. Can only be used with network_attachment. It is not possible to\nuse on its own however, network_attachment can be used without\nservice_class_id.\n\n`optional string service_class_id = 422763404;`"}
    [:string {:gen/max 1}]]
   [:stackType
    {:optional true,
     :doc
       "The stack type for this network interface. To assign only IPv4 addresses,\nuse IPV4_ONLY. To assign both IPv4 and IPv6 addresses, useIPV4_IPV6. If not specified, IPV4_ONLY is used.\n\nThis field can be both set at instance creation and update network\ninterface operations.\nCheck the StackType enum for the list of possible values.\n\n`optional string stack_type = 425908881;`"}
    [:string {:gen/max 1}]]
   [:subnetwork
    {:optional true,
     :doc
       "The URL of the Subnetwork resource for this instance. If the network\nresource is inlegacy\nmode, do not specify this field. If the network is in auto subnet\nmode, specifying the subnetwork is optional. If the network is in custom\nsubnet mode, specifying the subnetwork is required. If you specify this\nfield, you can specify the subnetwork as a full or partial URL. For\nexample, the following are all valid URLs:\n\n- https://www.googleapis.com/compute/v1/projects/project/regions/region/subnetworks/subnetwork\n- regions/region/subnetworks/subnetwork\n\n`optional string subnetwork = 307827694;`"}
    [:string {:gen/max 1}]]
   [:vlan
    {:optional true,
     :doc
       "VLAN tag of a dynamic network interface, must be  an integer in the range\nfrom 2 to 255 inclusively.\n\n`optional int32 vlan = 3622243;`"}
    :i32]])

(global/include-registry!
  "gcp.compute.v1.NetworkInterface"
  {:gcp.compute.v1/NetworkInterface schema,
   :gcp.compute.v1/NetworkInterface.IgmpQuery IgmpQuery-schema,
   :gcp.compute.v1/NetworkInterface.Ipv6AccessType Ipv6AccessType-schema,
   :gcp.compute.v1/NetworkInterface.NicType NicType-schema,
   :gcp.compute.v1/NetworkInterface.StackType StackType-schema})