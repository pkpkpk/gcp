;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.ImageSize
  {:doc "The size of the image output."
   :file-git-sha "e8471bfa0ce73328e0c3beb748d7335657814547"
   :fqcn "com.google.genai.types.ImageSize"
   :gcp.dev/certification
     {:base-seed 1797600078971
      :manifest "3130ea42-e561-5b18-8ade-50e38a13a39e"
      :passed-stages
        {:smoke 1797600078971 :standard 1797600078972 :stress 1797600078973}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-18T13:21:19.894432435Z"}}
  (:require [gcp.global :as global])
  (:import [com.google.genai.types ImageSize ImageSize$Known]))

(declare from-edn to-edn Known-from-edn Known-to-edn)

(def Known-schema
  [:enum
   {:closed true,
    :doc "Enum representing the known values for ImageSize.",
    :gcp/category :nested/enum,
    :gcp/key :gcp.genai.types/ImageSize.Known} "IMAGE_SIZE_UNSPECIFIED"
   "IMAGE_SIZE_FIVE_TWELVE" "IMAGE_SIZE_ONE_K" "IMAGE_SIZE_TWO_K"
   "IMAGE_SIZE_FOUR_K"])

(defn ^ImageSize from-edn
  [arg]
  (global/strict! :gcp.genai.types/ImageSize arg :from-edn)
  (ImageSize. arg))

(defn to-edn
  [^ImageSize arg]
  {:post [(global/strict! :gcp.genai.types/ImageSize % :to-edn)]}
  (when arg (.toString arg)))

(def schema
  [:enum
   {:closed true,
    :doc "The size of the image output.",
    :gcp/category :string-enum,
    :gcp/key :gcp.genai.types/ImageSize} "IMAGE_SIZE_UNSPECIFIED"
   "IMAGE_SIZE_FIVE_TWELVE" "IMAGE_SIZE_ONE_K" "IMAGE_SIZE_TWO_K"
   "IMAGE_SIZE_FOUR_K"])

(global/include-registry! "gcp.genai.types.ImageSize"
                          {:gcp.genai.types/ImageSize schema,
                           :gcp.genai.types/ImageSize.Known Known-schema})