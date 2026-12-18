;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.gaos.models.interactions.WordInfo
  {:doc
     "WordInfo\n\n<p>Word-level ASR annotation for transcription output.\nCarries the word text, optional timing, and optional speaker attribution."
   :file-git-sha "0f83cc5ec8a296eca7ceca63a58f5d875369329e"
   :fqcn "com.google.genai.gaos.models.interactions.WordInfo"
   :gcp.dev/certification
     {:base-seed 1797598455518
      :manifest "3130ea42-e561-5b18-8ade-50e38a13a39e"
      :passed-stages
        {:smoke 1797598455518 :standard 1797598455519 :stress 1797598455520}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-18T12:54:16.355388447Z"}}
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
  {:post
     [(global/strict! :gcp.genai.gaos.models.interactions/WordInfo % :to-edn)]}
  (when arg
    (cond-> {}
      (.isPresent (.endIndex arg)) (assoc :endIndex
                                     (when (.isPresent (.endIndex arg))
                                       (.get (.endIndex arg))))
      (.isPresent (.endOffset arg)) (assoc :endOffset
                                      (when (.isPresent (.endOffset arg))
                                        (.get (.endOffset arg))))
      (.isPresent (.languageCode arg)) (assoc :languageCode
                                         (when (.isPresent (.languageCode arg))
                                           (.get (.languageCode arg))))
      (.isPresent (.speaker arg)) (assoc :speaker
                                    (when (.isPresent (.speaker arg))
                                      (.get (.speaker arg))))
      (.isPresent (.startIndex arg)) (assoc :startIndex
                                       (when (.isPresent (.startIndex arg))
                                         (.get (.startIndex arg))))
      (.isPresent (.startOffset arg)) (assoc :startOffset
                                        (when (.isPresent (.startOffset arg))
                                          (.get (.startOffset arg))))
      (.isPresent (.text arg))
        (assoc :text (when (.isPresent (.text arg)) (.get (.text arg))))
      (some->> (.type arg)
               (not= ""))
        (assoc :type (.type arg)))))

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