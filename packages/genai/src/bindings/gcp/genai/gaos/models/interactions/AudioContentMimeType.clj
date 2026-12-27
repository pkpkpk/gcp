;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.gaos.models.interactions.AudioContentMimeType
  {:doc "AudioContentMimeType\n\n<p>The mime type of the audio."
   :file-git-sha "9dfa8076c8476dc0da54c0b330de4e2e64161d83"
   :fqcn "com.google.genai.gaos.models.interactions.AudioContentMimeType"
   :gcp.dev/certification
     {:base-seed 1798406179750
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798406179750 :standard 1798406179751 :stress 1798406179752}
      :protocol-hash
        "d7f465afe14d283333d0b500bc76bec60270d776c51cc012968b75af9ed60136"
      :timestamp "2026-12-27T21:16:22.200823917Z"}}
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