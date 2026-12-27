;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.VideoGenerationMaskMode
  {:doc "Enum for the mask mode of a video generation mask."
   :file-git-sha "40480f4e784f076be787c0c3213918e88ffc4296"
   :fqcn "com.google.genai.types.VideoGenerationMaskMode"
   :gcp.dev/certification
     {:base-seed 1798406461739
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798406461739 :standard 1798406461740 :stress 1798406461741}
      :protocol-hash
        "d7f465afe14d283333d0b500bc76bec60270d776c51cc012968b75af9ed60136"
      :timestamp "2026-12-27T21:21:04.188256854Z"}}
  (:require [gcp.global :as global])
  (:import [com.google.genai.types VideoGenerationMaskMode
            VideoGenerationMaskMode$Known]))

(declare from-edn to-edn Known-from-edn Known-to-edn)

(def Known-schema
  [:enum
   {:closed true,
    :doc "Enum representing the known values for VideoGenerationMaskMode.",
    :gcp/category :nested/enum,
    :gcp/key :gcp.genai.types/VideoGenerationMaskMode.Known} "INSERT" "REMOVE"
   "REMOVE_STATIC" "OUTPAINT" "VIDEO_GENERATION_MASK_MODE_UNSPECIFIED"])

(defn ^VideoGenerationMaskMode from-edn
  [arg]
  (global/strict! :gcp.genai.types/VideoGenerationMaskMode arg :from-edn)
  (VideoGenerationMaskMode. arg))

(defn to-edn
  [^VideoGenerationMaskMode arg]
  {:post [(global/strict! :gcp.genai.types/VideoGenerationMaskMode % :to-edn)]}
  (when arg (.toString arg)))

(def schema
  [:enum
   {:closed true,
    :doc "Enum for the mask mode of a video generation mask.",
    :gcp/category :string-enum,
    :gcp/key :gcp.genai.types/VideoGenerationMaskMode} "INSERT" "REMOVE"
   "REMOVE_STATIC" "OUTPAINT" "VIDEO_GENERATION_MASK_MODE_UNSPECIFIED"])

(global/include-registry! "gcp.genai.types.VideoGenerationMaskMode"
                          {:gcp.genai.types/VideoGenerationMaskMode schema,
                           :gcp.genai.types/VideoGenerationMaskMode.Known
                             Known-schema})