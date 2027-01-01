;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.VoiceActivity
  {:doc "Voice activity signal."
   :file-git-sha "3d5a51bee396c927bbea43c1dbe3f1ef60ca4c19"
   :fqcn "com.google.genai.types.VoiceActivity"
   :gcp.dev/certification
     {:base-seed 1798637241261
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798637241261 :standard 1798637241262 :stress 1798637241263}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:21.276782782Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let some? when])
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
  (when arg
    (let [res (cond-> {}
                (.isPresent (.audioOffset arg)) (assoc :audioOffset
                                                  (when (.isPresent
                                                          (.audioOffset arg))
                                                    (.get (.audioOffset arg))))
                (.isPresent (.voiceActivityType arg))
                  (assoc :voiceActivityType
                    (when (.isPresent (.voiceActivityType arg))
                      (VoiceActivityType/to-edn (.get (.voiceActivityType
                                                        arg))))))]
      (global/strict! :gcp.genai.types/VoiceActivity res :to-edn)
      res)))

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