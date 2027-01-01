;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.ContentEmbeddingStatistics
  {:doc
     "Statistics of the input text associated with the result of content embedding."
   :file-git-sha "c8eba8d58e3c973f67345c2eb31563b5c5a87f0c"
   :fqcn "com.google.genai.types.ContentEmbeddingStatistics"
   :gcp.dev/certification
     {:base-seed 1798637230159
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798637230159 :standard 1798637230160 :stress 1798637230161}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:10.178684852Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn float get let mapv seq some? when])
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
  (when arg
    (let [res (cond-> {}
                (.isPresent (.tokenCount arg)) (assoc :tokenCount
                                                 (when (.isPresent (.tokenCount
                                                                     arg))
                                                   (.get (.tokenCount arg))))
                (.isPresent (.tokensDetails arg))
                  (assoc :tokensDetails
                    (when (.isPresent (.tokensDetails arg))
                      (mapv ModalityTokenCount/to-edn
                        (.get (.tokensDetails arg)))))
                (.isPresent (.truncated arg)) (assoc :truncated
                                                (when (.isPresent (.truncated
                                                                    arg))
                                                  (.get (.truncated arg)))))]
      (global/strict! :gcp.genai.types/ContentEmbeddingStatistics res :to-edn)
      res)))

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