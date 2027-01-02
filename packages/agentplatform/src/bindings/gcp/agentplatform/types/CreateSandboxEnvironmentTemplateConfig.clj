;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.agentplatform.types.CreateSandboxEnvironmentTemplateConfig
  {:doc "Config for creating a Sandbox Template."
   :file-git-sha "48c09a6aebaf2286b199a08819fbf4ae85e5f47f"
   :fqcn
     "com.google.cloud.agentplatform.types.CreateSandboxEnvironmentTemplateConfig"
   :gcp.dev/certification
     {:base-seed 1798888671992
      :manifest "3f6d082d-38ce-5d43-b713-828ca25568ba"
      :passed-stages
        {:smoke 1798888671992 :standard 1798888671993 :stress 1798888671994}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-02T11:17:52.017821875Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let some? when])
  (:require
    [gcp.agentplatform.types.PrivateServiceConnectConfig :as
     PrivateServiceConnectConfig]
    [gcp.agentplatform.types.SandboxEnvironmentTemplateCustomContainerEnvironment
     :as SandboxEnvironmentTemplateCustomContainerEnvironment]
    [gcp.agentplatform.types.SandboxEnvironmentTemplateDefaultContainerEnvironment
     :as SandboxEnvironmentTemplateDefaultContainerEnvironment]
    [gcp.agentplatform.types.SandboxEnvironmentTemplateEgressControlConfig :as
     SandboxEnvironmentTemplateEgressControlConfig]
    [gcp.genai.types.HttpOptions :as HttpOptions]
    [gcp.global :as global])
  (:import [com.google.cloud.agentplatform.types
            CreateSandboxEnvironmentTemplateConfig
            CreateSandboxEnvironmentTemplateConfig$Builder]))

(declare from-edn to-edn)

(defn ^CreateSandboxEnvironmentTemplateConfig from-edn
  [arg]
  (global/strict!
    :gcp.agentplatform.types/CreateSandboxEnvironmentTemplateConfig
    arg
    :from-edn)
  (let [builder (CreateSandboxEnvironmentTemplateConfig/builder)]
    (when (some? (get arg :customContainerEnvironment))
      (.customContainerEnvironment
        builder
        (SandboxEnvironmentTemplateCustomContainerEnvironment/from-edn
          (get arg :customContainerEnvironment))))
    (when (some? (get arg :defaultContainerEnvironment))
      (.defaultContainerEnvironment
        builder
        (SandboxEnvironmentTemplateDefaultContainerEnvironment/from-edn
          (get arg :defaultContainerEnvironment))))
    (when (some? (get arg :egressControlConfig))
      (.egressControlConfig
        builder
        (SandboxEnvironmentTemplateEgressControlConfig/from-edn
          (get arg :egressControlConfig))))
    (when (some? (get arg :httpOptions))
      (.httpOptions builder (HttpOptions/from-edn (get arg :httpOptions))))
    (when (some? (get arg :ingressControlConfig))
      (.ingressControlConfig builder
                             (PrivateServiceConnectConfig/from-edn
                               (get arg :ingressControlConfig))))
    (when (some? (get arg :waitForCompletion))
      (.waitForCompletion builder (get arg :waitForCompletion)))
    (.build builder)))

(defn to-edn
  [^CreateSandboxEnvironmentTemplateConfig arg]
  (when arg
    (let
      [res (cond-> {}
             (.isPresent (.customContainerEnvironment arg))
               (assoc :customContainerEnvironment
                 (when (.isPresent (.customContainerEnvironment arg))
                   (SandboxEnvironmentTemplateCustomContainerEnvironment/to-edn
                     (.get (.customContainerEnvironment arg)))))
             (.isPresent (.defaultContainerEnvironment arg))
               (assoc :defaultContainerEnvironment
                 (when (.isPresent (.defaultContainerEnvironment arg))
                   (SandboxEnvironmentTemplateDefaultContainerEnvironment/to-edn
                     (.get (.defaultContainerEnvironment arg)))))
             (.isPresent (.egressControlConfig arg))
               (assoc :egressControlConfig
                 (when (.isPresent (.egressControlConfig arg))
                   (SandboxEnvironmentTemplateEgressControlConfig/to-edn
                     (.get (.egressControlConfig arg)))))
             (.isPresent (.httpOptions arg))
               (assoc :httpOptions
                 (when (.isPresent (.httpOptions arg))
                   (HttpOptions/to-edn (.get (.httpOptions arg)))))
             (.isPresent (.ingressControlConfig arg))
               (assoc :ingressControlConfig
                 (when (.isPresent (.ingressControlConfig arg))
                   (PrivateServiceConnectConfig/to-edn
                     (.get (.ingressControlConfig arg)))))
             (.isPresent (.waitForCompletion arg))
               (assoc :waitForCompletion
                 (when (.isPresent (.waitForCompletion arg))
                   (.get (.waitForCompletion arg)))))]
      (global/strict!
        :gcp.agentplatform.types/CreateSandboxEnvironmentTemplateConfig
        res
        :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc "Config for creating a Sandbox Template.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.agentplatform.types/CreateSandboxEnvironmentTemplateConfig}
   [:customContainerEnvironment
    {:optional true,
     :doc
       "Setter for customContainerEnvironment.\n\ncustomContainerEnvironment: The custom container environment for the sandbox template."}
    :gcp.agentplatform.types/SandboxEnvironmentTemplateCustomContainerEnvironment]
   [:defaultContainerEnvironment
    {:optional true,
     :doc
       "Setter for defaultContainerEnvironment.\n\ndefaultContainerEnvironment: The default container environment for the sandbox template."}
    :gcp.agentplatform.types/SandboxEnvironmentTemplateDefaultContainerEnvironment]
   [:egressControlConfig
    {:optional true,
     :doc
       "Setter for egressControlConfig.\n\negressControlConfig: The egress control config for the sandbox template."}
    :gcp.agentplatform.types/SandboxEnvironmentTemplateEgressControlConfig]
   [:httpOptions
    {:optional true,
     :doc
       "Setter for httpOptions.\n\nhttpOptions: Used to override HTTP request options."}
    :gcp.genai.types/HttpOptions]
   [:ingressControlConfig
    {:optional true,
     :doc
       "Setter for ingressControlConfig.\n\ningressControlConfig: The ingress control config for the sandbox template."}
    :gcp.agentplatform.types/PrivateServiceConnectConfig]
   [:waitForCompletion
    {:optional true,
     :doc
       "Setter for waitForCompletion.\n\nwaitForCompletion: Waits for the operation to complete before returning."}
    :boolean]])

(global/include-registry!
  "gcp.agentplatform.types.CreateSandboxEnvironmentTemplateConfig"
  {:gcp.agentplatform.types/CreateSandboxEnvironmentTemplateConfig schema})