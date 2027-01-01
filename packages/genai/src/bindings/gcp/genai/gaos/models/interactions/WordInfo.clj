;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.gaos.models.interactions.WordInfo
  {:doc
     "WordInfo\n\n<p>Word-level ASR annotation for transcription output.\nCarries the word text, optional timing, and optional speaker attribution."
   :file-git-sha "0f83cc5ec8a296eca7ceca63a58f5d875369329e"
   :fqcn "com.google.genai.gaos.models.interactions.WordInfo"
   :gcp.dev/certification
     {:base-seed 1798637220610
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798637220610 :standard 1798637220611 :stress 1798637220612}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:00.616311414Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get int let not= some->> some?
                   when])
  (:require [gcp.global :as global])
  (:import [com.google.genai.gaos.models.interactions WordInfo
            WordInfo$Builder]))

(declare from-edn to-edn)

(defn ^WordInfo from-edn
  [arg]
  (global/strict! :gcp.genai.gaos.models.interactions/WordInfo arg :from-edn)
  (let [builder (WordInfo/builder)]
    (when (some? (get arg :endIndex))
      (.endIndex builder (int (get arg :endIndex))))
    (when (some? (get arg :endOffset))
      (.endOffset builder (get arg :endOffset)))
    (when (some? (get arg :languageCode))
      (.languageCode builder (get arg :languageCode)))
    (when (some? (get arg :speaker)) (.speaker builder (get arg :speaker)))
    (when (some? (get arg :startIndex))
      (.startIndex builder (int (get arg :startIndex))))
    (when (some? (get arg :startOffset))
      (.startOffset builder (get arg :startOffset)))
    (when (some? (get arg :text)) (.text builder (get arg :text)))
    (.build builder)))

(defn to-edn
  [^WordInfo arg]
  (when arg
    (let [res
            (cond-> {}
              (.isPresent (.endIndex arg)) (assoc :endIndex
                                             (when (.isPresent (.endIndex arg))
                                               (.get (.endIndex arg))))
              (.isPresent (.endOffset arg))
                (assoc :endOffset
                  (when (.isPresent (.endOffset arg)) (.get (.endOffset arg))))
              (.isPresent (.languageCode arg)) (assoc :languageCode
                                                 (when (.isPresent
                                                         (.languageCode arg))
                                                   (.get (.languageCode arg))))
              (.isPresent (.speaker arg)) (assoc :speaker
                                            (when (.isPresent (.speaker arg))
                                              (.get (.speaker arg))))
              (.isPresent (.startIndex arg)) (assoc :startIndex
                                               (when (.isPresent (.startIndex
                                                                   arg))
                                                 (.get (.startIndex arg))))
              (.isPresent (.startOffset arg)) (assoc :startOffset
                                                (when (.isPresent (.startOffset
                                                                    arg))
                                                  (.get (.startOffset arg))))
              (.isPresent (.text arg))
                (assoc :text (when (.isPresent (.text arg)) (.get (.text arg))))
              (some->> (.type arg)
                       (not= ""))
                (assoc :type (.type arg)))]
      (global/strict! :gcp.genai.gaos.models.interactions/WordInfo res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "WordInfo\n\n<p>Word-level ASR annotation for transcription output.\nCarries the word text, optional timing, and optional speaker attribution.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.gaos.models.interactions/WordInfo}
   [:endIndex
    {:optional true,
     :getter-doc "End of the attributed segment, exclusive.",
     :setter-doc "End of the attributed segment, exclusive."} :i32]
   [:endOffset
    {:optional true,
     :getter-doc
       "End offset in time of the word relative to the start of the audio.\nPresent when timestamp_granularities contains \"word\".",
     :setter-doc
       "End offset in time of the word relative to the start of the audio.\nPresent when timestamp_granularities contains \"word\"."}
    [:string {:min 1, :gen/max 1}]]
   [:languageCode
    {:optional true,
     :getter-doc
       "Optional. Represents the\n[IETF BCP-47](https://en.wikipedia.org/wiki/IETF_language_tag) language\ncode of the detected language for this word or segment (e.g. \"en\", \"es\").\nPopulated automatically in `verbatim` transcription mode.",
     :setter-doc
       "Optional. Represents the\n[IETF BCP-47](https://en.wikipedia.org/wiki/IETF_language_tag) language\ncode of the detected language for this word or segment (e.g. \"en\", \"es\").\nPopulated automatically in `verbatim` transcription mode."}
    [:string {:min 1, :gen/max 1}]]
   [:speaker
    {:optional true,
     :getter-doc
       "Optional. Speaker label for this word (e.g. \"spk_1\", \"spk_2\").\nPresent when diarization_mode is set in TranscriptionConfig.",
     :setter-doc
       "Optional. Speaker label for this word (e.g. \"spk_1\", \"spk_2\").\nPresent when diarization_mode is set in TranscriptionConfig."}
    [:string {:min 1, :gen/max 1}]]
   [:startIndex
    {:optional true,
     :getter-doc
       "Start of segment of the response that is attributed to this source.\n\n<p>Index indicates the start of the segment, measured in bytes.",
     :setter-doc
       "Start of segment of the response that is attributed to this source.\n\n<p>Index indicates the start of the segment, measured in bytes."}
    :i32]
   [:startOffset
    {:optional true,
     :getter-doc
       "Start offset in time of the word relative to the start of the audio.\nPresent when timestamp_granularities contains \"word\".",
     :setter-doc
       "Start offset in time of the word relative to the start of the audio.\nPresent when timestamp_granularities contains \"word\"."}
    [:string {:min 1, :gen/max 1}]]
   [:text
    {:optional true,
     :getter-doc "The transcribed word.",
     :setter-doc "The transcribed word."} [:string {:min 1, :gen/max 1}]]
   [:type {:read-only? true} [:= "word_info"]]])

(global/include-registry! "gcp.genai.gaos.models.interactions.WordInfo"
                          {:gcp.genai.gaos.models.interactions/WordInfo schema})