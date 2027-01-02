;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.compute.v1.AliasIpRange
  {:doc
     "An alias IP range attached to an instance's network interface.\n\nProtobuf type `google.cloud.compute.v1.AliasIpRange`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.compute.v1.AliasIpRange"
   :gcp.dev/certification
     {:base-seed 1798842824638
      :manifest "0d7d1630-c692-5ac3-a86c-a90a31a782c7"
      :passed-stages
        {:smoke 1798842824638 :standard 1798842824639 :stress 1798842824640}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:33:44.641696891Z"}}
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
      "An alias IP range attached to an instance's network interface.\n\nProtobuf type `google.cloud.compute.v1.AliasIpRange`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.compute.v1/AliasIpRange}
   [:ipCidrRange
    {:optional true,
     :doc
       "The IP alias ranges to allocate for this interface. This IP CIDR range\nmust belong to the specified subnetwork and cannot contain IP addresses\nreserved by system or used by other network interfaces. This range may be\na single IP address (such as 10.2.3.4), a netmask (such as/24) or a CIDR-formatted string (such as10.1.2.0/24).\n\n`optional string ip_cidr_range = 98117322;`"}
    [:string {:gen/max 1}]]
   [:subnetworkRangeName
    {:optional true,
     :doc
       "The name of a subnetwork secondary IP range from which to allocate an IP\nalias range. If not specified, the primary range of the subnetwork is used.\n\n`optional string subnetwork_range_name = 387995966;`"}
    [:string {:gen/max 1}]]])

(global/include-registry! "gcp.compute.v1.AliasIpRange"
                          {:gcp.compute.v1/AliasIpRange schema})