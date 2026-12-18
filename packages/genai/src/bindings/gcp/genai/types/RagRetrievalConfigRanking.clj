;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.RagRetrievalConfigRanking
  {:doc
     "Config for ranking and reranking. This data type is not supported in Gemini API."
   :file-git-sha "40480f4e784f076be787c0c3213918e88ffc4296"
   :fqcn "com.google.genai.types.RagRetrievalConfigRanking"
   :gcp.dev/certification
     {:base-seed 1797598537827
      :manifest "3130ea42-e561-5b18-8ade-50e38a13a39e"
      :passed-stages
        {:smoke 1797598537827 :standard 1797598537828 :stress 1797598537829}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-18T12:55:38.666215885Z"}}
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
  {:post
     [(global/strict! :gcp.genai.types/RagRetrievalConfigRanking % :to-edn)]}
  (when arg
    (cond-> {}
      (.isPresent (.llmRanker arg))
        (assoc :llmRanker
          (when (.isPresent (.llmRanker arg))
            (RagRetrievalConfigRankingLlmRanker/to-edn (.get (.llmRanker
                                                               arg)))))
      (.isPresent (.rankService arg))
        (assoc :rankService
          (when (.isPresent (.rankService arg))
            (RagRetrievalConfigRankingRankService/to-edn (.get (.rankService
                                                                 arg))))))))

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