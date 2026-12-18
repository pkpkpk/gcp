;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.MultiSpeakerVoiceConfig
  {:doc "Configuration for a multi-speaker text-to-speech request."
   :file-git-sha "f0889d2f2c4d75891d126166ba8a2faba7896a70"
   :fqcn "com.google.genai.types.MultiSpeakerVoiceConfig"
   :gcp.dev/certification
     {:base-seed 1797534447311
      :manifest "3130ea42-e561-5b18-8ade-50e38a13a39e"
      :passed-stages
        {:smoke 1797534447311 :standard 1797534447312 :stress 1797534447313}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-17T19:07:28.274954317Z"}}
  (:require [gcp.genai.types.SpeakerVoiceConfig :as SpeakerVoiceConfig]
            [gcp.global :as global])
  (:import [com.google.genai.types MultiSpeakerVoiceConfig
            MultiSpeakerVoiceConfig$Builder]))

(declare from-edn to-edn)

(defn ^MultiSpeakerVoiceConfig from-edn
  [arg]
  (global/strict! :gcp.genai.types/MultiSpeakerVoiceConfig arg :from-edn)
  (let [builder (MultiSpeakerVoiceConfig/builder)]
    (when (seq (get arg :speakerVoiceConfigs))
      (.speakerVoiceConfigs builder
                            (mapv SpeakerVoiceConfig/from-edn
                              (get arg :speakerVoiceConfigs))))
    (.build builder)))

(defn to-edn
  [^MultiSpeakerVoiceConfig arg]
  {:post [(global/strict! :gcp.genai.types/MultiSpeakerVoiceConfig % :to-edn)]}
  (when arg
    (cond-> {}
      (.isPresent (.speakerVoiceConfigs arg))
        (assoc :speakerVoiceConfigs
          (when (.isPresent (.speakerVoiceConfigs arg))
            (mapv SpeakerVoiceConfig/to-edn
              (.get (.speakerVoiceConfigs arg))))))))

(def schema
  [:map
   {:closed true,
    :doc "Configuration for a multi-speaker text-to-speech request.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/MultiSpeakerVoiceConfig}
   [:speakerVoiceConfigs
    {:optional true,
     :getter-doc
       "Required. A list of configurations for the voices of the speakers. Between two and ten speaker\nvoice configurations must be provided.",
     :setter-doc
       "Setter for speakerVoiceConfigs.\n\n<p>speakerVoiceConfigs: Required. A list of configurations for the voices of the speakers.\nBetween two and ten speaker voice configurations must be provided."}
    [:sequential {:min 1, :gen/max 2} :gcp.genai.types/SpeakerVoiceConfig]]])

(global/include-registry! "gcp.genai.types.MultiSpeakerVoiceConfig"
                          {:gcp.genai.types/MultiSpeakerVoiceConfig schema})