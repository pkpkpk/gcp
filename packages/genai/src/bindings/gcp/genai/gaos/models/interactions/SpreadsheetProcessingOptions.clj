;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.gaos.models.interactions.SpreadsheetProcessingOptions
  {:doc "SpreadsheetProcessingOptions\n\n<p>Processing options for spreadsheets."
   :file-git-sha "8d798ace318b577104435b426129cc1427c9315e"
   :fqcn "com.google.genai.gaos.models.interactions.SpreadsheetProcessingOptions"
   :gcp.dev/certification
     {:base-seed 1797598553019
      :manifest "3130ea42-e561-5b18-8ade-50e38a13a39e"
      :passed-stages
        {:smoke 1797598553019 :standard 1797598553020 :stress 1797598553021}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-18T12:55:53.910299644Z"}}
  (:require
    [gcp.genai.gaos.models.interactions.SpreadsheetProcessingOptionsContentLayer
     :as SpreadsheetProcessingOptionsContentLayer]
    [gcp.global :as global])
  (:import [com.google.genai.gaos.models.interactions
            SpreadsheetProcessingOptions SpreadsheetProcessingOptions$Builder]))

(declare from-edn to-edn)

(defn ^SpreadsheetProcessingOptions from-edn
  [arg]
  (global/strict!
    :gcp.genai.gaos.models.interactions/SpreadsheetProcessingOptions
    arg
    :from-edn)
  (let [builder (SpreadsheetProcessingOptions/builder)]
    (when (seq (get arg :contentLayers))
      (.contentLayers builder
                      (mapv SpreadsheetProcessingOptionsContentLayer/from-edn
                        (get arg :contentLayers))))
    (when (some? (get arg :sheetIndex))
      (.sheetIndex builder (int (get arg :sheetIndex))))
    (when (some? (get arg :visibleCells))
      (.visibleCells builder (get arg :visibleCells)))
    (.build builder)))

(defn to-edn
  [^SpreadsheetProcessingOptions arg]
  {:post [(global/strict!
            :gcp.genai.gaos.models.interactions/SpreadsheetProcessingOptions
            %
            :to-edn)]}
  (when arg
    (cond-> {}
      (.isPresent (.contentLayers arg))
        (assoc :contentLayers
          (when (.isPresent (.contentLayers arg))
            (mapv SpreadsheetProcessingOptionsContentLayer/to-edn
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
      "SpreadsheetProcessingOptions\n\n<p>Processing options for spreadsheets.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.gaos.models.interactions/SpreadsheetProcessingOptions}
   [:contentLayers
    {:optional true,
     :getter-doc "Optional. Content layers to extract from a spreadsheet.",
     :setter-doc "Optional. Content layers to extract from a spreadsheet."}
    [:sequential {:min 1, :gen/max 2}
     :gcp.genai.gaos.models.interactions/SpreadsheetProcessingOptionsContentLayer]]
   [:sheetIndex
    {:optional true,
     :getter-doc
       "Optional. The 1-indexed index of the sheet to extract, in workbook\norder. If not set, all sheets are extracted.",
     :setter-doc
       "Optional. The 1-indexed index of the sheet to extract, in workbook\norder. If not set, all sheets are extracted."}
    :i32]
   [:visibleCells
    {:optional true,
     :getter-doc
       "Optional. The range of cells to extract, in A1 notation (e.g. \"A1:D10\").\nIf not set, the full occupied area of the sheet is used.",
     :setter-doc
       "Optional. The range of cells to extract, in A1 notation (e.g. \"A1:D10\").\nIf not set, the full occupied area of the sheet is used."}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry!
  "gcp.genai.gaos.models.interactions.SpreadsheetProcessingOptions"
  {:gcp.genai.gaos.models.interactions/SpreadsheetProcessingOptions schema})