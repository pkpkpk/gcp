;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.RagRetrievalConfigRankingRankService
  {:doc "Config for Rank Service. This data type is not supported in Gemini API."
   :file-git-sha "40480f4e784f076be787c0c3213918e88ffc4296"
   :fqcn "com.google.genai.types.RagRetrievalConfigRankingRankService"
   :gcp.dev/certification
     {:base-seed 1798637219919
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798637219919 :standard 1798637219920 :stress 1798637219921}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:26:59.923040999Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let some? when])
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
  (when arg
    (let [res (cond-> {}
                (.isPresent (.modelName arg)) (assoc :modelName
                                                (when (.isPresent (.modelName
                                                                    arg))
                                                  (.get (.modelName arg)))))]
      (global/strict! :gcp.genai.types/RagRetrievalConfigRankingRankService
                      res
                      :to-edn)
      res)))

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