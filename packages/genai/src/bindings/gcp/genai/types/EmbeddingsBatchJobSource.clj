;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.EmbeddingsBatchJobSource
  {:doc ""
   :file-git-sha "e8471bfa0ce73328e0c3beb748d7335657814547"
   :fqcn "com.google.genai.types.EmbeddingsBatchJobSource"
   :gcp.dev/certification
     {:base-seed 1798406424181
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798406424181 :standard 1798406424182 :stress 1798406424183}
      :protocol-hash
        "d7f465afe14d283333d0b500bc76bec60270d776c51cc012968b75af9ed60136"
      :timestamp "2026-12-27T21:20:26.980301402Z"}}
  (:require [gcp.genai.types.EmbedContentBatch :as EmbedContentBatch]
            [gcp.global :as global])
  (:import [com.google.genai.types EmbeddingsBatchJobSource
            EmbeddingsBatchJobSource$Builder]))

(declare from-edn to-edn)

(defn ^EmbeddingsBatchJobSource from-edn
  [arg]
  (global/strict! :gcp.genai.types/EmbeddingsBatchJobSource arg :from-edn)
  (let [builder (EmbeddingsBatchJobSource/builder)]
    (when (some? (get arg :fileName)) (.fileName builder (get arg :fileName)))
    (when (some? (get arg :inlinedRequests))
      (.inlinedRequests builder
                        (EmbedContentBatch/from-edn (get arg
                                                         :inlinedRequests))))
    (.build builder)))

(defn to-edn
  [^EmbeddingsBatchJobSource arg]
  {:post [(global/strict! :gcp.genai.types/EmbeddingsBatchJobSource % :to-edn)]}
  (when arg
    (cond-> {}
      (.isPresent (.fileName arg)) (assoc :fileName
                                     (when (.isPresent (.fileName arg))
                                       (.get (.fileName arg))))
      (.isPresent (.inlinedRequests arg))
        (assoc :inlinedRequests
          (when (.isPresent (.inlinedRequests arg))
            (EmbedContentBatch/to-edn (.get (.inlinedRequests arg))))))))

(def schema
  [:map
   {:closed true,
    :doc "",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/EmbeddingsBatchJobSource}
   [:fileName
    {:optional true,
     :getter-doc
       "The Gemini Developer API's file resource name of the input data (e.g. \"files/12345\").",
     :setter-doc
       "Setter for fileName.\n\n<p>fileName: The Gemini Developer API's file resource name of the input data (e.g.\n\"files/12345\")."}
    [:string {:min 1, :gen/max 1}]]
   [:inlinedRequests
    {:optional true,
     :getter-doc
       "The Gemini Developer API's inlined input data to run batch job.",
     :setter-doc
       "Setter for inlinedRequests.\n\n<p>inlinedRequests: The Gemini Developer API's inlined input data to run batch job."}
    :gcp.genai.types/EmbedContentBatch]])

(global/include-registry! "gcp.genai.types.EmbeddingsBatchJobSource"
                          {:gcp.genai.types/EmbeddingsBatchJobSource schema})