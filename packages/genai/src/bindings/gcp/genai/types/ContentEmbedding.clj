;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.ContentEmbedding
  {:doc "The embedding generated from an input content."
   :file-git-sha "c8eba8d58e3c973f67345c2eb31563b5c5a87f0c"
   :fqcn "com.google.genai.types.ContentEmbedding"
   :gcp.dev/certification
     {:base-seed 1798405938992
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798405938992 :standard 1798405938993 :stress 1798405938994}
      :protocol-hash
        "d7f465afe14d283333d0b500bc76bec60270d776c51cc012968b75af9ed60136"
      :timestamp "2026-12-27T21:12:21.683080660Z"}}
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