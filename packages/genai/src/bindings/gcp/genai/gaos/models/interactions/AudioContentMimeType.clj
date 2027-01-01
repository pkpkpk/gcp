;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.gaos.models.interactions.AudioContentMimeType
  {:doc "AudioContentMimeType\n\n<p>The mime type of the audio."
   :file-git-sha "9dfa8076c8476dc0da54c0b330de4e2e64161d83"
   :fqcn "com.google.genai.gaos.models.interactions.AudioContentMimeType"
   :gcp.dev/certification
     {:base-seed 1798637238599
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798637238599 :standard 1798637238600 :stress 1798637238601}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:18.601055439Z"}}
  (:refer-clojure :only [declare defn let when])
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
  (when arg
    (let [res (.value arg)]
      (global/strict! :gcp.genai.gaos.models.interactions/AudioContentMimeType
                      res
                      :to-edn)
      res)))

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