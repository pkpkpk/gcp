;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.RagRetrievalConfig
  {:doc
     "Specifies the context retrieval config. This data type is not supported in Gemini API."
   :file-git-sha "40480f4e784f076be787c0c3213918e88ffc4296"
   :fqcn "com.google.genai.types.RagRetrievalConfig"
   :gcp.dev/certification
     {:base-seed 1798637219990
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798637219990 :standard 1798637219991 :stress 1798637219992}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:00.012035201Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get int let some? when])
  (:require
    [gcp.genai.types.RagRetrievalConfigFilter :as RagRetrievalConfigFilter]
    [gcp.genai.types.RagRetrievalConfigHybridSearch :as
     RagRetrievalConfigHybridSearch]
    [gcp.genai.types.RagRetrievalConfigRanking :as RagRetrievalConfigRanking]
    [gcp.global :as global])
  (:import [com.google.genai.types RagRetrievalConfig
            RagRetrievalConfig$Builder]))

(declare from-edn to-edn)

(defn ^RagRetrievalConfig from-edn
  [arg]
  (global/strict! :gcp.genai.types/RagRetrievalConfig arg :from-edn)
  (let [builder (RagRetrievalConfig/builder)]
    (when (some? (get arg :filter))
      (.filter builder (RagRetrievalConfigFilter/from-edn (get arg :filter))))
    (when (some? (get arg :hybridSearch))
      (.hybridSearch builder
                     (RagRetrievalConfigHybridSearch/from-edn
                       (get arg :hybridSearch))))
    (when (some? (get arg :ranking))
      (.ranking builder
                (RagRetrievalConfigRanking/from-edn (get arg :ranking))))
    (when (some? (get arg :topK)) (.topK builder (int (get arg :topK))))
    (.build builder)))

(defn to-edn
  [^RagRetrievalConfig arg]
  (when arg
    (let [res (cond-> {}
                (.isPresent (.filter arg)) (assoc :filter
                                             (when (.isPresent (.filter arg))
                                               (RagRetrievalConfigFilter/to-edn
                                                 (.get (.filter arg)))))
                (.isPresent (.hybridSearch arg))
                  (assoc :hybridSearch
                    (when (.isPresent (.hybridSearch arg))
                      (RagRetrievalConfigHybridSearch/to-edn
                        (.get (.hybridSearch arg)))))
                (.isPresent (.ranking arg))
                  (assoc :ranking
                    (when (.isPresent (.ranking arg))
                      (RagRetrievalConfigRanking/to-edn (.get (.ranking arg)))))
                (.isPresent (.topK arg)) (assoc :topK
                                           (when (.isPresent (.topK arg))
                                             (.get (.topK arg)))))]
      (global/strict! :gcp.genai.types/RagRetrievalConfig res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Specifies the context retrieval config. This data type is not supported in Gemini API.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/RagRetrievalConfig}
   [:filter
    {:optional true,
     :getter-doc "Optional. Config for filters.",
     :setter-doc
       "Setter for filter.\n\n<p>filter: Optional. Config for filters."}
    :gcp.genai.types/RagRetrievalConfigFilter]
   [:hybridSearch
    {:optional true,
     :getter-doc "Optional. Config for Hybrid Search.",
     :setter-doc
       "Setter for hybridSearch.\n\n<p>hybridSearch: Optional. Config for Hybrid Search."}
    :gcp.genai.types/RagRetrievalConfigHybridSearch]
   [:ranking
    {:optional true,
     :getter-doc "Optional. Config for ranking and reranking.",
     :setter-doc
       "Setter for ranking.\n\n<p>ranking: Optional. Config for ranking and reranking."}
    :gcp.genai.types/RagRetrievalConfigRanking]
   [:topK
    {:optional true,
     :getter-doc "Optional. The number of contexts to retrieve.",
     :setter-doc
       "Setter for topK.\n\n<p>topK: Optional. The number of contexts to retrieve."}
    :i32]])

(global/include-registry! "gcp.genai.types.RagRetrievalConfig"
                          {:gcp.genai.types/RagRetrievalConfig schema})