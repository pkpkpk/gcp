;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.RagRetrievalConfigRankingLlmRanker
  {:doc "Config for LlmRanker. This data type is not supported in Gemini API."
   :file-git-sha "40480f4e784f076be787c0c3213918e88ffc4296"
   :fqcn "com.google.genai.types.RagRetrievalConfigRankingLlmRanker"
   :gcp.dev/certification
     {:base-seed 1797598532524
      :manifest "3130ea42-e561-5b18-8ade-50e38a13a39e"
      :passed-stages
        {:smoke 1797598532524 :standard 1797598532525 :stress 1797598532526}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-18T12:55:33.366953132Z"}}
  (:require [gcp.global :as global])
  (:import [com.google.genai.types RagRetrievalConfigRankingLlmRanker
            RagRetrievalConfigRankingLlmRanker$Builder]))

(declare from-edn to-edn)

(defn ^RagRetrievalConfigRankingLlmRanker from-edn
  [arg]
  (global/strict! :gcp.genai.types/RagRetrievalConfigRankingLlmRanker
                  arg
                  :from-edn)
  (let [builder (RagRetrievalConfigRankingLlmRanker/builder)]
    (when (some? (get arg :modelName))
      (.modelName builder (get arg :modelName)))
    (.build builder)))

(defn to-edn
  [^RagRetrievalConfigRankingLlmRanker arg]
  {:post [(global/strict! :gcp.genai.types/RagRetrievalConfigRankingLlmRanker
                          %
                          :to-edn)]}
  (when arg
    (cond-> {}
      (.isPresent (.modelName arg)) (assoc :modelName
                                      (when (.isPresent (.modelName arg))
                                        (.get (.modelName arg)))))))

(def schema
  [:map
   {:closed true,
    :doc "Config for LlmRanker. This data type is not supported in Gemini API.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/RagRetrievalConfigRankingLlmRanker}
   [:modelName
    {:optional true,
     :getter-doc
       "Optional. The model name used for ranking. See [Supported\nmodels](https://cloud.google.com/vertex-ai/generative-ai/docs/model-reference/inference#supported-models).",
     :setter-doc
       "Setter for modelName.\n\n<p>modelName: Optional. The model name used for ranking. See [Supported\nmodels](https://cloud.google.com/vertex-ai/generative-ai/docs/model-reference/inference#supported-models)."}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.genai.types.RagRetrievalConfigRankingLlmRanker"
                          {:gcp.genai.types/RagRetrievalConfigRankingLlmRanker
                             schema})