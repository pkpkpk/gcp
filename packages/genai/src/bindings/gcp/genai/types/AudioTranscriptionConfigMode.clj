;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.AudioTranscriptionConfigMode
  {:doc "Transcription mode."
   :file-git-sha "3344fa132e307d14b2078a8931096974db2c638c"
   :fqcn "com.google.genai.types.AudioTranscriptionConfigMode"
   :gcp.dev/certification
     {:base-seed 1798405645549
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798405645549 :standard 1798405645550 :stress 1798405645551}
      :protocol-hash
        "d7f465afe14d283333d0b500bc76bec60270d776c51cc012968b75af9ed60136"
      :timestamp "2026-12-27T21:07:27.733354281Z"}}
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