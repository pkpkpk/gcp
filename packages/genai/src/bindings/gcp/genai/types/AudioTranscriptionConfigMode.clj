;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.AudioTranscriptionConfigMode
  {:doc "Transcription mode."
   :file-git-sha "3344fa132e307d14b2078a8931096974db2c638c"
   :fqcn "com.google.genai.types.AudioTranscriptionConfigMode"
   :gcp.dev/certification
     {:base-seed 1797599816902
      :manifest "3130ea42-e561-5b18-8ade-50e38a13a39e"
      :passed-stages
        {:smoke 1797599816902 :standard 1797599816903 :stress 1797599816904}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-18T13:16:57.794859003Z"}}
  (:require [gcp.global :as global])
  (:import [com.google.genai.types AudioTranscriptionConfigMode
            AudioTranscriptionConfigMode$Known]))

(declare from-edn to-edn Known-from-edn Known-to-edn)

(def Known-schema
  [:enum
   {:closed true,
    :doc "Enum representing the known values for AudioTranscriptionConfigMode.",
    :gcp/category :nested/enum,
    :gcp/key :gcp.genai.types/AudioTranscriptionConfigMode.Known}
   "MODE_UNSPECIFIED" "VERBATIM" "SMART"
   "AUDIO_TRANSCRIPTION_CONFIG_MODE_UNSPECIFIED"])

(defn ^AudioTranscriptionConfigMode from-edn
  [arg]
  (global/strict! :gcp.genai.types/AudioTranscriptionConfigMode arg :from-edn)
  (AudioTranscriptionConfigMode. arg))

(defn to-edn
  [^AudioTranscriptionConfigMode arg]
  {:post
     [(global/strict! :gcp.genai.types/AudioTranscriptionConfigMode % :to-edn)]}
  (when arg (.toString arg)))

(def schema
  [:enum
   {:closed true,
    :doc "Transcription mode.",
    :gcp/category :string-enum,
    :gcp/key :gcp.genai.types/AudioTranscriptionConfigMode} "MODE_UNSPECIFIED"
   "VERBATIM" "SMART" "AUDIO_TRANSCRIPTION_CONFIG_MODE_UNSPECIFIED"])

(global/include-registry! "gcp.genai.types.AudioTranscriptionConfigMode"
                          {:gcp.genai.types/AudioTranscriptionConfigMode schema,
                           :gcp.genai.types/AudioTranscriptionConfigMode.Known
                             Known-schema})