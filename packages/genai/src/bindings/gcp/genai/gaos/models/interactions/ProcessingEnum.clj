;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.gaos.models.interactions.ProcessingEnum
  {:doc
     "Wrapper for an \"open\" enum that can handle unknown values from API responses\nwithout runtime errors. Instances are immutable singletons with reference equality.\nUse {@code asEnum()} for switch expressions."
   :file-git-sha "1478e081f588b8409491889bfce9d402546fb4fa"
   :fqcn "com.google.genai.gaos.models.interactions.ProcessingEnum"
   :gcp.dev/certification
     {:base-seed 1798637229975
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798637229975 :standard 1798637229976 :stress 1798637229977}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:09.977345353Z"}}
  (:refer-clojure :only [declare defn let when])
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
  (when arg
    (let [res (.value arg)]
      (global/strict! :gcp.genai.gaos.models.interactions/ProcessingEnum
                      res
                      :to-edn)
      res)))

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