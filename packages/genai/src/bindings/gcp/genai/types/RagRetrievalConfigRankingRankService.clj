;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.RagRetrievalConfigRankingRankService
  {:doc "Config for Rank Service. This data type is not supported in Gemini API."
   :file-git-sha "40480f4e784f076be787c0c3213918e88ffc4296"
   :fqcn "com.google.genai.types.RagRetrievalConfigRankingRankService"
   :gcp.dev/certification
     {:base-seed 1797534253338
      :manifest "3130ea42-e561-5b18-8ade-50e38a13a39e"
      :passed-stages
        {:smoke 1797534253338 :standard 1797534253339 :stress 1797534253340}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-17T19:04:14.168630605Z"}}
  (:require [gcp.global :as global])
  (:import [com.google.genai.types RagRetrievalConfigRankingRankService
            RagRetrievalConfigRankingRankService$Builder]))

(declare from-edn to-edn)

(defn ^RagRetrievalConfigRankingRankService from-edn
  [arg]
  (global/strict! :gcp.genai.types/RagRetrievalConfigRankingRankService
                  arg
                  :from-edn)
  (let [builder (RagRetrievalConfigRankingRankService/builder)]
    (when (some? (get arg :modelName))
      (.modelName builder (get arg :modelName)))
    (.build builder)))

(defn to-edn
  [^RagRetrievalConfigRankingRankService arg]
  {:post [(global/strict! :gcp.genai.types/RagRetrievalConfigRankingRankService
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
    :doc
      "Config for Rank Service. This data type is not supported in Gemini API.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/RagRetrievalConfigRankingRankService}
   [:modelName
    {:optional true,
     :getter-doc
       "Optional. The model name of the rank service. Format: `semantic-ranker-512@latest`",
     :setter-doc
       "Setter for modelName.\n\n<p>modelName: Optional. The model name of the rank service. Format:\n`semantic-ranker-512@latest`"}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.genai.types.RagRetrievalConfigRankingRankService"
                          {:gcp.genai.types/RagRetrievalConfigRankingRankService
                             schema})