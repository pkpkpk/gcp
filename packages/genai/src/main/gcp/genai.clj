(ns gcp.genai
  "Idiomatic Clojure facade for Google GenAI (com.google.genai).

  Model availability quirks (verified 2026-12):
  - Decisions API (`/v1beta/decisions`): use `gcp.genai.decisions/create` with
    \"gemini-decision-1\" (or \"gemini-decision-2\") and `{:api-version \"v1beta\"}`.
  - Bulk Batch API (`gcp.genai.batches/create`): \"gemini-2.5-flash-lite\" is retired
    for new users (404); use \"gemini-3.5-flash-lite\" for `:inlinedRequests`.
  - Direct escalation: \"gemini-2.5-flash\" is retired for new users (404); use
    \"gemini-3.5-flash\".
  - Gemma 4 (\"gemma-4-26b-a4b-it\", \"gemma-4-31b-it\"): emits `{:thought true}` parts
    in responses and does not support `batches/create`."
  (:require
   [gcp.genai.core :as core]
   [gcp.global.discovery :as discovery]
   [gcp.global.manifest :as manifest])
  (:import
   [com.google.genai Client]))

(defn ^Client client
  "Returns a cached or default `com.google.genai.Client`.

  Arities:
    []    — default client (reads `GOOGLE_API_KEY` / `GEMINI_API_KEY` env or ADC)
    [arg] — existing `Client` instance or config map
            `{:api-key :string, :project :string, :location :string, :vertex-ai? :boolean}`

  Returns: `com.google.genai.Client`."
  ([] (core/client))
  ([arg] (core/client arg)))

(defn generate-content
  "Generates model content for a model, contents, and optional config.

  Arities:
    [arg]                     — map `{:client Client, :model :string, :contents ..., :config GenerateContentConfig}`
    [model contents]          — default client, no config
    [cli arg]                 — explicit client + `{:model :contents :config}` map
    [model contents config]   — default client + config map
    [cli model contents]      — explicit client, no config
    [cli model contents cfg]  — explicit client + config map

  Parameters:
    `model`    — model ID string (e.g. \"gemini-3.5-flash-lite\", \"gemini-3.5-flash\", \"gemma-4-26b-a4b-it\")
    `contents` — string prompt, `Content` map `{:role \"user\" :parts [{:text \"...\"}]}`, or seq of `Content`
    `config`   — optional `:gcp.genai.types/GenerateContentConfig` EDN map (camelCase keys:
                 `:systemInstruction`, `:temperature`, `:maxOutputTokens`, `:responseMimeType`, `:responseSchema`)

  Pitfalls:
    - Gemma 4 models emit `{:thought true :text \"...\"}` parts alongside answer text;
      filter out parts where `(:thought part)` is truthy when extracting final output.
    - `\"gemini-2.5-flash\"` and `\"gemini-2.5-flash-lite\"` return 404 for new users;
      use `\"gemini-3.5-flash-lite\"` or `\"gemini-3.5-flash\"`.

  Returns: `:gcp.genai.types/GenerateContentResponse` EDN map (`:candidates [0 :content :parts]`, `:usageMetadata`).

  Example:
    (gcp.genai/generate-content \"gemini-3.5-flash-lite\" \"Summarize Clojure.\" {:maxOutputTokens 256})"
  ([arg]
   (let [{:keys [client model contents config]} arg]
     (core/generate-content (or client (core/client)) model contents config)))
  ([a b]
   (if (instance? Client a)
     (let [{:keys [model contents config]} b]
       (core/generate-content a model contents config))
     (core/generate-content (core/client) a b nil)))
  ([a b c]
   (if (instance? Client a)
     (core/generate-content a b c nil)
     (core/generate-content (core/client) a b c)))
  ([^Client cli model contents config]
   (core/generate-content cli model contents config)))

(defn generate-content-stream
  "Streams model content as a lazy eduction of `:gcp.genai.types/GenerateContentResponse` EDN maps.

  Arities:
    [model contents]
    [model contents config]
    [cli model contents]
    [cli model contents config]

  Parameters:
    `contents` — string prompt, `Content` map, or seq of `Content`
    `config`   — optional `:gcp.genai.types/GenerateContentConfig` EDN map

  Pitfalls:
    - Returns a lazy eduction over `ResponseStream`; consume promptly or realize eagerly with `vec`.
    - Filter `{:thought true}` parts when streaming Gemma 4 models.

  Returns: lazy eduction of `:gcp.genai.types/GenerateContentResponse` EDN maps.

  Example:
    (into [] (gcp.genai/generate-content-stream \"gemini-3.5-flash-lite\" \"Write a haiku.\"))"
  ([model contents]
   (core/generate-content-stream (core/client) model contents nil))
  ([a b c]
   (if (instance? Client a)
     (core/generate-content-stream a b c nil)
     (core/generate-content-stream (core/client) a b c)))
  ([^Client cli model contents config]
   (core/generate-content-stream cli model contents config)))

(defn embed-content
  "Generates vector embeddings for a model and contents.

  Arities:
    [model contents]
    [model contents config]
    [cli model contents]
    [cli model contents config]

  Parameters:
    `contents` — string, `Content` map, or seq of `Content`
    `config`   — optional `:gcp.genai.types/EmbedContentConfig` EDN map
                 (`:taskType`, `:title`, `:outputDimensionality`)

  Returns: `:gcp.genai.types/EmbedContentResponse` EDN map (`:embeddings`).

  Example:
    (gcp.genai/embed-content \"text-embedding-004\" \"Hello world\")"
  ([model contents]
   (core/embed-content (core/client) model contents nil))
  ([a b c]
   (if (instance? Client a)
     (core/embed-content a b c nil)
     (core/embed-content (core/client) a b c)))
  ([^Client cli model contents config]
   (core/embed-content cli model contents config)))

(defn count-tokens
  "Counts tokens for a model and contents via the remote API (see `gcp.genai.local-tokenizer` for offline counting).

  Arities:
    [model contents]
    [model contents config]
    [cli model contents]
    [cli model contents config]

  Parameters:
    `contents` — string, `Content` map, or seq of `Content`
    `config`   — optional `:gcp.genai.types/CountTokensConfig` EDN map

  Returns: `:gcp.genai.types/CountTokensResponse` EDN map (`:totalTokens`).

  Example:
    (gcp.genai/count-tokens \"gemini-3.5-flash-lite\" \"Count these tokens.\")"
  ([model contents]
   (core/count-tokens (core/client) model contents nil))
  ([a b c]
   (if (instance? Client a)
     (core/count-tokens a b c nil)
     (core/count-tokens (core/client) a b c)))
  ([^Client cli model contents config]
   (core/count-tokens cli model contents config)))

(defn compute-tokens
  "Computes token IDs and token strings for a model and contents.

  Arities:
    [model contents]
    [model contents config]
    [cli model contents]
    [cli model contents config]

  Parameters:
    `contents` — string, `Content` map, or seq of `Content`
    `config`   — optional `:gcp.genai.types/ComputeTokensConfig` EDN map

  Returns: `:gcp.genai.types/ComputeTokensResponse` EDN map (`:tokensInfo`)."
  ([model contents]
   (core/compute-tokens (core/client) model contents nil))
  ([a b c]
   (if (instance? Client a)
     (core/compute-tokens a b c nil)
     (core/compute-tokens (core/client) a b c)))
  ([^Client cli model contents config]
   (core/compute-tokens cli model contents config)))

(defn generate-videos
  "Starts an asynchronous video generation long-running operation.

  Arities:
    [model source]
    [model source config]
    [cli model source]
    [cli model source config]

  Parameters:
    `source` — `:gcp.genai.types/GenerateVideosSource` EDN map (`:prompt`, `:image`, `:video`)
    `config` — optional `:gcp.genai.types/GenerateVideosConfig` EDN map

  Pitfalls:
    - Returns an operation map; poll completion with `gcp.genai.operations/get-videos-operation`.

  Returns: `:gcp.genai.types/GenerateVideosOperation` EDN map."
  ([model source]
   (core/generate-videos (core/client) model source nil))
  ([a b c]
   (if (instance? Client a)
     (core/generate-videos a b c nil)
     (core/generate-videos (core/client) a b c)))
  ([^Client cli model source config]
   (core/generate-videos cli model source config)))

(defn upscale-image
  "Upscales an image by `upscale-factor` (e.g. \"x2\", \"x4\").

  Arities:
    [model image upscale-factor]
    [model image upscale-factor config]
    [cli model image upscale-factor]
    [cli model image upscale-factor config]

  Parameters:
    `image`          — `:gcp.genai.types/Image` EDN map or instance
    `upscale-factor` — string factor (e.g. \"x2\", \"x4\")
    `config`         — optional `:gcp.genai.types/UpscaleImageConfig` EDN map

  Returns: `:gcp.genai.types/UpscaleImageResponse` EDN map."
  ([model image upscale-factor]
   (core/upscale-image (core/client) model image upscale-factor nil))
  ([a b c d]
   (if (instance? Client a)
     (core/upscale-image a b c d nil)
     (core/upscale-image (core/client) a b c d)))
  ([^Client cli model image upscale-factor config]
   (core/upscale-image cli model image upscale-factor config)))

(defn recontext-image
  "Recontextualizes an image (e.g. product placement / virtual try-on).

  Arities:
    [model source]
    [model source config]
    [cli model source]
    [cli model source config]

  Parameters:
    `source` — `:gcp.genai.types/RecontextImageSource` EDN map
    `config` — optional `:gcp.genai.types/RecontextImageConfig` EDN map

  Returns: `:gcp.genai.types/RecontextImageResponse` EDN map."
  ([model source]
   (core/recontext-image (core/client) model source nil))
  ([a b c]
   (if (instance? Client a)
     (core/recontext-image a b c nil)
     (core/recontext-image (core/client) a b c)))
  ([^Client cli model source config]
   (core/recontext-image cli model source config)))

(defn segment-image
  "Segments objects or regions within an image.

  Arities:
    [model source]
    [model source config]
    [cli model source]
    [cli model source config]

  Parameters:
    `source` — `:gcp.genai.types/SegmentImageSource` EDN map
    `config` — optional `:gcp.genai.types/SegmentImageConfig` EDN map

  Returns: `:gcp.genai.types/SegmentImageResponse` EDN map."
  ([model source]
   (core/segment-image (core/client) model source nil))
  ([a b c]
   (if (instance? Client a)
     (core/segment-image a b c nil)
     (core/segment-image (core/client) a b c)))
  ([^Client cli model source config]
   (core/segment-image cli model source config)))

(defn get-model
  "Retrieves metadata for a model by name (e.g. \"models/gemini-3.5-flash-lite\").

  Arities:
    [model]
    [model config]
    [cli model]
    [cli model config]

  Parameters:
    `model`  — model resource name string
    `config` — optional `:gcp.genai.types/GetModelConfig` EDN map

  Returns: `:gcp.genai.types/Model` EDN map."
  ([model]
   (core/get-model (core/client) model nil))
  ([a b]
   (if (instance? Client a)
     (core/get-model a b nil)
     (core/get-model (core/client) a b)))
  ([^Client cli model config]
   (core/get-model cli model config)))

(defn update-model
  "Updates mutable metadata fields on a tuned model.

  Arities:
    [model config]
    [cli model config]

  Parameters:
    `model`  — model resource name string
    `config` — `:gcp.genai.types/UpdateModelConfig` EDN map

  Returns: updated `:gcp.genai.types/Model` EDN map."
  ([model config]
   (core/update-model (core/client) model config))
  ([^Client cli model config]
   (core/update-model cli model config)))

(defn delete-model
  "Deletes a tuned model by name (destructive operation).

  Arities:
    [model]
    [model config]
    [cli model]
    [cli model config]

  Parameters:
    `model`  — model resource name string
    `config` — optional `:gcp.genai.types/DeleteModelConfig` EDN map

  Returns: `:gcp.genai.types/DeleteModelResponse` EDN map."
  ([model]
   (core/delete-model (core/client) model nil))
  ([a b]
   (if (instance? Client a)
     (core/delete-model a b nil)
     (core/delete-model (core/client) a b)))
  ([^Client cli model config]
   (core/delete-model cli model config)))

(defn list-models
  "Lists available GenAI models as a lazy eduction of `:gcp.genai.types/Model` EDN maps.

  Arities:
    []
    [config]
    [cli]
    [cli config]

  Parameters:
    `config` — optional `:gcp.genai.types/ListModelsConfig` EDN map (`:pageSize`, `:pageToken`, `:queryBase`)

  Pitfalls:
    - Returns a lazy eduction over a `Pager`; use `(take n ...)` to bound pagination.

  Returns: lazy eduction of `:gcp.genai.types/Model` EDN maps.

  Example:
    (mapv :name (take 5 (gcp.genai/list-models)))"
  ([]
   (core/list-models (core/client) nil))
  ([arg]
   (if (instance? Client arg)
     (core/list-models arg nil)
     (core/list-models (core/client) arg)))
  ([^Client cli config]
   (core/list-models cli config)))

(defn generate-images
  "Generates images from a text prompt using an Imagen model.

  Arities:
    [model prompt]
    [model prompt config]
    [cli model prompt]
    [cli model prompt config]

  Parameters:
    `prompt` — text description of the image to generate
    `config` — optional `:gcp.genai.types/GenerateImagesConfig` EDN map (`:numberOfImages`, `:aspectRatio`)

  Returns: `:gcp.genai.types/GenerateImagesResponse` EDN map (`:generatedImages`)."
  ([model prompt]
   (core/generate-images (core/client) model prompt nil))
  ([a b c]
   (if (instance? Client a)
     (core/generate-images a b c nil)
     (core/generate-images (core/client) a b c)))
  ([^Client cli model prompt config]
   (core/generate-images cli model prompt config)))

(defn edit-image
  "Edits an image using a text prompt and reference images.

  Arities:
    [model prompt reference-images]
    [model prompt reference-images config]
    [cli model prompt reference-images]
    [cli model prompt reference-images config]

  Parameters:
    `prompt`           — editing instruction string
    `reference-images` — sequence of `ReferenceImage` objects/maps
    `config`           — optional `:gcp.genai.types/EditImageConfig` EDN map

  Returns: `:gcp.genai.types/EditImageResponse` EDN map (`:generatedImages`)."
  ([model prompt reference-images]
   (core/edit-image (core/client) model prompt reference-images nil))
  ([a b c d]
   (if (instance? Client a)
     (core/edit-image a b c d nil)
     (core/edit-image (core/client) a b c d)))
  ([^Client cli model prompt reference-images config]
   (core/edit-image cli model prompt reference-images config)))

(defn discover
  "Unified discovery & validation entry point for `gcp.genai` (covers `gcp.genai` and all 12 sub-facades).

  Examples:
    (gcp.genai/discover)
    (gcp.genai/discover :ops)
    (gcp.genai/discover :search \"batch\")
    (gcp.genai/discover :schema :gcp.genai.types/GenerateContentConfig {:depth 2})
    (gcp.genai/discover :links)"
  ([] (discovery/discover 'gcp.genai))
  ([action & args] (apply discovery/discover 'gcp.genai action args)))

(defn build-info
  "Returns build and SDK version metadata for `gcp.genai`."
  []
  (manifest/build-info 'gcp.genai))
