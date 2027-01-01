;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.EmbedContentConfig
  {:doc "Optional parameters for the embed_content method."
   :file-git-sha "c8eba8d58e3c973f67345c2eb31563b5c5a87f0c"
   :fqcn "com.google.genai.types.EmbedContentConfig"
   :gcp.dev/certification
     {:base-seed 1798637236360
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798637236360 :standard 1798637236361 :stress 1798637236362}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:16.374558626Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get int let some? when])
  (:require [gcp.genai.types.HttpOptions :as HttpOptions]
            [gcp.global :as global])
  (:import [com.google.genai.types EmbedContentConfig
            EmbedContentConfig$Builder]))

(declare from-edn to-edn)

(defn ^EmbedContentConfig from-edn
  [arg]
  (global/strict! :gcp.genai.types/EmbedContentConfig arg :from-edn)
  (let [builder (EmbedContentConfig/builder)]
    (when (some? (get arg :audioTrackExtraction))
      (.audioTrackExtraction builder (get arg :audioTrackExtraction)))
    (when (some? (get arg :autoTruncate))
      (.autoTruncate builder (get arg :autoTruncate)))
    (when (some? (get arg :documentOcr))
      (.documentOcr builder (get arg :documentOcr)))
    (when (some? (get arg :httpOptions))
      (.httpOptions builder (HttpOptions/from-edn (get arg :httpOptions))))
    (when (some? (get arg :mimeType)) (.mimeType builder (get arg :mimeType)))
    (when (some? (get arg :outputDimensionality))
      (.outputDimensionality builder (int (get arg :outputDimensionality))))
    (when (some? (get arg :taskType)) (.taskType builder (get arg :taskType)))
    (when (some? (get arg :title)) (.title builder (get arg :title)))
    (.build builder)))

(defn to-edn
  [^EmbedContentConfig arg]
  (when arg
    (let [res (cond-> {}
                (.isPresent (.audioTrackExtraction arg))
                  (assoc :audioTrackExtraction
                    (when (.isPresent (.audioTrackExtraction arg))
                      (.get (.audioTrackExtraction arg))))
                (.isPresent (.autoTruncate arg))
                  (assoc :autoTruncate
                    (when (.isPresent (.autoTruncate arg))
                      (.get (.autoTruncate arg))))
                (.isPresent (.documentOcr arg)) (assoc :documentOcr
                                                  (when (.isPresent
                                                          (.documentOcr arg))
                                                    (.get (.documentOcr arg))))
                (.isPresent (.httpOptions arg))
                  (assoc :httpOptions
                    (when (.isPresent (.httpOptions arg))
                      (HttpOptions/to-edn (.get (.httpOptions arg)))))
                (.isPresent (.mimeType arg))
                  (assoc :mimeType
                    (when (.isPresent (.mimeType arg)) (.get (.mimeType arg))))
                (.isPresent (.outputDimensionality arg))
                  (assoc :outputDimensionality
                    (when (.isPresent (.outputDimensionality arg))
                      (.get (.outputDimensionality arg))))
                (.isPresent (.taskType arg))
                  (assoc :taskType
                    (when (.isPresent (.taskType arg)) (.get (.taskType arg))))
                (.isPresent (.title arg)) (assoc :title
                                            (when (.isPresent (.title arg))
                                              (.get (.title arg)))))]
      (global/strict! :gcp.genai.types/EmbedContentConfig res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc "Optional parameters for the embed_content method.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/EmbedContentConfig}
   [:audioTrackExtraction
    {:optional true,
     :getter-doc
       "Gemini platform only. Whether to extract audio from video content. Only applicable to Gemini\nEmbedding 2 models.",
     :setter-doc
       "Setter for audioTrackExtraction.\n\n<p>audioTrackExtraction: Gemini platform only. Whether to extract audio from video content.\nOnly applicable to Gemini Embedding 2 models."}
    :boolean]
   [:autoTruncate
    {:optional true,
     :getter-doc
       "Gemini platform only. Whether to silently truncate inputs longer than the max sequence length.\nIf this option is set to false, oversized inputs will lead to an INVALID_ARGUMENT error,\nsimilar to other text APIs.",
     :setter-doc
       "Setter for autoTruncate.\n\n<p>autoTruncate: Gemini platform only. Whether to silently truncate inputs longer than the\nmax sequence length. If this option is set to false, oversized inputs will lead to an\nINVALID_ARGUMENT error, similar to other text APIs."}
    :boolean]
   [:documentOcr
    {:optional true,
     :getter-doc
       "Gemini platform only. Whether to enable OCR for document content. Only applicable to Gemini\nEmbedding 2 models.",
     :setter-doc
       "Setter for documentOcr.\n\n<p>documentOcr: Gemini platform only. Whether to enable OCR for document content. Only\napplicable to Gemini Embedding 2 models."}
    :boolean]
   [:httpOptions
    {:optional true,
     :getter-doc "Used to override HTTP request options.",
     :setter-doc
       "Setter for httpOptions.\n\n<p>httpOptions: Used to override HTTP request options."}
    :gcp.genai.types/HttpOptions]
   [:mimeType
    {:optional true,
     :getter-doc "Gemini platform only. The MIME type of the input.",
     :setter-doc
       "Setter for mimeType.\n\n<p>mimeType: Gemini platform only. The MIME type of the input."}
    [:string {:min 1, :gen/max 1}]]
   [:outputDimensionality
    {:optional true,
     :getter-doc
       "Reduced dimension for the output embedding. If set, excessive values in the output embedding\nare truncated from the end. Supported by newer models since 2024 only. You cannot set this\nvalue if using the earlier model (`models/embedding-001`).",
     :setter-doc
       "Setter for outputDimensionality.\n\n<p>outputDimensionality: Reduced dimension for the output embedding. If set, excessive values\nin the output embedding are truncated from the end. Supported by newer models since 2024\nonly. You cannot set this value if using the earlier model (`models/embedding-001`)."}
    :i32]
   [:taskType
    {:optional true,
     :getter-doc "Type of task for which the embedding will be used.",
     :setter-doc
       "Setter for taskType.\n\n<p>taskType: Type of task for which the embedding will be used."}
    [:string {:min 1, :gen/max 1}]]
   [:title
    {:optional true,
     :getter-doc
       "Title for the text. Only applicable when TaskType is `RETRIEVAL_DOCUMENT`.",
     :setter-doc
       "Setter for title.\n\n<p>title: Title for the text. Only applicable when TaskType is `RETRIEVAL_DOCUMENT`."}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.genai.types.EmbedContentConfig"
                          {:gcp.genai.types/EmbedContentConfig schema})