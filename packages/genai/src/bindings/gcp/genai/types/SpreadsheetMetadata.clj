;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.types.SpreadsheetMetadata
  {:doc
     "Metadata describes the input spreadsheet content. Set this in `Part.spreadsheet_metadata` or\n`FunctionResponsePart.spreadsheet_metadata` when `inline_data` or `file_data` contains a\nspreadsheet to configure static spreadsheet preprocessing."
   :file-git-sha "f06f3711abbc755371efb10e2e0801dd675b8e28"
   :fqcn "com.google.genai.types.SpreadsheetMetadata"
   :gcp.dev/certification
     {:base-seed 1797599528630
      :manifest "3130ea42-e561-5b18-8ade-50e38a13a39e"
      :passed-stages
        {:smoke 1797599528630 :standard 1797599528631 :stress 1797599528632}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-18T13:12:09.479625357Z"}}
  (:require [gcp.genai.types.SpreadsheetMetadataContentLayer :as
             SpreadsheetMetadataContentLayer]
            [gcp.global :as global])
  (:import [com.google.genai.types SpreadsheetMetadata
            SpreadsheetMetadata$Builder SpreadsheetMetadataContentLayer$Known]))

(declare from-edn to-edn)

(defn ^SpreadsheetMetadata from-edn
  [arg]
  (global/strict! :gcp.genai.types/SpreadsheetMetadata arg :from-edn)
  (let [builder (SpreadsheetMetadata/builder)]
    (when (seq (get arg :contentLayers))
      (.contentLayers builder
                      (mapv SpreadsheetMetadataContentLayer/from-edn
                        (get arg :contentLayers))))
    (when (seq (get arg :contentLayersFromKnown))
      (.contentLayersFromKnown builder
                               (mapv
                                 SpreadsheetMetadataContentLayer$Known/valueOf
                                 (get arg :contentLayersFromKnown))))
    (when (seq (get arg :contentLayersFromString))
      (.contentLayersFromString builder
                                (seq (get arg :contentLayersFromString))))
    (when (some? (get arg :sheetIndex))
      (.sheetIndex builder (int (get arg :sheetIndex))))
    (when (some? (get arg :visibleCells))
      (.visibleCells builder (get arg :visibleCells)))
    (.build builder)))

(defn to-edn
  [^SpreadsheetMetadata arg]
  {:post [(global/strict! :gcp.genai.types/SpreadsheetMetadata % :to-edn)]}
  (when arg
    (cond-> {}
      (.isPresent (.contentLayers arg))
        (assoc :contentLayers
          (when (.isPresent (.contentLayers arg))
            (mapv SpreadsheetMetadataContentLayer/to-edn
              (.get (.contentLayers arg)))))
      (.isPresent (.sheetIndex arg)) (assoc :sheetIndex
                                       (when (.isPresent (.sheetIndex arg))
                                         (.get (.sheetIndex arg))))
      (.isPresent (.visibleCells arg)) (assoc :visibleCells
                                         (when (.isPresent (.visibleCells arg))
                                           (.get (.visibleCells arg)))))))

(def schema
  [:map
   {:closed true,
    :doc
      "Metadata describes the input spreadsheet content. Set this in `Part.spreadsheet_metadata` or\n`FunctionResponsePart.spreadsheet_metadata` when `inline_data` or `file_data` contains a\nspreadsheet to configure static spreadsheet preprocessing.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.types/SpreadsheetMetadata}
   [:contentLayers
    {:optional true,
     :getter-doc
       "Optional. Content layers to return. If empty, defaults to [DATA, FORMULAS] when\nSpreadsheetMetadata is set.",
     :setter-doc
       "Setter for contentLayers.\n\n<p>contentLayers: Optional. Content layers to return. If empty, defaults to [DATA, FORMULAS]\nwhen SpreadsheetMetadata is set."}
    [:sequential {:min 1, :gen/max 2}
     :gcp.genai.types/SpreadsheetMetadataContentLayer]]
   [:sheetIndex
    {:optional true,
     :getter-doc
       "Optional. The 1-indexed index of the sheet to extract, in workbook order. If not set, all\nsheets are extracted.",
     :setter-doc
       "Setter for sheetIndex.\n\n<p>sheetIndex: Optional. The 1-indexed index of the sheet to extract, in workbook order. If\nnot set, all sheets are extracted."}
    :i32]
   [:visibleCells
    {:optional true,
     :getter-doc
       "Optional. The range of cells to extract, in A1 notation (e.g. \"A1:D10\"). If not set, the full\noccupied area of the sheet is used.",
     :setter-doc
       "Setter for visibleCells.\n\n<p>visibleCells: Optional. The range of cells to extract, in A1 notation (e.g. \"A1:D10\"). If\nnot set, the full occupied area of the sheet is used."}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.genai.types.SpreadsheetMetadata"
                          {:gcp.genai.types/SpreadsheetMetadata schema})