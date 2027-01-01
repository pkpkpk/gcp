;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.AudioTranscriptionConfig
  {:doc "The audio transcription configuration in Setup."
   :file-git-sha "f06f3711abbc755371efb10e2e0801dd675b8e28"
   :fqcn "com.google.genai.types.AudioTranscriptionConfig"
   :gcp.dev/certification
     {:base-seed 1798637225369
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798637225369 :standard 1798637225370 :stress 1798637225371}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:05.379784918Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let seq some? when])
  (:require [gcp.genai.types.AudioTranscriptionConfigMode :as
             AudioTranscriptionConfigMode]
            [gcp.genai.types.LanguageAuto :as LanguageAuto]
            [gcp.genai.types.LanguageHints :as LanguageHints]
            [gcp.global :as global])
  (:import [com.google.genai.types AudioTranscriptionConfig
            AudioTranscriptionConfig$Builder]))

(declare from-edn to-edn)

(defn ^AudioTranscriptionConfig from-edn
  [arg]
  (global/strict! :gcp.genai.types/AudioTranscriptionConfig arg :from-edn)
  (let [builder (AudioTranscriptionConfig/builder)]
    (when (seq (get arg :adaptationPhrases))
      (.adaptationPhrases builder (seq (get arg :adaptationPhrases))))
    (when (seq (get arg :customVocabulary))
      (.customVocabulary builder (seq (get arg :customVocabulary))))
    (when (some? (get arg :diarization))
      (.diarization builder (get arg :diarization)))
    (when (some? (get arg :languageAuto))
      (.languageAuto builder (LanguageAuto/from-edn (get arg :languageAuto))))
    (when (seq (get arg :languageCodes))
      (.languageCodes builder (seq (get arg :languageCodes))))
    (when (some? (get arg :languageHints))
      (.languageHints builder
                      (LanguageHints/from-edn (get arg :languageHints))))
    (when (some? (get arg :mode))
      (.mode builder (AudioTranscriptionConfigMode/from-edn (get arg :mode))))
    (when (some? (get arg :sourceText))
      (.sourceText builder (get arg :sourceText)))
    (when (some? (get arg :wordTimestamp))
      (.wordTimestamp builder (get arg :wordTimestamp)))
    (.build builder)))

(defn to-edn
  [^AudioTranscriptionConfig arg]
  (when arg
    (let [res (cond-> {}
                (.isPresent (.adaptationPhrases arg))
                  (assoc :adaptationPhrases
                    (when (.isPresent (.adaptationPhrases arg))
                      (seq (.get (.adaptationPhrases arg)))))
                (.isPresent (.customVocabulary arg))
                  (assoc :customVocabulary
                    (when (.isPresent (.customVocabulary arg))
                      (seq (.get (.customVocabulary arg)))))
                (.isPresent (.diarization arg)) (assoc :diarization
                                                  (when (.isPresent
                                                          (.diarization arg))
                                                    (.get (.diarization arg))))
                (.isPresent (.languageAuto arg))
                  (assoc :languageAuto
                    (when (.isPresent (.languageAuto arg))
                      (LanguageAuto/to-edn (.get (.languageAuto arg)))))
                (.isPresent (.languageCodes arg))
                  (assoc :languageCodes
                    (when (.isPresent (.languageCodes arg))
                      (seq (.get (.languageCodes arg)))))
                (.isPresent (.languageHints arg))
                  (assoc :languageHints
                    (when (.isPresent (.languageHints arg))
                      (LanguageHints/to-edn (.get (.languageHints arg)))))
                (.isPresent (.mode arg))
                  (assoc :mode
                    (when (.isPresent (.mode arg))
                      (AudioTranscriptionConfigMode/to-edn (.get (.mode arg)))))
                (.isPresent (.sourceText arg)) (assoc :sourceText
                                                 (when (.isPresent (.sourceText
                                                                     arg))
                                                   (.get (.sourceText arg))))
                (.isPresent (.wordTimestamp arg))
                  (assoc :wordTimestamp
                    (when (.isPresent (.wordTimestamp arg))
                      (.get (.wordTimestamp arg)))))]
      (global/strict! :gcp.genai.types/AudioTranscriptionConfig res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc "The audio transcription configuration in Setup.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/AudioTranscriptionConfig}
   [:adaptationPhrases
    {:optional true,
     :getter-doc
       "Optional. Deprecated: Use `custom_vocabulary` instead. A list of phrases to bias the speech\nrecognition model towards.",
     :setter-doc
       "Setter for adaptationPhrases.\n\n<p>adaptationPhrases: Optional. Deprecated: Use `custom_vocabulary` instead. A list of\nphrases to bias the speech recognition model towards."}
    [:sequential {:min 1, :gen/max 2} [:string {:min 1, :gen/max 1}]]]
   [:customVocabulary
    {:optional true,
     :getter-doc
       "Optional. A list of custom vocabulary phrases to bias the speech recognition model toward\nrecognizing specific terms.",
     :setter-doc
       "Setter for customVocabulary.\n\n<p>customVocabulary: Optional. A list of custom vocabulary phrases to bias the speech\nrecognition model toward recognizing specific terms."}
    [:sequential {:min 1, :gen/max 2} [:string {:min 1, :gen/max 1}]]]
   [:diarization
    {:optional true,
     :getter-doc "Optional. Configures speaker diarization.",
     :setter-doc
       "Setter for diarization.\n\n<p>diarization: Optional. Configures speaker diarization."}
    :boolean]
   [:languageAuto
    {:optional true,
     :getter-doc
       "Deprecated: Auto-detection is now the default when language_codes is omitted. This field will\nbe removed in a future version.",
     :setter-doc
       "Setter for languageAuto.\n\n<p>languageAuto: Deprecated: Auto-detection is now the default when language_codes is\nomitted. This field will be removed in a future version."}
    :gcp.genai.types/LanguageAuto]
   [:languageCodes
    {:optional true,
     :getter-doc
       "Optional. BCP-47 language codes providing hints about the languages present in the audio. If\nomitted or empty, defaults to automatic language detection.",
     :setter-doc
       "Setter for languageCodes.\n\n<p>languageCodes: Optional. BCP-47 language codes providing hints about the languages present\nin the audio. If omitted or empty, defaults to automatic language detection."}
    [:sequential {:min 1, :gen/max 2} [:string {:min 1, :gen/max 1}]]]
   [:languageHints
    {:optional true,
     :getter-doc
       "Deprecated: Use top-level language_codes instead. This field will be removed in a future\nversion.",
     :setter-doc
       "Setter for languageHints.\n\n<p>languageHints: Deprecated: Use top-level language_codes instead. This field will be\nremoved in a future version."}
    :gcp.genai.types/LanguageHints]
   [:mode
    {:optional true,
     :getter-doc
       "Optional. Configures transcription mode. Supported values: `VERBATIM`, `SMART`. If unspecified,\ndefaults to `VERBATIM` transcription. In `SMART` mode, the model performs disfluency removal\n(eliminating filler words, repetitions, and false starts), light grammatical cleanup, automatic\nformatting (paragraphs, bullet points, numbered lists), and minor user edits (inline\nself-corrections). Timestamps and diarization are incompatible with mode `SMART`.",
     :setter-doc
       "Setter for mode.\n\n<p>mode: Optional. Configures transcription mode. Supported values: `VERBATIM`, `SMART`. If\nunspecified, defaults to `VERBATIM` transcription. In `SMART` mode, the model performs\ndisfluency removal (eliminating filler words, repetitions, and false starts), light\ngrammatical cleanup, automatic formatting (paragraphs, bullet points, numbered lists), and\nminor user edits (inline self-corrections). Timestamps and diarization are incompatible with\nmode `SMART`."}
    :gcp.genai.types/AudioTranscriptionConfigMode]
   [:sourceText
    {:optional true,
     :getter-doc
       "Optional. The source text to be edited or rewritten via voice instructions. When provided in\n`SMART` mode, the model evaluates the audio input against this text and emits the complete\nreplacement text in the candidate response rather than appending to it.",
     :setter-doc
       "Setter for sourceText.\n\n<p>sourceText: Optional. The source text to be edited or rewritten via voice instructions.\nWhen provided in `SMART` mode, the model evaluates the audio input against this text and\nemits the complete replacement text in the candidate response rather than appending to it."}
    [:string {:min 1, :gen/max 1}]]
   [:wordTimestamp
    {:optional true,
     :getter-doc "Optional. Configures word-level timestamp generation.",
     :setter-doc
       "Setter for wordTimestamp.\n\n<p>wordTimestamp: Optional. Configures word-level timestamp generation."}
    :boolean]])

(global/include-registry! "gcp.genai.types.AudioTranscriptionConfig"
                          {:gcp.genai.types/AudioTranscriptionConfig schema})