;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.genai.gaos.models.interactions.DocumentStaticMediaProcessing
  {:doc nil
   :file-git-sha "8d798ace318b577104435b426129cc1427c9315e"
   :fqcn "com.google.genai.gaos.models.interactions.DocumentStaticMediaProcessing"
   :gcp.dev/certification
     {:base-seed 1797598555704
      :manifest "3130ea42-e561-5b18-8ade-50e38a13a39e"
      :passed-stages
        {:smoke 1797598555704 :standard 1797598555705 :stress 1797598555706}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-18T12:55:56.582777662Z"}}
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
  {:post [(global/strict!
            :gcp.genai.gaos.models.interactions/DocumentStaticMediaProcessing
            %
            :to-edn)]}
  (when arg
    (cond-> {}
      (.isPresent (.pageOptions arg)) (assoc :pageOptions
                                        (when (.isPresent (.pageOptions arg))
                                          (PageProcessingOptions/to-edn
                                            (.get (.pageOptions arg)))))
      (.isPresent (.spreadsheetOptions arg))
        (assoc :spreadsheetOptions
          (when (.isPresent (.spreadsheetOptions arg))
            (SpreadsheetProcessingOptions/to-edn (.get (.spreadsheetOptions
                                                         arg)))))
      (.isPresent (.type arg))
        (assoc :type (when (.isPresent (.type arg)) (.get (.type arg)))))))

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