;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.gaos.models.interactions.ImageReferenceType
  {:doc "ImageReferenceType\n\n<p>How the model uses this image."
   :file-git-sha "8c3cca49e8cc23466f8cecb59fd8b52cbdfa1877"
   :fqcn "com.google.genai.gaos.models.interactions.ImageReferenceType"
   :gcp.dev/certification
     {:base-seed 1797598438909
      :manifest "3130ea42-e561-5b18-8ade-50e38a13a39e"
      :passed-stages
        {:smoke 1797598438909 :standard 1797598438910 :stress 1797598438911}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-18T12:53:59.648471507Z"}}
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