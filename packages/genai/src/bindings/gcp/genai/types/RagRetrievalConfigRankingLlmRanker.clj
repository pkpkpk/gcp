;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.RagRetrievalConfigRankingLlmRanker
  {:doc "Config for LlmRanker. This data type is not supported in Gemini API."
   :file-git-sha "40480f4e784f076be787c0c3213918e88ffc4296"
   :fqcn "com.google.genai.types.RagRetrievalConfigRankingLlmRanker"
   :gcp.dev/certification
     {:base-seed 1798842837532
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798842837532 :standard 1798842837533 :stress 1798842837534}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:33:57.536501159Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let some? when])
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
  (when arg
    (let [res (cond-> {}
                (.isPresent (.modelName arg)) (assoc :modelName
                                                (when (.isPresent (.modelName
                                                                    arg))
                                                  (.get (.modelName arg)))))]
      (global/strict! :gcp.genai.types/RagRetrievalConfigRankingLlmRanker
                      res
                      :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc "Config for LlmRanker. This data type is not supported in Gemini API.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/RagRetrievalConfigRankingLlmRanker}
   [:modelName
    {:optional true,
     :doc
       "Setter for modelName.\n\nmodelName: Optional. The model name used for ranking. See [Supported\nmodels](https://cloud.google.com/vertex-ai/generative-ai/docs/model-reference/inference#supported-models)."}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.genai.types.RagRetrievalConfigRankingLlmRanker"
                          {:gcp.genai.types/RagRetrievalConfigRankingLlmRanker
                             schema})