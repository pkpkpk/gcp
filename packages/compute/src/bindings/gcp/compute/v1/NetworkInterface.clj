;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.compute.v1.NetworkInterface
  {:doc
     "<pre>\nA network interface resource attached to an instance.\n</pre>\n\nProtobuf type {@code google.cloud.compute.v1.NetworkInterface}"
   :file-git-sha "e250d1a16e480b91630553dcc8bf9ac823db5b6a"
   :fqcn "com.google.cloud.compute.v1.NetworkInterface"
   :gcp.dev/certification
     {:base-seed 1798810098376
      :manifest "0d7d1630-c692-5ac3-a86c-a90a31a782c7"
      :passed-stages
        {:smoke 1798810098376 :standard 1798810098377 :stress 1798810098378}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T13:28:18.397929138Z"}}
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
      "<pre>\nIndicate whether igmp query is enabled on the network interface\nor not. If enabled, also indicates the version of IGMP supported.\n</pre>\n\nProtobuf enum {@code google.cloud.compute.v1.NetworkInterface.IgmpQuery}",
    :gcp/category :nested/enum,
    :gcp/key :gcp.compute.v1/NetworkInterface.IgmpQuery} "UNDEFINED_IGMP_QUERY"
   "IGMP_QUERY_DISABLED" "IGMP_QUERY_V2"])

(def Ipv6AccessType-schema
  [:enum
   {:closed true,
    :doc
      "<pre>\nOutput only. [Output Only] One of EXTERNAL, INTERNAL to indicate whether the IP can be\naccessed from the Internet. This field is always inherited from its\nsubnetwork.\n\nValid only if stackType is IPV4_IPV6.\n</pre>\n\nProtobuf enum {@code google.cloud.compute.v1.NetworkInterface.Ipv6AccessType}",
    :gcp/category :nested/enum,
    :gcp/key :gcp.compute.v1/NetworkInterface.Ipv6AccessType}
   "UNDEFINED_IPV6_ACCESS_TYPE" "EXTERNAL" "INTERNAL"])

(def NicType-schema
  [:enum
   {:closed true,
    :doc
      "<pre>\nThe type of vNIC to be used on this interface. This may be gVNIC or\nVirtioNet.\n</pre>\n\nProtobuf enum {@code google.cloud.compute.v1.NetworkInterface.NicType}",
    :gcp/category :nested/enum,
    :gcp/key :gcp.compute.v1/NetworkInterface.NicType} "UNDEFINED_NIC_TYPE"
   "GVNIC" "IDPF" "IRDMA" "MRDMA" "UNSPECIFIED_NIC_TYPE" "VIRTIO_NET"])

(def StackType-schema
  [:enum
   {:closed true,
    :doc
      "<pre>\nThe stack type for this network interface. To assign only IPv4 addresses,\nuse IPV4_ONLY. To assign both IPv4 and IPv6 addresses, useIPV4_IPV6. If not specified, IPV4_ONLY is used.\n\nThis field can be both set at instance creation and update network\ninterface operations.\n</pre>\n\nProtobuf enum {@code google.cloud.compute.v1.NetworkInterface.StackType}",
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
      "<pre>\nA network interface resource attached to an instance.\n</pre>\n\nProtobuf type {@code google.cloud.compute.v1.NetworkInterface}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.compute.v1/NetworkInterface}
   [:accessConfigs
    {:optional true,
     :getter-doc
       "<pre>\nAn array of configurations for this interface. Currently, only one access\nconfig, ONE_TO_ONE_NAT, is supported. If there are noaccessConfigs specified, then this instance will have\nno external internet access.\n</pre>\n\n<code>repeated .google.cloud.compute.v1.AccessConfig access_configs = 111058326;</code>",
     :setter-doc
       "<pre>\nAn array of configurations for this interface. Currently, only one access\nconfig, ONE_TO_ONE_NAT, is supported. If there are noaccessConfigs specified, then this instance will have\nno external internet access.\n</pre>\n\n<code>repeated .google.cloud.compute.v1.AccessConfig access_configs = 111058326;</code>"}
    [:sequential {:min 1, :gen/max 2} :gcp.compute.v1/AccessConfig]]
   [:aliasIpRanges
    {:optional true,
     :getter-doc
       "<pre>\nAn array of alias IP ranges for this network interface.\nYou can only specify this field for network interfaces in VPC networks.\n</pre>\n\n<code>repeated .google.cloud.compute.v1.AliasIpRange alias_ip_ranges = 165085631;</code>",
     :setter-doc
       "<pre>\nAn array of alias IP ranges for this network interface.\nYou can only specify this field for network interfaces in VPC networks.\n</pre>\n\n<code>repeated .google.cloud.compute.v1.AliasIpRange alias_ip_ranges = 165085631;</code>"}
    [:sequential {:min 1, :gen/max 2} :gcp.compute.v1/AliasIpRange]]
   [:aliasIpv6Ranges
    {:optional true,
     :getter-doc
       "<pre>\nAn array of alias IPv6 ranges for this network interface.\nYou can only specify this field for network interfaces in VPC networks.\n</pre>\n\n<code>repeated .google.cloud.compute.v1.AliasIpRange alias_ipv6_ranges = 104028351;</code>",
     :setter-doc
       "<pre>\nAn array of alias IPv6 ranges for this network interface.\nYou can only specify this field for network interfaces in VPC networks.\n</pre>\n\n<code>repeated .google.cloud.compute.v1.AliasIpRange alias_ipv6_ranges = 104028351;</code>"}
    [:sequential {:min 1, :gen/max 2} :gcp.compute.v1/AliasIpRange]]
   [:enableVpcScopedDns
    {:optional true,
     :getter-doc
       "<pre>\nOptional. If true, DNS resolution will be enabled over this interface. Only valid\nwith network_attachment.\n</pre>\n\n<code>optional bool enable_vpc_scoped_dns = 283425868;</code>\n\n@return The enableVpcScopedDns.",
     :setter-doc
       "<pre>\nOptional. If true, DNS resolution will be enabled over this interface. Only valid\nwith network_attachment.\n</pre>\n\n<code>optional bool enable_vpc_scoped_dns = 283425868;</code>\n\n@param value The enableVpcScopedDns to set.\n@return This builder for chaining."}
    :boolean]
   [:fingerprint
    {:optional true,
     :getter-doc
       "<pre>\nFingerprint hash of contents stored in this network interface.\nThis field will be ignored when inserting an Instance or\nadding a NetworkInterface. An up-to-date\nfingerprint must be provided in order to update theNetworkInterface. The request will fail with error400 Bad Request if the fingerprint is not provided, or412 Precondition Failed if the fingerprint is out of date.\n</pre>\n\n<code>optional string fingerprint = 234678500;</code>\n\n@return The fingerprint.",
     :setter-doc
       "<pre>\nFingerprint hash of contents stored in this network interface.\nThis field will be ignored when inserting an Instance or\nadding a NetworkInterface. An up-to-date\nfingerprint must be provided in order to update theNetworkInterface. The request will fail with error400 Bad Request if the fingerprint is not provided, or412 Precondition Failed if the fingerprint is out of date.\n</pre>\n\n<code>optional string fingerprint = 234678500;</code>\n\n@param value The fingerprint to set.\n@return This builder for chaining."}
    [:string {:gen/max 1}]]
   [:igmpQuery
    {:optional true,
     :getter-doc
       "<pre>\nIndicate whether igmp query is enabled on the network interface\nor not. If enabled, also indicates the version of IGMP supported.\nCheck the IgmpQuery enum for the list of possible values.\n</pre>\n\n<code>optional string igmp_query = 30249546;</code>\n\n@return The igmpQuery.",
     :setter-doc
       "<pre>\nIndicate whether igmp query is enabled on the network interface\nor not. If enabled, also indicates the version of IGMP supported.\nCheck the IgmpQuery enum for the list of possible values.\n</pre>\n\n<code>optional string igmp_query = 30249546;</code>\n\n@param value The igmpQuery to set.\n@return This builder for chaining."}
    [:string {:gen/max 1}]]
   [:internalIpv6PrefixLength
    {:optional true,
     :getter-doc
       "<pre>\nThe prefix length of the primary internal IPv6 range.\n</pre>\n\n<code>optional int32 internal_ipv6_prefix_length = 203833757;</code>\n\n@return The internalIpv6PrefixLength.",
     :setter-doc
       "<pre>\nThe prefix length of the primary internal IPv6 range.\n</pre>\n\n<code>optional int32 internal_ipv6_prefix_length = 203833757;</code>\n\n@param value The internalIpv6PrefixLength to set.\n@return This builder for chaining."}
    :i32]
   [:ipv6AccessConfigs
    {:optional true,
     :getter-doc
       "<pre>\nAn array of IPv6 access configurations for this interface. Currently, only\none IPv6 access config, DIRECT_IPV6, is supported. If there\nis no ipv6AccessConfig specified, then this instance will\nhave no external IPv6 Internet access.\n</pre>\n\n<code>repeated .google.cloud.compute.v1.AccessConfig ipv6_access_configs = 483472110;</code>",
     :setter-doc
       "<pre>\nAn array of IPv6 access configurations for this interface. Currently, only\none IPv6 access config, DIRECT_IPV6, is supported. If there\nis no ipv6AccessConfig specified, then this instance will\nhave no external IPv6 Internet access.\n</pre>\n\n<code>repeated .google.cloud.compute.v1.AccessConfig ipv6_access_configs = 483472110;</code>"}
    [:sequential {:min 1, :gen/max 2} :gcp.compute.v1/AccessConfig]]
   [:ipv6AccessType
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. [Output Only] One of EXTERNAL, INTERNAL to indicate whether the IP can be\naccessed from the Internet. This field is always inherited from its\nsubnetwork.\n\nValid only if stackType is IPV4_IPV6.\nCheck the Ipv6AccessType enum for the list of possible values.\n</pre>\n\n<code>optional string ipv6_access_type = 504658653;</code>\n\n@return The ipv6AccessType."}
    [:string {:gen/max 1}]]
   [:ipv6Address
    {:optional true,
     :getter-doc
       "<pre>\nAn IPv6 internal network address for this network interface. To\nuse a static internal IP address, it must be unused and in the same region\nas the instance's zone. If not specified, Google Cloud will automatically\nassign an internal IPv6 address from the instance's subnetwork.\n</pre>\n\n<code>optional string ipv6_address = 341563804;</code>\n\n@return The ipv6Address.",
     :setter-doc
       "<pre>\nAn IPv6 internal network address for this network interface. To\nuse a static internal IP address, it must be unused and in the same region\nas the instance's zone. If not specified, Google Cloud will automatically\nassign an internal IPv6 address from the instance's subnetwork.\n</pre>\n\n<code>optional string ipv6_address = 341563804;</code>\n\n@param value The ipv6Address to set.\n@return This builder for chaining."}
    [:string {:gen/max 1}]]
   [:kind
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. [Output Only] Type of the resource. Alwayscompute#networkInterface for network interfaces.\n</pre>\n\n<code>optional string kind = 3292052;</code>\n\n@return The kind."}
    [:string {:gen/max 1}]]
   [:name
    {:optional true,
     :getter-doc
       "<pre>\n[Output Only] The name of the network interface, which is generated by the\nserver. For a VM, the network interface uses the nicN naming\nformat. Where N is a value between 0 and7. The default interface value is nic0.\n</pre>\n\n<code>optional string name = 3373707;</code>\n\n@return The name.",
     :setter-doc
       "<pre>\n[Output Only] The name of the network interface, which is generated by the\nserver. For a VM, the network interface uses the nicN naming\nformat. Where N is a value between 0 and7. The default interface value is nic0.\n</pre>\n\n<code>optional string name = 3373707;</code>\n\n@param value The name to set.\n@return This builder for chaining."}
    [:string {:gen/max 1}]]
   [:network
    {:optional true,
     :getter-doc
       "<pre>\nURL of the VPC network resource for this instance. When creating an\ninstance, if neither the network nor the subnetwork is specified, the\ndefault network global/networks/default is used. If the\nselected project doesn't have the default network, you must specify a\nnetwork or subnet. If the network is not specified but the subnetwork is\nspecified, the network is inferred.\n\nIf you specify this property, you can specify the network as\na full or partial URL. For example, the following are all valid URLs:\n\n\n- https://www.googleapis.com/compute/v1/projects/project/global/networks/network\n- projects/project/global/networks/network\n- global/networks/default\n</pre>\n\n<code>optional string network = 232872494;</code>\n\n@return The network.",
     :setter-doc
       "<pre>\nURL of the VPC network resource for this instance. When creating an\ninstance, if neither the network nor the subnetwork is specified, the\ndefault network global/networks/default is used. If the\nselected project doesn't have the default network, you must specify a\nnetwork or subnet. If the network is not specified but the subnetwork is\nspecified, the network is inferred.\n\nIf you specify this property, you can specify the network as\na full or partial URL. For example, the following are all valid URLs:\n\n\n- https://www.googleapis.com/compute/v1/projects/project/global/networks/network\n- projects/project/global/networks/network\n- global/networks/default\n</pre>\n\n<code>optional string network = 232872494;</code>\n\n@param value The network to set.\n@return This builder for chaining."}
    [:string {:gen/max 1}]]
   [:networkAttachment
    {:optional true,
     :getter-doc
       "<pre>\nThe URL of the network attachment that this interface should connect\nto in the following format:\nprojects/{project_number}/regions/{region_name}/networkAttachments/{network_attachment_name}.\n</pre>\n\n<code>optional string network_attachment = 224644052;</code>\n\n@return The networkAttachment.",
     :setter-doc
       "<pre>\nThe URL of the network attachment that this interface should connect\nto in the following format:\nprojects/{project_number}/regions/{region_name}/networkAttachments/{network_attachment_name}.\n</pre>\n\n<code>optional string network_attachment = 224644052;</code>\n\n@param value The networkAttachment to set.\n@return This builder for chaining."}
    [:string {:gen/max 1}]]
   [:networkIP
    {:optional true,
     :getter-doc
       "<pre>\nAn IPv4 internal IP address to assign to the instance for this network\ninterface. If not specified by the user, an unused internal IP is\nassigned by the system.\n</pre>\n\n<code>optional string network_i_p = 207181961;</code>\n\n@return The networkIP.",
     :setter-doc
       "<pre>\nAn IPv4 internal IP address to assign to the instance for this network\ninterface. If not specified by the user, an unused internal IP is\nassigned by the system.\n</pre>\n\n<code>optional string network_i_p = 207181961;</code>\n\n@param value The networkIP to set.\n@return This builder for chaining."}
    [:string {:gen/max 1}]]
   [:nicType
    {:optional true,
     :getter-doc
       "<pre>\nThe type of vNIC to be used on this interface. This may be gVNIC or\nVirtioNet.\nCheck the NicType enum for the list of possible values.\n</pre>\n\n<code>optional string nic_type = 59810577;</code>\n\n@return The nicType.",
     :setter-doc
       "<pre>\nThe type of vNIC to be used on this interface. This may be gVNIC or\nVirtioNet.\nCheck the NicType enum for the list of possible values.\n</pre>\n\n<code>optional string nic_type = 59810577;</code>\n\n@param value The nicType to set.\n@return This builder for chaining."}
    [:string {:gen/max 1}]]
   [:parentNicName
    {:optional true,
     :getter-doc
       "<pre>\nName of the parent network interface of a dynamic network interface.\n</pre>\n\n<code>optional string parent_nic_name = 418764375;</code>\n\n@return The parentNicName.",
     :setter-doc
       "<pre>\nName of the parent network interface of a dynamic network interface.\n</pre>\n\n<code>optional string parent_nic_name = 418764375;</code>\n\n@param value The parentNicName to set.\n@return This builder for chaining."}
    [:string {:gen/max 1}]]
   [:queueCount
    {:optional true,
     :getter-doc
       "<pre>\nThe networking queue count that's specified by users for the network\ninterface. Both Rx and Tx queues will be set to this number. It'll be empty\nif not specified by the users.\n</pre>\n\n<code>optional int32 queue_count = 503708769;</code>\n\n@return The queueCount.",
     :setter-doc
       "<pre>\nThe networking queue count that's specified by users for the network\ninterface. Both Rx and Tx queues will be set to this number. It'll be empty\nif not specified by the users.\n</pre>\n\n<code>optional int32 queue_count = 503708769;</code>\n\n@param value The queueCount to set.\n@return This builder for chaining."}
    :i32]
   [:serviceClassId
    {:optional true,
     :getter-doc
       "<pre>\nOptional. Producer Service's Service class Id for the region of this network\ninterface. Can only be used with network_attachment. It is not possible to\nuse on its own however, network_attachment can be used without\nservice_class_id.\n</pre>\n\n<code>optional string service_class_id = 422763404;</code>\n\n@return The serviceClassId.",
     :setter-doc
       "<pre>\nOptional. Producer Service's Service class Id for the region of this network\ninterface. Can only be used with network_attachment. It is not possible to\nuse on its own however, network_attachment can be used without\nservice_class_id.\n</pre>\n\n<code>optional string service_class_id = 422763404;</code>\n\n@param value The serviceClassId to set.\n@return This builder for chaining."}
    [:string {:gen/max 1}]]
   [:stackType
    {:optional true,
     :getter-doc
       "<pre>\nThe stack type for this network interface. To assign only IPv4 addresses,\nuse IPV4_ONLY. To assign both IPv4 and IPv6 addresses, useIPV4_IPV6. If not specified, IPV4_ONLY is used.\n\nThis field can be both set at instance creation and update network\ninterface operations.\nCheck the StackType enum for the list of possible values.\n</pre>\n\n<code>optional string stack_type = 425908881;</code>\n\n@return The stackType.",
     :setter-doc
       "<pre>\nThe stack type for this network interface. To assign only IPv4 addresses,\nuse IPV4_ONLY. To assign both IPv4 and IPv6 addresses, useIPV4_IPV6. If not specified, IPV4_ONLY is used.\n\nThis field can be both set at instance creation and update network\ninterface operations.\nCheck the StackType enum for the list of possible values.\n</pre>\n\n<code>optional string stack_type = 425908881;</code>\n\n@param value The stackType to set.\n@return This builder for chaining."}
    [:string {:gen/max 1}]]
   [:subnetwork
    {:optional true,
     :getter-doc
       "<pre>\nThe URL of the Subnetwork resource for this instance. If the network\nresource is inlegacy\nmode, do not specify this field. If the network is in auto subnet\nmode, specifying the subnetwork is optional. If the network is in custom\nsubnet mode, specifying the subnetwork is required. If you specify this\nfield, you can specify the subnetwork as a full or partial URL. For\nexample, the following are all valid URLs:\n\n\n- https://www.googleapis.com/compute/v1/projects/project/regions/region/subnetworks/subnetwork\n- regions/region/subnetworks/subnetwork\n</pre>\n\n<code>optional string subnetwork = 307827694;</code>\n\n@return The subnetwork.",
     :setter-doc
       "<pre>\nThe URL of the Subnetwork resource for this instance. If the network\nresource is inlegacy\nmode, do not specify this field. If the network is in auto subnet\nmode, specifying the subnetwork is optional. If the network is in custom\nsubnet mode, specifying the subnetwork is required. If you specify this\nfield, you can specify the subnetwork as a full or partial URL. For\nexample, the following are all valid URLs:\n\n\n- https://www.googleapis.com/compute/v1/projects/project/regions/region/subnetworks/subnetwork\n- regions/region/subnetworks/subnetwork\n</pre>\n\n<code>optional string subnetwork = 307827694;</code>\n\n@param value The subnetwork to set.\n@return This builder for chaining."}
    [:string {:gen/max 1}]]
   [:vlan
    {:optional true,
     :getter-doc
       "<pre>\nVLAN tag of a dynamic network interface, must be  an integer in the range\nfrom 2 to 255 inclusively.\n</pre>\n\n<code>optional int32 vlan = 3622243;</code>\n\n@return The vlan.",
     :setter-doc
       "<pre>\nVLAN tag of a dynamic network interface, must be  an integer in the range\nfrom 2 to 255 inclusively.\n</pre>\n\n<code>optional int32 vlan = 3622243;</code>\n\n@param value The vlan to set.\n@return This builder for chaining."}
    :i32]])

(global/include-registry!
  "gcp.compute.v1.NetworkInterface"
  {:gcp.compute.v1/NetworkInterface schema,
   :gcp.compute.v1/NetworkInterface.IgmpQuery IgmpQuery-schema,
   :gcp.compute.v1/NetworkInterface.Ipv6AccessType Ipv6AccessType-schema,
   :gcp.compute.v1/NetworkInterface.NicType NicType-schema,
   :gcp.compute.v1/NetworkInterface.StackType StackType-schema})