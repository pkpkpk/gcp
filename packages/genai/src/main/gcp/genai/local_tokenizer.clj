(ns gcp.genai.local-tokenizer
  "Idiomatic Clojure facade for Google GenAI LocalTokenizer."
  (:require
   [gcp.genai.local-tokenizer.core :as core])
  (:import
   [com.google.genai LocalTokenizer]))

(defn ^LocalTokenizer tokenizer
  "Constructs a LocalTokenizer for model-name."
  [^String model-name]
  (core/tokenizer model-name))

(defn count-tokens
  "Counts tokens locally for contents (String, Content, or seq of Content)."
  ([^LocalTokenizer tok contents]
   (core/count-tokens tok contents))
  ([^LocalTokenizer tok contents config]
   (core/count-tokens tok contents config)))

(defn compute-tokens
  "Computes tokens locally for contents (String, Content, or seq of Content)."
  [^LocalTokenizer tok contents]
  (core/compute-tokens tok contents))
