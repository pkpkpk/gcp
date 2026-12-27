;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.gaos.models.interactions.SpreadsheetProcessingOptionsContentLayer
  {:doc
     "Wrapper for an \"open\" enum that can handle unknown values from API responses\nwithout runtime errors. Instances are immutable singletons with reference equality.\nUse {@code asEnum()} for switch expressions."
   :file-git-sha "80058fb2628f9767221b35433aff585e2a98685e"
   :fqcn
     "com.google.genai.gaos.models.interactions.SpreadsheetProcessingOptionsContentLayer"
   :gcp.dev/certification
     {:base-seed 1798406206249
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798406206249 :standard 1798406206250 :stress 1798406206251}
      :protocol-hash
        "d7f465afe14d283333d0b500bc76bec60270d776c51cc012968b75af9ed60136"
      :timestamp "2026-12-27T21:16:48.728678697Z"}}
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