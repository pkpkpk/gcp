;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.SpeechMetadata
  {:doc "Extra metadata associated with the part for speech synthesis."
   :file-git-sha "c229a62034f1f195fa662fde617da1a1761b5950"
   :fqcn "com.google.genai.types.SpeechMetadata"
   :gcp.dev/certification
     {:base-seed 1797599543599
      :manifest "3130ea42-e561-5b18-8ade-50e38a13a39e"
      :passed-stages
        {:smoke 1797599543599 :standard 1797599543600 :stress 1797599543601}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-18T13:12:24.477992679Z"}}
  (:require [gcp.global :as global])
  (:import [com.google.genai.types SpeechMetadata SpeechMetadata$Builder]))

(declare from-edn to-edn)

(defn ^SpeechMetadata from-edn
  [arg]
  (global/strict! :gcp.genai.types/SpeechMetadata arg :from-edn)
  (let [builder (SpeechMetadata/builder)]
    (when (some? (get arg :speaker)) (.speaker builder (get arg :speaker)))
    (when (some? (get arg :style)) (.style builder (get arg :style)))
    (.build builder)))

(defn to-edn
  [^SpeechMetadata arg]
  {:post [(global/strict! :gcp.genai.types/SpeechMetadata % :to-edn)]}
  (when arg
    (cond-> {}
      (.isPresent (.speaker arg)) (assoc :speaker
                                    (when (.isPresent (.speaker arg))
                                      (.get (.speaker arg))))
      (.isPresent (.style arg))
        (assoc :style (when (.isPresent (.style arg)) (.get (.style arg)))))))

(def schema
  [:map
   {:closed true,
    :doc "Extra metadata associated with the part for speech synthesis.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/SpeechMetadata}
   [:speaker
    {:optional true,
     :getter-doc
       "The speaker for this part, which must match a `speaker` name in\n`MultiSpeakerVoiceConfig.speaker_voice_configs`.",
     :setter-doc
       "Setter for speaker.\n\n<p>speaker: The speaker for this part, which must match a `speaker` name in\n`MultiSpeakerVoiceConfig.speaker_voice_configs`."}
    [:string {:min 1, :gen/max 1}]]
   [:style
    {:optional true,
     :getter-doc
       "The style instruction for how the voice should be synthesized (e.g. \"excited, fast-paced\").",
     :setter-doc
       "Setter for style.\n\n<p>style: The style instruction for how the voice should be synthesized (e.g. \"excited,\nfast-paced\")."}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.genai.types.SpeechMetadata"
                          {:gcp.genai.types/SpeechMetadata schema})