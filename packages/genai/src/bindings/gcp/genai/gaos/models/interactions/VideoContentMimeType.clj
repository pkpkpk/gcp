;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.gaos.models.interactions.VideoContentMimeType
  {:doc "VideoContentMimeType\n\n<p>The mime type of the video."
   :file-git-sha "513953fe71832d80b4738afd59cf541e56fd10d2"
   :fqcn "com.google.genai.gaos.models.interactions.VideoContentMimeType"
   :gcp.dev/certification
     {:base-seed 1797598490965
      :manifest "3130ea42-e561-5b18-8ade-50e38a13a39e"
      :passed-stages
        {:smoke 1797598490965 :standard 1797598490966 :stress 1797598490967}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-18T12:54:51.842790799Z"}}
  (:require [gcp.global :as global])
  (:import [com.google.genai.gaos.models.interactions VideoContentMimeType
            VideoContentMimeType$VideoContentMimeTypeEnum]))

(declare from-edn
         to-edn
         VideoContentMimeTypeEnum-from-edn
         VideoContentMimeTypeEnum-to-edn)

(def VideoContentMimeTypeEnum-schema
  [:enum
   {:closed true,
    :doc nil,
    :gcp/category :nested/enum,
    :gcp/key
      :gcp.genai.gaos.models.interactions/VideoContentMimeType.VideoContentMimeTypeEnum}
   "VIDEO_MP4" "VIDEO_MPEG" "VIDEO_MPG" "VIDEO_MOV" "VIDEO_AVI" "VIDEO_X_FLV"
   "VIDEO_WEBM" "VIDEO_WMV" "VIDEO3GPP"])

(defn ^VideoContentMimeType from-edn
  [arg]
  (global/strict! :gcp.genai.gaos.models.interactions/VideoContentMimeType
                  arg
                  :from-edn)
  (VideoContentMimeType/of arg))

(defn to-edn
  [^VideoContentMimeType arg]
  {:post [(global/strict!
            :gcp.genai.gaos.models.interactions/VideoContentMimeType
            %
            :to-edn)]}
  (when arg (.value arg)))

(def schema
  [:enum
   {:closed true,
    :doc "VideoContentMimeType\n\n<p>The mime type of the video.",
    :gcp/category :string-enum,
    :gcp/key :gcp.genai.gaos.models.interactions/VideoContentMimeType}
   "video/mp4" "video/mpeg" "video/mpg" "video/mov" "video/avi" "video/x-flv"
   "video/webm" "video/wmv" "video/3gpp"])

(global/include-registry!
  "gcp.genai.gaos.models.interactions.VideoContentMimeType"
  {:gcp.genai.gaos.models.interactions/VideoContentMimeType schema,
   :gcp.genai.gaos.models.interactions/VideoContentMimeType.VideoContentMimeTypeEnum
     VideoContentMimeTypeEnum-schema})