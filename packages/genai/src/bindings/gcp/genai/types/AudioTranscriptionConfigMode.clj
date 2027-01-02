;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.AudioTranscriptionConfigMode
  {:doc "Transcription mode."
   :file-git-sha "3344fa132e307d14b2078a8931096974db2c638c"
   :fqcn "com.google.genai.types.AudioTranscriptionConfigMode"
   :gcp.dev/certification
     {:base-seed 1798842844482
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798842844482 :standard 1798842844483 :stress 1798842844484}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:34:04.485805670Z"}}
  (:refer-clojure :only [declare defn let when])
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
  (when arg
    (let [res (.toString arg)]
      (global/strict! :gcp.genai.types/AudioTranscriptionConfigMode res :to-edn)
      res)))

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