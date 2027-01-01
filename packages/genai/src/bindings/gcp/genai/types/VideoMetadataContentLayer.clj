;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.VideoMetadataContentLayer
  {:doc "VideoMetadataContentLayer"
   :file-git-sha "f0889d2f2c4d75891d126166ba8a2faba7896a70"
   :fqcn "com.google.genai.types.VideoMetadataContentLayer"
   :gcp.dev/certification
     {:base-seed 1798637221266
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798637221266 :standard 1798637221267 :stress 1798637221268}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:01.268743487Z"}}
  (:refer-clojure :only [declare defn let when])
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
  (when arg
    (let [res (.toString arg)]
      (global/strict! :gcp.genai.types/VideoMetadataContentLayer res :to-edn)
      res)))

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