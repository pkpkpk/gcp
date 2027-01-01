;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.compute.v1.AliasIpRange
  {:doc
     "<pre>\nAn alias IP range attached to an instance's network interface.\n</pre>\n\nProtobuf type {@code google.cloud.compute.v1.AliasIpRange}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.compute.v1.AliasIpRange"
   :gcp.dev/certification
     {:base-seed 1798810098319
      :manifest "0d7d1630-c692-5ac3-a86c-a90a31a782c7"
      :passed-stages
        {:smoke 1798810098319 :standard 1798810098320 :stress 1798810098321}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T13:28:18.322710414Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let some? when])
  (:require [gcp.global :as global])
  (:import [com.google.cloud.compute.v1 AliasIpRange AliasIpRange$Builder]))

(declare from-edn to-edn)

(defn ^AliasIpRange from-edn
  [arg]
  (global/strict! :gcp.compute.v1/AliasIpRange arg :from-edn)
  (let [builder (AliasIpRange/newBuilder)]
    (when (some? (get arg :ipCidrRange))
      (.setIpCidrRange builder (get arg :ipCidrRange)))
    (when (some? (get arg :subnetworkRangeName))
      (.setSubnetworkRangeName builder (get arg :subnetworkRangeName)))
    (.build builder)))

(defn to-edn
  [^AliasIpRange arg]
  (when arg
    (let [res (cond-> {}
                (.hasIpCidrRange arg) (assoc :ipCidrRange (.getIpCidrRange arg))
                (.hasSubnetworkRangeName arg) (assoc :subnetworkRangeName
                                                (.getSubnetworkRangeName arg)))]
      (global/strict! :gcp.compute.v1/AliasIpRange res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nAn alias IP range attached to an instance's network interface.\n</pre>\n\nProtobuf type {@code google.cloud.compute.v1.AliasIpRange}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.compute.v1/AliasIpRange}
   [:ipCidrRange
    {:optional true,
     :getter-doc
       "<pre>\nThe IP alias ranges to allocate for this interface. This IP CIDR range\nmust belong to the specified subnetwork and cannot contain IP addresses\nreserved by system or used by other network interfaces. This range may be\na single IP address (such as 10.2.3.4), a netmask (such as/24) or a CIDR-formatted string (such as10.1.2.0/24).\n</pre>\n\n<code>optional string ip_cidr_range = 98117322;</code>\n\n@return The ipCidrRange.",
     :setter-doc
       "<pre>\nThe IP alias ranges to allocate for this interface. This IP CIDR range\nmust belong to the specified subnetwork and cannot contain IP addresses\nreserved by system or used by other network interfaces. This range may be\na single IP address (such as 10.2.3.4), a netmask (such as/24) or a CIDR-formatted string (such as10.1.2.0/24).\n</pre>\n\n<code>optional string ip_cidr_range = 98117322;</code>\n\n@param value The ipCidrRange to set.\n@return This builder for chaining."}
    [:string {:gen/max 1}]]
   [:subnetworkRangeName
    {:optional true,
     :getter-doc
       "<pre>\nThe name of a subnetwork secondary IP range from which to allocate an IP\nalias range. If not specified, the primary range of the subnetwork is used.\n</pre>\n\n<code>optional string subnetwork_range_name = 387995966;</code>\n\n@return The subnetworkRangeName.",
     :setter-doc
       "<pre>\nThe name of a subnetwork secondary IP range from which to allocate an IP\nalias range. If not specified, the primary range of the subnetwork is used.\n</pre>\n\n<code>optional string subnetwork_range_name = 387995966;</code>\n\n@param value The subnetworkRangeName to set.\n@return This builder for chaining."}
    [:string {:gen/max 1}]]])

(global/include-registry! "gcp.compute.v1.AliasIpRange"
                          {:gcp.compute.v1/AliasIpRange schema})