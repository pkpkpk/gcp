(ns gcp.genai.async
  "Idiomatic Clojure facade for Google GenAI Async sub-clients (client.async.*)."
  (:require
   [gcp.genai.async.core :as core]
   [gcp.genai.core :as genai-core])
  (:import
   [com.google.genai Client]))

(defn ^{:gcp/contract {:returns {:future :completable-future :schema :gcp.genai.types/GenerateContentResponse}}}
  generate-content
  "Asynchronously generates model content, returning a `CompletableFuture` of `:gcp.genai.types/GenerateContentResponse` EDN.

  Arities:
    [model contents]
    [model contents config]
    [cli model contents config]

  Pitfalls:
    - Gemma 4 responses include `{:thought true}` parts; filter them when extracting final text.
    - `\"gemini-2.5-flash\"` / `\"gemini-2.5-flash-lite\"` return 404 for new users; use `\"gemini-3.5-flash-lite\"` or `\"gemini-3.5-flash\"`."
  ([model contents] (generate-content (genai-core/client) model contents nil))
  ([model contents config] (core/generate-content (genai-core/client) model contents config))
  ([^Client cli model contents config] (core/generate-content cli model contents config)))

(defn ^{:gcp/contract {:returns {:future :completable-future :schema :gcp.genai.types/EmbedContentResponse}}}
  embed-content
  "Asynchronously generates embeddings, returning a `CompletableFuture` of `:gcp.genai.types/EmbedContentResponse` EDN.

  Arities:
    [model contents]
    [model contents config]
    [cli model contents config]"
  ([model contents] (embed-content (genai-core/client) model contents nil))
  ([model contents config] (core/embed-content (genai-core/client) model contents config))
  ([^Client cli model contents config] (core/embed-content cli model contents config)))

(defn ^{:gcp/contract {:returns {:future :completable-future :schema :gcp.genai.types/CountTokensResponse}}}
  count-tokens
  "Asynchronously counts tokens, returning a `CompletableFuture` of `:gcp.genai.types/CountTokensResponse` EDN.

  Arities:
    [model contents]
    [model contents config]
    [cli model contents config]"
  ([model contents] (count-tokens (genai-core/client) model contents nil))
  ([model contents config] (core/count-tokens (genai-core/client) model contents config))
  ([^Client cli model contents config] (core/count-tokens cli model contents config)))

(defn ^{:gcp/contract {:returns {:future :completable-future :schema :gcp.genai.types/ComputeTokensResponse}}}
  compute-tokens
  "Asynchronously computes token IDs/strings, returning a `CompletableFuture` of `:gcp.genai.types/ComputeTokensResponse` EDN.

  Arities:
    [model contents]
    [model contents config]
    [cli model contents config]"
  ([model contents] (compute-tokens (genai-core/client) model contents nil))
  ([model contents config] (core/compute-tokens (genai-core/client) model contents config))
  ([^Client cli model contents config] (core/compute-tokens cli model contents config)))

(defn ^{:gcp/contract {:returns {:future :completable-future :schema :gcp.genai.types/GenerateVideosOperation}}}
  generate-videos
  "Asynchronously starts video generation, returning a `CompletableFuture` of `:gcp.genai.types/GenerateVideosOperation` EDN.

  Arities:
    [model source]
    [model source config]
    [cli model source config]"
  ([model source] (generate-videos (genai-core/client) model source nil))
  ([model source config] (core/generate-videos (genai-core/client) model source config))
  ([^Client cli model source config] (core/generate-videos cli model source config)))

(defn ^{:gcp/contract {:returns {:future :completable-future :schema :gcp.genai.types/BatchJob}}}
  create-batch
  "Asynchronously creates a batch job, returning a `CompletableFuture` of `:gcp.genai.types/BatchJob` EDN.

  Arities:
    [model src]
    [model src config]
    [cli model src config]

  Pitfalls:
    - Use `\"gemini-3.5-flash-lite\"` (not retired `\"gemini-2.5-flash-lite\"`).
    - In `:inlinedRequests`, `:contents` must be `[{:role \"user\" :parts [{:text \"...\"}]}]`, not a bare string."
  ([model src] (create-batch (genai-core/client) model src nil))
  ([model src config] (core/create-batch (genai-core/client) model src config))
  ([^Client cli model src config] (core/create-batch cli model src config)))

(defn ^{:gcp/contract {:returns {:future :completable-future :schema :gcp.genai.types/BatchJob}}}
  get-batch
  "Asynchronously retrieves a batch job by name, returning a `CompletableFuture` of `:gcp.genai.types/BatchJob` EDN.

  Arities:
    [name]
    [name config]
    [cli name config]"
  ([name] (get-batch (genai-core/client) name nil))
  ([name config] (core/get-batch (genai-core/client) name config))
  ([^Client cli name config] (core/get-batch cli name config)))

(defn ^{:gcp/contract {:returns {:future :completable-future :schema :gcp.genai.types/CachedContent}}}
  create-cache
  "Asynchronously creates a context cache, returning a `CompletableFuture` of `:gcp.genai.types/CachedContent` EDN.

  Arities:
    [model]
    [model config]
    [cli model config]"
  ([model] (create-cache (genai-core/client) model nil))
  ([model config] (core/create-cache (genai-core/client) model config))
  ([^Client cli model config] (core/create-cache cli model config)))

(defn ^{:gcp/contract {:returns {:future :completable-future :schema :gcp.genai.types/CachedContent}}}
  get-cache
  "Asynchronously retrieves a context cache by name, returning a `CompletableFuture` of `:gcp.genai.types/CachedContent` EDN.

  Arities:
    [name]
    [name config]
    [cli name config]"
  ([name] (get-cache (genai-core/client) name nil))
  ([name config] (core/get-cache (genai-core/client) name config))
  ([^Client cli name config] (core/get-cache cli name config)))

(defn ^{:gcp/contract {:returns {:future :completable-future :schema :gcp.genai.types/File}}}
  get-file
  "Asynchronously retrieves file metadata by name, returning a `CompletableFuture` of `:gcp.genai.types/File` EDN.

  Arities:
    [name]
    [name config]
    [cli name config]"
  ([name] (get-file (genai-core/client) name nil))
  ([name config] (core/get-file (genai-core/client) name config))
  ([^Client cli name config] (core/get-file cli name config)))

(defn ^{:gcp/contract {:returns {:future :completable-future :schema :gcp.genai.types/GenerateVideosOperation}}}
  get-videos-operation
  "Asynchronously polls a `GenerateVideosOperation`, returning a `CompletableFuture` of EDN.

  Arities:
    [op]
    [op config]
    [cli op config]"
  ([op] (get-videos-operation (genai-core/client) op nil))
  ([op config] (core/get-videos-operation (genai-core/client) op config))
  ([^Client cli op config] (core/get-videos-operation cli op config)))

(defn ^{:gcp/contract {:returns {:future :completable-future :schema :gcp.genai.types/AuthToken}}}
  create-auth-token
  "Asynchronously creates an ephemeral auth token, returning a `CompletableFuture` of `:gcp.genai.types/AuthToken` EDN.

  Arities:
    []
    [config]
    [cli config]"
  ([] (create-auth-token (genai-core/client) nil))
  ([config] (core/create-auth-token (genai-core/client) config))
  ([^Client cli config] (core/create-auth-token cli config)))

(defn ^{:gcp/contract {:returns {:future :completable-future :schema :any :doc "CompletableFuture of com.google.genai.types.TuningJob."}}}
  get-tuning-job
  "Asynchronously retrieves a tuning job by name, returning a `CompletableFuture` of `com.google.genai.types.TuningJob`.

  Arities:
    [name]
    [name config]
    [cli name config]"
  ([name] (get-tuning-job (genai-core/client) name nil))
  ([name config] (core/get-tuning-job (genai-core/client) name config))
  ([^Client cli name config] (core/get-tuning-job cli name config)))

(defn ^{:gcp/contract {:returns {:future :completable-future :schema :any :doc "CompletableFuture of com.google.genai.types.TuningJob."}}}
  tune
  "Asynchronously creates a supervised tuning job, returning a `CompletableFuture` of `com.google.genai.types.TuningJob`.

  Arities:
    [base-model dataset]
    [base-model dataset config]
    [cli base-model dataset config]"
  ([base-model dataset] (tune (genai-core/client) base-model dataset nil))
  ([base-model dataset config] (core/tune (genai-core/client) base-model dataset config))
  ([^Client cli base-model dataset config] (core/tune cli base-model dataset config)))

(defn ^{:gcp/contract {:returns {:future :completable-future :schema :gcp.genai.types/FileSearchStore}}}
  get-file-search-store
  "Asynchronously retrieves a file search store by name, returning a `CompletableFuture` of `:gcp.genai.types/FileSearchStore` EDN.

  Arities:
    [name]
    [name config]
    [cli name config]"
  ([name] (get-file-search-store (genai-core/client) name nil))
  ([name config] (core/get-file-search-store (genai-core/client) name config))
  ([^Client cli name config] (core/get-file-search-store cli name config)))

(defn ^{:gcp/contract {:returns {:handle true :class 'com.google.genai.AsyncChat :doc "Stateful async chat session handle."}}}
  create-chat
  "Creates an async stateful chat session (`AsyncChat`) bound to a model.

  Arities:
    [model]
    [model config]
    [cli model config]"
  ([model] (core/create-chat (genai-core/client) model))
  ([model config] (core/create-chat (genai-core/client) model config))
  ([^Client cli model config] (core/create-chat cli model config)))

(defn ^{:gcp/contract {:returns {:future :completable-future :schema :gcp.genai.gaos.models.decisions/CreateDecisionResponse}}}
  create-decision
  "Asynchronously evaluates a batch of structured decision questions, returning a `CompletableFuture` of `:gcp.genai.gaos.models.decisions/CreateDecisionResponse` EDN.

  Arities:
    [request]
    [cli request]
    [request opts]
    [cli request opts]

  Pitfalls:
    - Put `:model` (\"gemini-decision-1\" / \"gemini-decision-2\") inside `request`, `:instructions` inside each question map, `:type` (\"noul\" / \"choice\" / \"score\"), and pass `{:api-version \"v1beta\"}` as `opts`."
  ([request] (core/create-decision (genai-core/client) request))
  ([cli-or-request request-or-opts]
   (if (instance? Client cli-or-request)
     (core/create-decision cli-or-request request-or-opts)
     (core/create-decision (genai-core/client) cli-or-request request-or-opts)))
  ([^Client cli request opts] (core/create-decision cli request opts)))
