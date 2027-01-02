;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.RagRetrievalConfigFilter
  {:doc "Config for filters. This data type is not supported in Gemini API."
   :file-git-sha "40480f4e784f076be787c0c3213918e88ffc4296"
   :fqcn "com.google.genai.types.RagRetrievalConfigFilter"
   :gcp.dev/certification
     {:base-seed 1798842837458
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798842837458 :standard 1798842837459 :stress 1798842837460}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:33:57.462795454Z"}}
  (:refer-clojure :only [assoc cond-> declare defn double get let some? when])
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
  (when arg
    (let [res (cond-> {}
                (.isPresent (.metadataFilter arg))
                  (assoc :metadataFilter
                    (when (.isPresent (.metadataFilter arg))
                      (.get (.metadataFilter arg))))
                (.isPresent (.vectorDistanceThreshold arg))
                  (assoc :vectorDistanceThreshold
                    (when (.isPresent (.vectorDistanceThreshold arg))
                      (.get (.vectorDistanceThreshold arg))))
                (.isPresent (.vectorSimilarityThreshold arg))
                  (assoc :vectorSimilarityThreshold
                    (when (.isPresent (.vectorSimilarityThreshold arg))
                      (.get (.vectorSimilarityThreshold arg)))))]
      (global/strict! :gcp.genai.types/RagRetrievalConfigFilter res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc "Config for filters. This data type is not supported in Gemini API.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/RagRetrievalConfigFilter}
   [:metadataFilter
    {:optional true,
     :doc
       "Setter for metadataFilter.\n\nmetadataFilter: Optional. String for metadata filtering."}
    [:string {:min 1, :gen/max 1}]]
   [:vectorDistanceThreshold
    {:optional true,
     :doc
       "Setter for vectorDistanceThreshold.\n\nvectorDistanceThreshold: Optional. Only returns contexts with vector distance smaller than\nthe threshold."}
    :f64]
   [:vectorSimilarityThreshold
    {:optional true,
     :doc
       "Setter for vectorSimilarityThreshold.\n\nvectorSimilarityThreshold: Optional. Only returns contexts with vector similarity larger\nthan the threshold."}
    :f64]])

(global/include-registry! "gcp.genai.types.RagRetrievalConfigFilter"
                          {:gcp.genai.types/RagRetrievalConfigFilter schema})