;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.VideoGenerationReferenceType
  {:doc "Enum for the reference type of a video generation reference image."
   :file-git-sha "40480f4e784f076be787c0c3213918e88ffc4296"
   :fqcn "com.google.genai.types.VideoGenerationReferenceType"
   :gcp.dev/certification
     {:base-seed 1798406296549
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798406296549 :standard 1798406296550 :stress 1798406296551}
      :protocol-hash
        "d7f465afe14d283333d0b500bc76bec60270d776c51cc012968b75af9ed60136"
      :timestamp "2026-12-27T21:18:18.966862201Z"}}
  (:require [gcp.global :as global])
  (:import [com.google.genai.types VideoGenerationReferenceType
            VideoGenerationReferenceType$Known]))

(declare from-edn to-edn Known-from-edn Known-to-edn)

(def Known-schema
  [:enum
   {:closed true,
    :doc "Enum representing the known values for VideoGenerationReferenceType.",
    :gcp/category :nested/enum,
    :gcp/key :gcp.genai.types/VideoGenerationReferenceType.Known} "ASSET"
   "STYLE" "VIDEO_GENERATION_REFERENCE_TYPE_UNSPECIFIED"])

(defn ^VideoGenerationReferenceType from-edn
  [arg]
  (global/strict! :gcp.genai.types/VideoGenerationReferenceType arg :from-edn)
  (VideoGenerationReferenceType. arg))

(defn to-edn
  [^VideoGenerationReferenceType arg]
  {:post
     [(global/strict! :gcp.genai.types/VideoGenerationReferenceType % :to-edn)]}
  (when arg (.toString arg)))

(def schema
  [:enum
   {:closed true,
    :doc "Enum for the reference type of a video generation reference image.",
    :gcp/category :string-enum,
    :gcp/key :gcp.genai.types/VideoGenerationReferenceType} "ASSET" "STYLE"
   "VIDEO_GENERATION_REFERENCE_TYPE_UNSPECIFIED"])

(global/include-registry! "gcp.genai.types.VideoGenerationReferenceType"
                          {:gcp.genai.types/VideoGenerationReferenceType schema,
                           :gcp.genai.types/VideoGenerationReferenceType.Known
                             Known-schema})