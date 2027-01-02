(ns gcp.agentplatform.sandbox-templates
  "Idiomatic Clojure facade for Agent Platform Sandbox Templates (`client.sandboxes.templates`)."
  (:refer-clojure :exclude [get list])
  (:require
   [gcp.agentplatform.core :as core]
   [gcp.agentplatform.types.CreateSandboxEnvironmentTemplateConfig :as CreateConfig]
   [gcp.agentplatform.types.DeleteSandboxEnvironmentTemplateConfig :as DeleteConfig]
   [gcp.agentplatform.types.DeleteSandboxEnvironmentTemplateOperation :as DeleteOp]
   [gcp.agentplatform.types.GetAgentEngineOperationConfig :as GetOpConfig]
   [gcp.agentplatform.types.GetSandboxEnvironmentTemplateConfig :as GetConfig]
   [gcp.agentplatform.types.ListSandboxEnvironmentTemplatesConfig :as ListConfig]
   [gcp.agentplatform.types.ListSandboxEnvironmentTemplatesResponse :as ListResp]
   [gcp.agentplatform.types.SandboxEnvironmentTemplate :as Template]
   [gcp.agentplatform.types.SandboxEnvironmentTemplateOperation :as TemplateOp])
  (:import
   (com.google.cloud.agentplatform Client SandboxTemplates)
   (com.google.cloud.agentplatform.types CreateSandboxEnvironmentTemplateConfig DeleteSandboxEnvironmentTemplateConfig
                                         GetAgentEngineOperationConfig GetSandboxEnvironmentTemplateConfig
                                         ListSandboxEnvironmentTemplatesConfig)))

(defn- ^SandboxTemplates svc [^Client cli]
  (.templates (.sandboxes cli)))

(defn create
  "Creates a reusable sandbox environment template.
   Returns a `:gcp.agentplatform.types/SandboxEnvironmentTemplateOperation` EDN map."
  {:gcp/contract {:args    [:or
                            [:cat :string]
                            [:cat :string :string]
                            [:cat :string :string [:maybe :gcp.agentplatform.types/CreateSandboxEnvironmentTemplateConfig]]
                            [:cat :gcp.agentplatform/ClientConfig :string :string [:maybe :gcp.agentplatform.types/CreateSandboxEnvironmentTemplateConfig]]]
                  :returns :gcp.agentplatform.types/SandboxEnvironmentTemplateOperation}}
  ([^String display-name]
   (create (core/client) nil display-name nil))
  ([a b]
   (if (string? b)
     (create (core/client) a b nil)
     (create (core/client) nil a b)))
  ([a b c]
   (if (instance? Client a)
     (create a b c nil)
     (create (core/client) a b c)))
  ([cli ^String parent ^String display-name config]
   (let [^Client c (core/client cli)
         ^CreateSandboxEnvironmentTemplateConfig cfg (when config (CreateConfig/from-edn config))
         resp (if parent
                (.create (svc c) parent display-name cfg)
                (.create (svc c) display-name cfg))]
     (TemplateOp/to-edn resp))))

(defn get
  "Retrieves a sandbox environment template by resource name."
  {:gcp/contract {:args    [:or
                            [:cat :string]
                            [:cat :string [:maybe :gcp.agentplatform.types/GetSandboxEnvironmentTemplateConfig]]
                            [:cat :gcp.agentplatform/ClientConfig :string [:maybe :gcp.agentplatform.types/GetSandboxEnvironmentTemplateConfig]]]
                  :returns :gcp.agentplatform.types/SandboxEnvironmentTemplate}}
  ([^String name]
   (get (core/client) name nil))
  ([a b]
   (if (instance? Client a)
     (get a b nil)
     (get (core/client) a b)))
  ([cli ^String name config]
   (let [^Client c (core/client cli)
         ^GetSandboxEnvironmentTemplateConfig cfg (when config (GetConfig/from-edn config))]
     (Template/to-edn (.get (svc c) name cfg)))))

(defn list
  "Lists sandbox environment templates under a parent resource name."
  {:gcp/contract {:args    [:or
                            [:cat]
                            [:cat :string]
                            [:cat :string [:maybe :gcp.agentplatform.types/ListSandboxEnvironmentTemplatesConfig]]
                            [:cat :gcp.agentplatform/ClientConfig :string [:maybe :gcp.agentplatform.types/ListSandboxEnvironmentTemplatesConfig]]]
                  :returns :gcp.agentplatform.types/ListSandboxEnvironmentTemplatesResponse}}
  ([]
   (list (core/client) nil nil))
  ([a]
   (cond
     (instance? Client a) (list a nil nil)
     (string? a) (list (core/client) a nil)
     :else (list (core/client) nil a)))
  ([a b]
   (if (instance? Client a)
     (list a b nil)
     (list (core/client) a b)))
  ([cli ^String parent config]
   (let [^Client c (core/client cli)
         ^ListSandboxEnvironmentTemplatesConfig cfg (when config (ListConfig/from-edn config))
         resp (if parent
                (.list (svc c) parent cfg)
                (.list (svc c) cfg))]
     (ListResp/to-edn resp))))

(defn delete
  "Deletes a sandbox environment template by resource name."
  {:gcp/contract {:args    [:or
                            [:cat :string]
                            [:cat :string [:maybe :gcp.agentplatform.types/DeleteSandboxEnvironmentTemplateConfig]]
                            [:cat :gcp.agentplatform/ClientConfig :string [:maybe :gcp.agentplatform.types/DeleteSandboxEnvironmentTemplateConfig]]]
                  :returns :gcp.agentplatform.types/DeleteSandboxEnvironmentTemplateOperation}}
  ([^String name]
   (delete (core/client) name nil))
  ([a b]
   (if (instance? Client a)
     (delete a b nil)
     (delete (core/client) a b)))
  ([cli ^String name config]
   (let [^Client c (core/client cli)
         ^DeleteSandboxEnvironmentTemplateConfig cfg (when config (DeleteConfig/from-edn config))]
     (DeleteOp/to-edn (.delete (svc c) name cfg)))))

(defn get-operation
  "Polls a `SandboxEnvironmentTemplateOperation` by operation resource name."
  {:gcp/contract {:args    [:or
                            [:cat :string]
                            [:cat :string [:maybe :gcp.agentplatform.types/GetAgentEngineOperationConfig]]
                            [:cat :gcp.agentplatform/ClientConfig :string [:maybe :gcp.agentplatform.types/GetAgentEngineOperationConfig]]]
                  :returns :gcp.agentplatform.types/SandboxEnvironmentTemplateOperation}}
  ([^String operation-name]
   (get-operation (core/client) operation-name nil))
  ([a b]
   (if (instance? Client a)
     (get-operation a b nil)
     (get-operation (core/client) a b)))
  ([cli ^String operation-name config]
   (let [^Client c (core/client cli)
         ^GetAgentEngineOperationConfig cfg (when config (GetOpConfig/from-edn config))]
     (TemplateOp/to-edn (.getSandboxEnvironmentTemplateOperation (svc c) operation-name cfg)))))
