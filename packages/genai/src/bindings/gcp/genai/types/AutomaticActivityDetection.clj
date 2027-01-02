;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.AutomaticActivityDetection
  {:doc "Configures automatic detection of activity."
   :file-git-sha "0e0b6c7ebdbe31977557478efefca738a3917e44"
   :fqcn "com.google.genai.types.AutomaticActivityDetection"
   :gcp.dev/certification
     {:base-seed 1798842860610
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798842860610 :standard 1798842860611 :stress 1798842860612}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:34:20.615929553Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get int let some? when])
  (:require [gcp.genai.types.EndSensitivity :as EndSensitivity]
            [gcp.genai.types.StartSensitivity :as StartSensitivity]
            [gcp.global :as global])
  (:import [com.google.genai.types AutomaticActivityDetection
            AutomaticActivityDetection$Builder]))

(declare from-edn to-edn)

(defn ^AutomaticActivityDetection from-edn
  [arg]
  (global/strict! :gcp.genai.types/AutomaticActivityDetection arg :from-edn)
  (let [builder (AutomaticActivityDetection/builder)]
    (when (some? (get arg :disabled)) (.disabled builder (get arg :disabled)))
    (when (some? (get arg :endOfSpeechSensitivity))
      (.endOfSpeechSensitivity builder
                               (EndSensitivity/from-edn
                                 (get arg :endOfSpeechSensitivity))))
    (when (some? (get arg :prefixPaddingMs))
      (.prefixPaddingMs builder (int (get arg :prefixPaddingMs))))
    (when (some? (get arg :silenceDurationMs))
      (.silenceDurationMs builder (int (get arg :silenceDurationMs))))
    (when (some? (get arg :startOfSpeechSensitivity))
      (.startOfSpeechSensitivity builder
                                 (StartSensitivity/from-edn
                                   (get arg :startOfSpeechSensitivity))))
    (.build builder)))

(defn to-edn
  [^AutomaticActivityDetection arg]
  (when arg
    (let [res (cond-> {}
                (.isPresent (.disabled arg))
                  (assoc :disabled
                    (when (.isPresent (.disabled arg)) (.get (.disabled arg))))
                (.isPresent (.endOfSpeechSensitivity arg))
                  (assoc :endOfSpeechSensitivity
                    (when (.isPresent (.endOfSpeechSensitivity arg))
                      (EndSensitivity/to-edn (.get (.endOfSpeechSensitivity
                                                     arg)))))
                (.isPresent (.prefixPaddingMs arg))
                  (assoc :prefixPaddingMs
                    (when (.isPresent (.prefixPaddingMs arg))
                      (.get (.prefixPaddingMs arg))))
                (.isPresent (.silenceDurationMs arg))
                  (assoc :silenceDurationMs
                    (when (.isPresent (.silenceDurationMs arg))
                      (.get (.silenceDurationMs arg))))
                (.isPresent (.startOfSpeechSensitivity arg))
                  (assoc :startOfSpeechSensitivity
                    (when (.isPresent (.startOfSpeechSensitivity arg))
                      (StartSensitivity/to-edn (.get (.startOfSpeechSensitivity
                                                       arg))))))]
      (global/strict! :gcp.genai.types/AutomaticActivityDetection res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc "Configures automatic detection of activity.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/AutomaticActivityDetection}
   [:disabled
    {:optional true,
     :doc
       "Setter for disabled.\n\ndisabled: If enabled, detected voice and text input count as activity. If disabled, the\nclient must send activity signals."}
    :boolean]
   [:endOfSpeechSensitivity
    {:optional true,
     :doc
       "Setter for endOfSpeechSensitivity.\n\nendOfSpeechSensitivity: Determines how likely detected speech is ended."}
    :gcp.genai.types/EndSensitivity]
   [:prefixPaddingMs
    {:optional true,
     :doc
       "Setter for prefixPaddingMs.\n\nprefixPaddingMs: The duration of audio in milliseconds to include before speech is\ndetected. This look-back ensures the model captures the full onset of speech, including the\nfirst syllable, which may start before voice activity detection triggers. A smaller value may\ncause the beginning of words to be clipped."}
    :i32]
   [:silenceDurationMs
    {:optional true,
     :doc
       "Setter for silenceDurationMs.\n\nsilenceDurationMs: The required duration of detected non-speech (e.g. silence) before\nend-of-speech is committed. The larger this value, the longer speech gaps can be without\ninterrupting the user's activity but this will increase the model's latency."}
    :i32]
   [:startOfSpeechSensitivity
    {:optional true,
     :doc
       "Setter for startOfSpeechSensitivity.\n\nstartOfSpeechSensitivity: Determines how likely speech is to be detected."}
    :gcp.genai.types/StartSensitivity]])

(global/include-registry! "gcp.genai.types.AutomaticActivityDetection"
                          {:gcp.genai.types/AutomaticActivityDetection schema})