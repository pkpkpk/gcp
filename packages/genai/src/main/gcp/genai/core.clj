(ns gcp.genai.core
  "Core client lifecycle and execution helpers for gcp.genai."
  (:require
   [gcp.genai.types.ComputeTokensConfig :as ComputeTokensConfig]
   [gcp.genai.types.ComputeTokensResponse :as ComputeTokensResponse]
   [gcp.genai.types.Content :as Content]
   [gcp.genai.types.CountTokensConfig :as CountTokensConfig]
   [gcp.genai.types.CountTokensResponse :as CountTokensResponse]
   [gcp.genai.types.DeleteModelConfig :as DeleteModelConfig]
   [gcp.genai.types.DeleteModelResponse :as DeleteModelResponse]
   [gcp.genai.types.EditImageConfig :as EditImageConfig]
   [gcp.genai.types.EditImageResponse :as EditImageResponse]
   [gcp.genai.types.EmbedContentConfig :as EmbedContentConfig]
   [gcp.genai.types.EmbedContentResponse :as EmbedContentResponse]
   [gcp.genai.types.GenerateContentConfig :as GenerateContentConfig]
   [gcp.genai.types.GenerateContentResponse :as GenerateContentResponse]
   [gcp.genai.types.GenerateImagesConfig :as GenerateImagesConfig]
   [gcp.genai.types.GenerateImagesResponse :as GenerateImagesResponse]
   [gcp.genai.types.GenerateVideosConfig :as GenerateVideosConfig]
   [gcp.genai.types.GenerateVideosOperation :as GenerateVideosOperation]
   [gcp.genai.types.GenerateVideosSource :as GenerateVideosSource]
   [gcp.genai.types.GetModelConfig :as GetModelConfig]
   [gcp.genai.types.Image :as Image]
   [gcp.genai.types.ListModelsConfig :as ListModelsConfig]
   [gcp.genai.types.Model :as Model]
   [gcp.genai.types.RecontextImageConfig :as RecontextImageConfig]
   [gcp.genai.types.RecontextImageResponse :as RecontextImageResponse]
   [gcp.genai.types.RecontextImageSource :as RecontextImageSource]
   [gcp.genai.types.SegmentImageConfig :as SegmentImageConfig]
   [gcp.genai.types.SegmentImageResponse :as SegmentImageResponse]
   [gcp.genai.types.SegmentImageSource :as SegmentImageSource]
   [gcp.genai.types.UpdateModelConfig :as UpdateModelConfig]
   [gcp.genai.types.UpscaleImageConfig :as UpscaleImageConfig]
   [gcp.genai.types.UpscaleImageResponse :as UpscaleImageResponse]
   [gcp.global :as global])
  (:import
   [com.google.genai Client Client$Builder Pager ResponseStream]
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

(defn generate-videos
  [^Client cli ^String model source config]
  (let [src  (if (map? source) (GenerateVideosSource/from-edn source) source)
        cfg  (when config (GenerateVideosConfig/from-edn config))
        resp (.generateVideos (.models cli) model ^com.google.genai.types.GenerateVideosSource src cfg)]
    (GenerateVideosOperation/to-edn resp)))

(defn upscale-image
  [^Client cli ^String model image ^String upscale-factor config]
  (let [img  (if (map? image) (Image/from-edn image) image)
        cfg  (when config (UpscaleImageConfig/from-edn config))
        resp (.upscaleImage (.models cli) model ^com.google.genai.types.Image img upscale-factor cfg)]
    (UpscaleImageResponse/to-edn resp)))

(defn recontext-image
  [^Client cli ^String model source config]
  (let [src  (if (map? source) (RecontextImageSource/from-edn source) source)
        cfg  (when config (RecontextImageConfig/from-edn config))
        resp (.recontextImage (.models cli) model ^com.google.genai.types.RecontextImageSource src cfg)]
    (RecontextImageResponse/to-edn resp)))

(defn segment-image
  [^Client cli ^String model source config]
  (let [src  (if (map? source) (SegmentImageSource/from-edn source) source)
        cfg  (when config (SegmentImageConfig/from-edn config))
        resp (.segmentImage (.models cli) model ^com.google.genai.types.SegmentImageSource src cfg)]
    (SegmentImageResponse/to-edn resp)))

(defn get-model
  [^Client cli ^String model config]
  (let [cfg (when config (GetModelConfig/from-edn config))]
    (Model/to-edn (.get (.models cli) model cfg))))

(defn update-model
  [^Client cli ^String model config]
  (let [cfg (when config (UpdateModelConfig/from-edn config))]
    (Model/to-edn (.update (.models cli) model cfg))))

(defn delete-model
  [^Client cli ^String model config]
  (let [cfg (when config (DeleteModelConfig/from-edn config))]
    (DeleteModelResponse/to-edn (.delete (.models cli) model cfg))))

(defn list-models
  [^Client cli config]
  (let [cfg   (when config (ListModelsConfig/from-edn config))
        ^Pager pager (.list (.models cli) cfg)]
    (eduction (map Model/to-edn) pager)))

(defn generate-images
  [^Client cli ^String model ^String prompt config]
  (let [cfg (when config (GenerateImagesConfig/from-edn config))]
    (GenerateImagesResponse/to-edn (.generateImages (.models cli) model prompt cfg))))

(defn edit-image
  [^Client cli ^String model ^String prompt reference-images config]
  (let [refs (vec reference-images)
        cfg  (when config (EditImageConfig/from-edn config))]
    (EditImageResponse/to-edn (.editImage (.models cli) model prompt ^List refs cfg))))
