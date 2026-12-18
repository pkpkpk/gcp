;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.EmbeddingsBatchJobSource
  {:doc ""
   :file-git-sha "e8471bfa0ce73328e0c3beb748d7335657814547"
   :fqcn "com.google.genai.types.EmbeddingsBatchJobSource"
   :gcp.dev/certification
     {:base-seed 1797534691392
      :manifest "3130ea42-e561-5b18-8ade-50e38a13a39e"
      :passed-stages
        {:smoke 1797534691392 :standard 1797534691393 :stress 1797534691394}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-17T19:11:32.829679329Z"}}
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