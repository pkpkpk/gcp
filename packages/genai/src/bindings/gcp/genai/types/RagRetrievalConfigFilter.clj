;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.RagRetrievalConfigFilter
  {:doc "Config for filters. This data type is not supported in Gemini API."
   :file-git-sha "40480f4e784f076be787c0c3213918e88ffc4296"
   :fqcn "com.google.genai.types.RagRetrievalConfigFilter"
   :gcp.dev/certification
     {:base-seed 1798405286339
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798405286339 :standard 1798405286340 :stress 1798405286341}
      :protocol-hash
        "d7f465afe14d283333d0b500bc76bec60270d776c51cc012968b75af9ed60136"
      :timestamp "2026-12-27T21:01:28.663344377Z"}}
  (:require [gcp.global :as global])
  (:import [com.google.genai.types RagRetrievalConfigFilter
            RagRetrievalConfigFilter$Builder]))

(declare from-edn to-edn)

(defn ^RagRetrievalConfigFilter from-edn
  [arg]
  (global/strict! :gcp.genai.types/RagRetrievalConfigFilter arg :from-edn)
  (let [builder (RagRetrievalConfigFilter/builder)]
    (when (some? (get arg :metadataFilter))
      (.metadataFilter builder (get arg :metadataFilter)))
    (when (some? (get arg :vectorDistanceThreshold))
      (.vectorDistanceThreshold builder
                                (double (get arg :vectorDistanceThreshold))))
    (when (some? (get arg :vectorSimilarityThreshold))
      (.vectorSimilarityThreshold builder
                                  (double (get arg
                                               :vectorSimilarityThreshold))))
    (.build builder)))

(defn to-edn
  [^RagRetrievalConfigFilter arg]
  {:post [(global/strict! :gcp.genai.types/RagRetrievalConfigFilter % :to-edn)]}
  (when arg
    (cond-> {}
      (.isPresent (.metadataFilter arg)) (assoc :metadataFilter
                                           (when (.isPresent (.metadataFilter
                                                               arg))
                                             (.get (.metadataFilter arg))))
      (.isPresent (.vectorDistanceThreshold arg))
        (assoc :vectorDistanceThreshold
          (when (.isPresent (.vectorDistanceThreshold arg))
            (.get (.vectorDistanceThreshold arg))))
      (.isPresent (.vectorSimilarityThreshold arg))
        (assoc :vectorSimilarityThreshold
          (when (.isPresent (.vectorSimilarityThreshold arg))
            (.get (.vectorSimilarityThreshold arg)))))))

(def schema
  [:map
   {:closed true,
    :doc "Config for filters. This data type is not supported in Gemini API.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/RagRetrievalConfigFilter}
   [:metadataFilter
    {:optional true,
     :getter-doc "Optional. String for metadata filtering.",
     :setter-doc
       "Setter for metadataFilter.\n\n<p>metadataFilter: Optional. String for metadata filtering."}
    [:string {:min 1, :gen/max 1}]]
   [:vectorDistanceThreshold
    {:optional true,
     :getter-doc
       "Optional. Only returns contexts with vector distance smaller than the threshold.",
     :setter-doc
       "Setter for vectorDistanceThreshold.\n\n<p>vectorDistanceThreshold: Optional. Only returns contexts with vector distance smaller than\nthe threshold."}
    :f64]
   [:vectorSimilarityThreshold
    {:optional true,
     :getter-doc
       "Optional. Only returns contexts with vector similarity larger than the threshold.",
     :setter-doc
       "Setter for vectorSimilarityThreshold.\n\n<p>vectorSimilarityThreshold: Optional. Only returns contexts with vector similarity larger\nthan the threshold."}
    :f64]])

(global/include-registry! "gcp.genai.types.RagRetrievalConfigFilter"
                          {:gcp.genai.types/RagRetrievalConfigFilter schema})