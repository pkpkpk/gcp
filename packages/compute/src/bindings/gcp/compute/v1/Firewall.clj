;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.compute.v1.Firewall
  {:doc
     "Represents a Firewall Rule resource.\n\nFirewall rules allow or deny ingress traffic to, and egress traffic from your\ninstances. For more information, readFirewall rules.\n\nProtobuf type `google.cloud.compute.v1.Firewall`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.compute.v1.Firewall"
   :gcp.dev/certification
     {:base-seed 1798842830096
      :manifest "0d7d1630-c692-5ac3-a86c-a90a31a782c7"
      :passed-stages
        {:smoke 1798842830096 :standard 1798842830097 :stress 1798842830098}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:33:50.147899311Z"}}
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
      "Direction of traffic to which this firewall applies, either `INGRESS` or\n`EGRESS`. The default is `INGRESS`. For `EGRESS` traffic, you cannot\nspecify the sourceTags fields.\n\nProtobuf enum `google.cloud.compute.v1.Firewall.Direction`",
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
      "Represents a Firewall Rule resource.\n\nFirewall rules allow or deny ingress traffic to, and egress traffic from your\ninstances. For more information, readFirewall rules.\n\nProtobuf type `google.cloud.compute.v1.Firewall`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.compute.v1/Firewall}
   [:allowed
    {:optional true,
     :doc
       "The list of ALLOW rules specified by this firewall. Each rule specifies a\nprotocol and port-range tuple that describes a permitted connection.\n\n`repeated .google.cloud.compute.v1.Allowed allowed = 162398632;`"}
    [:sequential {:min 1, :gen/max 2} :gcp.compute.v1/Allowed]]
   [:creationTimestamp
    {:optional true,
     :read-only true,
     :doc
       "Output only. [Output Only] Creation timestamp inRFC3339\ntext format.\n\n`optional string creation_timestamp = 30525366;`"}
    [:string {:gen/max 1}]]
   [:denied
    {:optional true,
     :doc
       "The list of DENY rules specified by this firewall. Each rule specifies a\nprotocol and port-range tuple that describes a denied connection.\n\n`repeated .google.cloud.compute.v1.Denied denied = 275217307;`"}
    [:sequential {:min 1, :gen/max 2} :gcp.compute.v1/Denied]]
   [:description
    {:optional true,
     :doc
       "An optional description of this resource. Provide this field when you\ncreate the resource.\n\n`optional string description = 422937596;`"}
    [:string {:gen/max 1}]]
   [:destinationRanges
    {:optional true,
     :doc
       "If destination ranges are specified, the firewall rule applies only to\ntraffic that has destination IP address in these ranges. These ranges must\nbe expressed inCIDR format. Both IPv4 and IPv6 are supported.\n\n`repeated string destination_ranges = 305699879;`"}
    :gcp.foreign.com.google.protobuf/ProtocolStringList]
   [:direction
    {:optional true,
     :doc
       "Direction of traffic to which this firewall applies, either `INGRESS` or\n`EGRESS`. The default is `INGRESS`. For `EGRESS` traffic, you cannot\nspecify the sourceTags fields.\nCheck the Direction enum for the list of possible values.\n\n`optional string direction = 111150975;`"}
    [:string {:gen/max 1}]]
   [:disabled
    {:optional true,
     :doc
       "Denotes whether the firewall rule is disabled. When set to true, the\nfirewall rule is not enforced and the network behaves as if it did not\nexist. If this is unspecified, the firewall rule will be enabled.\n\n`optional bool disabled = 270940796;`"}
    :boolean]
   [:id
    {:optional true,
     :read-only true,
     :doc
       "Output only. [Output Only] The unique identifier for the resource. This identifier is\ndefined by the server.\n\n`optional uint64 id = 3355;`"}
    :i64]
   [:kind
    {:optional true,
     :read-only true,
     :doc
       "Output only. [Output Only] Type of the resource. Always compute#firewall\nfor firewall rules.\n\n`optional string kind = 3292052;`"}
    [:string {:gen/max 1}]]
   [:logConfig
    {:optional true,
     :doc
       "This field denotes the logging options for a particular firewall rule. If\nlogging is enabled, logs will be exported to Cloud Logging.\n\n`optional .google.cloud.compute.v1.FirewallLogConfig log_config = 351299741;`"}
    :gcp.compute.v1/FirewallLogConfig]
   [:name
    {:optional true,
     :doc
       "Name of the resource; provided by the client when the resource is created.\nThe name must be 1-63 characters long, and comply withRFC1035.\nSpecifically, the name must be 1-63 characters long and match the regular\nexpression `[a-z]([-a-z0-9]*[a-z0-9])?`. The first character\nmust be a lowercase letter, and all following characters (except for the\nlast character) must be a dash, lowercase letter, or digit. The last\ncharacter must be a lowercase letter or digit.\n\n`optional string name = 3373707;`"}
    [:string {:gen/max 1}]]
   [:network
    {:optional true,
     :doc
       "URL of the network resource for this firewall rule. If not\nspecified when creating a firewall rule, the default network\nis used:\n\nglobal/networks/default\n\nIf you choose to specify this field, you can specify the network as a full\nor partial URL. For example, the following are all valid URLs:\n\n-\nhttps://www.googleapis.com/compute/v1/projects/myproject/global/networks/my-network\n- projects/myproject/global/networks/my-network\n- global/networks/default\n\n`optional string network = 232872494;`"}
    [:string {:gen/max 1}]]
   [:params
    {:optional true,
     :doc
       "Input only. [Input Only] Additional params passed with the request, but not persisted\nas part of resource payload.\n\n`optional .google.cloud.compute.v1.FirewallParams params = 78313862;`"}
    :gcp.compute.v1/FirewallParams]
   [:priority
    {:optional true,
     :doc
       "Priority for this rule.\nThis is an integer between `0` and `65535`, both inclusive.\nThe default value is `1000`.\nRelative priorities determine which rule takes effect if multiple rules\napply. Lower values indicate higher priority. For example, a rule with\npriority `0` has higher precedence than a rule with priority `1`.\nDENY rules take precedence over ALLOW rules if they have equal priority.\nNote that VPC networks have implied\nrules with a priority of `65535`. To avoid conflicts with the implied\nrules, use a priority number less than `65535`.\n\n`optional int32 priority = 445151652;`"}
    :i32]
   [:selfLink
    {:optional true,
     :doc
       "[Output Only] Server-defined URL for the resource.\n\n`optional string self_link = 456214797;`"}
    [:string {:gen/max 1}]]
   [:sourceRanges
    {:optional true,
     :doc
       "If source ranges are specified, the firewall rule applies only to traffic\nthat has a source IP address in these ranges. These ranges must be\nexpressed inCIDR format. One or both of sourceRanges\nand sourceTags may be set.\nIf both fields are set, the rule applies to traffic that has a\nsource IP address within sourceRanges OR a source IP\nfrom a resource with a matching tag listed in thesourceTags field. The connection does not need to match\nboth fields for the rule to\napply. Both IPv4 and IPv6 are supported.\n\n`repeated string source_ranges = 200097658;`"}
    :gcp.foreign.com.google.protobuf/ProtocolStringList]
   [:sourceServiceAccounts
    {:optional true,
     :doc
       "If source service accounts are specified, the firewall rules apply only to\ntraffic originating from an instance with a service account in this list.\nSource service accounts cannot be used to control traffic to an instance's\nexternal IP address because service accounts are associated with an\ninstance, not an IP address.sourceRanges can be set at the same time assourceServiceAccounts.\nIf both are set, the firewall applies to traffic that\nhas a source IP address within the sourceRanges OR a source\nIP that belongs to an instance with service account listed insourceServiceAccount. The connection does not need to match\nboth fields for the firewall to apply.sourceServiceAccounts cannot be used at the same time assourceTags or targetTags.\n\n`repeated string source_service_accounts = 105100756;`"}
    :gcp.foreign.com.google.protobuf/ProtocolStringList]
   [:sourceTags
    {:optional true,
     :doc
       "If source tags are specified, the firewall rule applies only to traffic\nwith source IPs that match the primary network interfaces of VM instances\nthat have the tag and are in the same VPC network.\nSource tags cannot be used to control traffic to an instance's external IP\naddress, it only applies to traffic between instances in the same virtual\nnetwork. Because tags are associated with instances, not IP addresses.\nOne or both of sourceRanges and sourceTags may be\nset. If both fields are set, the firewall applies to traffic that has a\nsource IP address within sourceRanges OR a source IP from a\nresource with a matching tag listed in the sourceTags\nfield. The connection does not need to match both fields for the\nfirewall to apply.\n\n`repeated string source_tags = 452222397;`"}
    :gcp.foreign.com.google.protobuf/ProtocolStringList]
   [:targetServiceAccounts
    {:optional true,
     :doc
       "A list of service accounts indicating sets of instances located in the\nnetwork that may make network connections as specified inallowed[].targetServiceAccounts cannot be used at the same time astargetTags or sourceTags.\nIf neither targetServiceAccounts nor targetTags\nare specified, the firewall rule applies to all instances on the specified\nnetwork.\n\n`repeated string target_service_accounts = 457639710;`"}
    :gcp.foreign.com.google.protobuf/ProtocolStringList]
   [:targetTags
    {:optional true,
     :doc
       "A list of tags that controls which instances the firewall rule\napplies to. If targetTags are specified, then the firewall\nrule applies only to instances in the VPC network that have one of those\ntags. If no targetTags are specified, the firewall rule\napplies to all instances on the specified network.\n\n`repeated string target_tags = 62901767;`"}
    :gcp.foreign.com.google.protobuf/ProtocolStringList]])

(global/include-registry! "gcp.compute.v1.Firewall"
                          {:gcp.compute.v1/Firewall schema,
                           :gcp.compute.v1/Firewall.Direction Direction-schema})