;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.gaos.models.interactions.DocumentProcessingEnum
  {:doc
     "Wrapper for an \"open\" enum that can handle unknown values from API responses\nwithout runtime errors. Instances are immutable singletons with reference equality.\nUse {@code asEnum()} for switch expressions."
   :file-git-sha "80058fb2628f9767221b35433aff585e2a98685e"
   :fqcn "com.google.genai.gaos.models.interactions.DocumentProcessingEnum"
   :gcp.dev/certification
     {:base-seed 1797598528806
      :manifest "3130ea42-e561-5b18-8ade-50e38a13a39e"
      :passed-stages
        {:smoke 1797598528806 :standard 1797598528807 :stress 1797598528808}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-18T12:55:29.684568373Z"}}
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