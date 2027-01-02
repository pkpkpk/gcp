;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.gaos.models.interactions.VideoContentMimeType
  {:doc "VideoContentMimeType\n\nThe mime type of the video."
   :file-git-sha "513953fe71832d80b4738afd59cf541e56fd10d2"
   :fqcn "com.google.genai.gaos.models.interactions.VideoContentMimeType"
   :gcp.dev/certification
     {:base-seed 1798842850351
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798842850351 :standard 1798842850352 :stress 1798842850353}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:34:10.353405240Z"}}
  (:refer-clojure :only [declare defn let when])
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
  (when arg
    (let [res (.value arg)]
      (global/strict! :gcp.genai.gaos.models.interactions/VideoContentMimeType
                      res
                      :to-edn)
      res)))

(def schema
  [:enum
   {:closed true,
    :doc "VideoContentMimeType\n\nThe mime type of the video.",
    :gcp/category :string-enum,
    :gcp/key :gcp.genai.gaos.models.interactions/VideoContentMimeType}
   "video/mp4" "video/mpeg" "video/mpg" "video/mov" "video/avi" "video/x-flv"
   "video/webm" "video/wmv" "video/3gpp"])

(global/include-registry!
  "gcp.genai.gaos.models.interactions.VideoContentMimeType"
  {:gcp.genai.gaos.models.interactions/VideoContentMimeType schema,
   :gcp.genai.gaos.models.interactions/VideoContentMimeType.VideoContentMimeTypeEnum
     VideoContentMimeTypeEnum-schema})