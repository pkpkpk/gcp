;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.VoiceActivityDetectionSignal
  {:doc ""
   :file-git-sha "e8471bfa0ce73328e0c3beb748d7335657814547"
   :fqcn "com.google.genai.types.VoiceActivityDetectionSignal"
   :gcp.dev/certification
     {:base-seed 1798406056430
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798406056430 :standard 1798406056431 :stress 1798406056432}
      :protocol-hash
        "d7f465afe14d283333d0b500bc76bec60270d776c51cc012968b75af9ed60136"
      :timestamp "2026-12-27T21:14:18.677316869Z"}}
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