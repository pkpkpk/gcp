;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.SpreadsheetMetadataContentLayer
  {:doc "SpreadsheetMetadataContentLayer"
   :file-git-sha "f0889d2f2c4d75891d126166ba8a2faba7896a70"
   :fqcn "com.google.genai.types.SpreadsheetMetadataContentLayer"
   :gcp.dev/certification
     {:base-seed 1797534299043
      :manifest "3130ea42-e561-5b18-8ade-50e38a13a39e"
      :passed-stages
        {:smoke 1797534299043 :standard 1797534299044 :stress 1797534299045}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-17T19:04:59.953762605Z"}}
  (:require [gcp.global :as global])
  (:import [com.google.genai.types SpreadsheetMetadataContentLayer
            SpreadsheetMetadataContentLayer$Known]))

(declare from-edn to-edn Known-from-edn Known-to-edn)

(def Known-schema
  [:enum
   {:closed true,
    :doc
      "Enum representing the known values for SpreadsheetMetadataContentLayer.",
    :gcp/category :nested/enum,
    :gcp/key :gcp.genai.types/SpreadsheetMetadataContentLayer.Known}
   "CONTENT_LAYER_UNSPECIFIED" "DATA" "FORMULAS" "VISUAL"
   "SPREADSHEET_METADATA_CONTENT_LAYER_UNSPECIFIED"])

(defn ^SpreadsheetMetadataContentLayer from-edn
  [arg]
  (global/strict! :gcp.genai.types/SpreadsheetMetadataContentLayer
                  arg
                  :from-edn)
  (SpreadsheetMetadataContentLayer. arg))

(defn to-edn
  [^SpreadsheetMetadataContentLayer arg]
  {:post [(global/strict! :gcp.genai.types/SpreadsheetMetadataContentLayer
                          %
                          :to-edn)]}
  (when arg (.toString arg)))

(def schema
  [:enum
   {:closed true,
    :doc "SpreadsheetMetadataContentLayer",
    :gcp/category :string-enum,
    :gcp/key :gcp.genai.types/SpreadsheetMetadataContentLayer}
   "CONTENT_LAYER_UNSPECIFIED" "DATA" "FORMULAS" "VISUAL"
   "SPREADSHEET_METADATA_CONTENT_LAYER_UNSPECIFIED"])

(global/include-registry!
  "gcp.genai.types.SpreadsheetMetadataContentLayer"
  {:gcp.genai.types/SpreadsheetMetadataContentLayer schema,
   :gcp.genai.types/SpreadsheetMetadataContentLayer.Known Known-schema})