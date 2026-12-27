;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.gaos.models.interactions.DocumentProcessingEnum
  {:doc
     "Wrapper for an \"open\" enum that can handle unknown values from API responses\nwithout runtime errors. Instances are immutable singletons with reference equality.\nUse {@code asEnum()} for switch expressions."
   :file-git-sha "80058fb2628f9767221b35433aff585e2a98685e"
   :fqcn "com.google.genai.gaos.models.interactions.DocumentProcessingEnum"
   :gcp.dev/certification
     {:base-seed 1798406176093
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798406176093 :standard 1798406176094 :stress 1798406176095}
      :protocol-hash
        "d7f465afe14d283333d0b500bc76bec60270d776c51cc012968b75af9ed60136"
      :timestamp "2026-12-27T21:16:18.517756928Z"}}
  (:require [gcp.global :as global])
  (:import [com.google.genai.gaos.models.interactions DocumentProcessingEnum
            DocumentProcessingEnum$DocumentProcessingEnumEnum]))

(declare from-edn
         to-edn
         DocumentProcessingEnumEnum-from-edn
         DocumentProcessingEnumEnum-to-edn)

(def DocumentProcessingEnumEnum-schema
  [:enum
   {:closed true,
    :doc nil,
    :gcp/category :nested/enum,
    :gcp/key
      :gcp.genai.gaos.models.interactions/DocumentProcessingEnum.DocumentProcessingEnumEnum}
   "STATIC"])

(defn ^DocumentProcessingEnum from-edn
  [arg]
  (global/strict! :gcp.genai.gaos.models.interactions/DocumentProcessingEnum
                  arg
                  :from-edn)
  (DocumentProcessingEnum/of arg))

(defn to-edn
  [^DocumentProcessingEnum arg]
  {:post [(global/strict!
            :gcp.genai.gaos.models.interactions/DocumentProcessingEnum
            %
            :to-edn)]}
  (when arg (.value arg)))

(def schema
  [:enum
   {:closed true,
    :doc
      "Wrapper for an \"open\" enum that can handle unknown values from API responses\nwithout runtime errors. Instances are immutable singletons with reference equality.\nUse {@code asEnum()} for switch expressions.",
    :gcp/category :string-enum,
    :gcp/key :gcp.genai.gaos.models.interactions/DocumentProcessingEnum}
   "static"])

(global/include-registry!
  "gcp.genai.gaos.models.interactions.DocumentProcessingEnum"
  {:gcp.genai.gaos.models.interactions/DocumentProcessingEnum schema,
   :gcp.genai.gaos.models.interactions/DocumentProcessingEnum.DocumentProcessingEnumEnum
     DocumentProcessingEnumEnum-schema})