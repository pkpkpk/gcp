;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.bigquery.GoogleSheetsOptions
  {:doc "Google BigQuery options for the Google Sheets format."
   :file-git-sha "e0fe2fa71024889dfc47b91f8c9bbacf5540d7d8"
   :fqcn "com.google.cloud.bigquery.GoogleSheetsOptions"
   :gcp.dev/certification
     {:base-seed 1796744951456
      :manifest "27bdcb22-0283-5b0c-8fb3-ca87c9caf408"
      :passed-stages
        {:smoke 1796744951456 :standard 1796744951457 :stress 1796744951458}
      :protocol-hash
        "5186199d8f30ae372fbee3872a8b87e4cea4e0bffe05c322afd7ce8927164b9d"
      :timestamp "2026-12-08T15:49:13.007639945Z"}}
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
  {:post [(global/strict! :gcp.bigquery/GoogleSheetsOptions % :to-edn)]}
  (when arg
    (cond-> {:type "GOOGLE_SHEETS"}
      (some->> (.getRange arg)
               (not= ""))
        (assoc :range (.getRange arg))
      (.getSkipLeadingRows arg) (assoc :skipLeadingRows
                                  (.getSkipLeadingRows arg)))))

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