;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.compute.v1.Denied
  {:doc "<pre>\n</pre>\n\nProtobuf type {@code google.cloud.compute.v1.Denied}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.compute.v1.Denied"
   :gcp.dev/certification
     {:base-seed 1798810103378
      :manifest "0d7d1630-c692-5ac3-a86c-a90a31a782c7"
      :passed-stages
        {:smoke 1798810103378 :standard 1798810103379 :stress 1798810103380}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T13:28:23.386697600Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let seq some? when])
  (:require [gcp.foreign.com.google.protobuf :as protobuf]
            [gcp.global :as global])
  (:import [com.google.cloud.compute.v1 Denied Denied$Builder]
           [com.google.protobuf ProtocolStringList]))

(declare from-edn to-edn)

(defn ^Denied from-edn
  [arg]
  (global/strict! :gcp.compute.v1/Denied arg :from-edn)
  (let [builder (Denied/newBuilder)]
    (when (some? (get arg :iPProtocol))
      (.setIPProtocol builder (get arg :iPProtocol)))
    (when (seq (get arg :ports)) (.addAllPorts builder (seq (get arg :ports))))
    (.build builder)))

(defn to-edn
  [^Denied arg]
  (when arg
    (let [res (cond-> {}
                (.hasIPProtocol arg) (assoc :iPProtocol (.getIPProtocol arg))
                (seq (.getPortsList arg)) (assoc :ports
                                            (protobuf/ProtocolStringList-to-edn
                                              (.getPortsList arg))))]
      (global/strict! :gcp.compute.v1/Denied res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\n</pre>\n\nProtobuf type {@code google.cloud.compute.v1.Denied}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.compute.v1/Denied}
   [:iPProtocol
    {:optional true,
     :getter-doc
       "<pre>\nThe IP protocol to which this rule applies. The protocol type is\nrequired when creating a firewall rule. This value can either be one of the\nfollowing well known protocol strings (tcp, udp,icmp, esp, ah, ipip,sctp) or the IP protocol number.\n</pre>\n\n<code>optional string I_p_protocol = 488094525;</code>\n\n@return The iPProtocol.",
     :setter-doc
       "<pre>\nThe IP protocol to which this rule applies. The protocol type is\nrequired when creating a firewall rule. This value can either be one of the\nfollowing well known protocol strings (tcp, udp,icmp, esp, ah, ipip,sctp) or the IP protocol number.\n</pre>\n\n<code>optional string I_p_protocol = 488094525;</code>\n\n@param value The iPProtocol to set.\n@return This builder for chaining."}
    [:string {:gen/max 1}]]
   [:ports
    {:optional true,
     :getter-doc
       "<pre>\nAn optional list of ports to which this rule applies.\nThis field is only applicable for the UDP or TCP protocol.\nEach entry must be either an integer or a range.\nIf not specified, this rule applies to connections through any port.\n\nExample inputs include: [\"22\"], [\"80\",\"443\"],\nand [\"12345-12349\"].\n</pre>\n\n<code>repeated string ports = 106854418;</code>\n\n@return A list containing the ports.",
     :setter-doc
       "<pre>\nAn optional list of ports to which this rule applies.\nThis field is only applicable for the UDP or TCP protocol.\nEach entry must be either an integer or a range.\nIf not specified, this rule applies to connections through any port.\n\nExample inputs include: [\"22\"], [\"80\",\"443\"],\nand [\"12345-12349\"].\n</pre>\n\n<code>repeated string ports = 106854418;</code>\n\n@param values The ports to add.\n@return This builder for chaining."}
    :gcp.foreign.com.google.protobuf/ProtocolStringList]])

(global/include-registry! "gcp.compute.v1.Denied"
                          {:gcp.compute.v1/Denied schema})