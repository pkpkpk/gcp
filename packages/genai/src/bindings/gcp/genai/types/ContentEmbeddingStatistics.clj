;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.ContentEmbeddingStatistics
  {:doc
     "Statistics of the input text associated with the result of content embedding."
   :file-git-sha "c8eba8d58e3c973f67345c2eb31563b5c5a87f0c"
   :fqcn "com.google.genai.types.ContentEmbeddingStatistics"
   :gcp.dev/certification
     {:base-seed 1797599981760
      :manifest "3130ea42-e561-5b18-8ade-50e38a13a39e"
      :passed-stages
        {:smoke 1797599981760 :standard 1797599981761 :stress 1797599981762}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-18T13:19:42.744874914Z"}}
  (:require [gcp.genai.types.ModalityTokenCount :as ModalityTokenCount]
            [gcp.global :as global])
  (:import [com.google.genai.types ContentEmbeddingStatistics
            ContentEmbeddingStatistics$Builder]))

(declare from-edn to-edn)

(defn ^ContentEmbeddingStatistics from-edn
  [arg]
  (global/strict! :gcp.genai.types/ContentEmbeddingStatistics arg :from-edn)
  (let [builder (ContentEmbeddingStatistics/builder)]
    (when (some? (get arg :tokenCount))
      (.tokenCount builder (float (get arg :tokenCount))))
    (when (seq (get arg :tokensDetails))
      (.tokensDetails builder
                      (mapv ModalityTokenCount/from-edn
                        (get arg :tokensDetails))))
    (when (some? (get arg :truncated))
      (.truncated builder (get arg :truncated)))
    (.build builder)))

(defn to-edn
  [^ContentEmbeddingStatistics arg]
  {:post
     [(global/strict! :gcp.genai.types/ContentEmbeddingStatistics % :to-edn)]}
  (when arg
    (cond-> {}
      (.isPresent (.tokenCount arg)) (assoc :tokenCount
                                       (when (.isPresent (.tokenCount arg))
                                         (.get (.tokenCount arg))))
      (.isPresent (.tokensDetails arg))
        (assoc :tokensDetails
          (when (.isPresent (.tokensDetails arg))
            (mapv ModalityTokenCount/to-edn (.get (.tokensDetails arg)))))
      (.isPresent (.truncated arg)) (assoc :truncated
                                      (when (.isPresent (.truncated arg))
                                        (.get (.truncated arg)))))))

(def schema
  [:map
   {:closed true,
    :doc
      "Statistics of the input text associated with the result of content embedding.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/ContentEmbeddingStatistics}
   [:tokenCount
    {:optional true,
     :getter-doc "Gemini platform only. Number of tokens of the input text.",
     :setter-doc
       "Setter for tokenCount.\n\n<p>tokenCount: Gemini platform only. Number of tokens of the input text."}
    :f32]
   [:tokensDetails
    {:optional true,
     :getter-doc
       "Gemini platform only. List of modalities and their token count for the input content.",
     :setter-doc
       "Setter for tokensDetails.\n\n<p>tokensDetails: Gemini platform only. List of modalities and their token count for the\ninput content."}
    [:sequential {:min 1, :gen/max 2} :gcp.genai.types/ModalityTokenCount]]
   [:truncated
    {:optional true,
     :getter-doc
       "Gemini platform only. If the input text was truncated due to having a length longer than the\nallowed maximum input.",
     :setter-doc
       "Setter for truncated.\n\n<p>truncated: Gemini platform only. If the input text was truncated due to having a length\nlonger than the allowed maximum input."}
    :boolean]])

(global/include-registry! "gcp.genai.types.ContentEmbeddingStatistics"
                          {:gcp.genai.types/ContentEmbeddingStatistics schema})