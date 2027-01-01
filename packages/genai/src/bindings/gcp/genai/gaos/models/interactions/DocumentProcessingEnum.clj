;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.gaos.models.interactions.DocumentProcessingEnum
  {:doc
     "Wrapper for an \"open\" enum that can handle unknown values from API responses\nwithout runtime errors. Instances are immutable singletons with reference equality.\nUse {@code asEnum()} for switch expressions."
   :file-git-sha "80058fb2628f9767221b35433aff585e2a98685e"
   :fqcn "com.google.genai.gaos.models.interactions.DocumentProcessingEnum"
   :gcp.dev/certification
     {:base-seed 1798637238580
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798637238580 :standard 1798637238581 :stress 1798637238582}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:18.582514773Z"}}
  (:refer-clojure :only [declare defn let when])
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
  (when arg
    (let [res (.value arg)]
      (global/strict! :gcp.genai.gaos.models.interactions/DocumentProcessingEnum
                      res
                      :to-edn)
      res)))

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