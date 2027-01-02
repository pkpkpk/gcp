(ns gcp.dev.packages.agentplatform
  "Package definition, REPL workflow, and 3-tier update protocol for gcp.agentplatform."
  (:require
   [clojure.java.io :as io]
   [gcp.dev.pkg :as p]
   [gcp.dev.pkg.layout :as layout]
   [gcp.dev.pkg.registry :as reg]
   [gcp.dev.pkg.sync :as sync]
   [gcp.dev.pkg.update :as upd]))

(def pkg-key :agentplatform)

(def main-namespaces
  ['gcp.agentplatform.core
   'gcp.agentplatform
   'gcp.agentplatform.sandboxes
   'gcp.agentplatform.sandbox-templates
   'gcp.agentplatform.sandbox-snapshots
   'gcp.agentplatform.detections
   'gcp.agentplatform.async
   'gcp.agentplatform.aux])

(def package
  {:name                       'gcp.agentplatform
   :lib                        'com.github.pkpkpk/gcp.agentplatform
   :description                "edn bindings for the google-cloud-agentplatform sdk"
   :releasable?                false
   :readme-hidden?             true
   :package-root               (io/file layout/packages-root "agentplatform")
   :bindings-target-root       (io/file layout/packages-root "agentplatform/src/bindings")
   :state-root                 (io/file layout/state-root "agentplatform")
   :type                       :static
   :googleapis/mvn-org         "com.google.cloud"
   :googleapis/mvn-artifact    "google-cloud-agentplatform"
   :googleapis/git-repo        "java-vertexai"
   :main-namespaces            main-namespaces
   :include                    ["/src/main/java/com/google/cloud/agentplatform"]
   :package-prefixes           #{"com.google.cloud.agentplatform"}
   :custom-namespace-mappings  '{com.google.genai.types.Content      gcp.genai.types.Content
                                 com.google.genai.types.HttpOptions  gcp.genai.types.HttpOptions
                                 com.google.genai.types.HttpResponse gcp.genai.types.HttpResponse}
   :facades                    [{:facade-ns  'gcp.agentplatform
                                 :generated? false
                                 :groups     [{:id    :sandboxes
                                               :title "Sandboxes & Environments"
                                               :doc   "Create, inspect, list, delete, and execute code inside managed Agent Platform sandboxes."
                                               :url   "https://cloud.google.com/vertex-ai/generative-ai/docs/agent-engine/overview"}
                                              {:id    :templates
                                               :title "Sandbox Templates"
                                               :doc   "Reusable sandbox environment template lifecycle and operation polling."
                                               :url   "https://cloud.google.com/vertex-ai/generative-ai/docs/agent-engine/overview"}
                                              {:id    :snapshots
                                               :title "Sandbox Snapshots"
                                               :doc   "Point-in-time sandbox snapshot lifecycle and operation polling."
                                               :url   "https://cloud.google.com/vertex-ai/generative-ai/docs/agent-engine/overview"}
                                              {:id    :detections
                                               :title "Content Provenance & Detections"
                                               :doc   "Detect AI-generated content likelihood and C2PA provenance."
                                               :url   "https://cloud.google.com/vertex-ai/generative-ai/docs"}
                                              {:id    :async
                                               :title "Async Sub-Clients"
                                               :doc   "Public CompletableFuture-returning operations (v0.10.0)."
                                               :url   "https://cloud.google.com/vertex-ai/generative-ai/docs"}
                                              {:id    :aux
                                               :title "Aux Helpers"
                                               :doc   "Polling helper for custom AutoValue *Operation DTOs."
                                               :url   "https://cloud.google.com/vertex-ai/generative-ai/docs"}]
                                 :ops-overrides
                                 {'gcp.agentplatform.sandboxes/create
                                  {:group :sandboxes :summary "Creates a managed Agent Platform sandbox environment, returning an AgentEngineSandboxOperation." :semantics #{:sync :blocking :write}}
                                  'gcp.agentplatform.sandboxes/get
                                  {:group :sandboxes :summary "Retrieves a sandbox environment by resource name." :semantics #{:sync :blocking :read-only}}
                                  'gcp.agentplatform.sandboxes/list
                                  {:group :sandboxes :summary "Lists sandbox environments under a parent resource name." :semantics #{:sync :blocking :read-only}}
                                  'gcp.agentplatform.sandboxes/delete
                                  {:group :sandboxes :summary "Deletes a sandbox environment by resource name, returning a DeleteAgentEngineSandboxOperation." :semantics #{:sync :blocking :destructive}}
                                  'gcp.agentplatform.sandboxes/execute-code
                                  {:group :sandboxes :summary "Executes code inside a sandbox environment." :semantics #{:sync :blocking :write}}
                                  'gcp.agentplatform.sandboxes/get-operation
                                  {:group :sandboxes :summary "Polls an AgentEngineSandboxOperation by operation name." :semantics #{:sync :blocking :read-only}}
                                  'gcp.agentplatform.sandbox-templates/create
                                  {:group :templates :summary "Creates a reusable sandbox environment template." :semantics #{:sync :blocking :write}}
                                  'gcp.agentplatform.sandbox-templates/get
                                  {:group :templates :summary "Retrieves a sandbox environment template by resource name." :semantics #{:sync :blocking :read-only}}
                                  'gcp.agentplatform.sandbox-templates/list
                                  {:group :templates :summary "Lists sandbox environment templates under a parent resource name." :semantics #{:sync :blocking :read-only}}
                                  'gcp.agentplatform.sandbox-templates/delete
                                  {:group :templates :summary "Deletes a sandbox environment template by resource name." :semantics #{:sync :blocking :destructive}}
                                  'gcp.agentplatform.sandbox-templates/get-operation
                                  {:group :templates :summary "Polls a SandboxEnvironmentTemplateOperation by operation name." :semantics #{:sync :blocking :read-only}}
                                  'gcp.agentplatform.sandbox-snapshots/create
                                  {:group :snapshots :summary "Creates a snapshot from a sandbox environment." :semantics #{:sync :blocking :write}}
                                  'gcp.agentplatform.sandbox-snapshots/get
                                  {:group :snapshots :summary "Retrieves a sandbox environment snapshot by resource name." :semantics #{:sync :blocking :read-only}}
                                  'gcp.agentplatform.sandbox-snapshots/list
                                  {:group :snapshots :summary "Lists sandbox environment snapshots under a parent resource name." :semantics #{:sync :blocking :read-only}}
                                  'gcp.agentplatform.sandbox-snapshots/delete
                                  {:group :snapshots :summary "Deletes a sandbox environment snapshot by resource name." :semantics #{:sync :blocking :destructive}}
                                  'gcp.agentplatform.sandbox-snapshots/get-operation
                                  {:group :snapshots :summary "Polls an AgentEngineSandboxSnapshotOperation by operation name." :semantics #{:sync :blocking :read-only}}
                                  'gcp.agentplatform.detections/detect-content
                                  {:group :detections :summary "Analyzes content for AI-generated likelihood and C2PA provenance." :semantics #{:sync :blocking :read-only}}
                                  'gcp.agentplatform.async/detect-content
                                  {:group :async :summary "Asynchronously analyzes content, returning a CompletableFuture of DetectContentResponse EDN." :semantics #{:async :read-only}}
                                  'gcp.agentplatform.async/get-template-operation
                                  {:group :async :summary "Asynchronously polls a SandboxEnvironmentTemplateOperation." :semantics #{:async :read-only}}
                                  'gcp.agentplatform.async/get-snapshot-operation
                                  {:group :async :summary "Asynchronously polls an AgentEngineSandboxSnapshotOperation." :semantics #{:async :read-only}}
                                  'gcp.agentplatform.aux/wait-operation!
                                  {:group :aux :summary "Polls a custom Agent Platform *Operation DTO via poll-fn until :done true, throwing ex-info on :error or timeout." :semantics #{:sync :blocking}}}}]
   :certify-roots              ["com.google.cloud.agentplatform.types.AgentEngineSandboxOperation"
                                "com.google.cloud.agentplatform.types.AgentEngineSandboxSnapshotOperation"
                                "com.google.cloud.agentplatform.types.Chunk"
                                "com.google.cloud.agentplatform.types.CreateAgentEngineSandboxConfig"
                                "com.google.cloud.agentplatform.types.CreateAgentEngineSandboxSnapshotConfig"
                                "com.google.cloud.agentplatform.types.CreateSandboxEnvironmentTemplateConfig"
                                "com.google.cloud.agentplatform.types.DeleteAgentEngineSandboxConfig"
                                "com.google.cloud.agentplatform.types.DeleteAgentEngineSandboxOperation"
                                "com.google.cloud.agentplatform.types.DeleteSandboxEnvironmentSnapshotConfig"
                                "com.google.cloud.agentplatform.types.DeleteSandboxEnvironmentSnapshotOperation"
                                "com.google.cloud.agentplatform.types.DeleteSandboxEnvironmentTemplateConfig"
                                "com.google.cloud.agentplatform.types.DeleteSandboxEnvironmentTemplateOperation"
                                "com.google.cloud.agentplatform.types.DetectContentConfig"
                                "com.google.cloud.agentplatform.types.DetectContentResponse"
                                "com.google.cloud.agentplatform.types.ExecuteCodeAgentEngineSandboxConfig"
                                "com.google.cloud.agentplatform.types.ExecuteSandboxEnvironmentResponse"
                                "com.google.cloud.agentplatform.types.GetAgentEngineOperationConfig"
                                "com.google.cloud.agentplatform.types.GetAgentEngineSandboxConfig"
                                "com.google.cloud.agentplatform.types.GetSandboxEnvironmentSnapshotConfig"
                                "com.google.cloud.agentplatform.types.GetSandboxEnvironmentTemplateConfig"
                                "com.google.cloud.agentplatform.types.ListAgentEngineSandboxesConfig"
                                "com.google.cloud.agentplatform.types.ListAgentEngineSandboxesResponse"
                                "com.google.cloud.agentplatform.types.ListSandboxEnvironmentSnapshotsConfig"
                                "com.google.cloud.agentplatform.types.ListSandboxEnvironmentSnapshotsResponse"
                                "com.google.cloud.agentplatform.types.ListSandboxEnvironmentTemplatesConfig"
                                "com.google.cloud.agentplatform.types.ListSandboxEnvironmentTemplatesResponse"
                                "com.google.cloud.agentplatform.types.SandboxEnvironment"
                                "com.google.cloud.agentplatform.types.SandboxEnvironmentSnapshot"
                                "com.google.cloud.agentplatform.types.SandboxEnvironmentSpec"
                                "com.google.cloud.agentplatform.types.SandboxEnvironmentTemplate"
                                "com.google.cloud.agentplatform.types.SandboxEnvironmentTemplateOperation"]})

(reg/register! pkg-key package)

#!----------------------------------------------------------------------------------------------------------------------

(defn fetch!
  "Fetches all upstream commits and tags for gcp.agentplatform."
  []
  (p/fetch-all-upstream pkg-key))

(defn status
  "Returns sync, manifest, runtime SDK, and worktree status for gcp.agentplatform."
  []
  (p/status pkg-key))

(defn releases
  "Lists google-cloud-agentplatform releases and resolved tags."
  ([] (sync/releases (p/as-pkg pkg-key)))
  ([from-ver to-ver] (sync/releases (p/as-pkg pkg-key) from-ver to-ver)))

(defn delta
  "Returns SDK-scoped commits and raw file changes for gcp.agentplatform."
  ([] (p/delta pkg-key))
  ([new-rev] (p/delta pkg-key new-rev))
  ([old-rev new-rev] (p/delta pkg-key old-rev new-rev)))

(defn summary
  "Returns classified commits, AST-analyzed Java changes, and 3-tier triage for gcp.agentplatform."
  ([] (p/summary pkg-key))
  ([new-rev] (p/summary pkg-key new-rev))
  ([old-rev new-rev] (p/summary pkg-key old-rev new-rev)))

(defn tier
  "Returns :superficial, :regenerate, or :interpret for gcp.agentplatform."
  ([] (tier (summary)))
  ([summary-or-delta] (sync/update-tier (p/as-pkg pkg-key) summary-or-delta)))

(defn needs-interpretation?
  "Returns true if the update is tier :interpret."
  ([] (needs-interpretation? (summary)))
  ([summary-or-delta] (p/needs-interpretation? pkg-key summary-or-delta)))

(defn handoff
  "Builds a structured handoff report mapping upstream changes onto local gcp.agentplatform files."
  ([] (sync/handoff (p/as-pkg pkg-key)))
  ([summary-map] (sync/handoff (p/as-pkg pkg-key) summary-map)))

(defn patch
  "Returns the unified diff patch for gcp.agentplatform."
  ([] (p/patch pkg-key (summary)))
  ([arg]
   (if (or (contains? arg :package) (contains? arg :files) (contains? arg :triage) (contains? arg :error))
     (p/patch pkg-key arg)
     (p/patch pkg-key (summary) arg)))
  ([summary-or-delta opts]
   (p/patch pkg-key summary-or-delta opts)))

(defn class-patch
  "Returns the unified git diff for a single gcp.agentplatform class."
  ([fqcn-or-name] (upd/class-patch pkg-key fqcn-or-name))
  ([fqcn-or-name summary-map] (upd/class-patch pkg-key fqcn-or-name summary-map)))

(defn inspect
  "Inspects gcp.agentplatform update status and next steps."
  [& opts]
  (apply upd/inspect pkg-key opts))

(defn sync!
  "Syncs gcp.agentplatform manifest.edn, deps.edn, and worktree to the latest Maven release."
  []
  (upd/sync! pkg-key))

(defn regenerate!
  "Regenerates and fuzz-certifies bindings for gcp.agentplatform."
  [& opts]
  (apply upd/regenerate! pkg-key opts))

(defn verify!
  "Verifies runtime SDK, certification freshness, and reloads main gcp.agentplatform namespaces."
  []
  (upd/verify! pkg-key main-namespaces))

(defn release-status
  "Returns read-only release readiness, next version, and global status for gcp.agentplatform."
  []
  (upd/release-status pkg-key))

(defn remaining
  "Returns uncertified gcp.agentplatform API types grouped by category."
  []
  (upd/remaining-by-category pkg-key))
