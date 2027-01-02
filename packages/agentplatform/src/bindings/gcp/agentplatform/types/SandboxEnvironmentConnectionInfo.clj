;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.agentplatform.types.SandboxEnvironmentConnectionInfo
  {:doc "The connection information of the SandboxEnvironment."
   :file-git-sha "48c09a6aebaf2286b199a08819fbf4ae85e5f47f"
   :fqcn "com.google.cloud.agentplatform.types.SandboxEnvironmentConnectionInfo"
   :gcp.dev/certification
     {:base-seed 1798888672496
      :manifest "3f6d082d-38ce-5d43-b713-828ca25568ba"
      :passed-stages
        {:smoke 1798888672496 :standard 1798888672497 :stress 1798888672498}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-02T11:17:52.500844524Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let some? when])
  (:require [gcp.global :as global])
  (:import [com.google.cloud.agentplatform.types
            SandboxEnvironmentConnectionInfo
            SandboxEnvironmentConnectionInfo$Builder]))

(declare from-edn to-edn)

(defn ^SandboxEnvironmentConnectionInfo from-edn
  [arg]
  (global/strict! :gcp.agentplatform.types/SandboxEnvironmentConnectionInfo
                  arg
                  :from-edn)
  (let [builder (SandboxEnvironmentConnectionInfo/builder)]
    (when (some? (get arg :loadBalancerHostname))
      (.loadBalancerHostname builder (get arg :loadBalancerHostname)))
    (when (some? (get arg :loadBalancerIp))
      (.loadBalancerIp builder (get arg :loadBalancerIp)))
    (when (some? (get arg :routingToken))
      (.routingToken builder (get arg :routingToken)))
    (when (some? (get arg :sandboxInternalIp))
      (.sandboxInternalIp builder (get arg :sandboxInternalIp)))
    (when (some? (get arg :serviceAttachment))
      (.serviceAttachment builder (get arg :serviceAttachment)))
    (.build builder)))

(defn to-edn
  [^SandboxEnvironmentConnectionInfo arg]
  (when arg
    (let [res (cond-> {}
                (.isPresent (.loadBalancerHostname arg))
                  (assoc :loadBalancerHostname
                    (when (.isPresent (.loadBalancerHostname arg))
                      (.get (.loadBalancerHostname arg))))
                (.isPresent (.loadBalancerIp arg))
                  (assoc :loadBalancerIp
                    (when (.isPresent (.loadBalancerIp arg))
                      (.get (.loadBalancerIp arg))))
                (.isPresent (.routingToken arg))
                  (assoc :routingToken
                    (when (.isPresent (.routingToken arg))
                      (.get (.routingToken arg))))
                (.isPresent (.sandboxInternalIp arg))
                  (assoc :sandboxInternalIp
                    (when (.isPresent (.sandboxInternalIp arg))
                      (.get (.sandboxInternalIp arg))))
                (.isPresent (.serviceAttachment arg))
                  (assoc :serviceAttachment
                    (when (.isPresent (.serviceAttachment arg))
                      (.get (.serviceAttachment arg)))))]
      (global/strict! :gcp.agentplatform.types/SandboxEnvironmentConnectionInfo
                      res
                      :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc "The connection information of the SandboxEnvironment.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.agentplatform.types/SandboxEnvironmentConnectionInfo}
   [:loadBalancerHostname
    {:optional true,
     :doc
       "Setter for loadBalancerHostname.\n\nloadBalancerHostname: Output only. The hostname of the load balancer."}
    [:string {:min 1, :gen/max 1}]]
   [:loadBalancerIp
    {:optional true,
     :doc
       "Setter for loadBalancerIp.\n\nloadBalancerIp: Output only. The IP address of the load balancer."}
    [:string {:min 1, :gen/max 1}]]
   [:routingToken
    {:optional true,
     :doc
       "Setter for routingToken.\n\nroutingToken: Output only. The routing token for the SandboxEnvironment."}
    [:string {:min 1, :gen/max 1}]]
   [:sandboxInternalIp
    {:optional true,
     :doc
       "Setter for sandboxInternalIp.\n\nsandboxInternalIp: Output only. The internal IP address of the SandboxEnvironment."}
    [:string {:min 1, :gen/max 1}]]
   [:serviceAttachment
    {:optional true,
     :doc
       "Setter for serviceAttachment.\n\nserviceAttachment: Output only. The name of the PSC-E service attachment created for\nprivate ingress to this SandboxEnvironment. Only populated when the template enables private\ningress (see SandboxEnvironmentTemplate.ingress_control_config). VPC-SC customers use this to\ncreate a PSC endpoint in their VPC."}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry!
  "gcp.agentplatform.types.SandboxEnvironmentConnectionInfo"
  {:gcp.agentplatform.types/SandboxEnvironmentConnectionInfo schema})