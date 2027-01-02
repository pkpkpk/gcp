;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.agentplatform.types.SandboxEnvironmentTemplateEgressControlConfig
  {:doc "Configuration for egress control of sandbox instances."
   :file-git-sha "48c09a6aebaf2286b199a08819fbf4ae85e5f47f"
   :fqcn
     "com.google.cloud.agentplatform.types.SandboxEnvironmentTemplateEgressControlConfig"
   :gcp.dev/certification
     {:base-seed 1798888670736
      :manifest "3f6d082d-38ce-5d43-b713-828ca25568ba"
      :passed-stages
        {:smoke 1798888670736 :standard 1798888670737 :stress 1798888670738}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-02T11:17:50.742641149Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let mapv seq some? when])
  (:require
    [gcp.agentplatform.types.SandboxEnvironmentTemplateEgressControlConfigDnsPeeringConfig
     :as SandboxEnvironmentTemplateEgressControlConfigDnsPeeringConfig]
    [gcp.global :as global])
  (:import [com.google.cloud.agentplatform.types
            SandboxEnvironmentTemplateEgressControlConfig
            SandboxEnvironmentTemplateEgressControlConfig$Builder]))

(declare from-edn to-edn)

(defn ^SandboxEnvironmentTemplateEgressControlConfig from-edn
  [arg]
  (global/strict!
    :gcp.agentplatform.types/SandboxEnvironmentTemplateEgressControlConfig
    arg
    :from-edn)
  (let [builder (SandboxEnvironmentTemplateEgressControlConfig/builder)]
    (when (seq (get arg :dnsPeeringConfigs))
      (.dnsPeeringConfigs
        builder
        (mapv
          SandboxEnvironmentTemplateEgressControlConfigDnsPeeringConfig/from-edn
          (get arg :dnsPeeringConfigs))))
    (when (some? (get arg :internetAccess))
      (.internetAccess builder (get arg :internetAccess)))
    (when (some? (get arg :networkAttachment))
      (.networkAttachment builder (get arg :networkAttachment)))
    (.build builder)))

(defn to-edn
  [^SandboxEnvironmentTemplateEgressControlConfig arg]
  (when arg
    (let
      [res
         (cond-> {}
           (.isPresent (.dnsPeeringConfigs arg))
             (assoc :dnsPeeringConfigs
               (when (.isPresent (.dnsPeeringConfigs arg))
                 (mapv
                   SandboxEnvironmentTemplateEgressControlConfigDnsPeeringConfig/to-edn
                   (.get (.dnsPeeringConfigs arg)))))
           (.isPresent (.internetAccess arg)) (assoc :internetAccess
                                                (when (.isPresent
                                                        (.internetAccess arg))
                                                  (.get (.internetAccess arg))))
           (.isPresent (.networkAttachment arg))
             (assoc :networkAttachment
               (when (.isPresent (.networkAttachment arg))
                 (.get (.networkAttachment arg)))))]
      (global/strict!
        :gcp.agentplatform.types/SandboxEnvironmentTemplateEgressControlConfig
        res
        :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc "Configuration for egress control of sandbox instances.",
    :gcp/category :accessor-with-builder,
    :gcp/key
      :gcp.agentplatform.types/SandboxEnvironmentTemplateEgressControlConfig}
   [:dnsPeeringConfigs
    {:optional true,
     :doc
       "Setter for dnsPeeringConfigs.\n\ndnsPeeringConfigs: Optional. DNS peering configurations that allow sandbox egress to\nresolve customer-internal domains via the customer VPC."}
    [:sequential {:min 1, :gen/max 2}
     :gcp.agentplatform.types/SandboxEnvironmentTemplateEgressControlConfigDnsPeeringConfig]]
   [:internetAccess
    {:optional true,
     :doc
       "Setter for internetAccess.\n\ninternetAccess: Optional. Whether to allow internet access."}
    :boolean]
   [:networkAttachment
    {:optional true,
     :doc
       "Setter for networkAttachment.\n\nnetworkAttachment: Optional. The name of the customer VPC `NetworkAttachment` used to draw\na PSC interface IP into the customer VPC for sandbox egress."}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry!
  "gcp.agentplatform.types.SandboxEnvironmentTemplateEgressControlConfig"
  {:gcp.agentplatform.types/SandboxEnvironmentTemplateEgressControlConfig
     schema})