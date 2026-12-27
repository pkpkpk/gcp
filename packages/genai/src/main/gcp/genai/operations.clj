(ns gcp.genai.operations
  "Idiomatic Clojure facade for Google GenAI Operations (client.operations)."
  (:refer-clojure :exclude [get])
  (:require
   [gcp.genai.core :as genai-core]
   [gcp.genai.operations.core :as core])
  (:import
   [com.google.genai Client]))

(defn get
  "Polls the latest state of a long-running operation.

  Arities:
    [op]
    [op config]
    [cli op]
    [cli op config]

  Parameters:
    `op`     — operation resource name string or operation map/instance
    `config` — optional `:gcp.genai.types/GetOperationConfig` EDN map

  Returns: operation EDN map (`:name`, `:done`, `:error`, `:response`)."
  ([op]
   (core/get-operation (genai-core/client) op nil))
  ([a b]
   (if (instance? Client a)
     (core/get-operation a b nil)
     (core/get-operation (genai-core/client) a b)))
  ([^Client cli op config]
   (core/get-operation cli op config)))

(defn get-videos-operation
  "Polls the latest state of a `GenerateVideosOperation` returned by `gcp.genai/generate-videos`.

  Arities:
    [op]
    [op config]
    [cli op]
    [cli op config]

  Parameters:
    `op`     — `:gcp.genai.types/GenerateVideosOperation` EDN map or Java instance
    `config` — optional `:gcp.genai.types/GetOperationConfig` EDN map

  Returns: `:gcp.genai.types/GenerateVideosOperation` EDN map (`:done`, `:response [:generatedVideos]`)."
  ([op]
   (core/get-videos-operation (genai-core/client) op nil))
  ([a b]
   (if (instance? Client a)
     (core/get-videos-operation a b nil)
     (core/get-videos-operation (genai-core/client) a b)))
  ([^Client cli op config]
   (core/get-videos-operation cli op config)))
