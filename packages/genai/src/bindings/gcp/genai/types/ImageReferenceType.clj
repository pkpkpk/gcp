;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.ImageReferenceType
  {:doc "How the model uses this image."
   :file-git-sha "4b4628c424710975db0422eeea18d21c10784c91"
   :fqcn "com.google.genai.types.ImageReferenceType"
   :gcp.dev/certification
     {:base-seed 1798405440379
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798405440379 :standard 1798405440380 :stress 1798405440381}
      :protocol-hash
        "d7f465afe14d283333d0b500bc76bec60270d776c51cc012968b75af9ed60136"
      :timestamp "2026-12-27T21:04:02.606039346Z"}}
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