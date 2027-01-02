;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.SpeechMetadata
  {:doc "Extra metadata associated with the part for speech synthesis."
   :file-git-sha "c229a62034f1f195fa662fde617da1a1761b5950"
   :fqcn "com.google.genai.types.SpeechMetadata"
   :gcp.dev/certification
     {:base-seed 1798842839947
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798842839947 :standard 1798842839948 :stress 1798842839949}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:33:59.951579156Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let some? when])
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
  (when arg
    (let [res (cond-> {}
                (.isPresent (.speaker arg)) (assoc :speaker
                                              (when (.isPresent (.speaker arg))
                                                (.get (.speaker arg))))
                (.isPresent (.style arg)) (assoc :style
                                            (when (.isPresent (.style arg))
                                              (.get (.style arg)))))]
      (global/strict! :gcp.genai.types/SpeechMetadata res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc "Extra metadata associated with the part for speech synthesis.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/SpeechMetadata}
   [:speaker
    {:optional true,
     :doc
       "Setter for speaker.\n\nspeaker: The speaker for this part, which must match a `speaker` name in\n`MultiSpeakerVoiceConfig.speaker_voice_configs`."}
    [:string {:min 1, :gen/max 1}]]
   [:style
    {:optional true,
     :doc
       "Setter for style.\n\nstyle: The style instruction for how the voice should be synthesized (e.g. \"excited,\nfast-paced\")."}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.genai.types.SpeechMetadata"
                          {:gcp.genai.types/SpeechMetadata schema})