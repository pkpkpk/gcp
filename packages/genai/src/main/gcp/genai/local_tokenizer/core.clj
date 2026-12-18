(ns gcp.genai.local-tokenizer.core
  "Core execution helpers for gcp.genai.local-tokenizer."
  (:require
   [gcp.genai.types.ComputeTokensResult :as ComputeTokensResult]
   [gcp.genai.types.Content :as Content]
   [gcp.genai.types.CountTokensConfig :as CountTokensConfig]
   [gcp.genai.types.CountTokensResult :as CountTokensResult])
  (:import
   [com.google.genai LocalTokenizer]
   [com.google.genai.types Content CountTokensConfig]
   [java.util List]))

(defn ^LocalTokenizer tokenizer
  [^String model-name]
  (LocalTokenizer. model-name))

(defn- ->contents
  [contents]
  (cond
    (string? contents) contents
    (map? contents) (Content/from-edn contents)
    (sequential? contents) (mapv #(if (instance? Content %) % (Content/from-edn %)) contents)
    :else contents))

(defn count-tokens
  ([^LocalTokenizer tok contents]
   (count-tokens tok contents nil))
  ([^LocalTokenizer tok contents config]
   (let [cfg (when config (CountTokensConfig/from-edn config))
         c   (->contents contents)
         res (cond
               (and (string? c) cfg) (.countTokens tok ^String c ^CountTokensConfig cfg)
               (string? c) (.countTokens tok ^String c)
               (and (instance? Content c) cfg) (.countTokens tok ^Content c ^CountTokensConfig cfg)
               (instance? Content c) (.countTokens tok ^Content c)
               cfg (.countTokens tok ^List c ^CountTokensConfig cfg)
               :else (.countTokens tok ^List c))]
     (CountTokensResult/to-edn res))))

(defn compute-tokens
  [^LocalTokenizer tok contents]
  (let [c   (->contents contents)
        res (cond
              (string? c) (.computeTokens tok ^String c)
              (instance? Content c) (.computeTokens tok ^Content c)
              :else (.computeTokens tok ^List c))]
    (ComputeTokensResult/to-edn res)))
