(ns gcp.agentplatform
  "Root facade and client lifecycle entrypoint for Google Cloud Agent Platform (`google-cloud-agentplatform`).

   Sub-namespaces:
   - `gcp.agentplatform.sandboxes`          — create/get/list/delete/execute-code/get-operation
   - `gcp.agentplatform.sandbox-templates`  — reusable sandbox templates
   - `gcp.agentplatform.sandbox-snapshots`  — point-in-time sandbox snapshots
   - `gcp.agentplatform.detections`         — AI-generated content & C2PA provenance detection
   - `gcp.agentplatform.async`              — public `CompletableFuture`-returning async ops (v0.10.0)
   - `gcp.agentplatform.aux`                — `wait-operation!` polling helper for `*Operation` DTOs"
  (:require
   [gcp.agentplatform.core :as core]
   [gcp.global.discovery :as discovery]
   [gcp.global.manifest :as manifest]))

(def client
  "Returns a cached shared `com.google.cloud.agentplatform.Client` singleton."
  core/client)

(def new-client
  "Creates a fresh, uncached, AutoCloseable `com.google.cloud.agentplatform.Client`."
  core/new-client)

(def close-clients!
  "Closes and evicts all cached clients in `gcp.agentplatform.core/*clients`."
  core/close-clients!)

(defn discover
  "Offline discovery entrypoint for `gcp.agentplatform`.
   Zero network, zero credentials, zero evaluation."
  ([] (discovery/discover 'gcp.agentplatform))
  ([action & args] (apply discovery/discover 'gcp.agentplatform action args)))

(defn build-info
  "Returns build and SDK version metadata for `gcp.agentplatform`."
  []
  (manifest/build-info 'gcp.agentplatform))
