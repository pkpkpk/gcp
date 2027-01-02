;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.compute.v1.FirewallPolicyRuleMatcherLayer4Config
  {:doc
     "Protobuf type `google.cloud.compute.v1.FirewallPolicyRuleMatcherLayer4Config`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.compute.v1.FirewallPolicyRuleMatcherLayer4Config"
   :gcp.dev/certification
     {:base-seed 1798842823593
      :manifest "0d7d1630-c692-5ac3-a86c-a90a31a782c7"
      :passed-stages
        {:smoke 1798842823593 :standard 1798842823594 :stress 1798842823595}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:33:43.604321624Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let seq some? when])
  (:require [gcp.foreign.com.google.protobuf :as protobuf]
            [gcp.global :as global])
  (:import [com.google.cloud.compute.v1 FirewallPolicyRuleMatcherLayer4Config
            FirewallPolicyRuleMatcherLayer4Config$Builder]
           [com.google.protobuf ProtocolStringList]))

(declare from-edn to-edn)

(defn ^FirewallPolicyRuleMatcherLayer4Config from-edn
  [arg]
  (global/strict! :gcp.compute.v1/FirewallPolicyRuleMatcherLayer4Config
                  arg
                  :from-edn)
  (let [builder (FirewallPolicyRuleMatcherLayer4Config/newBuilder)]
    (when (some? (get arg :ipProtocol))
      (.setIpProtocol builder (get arg :ipProtocol)))
    (when (seq (get arg :ports)) (.addAllPorts builder (seq (get arg :ports))))
    (.build builder)))

(defn to-edn
  [^FirewallPolicyRuleMatcherLayer4Config arg]
  (when arg
    (let [res (cond-> {}
                (.hasIpProtocol arg) (assoc :ipProtocol (.getIpProtocol arg))
                (seq (.getPortsList arg)) (assoc :ports
                                            (protobuf/ProtocolStringList-to-edn
                                              (.getPortsList arg))))]
      (global/strict! :gcp.compute.v1/FirewallPolicyRuleMatcherLayer4Config
                      res
                      :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Protobuf type `google.cloud.compute.v1.FirewallPolicyRuleMatcherLayer4Config`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.compute.v1/FirewallPolicyRuleMatcherLayer4Config}
   [:ipProtocol
    {:optional true,
     :doc
       "The IP protocol to which this rule applies. The protocol type is\nrequired when creating a firewall rule. This value can either be\none of the following well known protocol strings (tcp,udp, icmp, esp,ah, ipip, sctp), or the IP\nprotocol number.\n\n`optional string ip_protocol = 475958960;`"}
    [:string {:gen/max 1}]]
   [:ports
    {:optional true,
     :doc
       "An optional list of ports to which this rule applies. This field is\nonly applicable for UDP or TCP protocol. Each entry must be either\nan integer or a range. If not specified, this rule applies to\nconnections through any port.\n\nExample inputs include: [\"22\"],[\"80\",\"443\"], and [\"12345-12349\"].\n\n`repeated string ports = 106854418;`"}
    :gcp.foreign.com.google.protobuf/ProtocolStringList]])

(global/include-registry! "gcp.compute.v1.FirewallPolicyRuleMatcherLayer4Config"
                          {:gcp.compute.v1/FirewallPolicyRuleMatcherLayer4Config
                             schema})