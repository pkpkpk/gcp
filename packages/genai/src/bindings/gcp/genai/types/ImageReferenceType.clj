;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.ImageReferenceType
  {:doc "How the model uses this image."
   :file-git-sha "4b4628c424710975db0422eeea18d21c10784c91"
   :fqcn "com.google.genai.types.ImageReferenceType"
   :gcp.dev/certification
     {:base-seed 1797599539945
      :manifest "3130ea42-e561-5b18-8ade-50e38a13a39e"
      :passed-stages
        {:smoke 1797599539945 :standard 1797599539946 :stress 1797599539947}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-18T13:12:20.852708833Z"}}
  (:require [gcp.global :as global])
  (:import [com.google.genai.types ImageReferenceType
            ImageReferenceType$Known]))

(declare from-edn to-edn Known-from-edn Known-to-edn)

(def Known-schema
  [:enum
   {:closed true,
    :doc "Enum representing the known values for ImageReferenceType.",
    :gcp/category :nested/enum,
    :gcp/key :gcp.genai.types/ImageReferenceType.Known}
   "REFERENCE_TYPE_UNSPECIFIED" "BASE_IMAGE" "MASK"
   "IMAGE_REFERENCE_TYPE_UNSPECIFIED"])

(defn ^ImageReferenceType from-edn
  [arg]
  (global/strict! :gcp.genai.types/ImageReferenceType arg :from-edn)
  (ImageReferenceType. arg))

(defn to-edn
  [^ImageReferenceType arg]
  {:post [(global/strict! :gcp.genai.types/ImageReferenceType % :to-edn)]}
  (when arg (.toString arg)))

(def schema
  [:enum
   {:closed true,
    :doc "How the model uses this image.",
    :gcp/category :string-enum,
    :gcp/key :gcp.genai.types/ImageReferenceType} "REFERENCE_TYPE_UNSPECIFIED"
   "BASE_IMAGE" "MASK" "IMAGE_REFERENCE_TYPE_UNSPECIFIED"])

(global/include-registry! "gcp.genai.types.ImageReferenceType"
                          {:gcp.genai.types/ImageReferenceType schema,
                           :gcp.genai.types/ImageReferenceType.Known
                             Known-schema})