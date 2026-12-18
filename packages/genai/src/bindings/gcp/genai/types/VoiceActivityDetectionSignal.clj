;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.VoiceActivityDetectionSignal
  {:doc ""
   :file-git-sha "e8471bfa0ce73328e0c3beb748d7335657814547"
   :fqcn "com.google.genai.types.VoiceActivityDetectionSignal"
   :gcp.dev/certification
     {:base-seed 1797534577328
      :manifest "3130ea42-e561-5b18-8ade-50e38a13a39e"
      :passed-stages
        {:smoke 1797534577328 :standard 1797534577329 :stress 1797534577330}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-17T19:09:38.394279138Z"}}
  (:require [gcp.genai.types.VadSignalType :as VadSignalType]
            [gcp.global :as global])
  (:import [com.google.genai.types VoiceActivityDetectionSignal
            VoiceActivityDetectionSignal$Builder]))

(declare from-edn to-edn)

(defn ^VoiceActivityDetectionSignal from-edn
  [arg]
  (global/strict! :gcp.genai.types/VoiceActivityDetectionSignal arg :from-edn)
  (let [builder (VoiceActivityDetectionSignal/builder)]
    (when (some? (get arg :vadSignalType))
      (.vadSignalType builder
                      (VadSignalType/from-edn (get arg :vadSignalType))))
    (.build builder)))

(defn to-edn
  [^VoiceActivityDetectionSignal arg]
  {:post
     [(global/strict! :gcp.genai.types/VoiceActivityDetectionSignal % :to-edn)]}
  (when arg
    (cond-> {}
      (.isPresent (.vadSignalType arg))
        (assoc :vadSignalType
          (when (.isPresent (.vadSignalType arg))
            (VadSignalType/to-edn (.get (.vadSignalType arg))))))))

(def schema
  [:map
   {:closed true,
    :doc "",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/VoiceActivityDetectionSignal}
   [:vadSignalType
    {:optional true,
     :getter-doc "The type of the VAD signal.",
     :setter-doc
       "Setter for vadSignalType.\n\n<p>vadSignalType: The type of the VAD signal."}
    :gcp.genai.types/VadSignalType]])

(global/include-registry! "gcp.genai.types.VoiceActivityDetectionSignal"
                          {:gcp.genai.types/VoiceActivityDetectionSignal
                             schema})