;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.VideoGenerationMaskMode
  {:doc "Enum for the mask mode of a video generation mask."
   :file-git-sha "40480f4e784f076be787c0c3213918e88ffc4296"
   :fqcn "com.google.genai.types.VideoGenerationMaskMode"
   :gcp.dev/certification
     {:base-seed 1797534704759
      :manifest "3130ea42-e561-5b18-8ade-50e38a13a39e"
      :passed-stages
        {:smoke 1797534704759 :standard 1797534704760 :stress 1797534704761}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-17T19:11:45.690777114Z"}}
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