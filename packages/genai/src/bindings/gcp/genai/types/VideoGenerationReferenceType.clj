;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.VideoGenerationReferenceType
  {:doc "Enum for the reference type of a video generation reference image."
   :file-git-sha "40480f4e784f076be787c0c3213918e88ffc4296"
   :fqcn "com.google.genai.types.VideoGenerationReferenceType"
   :gcp.dev/certification
     {:base-seed 1797534638919
      :manifest "3130ea42-e561-5b18-8ade-50e38a13a39e"
      :passed-stages
        {:smoke 1797534638919 :standard 1797534638920 :stress 1797534638921}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-17T19:10:40.054066432Z"}}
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