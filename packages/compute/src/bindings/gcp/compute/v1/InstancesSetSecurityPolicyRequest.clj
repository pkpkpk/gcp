;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.compute.v1.InstancesSetSecurityPolicyRequest
  {:doc
     "Protobuf type `google.cloud.compute.v1.InstancesSetSecurityPolicyRequest`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.compute.v1.InstancesSetSecurityPolicyRequest"
   :gcp.dev/certification
     {:base-seed 1798842829724
      :manifest "0d7d1630-c692-5ac3-a86c-a90a31a782c7"
      :passed-stages
        {:smoke 1798842829724 :standard 1798842829725 :stress 1798842829726}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:33:49.734746194Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let seq some? when])
  (:require [gcp.foreign.com.google.protobuf :as protobuf]
            [gcp.global :as global])
  (:import [com.google.cloud.compute.v1 InstancesSetSecurityPolicyRequest
            InstancesSetSecurityPolicyRequest$Builder]
           [com.google.protobuf ProtocolStringList]))

(declare from-edn to-edn)

(defn ^InstancesSetSecurityPolicyRequest from-edn
  [arg]
  (global/strict! :gcp.compute.v1/InstancesSetSecurityPolicyRequest
                  arg
                  :from-edn)
  (let [builder (InstancesSetSecurityPolicyRequest/newBuilder)]
    (when (seq (get arg :networkInterfaces))
      (.addAllNetworkInterfaces builder (seq (get arg :networkInterfaces))))
    (when (some? (get arg :securityPolicy))
      (.setSecurityPolicy builder (get arg :securityPolicy)))
    (.build builder)))

(defn to-edn
  [^InstancesSetSecurityPolicyRequest arg]
  (when arg
    (let [res (cond-> {}
                (seq (.getNetworkInterfacesList arg))
                  (assoc :networkInterfaces
                    (protobuf/ProtocolStringList-to-edn
                      (.getNetworkInterfacesList arg)))
                (.hasSecurityPolicy arg) (assoc :securityPolicy
                                           (.getSecurityPolicy arg)))]
      (global/strict! :gcp.compute.v1/InstancesSetSecurityPolicyRequest
                      res
                      :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Protobuf type `google.cloud.compute.v1.InstancesSetSecurityPolicyRequest`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.compute.v1/InstancesSetSecurityPolicyRequest}
   [:networkInterfaces
    {:optional true,
     :doc
       "The network interfaces that the security policy will be applied to. Network\ninterfaces use the nicN naming format. You can only set a\nsecurity policy for network interfaces with an access config.\n\n`repeated string network_interfaces = 52735243;`"}
    :gcp.foreign.com.google.protobuf/ProtocolStringList]
   [:securityPolicy
    {:optional true,
     :doc
       "A full or partial URL to a security policy to add to this instance.\nIf this field is set to an empty string it will remove the associated\nsecurity policy.\n\n`optional string security_policy = 171082513;`"}
    [:string {:gen/max 1}]]])

(global/include-registry! "gcp.compute.v1.InstancesSetSecurityPolicyRequest"
                          {:gcp.compute.v1/InstancesSetSecurityPolicyRequest
                             schema})