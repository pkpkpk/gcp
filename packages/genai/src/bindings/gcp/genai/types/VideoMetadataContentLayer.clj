;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.VideoMetadataContentLayer
  {:doc "VideoMetadataContentLayer"
   :file-git-sha "f0889d2f2c4d75891d126166ba8a2faba7896a70"
   :fqcn "com.google.genai.types.VideoMetadataContentLayer"
   :gcp.dev/certification
     {:base-seed 1797599530395
      :manifest "3130ea42-e561-5b18-8ade-50e38a13a39e"
      :passed-stages
        {:smoke 1797599530395 :standard 1797599530396 :stress 1797599530397}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-18T13:12:11.239421156Z"}}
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