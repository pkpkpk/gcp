;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.agentplatform.types.SandboxEnvironmentTemplate
  {:doc "A sandbox environment template."
   :file-git-sha "48c09a6aebaf2286b199a08819fbf4ae85e5f47f"
   :fqcn "com.google.cloud.agentplatform.types.SandboxEnvironmentTemplate"
   :gcp.dev/certification
     {:base-seed 1798888670937
      :manifest "3f6d082d-38ce-5d43-b713-828ca25568ba"
      :passed-stages
        {:smoke 1798888670937 :standard 1798888670938 :stress 1798888670939}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-02T11:17:50.969415913Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get instance? let some? when])
  (:require
    [gcp.agentplatform.types.PrivateServiceConnectConfig :as
     PrivateServiceConnectConfig]
    [gcp.agentplatform.types.SandboxEnvironmentTemplateCustomContainerEnvironment
     :as SandboxEnvironmentTemplateCustomContainerEnvironment]
    [gcp.agentplatform.types.SandboxEnvironmentTemplateDefaultContainerEnvironment
     :as SandboxEnvironmentTemplateDefaultContainerEnvironment]
    [gcp.agentplatform.types.SandboxEnvironmentTemplateEgressControlConfig :as
     SandboxEnvironmentTemplateEgressControlConfig]
    [gcp.agentplatform.types.SandboxEnvironmentTemplatePersistentDiskConfig :as
     SandboxEnvironmentTemplatePersistentDiskConfig]
    [gcp.agentplatform.types.SandboxEnvironmentTemplateState :as
     SandboxEnvironmentTemplateState]
    [gcp.agentplatform.types.SandboxEnvironmentTemplateWarmPoolConfig :as
     SandboxEnvironmentTemplateWarmPoolConfig]
    [gcp.global :as global])
  (:import [com.google.cloud.agentplatform.types SandboxEnvironmentTemplate
            SandboxEnvironmentTemplate$Builder]))

(declare from-edn to-edn)

(defn ^SandboxEnvironmentTemplate from-edn
  [arg]
  (global/strict! :gcp.agentplatform.types/SandboxEnvironmentTemplate
                  arg
                  :from-edn)
  (let [builder (SandboxEnvironmentTemplate/builder)]
    (when (some? (get arg :createTime))
      (.createTime builder
                   (if (instance? java.time.Instant (get arg :createTime))
                     (get arg :createTime)
                     (.toInstant (get arg :createTime)))))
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
    (when (some? (get arg :displayName))
      (.displayName builder (get arg :displayName)))
    (when (some? (get arg :egressControlConfig))
      (.egressControlConfig
        builder
        (SandboxEnvironmentTemplateEgressControlConfig/from-edn
          (get arg :egressControlConfig))))
    (when (some? (get arg :ingressControlConfig))
      (.ingressControlConfig builder
                             (PrivateServiceConnectConfig/from-edn
                               (get arg :ingressControlConfig))))
    (when (some? (get arg :name)) (.name builder (get arg :name)))
    (when (some? (get arg :persistentDiskConfig))
      (.persistentDiskConfig
        builder
        (SandboxEnvironmentTemplatePersistentDiskConfig/from-edn
          (get arg :persistentDiskConfig))))
    (when (some? (get arg :state))
      (.state builder
              (SandboxEnvironmentTemplateState/from-edn (get arg :state))))
    (when (some? (get arg :updateTime))
      (.updateTime builder
                   (if (instance? java.time.Instant (get arg :updateTime))
                     (get arg :updateTime)
                     (.toInstant (get arg :updateTime)))))
    (when (some? (get arg :useGkeTd)) (.useGkeTd builder (get arg :useGkeTd)))
    (when (some? (get arg :warmPoolConfig))
      (.warmPoolConfig builder
                       (SandboxEnvironmentTemplateWarmPoolConfig/from-edn
                         (get arg :warmPoolConfig))))
    (.build builder)))

(defn to-edn
  [^SandboxEnvironmentTemplate arg]
  (when arg
    (let
      [res
         (cond-> {}
           (.isPresent (.createTime arg)) (assoc :createTime
                                            (when (.isPresent (.createTime arg))
                                              (.get (.createTime arg))))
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
           (.isPresent (.displayName arg))
             (assoc :displayName
               (when (.isPresent (.displayName arg)) (.get (.displayName arg))))
           (.isPresent (.egressControlConfig arg))
             (assoc :egressControlConfig
               (when (.isPresent (.egressControlConfig arg))
                 (SandboxEnvironmentTemplateEgressControlConfig/to-edn
                   (.get (.egressControlConfig arg)))))
           (.isPresent (.ingressControlConfig arg))
             (assoc :ingressControlConfig
               (when (.isPresent (.ingressControlConfig arg))
                 (PrivateServiceConnectConfig/to-edn
                   (.get (.ingressControlConfig arg)))))
           (.isPresent (.name arg))
             (assoc :name (when (.isPresent (.name arg)) (.get (.name arg))))
           (.isPresent (.persistentDiskConfig arg))
             (assoc :persistentDiskConfig
               (when (.isPresent (.persistentDiskConfig arg))
                 (SandboxEnvironmentTemplatePersistentDiskConfig/to-edn
                   (.get (.persistentDiskConfig arg)))))
           (.isPresent (.state arg)) (assoc :state
                                       (when (.isPresent (.state arg))
                                         (SandboxEnvironmentTemplateState/to-edn
                                           (.get (.state arg)))))
           (.isPresent (.updateTime arg)) (assoc :updateTime
                                            (when (.isPresent (.updateTime arg))
                                              (.get (.updateTime arg))))
           (.isPresent (.useGkeTd arg)) (assoc :useGkeTd
                                          (when (.isPresent (.useGkeTd arg))
                                            (.get (.useGkeTd arg))))
           (.isPresent (.warmPoolConfig arg))
             (assoc :warmPoolConfig
               (when (.isPresent (.warmPoolConfig arg))
                 (SandboxEnvironmentTemplateWarmPoolConfig/to-edn
                   (.get (.warmPoolConfig arg))))))]
      (global/strict! :gcp.agentplatform.types/SandboxEnvironmentTemplate
                      res
                      :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc "A sandbox environment template.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.agentplatform.types/SandboxEnvironmentTemplate}
   [:createTime
    {:optional true,
     :doc
       "Setter for createTime.\n\ncreateTime: Output only. The timestamp when this SandboxEnvironmentTemplate was created."}
    :inst]
   [:customContainerEnvironment
    {:optional true,
     :doc
       "Setter for customContainerEnvironment.\n\ncustomContainerEnvironment: The sandbox environment for custom container workloads."}
    :gcp.agentplatform.types/SandboxEnvironmentTemplateCustomContainerEnvironment]
   [:defaultContainerEnvironment
    {:optional true,
     :doc
       "Setter for defaultContainerEnvironment.\n\ndefaultContainerEnvironment: The sandbox environment for default container workloads."}
    :gcp.agentplatform.types/SandboxEnvironmentTemplateDefaultContainerEnvironment]
   [:displayName
    {:optional true,
     :doc
       "Setter for displayName.\n\ndisplayName: Required. The display name of the SandboxEnvironmentTemplate."}
    [:string {:min 1, :gen/max 1}]]
   [:egressControlConfig
    {:optional true,
     :doc
       "Setter for egressControlConfig.\n\negressControlConfig: Optional. The configuration for egress control of this template."}
    :gcp.agentplatform.types/SandboxEnvironmentTemplateEgressControlConfig]
   [:ingressControlConfig
    {:optional true,
     :doc
       "Setter for ingressControlConfig.\n\ningressControlConfig: Optional. The configuration for private ingress (PSC-E) of this\ntemplate. When set, the sandbox router is exposed privately via a PSC service attachment so\nVPC-SC customers can connect from their VPC over a private endpoint instead of the public\ninternet. The resulting service attachment is surfaced on\n`SandboxEnvironment.connection_info.service_attachment`. Only the PSC-E\n(service-attachment/ingress) portion of `PrivateServiceConnectConfig` applies here:\n`enable_private_service_connect` and `project_allowlist` (the consumer projects allowed to\nconnect). The nested `psc_interface_config` (PSC-I / egress) is not used for sandbox ingress;\nsandbox egress is configured via `egress_control_config` instead."}
    :gcp.agentplatform.types/PrivateServiceConnectConfig]
   [:name
    {:optional true,
     :doc
       "Setter for name.\n\nname: Identifier. The resource name of the SandboxEnvironmentTemplate. Format:\n`projects/{project}/locations/{location}/reasoningEngines/{reasoning_engine}/sandboxEnvironmentTemplates/{sandbox_environment_template}`"}
    [:string {:min 1, :gen/max 1}]]
   [:persistentDiskConfig
    {:optional true,
     :doc
       "Setter for persistentDiskConfig.\n\npersistentDiskConfig: Optional. Configuration for attaching a persistent disk (PD) to each\nSandboxEnvironment created from this template. When unset (or when `enabled` is `false`),\nsandboxes created from this template are not backed by a persistent disk and rely on\nephemeral storage only. See PersistentDiskConfig for details."}
    :gcp.agentplatform.types/SandboxEnvironmentTemplatePersistentDiskConfig]
   [:state
    {:optional true,
     :doc
       "Setter for state.\n\nstate: Output only. The state of the sandbox environment template."}
    :gcp.agentplatform.types/SandboxEnvironmentTemplateState]
   [:updateTime
    {:optional true,
     :doc
       "Setter for updateTime.\n\nupdateTime: Output only. The timestamp when this SandboxEnvironmentTemplate was most\nrecently updated."}
    :inst]
   [:useGkeTd
    {:optional true,
     :doc
       "Setter for useGkeTd.\n\nuseGkeTd: Optional. Immutable. Whether to provision the SandboxEnvironmentTemplate via the\nGKE TD pool."}
    :boolean]
   [:warmPoolConfig
    {:optional true,
     :doc
       "Setter for warmPoolConfig.\n\nwarmPoolConfig: Optional. The configuration for the warm pool of this template."}
    :gcp.agentplatform.types/SandboxEnvironmentTemplateWarmPoolConfig]])

(global/include-registry! "gcp.agentplatform.types.SandboxEnvironmentTemplate"
                          {:gcp.agentplatform.types/SandboxEnvironmentTemplate
                             schema})