;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.gaos.models.interactions.AudioContentMimeType
  {:doc "AudioContentMimeType\n\n<p>The mime type of the audio."
   :file-git-sha "9dfa8076c8476dc0da54c0b330de4e2e64161d83"
   :fqcn "com.google.genai.gaos.models.interactions.AudioContentMimeType"
   :gcp.dev/certification
     {:base-seed 1797598531510
      :manifest "3130ea42-e561-5b18-8ade-50e38a13a39e"
      :passed-stages
        {:smoke 1797598531510 :standard 1797598531511 :stress 1797598531512}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-18T12:55:32.366275458Z"}}
  (:require [gcp.global :as global])
  (:import [com.google.genai.gaos.models.interactions AudioContentMimeType
            AudioContentMimeType$AudioContentMimeTypeEnum]))

(declare from-edn
         to-edn
         AudioContentMimeTypeEnum-from-edn
         AudioContentMimeTypeEnum-to-edn)

(def AudioContentMimeTypeEnum-schema
  [:enum
   {:closed true,
    :doc nil,
    :gcp/category :nested/enum,
    :gcp/key
      :gcp.genai.gaos.models.interactions/AudioContentMimeType.AudioContentMimeTypeEnum}
   "AUDIO_WAV" "AUDIO_MP3" "AUDIO_AIFF" "AUDIO_AAC" "AUDIO_OGG" "AUDIO_FLAC"
   "AUDIO_MPEG" "AUDIO_M4A" "AUDIO_L16" "AUDIO_OPUS" "AUDIO_ALAW" "AUDIO_MULAW"
   "AUDIO_WEBM"])

(defn ^AudioContentMimeType from-edn
  [arg]
  (global/strict! :gcp.genai.gaos.models.interactions/AudioContentMimeType
                  arg
                  :from-edn)
  (AudioContentMimeType/of arg))

(defn to-edn
  [^AudioContentMimeType arg]
  {:post [(global/strict!
            :gcp.genai.gaos.models.interactions/AudioContentMimeType
            %
            :to-edn)]}
  (when arg (.value arg)))

(def schema
  [:enum
   {:closed true,
    :doc "AudioContentMimeType\n\n<p>The mime type of the audio.",
    :gcp/category :string-enum,
    :gcp/key :gcp.genai.gaos.models.interactions/AudioContentMimeType}
   "audio/wav" "audio/mp3" "audio/aiff" "audio/aac" "audio/ogg" "audio/flac"
   "audio/mpeg" "audio/m4a" "audio/l16" "audio/opus" "audio/alaw" "audio/mulaw"
   "audio/webm"])

(global/include-registry!
  "gcp.genai.gaos.models.interactions.AudioContentMimeType"
  {:gcp.genai.gaos.models.interactions/AudioContentMimeType schema,
   :gcp.genai.gaos.models.interactions/AudioContentMimeType.AudioContentMimeTypeEnum
     AudioContentMimeTypeEnum-schema})