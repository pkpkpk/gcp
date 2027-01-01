;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.SpeakerVoiceConfig
  {:doc "Configuration for a single speaker in a multi-speaker setup."
   :file-git-sha "850d527dd945a040c2aa9a50f82060c53fde4d64"
   :fqcn "com.google.genai.types.SpeakerVoiceConfig"
   :gcp.dev/certification
     {:base-seed 1798637226110
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798637226110 :standard 1798637226111 :stress 1798637226112}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:06.139982434Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let some? when])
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
  (when arg
    (let [res (cond-> {}
                (.isPresent (.speaker arg)) (assoc :speaker
                                              (when (.isPresent (.speaker arg))
                                                (.get (.speaker arg))))
                (.isPresent (.voiceConfig arg))
                  (assoc :voiceConfig
                    (when (.isPresent (.voiceConfig arg))
                      (VoiceConfig/to-edn (.get (.voiceConfig arg))))))]
      (global/strict! :gcp.genai.types/SpeakerVoiceConfig res :to-edn)
      res)))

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