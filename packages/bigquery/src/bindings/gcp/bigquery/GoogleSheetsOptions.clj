;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.bigquery.GoogleSheetsOptions
  {:doc "Google BigQuery options for the Google Sheets format."
   :file-git-sha "e0fe2fa71024889dfc47b91f8c9bbacf5540d7d8"
   :fqcn "com.google.cloud.bigquery.GoogleSheetsOptions"
   :gcp.dev/certification
     {:base-seed 1798637182105
      :manifest "13344fb9-8863-5834-a083-7a946f1b21e0"
      :passed-stages
        {:smoke 1798637182105 :standard 1798637182106 :stress 1798637182107}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:26:22.108920636Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let long not= some->> some?
                   when])
  (:require [gcp.global :as global])
  (:import [com.google.cloud.bigquery GoogleSheetsOptions
            GoogleSheetsOptions$Builder]))

(declare from-edn to-edn)

(defn ^GoogleSheetsOptions from-edn
  [arg]
  (global/strict! :gcp.bigquery/GoogleSheetsOptions arg :from-edn)
  (let [builder (GoogleSheetsOptions/newBuilder)]
    (when (some? (get arg :range)) (.setRange builder (get arg :range)))
    (when (some? (get arg :skipLeadingRows))
      (.setSkipLeadingRows builder (long (get arg :skipLeadingRows))))
    (.build builder)))

(defn to-edn
  [^GoogleSheetsOptions arg]
  (when arg
    (let [res (cond-> {:type "GOOGLE_SHEETS"}
                (some->> (.getRange arg)
                         (not= ""))
                  (assoc :range (.getRange arg))
                (.getSkipLeadingRows arg) (assoc :skipLeadingRows
                                            (.getSkipLeadingRows arg)))]
      (global/strict! :gcp.bigquery/GoogleSheetsOptions res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc "Google BigQuery options for the Google Sheets format.",
    :gcp/category :variant-accessor,
    :gcp/key :gcp.bigquery/GoogleSheetsOptions} [:type [:= "GOOGLE_SHEETS"]]
   [:range
    {:optional true,
     :getter-doc
       "Returns the number of range of a sheet when reading the data.",
     :setter-doc
       "[Optional] Range of a sheet to query from. Only used when non-empty. Typical format:\nsheet_name!top_left_cell_id:bottom_right_cell_id For example: sheet1!A1:B20\n\n@param range or {@code null} for none"}
    [:string {:min 1, :gen/max 1}]]
   [:skipLeadingRows
    {:optional true,
     :getter-doc
       "Returns the number of rows at the top of a sheet that BigQuery will skip when reading the data.",
     :setter-doc
       "Sets the number of rows at the top of a sheet that BigQuery will skip when reading the data.\nThe default value is 0. This property is useful if you have header rows that should be\nskipped."}
    :i64]])

(global/include-registry! "gcp.bigquery.GoogleSheetsOptions"
                          {:gcp.bigquery/GoogleSheetsOptions schema})