(ns gcp.genai.local-tokenizer
  "Idiomatic Clojure facade for Google GenAI LocalTokenizer."
  (:require
   [gcp.genai.local-tokenizer.core :as core])
  (:import
   [com.google.genai LocalTokenizer]))

(defn ^LocalTokenizer tokenizer
  "Constructs an offline `com.google.genai.LocalTokenizer` for `model-name` (no network calls required)."
  [^String model-name]
  (core/tokenizer model-name))

(defn count-tokens
  "Counts tokens locally using `tok` for `contents` (`String`, `Content` map, or seq of `Content`).

  Arities:
    [tok contents]
    [tok contents config] — optional `:gcp.genai.types/CountTokensConfig` EDN map

  Returns: `:gcp.genai.types/CountTokensResult` EDN map (`:totalTokens`)."
  ([^LocalTokenizer tok contents]
   (core/count-tokens tok contents))
  ([^LocalTokenizer tok contents config]
   (core/count-tokens tok contents config)))

(defn compute-tokens
  "Computes token IDs and byte/string pieces locally using `tok` for `contents`.

  Returns: `:gcp.genai.types/ComputeTokensResult` EDN map (`:tokensInfo`)."
  [^LocalTokenizer tok contents]
  (core/compute-tokens tok contents))
