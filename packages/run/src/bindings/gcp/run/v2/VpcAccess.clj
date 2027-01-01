;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.run.v2.VpcAccess
  {:doc
     "<pre>\nVPC Access settings. For more information on sending traffic to a VPC\nnetwork, visit https://cloud.google.com/run/docs/configuring/connecting-vpc.\n</pre>\n\nProtobuf type {@code google.cloud.run.v2.VpcAccess}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.run.v2.VpcAccess"
   :gcp.dev/certification
     {:base-seed 1798637207570
      :manifest "2ad371e3-8fca-5274-85f8-56b6923093d1"
      :passed-stages
        {:smoke 1798637207570 :standard 1798637207571 :stress 1798637207572}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:26:47.582037425Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let mapv not= seq some->> some?
                   when])
  (:require [gcp.foreign.com.google.protobuf :as protobuf]
            [gcp.global :as global])
  (:import [com.google.cloud.run.v2 VpcAccess VpcAccess$Builder
            VpcAccess$NetworkInterface VpcAccess$NetworkInterface$Builder
            VpcAccess$VpcEgress]
           [com.google.protobuf ProtocolStringList]))

(declare from-edn
         to-edn
         VpcEgress-from-edn
         VpcEgress-to-edn
         NetworkInterface-from-edn
         NetworkInterface-to-edn)

(def VpcEgress-schema
  [:enum
   {:closed true,
    :doc
      "<pre>\nEgress options for VPC access.\n</pre>\n\nProtobuf enum {@code google.cloud.run.v2.VpcAccess.VpcEgress}",
    :gcp/category :nested/enum,
    :gcp/key :gcp.run.v2/VpcAccess.VpcEgress} "VPC_EGRESS_UNSPECIFIED"
   "ALL_TRAFFIC" "PRIVATE_RANGES_ONLY"])

(defn ^VpcAccess$NetworkInterface NetworkInterface-from-edn
  [arg]
  (let [builder (VpcAccess$NetworkInterface/newBuilder)]
    (when (some? (get arg :network)) (.setNetwork builder (get arg :network)))
    (when (some? (get arg :subnetwork))
      (.setSubnetwork builder (get arg :subnetwork)))
    (when (seq (get arg :tags)) (.addAllTags builder (seq (get arg :tags))))
    (.build builder)))

(defn NetworkInterface-to-edn
  [^VpcAccess$NetworkInterface arg]
  (when arg
    (cond-> {}
      (some->> (.getNetwork arg)
               (not= ""))
        (assoc :network (.getNetwork arg))
      (some->> (.getSubnetwork arg)
               (not= ""))
        (assoc :subnetwork (.getSubnetwork arg))
      (seq (.getTagsList arg))
        (assoc :tags (protobuf/ProtocolStringList-to-edn (.getTagsList arg))))))

(def NetworkInterface-schema
  [:map
   {:closed true,
    :doc
      "<pre>\nDirect VPC egress settings.\n</pre>\n\nProtobuf type {@code google.cloud.run.v2.VpcAccess.NetworkInterface}",
    :gcp/category :nested/protobuf-message,
    :gcp/key :gcp.run.v2/VpcAccess.NetworkInterface}
   [:network
    {:optional true,
     :getter-doc
       "<pre>\nOptional. The VPC network that the Cloud Run resource will be able to\nsend traffic to. At least one of network or subnetwork must be specified.\nIf both network and subnetwork are specified, the given VPC subnetwork\nmust belong to the given VPC network. If network is not specified, it\nwill be looked up from the subnetwork.\n</pre>\n\n<code>string network = 1 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@return The network.",
     :setter-doc
       "<pre>\nOptional. The VPC network that the Cloud Run resource will be able to\nsend traffic to. At least one of network or subnetwork must be specified.\nIf both network and subnetwork are specified, the given VPC subnetwork\nmust belong to the given VPC network. If network is not specified, it\nwill be looked up from the subnetwork.\n</pre>\n\n<code>string network = 1 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@param value The network to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]
   [:subnetwork
    {:optional true,
     :getter-doc
       "<pre>\nOptional. The VPC subnetwork that the Cloud Run resource will get IPs\nfrom. At least one of network or subnetwork must be specified. If both\nnetwork and subnetwork are specified, the given VPC subnetwork must\nbelong to the given VPC network. If subnetwork is not specified, the\nsubnetwork with the same name with the network will be used.\n</pre>\n\n<code>string subnetwork = 2 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@return The subnetwork.",
     :setter-doc
       "<pre>\nOptional. The VPC subnetwork that the Cloud Run resource will get IPs\nfrom. At least one of network or subnetwork must be specified. If both\nnetwork and subnetwork are specified, the given VPC subnetwork must\nbelong to the given VPC network. If subnetwork is not specified, the\nsubnetwork with the same name with the network will be used.\n</pre>\n\n<code>string subnetwork = 2 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@param value The subnetwork to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]
   [:tags
    {:optional true,
     :getter-doc
       "<pre>\nOptional. Network tags applied to this Cloud Run resource.\n</pre>\n\n<code>repeated string tags = 3 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@return A list containing the tags.",
     :setter-doc
       "<pre>\nOptional. Network tags applied to this Cloud Run resource.\n</pre>\n\n<code>repeated string tags = 3 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@param values The tags to add.\n@return This builder for chaining."}
    :gcp.foreign.com.google.protobuf/ProtocolStringList]])

(defn ^VpcAccess from-edn
  [arg]
  (global/strict! :gcp.run.v2/VpcAccess arg :from-edn)
  (let [builder (VpcAccess/newBuilder)]
    (when (some? (get arg :connector))
      (.setConnector builder (get arg :connector)))
    (when (some? (get arg :egress))
      (.setEgress builder (VpcAccess$VpcEgress/valueOf (get arg :egress))))
    (when (seq (get arg :networkInterfaces))
      (.addAllNetworkInterfaces builder
                                (mapv NetworkInterface-from-edn
                                  (get arg :networkInterfaces))))
    (.build builder)))

(defn to-edn
  [^VpcAccess arg]
  (when arg
    (let [res (cond-> {}
                (some->> (.getConnector arg)
                         (not= ""))
                  (assoc :connector (.getConnector arg))
                (.getEgress arg) (assoc :egress (.name (.getEgress arg)))
                (seq (.getNetworkInterfacesList arg))
                  (assoc :networkInterfaces
                    (mapv NetworkInterface-to-edn
                      (.getNetworkInterfacesList arg))))]
      (global/strict! :gcp.run.v2/VpcAccess res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nVPC Access settings. For more information on sending traffic to a VPC\nnetwork, visit https://cloud.google.com/run/docs/configuring/connecting-vpc.\n</pre>\n\nProtobuf type {@code google.cloud.run.v2.VpcAccess}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.run.v2/VpcAccess}
   [:connector
    {:optional true,
     :getter-doc
       "<pre>\nVPC Access connector name.\nFormat: `projects/{project}/locations/{location}/connectors/{connector}`,\nwhere `{project}` can be project id or number.\nFor more information on sending traffic to a VPC network via a connector,\nvisit https://cloud.google.com/run/docs/configuring/vpc-connectors.\n</pre>\n\n<code>string connector = 1 [(.google.api.resource_reference) = { ... }</code>\n\n@return The connector.",
     :setter-doc
       "<pre>\nVPC Access connector name.\nFormat: `projects/{project}/locations/{location}/connectors/{connector}`,\nwhere `{project}` can be project id or number.\nFor more information on sending traffic to a VPC network via a connector,\nvisit https://cloud.google.com/run/docs/configuring/vpc-connectors.\n</pre>\n\n<code>string connector = 1 [(.google.api.resource_reference) = { ... }</code>\n\n@param value The connector to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]
   [:egress
    {:optional true,
     :getter-doc
       "<pre>\nOptional. Traffic VPC egress settings. If not provided, it defaults to\nPRIVATE_RANGES_ONLY.\n</pre>\n\n<code>\n.google.cloud.run.v2.VpcAccess.VpcEgress egress = 2 [(.google.api.field_behavior) = OPTIONAL];\n</code>\n\n@return The egress.",
     :setter-doc
       "<pre>\nOptional. Traffic VPC egress settings. If not provided, it defaults to\nPRIVATE_RANGES_ONLY.\n</pre>\n\n<code>\n.google.cloud.run.v2.VpcAccess.VpcEgress egress = 2 [(.google.api.field_behavior) = OPTIONAL];\n</code>\n\n@param value The egress to set.\n@return This builder for chaining."}
    [:enum {:closed true} "VPC_EGRESS_UNSPECIFIED" "ALL_TRAFFIC"
     "PRIVATE_RANGES_ONLY"]]
   [:networkInterfaces
    {:optional true,
     :getter-doc
       "<pre>\nOptional. Direct VPC egress settings. Currently only single network\ninterface is supported.\n</pre>\n\n<code>\nrepeated .google.cloud.run.v2.VpcAccess.NetworkInterface network_interfaces = 3 [(.google.api.field_behavior) = OPTIONAL];\n</code>",
     :setter-doc
       "<pre>\nOptional. Direct VPC egress settings. Currently only single network\ninterface is supported.\n</pre>\n\n<code>\nrepeated .google.cloud.run.v2.VpcAccess.NetworkInterface network_interfaces = 3 [(.google.api.field_behavior) = OPTIONAL];\n</code>"}
    [:sequential {:min 1, :gen/max 2}
     [:ref :gcp.run.v2/VpcAccess.NetworkInterface]]]])

(global/include-registry! "gcp.run.v2.VpcAccess"
                          {:gcp.run.v2/VpcAccess schema,
                           :gcp.run.v2/VpcAccess.NetworkInterface
                             NetworkInterface-schema,
                           :gcp.run.v2/VpcAccess.VpcEgress VpcEgress-schema})