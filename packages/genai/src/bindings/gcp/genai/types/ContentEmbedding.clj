;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.ContentEmbedding
  {:doc "The embedding generated from an input content."
   :file-git-sha "c8eba8d58e3c973f67345c2eb31563b5c5a87f0c"
   :fqcn "com.google.genai.types.ContentEmbedding"
   :gcp.dev/certification
     {:base-seed 1797534519361
      :manifest "3130ea42-e561-5b18-8ade-50e38a13a39e"
      :passed-stages
        {:smoke 1797534519361 :standard 1797534519362 :stress 1797534519363}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-17T19:08:40.332214865Z"}}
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
  {:post [(global/strict! :gcp.genai.types/ContentEmbedding % :to-edn)]}
  (when arg
    (cond-> {}
      (.isPresent (.statistics arg)) (assoc :statistics
                                       (when (.isPresent (.statistics arg))
                                         (ContentEmbeddingStatistics/to-edn
                                           (.get (.statistics arg)))))
      (.isPresent (.values arg)) (assoc :values
                                   (when (.isPresent (.values arg))
                                     (seq (.get (.values arg))))))))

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