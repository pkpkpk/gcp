;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.gaos.models.interactions.SpreadsheetProcessingOptionsContentLayer
  {:doc
     "Wrapper for an \"open\" enum that can handle unknown values from API responses\nwithout runtime errors. Instances are immutable singletons with reference equality.\nUse {@code asEnum()} for switch expressions."
   :file-git-sha "80058fb2628f9767221b35433aff585e2a98685e"
   :fqcn
     "com.google.genai.gaos.models.interactions.SpreadsheetProcessingOptionsContentLayer"
   :gcp.dev/certification
     {:base-seed 1797598550315
      :manifest "3130ea42-e561-5b18-8ade-50e38a13a39e"
      :passed-stages
        {:smoke 1797598550315 :standard 1797598550316 :stress 1797598550317}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-18T12:55:51.204610459Z"}}
  (:require [gcp.global :as global])
  (:import
    [com.google.genai.gaos.models.interactions
     SpreadsheetProcessingOptionsContentLayer
     SpreadsheetProcessingOptionsContentLayer$SpreadsheetProcessingOptionsContentLayerEnum]))

(declare from-edn
         to-edn
         SpreadsheetProcessingOptionsContentLayerEnum-from-edn
         SpreadsheetProcessingOptionsContentLayerEnum-to-edn)

(def SpreadsheetProcessingOptionsContentLayerEnum-schema
  [:enum
   {:closed true,
    :doc nil,
    :gcp/category :nested/enum,
    :gcp/key
      :gcp.genai.gaos.models.interactions/SpreadsheetProcessingOptionsContentLayer.SpreadsheetProcessingOptionsContentLayerEnum}
   "VISUAL" "DATA" "FORMULAS"])

(defn ^SpreadsheetProcessingOptionsContentLayer from-edn
  [arg]
  (global/strict!
    :gcp.genai.gaos.models.interactions/SpreadsheetProcessingOptionsContentLayer
    arg
    :from-edn)
  (SpreadsheetProcessingOptionsContentLayer/of arg))

(defn to-edn
  [^SpreadsheetProcessingOptionsContentLayer arg]
  {:post
     [(global/strict!
        :gcp.genai.gaos.models.interactions/SpreadsheetProcessingOptionsContentLayer
        %
        :to-edn)]}
  (when arg (.value arg)))

(def schema
  [:enum
   {:closed true,
    :doc
      "Wrapper for an \"open\" enum that can handle unknown values from API responses\nwithout runtime errors. Instances are immutable singletons with reference equality.\nUse {@code asEnum()} for switch expressions.",
    :gcp/category :string-enum,
    :gcp/key
      :gcp.genai.gaos.models.interactions/SpreadsheetProcessingOptionsContentLayer}
   "visual" "data" "formulas"])

(global/include-registry!
  "gcp.genai.gaos.models.interactions.SpreadsheetProcessingOptionsContentLayer"
  {:gcp.genai.gaos.models.interactions/SpreadsheetProcessingOptionsContentLayer
     schema,
   :gcp.genai.gaos.models.interactions/SpreadsheetProcessingOptionsContentLayer.SpreadsheetProcessingOptionsContentLayerEnum
     SpreadsheetProcessingOptionsContentLayerEnum-schema})