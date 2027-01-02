;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.compute.v1.Allowed
  {:doc "Protobuf type `google.cloud.compute.v1.Allowed`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.compute.v1.Allowed"
   :gcp.dev/certification
     {:base-seed 1798842829963
      :manifest "0d7d1630-c692-5ac3-a86c-a90a31a782c7"
      :passed-stages
        {:smoke 1798842829963 :standard 1798842829964 :stress 1798842829965}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:33:49.970677584Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let seq some? when])
  (:require [gcp.foreign.com.google.protobuf :as protobuf]
            [gcp.global :as global])
  (:import [com.google.cloud.compute.v1 Allowed Allowed$Builder]
           [com.google.protobuf ProtocolStringList]))

(declare from-edn to-edn)

(defn ^Allowed from-edn
  [arg]
  (global/strict! :gcp.compute.v1/Allowed arg :from-edn)
  (let [builder (Allowed/newBuilder)]
    (when (some? (get arg :iPProtocol))
      (.setIPProtocol builder (get arg :iPProtocol)))
    (when (seq (get arg :ports)) (.addAllPorts builder (seq (get arg :ports))))
    (.build builder)))

(defn to-edn
  [^Allowed arg]
  (when arg
    (let [res (cond-> {}
                (.hasIPProtocol arg) (assoc :iPProtocol (.getIPProtocol arg))
                (seq (.getPortsList arg)) (assoc :ports
                                            (protobuf/ProtocolStringList-to-edn
                                              (.getPortsList arg))))]
      (global/strict! :gcp.compute.v1/Allowed res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc "Protobuf type `google.cloud.compute.v1.Allowed`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.compute.v1/Allowed}
   [:iPProtocol
    {:optional true,
     :doc
       "The IP protocol to which this rule applies. The protocol type is\nrequired when creating a firewall rule. This value can either be one of the\nfollowing well known protocol strings (tcp, udp,icmp, esp, ah, ipip,sctp) or the IP protocol number.\n\n`optional string I_p_protocol = 488094525;`"}
    [:string {:gen/max 1}]]
   [:ports
    {:optional true,
     :doc
       "An optional list of ports to which this rule applies.\nThis field is only applicable for the UDP or TCP protocol.\nEach entry must be either an integer or a range.\nIf not specified, this rule applies to connections through any port.\n\nExample inputs include: [\"22\"], [\"80\",\"443\"],\nand [\"12345-12349\"].\n\n`repeated string ports = 106854418;`"}
    :gcp.foreign.com.google.protobuf/ProtocolStringList]])

(global/include-registry! "gcp.compute.v1.Allowed"
                          {:gcp.compute.v1/Allowed schema})