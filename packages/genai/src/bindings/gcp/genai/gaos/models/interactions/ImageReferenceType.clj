;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.gaos.models.interactions.ImageReferenceType
  {:doc "ImageReferenceType\n\n<p>How the model uses this image."
   :file-git-sha "8c3cca49e8cc23466f8cecb59fd8b52cbdfa1877"
   :fqcn "com.google.genai.gaos.models.interactions.ImageReferenceType"
   :gcp.dev/certification
     {:base-seed 1798405200802
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798405200802 :standard 1798405200803 :stress 1798405200804}
      :protocol-hash
        "d7f465afe14d283333d0b500bc76bec60270d776c51cc012968b75af9ed60136"
      :timestamp "2026-12-27T21:00:03.024166678Z"}}
  (:require [gcp.global :as global])
  (:import [com.google.genai.gaos.models.interactions ImageReferenceType
            ImageReferenceType$ImageReferenceTypeEnum]))

(declare from-edn
         to-edn
         ImageReferenceTypeEnum-from-edn
         ImageReferenceTypeEnum-to-edn)

(def ImageReferenceTypeEnum-schema
  [:enum
   {:closed true,
    :doc nil,
    :gcp/category :nested/enum,
    :gcp/key
      :gcp.genai.gaos.models.interactions/ImageReferenceType.ImageReferenceTypeEnum}
   "BASE_IMAGE" "MASK"])

(defn ^ImageReferenceType from-edn
  [arg]
  (global/strict! :gcp.genai.gaos.models.interactions/ImageReferenceType
                  arg
                  :from-edn)
  (ImageReferenceType/of arg))

(defn to-edn
  [^ImageReferenceType arg]
  {:post [(global/strict! :gcp.genai.gaos.models.interactions/ImageReferenceType
                          %
                          :to-edn)]}
  (when arg (.value arg)))

(def schema
  [:enum
   {:closed true,
    :doc "ImageReferenceType\n\n<p>How the model uses this image.",
    :gcp/category :string-enum,
    :gcp/key :gcp.genai.gaos.models.interactions/ImageReferenceType}
   "base_image" "mask"])

(global/include-registry!
  "gcp.genai.gaos.models.interactions.ImageReferenceType"
  {:gcp.genai.gaos.models.interactions/ImageReferenceType schema,
   :gcp.genai.gaos.models.interactions/ImageReferenceType.ImageReferenceTypeEnum
     ImageReferenceTypeEnum-schema})