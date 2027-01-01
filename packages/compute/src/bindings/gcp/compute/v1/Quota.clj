;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.compute.v1.Quota
  {:doc
     "<pre>\nA quotas entry.\n</pre>\n\nProtobuf type {@code google.cloud.compute.v1.Quota}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.compute.v1.Quota"
   :gcp.dev/certification
     {:base-seed 1798810104120
      :manifest "0d7d1630-c692-5ac3-a86c-a90a31a782c7"
      :passed-stages
        {:smoke 1798810104120 :standard 1798810104121 :stress 1798810104122}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T13:28:24.125028317Z"}}
  (:refer-clojure :only [assoc cond-> declare defn double get let some? when])
  (:require [gcp.global :as global])
  (:import [com.google.cloud.compute.v1 Quota Quota$Builder Quota$Metric]))

(declare from-edn to-edn Metric-from-edn Metric-to-edn)

(def Metric-schema
  [:enum
   {:closed true,
    :doc
      "<pre>\n[Output Only] Name of the quota metric.\n</pre>\n\nProtobuf enum {@code google.cloud.compute.v1.Quota.Metric}",
    :gcp/category :nested/enum,
    :gcp/key :gcp.compute.v1/Quota.Metric} "UNDEFINED_METRIC" "A2_CPUS"
   "AFFINITY_GROUPS" "AUTOSCALERS" "BACKEND_BUCKETS" "BACKEND_SERVICES"
   "C2D_CPUS" "C2_CPUS" "C3_CPUS" "COMMITMENTS" "COMMITTED_A2_CPUS"
   "COMMITTED_C2D_CPUS" "COMMITTED_C2_CPUS" "COMMITTED_C3_CPUS" "COMMITTED_CPUS"
   "COMMITTED_E2_CPUS" "COMMITTED_LICENSES" "COMMITTED_LOCAL_SSD_TOTAL_GB"
   "COMMITTED_M3_CPUS" "COMMITTED_MEMORY_OPTIMIZED_CPUS" "COMMITTED_N2A_CPUS"
   "COMMITTED_N2D_CPUS" "COMMITTED_N2_CPUS" "COMMITTED_NVIDIA_A100_80GB_GPUS"
   "COMMITTED_NVIDIA_A100_GPUS" "COMMITTED_NVIDIA_H100_GPUS"
   "COMMITTED_NVIDIA_K80_GPUS" "COMMITTED_NVIDIA_L4_GPUS"
   "COMMITTED_NVIDIA_P100_GPUS" "COMMITTED_NVIDIA_P4_GPUS"
   "COMMITTED_NVIDIA_T4_GPUS" "COMMITTED_NVIDIA_V100_GPUS" "COMMITTED_T2A_CPUS"
   "COMMITTED_T2D_CPUS" "COMMITTED_Z3_CPUS" "CPUS" "CPUS_ALL_REGIONS"
   "DISKS_TOTAL_GB" "E2_CPUS" "EXTERNAL_MANAGED_FORWARDING_RULES"
   "EXTERNAL_NETWORK_LB_FORWARDING_RULES" "EXTERNAL_PROTOCOL_FORWARDING_RULES"
   "EXTERNAL_VPN_GATEWAYS" "FIREWALLS" "FORWARDING_RULES"
   "GLOBAL_EXTERNAL_MANAGED_BACKEND_SERVICES"
   "GLOBAL_EXTERNAL_MANAGED_FORWARDING_RULES"
   "GLOBAL_EXTERNAL_PROXY_LB_BACKEND_SERVICES" "GLOBAL_INTERNAL_ADDRESSES"
   "GLOBAL_INTERNAL_MANAGED_BACKEND_SERVICES"
   "GLOBAL_INTERNAL_TRAFFIC_DIRECTOR_BACKEND_SERVICES" "GPUS_ALL_REGIONS"
   "HDB_TOTAL_GB" "HDB_TOTAL_IOPS" "HDB_TOTAL_THROUGHPUT" "HEALTH_CHECKS"
   "IMAGES" "INSTANCES" "INSTANCE_GROUPS" "INSTANCE_GROUP_MANAGERS"
   "INSTANCE_TEMPLATES" "INTERCONNECTS" "INTERCONNECT_ATTACHMENTS_PER_REGION"
   "INTERCONNECT_ATTACHMENTS_TOTAL_MBPS" "INTERCONNECT_TOTAL_GBPS"
   "INTERNAL_ADDRESSES" "INTERNAL_TRAFFIC_DIRECTOR_FORWARDING_RULES"
   "IN_PLACE_SNAPSHOTS" "IN_USE_ADDRESSES" "IN_USE_BACKUP_SCHEDULES"
   "IN_USE_SNAPSHOT_SCHEDULES" "LOCAL_SSD_TOTAL_GB" "M1_CPUS" "M2_CPUS"
   "M3_CPUS" "MACHINE_IMAGES" "N2A_CPUS" "N2D_CPUS" "N2_CPUS" "NETWORKS"
   "NETWORK_ATTACHMENTS" "NETWORK_ENDPOINT_GROUPS" "NETWORK_FIREWALL_POLICIES"
   "NET_LB_SECURITY_POLICIES_PER_REGION"
   "NET_LB_SECURITY_POLICY_RULES_PER_REGION"
   "NET_LB_SECURITY_POLICY_RULE_ATTRIBUTES_PER_REGION" "NODE_GROUPS"
   "NODE_TEMPLATES" "NVIDIA_A100_80GB_GPUS" "NVIDIA_A100_GPUS" "NVIDIA_K80_GPUS"
   "NVIDIA_L4_GPUS" "NVIDIA_P100_GPUS" "NVIDIA_P100_VWS_GPUS" "NVIDIA_P4_GPUS"
   "NVIDIA_P4_VWS_GPUS" "NVIDIA_T4_GPUS" "NVIDIA_T4_VWS_GPUS" "NVIDIA_V100_GPUS"
   "PACKET_MIRRORINGS" "PD_EXTREME_TOTAL_PROVISIONED_IOPS" "PREEMPTIBLE_CPUS"
   "PREEMPTIBLE_LOCAL_SSD_GB" "PREEMPTIBLE_NVIDIA_A100_80GB_GPUS"
   "PREEMPTIBLE_NVIDIA_A100_GPUS" "PREEMPTIBLE_NVIDIA_H100_GPUS"
   "PREEMPTIBLE_NVIDIA_K80_GPUS" "PREEMPTIBLE_NVIDIA_L4_GPUS"
   "PREEMPTIBLE_NVIDIA_P100_GPUS" "PREEMPTIBLE_NVIDIA_P100_VWS_GPUS"
   "PREEMPTIBLE_NVIDIA_P4_GPUS" "PREEMPTIBLE_NVIDIA_P4_VWS_GPUS"
   "PREEMPTIBLE_NVIDIA_T4_GPUS" "PREEMPTIBLE_NVIDIA_T4_VWS_GPUS"
   "PREEMPTIBLE_NVIDIA_V100_GPUS" "PREEMPTIBLE_TPU_LITE_DEVICE_V5"
   "PREEMPTIBLE_TPU_LITE_PODSLICE_V5" "PREEMPTIBLE_TPU_PODSLICE_V4"
   "PSC_ILB_CONSUMER_FORWARDING_RULES_PER_PRODUCER_NETWORK"
   "PSC_INTERNAL_LB_FORWARDING_RULES" "PUBLIC_ADVERTISED_PREFIXES"
   "PUBLIC_DELEGATED_PREFIXES" "REGIONAL_AUTOSCALERS"
   "REGIONAL_EXTERNAL_MANAGED_BACKEND_SERVICES"
   "REGIONAL_EXTERNAL_NETWORK_LB_BACKEND_SERVICES"
   "REGIONAL_INSTANCE_GROUP_MANAGERS" "REGIONAL_INTERNAL_LB_BACKEND_SERVICES"
   "REGIONAL_INTERNAL_MANAGED_BACKEND_SERVICES"
   "REGIONAL_INTERNAL_TRAFFIC_DIRECTOR_BACKEND_SERVICES" "RESERVATIONS"
   "RESOURCE_POLICIES" "ROUTERS" "ROUTES" "SECURITY_POLICIES"
   "SECURITY_POLICIES_PER_REGION" "SECURITY_POLICY_ADVANCED_RULES_PER_REGION"
   "SECURITY_POLICY_CEVAL_RULES" "SECURITY_POLICY_RULES"
   "SECURITY_POLICY_RULES_PER_REGION" "SERVICE_ATTACHMENTS" "SNAPSHOTS"
   "SSD_TOTAL_GB" "SSL_CERTIFICATES" "SSL_POLICIES" "STATIC_ADDRESSES"
   "STATIC_BYOIP_ADDRESSES" "STATIC_EXTERNAL_IPV6_ADDRESS_RANGES" "SUBNETWORKS"
   "T2A_CPUS" "T2D_CPUS" "TARGET_HTTPS_PROXIES" "TARGET_HTTP_PROXIES"
   "TARGET_INSTANCES" "TARGET_POOLS" "TARGET_SSL_PROXIES" "TARGET_TCP_PROXIES"
   "TARGET_VPN_GATEWAYS" "TPU_LITE_DEVICE_V5" "TPU_LITE_PODSLICE_V5"
   "TPU_PODSLICE_V4" "URL_MAPS" "VARIABLE_IPV6_PUBLIC_DELEGATED_PREFIXES"
   "VPN_GATEWAYS" "VPN_TUNNELS" "XPN_SERVICE_PROJECTS"])

(defn ^Quota from-edn
  [arg]
  (global/strict! :gcp.compute.v1/Quota arg :from-edn)
  (let [builder (Quota/newBuilder)]
    (when (some? (get arg :limit))
      (.setLimit builder (double (get arg :limit))))
    (when (some? (get arg :metric)) (.setMetric builder (get arg :metric)))
    (when (some? (get arg :owner)) (.setOwner builder (get arg :owner)))
    (when (some? (get arg :usage))
      (.setUsage builder (double (get arg :usage))))
    (.build builder)))

(defn to-edn
  [^Quota arg]
  (when arg
    (let [res (cond-> {}
                (.hasLimit arg) (assoc :limit (.getLimit arg))
                (.hasMetric arg) (assoc :metric (.getMetric arg))
                (.hasOwner arg) (assoc :owner (.getOwner arg))
                (.hasUsage arg) (assoc :usage (.getUsage arg)))]
      (global/strict! :gcp.compute.v1/Quota res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nA quotas entry.\n</pre>\n\nProtobuf type {@code google.cloud.compute.v1.Quota}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.compute.v1/Quota}
   [:limit
    {:optional true,
     :getter-doc
       "<pre>\n[Output Only] Quota limit for this metric.\n</pre>\n\n<code>optional double limit = 102976443;</code>\n\n@return The limit.",
     :setter-doc
       "<pre>\n[Output Only] Quota limit for this metric.\n</pre>\n\n<code>optional double limit = 102976443;</code>\n\n@param value The limit to set.\n@return This builder for chaining."}
    :f64]
   [:metric
    {:optional true,
     :getter-doc
       "<pre>\n[Output Only] Name of the quota metric.\nCheck the Metric enum for the list of possible values.\n</pre>\n\n<code>optional string metric = 533067184;</code>\n\n@return The metric.",
     :setter-doc
       "<pre>\n[Output Only] Name of the quota metric.\nCheck the Metric enum for the list of possible values.\n</pre>\n\n<code>optional string metric = 533067184;</code>\n\n@param value The metric to set.\n@return This builder for chaining."}
    [:string {:gen/max 1}]]
   [:owner
    {:optional true,
     :getter-doc
       "<pre>\n[Output Only] Owning resource. This is the resource on which this quota\nis applied.\n</pre>\n\n<code>optional string owner = 106164915;</code>\n\n@return The owner.",
     :setter-doc
       "<pre>\n[Output Only] Owning resource. This is the resource on which this quota\nis applied.\n</pre>\n\n<code>optional string owner = 106164915;</code>\n\n@param value The owner to set.\n@return This builder for chaining."}
    [:string {:gen/max 1}]]
   [:usage
    {:optional true,
     :getter-doc
       "<pre>\n[Output Only] Current usage of this metric.\n</pre>\n\n<code>optional double usage = 111574433;</code>\n\n@return The usage.",
     :setter-doc
       "<pre>\n[Output Only] Current usage of this metric.\n</pre>\n\n<code>optional double usage = 111574433;</code>\n\n@param value The usage to set.\n@return This builder for chaining."}
    :f64]])

(global/include-registry! "gcp.compute.v1.Quota"
                          {:gcp.compute.v1/Quota schema,
                           :gcp.compute.v1/Quota.Metric Metric-schema})