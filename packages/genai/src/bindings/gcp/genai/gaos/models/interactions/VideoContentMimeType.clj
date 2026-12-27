;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.gaos.models.interactions.VideoContentMimeType
  {:doc "VideoContentMimeType\n\n<p>The mime type of the video."
   :file-git-sha "513953fe71832d80b4738afd59cf541e56fd10d2"
   :fqcn "com.google.genai.gaos.models.interactions.VideoContentMimeType"
   :gcp.dev/certification
     {:base-seed 1798405925614
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798405925614 :standard 1798405925615 :stress 1798405925616}
      :protocol-hash
        "d7f465afe14d283333d0b500bc76bec60270d776c51cc012968b75af9ed60136"
      :timestamp "2026-12-27T21:12:07.894786328Z"}}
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