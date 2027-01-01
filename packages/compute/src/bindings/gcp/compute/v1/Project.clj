;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.compute.v1.Project
  {:doc
     "<pre>\nRepresents a Project resource.\n\nA project is used to organize resources in a Google Cloud Platform\nenvironment. For more information, read about the\nResource Hierarchy.\n</pre>\n\nProtobuf type {@code google.cloud.compute.v1.Project}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.compute.v1.Project"
   :gcp.dev/certification
     {:base-seed 1798810106148
      :manifest "0d7d1630-c692-5ac3-a86c-a90a31a782c7"
      :passed-stages
        {:smoke 1798810106148 :standard 1798810106149 :stress 1798810106150}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T13:28:26.167724067Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let long mapv seq some? when])
  (:require [gcp.compute.v1.Metadata :as Metadata]
            [gcp.compute.v1.Quota :as Quota]
            [gcp.compute.v1.UsageExportLocation :as UsageExportLocation]
            [gcp.foreign.com.google.protobuf :as protobuf]
            [gcp.global :as global])
  (:import [com.google.cloud.compute.v1 Project Project$Builder
            Project$CloudArmorTier Project$DefaultNetworkTier
            Project$VmDnsSetting Project$XpnProjectStatus]
           [com.google.protobuf ProtocolStringList]))

(declare from-edn
         to-edn
         CloudArmorTier-from-edn
         CloudArmorTier-to-edn
         DefaultNetworkTier-from-edn
         DefaultNetworkTier-to-edn
         VmDnsSetting-from-edn
         VmDnsSetting-to-edn
         XpnProjectStatus-from-edn
         XpnProjectStatus-to-edn)

(def CloudArmorTier-schema
  [:enum
   {:closed true,
    :doc
      "<pre>\nOutput only. [Output Only] The Cloud Armor tier for this project. It can be one of the\nfollowing values: CA_STANDARD,CA_ENTERPRISE_PAYGO.\n\nIf this field is not specified, it is assumed to beCA_STANDARD.\n</pre>\n\nProtobuf enum {@code google.cloud.compute.v1.Project.CloudArmorTier}",
    :gcp/category :nested/enum,
    :gcp/key :gcp.compute.v1/Project.CloudArmorTier}
   "UNDEFINED_CLOUD_ARMOR_TIER" "CA_ENTERPRISE_ANNUAL" "CA_ENTERPRISE_PAYGO"
   "CA_STANDARD"])

(def DefaultNetworkTier-schema
  [:enum
   {:closed true,
    :doc
      "<pre>\nThis signifies the default network tier used for configuring resources of\nthe project and can only take the following values:PREMIUM, STANDARD. Initially the default network\ntier is PREMIUM.\n</pre>\n\nProtobuf enum {@code google.cloud.compute.v1.Project.DefaultNetworkTier}",
    :gcp/category :nested/enum,
    :gcp/key :gcp.compute.v1/Project.DefaultNetworkTier}
   "UNDEFINED_DEFAULT_NETWORK_TIER" "FIXED_STANDARD" "PREMIUM" "STANDARD"
   "STANDARD_OVERRIDES_FIXED_STANDARD"])

(def VmDnsSetting-schema
  [:enum
   {:closed true,
    :doc
      "<pre>\nOutput only. [Output Only] Default internal DNS setting used by VMs running in\nthis project.\n</pre>\n\nProtobuf enum {@code google.cloud.compute.v1.Project.VmDnsSetting}",
    :gcp/category :nested/enum,
    :gcp/key :gcp.compute.v1/Project.VmDnsSetting} "UNDEFINED_VM_DNS_SETTING"
   "GLOBAL_DEFAULT" "UNSPECIFIED_VM_DNS_SETTING" "ZONAL_DEFAULT" "ZONAL_ONLY"])

(def XpnProjectStatus-schema
  [:enum
   {:closed true,
    :doc
      "<pre>\n[Output Only] The role this project has in a shared VPC configuration.\nCurrently, only projects with the host role, which is specified by the\nvalue HOST, are differentiated.\n</pre>\n\nProtobuf enum {@code google.cloud.compute.v1.Project.XpnProjectStatus}",
    :gcp/category :nested/enum,
    :gcp/key :gcp.compute.v1/Project.XpnProjectStatus}
   "UNDEFINED_XPN_PROJECT_STATUS" "HOST" "UNSPECIFIED_XPN_PROJECT_STATUS"])

(defn ^Project from-edn
  [arg]
  (global/strict! :gcp.compute.v1/Project arg :from-edn)
  (let [builder (Project/newBuilder)]
    (when (some? (get arg :cloudArmorTier))
      (.setCloudArmorTier builder (get arg :cloudArmorTier)))
    (when (some? (get arg :commonInstanceMetadata))
      (.setCommonInstanceMetadata builder
                                  (Metadata/from-edn
                                    (get arg :commonInstanceMetadata))))
    (when (some? (get arg :creationTimestamp))
      (.setCreationTimestamp builder (get arg :creationTimestamp)))
    (when (some? (get arg :defaultNetworkTier))
      (.setDefaultNetworkTier builder (get arg :defaultNetworkTier)))
    (when (some? (get arg :defaultServiceAccount))
      (.setDefaultServiceAccount builder (get arg :defaultServiceAccount)))
    (when (some? (get arg :description))
      (.setDescription builder (get arg :description)))
    (when (seq (get arg :enabledFeatures))
      (.addAllEnabledFeatures builder (seq (get arg :enabledFeatures))))
    (when (some? (get arg :id)) (.setId builder (long (get arg :id))))
    (when (some? (get arg :kind)) (.setKind builder (get arg :kind)))
    (when (some? (get arg :name)) (.setName builder (get arg :name)))
    (when (seq (get arg :quotas))
      (.addAllQuotas builder (mapv Quota/from-edn (get arg :quotas))))
    (when (some? (get arg :selfLink))
      (.setSelfLink builder (get arg :selfLink)))
    (when (some? (get arg :usageExportLocation))
      (.setUsageExportLocation builder
                               (UsageExportLocation/from-edn
                                 (get arg :usageExportLocation))))
    (when (some? (get arg :vmDnsSetting))
      (.setVmDnsSetting builder (get arg :vmDnsSetting)))
    (when (some? (get arg :xpnProjectStatus))
      (.setXpnProjectStatus builder (get arg :xpnProjectStatus)))
    (.build builder)))

(defn to-edn
  [^Project arg]
  (when arg
    (let [res (cond-> {}
                (.hasCloudArmorTier arg) (assoc :cloudArmorTier
                                           (.getCloudArmorTier arg))
                (.hasCommonInstanceMetadata arg)
                  (assoc :commonInstanceMetadata
                    (Metadata/to-edn (.getCommonInstanceMetadata arg)))
                (.hasCreationTimestamp arg) (assoc :creationTimestamp
                                              (.getCreationTimestamp arg))
                (.hasDefaultNetworkTier arg) (assoc :defaultNetworkTier
                                               (.getDefaultNetworkTier arg))
                (.hasDefaultServiceAccount arg)
                  (assoc :defaultServiceAccount (.getDefaultServiceAccount arg))
                (.hasDescription arg) (assoc :description (.getDescription arg))
                (seq (.getEnabledFeaturesList arg))
                  (assoc :enabledFeatures
                    (protobuf/ProtocolStringList-to-edn (.getEnabledFeaturesList
                                                          arg)))
                (.hasId arg) (assoc :id (.getId arg))
                (.hasKind arg) (assoc :kind (.getKind arg))
                (.hasName arg) (assoc :name (.getName arg))
                (seq (.getQuotasList arg))
                  (assoc :quotas (mapv Quota/to-edn (.getQuotasList arg)))
                (.hasSelfLink arg) (assoc :selfLink (.getSelfLink arg))
                (.hasUsageExportLocation arg)
                  (assoc :usageExportLocation
                    (UsageExportLocation/to-edn (.getUsageExportLocation arg)))
                (.hasVmDnsSetting arg) (assoc :vmDnsSetting
                                         (.getVmDnsSetting arg))
                (.hasXpnProjectStatus arg) (assoc :xpnProjectStatus
                                             (.getXpnProjectStatus arg)))]
      (global/strict! :gcp.compute.v1/Project res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nRepresents a Project resource.\n\nA project is used to organize resources in a Google Cloud Platform\nenvironment. For more information, read about the\nResource Hierarchy.\n</pre>\n\nProtobuf type {@code google.cloud.compute.v1.Project}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.compute.v1/Project}
   [:cloudArmorTier
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. [Output Only] The Cloud Armor tier for this project. It can be one of the\nfollowing values: CA_STANDARD,CA_ENTERPRISE_PAYGO.\n\nIf this field is not specified, it is assumed to beCA_STANDARD.\nCheck the CloudArmorTier enum for the list of possible values.\n</pre>\n\n<code>optional string cloud_armor_tier = 4427052;</code>\n\n@return The cloudArmorTier."}
    [:string {:gen/max 1}]]
   [:commonInstanceMetadata
    {:optional true,
     :getter-doc
       "<pre>\nMetadata key/value pairs available to all instances contained in this\nproject. See Custom\nmetadata for more information.\n</pre>\n\n<code>optional .google.cloud.compute.v1.Metadata common_instance_metadata = 185794117;</code>\n\n@return The commonInstanceMetadata.",
     :setter-doc
       "<pre>\nMetadata key/value pairs available to all instances contained in this\nproject. See Custom\nmetadata for more information.\n</pre>\n\n<code>optional .google.cloud.compute.v1.Metadata common_instance_metadata = 185794117;</code>"}
    :gcp.compute.v1/Metadata]
   [:creationTimestamp
    {:optional true,
     :getter-doc
       "<pre>\n[Output Only] Creation timestamp inRFC3339\ntext format.\n</pre>\n\n<code>optional string creation_timestamp = 30525366;</code>\n\n@return The creationTimestamp.",
     :setter-doc
       "<pre>\n[Output Only] Creation timestamp inRFC3339\ntext format.\n</pre>\n\n<code>optional string creation_timestamp = 30525366;</code>\n\n@param value The creationTimestamp to set.\n@return This builder for chaining."}
    [:string {:gen/max 1}]]
   [:defaultNetworkTier
    {:optional true,
     :getter-doc
       "<pre>\nThis signifies the default network tier used for configuring resources of\nthe project and can only take the following values:PREMIUM, STANDARD. Initially the default network\ntier is PREMIUM.\nCheck the DefaultNetworkTier enum for the list of possible values.\n</pre>\n\n<code>optional string default_network_tier = 471753361;</code>\n\n@return The defaultNetworkTier.",
     :setter-doc
       "<pre>\nThis signifies the default network tier used for configuring resources of\nthe project and can only take the following values:PREMIUM, STANDARD. Initially the default network\ntier is PREMIUM.\nCheck the DefaultNetworkTier enum for the list of possible values.\n</pre>\n\n<code>optional string default_network_tier = 471753361;</code>\n\n@param value The defaultNetworkTier to set.\n@return This builder for chaining."}
    [:string {:gen/max 1}]]
   [:defaultServiceAccount
    {:optional true,
     :getter-doc
       "<pre>\n[Output Only] Default service account used by VMs running in this project.\n</pre>\n\n<code>optional string default_service_account = 298712229;</code>\n\n@return The defaultServiceAccount.",
     :setter-doc
       "<pre>\n[Output Only] Default service account used by VMs running in this project.\n</pre>\n\n<code>optional string default_service_account = 298712229;</code>\n\n@param value The defaultServiceAccount to set.\n@return This builder for chaining."}
    [:string {:gen/max 1}]]
   [:description
    {:optional true,
     :getter-doc
       "<pre>\nAn optional textual description of the resource.\n</pre>\n\n<code>optional string description = 422937596;</code>\n\n@return The description.",
     :setter-doc
       "<pre>\nAn optional textual description of the resource.\n</pre>\n\n<code>optional string description = 422937596;</code>\n\n@param value The description to set.\n@return This builder for chaining."}
    [:string {:gen/max 1}]]
   [:enabledFeatures
    {:optional true,
     :getter-doc
       "<pre>\nAn optional list of restricted features enabled for use on this project.\n</pre>\n\n<code>repeated string enabled_features = 469017467;</code>\n\n@return A list containing the enabledFeatures.",
     :setter-doc
       "<pre>\nAn optional list of restricted features enabled for use on this project.\n</pre>\n\n<code>repeated string enabled_features = 469017467;</code>\n\n@param values The enabledFeatures to add.\n@return This builder for chaining."}
    :gcp.foreign.com.google.protobuf/ProtocolStringList]
   [:id
    {:optional true,
     :getter-doc
       "<pre>\n[Output Only] The unique identifier for the resource. This identifier is\ndefined by the server. This is *not* the project ID, and is\njust a unique ID used by Compute Engine to identify resources.\n</pre>\n\n<code>optional uint64 id = 3355;</code>\n\n@return The id.",
     :setter-doc
       "<pre>\n[Output Only] The unique identifier for the resource. This identifier is\ndefined by the server. This is *not* the project ID, and is\njust a unique ID used by Compute Engine to identify resources.\n</pre>\n\n<code>optional uint64 id = 3355;</code>\n\n@param value The id to set.\n@return This builder for chaining."}
    :i64]
   [:kind
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. [Output Only] Type of the resource. Always compute#project for\nprojects.\n</pre>\n\n<code>optional string kind = 3292052;</code>\n\n@return The kind."}
    [:string {:gen/max 1}]]
   [:name
    {:optional true,
     :getter-doc
       "<pre>\nThe project ID. For example: my-example-project. Use the\nproject ID to make requests to Compute Engine.\n</pre>\n\n<code>optional string name = 3373707;</code>\n\n@return The name.",
     :setter-doc
       "<pre>\nThe project ID. For example: my-example-project. Use the\nproject ID to make requests to Compute Engine.\n</pre>\n\n<code>optional string name = 3373707;</code>\n\n@param value The name to set.\n@return This builder for chaining."}
    [:string {:gen/max 1}]]
   [:quotas
    {:optional true,
     :getter-doc
       "<pre>\n[Output Only] Quotas assigned to this project.\n</pre>\n\n<code>repeated .google.cloud.compute.v1.Quota quotas = 125341947;</code>",
     :setter-doc
       "<pre>\n[Output Only] Quotas assigned to this project.\n</pre>\n\n<code>repeated .google.cloud.compute.v1.Quota quotas = 125341947;</code>"}
    [:sequential {:min 1, :gen/max 2} :gcp.compute.v1/Quota]]
   [:selfLink
    {:optional true,
     :getter-doc
       "<pre>\n[Output Only] Server-defined URL for the resource.\n</pre>\n\n<code>optional string self_link = 456214797;</code>\n\n@return The selfLink.",
     :setter-doc
       "<pre>\n[Output Only] Server-defined URL for the resource.\n</pre>\n\n<code>optional string self_link = 456214797;</code>\n\n@param value The selfLink to set.\n@return This builder for chaining."}
    [:string {:gen/max 1}]]
   [:usageExportLocation
    {:optional true,
     :getter-doc
       "<pre>\nAn optional naming prefix for daily usage reports and the Google Cloud\nStorage bucket where they are stored.\n</pre>\n\n<code>optional .google.cloud.compute.v1.UsageExportLocation usage_export_location = 347543874;\n</code>\n\n@return The usageExportLocation.",
     :setter-doc
       "<pre>\nAn optional naming prefix for daily usage reports and the Google Cloud\nStorage bucket where they are stored.\n</pre>\n\n<code>\noptional .google.cloud.compute.v1.UsageExportLocation usage_export_location = 347543874;\n</code>"}
    :gcp.compute.v1/UsageExportLocation]
   [:vmDnsSetting
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. [Output Only] Default internal DNS setting used by VMs running in\nthis project.\nCheck the VmDnsSetting enum for the list of possible values.\n</pre>\n\n<code>optional string vm_dns_setting = 58856370;</code>\n\n@return The vmDnsSetting."}
    [:string {:gen/max 1}]]
   [:xpnProjectStatus
    {:optional true,
     :getter-doc
       "<pre>\n[Output Only] The role this project has in a shared VPC configuration.\nCurrently, only projects with the host role, which is specified by the\nvalue HOST, are differentiated.\nCheck the XpnProjectStatus enum for the list of possible values.\n</pre>\n\n<code>optional string xpn_project_status = 228419265;</code>\n\n@return The xpnProjectStatus.",
     :setter-doc
       "<pre>\n[Output Only] The role this project has in a shared VPC configuration.\nCurrently, only projects with the host role, which is specified by the\nvalue HOST, are differentiated.\nCheck the XpnProjectStatus enum for the list of possible values.\n</pre>\n\n<code>optional string xpn_project_status = 228419265;</code>\n\n@param value The xpnProjectStatus to set.\n@return This builder for chaining."}
    [:string {:gen/max 1}]]])

(global/include-registry!
  "gcp.compute.v1.Project"
  {:gcp.compute.v1/Project schema,
   :gcp.compute.v1/Project.CloudArmorTier CloudArmorTier-schema,
   :gcp.compute.v1/Project.DefaultNetworkTier DefaultNetworkTier-schema,
   :gcp.compute.v1/Project.VmDnsSetting VmDnsSetting-schema,
   :gcp.compute.v1/Project.XpnProjectStatus XpnProjectStatus-schema})