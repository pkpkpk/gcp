;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.gaos.models.interactions.SpreadsheetProcessingOptions
  {:doc "SpreadsheetProcessingOptions\n\n<p>Processing options for spreadsheets."
   :file-git-sha "8d798ace318b577104435b426129cc1427c9315e"
   :fqcn "com.google.genai.gaos.models.interactions.SpreadsheetProcessingOptions"
   :gcp.dev/certification
     {:base-seed 1798637238830
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798637238830 :standard 1798637238831 :stress 1798637238832}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:18.834340981Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get int let mapv seq some? when])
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
  (when arg
    (let [res (cond-> {}
                (.isPresent (.contentLayers arg))
                  (assoc :contentLayers
                    (when (.isPresent (.contentLayers arg))
                      (mapv SpreadsheetProcessingOptionsContentLayer/to-edn
                        (.get (.contentLayers arg)))))
                (.isPresent (.sheetIndex arg)) (assoc :sheetIndex
                                                 (when (.isPresent (.sheetIndex
                                                                     arg))
                                                   (.get (.sheetIndex arg))))
                (.isPresent (.visibleCells arg))
                  (assoc :visibleCells
                    (when (.isPresent (.visibleCells arg))
                      (.get (.visibleCells arg)))))]
      (global/strict!
        :gcp.genai.gaos.models.interactions/SpreadsheetProcessingOptions
        res
        :to-edn)
      res)))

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