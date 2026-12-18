;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.gaos.models.interactions.ProcessingEnum
  {:doc
     "Wrapper for an \"open\" enum that can handle unknown values from API responses\nwithout runtime errors. Instances are immutable singletons with reference equality.\nUse {@code asEnum()} for switch expressions."
   :file-git-sha "9d1baebb0960b2f6d914298b6035291bf89b6649"
   :fqcn "com.google.genai.gaos.models.interactions.ProcessingEnum"
   :gcp.dev/certification
     {:base-seed 1797598485609
      :manifest "3130ea42-e561-5b18-8ade-50e38a13a39e"
      :passed-stages
        {:smoke 1797598485609 :standard 1797598485610 :stress 1797598485611}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-18T12:54:46.488557374Z"}}
  (:require [gcp.global :as global])
  (:import [com.google.genai.gaos.models.interactions ProcessingEnum
            ProcessingEnum$ProcessingEnumEnum]))

(declare from-edn to-edn ProcessingEnumEnum-from-edn ProcessingEnumEnum-to-edn)

(def ProcessingEnumEnum-schema
  [:enum
   {:closed true,
    :doc nil,
    :gcp/category :nested/enum,
    :gcp/key
      :gcp.genai.gaos.models.interactions/ProcessingEnum.ProcessingEnumEnum}
   "STATIC" "AGENTIC"])

(defn ^ProcessingEnum from-edn
  [arg]
  (global/strict! :gcp.genai.gaos.models.interactions/ProcessingEnum
                  arg
                  :from-edn)
  (ProcessingEnum/of arg))

(defn to-edn
  [^ProcessingEnum arg]
  {:post [(global/strict! :gcp.genai.gaos.models.interactions/ProcessingEnum
                          %
                          :to-edn)]}
  (when arg (.value arg)))

(def schema
  [:enum
   {:closed true,
    :doc
      "Wrapper for an \"open\" enum that can handle unknown values from API responses\nwithout runtime errors. Instances are immutable singletons with reference equality.\nUse {@code asEnum()} for switch expressions.",
    :gcp/category :string-enum,
    :gcp/key :gcp.genai.gaos.models.interactions/ProcessingEnum} "static"
   "agentic"])

(global/include-registry!
  "gcp.genai.gaos.models.interactions.ProcessingEnum"
  {:gcp.genai.gaos.models.interactions/ProcessingEnum schema,
   :gcp.genai.gaos.models.interactions/ProcessingEnum.ProcessingEnumEnum
     ProcessingEnumEnum-schema})