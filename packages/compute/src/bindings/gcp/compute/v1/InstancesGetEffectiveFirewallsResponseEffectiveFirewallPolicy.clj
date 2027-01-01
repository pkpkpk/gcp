;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.compute.v1.InstancesGetEffectiveFirewallsResponseEffectiveFirewallPolicy
  {:doc
     "<pre>\n</pre>\n\nProtobuf type {@code\ngoogle.cloud.compute.v1.InstancesGetEffectiveFirewallsResponseEffectiveFirewallPolicy}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn
     "com.google.cloud.compute.v1.InstancesGetEffectiveFirewallsResponseEffectiveFirewallPolicy"
   :gcp.dev/certification
     {:base-seed 1798810097674
      :manifest "0d7d1630-c692-5ac3-a86c-a90a31a782c7"
      :passed-stages
        {:smoke 1798810097674 :standard 1798810097675 :stress 1798810097676}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T13:28:17.758414478Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get int let mapv seq some? when])
  (:require [gcp.compute.v1.FirewallPolicyRule :as FirewallPolicyRule]
            [gcp.global :as global])
  (:import
    [com.google.cloud.compute.v1
     InstancesGetEffectiveFirewallsResponseEffectiveFirewallPolicy
     InstancesGetEffectiveFirewallsResponseEffectiveFirewallPolicy$Builder
     InstancesGetEffectiveFirewallsResponseEffectiveFirewallPolicy$Type]))

(declare from-edn to-edn Type-from-edn Type-to-edn)

(def Type-schema
  [:enum
   {:closed true,
    :doc
      "<pre>\nOutput only. [Output Only] The type of the firewall policy. Can be one of HIERARCHY,\nNETWORK, NETWORK_REGIONAL, SYSTEM_GLOBAL, SYSTEM_REGIONAL.\n</pre>\n\nProtobuf enum {@code\ngoogle.cloud.compute.v1.InstancesGetEffectiveFirewallsResponseEffectiveFirewallPolicy.Type}",
    :gcp/category :nested/enum,
    :gcp/key
      :gcp.compute.v1/InstancesGetEffectiveFirewallsResponseEffectiveFirewallPolicy.Type}
   "UNDEFINED_TYPE" "HIERARCHY" "NETWORK" "NETWORK_REGIONAL" "SYSTEM_GLOBAL"
   "SYSTEM_REGIONAL" "UNSPECIFIED"])

(defn
  ^InstancesGetEffectiveFirewallsResponseEffectiveFirewallPolicy from-edn
  [arg]
  (global/strict!
    :gcp.compute.v1/InstancesGetEffectiveFirewallsResponseEffectiveFirewallPolicy
    arg
    :from-edn)
  (let
    [builder
       (InstancesGetEffectiveFirewallsResponseEffectiveFirewallPolicy/newBuilder)]
    (when (some? (get arg :displayName))
      (.setDisplayName builder (get arg :displayName)))
    (when (some? (get arg :name)) (.setName builder (get arg :name)))
    (when (seq (get arg :packetMirroringRules))
      (.addAllPacketMirroringRules builder
                                   (mapv FirewallPolicyRule/from-edn
                                     (get arg :packetMirroringRules))))
    (when (some? (get arg :priority))
      (.setPriority builder (int (get arg :priority))))
    (when (seq (get arg :rules))
      (.addAllRules builder
                    (mapv FirewallPolicyRule/from-edn (get arg :rules))))
    (when (some? (get arg :shortName))
      (.setShortName builder (get arg :shortName)))
    (when (some? (get arg :type)) (.setType builder (get arg :type)))
    (.build builder)))

(defn
  to-edn
  [^InstancesGetEffectiveFirewallsResponseEffectiveFirewallPolicy arg]
  (when arg
    (let [res (cond-> {}
                (.hasDisplayName arg) (assoc :displayName (.getDisplayName arg))
                (.hasName arg) (assoc :name (.getName arg))
                (seq (.getPacketMirroringRulesList arg))
                  (assoc :packetMirroringRules
                    (mapv FirewallPolicyRule/to-edn
                      (.getPacketMirroringRulesList arg)))
                (.hasPriority arg) (assoc :priority (.getPriority arg))
                (seq (.getRulesList arg)) (assoc :rules
                                            (mapv FirewallPolicyRule/to-edn
                                              (.getRulesList arg)))
                (.hasShortName arg) (assoc :shortName (.getShortName arg))
                (.hasType arg) (assoc :type (.getType arg)))]
      (global/strict!
        :gcp.compute.v1/InstancesGetEffectiveFirewallsResponseEffectiveFirewallPolicy
        res
        :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\n</pre>\n\nProtobuf type {@code\ngoogle.cloud.compute.v1.InstancesGetEffectiveFirewallsResponseEffectiveFirewallPolicy}",
    :gcp/category :protobuf-message,
    :gcp/key
      :gcp.compute.v1/InstancesGetEffectiveFirewallsResponseEffectiveFirewallPolicy}
   [:displayName
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. [Output Only] Deprecated, please use short name instead. The display name\nof the firewall policy.\n</pre>\n\n<code>optional string display_name = 4473832;</code>\n\n@return The displayName."}
    [:string {:gen/max 1}]]
   [:name
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. [Output Only] The name of the firewall policy.\n</pre>\n\n<code>optional string name = 3373707;</code>\n\n@return The name."}
    [:string {:gen/max 1}]]
   [:packetMirroringRules
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. [Output Only] The packet mirroring rules that apply to the instance.\n</pre>\n\n<code>repeated .google.cloud.compute.v1.FirewallPolicyRule packet_mirroring_rules = 531644356;\n</code>"}
    [:sequential {:min 1, :gen/max 2} :gcp.compute.v1/FirewallPolicyRule]]
   [:priority
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. [Output only] Priority of firewall policy association. Not applicable for\ntype=HIERARCHY.\n</pre>\n\n<code>optional int32 priority = 445151652;</code>\n\n@return The priority."}
    :i32]
   [:rules
    {:optional true,
     :getter-doc
       "<pre>\n[Output Only] The rules that apply to the instance. Only rules that\ntarget the specific VM instance are returned if target service accounts\nor target secure tags are specified in the rules.\n</pre>\n\n<code>repeated .google.cloud.compute.v1.FirewallPolicyRule rules = 108873975;</code>",
     :setter-doc
       "<pre>\n[Output Only] The rules that apply to the instance. Only rules that\ntarget the specific VM instance are returned if target service accounts\nor target secure tags are specified in the rules.\n</pre>\n\n<code>repeated .google.cloud.compute.v1.FirewallPolicyRule rules = 108873975;</code>"}
    [:sequential {:min 1, :gen/max 2} :gcp.compute.v1/FirewallPolicyRule]]
   [:shortName
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. [Output Only] The short name of the firewall policy.\n</pre>\n\n<code>optional string short_name = 492051566;</code>\n\n@return The shortName."}
    [:string {:gen/max 1}]]
   [:type
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. [Output Only] The type of the firewall policy. Can be one of HIERARCHY,\nNETWORK, NETWORK_REGIONAL, SYSTEM_GLOBAL, SYSTEM_REGIONAL.\nCheck the Type enum for the list of possible values.\n</pre>\n\n<code>optional string type = 3575610;</code>\n\n@return The type."}
    [:string {:gen/max 1}]]])

(global/include-registry!
  "gcp.compute.v1.InstancesGetEffectiveFirewallsResponseEffectiveFirewallPolicy"
  {:gcp.compute.v1/InstancesGetEffectiveFirewallsResponseEffectiveFirewallPolicy
     schema,
   :gcp.compute.v1/InstancesGetEffectiveFirewallsResponseEffectiveFirewallPolicy.Type
     Type-schema})