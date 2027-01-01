;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.compute.v1.Firewall
  {:doc
     "<pre>\nRepresents a Firewall Rule resource.\n\nFirewall rules allow or deny ingress traffic to, and egress traffic from your\ninstances. For more information, readFirewall rules.\n</pre>\n\nProtobuf type {@code google.cloud.compute.v1.Firewall}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.compute.v1.Firewall"
   :gcp.dev/certification
     {:base-seed 1798810103466
      :manifest "0d7d1630-c692-5ac3-a86c-a90a31a782c7"
      :passed-stages
        {:smoke 1798810103466 :standard 1798810103467 :stress 1798810103468}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T13:28:23.510630453Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get int let long mapv seq some?
                   when])
  (:require [gcp.compute.v1.Allowed :as Allowed]
            [gcp.compute.v1.Denied :as Denied]
            [gcp.compute.v1.FirewallLogConfig :as FirewallLogConfig]
            [gcp.compute.v1.FirewallParams :as FirewallParams]
            [gcp.foreign.com.google.protobuf :as protobuf]
            [gcp.global :as global])
  (:import [com.google.cloud.compute.v1 Firewall Firewall$Builder
            Firewall$Direction]
           [com.google.protobuf ProtocolStringList]))

(declare from-edn to-edn Direction-from-edn Direction-to-edn)

(def Direction-schema
  [:enum
   {:closed true,
    :doc
      "<pre>\nDirection of traffic to which this firewall applies, either `INGRESS` or\n`EGRESS`. The default is `INGRESS`. For `EGRESS` traffic, you cannot\nspecify the sourceTags fields.\n</pre>\n\nProtobuf enum {@code google.cloud.compute.v1.Firewall.Direction}",
    :gcp/category :nested/enum,
    :gcp/key :gcp.compute.v1/Firewall.Direction} "UNDEFINED_DIRECTION" "EGRESS"
   "INGRESS"])

(defn ^Firewall from-edn
  [arg]
  (global/strict! :gcp.compute.v1/Firewall arg :from-edn)
  (let [builder (Firewall/newBuilder)]
    (when (seq (get arg :allowed))
      (.addAllAllowed builder (mapv Allowed/from-edn (get arg :allowed))))
    (when (some? (get arg :creationTimestamp))
      (.setCreationTimestamp builder (get arg :creationTimestamp)))
    (when (seq (get arg :denied))
      (.addAllDenied builder (mapv Denied/from-edn (get arg :denied))))
    (when (some? (get arg :description))
      (.setDescription builder (get arg :description)))
    (when (seq (get arg :destinationRanges))
      (.addAllDestinationRanges builder (seq (get arg :destinationRanges))))
    (when (some? (get arg :direction))
      (.setDirection builder (get arg :direction)))
    (when (some? (get arg :disabled))
      (.setDisabled builder (get arg :disabled)))
    (when (some? (get arg :id)) (.setId builder (long (get arg :id))))
    (when (some? (get arg :kind)) (.setKind builder (get arg :kind)))
    (when (some? (get arg :logConfig))
      (.setLogConfig builder (FirewallLogConfig/from-edn (get arg :logConfig))))
    (when (some? (get arg :name)) (.setName builder (get arg :name)))
    (when (some? (get arg :network)) (.setNetwork builder (get arg :network)))
    (when (some? (get arg :owed))
      (.addAllowed builder (Allowed/from-edn (get arg :owed))))
    (when (some? (get arg :params))
      (.setParams builder (FirewallParams/from-edn (get arg :params))))
    (when (some? (get arg :priority))
      (.setPriority builder (int (get arg :priority))))
    (when (some? (get arg :selfLink))
      (.setSelfLink builder (get arg :selfLink)))
    (when (seq (get arg :sourceRanges))
      (.addAllSourceRanges builder (seq (get arg :sourceRanges))))
    (when (seq (get arg :sourceServiceAccounts))
      (.addAllSourceServiceAccounts builder
                                    (seq (get arg :sourceServiceAccounts))))
    (when (seq (get arg :sourceTags))
      (.addAllSourceTags builder (seq (get arg :sourceTags))))
    (when (seq (get arg :targetServiceAccounts))
      (.addAllTargetServiceAccounts builder
                                    (seq (get arg :targetServiceAccounts))))
    (when (seq (get arg :targetTags))
      (.addAllTargetTags builder (seq (get arg :targetTags))))
    (.build builder)))

(defn to-edn
  [^Firewall arg]
  (when arg
    (let [res (cond-> {}
                (seq (.getAllowedList arg))
                  (assoc :allowed (mapv Allowed/to-edn (.getAllowedList arg)))
                (.hasCreationTimestamp arg) (assoc :creationTimestamp
                                              (.getCreationTimestamp arg))
                (seq (.getDeniedList arg))
                  (assoc :denied (mapv Denied/to-edn (.getDeniedList arg)))
                (.hasDescription arg) (assoc :description (.getDescription arg))
                (seq (.getDestinationRangesList arg))
                  (assoc :destinationRanges
                    (protobuf/ProtocolStringList-to-edn
                      (.getDestinationRangesList arg)))
                (.hasDirection arg) (assoc :direction (.getDirection arg))
                (.hasDisabled arg) (assoc :disabled (.getDisabled arg))
                (.hasId arg) (assoc :id (.getId arg))
                (.hasKind arg) (assoc :kind (.getKind arg))
                (.hasLogConfig arg) (assoc :logConfig
                                      (FirewallLogConfig/to-edn (.getLogConfig
                                                                  arg)))
                (.hasName arg) (assoc :name (.getName arg))
                (.hasNetwork arg) (assoc :network (.getNetwork arg))
                (.hasParams arg) (assoc :params
                                   (FirewallParams/to-edn (.getParams arg)))
                (.hasPriority arg) (assoc :priority (.getPriority arg))
                (.hasSelfLink arg) (assoc :selfLink (.getSelfLink arg))
                (seq (.getSourceRangesList arg))
                  (assoc :sourceRanges
                    (protobuf/ProtocolStringList-to-edn (.getSourceRangesList
                                                          arg)))
                (seq (.getSourceServiceAccountsList arg))
                  (assoc :sourceServiceAccounts
                    (protobuf/ProtocolStringList-to-edn
                      (.getSourceServiceAccountsList arg)))
                (seq (.getSourceTagsList arg))
                  (assoc :sourceTags
                    (protobuf/ProtocolStringList-to-edn (.getSourceTagsList
                                                          arg)))
                (seq (.getTargetServiceAccountsList arg))
                  (assoc :targetServiceAccounts
                    (protobuf/ProtocolStringList-to-edn
                      (.getTargetServiceAccountsList arg)))
                (seq (.getTargetTagsList arg))
                  (assoc :targetTags
                    (protobuf/ProtocolStringList-to-edn (.getTargetTagsList
                                                          arg))))]
      (global/strict! :gcp.compute.v1/Firewall res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nRepresents a Firewall Rule resource.\n\nFirewall rules allow or deny ingress traffic to, and egress traffic from your\ninstances. For more information, readFirewall rules.\n</pre>\n\nProtobuf type {@code google.cloud.compute.v1.Firewall}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.compute.v1/Firewall}
   [:allowed
    {:optional true,
     :getter-doc
       "<pre>\nThe list of ALLOW rules specified by this firewall. Each rule specifies a\nprotocol and port-range tuple that describes a permitted connection.\n</pre>\n\n<code>repeated .google.cloud.compute.v1.Allowed allowed = 162398632;</code>",
     :setter-doc
       "<pre>\nThe list of ALLOW rules specified by this firewall. Each rule specifies a\nprotocol and port-range tuple that describes a permitted connection.\n</pre>\n\n<code>repeated .google.cloud.compute.v1.Allowed allowed = 162398632;</code>"}
    [:sequential {:min 1, :gen/max 2} :gcp.compute.v1/Allowed]]
   [:creationTimestamp
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. [Output Only] Creation timestamp inRFC3339\ntext format.\n</pre>\n\n<code>optional string creation_timestamp = 30525366;</code>\n\n@return The creationTimestamp."}
    [:string {:gen/max 1}]]
   [:denied
    {:optional true,
     :getter-doc
       "<pre>\nThe list of DENY rules specified by this firewall. Each rule specifies a\nprotocol and port-range tuple that describes a denied connection.\n</pre>\n\n<code>repeated .google.cloud.compute.v1.Denied denied = 275217307;</code>",
     :setter-doc
       "<pre>\nThe list of DENY rules specified by this firewall. Each rule specifies a\nprotocol and port-range tuple that describes a denied connection.\n</pre>\n\n<code>repeated .google.cloud.compute.v1.Denied denied = 275217307;</code>"}
    [:sequential {:min 1, :gen/max 2} :gcp.compute.v1/Denied]]
   [:description
    {:optional true,
     :getter-doc
       "<pre>\nAn optional description of this resource. Provide this field when you\ncreate the resource.\n</pre>\n\n<code>optional string description = 422937596;</code>\n\n@return The description.",
     :setter-doc
       "<pre>\nAn optional description of this resource. Provide this field when you\ncreate the resource.\n</pre>\n\n<code>optional string description = 422937596;</code>\n\n@param value The description to set.\n@return This builder for chaining."}
    [:string {:gen/max 1}]]
   [:destinationRanges
    {:optional true,
     :getter-doc
       "<pre>\nIf destination ranges are specified, the firewall rule applies only to\ntraffic that has destination IP address in these ranges. These ranges must\nbe expressed inCIDR format. Both IPv4 and IPv6 are supported.\n</pre>\n\n<code>repeated string destination_ranges = 305699879;</code>\n\n@return A list containing the destinationRanges.",
     :setter-doc
       "<pre>\nIf destination ranges are specified, the firewall rule applies only to\ntraffic that has destination IP address in these ranges. These ranges must\nbe expressed inCIDR format. Both IPv4 and IPv6 are supported.\n</pre>\n\n<code>repeated string destination_ranges = 305699879;</code>\n\n@param values The destinationRanges to add.\n@return This builder for chaining."}
    :gcp.foreign.com.google.protobuf/ProtocolStringList]
   [:direction
    {:optional true,
     :getter-doc
       "<pre>\nDirection of traffic to which this firewall applies, either `INGRESS` or\n`EGRESS`. The default is `INGRESS`. For `EGRESS` traffic, you cannot\nspecify the sourceTags fields.\nCheck the Direction enum for the list of possible values.\n</pre>\n\n<code>optional string direction = 111150975;</code>\n\n@return The direction.",
     :setter-doc
       "<pre>\nDirection of traffic to which this firewall applies, either `INGRESS` or\n`EGRESS`. The default is `INGRESS`. For `EGRESS` traffic, you cannot\nspecify the sourceTags fields.\nCheck the Direction enum for the list of possible values.\n</pre>\n\n<code>optional string direction = 111150975;</code>\n\n@param value The direction to set.\n@return This builder for chaining."}
    [:string {:gen/max 1}]]
   [:disabled
    {:optional true,
     :getter-doc
       "<pre>\nDenotes whether the firewall rule is disabled. When set to true, the\nfirewall rule is not enforced and the network behaves as if it did not\nexist. If this is unspecified, the firewall rule will be enabled.\n</pre>\n\n<code>optional bool disabled = 270940796;</code>\n\n@return The disabled.",
     :setter-doc
       "<pre>\nDenotes whether the firewall rule is disabled. When set to true, the\nfirewall rule is not enforced and the network behaves as if it did not\nexist. If this is unspecified, the firewall rule will be enabled.\n</pre>\n\n<code>optional bool disabled = 270940796;</code>\n\n@param value The disabled to set.\n@return This builder for chaining."}
    :boolean]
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
       "<pre>\nOutput only. [Output Only] Type of the resource. Always compute#firewall\nfor firewall rules.\n</pre>\n\n<code>optional string kind = 3292052;</code>\n\n@return The kind."}
    [:string {:gen/max 1}]]
   [:logConfig
    {:optional true,
     :getter-doc
       "<pre>\nThis field denotes the logging options for a particular firewall rule. If\nlogging is enabled, logs will be exported to Cloud Logging.\n</pre>\n\n<code>optional .google.cloud.compute.v1.FirewallLogConfig log_config = 351299741;</code>\n\n@return The logConfig.",
     :setter-doc
       "<pre>\nThis field denotes the logging options for a particular firewall rule. If\nlogging is enabled, logs will be exported to Cloud Logging.\n</pre>\n\n<code>optional .google.cloud.compute.v1.FirewallLogConfig log_config = 351299741;</code>"}
    :gcp.compute.v1/FirewallLogConfig]
   [:name
    {:optional true,
     :getter-doc
       "<pre>\nName of the resource; provided by the client when the resource is created.\nThe name must be 1-63 characters long, and comply withRFC1035.\nSpecifically, the name must be 1-63 characters long and match the regular\nexpression `[a-z]([-a-z0-9]*[a-z0-9])?`. The first character\nmust be a lowercase letter, and all following characters (except for the\nlast character) must be a dash, lowercase letter, or digit. The last\ncharacter must be a lowercase letter or digit.\n</pre>\n\n<code>optional string name = 3373707;</code>\n\n@return The name.",
     :setter-doc
       "<pre>\nName of the resource; provided by the client when the resource is created.\nThe name must be 1-63 characters long, and comply withRFC1035.\nSpecifically, the name must be 1-63 characters long and match the regular\nexpression `[a-z]([-a-z0-9]*[a-z0-9])?`. The first character\nmust be a lowercase letter, and all following characters (except for the\nlast character) must be a dash, lowercase letter, or digit. The last\ncharacter must be a lowercase letter or digit.\n</pre>\n\n<code>optional string name = 3373707;</code>\n\n@param value The name to set.\n@return This builder for chaining."}
    [:string {:gen/max 1}]]
   [:network
    {:optional true,
     :getter-doc
       "<pre>\nURL of the network resource for this firewall rule. If not\nspecified when creating a firewall rule, the default network\nis used:\n\nglobal/networks/default\n\nIf you choose to specify this field, you can specify the network as a full\nor partial URL. For example, the following are all valid URLs:\n\n-\nhttps://www.googleapis.com/compute/v1/projects/myproject/global/networks/my-network\n- projects/myproject/global/networks/my-network\n- global/networks/default\n</pre>\n\n<code>optional string network = 232872494;</code>\n\n@return The network.",
     :setter-doc
       "<pre>\nURL of the network resource for this firewall rule. If not\nspecified when creating a firewall rule, the default network\nis used:\n\nglobal/networks/default\n\nIf you choose to specify this field, you can specify the network as a full\nor partial URL. For example, the following are all valid URLs:\n\n-\nhttps://www.googleapis.com/compute/v1/projects/myproject/global/networks/my-network\n- projects/myproject/global/networks/my-network\n- global/networks/default\n</pre>\n\n<code>optional string network = 232872494;</code>\n\n@param value The network to set.\n@return This builder for chaining."}
    [:string {:gen/max 1}]]
   [:params
    {:optional true,
     :getter-doc
       "<pre>\nInput only. [Input Only] Additional params passed with the request, but not persisted\nas part of resource payload.\n</pre>\n\n<code>optional .google.cloud.compute.v1.FirewallParams params = 78313862;</code>\n\n@return The params.",
     :setter-doc
       "<pre>\nInput only. [Input Only] Additional params passed with the request, but not persisted\nas part of resource payload.\n</pre>\n\n<code>optional .google.cloud.compute.v1.FirewallParams params = 78313862;</code>"}
    :gcp.compute.v1/FirewallParams]
   [:priority
    {:optional true,
     :getter-doc
       "<pre>\nPriority for this rule.\nThis is an integer between `0` and `65535`, both inclusive.\nThe default value is `1000`.\nRelative priorities determine which rule takes effect if multiple rules\napply. Lower values indicate higher priority. For example, a rule with\npriority `0` has higher precedence than a rule with priority `1`.\nDENY rules take precedence over ALLOW rules if they have equal priority.\nNote that VPC networks have implied\nrules with a priority of `65535`. To avoid conflicts with the implied\nrules, use a priority number less than `65535`.\n</pre>\n\n<code>optional int32 priority = 445151652;</code>\n\n@return The priority.",
     :setter-doc
       "<pre>\nPriority for this rule.\nThis is an integer between `0` and `65535`, both inclusive.\nThe default value is `1000`.\nRelative priorities determine which rule takes effect if multiple rules\napply. Lower values indicate higher priority. For example, a rule with\npriority `0` has higher precedence than a rule with priority `1`.\nDENY rules take precedence over ALLOW rules if they have equal priority.\nNote that VPC networks have implied\nrules with a priority of `65535`. To avoid conflicts with the implied\nrules, use a priority number less than `65535`.\n</pre>\n\n<code>optional int32 priority = 445151652;</code>\n\n@param value The priority to set.\n@return This builder for chaining."}
    :i32]
   [:selfLink
    {:optional true,
     :getter-doc
       "<pre>\n[Output Only] Server-defined URL for the resource.\n</pre>\n\n<code>optional string self_link = 456214797;</code>\n\n@return The selfLink.",
     :setter-doc
       "<pre>\n[Output Only] Server-defined URL for the resource.\n</pre>\n\n<code>optional string self_link = 456214797;</code>\n\n@param value The selfLink to set.\n@return This builder for chaining."}
    [:string {:gen/max 1}]]
   [:sourceRanges
    {:optional true,
     :getter-doc
       "<pre>\nIf source ranges are specified, the firewall rule applies only to traffic\nthat has a source IP address in these ranges. These ranges must be\nexpressed inCIDR format. One or both of sourceRanges\nand sourceTags may be set.\nIf both fields are set, the rule applies to traffic that has a\nsource IP address within sourceRanges OR a source IP\nfrom a resource with a matching tag listed in thesourceTags field. The connection does not need to match\nboth fields for the rule to\napply. Both IPv4 and IPv6 are supported.\n</pre>\n\n<code>repeated string source_ranges = 200097658;</code>\n\n@return A list containing the sourceRanges.",
     :setter-doc
       "<pre>\nIf source ranges are specified, the firewall rule applies only to traffic\nthat has a source IP address in these ranges. These ranges must be\nexpressed inCIDR format. One or both of sourceRanges\nand sourceTags may be set.\nIf both fields are set, the rule applies to traffic that has a\nsource IP address within sourceRanges OR a source IP\nfrom a resource with a matching tag listed in thesourceTags field. The connection does not need to match\nboth fields for the rule to\napply. Both IPv4 and IPv6 are supported.\n</pre>\n\n<code>repeated string source_ranges = 200097658;</code>\n\n@param values The sourceRanges to add.\n@return This builder for chaining."}
    :gcp.foreign.com.google.protobuf/ProtocolStringList]
   [:sourceServiceAccounts
    {:optional true,
     :getter-doc
       "<pre>\nIf source service accounts are specified, the firewall rules apply only to\ntraffic originating from an instance with a service account in this list.\nSource service accounts cannot be used to control traffic to an instance's\nexternal IP address because service accounts are associated with an\ninstance, not an IP address.sourceRanges can be set at the same time assourceServiceAccounts.\nIf both are set, the firewall applies to traffic that\nhas a source IP address within the sourceRanges OR a source\nIP that belongs to an instance with service account listed insourceServiceAccount. The connection does not need to match\nboth fields for the firewall to apply.sourceServiceAccounts cannot be used at the same time assourceTags or targetTags.\n</pre>\n\n<code>repeated string source_service_accounts = 105100756;</code>\n\n@return A list containing the sourceServiceAccounts.",
     :setter-doc
       "<pre>\nIf source service accounts are specified, the firewall rules apply only to\ntraffic originating from an instance with a service account in this list.\nSource service accounts cannot be used to control traffic to an instance's\nexternal IP address because service accounts are associated with an\ninstance, not an IP address.sourceRanges can be set at the same time assourceServiceAccounts.\nIf both are set, the firewall applies to traffic that\nhas a source IP address within the sourceRanges OR a source\nIP that belongs to an instance with service account listed insourceServiceAccount. The connection does not need to match\nboth fields for the firewall to apply.sourceServiceAccounts cannot be used at the same time assourceTags or targetTags.\n</pre>\n\n<code>repeated string source_service_accounts = 105100756;</code>\n\n@param values The sourceServiceAccounts to add.\n@return This builder for chaining."}
    :gcp.foreign.com.google.protobuf/ProtocolStringList]
   [:sourceTags
    {:optional true,
     :getter-doc
       "<pre>\nIf source tags are specified, the firewall rule applies only to traffic\nwith source IPs that match the primary network interfaces of VM instances\nthat have the tag and are in the same VPC network.\nSource tags cannot be used to control traffic to an instance's external IP\naddress, it only applies to traffic between instances in the same virtual\nnetwork. Because tags are associated with instances, not IP addresses.\nOne or both of sourceRanges and sourceTags may be\nset. If both fields are set, the firewall applies to traffic that has a\nsource IP address within sourceRanges OR a source IP from a\nresource with a matching tag listed in the sourceTags\nfield. The connection does not need to match both fields for the\nfirewall to apply.\n</pre>\n\n<code>repeated string source_tags = 452222397;</code>\n\n@return A list containing the sourceTags.",
     :setter-doc
       "<pre>\nIf source tags are specified, the firewall rule applies only to traffic\nwith source IPs that match the primary network interfaces of VM instances\nthat have the tag and are in the same VPC network.\nSource tags cannot be used to control traffic to an instance's external IP\naddress, it only applies to traffic between instances in the same virtual\nnetwork. Because tags are associated with instances, not IP addresses.\nOne or both of sourceRanges and sourceTags may be\nset. If both fields are set, the firewall applies to traffic that has a\nsource IP address within sourceRanges OR a source IP from a\nresource with a matching tag listed in the sourceTags\nfield. The connection does not need to match both fields for the\nfirewall to apply.\n</pre>\n\n<code>repeated string source_tags = 452222397;</code>\n\n@param values The sourceTags to add.\n@return This builder for chaining."}
    :gcp.foreign.com.google.protobuf/ProtocolStringList]
   [:targetServiceAccounts
    {:optional true,
     :getter-doc
       "<pre>\nA list of service accounts indicating sets of instances located in the\nnetwork that may make network connections as specified inallowed[].targetServiceAccounts cannot be used at the same time astargetTags or sourceTags.\nIf neither targetServiceAccounts nor targetTags\nare specified, the firewall rule applies to all instances on the specified\nnetwork.\n</pre>\n\n<code>repeated string target_service_accounts = 457639710;</code>\n\n@return A list containing the targetServiceAccounts.",
     :setter-doc
       "<pre>\nA list of service accounts indicating sets of instances located in the\nnetwork that may make network connections as specified inallowed[].targetServiceAccounts cannot be used at the same time astargetTags or sourceTags.\nIf neither targetServiceAccounts nor targetTags\nare specified, the firewall rule applies to all instances on the specified\nnetwork.\n</pre>\n\n<code>repeated string target_service_accounts = 457639710;</code>\n\n@param values The targetServiceAccounts to add.\n@return This builder for chaining."}
    :gcp.foreign.com.google.protobuf/ProtocolStringList]
   [:targetTags
    {:optional true,
     :getter-doc
       "<pre>\nA list of tags that controls which instances the firewall rule\napplies to. If targetTags are specified, then the firewall\nrule applies only to instances in the VPC network that have one of those\ntags. If no targetTags are specified, the firewall rule\napplies to all instances on the specified network.\n</pre>\n\n<code>repeated string target_tags = 62901767;</code>\n\n@return A list containing the targetTags.",
     :setter-doc
       "<pre>\nA list of tags that controls which instances the firewall rule\napplies to. If targetTags are specified, then the firewall\nrule applies only to instances in the VPC network that have one of those\ntags. If no targetTags are specified, the firewall rule\napplies to all instances on the specified network.\n</pre>\n\n<code>repeated string target_tags = 62901767;</code>\n\n@param values The targetTags to add.\n@return This builder for chaining."}
    :gcp.foreign.com.google.protobuf/ProtocolStringList]])

(global/include-registry! "gcp.compute.v1.Firewall"
                          {:gcp.compute.v1/Firewall schema,
                           :gcp.compute.v1/Firewall.Direction Direction-schema})