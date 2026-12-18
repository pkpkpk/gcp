;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.Transcription
  {:doc "Audio transcription in Server Content."
   :file-git-sha "2347e267945652b473a9c04e3935000944a630b1"
   :fqcn "com.google.genai.types.Transcription"
   :gcp.dev/certification
     {:base-seed 1797599552897
      :manifest "3130ea42-e561-5b18-8ade-50e38a13a39e"
      :passed-stages
        {:smoke 1797599552897 :standard 1797599552898 :stress 1797599552899}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-18T13:12:33.867918824Z"}}
  (:require [gcp.genai.types.WordInfo :as WordInfo]
            [gcp.global :as global])
  (:import [com.google.genai.types Transcription Transcription$Builder]))

(declare from-edn to-edn)

(defn ^Transcription from-edn
  [arg]
  (global/strict! :gcp.genai.types/Transcription arg :from-edn)
  (let [builder (Transcription/builder)]
    (when (some? (get arg :endOffset))
      (.endOffset builder (get arg :endOffset)))
    (when (some? (get arg :finished)) (.finished builder (get arg :finished)))
    (when (some? (get arg :languageCode))
      (.languageCode builder (get arg :languageCode)))
    (when (some? (get arg :speakerLabel))
      (.speakerLabel builder (get arg :speakerLabel)))
    (when (some? (get arg :startOffset))
      (.startOffset builder (get arg :startOffset)))
    (when (some? (get arg :text)) (.text builder (get arg :text)))
    (when (seq (get arg :words))
      (.words builder (mapv WordInfo/from-edn (get arg :words))))
    (.build builder)))

(defn to-edn
  [^Transcription arg]
  {:post [(global/strict! :gcp.genai.types/Transcription % :to-edn)]}
  (when arg
    (cond-> {}
      (.isPresent (.endOffset arg)) (assoc :endOffset
                                      (when (.isPresent (.endOffset arg))
                                        (.get (.endOffset arg))))
      (.isPresent (.finished arg)) (assoc :finished
                                     (when (.isPresent (.finished arg))
                                       (.get (.finished arg))))
      (.isPresent (.languageCode arg)) (assoc :languageCode
                                         (when (.isPresent (.languageCode arg))
                                           (.get (.languageCode arg))))
      (.isPresent (.speakerLabel arg)) (assoc :speakerLabel
                                         (when (.isPresent (.speakerLabel arg))
                                           (.get (.speakerLabel arg))))
      (.isPresent (.startOffset arg)) (assoc :startOffset
                                        (when (.isPresent (.startOffset arg))
                                          (.get (.startOffset arg))))
      (.isPresent (.text arg))
        (assoc :text (when (.isPresent (.text arg)) (.get (.text arg))))
      (.isPresent (.words arg)) (assoc :words
                                  (when (.isPresent (.words arg))
                                    (mapv WordInfo/to-edn
                                      (.get (.words arg))))))))

(def schema
  [:map
   {:closed true,
    :doc "Audio transcription in Server Content.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/Transcription}
   [:endOffset
    {:optional true,
     :getter-doc
       "End offset in time of the transcription relative to the start of the audio.",
     :setter-doc
       "Setter for endOffset.\n\n<p>endOffset: End offset in time of the transcription relative to the start of the audio."}
    :Duration]
   [:finished
    {:optional true,
     :getter-doc "Optional. The bool indicates the end of the transcription.",
     :setter-doc
       "Setter for finished.\n\n<p>finished: Optional. The bool indicates the end of the transcription."}
    :boolean]
   [:languageCode
    {:optional true,
     :getter-doc "The BCP-47 language code of the transcription.",
     :setter-doc
       "Setter for languageCode.\n\n<p>languageCode: The BCP-47 language code of the transcription."}
    [:string {:min 1, :gen/max 1}]]
   [:speakerLabel
    {:optional true,
     :getter-doc
       "A label identifying the speaker of this audio segment (e.g. \"spk_1\", \"spk_2\").",
     :setter-doc
       "Setter for speakerLabel.\n\n<p>speakerLabel: A label identifying the speaker of this audio segment (e.g. \"spk_1\",\n\"spk_2\")."}
    [:string {:min 1, :gen/max 1}]]
   [:startOffset
    {:optional true,
     :getter-doc
       "Start offset in time of the transcription relative to the start of the audio.",
     :setter-doc
       "Setter for startOffset.\n\n<p>startOffset: Start offset in time of the transcription relative to the start of the audio."}
    :Duration]
   [:text
    {:optional true,
     :getter-doc "Optional. Transcription text.",
     :setter-doc "Setter for text.\n\n<p>text: Optional. Transcription text."}
    [:string {:min 1, :gen/max 1}]]
   [:words
    {:optional true,
     :getter-doc "Detailed word-level transcriptions and timing details.",
     :setter-doc
       "Setter for words.\n\n<p>words: Detailed word-level transcriptions and timing details."}
    [:sequential {:min 1, :gen/max 2} :gcp.genai.types/WordInfo]]])

(global/include-registry! "gcp.genai.types.Transcription"
                          {:gcp.genai.types/Transcription schema})