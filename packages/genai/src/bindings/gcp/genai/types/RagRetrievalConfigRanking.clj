;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.RagRetrievalConfigRanking
  {:doc
     "Config for ranking and reranking. This data type is not supported in Gemini API."
   :file-git-sha "40480f4e784f076be787c0c3213918e88ffc4296"
   :fqcn "com.google.genai.types.RagRetrievalConfigRanking"
   :gcp.dev/certification
     {:base-seed 1798637219952
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798637219952 :standard 1798637219953 :stress 1798637219954}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:26:59.958253556Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let some? when])
  (:require [gcp.genai.types.RagRetrievalConfigRankingLlmRanker :as
             RagRetrievalConfigRankingLlmRanker]
            [gcp.genai.types.RagRetrievalConfigRankingRankService :as
             RagRetrievalConfigRankingRankService]
            [gcp.global :as global])
  (:import [com.google.genai.types RagRetrievalConfigRanking
            RagRetrievalConfigRanking$Builder]))

(declare from-edn to-edn)

(defn ^RagRetrievalConfigRanking from-edn
  [arg]
  (global/strict! :gcp.genai.types/RagRetrievalConfigRanking arg :from-edn)
  (let [builder (RagRetrievalConfigRanking/builder)]
    (when (some? (get arg :llmRanker))
      (.llmRanker builder
                  (RagRetrievalConfigRankingLlmRanker/from-edn
                    (get arg :llmRanker))))
    (when (some? (get arg :rankService))
      (.rankService builder
                    (RagRetrievalConfigRankingRankService/from-edn
                      (get arg :rankService))))
    (.build builder)))

(defn to-edn
  [^RagRetrievalConfigRanking arg]
  (when arg
    (let [res (cond-> {}
                (.isPresent (.llmRanker arg))
                  (assoc :llmRanker
                    (when (.isPresent (.llmRanker arg))
                      (RagRetrievalConfigRankingLlmRanker/to-edn
                        (.get (.llmRanker arg)))))
                (.isPresent (.rankService arg))
                  (assoc :rankService
                    (when (.isPresent (.rankService arg))
                      (RagRetrievalConfigRankingRankService/to-edn
                        (.get (.rankService arg))))))]
      (global/strict! :gcp.genai.types/RagRetrievalConfigRanking res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Config for ranking and reranking. This data type is not supported in Gemini API.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/RagRetrievalConfigRanking}
   [:llmRanker
    {:optional true,
     :getter-doc "Optional. Config for LlmRanker.",
     :setter-doc
       "Setter for llmRanker.\n\n<p>llmRanker: Optional. Config for LlmRanker."}
    :gcp.genai.types/RagRetrievalConfigRankingLlmRanker]
   [:rankService
    {:optional true,
     :getter-doc "Optional. Config for Rank Service.",
     :setter-doc
       "Setter for rankService.\n\n<p>rankService: Optional. Config for Rank Service."}
    :gcp.genai.types/RagRetrievalConfigRankingRankService]])

(global/include-registry! "gcp.genai.types.RagRetrievalConfigRanking"
                          {:gcp.genai.types/RagRetrievalConfigRanking schema})