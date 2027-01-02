;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.SpreadsheetMetadataContentLayer
  {:doc "SpreadsheetMetadataContentLayer"
   :file-git-sha "f0889d2f2c4d75891d126166ba8a2faba7896a70"
   :fqcn "com.google.genai.types.SpreadsheetMetadataContentLayer"
   :gcp.dev/certification
     {:base-seed 1798842839396
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798842839396 :standard 1798842839397 :stress 1798842839398}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:33:59.398838617Z"}}
  (:refer-clojure :only [declare defn let when])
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
  (when arg
    (let [res (.toString arg)]
      (global/strict! :gcp.genai.types/SpreadsheetMetadataContentLayer
                      res
                      :to-edn)
      res)))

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