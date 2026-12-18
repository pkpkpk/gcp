;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.SpeechConfig
  {:doc "Config for speech generation and transcription."
   :file-git-sha "cd173282e8cd4f18253bfafdad56a2c73e324602"
   :fqcn "com.google.genai.types.SpeechConfig"
   :gcp.dev/certification
     {:base-seed 1797599897715
      :manifest "3130ea42-e561-5b18-8ade-50e38a13a39e"
      :passed-stages
        {:smoke 1797599897715 :standard 1797599897716 :stress 1797599897717}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-18T13:18:19.692990479Z"}}
  (:require [gcp.genai.types.MultiSpeakerVoiceConfig :as
             MultiSpeakerVoiceConfig]
            [gcp.genai.types.TextNormalization :as TextNormalization]
            [gcp.genai.types.VoiceConfig :as VoiceConfig]
            [gcp.global :as global])
  (:import [com.google.genai.types SpeechConfig SpeechConfig$Builder]))

(declare from-edn to-edn)

(defn ^SpeechConfig from-edn
  [arg]
  (global/strict! :gcp.genai.types/SpeechConfig arg :from-edn)
  (let [builder (SpeechConfig/builder)]
    (when (some? (get arg :languageCode))
      (.languageCode builder (get arg :languageCode)))
    (when (some? (get arg :multiSpeakerVoiceConfig))
      (.multiSpeakerVoiceConfig builder
                                (MultiSpeakerVoiceConfig/from-edn
                                  (get arg :multiSpeakerVoiceConfig))))
    (when (some? (get arg :textNormalization))
      (.textNormalization builder
                          (TextNormalization/from-edn
                            (get arg :textNormalization))))
    (when (some? (get arg :voiceConfig))
      (.voiceConfig builder (VoiceConfig/from-edn (get arg :voiceConfig))))
    (.build builder)))

(defn to-edn
  [^SpeechConfig arg]
  {:post [(global/strict! :gcp.genai.types/SpeechConfig % :to-edn)]}
  (when arg
    (cond-> {}
      (.isPresent (.languageCode arg)) (assoc :languageCode
                                         (when (.isPresent (.languageCode arg))
                                           (.get (.languageCode arg))))
      (.isPresent (.multiSpeakerVoiceConfig arg))
        (assoc :multiSpeakerVoiceConfig
          (when (.isPresent (.multiSpeakerVoiceConfig arg))
            (MultiSpeakerVoiceConfig/to-edn (.get (.multiSpeakerVoiceConfig
                                                    arg)))))
      (.isPresent (.textNormalization arg))
        (assoc :textNormalization
          (when (.isPresent (.textNormalization arg))
            (TextNormalization/to-edn (.get (.textNormalization arg)))))
      (.isPresent (.voiceConfig arg)) (assoc :voiceConfig
                                        (when (.isPresent (.voiceConfig arg))
                                          (VoiceConfig/to-edn
                                            (.get (.voiceConfig arg))))))))

(def schema
  [:map
   {:closed true,
    :doc "Config for speech generation and transcription.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/SpeechConfig}
   [:languageCode
    {:optional true,
     :getter-doc
       "Optional. The language code (ISO 639-1) for the speech synthesis.",
     :setter-doc
       "Setter for languageCode.\n\n<p>languageCode: Optional. The language code (ISO 639-1) for the speech synthesis."}
    [:string {:min 1, :gen/max 1}]]
   [:multiSpeakerVoiceConfig
    {:optional true,
     :getter-doc
       "The configuration for a multi-speaker text-to-speech request. This field is mutually exclusive\nwith `voice_config`.",
     :setter-doc
       "Setter for multiSpeakerVoiceConfig.\n\n<p>multiSpeakerVoiceConfig: The configuration for a multi-speaker text-to-speech request.\nThis field is mutually exclusive with `voice_config`."}
    :gcp.genai.types/MultiSpeakerVoiceConfig]
   [:textNormalization
    {:optional true,
     :getter-doc
       "Optional. Controls text normalization before speech synthesis. This field is not supported in\nVertex AI.",
     :setter-doc
       "Setter for textNormalization.\n\n<p>textNormalization: Optional. Controls text normalization before speech synthesis. This\nfield is not supported in Vertex AI."}
    :gcp.genai.types/TextNormalization]
   [:voiceConfig
    {:optional true,
     :getter-doc "The configuration in case of single-voice output.",
     :setter-doc
       "Setter for voiceConfig.\n\n<p>voiceConfig: The configuration in case of single-voice output."}
    :gcp.genai.types/VoiceConfig]])

(global/include-registry! "gcp.genai.types.SpeechConfig"
                          {:gcp.genai.types/SpeechConfig schema})