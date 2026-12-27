;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.VideoMetadataContentLayer
  {:doc "VideoMetadataContentLayer"
   :file-git-sha "f0889d2f2c4d75891d126166ba8a2faba7896a70"
   :fqcn "com.google.genai.types.VideoMetadataContentLayer"
   :gcp.dev/certification
     {:base-seed 1798405423942
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798405423942 :standard 1798405423943 :stress 1798405423944}
      :protocol-hash
        "d7f465afe14d283333d0b500bc76bec60270d776c51cc012968b75af9ed60136"
      :timestamp "2026-12-27T21:03:46.155133790Z"}}
  (:require [gcp.global :as global])
  (:import [com.google.genai.types VideoMetadataContentLayer
            VideoMetadataContentLayer$Known]))

(declare from-edn to-edn Known-from-edn Known-to-edn)

(def Known-schema
  [:enum
   {:closed true,
    :doc "Enum representing the known values for VideoMetadataContentLayer.",
    :gcp/category :nested/enum,
    :gcp/key :gcp.genai.types/VideoMetadataContentLayer.Known}
   "CONTENT_LAYER_UNSPECIFIED" "FRAMES" "AUDIO" "TRANSCRIPT"
   "VIDEO_METADATA_CONTENT_LAYER_UNSPECIFIED"])

(defn ^VideoMetadataContentLayer from-edn
  [arg]
  (global/strict! :gcp.genai.types/VideoMetadataContentLayer arg :from-edn)
  (VideoMetadataContentLayer. arg))

(defn to-edn
  [^VideoMetadataContentLayer arg]
  {:post
     [(global/strict! :gcp.genai.types/VideoMetadataContentLayer % :to-edn)]}
  (when arg (.toString arg)))

(def schema
  [:enum
   {:closed true,
    :doc "VideoMetadataContentLayer",
    :gcp/category :string-enum,
    :gcp/key :gcp.genai.types/VideoMetadataContentLayer}
   "CONTENT_LAYER_UNSPECIFIED" "FRAMES" "AUDIO" "TRANSCRIPT"
   "VIDEO_METADATA_CONTENT_LAYER_UNSPECIFIED"])

(global/include-registry! "gcp.genai.types.VideoMetadataContentLayer"
                          {:gcp.genai.types/VideoMetadataContentLayer schema,
                           :gcp.genai.types/VideoMetadataContentLayer.Known
                             Known-schema})