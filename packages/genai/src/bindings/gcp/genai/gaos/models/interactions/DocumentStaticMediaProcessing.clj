;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.gaos.models.interactions.DocumentStaticMediaProcessing
  {:doc nil
   :file-git-sha "8d798ace318b577104435b426129cc1427c9315e"
   :fqcn "com.google.genai.gaos.models.interactions.DocumentStaticMediaProcessing"
   :gcp.dev/certification
     {:base-seed 1798637238861
      :manifest "13a21908-90df-5a28-a0e6-7dfdac9103c7"
      :passed-stages
        {:smoke 1798637238861 :standard 1798637238862 :stress 1798637238863}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:18.868369344Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let some? when])
  (:require [gcp.genai.gaos.models.interactions.PageProcessingOptions :as
             PageProcessingOptions]
            [gcp.genai.gaos.models.interactions.SpreadsheetProcessingOptions :as
             SpreadsheetProcessingOptions]
            [gcp.global :as global])
  (:import [com.google.genai.gaos.models.interactions
            DocumentStaticMediaProcessing
            DocumentStaticMediaProcessing$Builder]))

(declare from-edn to-edn)

(defn ^DocumentStaticMediaProcessing from-edn
  [arg]
  (global/strict!
    :gcp.genai.gaos.models.interactions/DocumentStaticMediaProcessing
    arg
    :from-edn)
  (let [builder (DocumentStaticMediaProcessing/builder)]
    (when (some? (get arg :pageOptions))
      (.pageOptions builder
                    (PageProcessingOptions/from-edn (get arg :pageOptions))))
    (when (some? (get arg :spreadsheetOptions))
      (.spreadsheetOptions builder
                           (SpreadsheetProcessingOptions/from-edn
                             (get arg :spreadsheetOptions))))
    (.build builder)))

(defn to-edn
  [^DocumentStaticMediaProcessing arg]
  (when arg
    (let [res (cond-> {}
                (.isPresent (.pageOptions arg))
                  (assoc :pageOptions
                    (when (.isPresent (.pageOptions arg))
                      (PageProcessingOptions/to-edn (.get (.pageOptions arg)))))
                (.isPresent (.spreadsheetOptions arg))
                  (assoc :spreadsheetOptions
                    (when (.isPresent (.spreadsheetOptions arg))
                      (SpreadsheetProcessingOptions/to-edn
                        (.get (.spreadsheetOptions arg)))))
                (.isPresent (.type arg)) (assoc :type
                                           (when (.isPresent (.type arg))
                                             (.get (.type arg)))))]
      (global/strict!
        :gcp.genai.gaos.models.interactions/DocumentStaticMediaProcessing
        res
        :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc nil,
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.genai.gaos.models.interactions/DocumentStaticMediaProcessing}
   [:pageOptions
    {:optional true,
     :getter-doc
       "Processing options for paginated documents, such as PDFs, Office\ndocuments, and presentations.",
     :setter-doc
       "Processing options for paginated documents, such as PDFs, Office\ndocuments, and presentations."}
    :gcp.genai.gaos.models.interactions/PageProcessingOptions]
   [:spreadsheetOptions
    {:optional true,
     :getter-doc "Processing options for spreadsheets.",
     :setter-doc "Processing options for spreadsheets."}
    :gcp.genai.gaos.models.interactions/SpreadsheetProcessingOptions]
   [:type {:optional true, :read-only? true} [:string {:min 1, :gen/max 1}]]])

(global/include-registry!
  "gcp.genai.gaos.models.interactions.DocumentStaticMediaProcessing"
  {:gcp.genai.gaos.models.interactions/DocumentStaticMediaProcessing schema})