;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.ContentEmbedding
  {:doc "The embedding generated from an input content."
   :file-git-sha "c8eba8d58e3c973f67345c2eb31563b5c5a87f0c"
   :fqcn "com.google.genai.types.ContentEmbedding"
   :gcp.dev/certification
     {:base-seed 1798637230206
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798637230206 :standard 1798637230207 :stress 1798637230208}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:10.236796207Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let seq some? when])
  (:require [gcp.genai.types.ContentEmbeddingStatistics :as
             ContentEmbeddingStatistics]
            [gcp.global :as global])
  (:import [com.google.genai.types ContentEmbedding ContentEmbedding$Builder]))

(declare from-edn to-edn)

(defn ^ContentEmbedding from-edn
  [arg]
  (global/strict! :gcp.genai.types/ContentEmbedding arg :from-edn)
  (let [builder (ContentEmbedding/builder)]
    (when (some? (get arg :statistics))
      (.statistics builder
                   (ContentEmbeddingStatistics/from-edn (get arg :statistics))))
    (when (seq (get arg :values)) (.values builder (seq (get arg :values))))
    (.build builder)))

(defn to-edn
  [^ContentEmbedding arg]
  (when arg
    (let [res (cond-> {}
                (.isPresent (.statistics arg))
                  (assoc :statistics
                    (when (.isPresent (.statistics arg))
                      (ContentEmbeddingStatistics/to-edn (.get (.statistics
                                                                 arg)))))
                (.isPresent (.values arg)) (assoc :values
                                             (when (.isPresent (.values arg))
                                               (seq (.get (.values arg))))))]
      (global/strict! :gcp.genai.types/ContentEmbedding res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc "The embedding generated from an input content.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/ContentEmbedding}
   [:statistics
    {:optional true,
     :getter-doc
       "Gemini platform only. Statistics of the input text associated with this embedding.",
     :setter-doc
       "Setter for statistics.\n\n<p>statistics: Gemini platform only. Statistics of the input text associated with this\nembedding."}
    :gcp.genai.types/ContentEmbeddingStatistics]
   [:values
    {:optional true,
     :getter-doc "A list of floats representing an embedding.",
     :setter-doc
       "Setter for values.\n\n<p>values: A list of floats representing an embedding."}
    [:sequential {:min 1, :gen/max 2} :f32]]])

(global/include-registry! "gcp.genai.types.ContentEmbedding"
                          {:gcp.genai.types/ContentEmbedding schema})