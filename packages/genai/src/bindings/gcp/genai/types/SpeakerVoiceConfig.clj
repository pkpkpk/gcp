;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.SpeakerVoiceConfig
  {:doc "Configuration for a single speaker in a multi-speaker setup."
   :file-git-sha "850d527dd945a040c2aa9a50f82060c53fde4d64"
   :fqcn "com.google.genai.types.SpeakerVoiceConfig"
   :gcp.dev/certification
     {:base-seed 1797534445799
      :manifest "3130ea42-e561-5b18-8ade-50e38a13a39e"
      :passed-stages
        {:smoke 1797534445799 :standard 1797534445800 :stress 1797534445801}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-17T19:07:26.707443296Z"}}
  (:require [gcp.genai.types.VoiceConfig :as VoiceConfig]
            [gcp.global :as global])
  (:import [com.google.genai.types SpeakerVoiceConfig
            SpeakerVoiceConfig$Builder]))

(declare from-edn to-edn)

(defn ^SpeakerVoiceConfig from-edn
  [arg]
  (global/strict! :gcp.genai.types/SpeakerVoiceConfig arg :from-edn)
  (let [builder (SpeakerVoiceConfig/builder)]
    (when (some? (get arg :speaker)) (.speaker builder (get arg :speaker)))
    (when (some? (get arg :voiceConfig))
      (.voiceConfig builder (VoiceConfig/from-edn (get arg :voiceConfig))))
    (.build builder)))

(defn to-edn
  [^SpeakerVoiceConfig arg]
  {:post [(global/strict! :gcp.genai.types/SpeakerVoiceConfig % :to-edn)]}
  (when arg
    (cond-> {}
      (.isPresent (.speaker arg)) (assoc :speaker
                                    (when (.isPresent (.speaker arg))
                                      (.get (.speaker arg))))
      (.isPresent (.voiceConfig arg)) (assoc :voiceConfig
                                        (when (.isPresent (.voiceConfig arg))
                                          (VoiceConfig/to-edn
                                            (.get (.voiceConfig arg))))))))

(def schema
  [:map
   {:closed true,
    :doc "Configuration for a single speaker in a multi-speaker setup.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/SpeakerVoiceConfig}
   [:speaker
    {:optional true,
     :getter-doc
       "Required. The name of the speaker. This should be the same as the speaker name used in the\nprompt.",
     :setter-doc
       "Setter for speaker.\n\n<p>speaker: Required. The name of the speaker. This should be the same as the speaker name\nused in the prompt."}
    [:string {:min 1, :gen/max 1}]]
   [:voiceConfig
    {:optional true,
     :getter-doc "Required. The configuration for the voice of this speaker.",
     :setter-doc
       "Setter for voiceConfig.\n\n<p>voiceConfig: Required. The configuration for the voice of this speaker."}
    :gcp.genai.types/VoiceConfig]])

(global/include-registry! "gcp.genai.types.SpeakerVoiceConfig"
                          {:gcp.genai.types/SpeakerVoiceConfig schema})