;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.bigquery.BigLakeConfiguration
  {:doc nil
   :file-git-sha "e2cca4df5f4702e16942211dfa4c5274d41bb12e"
   :fqcn "com.google.cloud.bigquery.BigLakeConfiguration"
   :gcp.dev/certification
     {:base-seed 1798637185726
      :manifest "13344fb9-8863-5834-a083-7a946f1b21e0"
      :passed-stages
        {:smoke 1798637185726 :standard 1798637185727 :stress 1798637185728}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:26:25.730657121Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let not= some->> some? when])
  (:require [gcp.global :as global])
  (:import [com.google.cloud.bigquery BigLakeConfiguration
            BigLakeConfiguration$Builder]))

(declare from-edn to-edn)

(defn ^BigLakeConfiguration from-edn
  [arg]
  (global/strict! :gcp.bigquery/BigLakeConfiguration arg :from-edn)
  (let [builder (BigLakeConfiguration/newBuilder)]
    (when (some? (get arg :connectionId))
      (.setConnectionId builder (get arg :connectionId)))
    (when (some? (get arg :fileFormat))
      (.setFileFormat builder (get arg :fileFormat)))
    (when (some? (get arg :storageUri))
      (.setStorageUri builder (get arg :storageUri)))
    (when (some? (get arg :tableFormat))
      (.setTableFormat builder (get arg :tableFormat)))
    (.build builder)))

(defn to-edn
  [^BigLakeConfiguration arg]
  (when arg
    (let [res (cond-> {}
                (some->> (.getConnectionId arg)
                         (not= ""))
                  (assoc :connectionId (.getConnectionId arg))
                (some->> (.getFileFormat arg)
                         (not= ""))
                  (assoc :fileFormat (.getFileFormat arg))
                (some->> (.getStorageUri arg)
                         (not= ""))
                  (assoc :storageUri (.getStorageUri arg))
                (some->> (.getTableFormat arg)
                         (not= ""))
                  (assoc :tableFormat (.getTableFormat arg)))]
      (global/strict! :gcp.bigquery/BigLakeConfiguration res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc nil,
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.bigquery/BigLakeConfiguration}
   [:connectionId
    {:optional true,
     :getter-doc
       "Credential reference for accessing external storage system. Normalized as\nproject_id.location_id.connection_id.\n\n@return value or {@code null} for none",
     :setter-doc
       "Credential reference for accessing external storage system. Normalized as\nproject_id.location_id.connection_id.\n\n@param connectionId connectionId or {@code null} for none"}
    [:string {:min 1, :gen/max 1}]]
   [:fileFormat
    {:optional true,
     :getter-doc
       "Open source file format that the table data is stored in. Currently only PARQUET is supported.\n\n@return value or {@code null} for none",
     :setter-doc
       "Open source file format that the table data is stored in. Currently only PARQUET is\nsupported.\n\n@param fileFormat fileFormat or {@code null} for none"}
    [:string {:min 1, :gen/max 1}]]
   [:storageUri
    {:optional true,
     :getter-doc
       "Fully qualified location prefix of the external folder where data is stored. Starts with\n\"gs://\" ends with \"/\". Does not contain \"*\".\n\n@return value or {@code null} for none",
     :setter-doc
       "Fully qualified location prefix of the external folder where data is stored. Starts with\n\"gs://\" and ends with \"/\". Does not contain \"*\".\n\n@param storageUri storageUri or {@code null} for none"}
    [:string {:min 1, :gen/max 1}]]
   [:tableFormat
    {:optional true,
     :getter-doc
       "Open source table format that the table data is stored in. Currently only ICEBERG is supported.\n\n@return value or {@code null} for none",
     :setter-doc
       "Open source table format that the table data is stored in. Currently only ICEBERG is\nsupported.\n\n@param tableFormat tableFormat or {@code null} for none"}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.bigquery.BigLakeConfiguration"
                          {:gcp.bigquery/BigLakeConfiguration schema})