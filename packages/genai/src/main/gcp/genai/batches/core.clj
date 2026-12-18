(ns gcp.genai.batches.core
  "Core execution helpers for gcp.genai.batches."
  (:require
   [gcp.genai.types.BatchJob :as BatchJob]
   [gcp.genai.types.BatchJobSource :as BatchJobSource]
   [gcp.genai.types.CancelBatchJobConfig :as CancelBatchJobConfig]
   [gcp.genai.types.CreateBatchJobConfig :as CreateBatchJobConfig]
   [gcp.genai.types.CreateEmbeddingsBatchJobConfig :as CreateEmbeddingsBatchJobConfig]
   [gcp.genai.types.DeleteBatchJobConfig :as DeleteBatchJobConfig]
   [gcp.genai.types.DeleteResourceJob :as DeleteResourceJob]
   [gcp.genai.types.EmbeddingsBatchJobSource :as EmbeddingsBatchJobSource]
   [gcp.genai.types.GetBatchJobConfig :as GetBatchJobConfig]
   [gcp.genai.types.ListBatchJobsConfig :as ListBatchJobsConfig])
  (:import
   [com.google.genai Client Pager]))

(defn create
  [^Client cli ^String model src config]
  (let [s   (if (map? src) (BatchJobSource/from-edn src) src)
        cfg (when config (CreateBatchJobConfig/from-edn config))]
    (BatchJob/to-edn (.create (.batches cli) model ^com.google.genai.types.BatchJobSource s cfg))))

(defn create-embeddings
  [^Client cli ^String model src config]
  (let [s   (if (map? src) (EmbeddingsBatchJobSource/from-edn src) src)
        cfg (when config (CreateEmbeddingsBatchJobConfig/from-edn config))]
    (BatchJob/to-edn (.createEmbeddings (.batches cli) model ^com.google.genai.types.EmbeddingsBatchJobSource s cfg))))

(defn get-job
  [^Client cli ^String name config]
  (let [cfg (when config (GetBatchJobConfig/from-edn config))]
    (BatchJob/to-edn (.get (.batches cli) name cfg))))

(defn cancel
  [^Client cli ^String name config]
  (let [cfg (when config (CancelBatchJobConfig/from-edn config))]
    (.cancel (.batches cli) name cfg)
    nil))

(defn delete
  [^Client cli ^String name config]
  (let [cfg (when config (DeleteBatchJobConfig/from-edn config))]
    (DeleteResourceJob/to-edn (.delete (.batches cli) name cfg))))

(defn list-jobs
  [^Client cli config]
  (let [cfg   (when config (ListBatchJobsConfig/from-edn config))
        ^Pager pager (.list (.batches cli) cfg)]
    (eduction (map BatchJob/to-edn) pager)))
