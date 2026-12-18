;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.RagRetrievalConfigHybridSearch
  {:doc "Config for Hybrid Search. This data type is not supported in Gemini API."
   :file-git-sha "40480f4e784f076be787c0c3213918e88ffc4296"
   :fqcn "com.google.genai.types.RagRetrievalConfigHybridSearch"
   :gcp.dev/certification
     {:base-seed 1797534250205
      :manifest "3130ea42-e561-5b18-8ade-50e38a13a39e"
      :passed-stages
        {:smoke 1797534250205 :standard 1797534250206 :stress 1797534250207}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-17T19:04:11.190445165Z"}}
  (:require [gcp.global :as global])
  (:import [com.google.genai.types RagRetrievalConfigHybridSearch
            RagRetrievalConfigHybridSearch$Builder]))

(declare from-edn to-edn)

(defn ^RagRetrievalConfigHybridSearch from-edn
  [arg]
  (global/strict! :gcp.genai.types/RagRetrievalConfigHybridSearch arg :from-edn)
  (let [builder (RagRetrievalConfigHybridSearch/builder)]
    (when (some? (get arg :alpha)) (.alpha builder (float (get arg :alpha))))
    (.build builder)))

(defn to-edn
  [^RagRetrievalConfigHybridSearch arg]
  {:post [(global/strict! :gcp.genai.types/RagRetrievalConfigHybridSearch
                          %
                          :to-edn)]}
  (when arg
    (cond-> {}
      (.isPresent (.alpha arg))
        (assoc :alpha (when (.isPresent (.alpha arg)) (.get (.alpha arg)))))))

(def schema
  [:map
   {:closed true,
    :doc
      "Config for Hybrid Search. This data type is not supported in Gemini API.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/RagRetrievalConfigHybridSearch}
   [:alpha
    {:optional true,
     :getter-doc
       "Optional. Alpha value controls the weight between dense and sparse vector search results. The\nrange is [0, 1], while 0 means sparse vector search only and 1 means dense vector search only.\nThe default value is 0.5 which balances sparse and dense vector search equally.",
     :setter-doc
       "Setter for alpha.\n\n<p>alpha: Optional. Alpha value controls the weight between dense and sparse vector search\nresults. The range is [0, 1], while 0 means sparse vector search only and 1 means dense\nvector search only. The default value is 0.5 which balances sparse and dense vector search\nequally."}
    :f32]])

(global/include-registry! "gcp.genai.types.RagRetrievalConfigHybridSearch"
                          {:gcp.genai.types/RagRetrievalConfigHybridSearch
                             schema})