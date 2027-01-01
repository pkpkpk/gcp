;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.compute.v1.AccessConfig
  {:doc
     "<pre>\nAn access configuration attached to an instance's network interface.\nOnly one access config per instance is supported.\n</pre>\n\nProtobuf type {@code google.cloud.compute.v1.AccessConfig}"
   :file-git-sha "75944f3ef3597403f76da765f8eb1091b0401537"
   :fqcn "com.google.cloud.compute.v1.AccessConfig"
   :gcp.dev/certification
     {:base-seed 1798810098289
      :manifest "0d7d1630-c692-5ac3-a86c-a90a31a782c7"
      :passed-stages
        {:smoke 1798810098289 :standard 1798810098290 :stress 1798810098291}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T13:28:18.295591607Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get int let some? when])
  (:require [gcp.global :as global])
  (:import [com.google.cloud.compute.v1 AccessConfig AccessConfig$Builder
            AccessConfig$NetworkTier AccessConfig$Type]))

(declare from-edn
         to-edn
         NetworkTier-from-edn
         NetworkTier-to-edn
         Type-from-edn
         Type-to-edn)

(def NetworkTier-schema
  [:enum
   {:closed true,
    :doc
      "<pre>\nThis signifies the networking tier used for configuring this access\nconfiguration and can only take the following values: PREMIUM,STANDARD.\n\nIf an AccessConfig is specified without a valid external IP address, an\nephemeral IP will be created with this networkTier.\n\nIf an AccessConfig with a valid external IP address is specified, it must\nmatch that of the networkTier associated with the Address resource owning\nthat IP.\n</pre>\n\nProtobuf enum {@code google.cloud.compute.v1.AccessConfig.NetworkTier}",
    :gcp/category :nested/enum,
    :gcp/key :gcp.compute.v1/AccessConfig.NetworkTier} "UNDEFINED_NETWORK_TIER"
   "FIXED_STANDARD" "PREMIUM" "STANDARD" "STANDARD_OVERRIDES_FIXED_STANDARD"])

(def Type-schema
  [:enum
   {:closed true,
    :doc
      "<pre>\nThe type of configuration. In accessConfigs (IPv4), the\ndefault and only option is ONE_TO_ONE_NAT. Inipv6AccessConfigs, the default and only option isDIRECT_IPV6.\n</pre>\n\nProtobuf enum {@code google.cloud.compute.v1.AccessConfig.Type}",
    :gcp/category :nested/enum,
    :gcp/key :gcp.compute.v1/AccessConfig.Type} "UNDEFINED_TYPE" "DIRECT_IPV6"
   "ONE_TO_ONE_NAT"])

(defn ^AccessConfig from-edn
  [arg]
  (global/strict! :gcp.compute.v1/AccessConfig arg :from-edn)
  (let [builder (AccessConfig/newBuilder)]
    (when (some? (get arg :externalIpv6))
      (.setExternalIpv6 builder (get arg :externalIpv6)))
    (when (some? (get arg :externalIpv6PrefixLength))
      (.setExternalIpv6PrefixLength builder
                                    (int (get arg :externalIpv6PrefixLength))))
    (when (some? (get arg :ipCollection))
      (.setIpCollection builder (get arg :ipCollection)))
    (when (some? (get arg :kind)) (.setKind builder (get arg :kind)))
    (when (some? (get arg :name)) (.setName builder (get arg :name)))
    (when (some? (get arg :natIP)) (.setNatIP builder (get arg :natIP)))
    (when (some? (get arg :networkTier))
      (.setNetworkTier builder (get arg :networkTier)))
    (when (some? (get arg :publicPtrDomainName))
      (.setPublicPtrDomainName builder (get arg :publicPtrDomainName)))
    (when (some? (get arg :securityPolicy))
      (.setSecurityPolicy builder (get arg :securityPolicy)))
    (when (some? (get arg :setPublicPtr))
      (.setSetPublicPtr builder (get arg :setPublicPtr)))
    (when (some? (get arg :type)) (.setType builder (get arg :type)))
    (.build builder)))

(defn to-edn
  [^AccessConfig arg]
  (when arg
    (let [res (cond-> {}
                (.hasExternalIpv6 arg) (assoc :externalIpv6
                                         (.getExternalIpv6 arg))
                (.hasExternalIpv6PrefixLength arg)
                  (assoc :externalIpv6PrefixLength
                    (.getExternalIpv6PrefixLength arg))
                (.hasIpCollection arg) (assoc :ipCollection
                                         (.getIpCollection arg))
                (.hasKind arg) (assoc :kind (.getKind arg))
                (.hasName arg) (assoc :name (.getName arg))
                (.hasNatIP arg) (assoc :natIP (.getNatIP arg))
                (.hasNetworkTier arg) (assoc :networkTier (.getNetworkTier arg))
                (.hasPublicPtrDomainName arg) (assoc :publicPtrDomainName
                                                (.getPublicPtrDomainName arg))
                (.hasSecurityPolicy arg) (assoc :securityPolicy
                                           (.getSecurityPolicy arg))
                (.hasSetPublicPtr arg) (assoc :setPublicPtr
                                         (.getSetPublicPtr arg))
                (.hasType arg) (assoc :type (.getType arg)))]
      (global/strict! :gcp.compute.v1/AccessConfig res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nAn access configuration attached to an instance's network interface.\nOnly one access config per instance is supported.\n</pre>\n\nProtobuf type {@code google.cloud.compute.v1.AccessConfig}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.compute.v1/AccessConfig}
   [:externalIpv6
    {:optional true,
     :getter-doc
       "<pre>\nApplies to ipv6AccessConfigs only.\nThe first IPv6 address of the external IPv6 range associated\nwith this instance, prefix length is stored inexternalIpv6PrefixLength in ipv6AccessConfig. To\nuse a static external IP address, it must be unused and in the same region\nas the instance's zone. If not specified, Google Cloud will automatically\nassign an external IPv6 address from the instance's subnetwork.\n</pre>\n\n<code>optional string external_ipv6 = 532703707;</code>\n\n@return The externalIpv6.",
     :setter-doc
       "<pre>\nApplies to ipv6AccessConfigs only.\nThe first IPv6 address of the external IPv6 range associated\nwith this instance, prefix length is stored inexternalIpv6PrefixLength in ipv6AccessConfig. To\nuse a static external IP address, it must be unused and in the same region\nas the instance's zone. If not specified, Google Cloud will automatically\nassign an external IPv6 address from the instance's subnetwork.\n</pre>\n\n<code>optional string external_ipv6 = 532703707;</code>\n\n@param value The externalIpv6 to set.\n@return This builder for chaining."}
    [:string {:gen/max 1}]]
   [:externalIpv6PrefixLength
    {:optional true,
     :getter-doc
       "<pre>\nApplies to ipv6AccessConfigs only. The prefix length of the\nexternal IPv6 range.\n</pre>\n\n<code>optional int32 external_ipv6_prefix_length = 425672143;</code>\n\n@return The externalIpv6PrefixLength.",
     :setter-doc
       "<pre>\nApplies to ipv6AccessConfigs only. The prefix length of the\nexternal IPv6 range.\n</pre>\n\n<code>optional int32 external_ipv6_prefix_length = 425672143;</code>\n\n@param value The externalIpv6PrefixLength to set.\n@return This builder for chaining."}
    :i32]
   [:ipCollection
    {:optional true,
     :getter-doc
       "<pre>\nReference to the source of external IPv4 addresses,\nlike a PublicDelegatedPrefix (PDP) for BYOIP.\nThe PDP must support enhanced IPv4 allocations.\n\nUse one of the following formats to specify a PDP when allocating an\nexternal IPv4 address using BYOIP.\n\n-\nFull resource URL, as inhttps://www.googleapis.com/compute/v1/projects/projectId/regions/region/publicDelegatedPrefixes/pdp-name\n-\nPartial URL, as in\n\n\n- projects/projectId/regions/region/publicDelegatedPrefixes/pdp-name\n- regions/region/publicDelegatedPrefixes/pdp-name\n</pre>\n\n<code>optional string ip_collection = 176818358;</code>\n\n@return The ipCollection.",
     :setter-doc
       "<pre>\nReference to the source of external IPv4 addresses,\nlike a PublicDelegatedPrefix (PDP) for BYOIP.\nThe PDP must support enhanced IPv4 allocations.\n\nUse one of the following formats to specify a PDP when allocating an\nexternal IPv4 address using BYOIP.\n\n-\nFull resource URL, as inhttps://www.googleapis.com/compute/v1/projects/projectId/regions/region/publicDelegatedPrefixes/pdp-name\n-\nPartial URL, as in\n\n\n- projects/projectId/regions/region/publicDelegatedPrefixes/pdp-name\n- regions/region/publicDelegatedPrefixes/pdp-name\n</pre>\n\n<code>optional string ip_collection = 176818358;</code>\n\n@param value The ipCollection to set.\n@return This builder for chaining."}
    [:string {:gen/max 1}]]
   [:kind
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. [Output Only] Type of the resource. Alwayscompute#accessConfig for access configs.\n</pre>\n\n<code>optional string kind = 3292052;</code>\n\n@return The kind."}
    [:string {:gen/max 1}]]
   [:name
    {:optional true,
     :getter-doc
       "<pre>\nThe name of this access configuration. In accessConfigs\n(IPv4), the default and recommended name is External NAT, but\nyou can use any arbitrary string, such as My external IP orNetwork Access. In ipv6AccessConfigs, the\nrecommend name is External IPv6.\n</pre>\n\n<code>optional string name = 3373707;</code>\n\n@return The name.",
     :setter-doc
       "<pre>\nThe name of this access configuration. In accessConfigs\n(IPv4), the default and recommended name is External NAT, but\nyou can use any arbitrary string, such as My external IP orNetwork Access. In ipv6AccessConfigs, the\nrecommend name is External IPv6.\n</pre>\n\n<code>optional string name = 3373707;</code>\n\n@param value The name to set.\n@return This builder for chaining."}
    [:string {:gen/max 1}]]
   [:natIP
    {:optional true,
     :getter-doc
       "<pre>\nApplies to accessConfigs (IPv4) only. Anexternal IP\naddress associated with this instance. Specify an unused static\nexternal IP address available to the project or leave this field undefined\nto use an IP from a shared ephemeral IP address pool. If you specify a\nstatic external IP address, it must live in the same region as the zone of\nthe instance.\n</pre>\n\n<code>optional string nat_i_p = 117634556;</code>\n\n@return The natIP.",
     :setter-doc
       "<pre>\nApplies to accessConfigs (IPv4) only. Anexternal IP\naddress associated with this instance. Specify an unused static\nexternal IP address available to the project or leave this field undefined\nto use an IP from a shared ephemeral IP address pool. If you specify a\nstatic external IP address, it must live in the same region as the zone of\nthe instance.\n</pre>\n\n<code>optional string nat_i_p = 117634556;</code>\n\n@param value The natIP to set.\n@return This builder for chaining."}
    [:string {:gen/max 1}]]
   [:networkTier
    {:optional true,
     :getter-doc
       "<pre>\nThis signifies the networking tier used for configuring this access\nconfiguration and can only take the following values: PREMIUM,STANDARD.\n\nIf an AccessConfig is specified without a valid external IP address, an\nephemeral IP will be created with this networkTier.\n\nIf an AccessConfig with a valid external IP address is specified, it must\nmatch that of the networkTier associated with the Address resource owning\nthat IP.\nCheck the NetworkTier enum for the list of possible values.\n</pre>\n\n<code>optional string network_tier = 517397843;</code>\n\n@return The networkTier.",
     :setter-doc
       "<pre>\nThis signifies the networking tier used for configuring this access\nconfiguration and can only take the following values: PREMIUM,STANDARD.\n\nIf an AccessConfig is specified without a valid external IP address, an\nephemeral IP will be created with this networkTier.\n\nIf an AccessConfig with a valid external IP address is specified, it must\nmatch that of the networkTier associated with the Address resource owning\nthat IP.\nCheck the NetworkTier enum for the list of possible values.\n</pre>\n\n<code>optional string network_tier = 517397843;</code>\n\n@param value The networkTier to set.\n@return This builder for chaining."}
    [:string {:gen/max 1}]]
   [:publicPtrDomainName
    {:optional true,
     :getter-doc
       "<pre>\nThe DNS domain name for the public PTR record.\n\nYou can set this field only if the `setPublicPtr` field is enabled inaccessConfig. If this field is unspecified inipv6AccessConfig, a default PTR record will be created for\nfirst IP in associated external IPv6 range.\n</pre>\n\n<code>optional string public_ptr_domain_name = 316599167;</code>\n\n@return The publicPtrDomainName.",
     :setter-doc
       "<pre>\nThe DNS domain name for the public PTR record.\n\nYou can set this field only if the `setPublicPtr` field is enabled inaccessConfig. If this field is unspecified inipv6AccessConfig, a default PTR record will be created for\nfirst IP in associated external IPv6 range.\n</pre>\n\n<code>optional string public_ptr_domain_name = 316599167;</code>\n\n@param value The publicPtrDomainName to set.\n@return This builder for chaining."}
    [:string {:gen/max 1}]]
   [:securityPolicy
    {:optional true,
     :getter-doc
       "<pre>\nThe resource URL for the security policy associated with this access\nconfig.\n</pre>\n\n<code>optional string security_policy = 171082513;</code>\n\n@return The securityPolicy.",
     :setter-doc
       "<pre>\nThe resource URL for the security policy associated with this access\nconfig.\n</pre>\n\n<code>optional string security_policy = 171082513;</code>\n\n@param value The securityPolicy to set.\n@return This builder for chaining."}
    [:string {:gen/max 1}]]
   [:setPublicPtr
    {:optional true,
     :getter-doc
       "<pre>\nSpecifies whether a public DNS 'PTR' record should be created to map the\nexternal IP address of the instance to a DNS domain name.\n\nThis field is not used in ipv6AccessConfig. A default PTR\nrecord will be created if the VM has external IPv6 range associated.\n</pre>\n\n<code>optional bool set_public_ptr = 523870229;</code>\n\n@return The setPublicPtr.",
     :setter-doc
       "<pre>\nSpecifies whether a public DNS 'PTR' record should be created to map the\nexternal IP address of the instance to a DNS domain name.\n\nThis field is not used in ipv6AccessConfig. A default PTR\nrecord will be created if the VM has external IPv6 range associated.\n</pre>\n\n<code>optional bool set_public_ptr = 523870229;</code>\n\n@param value The setPublicPtr to set.\n@return This builder for chaining."}
    :boolean]
   [:type
    {:optional true,
     :getter-doc
       "<pre>\nThe type of configuration. In accessConfigs (IPv4), the\ndefault and only option is ONE_TO_ONE_NAT. Inipv6AccessConfigs, the default and only option isDIRECT_IPV6.\nCheck the Type enum for the list of possible values.\n</pre>\n\n<code>optional string type = 3575610;</code>\n\n@return The type.",
     :setter-doc
       "<pre>\nThe type of configuration. In accessConfigs (IPv4), the\ndefault and only option is ONE_TO_ONE_NAT. Inipv6AccessConfigs, the default and only option isDIRECT_IPV6.\nCheck the Type enum for the list of possible values.\n</pre>\n\n<code>optional string type = 3575610;</code>\n\n@param value The type to set.\n@return This builder for chaining."}
    [:string {:gen/max 1}]]])

(global/include-registry! "gcp.compute.v1.AccessConfig"
                          {:gcp.compute.v1/AccessConfig schema,
                           :gcp.compute.v1/AccessConfig.NetworkTier
                             NetworkTier-schema,
                           :gcp.compute.v1/AccessConfig.Type Type-schema})