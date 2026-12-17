(ns gcp.genai.core
  "Core client lifecycle and execution helpers for gcp.genai."
  (:require
   [gcp.genai.types.ComputeTokensConfig :as ComputeTokensConfig]
   [gcp.genai.types.ComputeTokensResponse :as ComputeTokensResponse]
   [gcp.genai.types.Content :as Content]
   [gcp.genai.types.CountTokensConfig :as CountTokensConfig]
   [gcp.genai.types.CountTokensResponse :as CountTokensResponse]
   [gcp.genai.types.EmbedContentConfig :as EmbedContentConfig]
   [gcp.genai.types.EmbedContentResponse :as EmbedContentResponse]
   [gcp.genai.types.GenerateContentConfig :as GenerateContentConfig]
   [gcp.genai.types.GenerateContentResponse :as GenerateContentResponse]
   [gcp.global :as global])
  (:import
   [com.google.genai Client Client$Builder ResponseStream]
   [com.google.genai.types Content]
   [java.util List]))

(def ^:dynamic *client* nil)
(defonce ^:private *clients (atom {}))

(defn ^Client build-client
  "Constructs a com.google.genai.Client from an optional config map."
  ([] (Client.))
  ([{:keys [api-key project location vertex-ai?]}]
   (let [^Client$Builder b (Client/builder)]
     (when api-key (.apiKey b ^String api-key))
     (when project (.project b ^String project))
     (when location (.location b ^String location))
     (when (some? vertex-ai?) (.vertexAI b (boolean vertex-ai?)))
     (.build b))))

(defn ^Client client
  "Returns a cached or default com.google.genai.Client."
  ([] (or *client*
          (get @*clients ::default)
          (let [c (build-client)]
            (swap! *clients assoc ::default c)
            c)))
  ([arg]
   (cond
     (instance? Client arg) arg
     (map? arg) (or (get @*clients arg)
                    (let [c (build-client arg)]
                      (swap! *clients assoc arg c)
                      c))
     :else (throw (ex-info "Expected Client or config map" {:arg arg})))))

(defn- ->contents
  [contents]
  (cond
    (string? contents) contents
    (map? contents) (Content/from-edn contents)
    (sequential? contents) (mapv #(if (instance? Content %) % (Content/from-edn %)) contents)
    :else contents))

(defn generate-content
  [^Client cli ^String model contents config]
  (let [cfg (when config (GenerateContentConfig/from-edn config))
        c   (->contents contents)
        resp (cond
               (string? c) (.generateContent (.models cli) model ^String c cfg)
               (instance? Content c) (.generateContent (.models cli) model ^Content c cfg)
               :else (.generateContent (.models cli) model ^List c cfg))]
    (GenerateContentResponse/to-edn resp)))

(defn generate-content-stream
  "Returns a lazy eduction of GenerateContentResponse EDN maps over ResponseStream.
   Caller should consume within a `with-open` or close the underlying stream if needed."
  [^Client cli ^String model contents config]
  (let [cfg (when config (GenerateContentConfig/from-edn config))
        c   (->contents contents)
        ^ResponseStream stream
        (cond
          (string? c) (.generateContentStream (.models cli) model ^String c cfg)
          (instance? Content c) (.generateContentStream (.models cli) model ^Content c cfg)
          :else (.generateContentStream (.models cli) model ^List c cfg))]
    (eduction (map GenerateContentResponse/to-edn) stream)))

(defn embed-content
  [^Client cli ^String model contents config]
  (let [cfg (when config (EmbedContentConfig/from-edn config))
        c   (->contents contents)
        resp (cond
               (string? c) (.embedContent (.models cli) model ^String c cfg)
               (instance? Content c) (.embedContent (.models cli) model ^Content c cfg)
               :else (.embedContent (.models cli) model ^List c cfg))]
    (EmbedContentResponse/to-edn resp)))

(defn count-tokens
  [^Client cli ^String model contents config]
  (let [cfg (when config (CountTokensConfig/from-edn config))
        c   (->contents contents)
        resp (cond
               (string? c) (.countTokens (.models cli) model ^String c cfg)
               :else (.countTokens (.models cli) model ^List c cfg))]
    (CountTokensResponse/to-edn resp)))

(defn compute-tokens
  [^Client cli ^String model contents config]
  (let [cfg (when config (ComputeTokensConfig/from-edn config))
        c   (->contents contents)
        resp (cond
               (string? c) (.computeTokens (.models cli) model ^String c cfg)
               :else (.computeTokens (.models cli) model ^List c cfg))]
    (ComputeTokensResponse/to-edn resp)))
