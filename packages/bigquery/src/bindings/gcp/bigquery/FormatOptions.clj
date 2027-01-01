;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.bigquery.FormatOptions
  {:doc
     "Base class for Google BigQuery format options. These class define the format of external data\nused by BigQuery, for either federated tables or load jobs.\n\n<p>Load jobs support the following formats: AVRO, CSV, DATASTORE_BACKUP, GOOGLE_SHEETS, JSON,\nORC, PARQUET\n\n<p>Federated tables can be defined against following formats: AVRO, BIGTABLE, CSV,\nDATASTORE_BACKUP, GOOGLE_SHEETS, JSON"
   :file-git-sha "e8841639b4b2fac7b3b2ce601ec4b50cb354a9e1"
   :fqcn "com.google.cloud.bigquery.FormatOptions"
   :gcp.dev/certification
     {:base-seed 1798637182160
      :manifest "13344fb9-8863-5834-a083-7a946f1b21e0"
      :passed-stages
        {:smoke 1798637182160 :standard 1798637182161 :stress 1798637182162}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:26:22.169816116Z"}}
  (:refer-clojure :only [case declare defn get let when])
  (:require [gcp.bigquery.AvroOptions :as AvroOptions]
            [gcp.bigquery.BigtableOptions :as BigtableOptions]
            [gcp.bigquery.CsvOptions :as CsvOptions]
            [gcp.bigquery.DatastoreBackupOptions :as DatastoreBackupOptions]
            [gcp.bigquery.GoogleSheetsOptions :as GoogleSheetsOptions]
            [gcp.bigquery.ParquetOptions :as ParquetOptions]
            [gcp.global :as global])
  (:import [com.google.cloud.bigquery FormatOptions]))

(declare from-edn to-edn)

(defn ^FormatOptions from-edn
  [arg]
  (global/strict! :gcp.bigquery/FormatOptions arg :from-edn)
  (case (get arg :type)
    "ORC" (FormatOptions/orc)
    "ICEBERG" (FormatOptions/iceberg)
    "NEWLINE_DELIMITED_JSON" (FormatOptions/json)
    "DATASTORE_BACKUP" (DatastoreBackupOptions/from-edn arg)
    "BIGTABLE" (BigtableOptions/from-edn arg)
    "CSV" (CsvOptions/from-edn arg)
    "PARQUET" (ParquetOptions/from-edn arg)
    "AVRO" (AvroOptions/from-edn arg)
    "GOOGLE_SHEETS" (GoogleSheetsOptions/from-edn arg)))

(defn to-edn
  [^FormatOptions arg]
  (when arg
    (let [res (case (.getType arg)
                "ORC" {:type "ORC"}
                "ICEBERG" {:type "ICEBERG"}
                "NEWLINE_DELIMITED_JSON" {:type "NEWLINE_DELIMITED_JSON"}
                "DATASTORE_BACKUP" (DatastoreBackupOptions/to-edn arg)
                "BIGTABLE" (BigtableOptions/to-edn arg)
                "CSV" (CsvOptions/to-edn arg)
                "PARQUET" (ParquetOptions/to-edn arg)
                "AVRO" (AvroOptions/to-edn arg)
                "GOOGLE_SHEETS" (GoogleSheetsOptions/to-edn arg))]
      (global/strict! :gcp.bigquery/FormatOptions res :to-edn)
      res)))

(def schema
  [:or
   {:closed true,
    :doc
      "Base class for Google BigQuery format options. These class define the format of external data\nused by BigQuery, for either federated tables or load jobs.\n\n<p>Load jobs support the following formats: AVRO, CSV, DATASTORE_BACKUP, GOOGLE_SHEETS, JSON,\nORC, PARQUET\n\n<p>Federated tables can be defined against following formats: AVRO, BIGTABLE, CSV,\nDATASTORE_BACKUP, GOOGLE_SHEETS, JSON",
    :gcp/category :union-concrete,
    :gcp/key :gcp.bigquery/FormatOptions} :gcp.bigquery/DatastoreBackupOptions
   :gcp.bigquery/CsvOptions :gcp.bigquery/GoogleSheetsOptions
   [:map {:closed true, :doc "Default options for the ORC format."}
    [:type [:= "ORC"]]] :gcp.bigquery/BigtableOptions
   :gcp.bigquery/ParquetOptions :gcp.bigquery/AvroOptions
   [:map
    {:closed true, :doc "Default options for the Apache Iceberg table format."}
    [:type [:= "ICEBERG"]]]
   [:map
    {:closed true, :doc "Default options for NEWLINE_DELIMITED_JSON format."}
    [:type [:= "NEWLINE_DELIMITED_JSON"]]]])

(global/include-registry! "gcp.bigquery.FormatOptions"
                          {:gcp.bigquery/FormatOptions schema})