(ns gcp.agentplatform.async
  "Public `CompletableFuture`-returning async wrappers for `gcp.agentplatform` (`v0.10.0`).

   Note: In `google-cloud-agentplatform` `v0.10.0`, `AsyncSandboxes` and
   `AsyncSandboxEnvironments` expose only package-private `private*` methods.
   Only the 3 public async methods below are exposed here."
  (:require
   [gcp.agentplatform.core :as core]
   [gcp.agentplatform.types.AgentEngineSandboxSnapshotOperation :as SnapshotOp]
   [gcp.agentplatform.types.DetectContentConfig :as DetectConfig]
   [gcp.agentplatform.types.DetectContentResponse :as DetectResp]
   [gcp.agentplatform.types.GetAgentEngineOperationConfig :as GetOpConfig]
   [gcp.agentplatform.types.SandboxEnvironmentTemplateOperation :as TemplateOp]
   [gcp.genai.types.Content :as Content]
   [gcp.global :as g])
  (:import
   (com.google.cloud.agentplatform Client)
   (com.google.cloud.agentplatform.types DetectContentConfig GetAgentEngineOperationConfig)
   (com.google.genai.types Content)
   (java.util.concurrent CompletableFuture)
   (java.util.function Function)))

(defn- ^Function fn->java [f]
  (reify Function
    (apply [_ x] (f x))))

(defn ^CompletableFuture detect-content
  "Asynchronously analyzes content for AI-generated likelihood and C2PA provenance.
   Returns a `CompletableFuture` resolving to a `:gcp.agentplatform.types/DetectContentResponse` EDN map."
  {:gcp/contract {:args    [:or
                            [:cat :string [:or (gcp.global/instance-schema com.google.genai.types.Content) :gcp.genai.types/Content]]
                            [:cat :string [:or (gcp.global/instance-schema com.google.genai.types.Content) :gcp.genai.types/Content] [:maybe :gcp.agentplatform.types/DetectContentConfig]]
                            [:cat :gcp.agentplatform/ClientConfig :string [:or (gcp.global/instance-schema com.google.genai.types.Content) :gcp.genai.types/Content] [:maybe :gcp.agentplatform.types/DetectContentConfig]]]
                  :returns (gcp.global/instance-schema java.util.concurrent.CompletableFuture)}}
  ([^String model content]
   (detect-content (core/client) model content nil))
  ([a b c]
   (if (instance? Client a)
     (detect-content a b c nil)
     (detect-content (core/client) a b c)))
  ([cli ^String model content config]
   (let [^Client c (core/client cli)
         ^Content ct (if (instance? Content content) content (Content/from-edn content))
         ^DetectContentConfig cfg (when config (DetectConfig/from-edn config))]
     (.thenApply (.detectContent (.detections (.async c)) model ct cfg)
                 (fn->java DetectResp/to-edn)))))

(defn ^CompletableFuture get-template-operation
  "Asynchronously polls a `SandboxEnvironmentTemplateOperation`."
  {:gcp/contract {:args    [:or
                            [:cat :string]
                            [:cat :string [:maybe :gcp.agentplatform.types/GetAgentEngineOperationConfig]]
                            [:cat :gcp.agentplatform/ClientConfig :string [:maybe :gcp.agentplatform.types/GetAgentEngineOperationConfig]]]
                  :returns (gcp.global/instance-schema java.util.concurrent.CompletableFuture)}}
  ([^String operation-name]
   (get-template-operation (core/client) operation-name nil))
  ([a b]
   (if (instance? Client a)
     (get-template-operation a b nil)
     (get-template-operation (core/client) a b)))
  ([cli ^String operation-name config]
   (let [^Client c (core/client cli)
         ^GetAgentEngineOperationConfig cfg (when config (GetOpConfig/from-edn config))]
     (.thenApply (.getSandboxEnvironmentTemplateOperation (.templates (.sandboxes (.async c))) operation-name cfg)
                 (fn->java TemplateOp/to-edn)))))

(defn ^CompletableFuture get-snapshot-operation
  "Asynchronously polls an `AgentEngineSandboxSnapshotOperation`."
  {:gcp/contract {:args    [:or
                            [:cat :string]
                            [:cat :string [:maybe :gcp.agentplatform.types/GetAgentEngineOperationConfig]]
                            [:cat :gcp.agentplatform/ClientConfig :string [:maybe :gcp.agentplatform.types/GetAgentEngineOperationConfig]]]
                  :returns (gcp.global/instance-schema java.util.concurrent.CompletableFuture)}}
  ([^String operation-name]
   (get-snapshot-operation (core/client) operation-name nil))
  ([a b]
   (if (instance? Client a)
     (get-snapshot-operation a b nil)
     (get-snapshot-operation (core/client) a b)))
  ([cli ^String operation-name config]
   (let [^Client c (core/client cli)
         ^GetAgentEngineOperationConfig cfg (when config (GetOpConfig/from-edn config))]
     (.thenApply (.getSandboxSnapshotOperation (.snapshots (.sandboxes (.async c))) operation-name cfg)
                 (fn->java SnapshotOp/to-edn)))))
