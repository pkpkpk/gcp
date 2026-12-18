(ns gcp.genai.async
  "Idiomatic Clojure facade for Google GenAI Async sub-clients (client.async.*)."
  (:require
   [gcp.genai.async.core :as core]
   [gcp.genai.core :as genai-core])
  (:import
   [com.google.genai Client]))

(defn generate-content
  "Asynchronously generates content, returning a CompletableFuture of EDN."
  ([model contents] (generate-content (genai-core/client) model contents nil))
  ([model contents config] (core/generate-content (genai-core/client) model contents config))
  ([^Client cli model contents config] (core/generate-content cli model contents config)))

(defn embed-content
  "Asynchronously generates embeddings, returning a CompletableFuture of EDN."
  ([model contents] (embed-content (genai-core/client) model contents nil))
  ([model contents config] (core/embed-content (genai-core/client) model contents config))
  ([^Client cli model contents config] (core/embed-content cli model contents config)))

(defn count-tokens
  "Asynchronously counts tokens, returning a CompletableFuture of EDN."
  ([model contents] (count-tokens (genai-core/client) model contents nil))
  ([model contents config] (core/count-tokens (genai-core/client) model contents config))
  ([^Client cli model contents config] (core/count-tokens cli model contents config)))

(defn compute-tokens
  "Asynchronously computes tokens, returning a CompletableFuture of EDN."
  ([model contents] (compute-tokens (genai-core/client) model contents nil))
  ([model contents config] (core/compute-tokens (genai-core/client) model contents config))
  ([^Client cli model contents config] (core/compute-tokens cli model contents config)))

(defn generate-videos
  "Asynchronously generates videos, returning a CompletableFuture of EDN."
  ([model source] (generate-videos (genai-core/client) model source nil))
  ([model source config] (core/generate-videos (genai-core/client) model source config))
  ([^Client cli model source config] (core/generate-videos cli model source config)))

(defn create-batch
  ([model src] (create-batch (genai-core/client) model src nil))
  ([model src config] (core/create-batch (genai-core/client) model src config))
  ([^Client cli model src config] (core/create-batch cli model src config)))

(defn get-batch
  ([name] (get-batch (genai-core/client) name nil))
  ([name config] (core/get-batch (genai-core/client) name config))
  ([^Client cli name config] (core/get-batch cli name config)))

(defn create-cache
  ([model] (create-cache (genai-core/client) model nil))
  ([model config] (core/create-cache (genai-core/client) model config))
  ([^Client cli model config] (core/create-cache cli model config)))

(defn get-cache
  ([name] (get-cache (genai-core/client) name nil))
  ([name config] (core/get-cache (genai-core/client) name config))
  ([^Client cli name config] (core/get-cache cli name config)))

(defn get-file
  ([name] (get-file (genai-core/client) name nil))
  ([name config] (core/get-file (genai-core/client) name config))
  ([^Client cli name config] (core/get-file cli name config)))

(defn get-videos-operation
  ([op] (get-videos-operation (genai-core/client) op nil))
  ([op config] (core/get-videos-operation (genai-core/client) op config))
  ([^Client cli op config] (core/get-videos-operation cli op config)))

(defn create-auth-token
  ([] (create-auth-token (genai-core/client) nil))
  ([config] (core/create-auth-token (genai-core/client) config))
  ([^Client cli config] (core/create-auth-token cli config)))

(defn get-tuning-job
  ([name] (get-tuning-job (genai-core/client) name nil))
  ([name config] (core/get-tuning-job (genai-core/client) name config))
  ([^Client cli name config] (core/get-tuning-job cli name config)))

(defn tune
  ([base-model dataset] (tune (genai-core/client) base-model dataset nil))
  ([base-model dataset config] (core/tune (genai-core/client) base-model dataset config))
  ([^Client cli base-model dataset config] (core/tune cli base-model dataset config)))

(defn get-file-search-store
  ([name] (get-file-search-store (genai-core/client) name nil))
  ([name config] (core/get-file-search-store (genai-core/client) name config))
  ([^Client cli name config] (core/get-file-search-store cli name config)))

(defn create-chat
  ([model] (core/create-chat (genai-core/client) model))
  ([model config] (core/create-chat (genai-core/client) model config))
  ([^Client cli model config] (core/create-chat cli model config)))

(defn create-decision
  "Asynchronously evaluates a batch of structured decision questions, returning a CompletableFuture of EDN."
  ([request] (core/create-decision (genai-core/client) request))
  ([cli-or-request request-or-opts]
   (if (instance? Client cli-or-request)
     (core/create-decision cli-or-request request-or-opts)
     (core/create-decision (genai-core/client) cli-or-request request-or-opts)))
  ([^Client cli request opts] (core/create-decision cli request opts)))
