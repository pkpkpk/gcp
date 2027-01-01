;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.SpeechConfig
  {:doc "Config for speech generation and transcription."
   :file-git-sha "cd173282e8cd4f18253bfafdad56a2c73e324602"
   :fqcn "com.google.genai.types.SpeechConfig"
   :gcp.dev/certification
     {:base-seed 1798637226252
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798637226252 :standard 1798637226253 :stress 1798637226254}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:06.307272474Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let some? when])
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
  (when arg
    (let [res (cond-> {}
                (.isPresent (.languageCode arg))
                  (assoc :languageCode
                    (when (.isPresent (.languageCode arg))
                      (.get (.languageCode arg))))
                (.isPresent (.multiSpeakerVoiceConfig arg))
                  (assoc :multiSpeakerVoiceConfig
                    (when (.isPresent (.multiSpeakerVoiceConfig arg))
                      (MultiSpeakerVoiceConfig/to-edn
                        (.get (.multiSpeakerVoiceConfig arg)))))
                (.isPresent (.textNormalization arg))
                  (assoc :textNormalization
                    (when (.isPresent (.textNormalization arg))
                      (TextNormalization/to-edn (.get (.textNormalization
                                                        arg)))))
                (.isPresent (.voiceConfig arg))
                  (assoc :voiceConfig
                    (when (.isPresent (.voiceConfig arg))
                      (VoiceConfig/to-edn (.get (.voiceConfig arg))))))]
      (global/strict! :gcp.genai.types/SpeechConfig res :to-edn)
      res)))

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