(ns gcp.agentplatform.sandbox-snapshots
  "Idiomatic Clojure facade for Agent Platform Sandbox Snapshots (`client.sandboxes.snapshots`)."
  (:refer-clojure :exclude [get list])
  (:require
   [gcp.agentplatform.core :as core]
   [gcp.agentplatform.types.AgentEngineSandboxSnapshotOperation :as SnapshotOp]
   [gcp.agentplatform.types.CreateAgentEngineSandboxSnapshotConfig :as CreateConfig]
   [gcp.agentplatform.types.DeleteSandboxEnvironmentSnapshotConfig :as DeleteConfig]
   [gcp.agentplatform.types.DeleteSandboxEnvironmentSnapshotOperation :as DeleteOp]
   [gcp.agentplatform.types.GetAgentEngineOperationConfig :as GetOpConfig]
   [gcp.agentplatform.types.GetSandboxEnvironmentSnapshotConfig :as GetConfig]
   [gcp.agentplatform.types.ListSandboxEnvironmentSnapshotsConfig :as ListConfig]
   [gcp.agentplatform.types.ListSandboxEnvironmentSnapshotsResponse :as ListResp]
   [gcp.agentplatform.types.SandboxEnvironmentSnapshot :as Snapshot])
  (:import
   (com.google.cloud.agentplatform Client SandboxSnapshots)
   (com.google.cloud.agentplatform.types CreateAgentEngineSandboxSnapshotConfig DeleteSandboxEnvironmentSnapshotConfig
                                         GetAgentEngineOperationConfig GetSandboxEnvironmentSnapshotConfig
                                         ListSandboxEnvironmentSnapshotsConfig)))

(defn- ^SandboxSnapshots svc [^Client cli]
  (.snapshots (.sandboxes cli)))

(defn create
  "Creates a snapshot from a source sandbox environment resource name."
  {:gcp/contract {:args    [:or
                            [:cat :string]
                            [:cat :string [:maybe :gcp.agentplatform.types/CreateAgentEngineSandboxSnapshotConfig]]
                            [:cat :gcp.agentplatform/ClientConfig :string [:maybe :gcp.agentplatform.types/CreateAgentEngineSandboxSnapshotConfig]]]
                  :returns :gcp.agentplatform.types/AgentEngineSandboxSnapshotOperation}}
  ([^String source-name]
   (create (core/client) source-name nil))
  ([a b]
   (if (instance? Client a)
     (create a b nil)
     (create (core/client) a b)))
  ([cli ^String source-name config]
   (let [^Client c (core/client cli)
         ^CreateAgentEngineSandboxSnapshotConfig cfg (when config (CreateConfig/from-edn config))]
     (SnapshotOp/to-edn (.create (svc c) source-name cfg)))))

(defn get
  "Retrieves a sandbox environment snapshot by resource name."
  {:gcp/contract {:args    [:or
                            [:cat :string]
                            [:cat :string [:maybe :gcp.agentplatform.types/GetSandboxEnvironmentSnapshotConfig]]
                            [:cat :gcp.agentplatform/ClientConfig :string [:maybe :gcp.agentplatform.types/GetSandboxEnvironmentSnapshotConfig]]]
                  :returns :gcp.agentplatform.types/SandboxEnvironmentSnapshot}}
  ([^String name]
   (get (core/client) name nil))
  ([a b]
   (if (instance? Client a)
     (get a b nil)
     (get (core/client) a b)))
  ([cli ^String name config]
   (let [^Client c (core/client cli)
         ^GetSandboxEnvironmentSnapshotConfig cfg (when config (GetConfig/from-edn config))]
     (Snapshot/to-edn (.get (svc c) name cfg)))))

(defn list
  "Lists sandbox environment snapshots under a parent resource name."
  {:gcp/contract {:args    [:or
                            [:cat]
                            [:cat :string]
                            [:cat :string [:maybe :gcp.agentplatform.types/ListSandboxEnvironmentSnapshotsConfig]]
                            [:cat :gcp.agentplatform/ClientConfig :string [:maybe :gcp.agentplatform.types/ListSandboxEnvironmentSnapshotsConfig]]]
                  :returns :gcp.agentplatform.types/ListSandboxEnvironmentSnapshotsResponse}}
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
         ^ListSandboxEnvironmentSnapshotsConfig cfg (when config (ListConfig/from-edn config))
         resp (if parent
                (.list (svc c) parent cfg)
                (.list (svc c) cfg))]
     (ListResp/to-edn resp))))

(defn delete
  "Deletes a sandbox environment snapshot by resource name."
  {:gcp/contract {:args    [:or
                            [:cat :string]
                            [:cat :string [:maybe :gcp.agentplatform.types/DeleteSandboxEnvironmentSnapshotConfig]]
                            [:cat :gcp.agentplatform/ClientConfig :string [:maybe :gcp.agentplatform.types/DeleteSandboxEnvironmentSnapshotConfig]]]
                  :returns :gcp.agentplatform.types/DeleteSandboxEnvironmentSnapshotOperation}}
  ([^String name]
   (delete (core/client) name nil))
  ([a b]
   (if (instance? Client a)
     (delete a b nil)
     (delete (core/client) a b)))
  ([cli ^String name config]
   (let [^Client c (core/client cli)
         ^DeleteSandboxEnvironmentSnapshotConfig cfg (when config (DeleteConfig/from-edn config))]
     (DeleteOp/to-edn (.delete (svc c) name cfg)))))

(defn get-operation
  "Polls an `AgentEngineSandboxSnapshotOperation` by operation resource name."
  {:gcp/contract {:args    [:or
                            [:cat :string]
                            [:cat :string [:maybe :gcp.agentplatform.types/GetAgentEngineOperationConfig]]
                            [:cat :gcp.agentplatform/ClientConfig :string [:maybe :gcp.agentplatform.types/GetAgentEngineOperationConfig]]]
                  :returns :gcp.agentplatform.types/AgentEngineSandboxSnapshotOperation}}
  ([^String operation-name]
   (get-operation (core/client) operation-name nil))
  ([a b]
   (if (instance? Client a)
     (get-operation a b nil)
     (get-operation (core/client) a b)))
  ([cli ^String operation-name config]
   (let [^Client c (core/client cli)
         ^GetAgentEngineOperationConfig cfg (when config (GetOpConfig/from-edn config))]
     (SnapshotOp/to-edn (.getSandboxSnapshotOperation (svc c) operation-name cfg)))))
