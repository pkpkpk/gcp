;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.MultiSpeakerVoiceConfig
  {:doc "Configuration for a multi-speaker text-to-speech request."
   :file-git-sha "f0889d2f2c4d75891d126166ba8a2faba7896a70"
   :fqcn "com.google.genai.types.MultiSpeakerVoiceConfig"
   :gcp.dev/certification
     {:base-seed 1798637226165
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798637226165 :standard 1798637226166 :stress 1798637226167}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:06.196181999Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let mapv seq when])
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
  (when arg
    (let [res (cond-> {}
                (.isPresent (.speakerVoiceConfigs arg))
                  (assoc :speakerVoiceConfigs
                    (when (.isPresent (.speakerVoiceConfigs arg))
                      (mapv SpeakerVoiceConfig/to-edn
                        (.get (.speakerVoiceConfigs arg))))))]
      (global/strict! :gcp.genai.types/MultiSpeakerVoiceConfig res :to-edn)
      res)))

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