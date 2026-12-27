;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.gaos.models.interactions.ProcessingEnum
  {:doc
     "Wrapper for an \"open\" enum that can handle unknown values from API responses\nwithout runtime errors. Instances are immutable singletons with reference equality.\nUse {@code asEnum()} for switch expressions."
   :file-git-sha "1478e081f588b8409491889bfce9d402546fb4fa"
   :fqcn "com.google.genai.gaos.models.interactions.ProcessingEnum"
   :gcp.dev/certification
     {:base-seed 1798405918643
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798405918643 :standard 1798405918644 :stress 1798405918645}
      :protocol-hash
        "d7f465afe14d283333d0b500bc76bec60270d776c51cc012968b75af9ed60136"
      :timestamp "2026-12-27T21:12:00.848098597Z"}}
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
   "STATIC" "AGENTIC" "AUTO"])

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
   "agentic" "auto"])

(global/include-registry!
  "gcp.genai.gaos.models.interactions.ProcessingEnum"
  {:gcp.genai.gaos.models.interactions/ProcessingEnum schema,
   :gcp.genai.gaos.models.interactions/ProcessingEnum.ProcessingEnumEnum
     ProcessingEnumEnum-schema})