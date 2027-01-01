;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.compute.v1.FirewallPolicyRuleMatcher
  {:doc
     "<pre>\nRepresents a match condition that incoming traffic is evaluated against.\nExactly one field must be specified.\n</pre>\n\nProtobuf type {@code google.cloud.compute.v1.FirewallPolicyRuleMatcher}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.compute.v1.FirewallPolicyRuleMatcher"
   :gcp.dev/certification
     {:base-seed 1798810097473
      :manifest "0d7d1630-c692-5ac3-a86c-a90a31a782c7"
      :passed-stages
        {:smoke 1798810097473 :standard 1798810097474 :stress 1798810097475}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T13:28:17.531442774Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let mapv seq some? when])
  (:require [gcp.compute.v1.FirewallPolicyRuleMatcherLayer4Config :as
             FirewallPolicyRuleMatcherLayer4Config]
            [gcp.compute.v1.FirewallPolicyRuleSecureTag :as
             FirewallPolicyRuleSecureTag]
            [gcp.foreign.com.google.protobuf :as protobuf]
            [gcp.global :as global])
  (:import [com.google.cloud.compute.v1 FirewallPolicyRuleMatcher
            FirewallPolicyRuleMatcher$Builder
            FirewallPolicyRuleMatcher$DestNetworkContext
            FirewallPolicyRuleMatcher$DestNetworkType
            FirewallPolicyRuleMatcher$SrcNetworkContext
            FirewallPolicyRuleMatcher$SrcNetworkType]
           [com.google.protobuf ProtocolStringList]))

(declare from-edn
         to-edn
         DestNetworkContext-from-edn
         DestNetworkContext-to-edn
         DestNetworkType-from-edn
         DestNetworkType-to-edn
         SrcNetworkContext-from-edn
         SrcNetworkContext-to-edn
         SrcNetworkType-from-edn
         SrcNetworkType-to-edn)

(def DestNetworkContext-schema
  [:enum
   {:closed true,
    :doc
      "<pre>\nNetwork context of the traffic destination. Allowed values are:\n\n\n- UNSPECIFIED\n- INTERNET\n- NON_INTERNET\nAdditional supported values which may be not listed in the enum directly due to technical reasons:\nINTERNET\nINTRA_VPC\nNON_INTERNET\nUNSPECIFIED\nVPC_NETWORKS\n</pre>\n\nProtobuf enum {@code google.cloud.compute.v1.FirewallPolicyRuleMatcher.DestNetworkContext}",
    :gcp/category :nested/enum,
    :gcp/key :gcp.compute.v1/FirewallPolicyRuleMatcher.DestNetworkContext}
   "UNDEFINED_DEST_NETWORK_CONTEXT"])

(def DestNetworkType-schema
  [:enum
   {:closed true,
    :doc
      "<pre>\nNetwork type of the traffic destination. Allowed values are:\n\n\n- UNSPECIFIED\n- INTERNET\n- NON_INTERNET\nAdditional supported values which may be not listed in the enum directly due to technical reasons:\nINTERNET\nINTRA_VPC\nNON_INTERNET\nUNSPECIFIED\nVPC_NETWORKS\n</pre>\n\nProtobuf enum {@code google.cloud.compute.v1.FirewallPolicyRuleMatcher.DestNetworkType}",
    :gcp/category :nested/enum,
    :gcp/key :gcp.compute.v1/FirewallPolicyRuleMatcher.DestNetworkType}
   "UNDEFINED_DEST_NETWORK_TYPE"])

(def SrcNetworkContext-schema
  [:enum
   {:closed true,
    :doc
      "<pre>\nNetwork context of the traffic source. Allowed values are:\n\n\n- UNSPECIFIED\n- INTERNET\n- INTRA_VPC\n- NON_INTERNET\n- VPC_NETWORKS\nAdditional supported values which may be not listed in the enum directly due to technical reasons:\nINTERNET\nINTRA_VPC\nNON_INTERNET\nUNSPECIFIED\nVPC_NETWORKS\n</pre>\n\nProtobuf enum {@code google.cloud.compute.v1.FirewallPolicyRuleMatcher.SrcNetworkContext}",
    :gcp/category :nested/enum,
    :gcp/key :gcp.compute.v1/FirewallPolicyRuleMatcher.SrcNetworkContext}
   "UNDEFINED_SRC_NETWORK_CONTEXT"])

(def SrcNetworkType-schema
  [:enum
   {:closed true,
    :doc
      "<pre>\nNetwork type of the traffic source. Allowed values are:\n\n\n- UNSPECIFIED\n- INTERNET\n- INTRA_VPC\n- NON_INTERNET\n- VPC_NETWORKS\nAdditional supported values which may be not listed in the enum directly due to technical reasons:\nINTERNET\nINTRA_VPC\nNON_INTERNET\nUNSPECIFIED\nVPC_NETWORKS\n</pre>\n\nProtobuf enum {@code google.cloud.compute.v1.FirewallPolicyRuleMatcher.SrcNetworkType}",
    :gcp/category :nested/enum,
    :gcp/key :gcp.compute.v1/FirewallPolicyRuleMatcher.SrcNetworkType}
   "UNDEFINED_SRC_NETWORK_TYPE"])

(defn ^FirewallPolicyRuleMatcher from-edn
  [arg]
  (global/strict! :gcp.compute.v1/FirewallPolicyRuleMatcher arg :from-edn)
  (let [builder (FirewallPolicyRuleMatcher/newBuilder)]
    (when (seq (get arg :destAddressGroups))
      (.addAllDestAddressGroups builder (seq (get arg :destAddressGroups))))
    (when (seq (get arg :destFqdns))
      (.addAllDestFqdns builder (seq (get arg :destFqdns))))
    (when (seq (get arg :destIpRanges))
      (.addAllDestIpRanges builder (seq (get arg :destIpRanges))))
    (when (some? (get arg :destNetworkContext))
      (.setDestNetworkContext builder (get arg :destNetworkContext)))
    (when (some? (get arg :destNetworkType))
      (.setDestNetworkType builder (get arg :destNetworkType)))
    (when (seq (get arg :destRegionCodes))
      (.addAllDestRegionCodes builder (seq (get arg :destRegionCodes))))
    (when (seq (get arg :destThreatIntelligences))
      (.addAllDestThreatIntelligences builder
                                      (seq (get arg :destThreatIntelligences))))
    (when (seq (get arg :layer4Configs))
      (.addAllLayer4Configs builder
                            (mapv FirewallPolicyRuleMatcherLayer4Config/from-edn
                              (get arg :layer4Configs))))
    (when (seq (get arg :srcAddressGroups))
      (.addAllSrcAddressGroups builder (seq (get arg :srcAddressGroups))))
    (when (seq (get arg :srcFqdns))
      (.addAllSrcFqdns builder (seq (get arg :srcFqdns))))
    (when (seq (get arg :srcIpRanges))
      (.addAllSrcIpRanges builder (seq (get arg :srcIpRanges))))
    (when (some? (get arg :srcNetworkContext))
      (.setSrcNetworkContext builder (get arg :srcNetworkContext)))
    (when (some? (get arg :srcNetworkType))
      (.setSrcNetworkType builder (get arg :srcNetworkType)))
    (when (seq (get arg :srcNetworks))
      (.addAllSrcNetworks builder (seq (get arg :srcNetworks))))
    (when (seq (get arg :srcRegionCodes))
      (.addAllSrcRegionCodes builder (seq (get arg :srcRegionCodes))))
    (when (seq (get arg :srcSecureTags))
      (.addAllSrcSecureTags builder
                            (mapv FirewallPolicyRuleSecureTag/from-edn
                              (get arg :srcSecureTags))))
    (when (seq (get arg :srcThreatIntelligences))
      (.addAllSrcThreatIntelligences builder
                                     (seq (get arg :srcThreatIntelligences))))
    (.build builder)))

(defn to-edn
  [^FirewallPolicyRuleMatcher arg]
  (when arg
    (let [res (cond-> {}
                (seq (.getDestAddressGroupsList arg))
                  (assoc :destAddressGroups
                    (protobuf/ProtocolStringList-to-edn
                      (.getDestAddressGroupsList arg)))
                (seq (.getDestFqdnsList arg))
                  (assoc :destFqdns
                    (protobuf/ProtocolStringList-to-edn (.getDestFqdnsList
                                                          arg)))
                (seq (.getDestIpRangesList arg))
                  (assoc :destIpRanges
                    (protobuf/ProtocolStringList-to-edn (.getDestIpRangesList
                                                          arg)))
                (.hasDestNetworkContext arg) (assoc :destNetworkContext
                                               (.getDestNetworkContext arg))
                (.hasDestNetworkType arg) (assoc :destNetworkType
                                            (.getDestNetworkType arg))
                (seq (.getDestRegionCodesList arg))
                  (assoc :destRegionCodes
                    (protobuf/ProtocolStringList-to-edn (.getDestRegionCodesList
                                                          arg)))
                (seq (.getDestThreatIntelligencesList arg))
                  (assoc :destThreatIntelligences
                    (protobuf/ProtocolStringList-to-edn
                      (.getDestThreatIntelligencesList arg)))
                (seq (.getLayer4ConfigsList arg))
                  (assoc :layer4Configs
                    (mapv FirewallPolicyRuleMatcherLayer4Config/to-edn
                      (.getLayer4ConfigsList arg)))
                (seq (.getSrcAddressGroupsList arg))
                  (assoc :srcAddressGroups
                    (protobuf/ProtocolStringList-to-edn
                      (.getSrcAddressGroupsList arg)))
                (seq (.getSrcFqdnsList arg))
                  (assoc :srcFqdns
                    (protobuf/ProtocolStringList-to-edn (.getSrcFqdnsList arg)))
                (seq (.getSrcIpRangesList arg))
                  (assoc :srcIpRanges
                    (protobuf/ProtocolStringList-to-edn (.getSrcIpRangesList
                                                          arg)))
                (.hasSrcNetworkContext arg) (assoc :srcNetworkContext
                                              (.getSrcNetworkContext arg))
                (.hasSrcNetworkType arg) (assoc :srcNetworkType
                                           (.getSrcNetworkType arg))
                (seq (.getSrcNetworksList arg))
                  (assoc :srcNetworks
                    (protobuf/ProtocolStringList-to-edn (.getSrcNetworksList
                                                          arg)))
                (seq (.getSrcRegionCodesList arg))
                  (assoc :srcRegionCodes
                    (protobuf/ProtocolStringList-to-edn (.getSrcRegionCodesList
                                                          arg)))
                (seq (.getSrcSecureTagsList arg))
                  (assoc :srcSecureTags
                    (mapv FirewallPolicyRuleSecureTag/to-edn
                      (.getSrcSecureTagsList arg)))
                (seq (.getSrcThreatIntelligencesList arg))
                  (assoc :srcThreatIntelligences
                    (protobuf/ProtocolStringList-to-edn
                      (.getSrcThreatIntelligencesList arg))))]
      (global/strict! :gcp.compute.v1/FirewallPolicyRuleMatcher res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nRepresents a match condition that incoming traffic is evaluated against.\nExactly one field must be specified.\n</pre>\n\nProtobuf type {@code google.cloud.compute.v1.FirewallPolicyRuleMatcher}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.compute.v1/FirewallPolicyRuleMatcher}
   [:destAddressGroups
    {:optional true,
     :getter-doc
       "<pre>\nAddress groups which should be matched against the traffic destination.\nMaximum number of destination address groups is 10.\n</pre>\n\n<code>repeated string dest_address_groups = 468760508;</code>\n\n@return A list containing the destAddressGroups.",
     :setter-doc
       "<pre>\nAddress groups which should be matched against the traffic destination.\nMaximum number of destination address groups is 10.\n</pre>\n\n<code>repeated string dest_address_groups = 468760508;</code>\n\n@param values The destAddressGroups to add.\n@return This builder for chaining."}
    :gcp.foreign.com.google.protobuf/ProtocolStringList]
   [:destFqdns
    {:optional true,
     :getter-doc
       "<pre>\nFully Qualified Domain Name (FQDN) which should be matched against\ntraffic destination.\nMaximum number of destination fqdn allowed is 100.\n</pre>\n\n<code>repeated string dest_fqdns = 370712737;</code>\n\n@return A list containing the destFqdns.",
     :setter-doc
       "<pre>\nFully Qualified Domain Name (FQDN) which should be matched against\ntraffic destination.\nMaximum number of destination fqdn allowed is 100.\n</pre>\n\n<code>repeated string dest_fqdns = 370712737;</code>\n\n@param values The destFqdns to add.\n@return This builder for chaining."}
    :gcp.foreign.com.google.protobuf/ProtocolStringList]
   [:destIpRanges
    {:optional true,
     :getter-doc
       "<pre>\nCIDR IP address range.\nMaximum number of destination CIDR IP ranges allowed is 5000.\n</pre>\n\n<code>repeated string dest_ip_ranges = 337357713;</code>\n\n@return A list containing the destIpRanges.",
     :setter-doc
       "<pre>\nCIDR IP address range.\nMaximum number of destination CIDR IP ranges allowed is 5000.\n</pre>\n\n<code>repeated string dest_ip_ranges = 337357713;</code>\n\n@param values The destIpRanges to add.\n@return This builder for chaining."}
    :gcp.foreign.com.google.protobuf/ProtocolStringList]
   [:destNetworkContext
    {:optional true,
     :getter-doc
       "<pre>\nNetwork context of the traffic destination. Allowed values are:\n\n\n- UNSPECIFIED\n- INTERNET\n- NON_INTERNET\nCheck the DestNetworkContext enum for the list of possible values.\n</pre>\n\n<code>optional string dest_network_context = 76347649;</code>\n\n@return The destNetworkContext.",
     :setter-doc
       "<pre>\nNetwork context of the traffic destination. Allowed values are:\n\n\n- UNSPECIFIED\n- INTERNET\n- NON_INTERNET\nCheck the DestNetworkContext enum for the list of possible values.\n</pre>\n\n<code>optional string dest_network_context = 76347649;</code>\n\n@param value The destNetworkContext to set.\n@return This builder for chaining."}
    [:string {:gen/max 1}]]
   [:destNetworkType
    {:optional true,
     :getter-doc
       "<pre>\nNetwork type of the traffic destination. Allowed values are:\n\n\n- UNSPECIFIED\n- INTERNET\n- NON_INTERNET\nCheck the DestNetworkType enum for the list of possible values.\n</pre>\n\n<code>optional string dest_network_type = 409853224;</code>\n\n@return The destNetworkType.",
     :setter-doc
       "<pre>\nNetwork type of the traffic destination. Allowed values are:\n\n\n- UNSPECIFIED\n- INTERNET\n- NON_INTERNET\nCheck the DestNetworkType enum for the list of possible values.\n</pre>\n\n<code>optional string dest_network_type = 409853224;</code>\n\n@param value The destNetworkType to set.\n@return This builder for chaining."}
    [:string {:gen/max 1}]]
   [:destRegionCodes
    {:optional true,
     :getter-doc
       "<pre>\nRegion codes whose IP addresses will be used to match for destination\nof traffic. Should be specified as 2 letter country code defined as per\nISO 3166 alpha-2 country codes. ex.\"US\"\nMaximum number of dest region codes allowed is 5000.\n</pre>\n\n<code>repeated string dest_region_codes = 199120280;</code>\n\n@return A list containing the destRegionCodes.",
     :setter-doc
       "<pre>\nRegion codes whose IP addresses will be used to match for destination\nof traffic. Should be specified as 2 letter country code defined as per\nISO 3166 alpha-2 country codes. ex.\"US\"\nMaximum number of dest region codes allowed is 5000.\n</pre>\n\n<code>repeated string dest_region_codes = 199120280;</code>\n\n@param values The destRegionCodes to add.\n@return This builder for chaining."}
    :gcp.foreign.com.google.protobuf/ProtocolStringList]
   [:destThreatIntelligences
    {:optional true,
     :getter-doc
       "<pre>\nNames of Network Threat Intelligence lists.\nThe IPs in these lists will be matched against traffic destination.\n</pre>\n\n<code>repeated string dest_threat_intelligences = 119896492;</code>\n\n@return A list containing the destThreatIntelligences.",
     :setter-doc
       "<pre>\nNames of Network Threat Intelligence lists.\nThe IPs in these lists will be matched against traffic destination.\n</pre>\n\n<code>repeated string dest_threat_intelligences = 119896492;</code>\n\n@param values The destThreatIntelligences to add.\n@return This builder for chaining."}
    :gcp.foreign.com.google.protobuf/ProtocolStringList]
   [:layer4Configs
    {:optional true,
     :getter-doc
       "<pre>\nPairs of IP protocols and ports that the rule should match.\n</pre>\n\n<code>\nrepeated .google.cloud.compute.v1.FirewallPolicyRuleMatcherLayer4Config layer4_configs = 373534261;\n</code>",
     :setter-doc
       "<pre>\nPairs of IP protocols and ports that the rule should match.\n</pre>\n\n<code>\nrepeated .google.cloud.compute.v1.FirewallPolicyRuleMatcherLayer4Config layer4_configs = 373534261;\n</code>"}
    [:sequential {:min 1, :gen/max 2}
     :gcp.compute.v1/FirewallPolicyRuleMatcherLayer4Config]]
   [:srcAddressGroups
    {:optional true,
     :getter-doc
       "<pre>\nAddress groups which should be matched against the traffic source.\nMaximum number of source address groups is 10.\n</pre>\n\n<code>repeated string src_address_groups = 436423738;</code>\n\n@return A list containing the srcAddressGroups.",
     :setter-doc
       "<pre>\nAddress groups which should be matched against the traffic source.\nMaximum number of source address groups is 10.\n</pre>\n\n<code>repeated string src_address_groups = 436423738;</code>\n\n@param values The srcAddressGroups to add.\n@return This builder for chaining."}
    :gcp.foreign.com.google.protobuf/ProtocolStringList]
   [:srcFqdns
    {:optional true,
     :getter-doc
       "<pre>\nFully Qualified Domain Name (FQDN) which should be matched against\ntraffic source.\nMaximum number of source fqdn allowed is 100.\n</pre>\n\n<code>repeated string src_fqdns = 435906147;</code>\n\n@return A list containing the srcFqdns.",
     :setter-doc
       "<pre>\nFully Qualified Domain Name (FQDN) which should be matched against\ntraffic source.\nMaximum number of source fqdn allowed is 100.\n</pre>\n\n<code>repeated string src_fqdns = 435906147;</code>\n\n@param values The srcFqdns to add.\n@return This builder for chaining."}
    :gcp.foreign.com.google.protobuf/ProtocolStringList]
   [:srcIpRanges
    {:optional true,
     :getter-doc
       "<pre>\nCIDR IP address range.\nMaximum number of source CIDR IP ranges allowed is 5000.\n</pre>\n\n<code>repeated string src_ip_ranges = 432128083;</code>\n\n@return A list containing the srcIpRanges.",
     :setter-doc
       "<pre>\nCIDR IP address range.\nMaximum number of source CIDR IP ranges allowed is 5000.\n</pre>\n\n<code>repeated string src_ip_ranges = 432128083;</code>\n\n@param values The srcIpRanges to add.\n@return This builder for chaining."}
    :gcp.foreign.com.google.protobuf/ProtocolStringList]
   [:srcNetworkContext
    {:optional true,
     :getter-doc
       "<pre>\nNetwork context of the traffic source. Allowed values are:\n\n\n- UNSPECIFIED\n- INTERNET\n- INTRA_VPC\n- NON_INTERNET\n- VPC_NETWORKS\nCheck the SrcNetworkContext enum for the list of possible values.\n</pre>\n\n<code>optional string src_network_context = 147649603;</code>\n\n@return The srcNetworkContext.",
     :setter-doc
       "<pre>\nNetwork context of the traffic source. Allowed values are:\n\n\n- UNSPECIFIED\n- INTERNET\n- INTRA_VPC\n- NON_INTERNET\n- VPC_NETWORKS\nCheck the SrcNetworkContext enum for the list of possible values.\n</pre>\n\n<code>optional string src_network_context = 147649603;</code>\n\n@param value The srcNetworkContext to set.\n@return This builder for chaining."}
    [:string {:gen/max 1}]]
   [:srcNetworkType
    {:optional true,
     :getter-doc
       "<pre>\nNetwork type of the traffic source. Allowed values are:\n\n\n- UNSPECIFIED\n- INTERNET\n- INTRA_VPC\n- NON_INTERNET\n- VPC_NETWORKS\nCheck the SrcNetworkType enum for the list of possible values.\n</pre>\n\n<code>optional string src_network_type = 309819686;</code>\n\n@return The srcNetworkType.",
     :setter-doc
       "<pre>\nNetwork type of the traffic source. Allowed values are:\n\n\n- UNSPECIFIED\n- INTERNET\n- INTRA_VPC\n- NON_INTERNET\n- VPC_NETWORKS\nCheck the SrcNetworkType enum for the list of possible values.\n</pre>\n\n<code>optional string src_network_type = 309819686;</code>\n\n@param value The srcNetworkType to set.\n@return This builder for chaining."}
    [:string {:gen/max 1}]]
   [:srcNetworks
    {:optional true,
     :getter-doc
       "<pre>\nNetworks of the traffic source. It can be either a full or partial url.\n</pre>\n\n<code>repeated string src_networks = 247119872;</code>\n\n@return A list containing the srcNetworks.",
     :setter-doc
       "<pre>\nNetworks of the traffic source. It can be either a full or partial url.\n</pre>\n\n<code>repeated string src_networks = 247119872;</code>\n\n@param values The srcNetworks to add.\n@return This builder for chaining."}
    :gcp.foreign.com.google.protobuf/ProtocolStringList]
   [:srcRegionCodes
    {:optional true,
     :getter-doc
       "<pre>\nRegion codes whose IP addresses will be used to match for source\nof traffic. Should be specified as 2 letter country code defined as per\nISO 3166 alpha-2 country codes. ex.\"US\"\nMaximum number of source region codes allowed is 5000.\n</pre>\n\n<code>repeated string src_region_codes = 99086742;</code>\n\n@return A list containing the srcRegionCodes.",
     :setter-doc
       "<pre>\nRegion codes whose IP addresses will be used to match for source\nof traffic. Should be specified as 2 letter country code defined as per\nISO 3166 alpha-2 country codes. ex.\"US\"\nMaximum number of source region codes allowed is 5000.\n</pre>\n\n<code>repeated string src_region_codes = 99086742;</code>\n\n@param values The srcRegionCodes to add.\n@return This builder for chaining."}
    :gcp.foreign.com.google.protobuf/ProtocolStringList]
   [:srcSecureTags
    {:optional true,
     :getter-doc
       "<pre>\nList of secure tag values, which should be matched at the source\nof the traffic.\nFor INGRESS rule, if all the srcSecureTag are INEFFECTIVE,\nand there is no srcIpRange, this rule will be ignored.\nMaximum number of source tag values allowed is 256.\n</pre>\n\n<code>\nrepeated .google.cloud.compute.v1.FirewallPolicyRuleSecureTag src_secure_tags = 508791302;\n</code>",
     :setter-doc
       "<pre>\nList of secure tag values, which should be matched at the source\nof the traffic.\nFor INGRESS rule, if all the srcSecureTag are INEFFECTIVE,\nand there is no srcIpRange, this rule will be ignored.\nMaximum number of source tag values allowed is 256.\n</pre>\n\n<code>\nrepeated .google.cloud.compute.v1.FirewallPolicyRuleSecureTag src_secure_tags = 508791302;\n</code>"}
    [:sequential {:min 1, :gen/max 2}
     :gcp.compute.v1/FirewallPolicyRuleSecureTag]]
   [:srcThreatIntelligences
    {:optional true,
     :getter-doc
       "<pre>\nNames of Network Threat Intelligence lists.\nThe IPs in these lists will be matched against traffic source.\n</pre>\n\n<code>repeated string src_threat_intelligences = 323631018;</code>\n\n@return A list containing the srcThreatIntelligences.",
     :setter-doc
       "<pre>\nNames of Network Threat Intelligence lists.\nThe IPs in these lists will be matched against traffic source.\n</pre>\n\n<code>repeated string src_threat_intelligences = 323631018;</code>\n\n@param values The srcThreatIntelligences to add.\n@return This builder for chaining."}
    :gcp.foreign.com.google.protobuf/ProtocolStringList]])

(global/include-registry!
  "gcp.compute.v1.FirewallPolicyRuleMatcher"
  {:gcp.compute.v1/FirewallPolicyRuleMatcher schema,
   :gcp.compute.v1/FirewallPolicyRuleMatcher.DestNetworkContext
     DestNetworkContext-schema,
   :gcp.compute.v1/FirewallPolicyRuleMatcher.DestNetworkType
     DestNetworkType-schema,
   :gcp.compute.v1/FirewallPolicyRuleMatcher.SrcNetworkContext
     SrcNetworkContext-schema,
   :gcp.compute.v1/FirewallPolicyRuleMatcher.SrcNetworkType
     SrcNetworkType-schema})