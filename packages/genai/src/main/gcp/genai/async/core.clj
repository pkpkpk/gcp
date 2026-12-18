(ns gcp.genai.async.core
  "Core async helpers for gcp.genai.async (client.async.*), returning CompletableFuture."
  (:require
   [gcp.genai.decisions.core :as decisions-core]
   [gcp.genai.types.AuthToken :as AuthToken]
   [gcp.genai.types.BatchJob :as BatchJob]
   [gcp.genai.types.BatchJobSource :as BatchJobSource]
   [gcp.genai.types.CachedContent :as CachedContent]
   [gcp.genai.types.ComputeTokensConfig :as ComputeTokensConfig]
   [gcp.genai.types.ComputeTokensResponse :as ComputeTokensResponse]
   [gcp.genai.types.Content :as Content]
   [gcp.genai.types.CountTokensConfig :as CountTokensConfig]
   [gcp.genai.types.CountTokensResponse :as CountTokensResponse]
   [gcp.genai.types.CreateAuthTokenConfig :as CreateAuthTokenConfig]
   [gcp.genai.types.CreateBatchJobConfig :as CreateBatchJobConfig]
   [gcp.genai.types.CreateCachedContentConfig :as CreateCachedContentConfig]
   [gcp.genai.types.EmbedContentConfig :as EmbedContentConfig]
   [gcp.genai.types.EmbedContentResponse :as EmbedContentResponse]
   [gcp.genai.types.File :as File]
   [gcp.genai.types.FileSearchStore :as FileSearchStore]
   [gcp.genai.types.GenerateContentConfig :as GenerateContentConfig]
   [gcp.genai.types.GenerateContentResponse :as GenerateContentResponse]
   [gcp.genai.types.GenerateVideosConfig :as GenerateVideosConfig]
   [gcp.genai.types.GenerateVideosOperation :as GenerateVideosOperation]
   [gcp.genai.types.GenerateVideosSource :as GenerateVideosSource]
   [gcp.genai.types.GetBatchJobConfig :as GetBatchJobConfig]
   [gcp.genai.types.GetCachedContentConfig :as GetCachedContentConfig]
   [gcp.genai.types.GetFileConfig :as GetFileConfig]
   [gcp.genai.types.GetFileSearchStoreConfig :as GetFileSearchStoreConfig]
   [gcp.genai.types.GetOperationConfig :as GetOperationConfig]
   [gcp.genai.types.GetTuningJobConfig :as GetTuningJobConfig]
   [gcp.genai.types.TuningDataset :as TuningDataset])
  (:import
   [com.google.genai Client]
   [com.google.genai.types Content]
   [java.util List]
   [java.util.concurrent CompletableFuture]
   [java.util.function Function]))

(defn- then-edn
  ^CompletableFuture [^CompletableFuture fut to-edn-fn]
  (.thenApply fut (reify Function (apply [_ v] (to-edn-fn v)))))

(defn- ->contents
  [contents]
  (cond
    (string? contents) contents
    (map? contents) (Content/from-edn contents)
    (sequential? contents) (mapv #(if (instance? Content %) % (Content/from-edn %)) contents)
    :else contents))

(defn generate-content
  ^CompletableFuture [^Client cli ^String model contents config]
  (let [cfg (when config (GenerateContentConfig/from-edn config))
        c   (->contents contents)
        fut (cond
              (string? c) (.generateContent (.models (.async cli)) model ^String c cfg)
              (instance? Content c) (.generateContent (.models (.async cli)) model ^Content c cfg)
              :else (.generateContent (.models (.async cli)) model ^List c cfg))]
    (then-edn fut GenerateContentResponse/to-edn)))

(defn embed-content
  ^CompletableFuture [^Client cli ^String model contents config]
  (let [cfg (when config (EmbedContentConfig/from-edn config))
        c   (->contents contents)
        fut (cond
              (string? c) (.embedContent (.models (.async cli)) model ^String c cfg)
              (instance? Content c) (.embedContent (.models (.async cli)) model ^Content c cfg)
              :else (.embedContent (.models (.async cli)) model ^List c cfg))]
    (then-edn fut EmbedContentResponse/to-edn)))

(defn count-tokens
  ^CompletableFuture [^Client cli ^String model contents config]
  (let [cfg (when config (CountTokensConfig/from-edn config))
        c   (->contents contents)
        fut (cond
              (string? c) (.countTokens (.models (.async cli)) model ^String c cfg)
              :else (.countTokens (.models (.async cli)) model ^List c cfg))]
    (then-edn fut CountTokensResponse/to-edn)))

(defn compute-tokens
  ^CompletableFuture [^Client cli ^String model contents config]
  (let [cfg (when config (ComputeTokensConfig/from-edn config))
        c   (->contents contents)
        fut (cond
              (string? c) (.computeTokens (.models (.async cli)) model ^String c cfg)
              :else (.computeTokens (.models (.async cli)) model ^List c cfg))]
    (then-edn fut ComputeTokensResponse/to-edn)))

(defn generate-videos
  ^CompletableFuture [^Client cli ^String model source config]
  (let [src (if (map? source) (GenerateVideosSource/from-edn source) source)
        cfg (when config (GenerateVideosConfig/from-edn config))]
    (then-edn (.generateVideos (.models (.async cli)) model ^com.google.genai.types.GenerateVideosSource src cfg)
              GenerateVideosOperation/to-edn)))

(defn create-batch
  ^CompletableFuture [^Client cli ^String model src config]
  (let [s   (if (map? src) (BatchJobSource/from-edn src) src)
        cfg (when config (CreateBatchJobConfig/from-edn config))]
    (then-edn (.create (.batches (.async cli)) model ^com.google.genai.types.BatchJobSource s cfg)
              BatchJob/to-edn)))

(defn get-batch
  ^CompletableFuture [^Client cli ^String name config]
  (let [cfg (when config (GetBatchJobConfig/from-edn config))]
    (then-edn (.get (.batches (.async cli)) name cfg) BatchJob/to-edn)))

(defn create-cache
  ^CompletableFuture [^Client cli ^String model config]
  (let [cfg (when config (CreateCachedContentConfig/from-edn config))]
    (then-edn (.create (.caches (.async cli)) model cfg) CachedContent/to-edn)))

(defn get-cache
  ^CompletableFuture [^Client cli ^String name config]
  (let [cfg (when config (GetCachedContentConfig/from-edn config))]
    (then-edn (.get (.caches (.async cli)) name cfg) CachedContent/to-edn)))

(defn get-file
  ^CompletableFuture [^Client cli ^String name config]
  (let [cfg (when config (GetFileConfig/from-edn config))]
    (then-edn (.get (.files (.async cli)) name cfg) File/to-edn)))

(defn get-videos-operation
  ^CompletableFuture [^Client cli op config]
  (let [o   (if (map? op) (GenerateVideosOperation/from-edn op) op)
        cfg (when config (GetOperationConfig/from-edn config))]
    (then-edn (.getVideosOperation (.operations (.async cli)) ^com.google.genai.types.GenerateVideosOperation o cfg)
              GenerateVideosOperation/to-edn)))

(defn create-auth-token
  ^CompletableFuture [^Client cli config]
  (let [cfg (when config (CreateAuthTokenConfig/from-edn config))]
    (then-edn (.create (.authTokens (.async cli)) cfg) AuthToken/to-edn)))

(defn get-tuning-job
  ^CompletableFuture [^Client cli ^String name config]
  (let [cfg (when config (GetTuningJobConfig/from-edn config))]
    (.get (.tunings (.async cli)) name cfg)))

(defn tune
  ^CompletableFuture [^Client cli ^String base-model dataset config]
  (let [ds (if (map? dataset) (TuningDataset/from-edn dataset) dataset)]
    (.tune (.tunings (.async cli)) base-model ^com.google.genai.types.TuningDataset ds config)))

(defn get-file-search-store
  ^CompletableFuture [^Client cli ^String name config]
  (let [cfg (when config (GetFileSearchStoreConfig/from-edn config))]
    (then-edn (.get (.fileSearchStores (.async cli)) name cfg) FileSearchStore/to-edn)))

(defn create-chat
  ([^Client cli ^String model]
   (.create (.chats (.async cli)) model))
  ([^Client cli ^String model config]
   (let [cfg (when config (GenerateContentConfig/from-edn config))]
     (.create (.chats (.async cli)) model cfg))))

(defn create-decision
  "Asynchronously evaluates a batch of structured decision questions, returning a CompletableFuture of EDN."
  (^CompletableFuture [^Client cli request]
   (create-decision cli request nil))
  (^CompletableFuture [^Client cli request opts]
   (then-edn (.create (.decisions (.async cli)) (decisions-core/->op-request request opts))
             decisions-core/unwrap-response)))
