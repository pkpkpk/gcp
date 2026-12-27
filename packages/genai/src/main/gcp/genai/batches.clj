(ns gcp.genai.batches
  "Idiomatic Clojure facade for Google GenAI Batches (client.batches)."
  (:refer-clojure :exclude [get list])
  (:require
   [gcp.genai.batches.core :as core]
   [gcp.genai.core :as genai-core])
  (:import
   [com.google.genai Client]))

(defn create
  "Creates a batch generation job (50% discount vs synchronous `generate-content`).

  Arities:
    [model src]
    [model src config]
    [cli model src]
    [cli model src config]

  Parameters:
    `model`  — model ID string (use `\"gemini-3.5-flash-lite\"`; NOT retired `\"gemini-2.5-flash-lite\"`)
    `src`    — `:gcp.genai.types/BatchJobSource` EDN map:
               - `:inlinedRequests` — vector of `:gcp.genai.types/InlinedRequest` maps
                                      `{:contents [{:role \"user\" :parts [{:text \"...\"}]}] :metadata {...} :config {...}}`
               - `:gcsUri`          — vector of GCS URIs (Vertex AI / batch JSONL)
               - `:fileName`        — Gemini Developer API file resource name (e.g. `\"files/12345\"`)
               - `:format`          — optional format (`\"jsonl\"`, `\"bigquery\"`, `\"vertex-dataset\"`)
    `config` — optional `:gcp.genai.types/CreateBatchJobConfig` EDN map (`:displayName`, `:dest`)

  Pitfalls:
    - `\"gemini-2.5-flash-lite\"` is retired for new users (404). Use `\"gemini-3.5-flash-lite\"`.
    - `gemma-4-26b-a4b-it` and `gemma-4-31b-it` do NOT support `batchGenerateContent`.
    - Inside `:inlinedRequests`, `:contents` MUST be a sequence of `Content` maps
      `[{:role \"user\" :parts [{:text prompt}]}]` — passing a bare string coerces it as a
      sequence of characters into empty `Content` objects and fails with code 3!
    - Responses may contain `:thoughtSignature` `Byte` vectors; strip before Fressian/konserve caching.

  Returns: `:gcp.genai.types/BatchJob` EDN map (`:name`, `:state`, `:dest [:inlinedResponses]`).

  Example:
    (gcp.genai.batches/create \"gemini-3.5-flash-lite\"
      {:inlinedRequests [{:contents [{:role \"user\" :parts [{:text \"Reply OK.\"}]}]
                          :metadata {:id \"req-1\"}}]})"
  ([model src]
   (core/create (genai-core/client) model src nil))
  ([a b c]
   (if (instance? Client a)
     (core/create a b c nil)
     (core/create (genai-core/client) a b c)))
  ([^Client cli model src config]
   (core/create cli model src config)))

(defn create-embeddings
  "Creates an embeddings batch job.

  Arities:
    [model src]
    [model src config]
    [cli model src]
    [cli model src config]

  Parameters:
    `src`    — `:gcp.genai.types/EmbeddingsBatchJobSource` EDN map (`:fileName` or `:inlinedRequests`)
    `config` — optional `:gcp.genai.types/CreateEmbeddingsBatchJobConfig` EDN map

  Returns: `:gcp.genai.types/BatchJob` EDN map."
  ([model src]
   (core/create-embeddings (genai-core/client) model src nil))
  ([a b c]
   (if (instance? Client a)
     (core/create-embeddings a b c nil)
     (core/create-embeddings (genai-core/client) a b c)))
  ([^Client cli model src config]
   (core/create-embeddings cli model src config)))

(defn get
  "Retrieves a batch job status and results by resource name (e.g. `\"batches/...\"`).

  Arities:
    [name]
    [name config]
    [cli name]
    [cli name config]

  Parameters:
    `name`   — batch job resource name string returned by `create`
    `config` — optional `:gcp.genai.types/GetBatchJobConfig` EDN map

  Returns: `:gcp.genai.types/BatchJob` EDN map (`:state`, `:dest [:inlinedResponses]`, `:error`)."
  ([name]
   (core/get-job (genai-core/client) name nil))
  ([a b]
   (if (instance? Client a)
     (core/get-job a b nil)
     (core/get-job (genai-core/client) a b)))
  ([^Client cli name config]
   (core/get-job cli name config)))

(defn cancel
  "Requests cancellation of an in-flight batch job by name.

  Arities:
    [name]
    [name config]
    [cli name]
    [cli name config]

  Parameters:
    `config` — optional `:gcp.genai.types/CancelBatchJobConfig` EDN map"
  ([name]
   (core/cancel (genai-core/client) name nil))
  ([a b]
   (if (instance? Client a)
     (core/cancel a b nil)
     (core/cancel (genai-core/client) a b)))
  ([^Client cli name config]
   (core/cancel cli name config)))

(defn delete
  "Deletes a batch job resource by name (destructive operation).

  Arities:
    [name]
    [name config]
    [cli name]
    [cli name config]

  Parameters:
    `config` — optional `:gcp.genai.types/DeleteBatchJobConfig` EDN map

  Returns: `:gcp.genai.types/DeleteResourceJob` EDN map."
  ([name]
   (core/delete (genai-core/client) name nil))
  ([a b]
   (if (instance? Client a)
     (core/delete a b nil)
     (core/delete (genai-core/client) a b)))
  ([^Client cli name config]
   (core/delete cli name config)))

(defn list
  "Lists batch jobs as a lazy eduction of `:gcp.genai.types/BatchJob` EDN maps.

  Arities:
    []
    [config]
    [cli]
    [cli config]

  Parameters:
    `config` — optional `:gcp.genai.types/ListBatchJobsConfig` EDN map (`:pageSize`, `:pageToken`, `:filter`)

  Pitfalls:
    - Returns a lazy eduction over a `Pager`; bound with `(take n ...)`.

  Returns: lazy eduction of `:gcp.genai.types/BatchJob` EDN maps."
  ([]
   (core/list-jobs (genai-core/client) nil))
  ([arg]
   (if (instance? Client arg)
     (core/list-jobs arg nil)
     (core/list-jobs (genai-core/client) arg)))
  ([^Client cli config]
   (core/list-jobs cli config)))
