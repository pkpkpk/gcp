;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.compute.v1.FirewallPolicyRule
  {:doc
     "<pre>\nRepresents a rule that describes one or more match conditions along with\nthe action to be taken when traffic matches this condition (allow or deny).\n</pre>\n\nProtobuf type {@code google.cloud.compute.v1.FirewallPolicyRule}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.compute.v1.FirewallPolicyRule"
   :gcp.dev/certification
     {:base-seed 1798810097582
      :manifest "0d7d1630-c692-5ac3-a86c-a90a31a782c7"
      :passed-stages
        {:smoke 1798810097582 :standard 1798810097583 :stress 1798810097584}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T13:28:17.632655581Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get int let mapv seq some? when])
  (:require
    [gcp.compute.v1.FirewallPolicyRuleMatcher :as FirewallPolicyRuleMatcher]
    [gcp.compute.v1.FirewallPolicyRuleSecureTag :as FirewallPolicyRuleSecureTag]
    [gcp.foreign.com.google.protobuf :as protobuf]
    [gcp.global :as global])
  (:import [com.google.cloud.compute.v1 FirewallPolicyRule
            FirewallPolicyRule$Builder FirewallPolicyRule$Direction
            FirewallPolicyRule$TargetType]
           [com.google.protobuf ProtocolStringList]))

(declare from-edn
         to-edn
         Direction-from-edn
         Direction-to-edn
         TargetType-from-edn
         TargetType-to-edn)

(def Direction-schema
  [:enum
   {:closed true,
    :doc
      "<pre>\nThe direction in which this rule applies.\n</pre>\n\nProtobuf enum {@code google.cloud.compute.v1.FirewallPolicyRule.Direction}",
    :gcp/category :nested/enum,
    :gcp/key :gcp.compute.v1/FirewallPolicyRule.Direction} "UNDEFINED_DIRECTION"
   "EGRESS" "INGRESS"])

(def TargetType-schema
  [:enum
   {:closed true,
    :doc
      "<pre>\nTarget types of the firewall policy rule.\nDefault value is INSTANCES.\n</pre>\n\nProtobuf enum {@code google.cloud.compute.v1.FirewallPolicyRule.TargetType}",
    :gcp/category :nested/enum,
    :gcp/key :gcp.compute.v1/FirewallPolicyRule.TargetType}
   "UNDEFINED_TARGET_TYPE" "INSTANCES" "INTERNAL_MANAGED_LB"])

(defn ^FirewallPolicyRule from-edn
  [arg]
  (global/strict! :gcp.compute.v1/FirewallPolicyRule arg :from-edn)
  (let [builder (FirewallPolicyRule/newBuilder)]
    (when (some? (get arg :action)) (.setAction builder (get arg :action)))
    (when (some? (get arg :description))
      (.setDescription builder (get arg :description)))
    (when (some? (get arg :direction))
      (.setDirection builder (get arg :direction)))
    (when (some? (get arg :disabled))
      (.setDisabled builder (get arg :disabled)))
    (when (some? (get arg :enableLogging))
      (.setEnableLogging builder (get arg :enableLogging)))
    (when (some? (get arg :kind)) (.setKind builder (get arg :kind)))
    (when (some? (get arg :match))
      (.setMatch builder (FirewallPolicyRuleMatcher/from-edn (get arg :match))))
    (when (some? (get arg :priority))
      (.setPriority builder (int (get arg :priority))))
    (when (some? (get arg :ruleName))
      (.setRuleName builder (get arg :ruleName)))
    (when (some? (get arg :ruleTupleCount))
      (.setRuleTupleCount builder (int (get arg :ruleTupleCount))))
    (when (some? (get arg :securityProfileGroup))
      (.setSecurityProfileGroup builder (get arg :securityProfileGroup)))
    (when (seq (get arg :targetForwardingRules))
      (.addAllTargetForwardingRules builder
                                    (seq (get arg :targetForwardingRules))))
    (when (seq (get arg :targetResources))
      (.addAllTargetResources builder (seq (get arg :targetResources))))
    (when (seq (get arg :targetSecureTags))
      (.addAllTargetSecureTags builder
                               (mapv FirewallPolicyRuleSecureTag/from-edn
                                 (get arg :targetSecureTags))))
    (when (seq (get arg :targetServiceAccounts))
      (.addAllTargetServiceAccounts builder
                                    (seq (get arg :targetServiceAccounts))))
    (when (some? (get arg :targetType))
      (.setTargetType builder (get arg :targetType)))
    (when (some? (get arg :tlsInspect))
      (.setTlsInspect builder (get arg :tlsInspect)))
    (.build builder)))

(defn to-edn
  [^FirewallPolicyRule arg]
  (when arg
    (let [res (cond-> {}
                (.hasAction arg) (assoc :action (.getAction arg))
                (.hasDescription arg) (assoc :description (.getDescription arg))
                (.hasDirection arg) (assoc :direction (.getDirection arg))
                (.hasDisabled arg) (assoc :disabled (.getDisabled arg))
                (.hasEnableLogging arg) (assoc :enableLogging
                                          (.getEnableLogging arg))
                (.hasKind arg) (assoc :kind (.getKind arg))
                (.hasMatch arg) (assoc :match
                                  (FirewallPolicyRuleMatcher/to-edn (.getMatch
                                                                      arg)))
                (.hasPriority arg) (assoc :priority (.getPriority arg))
                (.hasRuleName arg) (assoc :ruleName (.getRuleName arg))
                (.hasRuleTupleCount arg) (assoc :ruleTupleCount
                                           (.getRuleTupleCount arg))
                (.hasSecurityProfileGroup arg) (assoc :securityProfileGroup
                                                 (.getSecurityProfileGroup arg))
                (seq (.getTargetForwardingRulesList arg))
                  (assoc :targetForwardingRules
                    (protobuf/ProtocolStringList-to-edn
                      (.getTargetForwardingRulesList arg)))
                (seq (.getTargetResourcesList arg))
                  (assoc :targetResources
                    (protobuf/ProtocolStringList-to-edn (.getTargetResourcesList
                                                          arg)))
                (seq (.getTargetSecureTagsList arg))
                  (assoc :targetSecureTags
                    (mapv FirewallPolicyRuleSecureTag/to-edn
                      (.getTargetSecureTagsList arg)))
                (seq (.getTargetServiceAccountsList arg))
                  (assoc :targetServiceAccounts
                    (protobuf/ProtocolStringList-to-edn
                      (.getTargetServiceAccountsList arg)))
                (.hasTargetType arg) (assoc :targetType (.getTargetType arg))
                (.hasTlsInspect arg) (assoc :tlsInspect (.getTlsInspect arg)))]
      (global/strict! :gcp.compute.v1/FirewallPolicyRule res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nRepresents a rule that describes one or more match conditions along with\nthe action to be taken when traffic matches this condition (allow or deny).\n</pre>\n\nProtobuf type {@code google.cloud.compute.v1.FirewallPolicyRule}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.compute.v1/FirewallPolicyRule}
   [:action
    {:optional true,
     :getter-doc
       "<pre>\nThe Action to perform when the client connection triggers the rule.\nValid actions for firewall rules are: \"allow\", \"deny\",\n\"apply_security_profile_group\" and \"goto_next\" (\n\"apply_security_profile_group\" can be specified only for global\nnetwork firewall policies or hierarchical firewall policies).\nValid actions for packet mirroring rules are: \"mirror\", \"do_not_mirror\"\nand \"goto_next\".\n</pre>\n\n<code>optional string action = 187661878;</code>\n\n@return The action.",
     :setter-doc
       "<pre>\nThe Action to perform when the client connection triggers the rule.\nValid actions for firewall rules are: \"allow\", \"deny\",\n\"apply_security_profile_group\" and \"goto_next\" (\n\"apply_security_profile_group\" can be specified only for global\nnetwork firewall policies or hierarchical firewall policies).\nValid actions for packet mirroring rules are: \"mirror\", \"do_not_mirror\"\nand \"goto_next\".\n</pre>\n\n<code>optional string action = 187661878;</code>\n\n@param value The action to set.\n@return This builder for chaining."}
    [:string {:gen/max 1}]]
   [:description
    {:optional true,
     :getter-doc
       "<pre>\nAn optional description for this resource.\n</pre>\n\n<code>optional string description = 422937596;</code>\n\n@return The description.",
     :setter-doc
       "<pre>\nAn optional description for this resource.\n</pre>\n\n<code>optional string description = 422937596;</code>\n\n@param value The description to set.\n@return This builder for chaining."}
    [:string {:gen/max 1}]]
   [:direction
    {:optional true,
     :getter-doc
       "<pre>\nThe direction in which this rule applies.\nCheck the Direction enum for the list of possible values.\n</pre>\n\n<code>optional string direction = 111150975;</code>\n\n@return The direction.",
     :setter-doc
       "<pre>\nThe direction in which this rule applies.\nCheck the Direction enum for the list of possible values.\n</pre>\n\n<code>optional string direction = 111150975;</code>\n\n@param value The direction to set.\n@return This builder for chaining."}
    [:string {:gen/max 1}]]
   [:disabled
    {:optional true,
     :getter-doc
       "<pre>\nDenotes whether the firewall policy rule is disabled. When set to true,\nthe firewall policy rule is not enforced and traffic behaves as if it did\nnot exist. If this is unspecified, the firewall policy rule will be\nenabled.\n</pre>\n\n<code>optional bool disabled = 270940796;</code>\n\n@return The disabled.",
     :setter-doc
       "<pre>\nDenotes whether the firewall policy rule is disabled. When set to true,\nthe firewall policy rule is not enforced and traffic behaves as if it did\nnot exist. If this is unspecified, the firewall policy rule will be\nenabled.\n</pre>\n\n<code>optional bool disabled = 270940796;</code>\n\n@param value The disabled to set.\n@return This builder for chaining."}
    :boolean]
   [:enableLogging
    {:optional true,
     :getter-doc
       "<pre>\nDenotes whether to enable logging for a particular rule. If logging is\nenabled, logs will be exported to the configured export destination in\nStackdriver. Logs may be exported to BigQuery or Pub/Sub. Note: you\ncannot enable logging on \"goto_next\" rules.\n</pre>\n\n<code>optional bool enable_logging = 295396515;</code>\n\n@return The enableLogging.",
     :setter-doc
       "<pre>\nDenotes whether to enable logging for a particular rule. If logging is\nenabled, logs will be exported to the configured export destination in\nStackdriver. Logs may be exported to BigQuery or Pub/Sub. Note: you\ncannot enable logging on \"goto_next\" rules.\n</pre>\n\n<code>optional bool enable_logging = 295396515;</code>\n\n@param value The enableLogging to set.\n@return This builder for chaining."}
    :boolean]
   [:kind
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. [Output only] Type of the resource. Returnscompute#firewallPolicyRule for firewall rules andcompute#packetMirroringRule for packet mirroring rules.\n</pre>\n\n<code>optional string kind = 3292052;</code>\n\n@return The kind."}
    [:string {:gen/max 1}]]
   [:match
    {:optional true,
     :getter-doc
       "<pre>\nA match condition that incoming traffic is evaluated against.\nIf it evaluates to true, the corresponding 'action' is enforced.\n</pre>\n\n<code>optional .google.cloud.compute.v1.FirewallPolicyRuleMatcher match = 103668165;</code>\n\n@return The match.",
     :setter-doc
       "<pre>\nA match condition that incoming traffic is evaluated against.\nIf it evaluates to true, the corresponding 'action' is enforced.\n</pre>\n\n<code>optional .google.cloud.compute.v1.FirewallPolicyRuleMatcher match = 103668165;</code>"}
    :gcp.compute.v1/FirewallPolicyRuleMatcher]
   [:priority
    {:optional true,
     :getter-doc
       "<pre>\nAn integer indicating the priority of a rule in the list. The priority\nmust be a positive value between 0 and 2147483647.\nRules are evaluated from highest to lowest priority where 0 is the\nhighest priority and 2147483647 is the lowest priority.\n</pre>\n\n<code>optional int32 priority = 445151652;</code>\n\n@return The priority.",
     :setter-doc
       "<pre>\nAn integer indicating the priority of a rule in the list. The priority\nmust be a positive value between 0 and 2147483647.\nRules are evaluated from highest to lowest priority where 0 is the\nhighest priority and 2147483647 is the lowest priority.\n</pre>\n\n<code>optional int32 priority = 445151652;</code>\n\n@param value The priority to set.\n@return This builder for chaining."}
    :i32]
   [:ruleName
    {:optional true,
     :getter-doc
       "<pre>\nAn optional name for the rule. This field is not a unique identifier\nand can be updated.\n</pre>\n\n<code>optional string rule_name = 55286254;</code>\n\n@return The ruleName.",
     :setter-doc
       "<pre>\nAn optional name for the rule. This field is not a unique identifier\nand can be updated.\n</pre>\n\n<code>optional string rule_name = 55286254;</code>\n\n@param value The ruleName to set.\n@return This builder for chaining."}
    [:string {:gen/max 1}]]
   [:ruleTupleCount
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. [Output Only] Calculation of the complexity of a single firewall policy\nrule.\n</pre>\n\n<code>optional int32 rule_tuple_count = 388342037;</code>\n\n@return The ruleTupleCount."}
    :i32]
   [:securityProfileGroup
    {:optional true,
     :getter-doc
       "<pre>\nA fully-qualified URL of a SecurityProfileGroup resource instance.\nExample:\nhttps://networksecurity.googleapis.com/v1/projects/{project}/locations/{location}/securityProfileGroups/my-security-profile-group\nMust be specified if action is one of 'apply_security_profile_group' or\n'mirror'. Cannot be specified for other actions. Can be specified only\nfor global network firewall policies or hierarchical firewall policies.\n</pre>\n\n<code>optional string security_profile_group = 207411626;</code>\n\n@return The securityProfileGroup.",
     :setter-doc
       "<pre>\nA fully-qualified URL of a SecurityProfileGroup resource instance.\nExample:\nhttps://networksecurity.googleapis.com/v1/projects/{project}/locations/{location}/securityProfileGroups/my-security-profile-group\nMust be specified if action is one of 'apply_security_profile_group' or\n'mirror'. Cannot be specified for other actions. Can be specified only\nfor global network firewall policies or hierarchical firewall policies.\n</pre>\n\n<code>optional string security_profile_group = 207411626;</code>\n\n@param value The securityProfileGroup to set.\n@return This builder for chaining."}
    [:string {:gen/max 1}]]
   [:targetForwardingRules
    {:optional true,
     :getter-doc
       "<pre>\nA list of forwarding rules to which this rule applies.\nThis field allows you to control which load balancers get this rule.\nFor example, the following are valid values:\n\n\n- https://www.googleapis.com/compute/v1/projects/project/global/forwardingRules/forwardingRule\n- https://www.googleapis.com/compute/v1/projects/project/regions/region/forwardingRules/forwardingRule\n- projects/project/global/\nforwardingRules/forwardingRule\n- projects/project/regions/region/forwardingRules/\nforwardingRule\n</pre>\n\n<code>repeated string target_forwarding_rules = 495923747;</code>\n\n@return A list containing the targetForwardingRules.",
     :setter-doc
       "<pre>\nA list of forwarding rules to which this rule applies.\nThis field allows you to control which load balancers get this rule.\nFor example, the following are valid values:\n\n\n- https://www.googleapis.com/compute/v1/projects/project/global/forwardingRules/forwardingRule\n- https://www.googleapis.com/compute/v1/projects/project/regions/region/forwardingRules/forwardingRule\n- projects/project/global/\nforwardingRules/forwardingRule\n- projects/project/regions/region/forwardingRules/\nforwardingRule\n</pre>\n\n<code>repeated string target_forwarding_rules = 495923747;</code>\n\n@param values The targetForwardingRules to add.\n@return This builder for chaining."}
    :gcp.foreign.com.google.protobuf/ProtocolStringList]
   [:targetResources
    {:optional true,
     :getter-doc
       "<pre>\nA list of network resource URLs to which this rule applies.  This field\nallows you to control which network's VMs get this rule.  If this field\nis left blank, all VMs within the organization will receive the rule.\n</pre>\n\n<code>repeated string target_resources = 528230647;</code>\n\n@return A list containing the targetResources.",
     :setter-doc
       "<pre>\nA list of network resource URLs to which this rule applies.  This field\nallows you to control which network's VMs get this rule.  If this field\nis left blank, all VMs within the organization will receive the rule.\n</pre>\n\n<code>repeated string target_resources = 528230647;</code>\n\n@param values The targetResources to add.\n@return This builder for chaining."}
    :gcp.foreign.com.google.protobuf/ProtocolStringList]
   [:targetSecureTags
    {:optional true,
     :getter-doc
       "<pre>\nA list of secure tags that controls which instances the firewall rule\napplies to. If targetSecureTag are specified, then the\nfirewall rule applies only to instances in the VPC network that have one\nof those EFFECTIVE secure tags, if all the target_secure_tag are in\nINEFFECTIVE state, then this rule will be ignored.targetSecureTag may not be set at the same time astargetServiceAccounts.\nIf neither targetServiceAccounts nortargetSecureTag are specified, the firewall rule applies\nto all instances on the specified network.\nMaximum number of target label tags allowed is 256.\n</pre>\n\n<code>\nrepeated .google.cloud.compute.v1.FirewallPolicyRuleSecureTag target_secure_tags = 468132403;\n</code>",
     :setter-doc
       "<pre>\nA list of secure tags that controls which instances the firewall rule\napplies to. If targetSecureTag are specified, then the\nfirewall rule applies only to instances in the VPC network that have one\nof those EFFECTIVE secure tags, if all the target_secure_tag are in\nINEFFECTIVE state, then this rule will be ignored.targetSecureTag may not be set at the same time astargetServiceAccounts.\nIf neither targetServiceAccounts nortargetSecureTag are specified, the firewall rule applies\nto all instances on the specified network.\nMaximum number of target label tags allowed is 256.\n</pre>\n\n<code>\nrepeated .google.cloud.compute.v1.FirewallPolicyRuleSecureTag target_secure_tags = 468132403;\n</code>"}
    [:sequential {:min 1, :gen/max 2}
     :gcp.compute.v1/FirewallPolicyRuleSecureTag]]
   [:targetServiceAccounts
    {:optional true,
     :getter-doc
       "<pre>\nA list of service accounts indicating the sets of instances that are\napplied with this rule.\n</pre>\n\n<code>repeated string target_service_accounts = 457639710;</code>\n\n@return A list containing the targetServiceAccounts.",
     :setter-doc
       "<pre>\nA list of service accounts indicating the sets of instances that are\napplied with this rule.\n</pre>\n\n<code>repeated string target_service_accounts = 457639710;</code>\n\n@param values The targetServiceAccounts to add.\n@return This builder for chaining."}
    :gcp.foreign.com.google.protobuf/ProtocolStringList]
   [:targetType
    {:optional true,
     :getter-doc
       "<pre>\nTarget types of the firewall policy rule.\nDefault value is INSTANCES.\nCheck the TargetType enum for the list of possible values.\n</pre>\n\n<code>optional string target_type = 62925096;</code>\n\n@return The targetType.",
     :setter-doc
       "<pre>\nTarget types of the firewall policy rule.\nDefault value is INSTANCES.\nCheck the TargetType enum for the list of possible values.\n</pre>\n\n<code>optional string target_type = 62925096;</code>\n\n@param value The targetType to set.\n@return This builder for chaining."}
    [:string {:gen/max 1}]]
   [:tlsInspect
    {:optional true,
     :getter-doc
       "<pre>\nBoolean flag indicating if the traffic should be TLS decrypted.\nCan be set only if action = 'apply_security_profile_group' and cannot\nbe set for other actions.\n</pre>\n\n<code>optional bool tls_inspect = 43425488;</code>\n\n@return The tlsInspect.",
     :setter-doc
       "<pre>\nBoolean flag indicating if the traffic should be TLS decrypted.\nCan be set only if action = 'apply_security_profile_group' and cannot\nbe set for other actions.\n</pre>\n\n<code>optional bool tls_inspect = 43425488;</code>\n\n@param value The tlsInspect to set.\n@return This builder for chaining."}
    :boolean]])

(global/include-registry!
  "gcp.compute.v1.FirewallPolicyRule"
  {:gcp.compute.v1/FirewallPolicyRule schema,
   :gcp.compute.v1/FirewallPolicyRule.Direction Direction-schema,
   :gcp.compute.v1/FirewallPolicyRule.TargetType TargetType-schema})