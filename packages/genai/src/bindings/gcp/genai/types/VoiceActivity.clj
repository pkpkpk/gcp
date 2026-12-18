;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.VoiceActivity
  {:doc "Voice activity signal."
   :file-git-sha "3d5a51bee396c927bbea43c1dbe3f1ef60ca4c19"
   :fqcn "com.google.genai.types.VoiceActivity"
   :gcp.dev/certification
     {:base-seed 1797534665972
      :manifest "3130ea42-e561-5b18-8ade-50e38a13a39e"
      :passed-stages
        {:smoke 1797534665972 :standard 1797534665973 :stress 1797534665974}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-17T19:11:06.967664846Z"}}
  (:require [gcp.genai.types.VoiceActivityType :as VoiceActivityType]
            [gcp.global :as global])
  (:import [com.google.genai.types VoiceActivity VoiceActivity$Builder]))

(declare from-edn to-edn)

(defn ^VoiceActivity from-edn
  [arg]
  (global/strict! :gcp.genai.types/VoiceActivity arg :from-edn)
  (let [builder (VoiceActivity/builder)]
    (when (some? (get arg :audioOffset))
      (.audioOffset builder (get arg :audioOffset)))
    (when (some? (get arg :voiceActivityType))
      (.voiceActivityType builder
                          (VoiceActivityType/from-edn
                            (get arg :voiceActivityType))))
    (.build builder)))

(defn to-edn
  [^VoiceActivity arg]
  {:post [(global/strict! :gcp.genai.types/VoiceActivity % :to-edn)]}
  (when arg
    (cond-> {}
      (.isPresent (.audioOffset arg)) (assoc :audioOffset
                                        (when (.isPresent (.audioOffset arg))
                                          (.get (.audioOffset arg))))
      (.isPresent (.voiceActivityType arg))
        (assoc :voiceActivityType
          (when (.isPresent (.voiceActivityType arg))
            (VoiceActivityType/to-edn (.get (.voiceActivityType arg))))))))

(def schema
  [:map
   {:closed true,
    :doc "Voice activity signal.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/VoiceActivity}
   [:audioOffset
    {:optional true,
     :getter-doc
       "The time voice activity detected in audio time, relative to the start of the audio stream.",
     :setter-doc
       "Setter for audioOffset.\n\n<p>audioOffset: The time voice activity detected in audio time, relative to the start of the\naudio stream."}
    :Duration]
   [:voiceActivityType
    {:optional true,
     :getter-doc "The type of the voice activity signal.",
     :setter-doc
       "Setter for voiceActivityType.\n\n<p>voiceActivityType: The type of the voice activity signal."}
    :gcp.genai.types/VoiceActivityType]])

(global/include-registry! "gcp.genai.types.VoiceActivity"
                          {:gcp.genai.types/VoiceActivity schema})