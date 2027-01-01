;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.gaos.models.interactions.SpreadsheetProcessingOptionsContentLayer
  {:doc
     "Wrapper for an \"open\" enum that can handle unknown values from API responses\nwithout runtime errors. Instances are immutable singletons with reference equality.\nUse {@code asEnum()} for switch expressions."
   :file-git-sha "80058fb2628f9767221b35433aff585e2a98685e"
   :fqcn
     "com.google.genai.gaos.models.interactions.SpreadsheetProcessingOptionsContentLayer"
   :gcp.dev/certification
     {:base-seed 1798637238800
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798637238800 :standard 1798637238801 :stress 1798637238802}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:18.801981573Z"}}
  (:refer-clojure :only [declare defn let when])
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
  (when arg
    (let [res (.value arg)]
      (global/strict!
        :gcp.genai.gaos.models.interactions/SpreadsheetProcessingOptionsContentLayer
        res
        :to-edn)
      res)))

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