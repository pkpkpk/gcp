;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.RagRetrievalConfigRankingLlmRanker
  {:doc "Config for LlmRanker. This data type is not supported in Gemini API."
   :file-git-sha "40480f4e784f076be787c0c3213918e88ffc4296"
   :fqcn "com.google.genai.types.RagRetrievalConfigRankingLlmRanker"
   :gcp.dev/certification
     {:base-seed 1798405292626
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798405292626 :standard 1798405292627 :stress 1798405292628}
      :protocol-hash
        "d7f465afe14d283333d0b500bc76bec60270d776c51cc012968b75af9ed60136"
      :timestamp "2026-12-27T21:01:34.766780744Z"}}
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