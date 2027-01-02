(ns gcp.agentplatform.sandboxes
  "Idiomatic Clojure facade for Agent Platform Sandboxes (`client.sandboxes`)."
  (:refer-clojure :exclude [get list])
  (:require
   [gcp.agentplatform.core :as core]
   [gcp.agentplatform.types.AgentEngineSandboxOperation :as SandboxOp]
   [gcp.agentplatform.types.Chunk :as Chunk]
   [gcp.agentplatform.types.CreateAgentEngineSandboxConfig :as CreateConfig]
   [gcp.agentplatform.types.DeleteAgentEngineSandboxConfig :as DeleteConfig]
   [gcp.agentplatform.types.DeleteAgentEngineSandboxOperation :as DeleteOp]
   [gcp.agentplatform.types.ExecuteCodeAgentEngineSandboxConfig :as ExecConfig]
   [gcp.agentplatform.types.ExecuteSandboxEnvironmentResponse :as ExecResp]
   [gcp.agentplatform.types.GetAgentEngineOperationConfig :as GetOpConfig]
   [gcp.agentplatform.types.GetAgentEngineSandboxConfig :as GetConfig]
   [gcp.agentplatform.types.ListAgentEngineSandboxesConfig :as ListConfig]
   [gcp.agentplatform.types.ListAgentEngineSandboxesResponse :as ListResp]
   [gcp.agentplatform.types.SandboxEnvironment :as SandboxEnv]
   [gcp.agentplatform.types.SandboxEnvironmentSpec :as SandboxSpec])
  (:import
   (com.google.cloud.agentplatform Client Sandboxes)
   (com.google.cloud.agentplatform.types CreateAgentEngineSandboxConfig DeleteAgentEngineSandboxConfig
                                         ExecuteCodeAgentEngineSandboxConfig GetAgentEngineOperationConfig
                                         GetAgentEngineSandboxConfig ListAgentEngineSandboxesConfig
                                         SandboxEnvironmentSpec)
   (java.util List)))

(defn- ^Sandboxes svc [^Client cli]
  (.sandboxes cli))

(defn create
  "Creates a managed Agent Platform sandbox environment.
   Returns an `:gcp.agentplatform.types/AgentEngineSandboxOperation` EDN map."
  {:gcp/contract {:args    [:or
                            [:cat :gcp.agentplatform.types/SandboxEnvironmentSpec]
                            [:cat :string :gcp.agentplatform.types/SandboxEnvironmentSpec]
                            [:cat :string :gcp.agentplatform.types/SandboxEnvironmentSpec [:maybe :gcp.agentplatform.types/CreateAgentEngineSandboxConfig]]
                            [:cat :gcp.agentplatform/ClientConfig :string :gcp.agentplatform.types/SandboxEnvironmentSpec [:maybe :gcp.agentplatform.types/CreateAgentEngineSandboxConfig]]]
                  :returns :gcp.agentplatform.types/AgentEngineSandboxOperation}}
  ([spec]
   (create (core/client) nil spec nil))
  ([a b]
   (if (string? a)
     (create (core/client) a b nil)
     (create (core/client) nil a b)))
  ([a b c]
   (if (instance? Client a)
     (create a b c nil)
     (create (core/client) a b c)))
  ([cli ^String parent spec config]
   (let [^Client c (core/client cli)
         ^SandboxEnvironmentSpec s (SandboxSpec/from-edn spec)
         ^CreateAgentEngineSandboxConfig cfg (when config (CreateConfig/from-edn config))
         resp (if parent
                (.create (svc c) parent s cfg)
                (.create (svc c) s cfg))]
     (SandboxOp/to-edn resp))))

(defn get
  "Retrieves a sandbox environment by resource name.
   Returns a `:gcp.agentplatform.types/SandboxEnvironment` EDN map."
  {:gcp/contract {:args    [:or
                            [:cat :string]
                            [:cat :string [:maybe :gcp.agentplatform.types/GetAgentEngineSandboxConfig]]
                            [:cat :gcp.agentplatform/ClientConfig :string [:maybe :gcp.agentplatform.types/GetAgentEngineSandboxConfig]]]
                  :returns :gcp.agentplatform.types/SandboxEnvironment}}
  ([^String name]
   (get (core/client) name nil))
  ([a b]
   (if (instance? Client a)
     (get a b nil)
     (get (core/client) a b)))
  ([cli ^String name config]
   (let [^Client c (core/client cli)
         ^GetAgentEngineSandboxConfig cfg (when config (GetConfig/from-edn config))]
     (SandboxEnv/to-edn (.get (svc c) name cfg)))))

(defn list
  "Lists sandbox environments under a parent resource name (or default client project/location).
   Returns a `:gcp.agentplatform.types/ListAgentEngineSandboxesResponse` EDN map."
  {:gcp/contract {:args    [:or
                            [:cat]
                            [:cat :string]
                            [:cat :string [:maybe :gcp.agentplatform.types/ListAgentEngineSandboxesConfig]]
                            [:cat :gcp.agentplatform/ClientConfig :string [:maybe :gcp.agentplatform.types/ListAgentEngineSandboxesConfig]]]
                  :returns :gcp.agentplatform.types/ListAgentEngineSandboxesResponse}}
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
         ^ListAgentEngineSandboxesConfig cfg (when config (ListConfig/from-edn config))
         resp (if parent
                (.list (svc c) parent cfg)
                (.list (svc c) cfg))]
     (ListResp/to-edn resp))))

(defn delete
  "Deletes a sandbox environment by resource name.
   Returns a `:gcp.agentplatform.types/DeleteAgentEngineSandboxOperation` EDN map."
  {:gcp/contract {:args    [:or
                            [:cat :string]
                            [:cat :string [:maybe :gcp.agentplatform.types/DeleteAgentEngineSandboxConfig]]
                            [:cat :gcp.agentplatform/ClientConfig :string [:maybe :gcp.agentplatform.types/DeleteAgentEngineSandboxConfig]]]
                  :returns :gcp.agentplatform.types/DeleteAgentEngineSandboxOperation}}
  ([^String name]
   (delete (core/client) name nil))
  ([a b]
   (if (instance? Client a)
     (delete a b nil)
     (delete (core/client) a b)))
  ([cli ^String name config]
   (let [^Client c (core/client cli)
         ^DeleteAgentEngineSandboxConfig cfg (when config (DeleteConfig/from-edn config))]
     (DeleteOp/to-edn (.delete (svc c) name cfg)))))

(defn execute-code
  "Executes code chunks inside a sandbox environment.
   Returns a `:gcp.agentplatform.types/ExecuteSandboxEnvironmentResponse` EDN map."
  {:gcp/contract {:args    [:or
                            [:cat :string [:sequential :gcp.agentplatform.types/Chunk]]
                            [:cat :string [:sequential :gcp.agentplatform.types/Chunk] [:maybe :gcp.agentplatform.types/ExecuteCodeAgentEngineSandboxConfig]]
                            [:cat :gcp.agentplatform/ClientConfig :string [:sequential :gcp.agentplatform.types/Chunk] [:maybe :gcp.agentplatform.types/ExecuteCodeAgentEngineSandboxConfig]]]
                  :returns :gcp.agentplatform.types/ExecuteSandboxEnvironmentResponse}}
  ([^String name inputs]
   (execute-code (core/client) name inputs nil))
  ([a b c]
   (if (instance? Client a)
     (execute-code a b c nil)
     (execute-code (core/client) a b c)))
  ([cli ^String name inputs config]
   (let [^Client c (core/client cli)
         ^List chunks (mapv Chunk/from-edn inputs)
         ^ExecuteCodeAgentEngineSandboxConfig cfg (when config (ExecConfig/from-edn config))]
     (ExecResp/to-edn (.executeCode (svc c) name chunks cfg)))))

(defn get-operation
  "Polls an `AgentEngineSandboxOperation` by operation resource name."
  {:gcp/contract {:args    [:or
                            [:cat :string]
                            [:cat :string [:maybe :gcp.agentplatform.types/GetAgentEngineOperationConfig]]
                            [:cat :gcp.agentplatform/ClientConfig :string [:maybe :gcp.agentplatform.types/GetAgentEngineOperationConfig]]]
                  :returns :gcp.agentplatform.types/AgentEngineSandboxOperation}}
  ([^String operation-name]
   (get-operation (core/client) operation-name nil))
  ([a b]
   (if (instance? Client a)
     (get-operation a b nil)
     (get-operation (core/client) a b)))
  ([cli ^String operation-name config]
   (let [^Client c (core/client cli)
         ^GetAgentEngineOperationConfig cfg (when config (GetOpConfig/from-edn config))]
     (SandboxOp/to-edn (.getSandboxOperation (svc c) operation-name cfg)))))
