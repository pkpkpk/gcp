;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.bigquery.WriteChannelConfiguration
  {:doc
     "Google BigQuery Configuration for a load operation. A load configuration can be used to load data\ninto a table with a {@link com.google.cloud.WriteChannel} ({@link\nBigQuery#writer(WriteChannelConfiguration)})."
   :file-git-sha "de961473b1d4c361814b939126c8aabea7cb1d5e"
   :fqcn "com.google.cloud.bigquery.WriteChannelConfiguration"
   :gcp.dev/certification
     {:base-seed 1798637195850
      :manifest "13344fb9-8863-5834-a083-7a946f1b21e0"
      :passed-stages
        {:smoke 1798637195850 :standard 1798637195851 :stress 1798637195852}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:26:36.221212951Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn fn get int let mapv not= seq
                   simple-keyword? some->> some? when])
  (:require [gcp.bigquery.Clustering :as Clustering]
            [gcp.bigquery.ConnectionProperty :as ConnectionProperty]
            [gcp.bigquery.CsvOptions :as CsvOptions]
            [gcp.bigquery.EncryptionConfiguration :as EncryptionConfiguration]
            [gcp.bigquery.FormatOptions :as FormatOptions]
            [gcp.bigquery.Schema :as Schema]
            [gcp.bigquery.TableId :as TableId]
            [gcp.bigquery.TimePartitioning :as TimePartitioning]
            [gcp.global :as global])
  (:import [com.google.cloud.bigquery JobInfo$CreateDisposition
            JobInfo$SchemaUpdateOption JobInfo$WriteDisposition
            WriteChannelConfiguration WriteChannelConfiguration$Builder]))

(declare from-edn to-edn)

(defn ^WriteChannelConfiguration from-edn
  [arg]
  (global/strict! :gcp.bigquery/WriteChannelConfiguration arg :from-edn)
  (let [builder (WriteChannelConfiguration/newBuilder
                  (TableId/from-edn (get arg :destinationTable)))]
    (when (some? (get arg :autodetect))
      (.setAutodetect builder (get arg :autodetect)))
    (when (some? (get arg :clustering))
      (.setClustering builder (Clustering/from-edn (get arg :clustering))))
    (when (seq (get arg :connectionProperties))
      (.setConnectionProperties builder
                                (mapv ConnectionProperty/from-edn
                                  (get arg :connectionProperties))))
    (when (some? (get arg :createDisposition))
      (.setCreateDisposition builder
                             (JobInfo$CreateDisposition/valueOf
                               (get arg :createDisposition))))
    (when (some? (get arg :createSession))
      (.setCreateSession builder (get arg :createSession)))
    (when (seq (get arg :decimalTargetTypes))
      (.setDecimalTargetTypes builder (seq (get arg :decimalTargetTypes))))
    (when (some? (get arg :destinationEncryptionConfiguration))
      (.setDestinationEncryptionConfiguration
        builder
        (EncryptionConfiguration/from-edn
          (get arg :destinationEncryptionConfiguration))))
    (when (some? (get arg :formatOptions))
      (.setFormatOptions builder
                         (FormatOptions/from-edn (get arg :formatOptions))))
    (when (some? (get arg :ignoreUnknownValues))
      (.setIgnoreUnknownValues builder (get arg :ignoreUnknownValues)))
    (when (seq (get arg :labels))
      (.setLabels builder (global/stringify-keys (get arg :labels))))
    (when (some? (get arg :maxBadRecords))
      (.setMaxBadRecords builder (int (get arg :maxBadRecords))))
    (when (some? (get arg :nullMarker))
      (.setNullMarker builder (get arg :nullMarker)))
    (when (some? (get arg :schema))
      (.setSchema builder (Schema/from-edn (get arg :schema))))
    (when (seq (get arg :schemaUpdateOptions))
      (.setSchemaUpdateOptions builder
                               (mapv JobInfo$SchemaUpdateOption/valueOf
                                 (get arg :schemaUpdateOptions))))
    (when (some? (get arg :timePartitioning))
      (.setTimePartitioning builder
                            (TimePartitioning/from-edn
                              (get arg :timePartitioning))))
    (when (some? (get arg :useAvroLogicalTypes))
      (.setUseAvroLogicalTypes builder (get arg :useAvroLogicalTypes)))
    (when (some? (get arg :writeDisposition))
      (.setWriteDisposition builder
                            (JobInfo$WriteDisposition/valueOf
                              (get arg :writeDisposition))))
    (.build builder)))

(defn to-edn
  [^WriteChannelConfiguration arg]
  (when arg
    (let [res (cond-> {:destinationTable (TableId/to-edn (.getDestinationTable
                                                           arg))}
                (.getAutodetect arg) (assoc :autodetect (.getAutodetect arg))
                (.getClustering arg) (assoc :clustering
                                       (Clustering/to-edn (.getClustering arg)))
                (seq (.getConnectionProperties arg))
                  (assoc :connectionProperties
                    (mapv ConnectionProperty/to-edn
                      (.getConnectionProperties arg)))
                (.getCreateDisposition arg)
                  (assoc :createDisposition (.name (.getCreateDisposition arg)))
                (.getCreateSession arg) (assoc :createSession
                                          (.getCreateSession arg))
                (seq (.getDecimalTargetTypes arg))
                  (assoc :decimalTargetTypes (seq (.getDecimalTargetTypes arg)))
                (.getDestinationEncryptionConfiguration arg)
                  (assoc :destinationEncryptionConfiguration
                    (EncryptionConfiguration/to-edn
                      (.getDestinationEncryptionConfiguration arg)))
                (.getCsvOptions arg) (assoc :formatOptions
                                       (CsvOptions/to-edn (.getCsvOptions arg)))
                (.ignoreUnknownValues arg) (assoc :ignoreUnknownValues
                                             (.ignoreUnknownValues arg))
                (seq (.getLabels arg))
                  (assoc :labels (global/keywordize-keys (.getLabels arg)))
                (.getMaxBadRecords arg) (assoc :maxBadRecords
                                          (.getMaxBadRecords arg))
                (some->> (.getNullMarker arg)
                         (not= ""))
                  (assoc :nullMarker (.getNullMarker arg))
                (.getSchema arg) (assoc :schema
                                   (Schema/to-edn (.getSchema arg)))
                (seq (.getSchemaUpdateOptions arg))
                  (assoc :schemaUpdateOptions
                    (mapv JobInfo$SchemaUpdateOption/.name
                      (.getSchemaUpdateOptions arg)))
                (.getTimePartitioning arg) (assoc :timePartitioning
                                             (TimePartitioning/to-edn
                                               (.getTimePartitioning arg)))
                (.getUseAvroLogicalTypes arg) (assoc :useAvroLogicalTypes
                                                (.getUseAvroLogicalTypes arg))
                (.getWriteDisposition arg)
                  (assoc :writeDisposition (.name (.getWriteDisposition arg))))]
      (global/strict! :gcp.bigquery/WriteChannelConfiguration res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Google BigQuery Configuration for a load operation. A load configuration can be used to load data\ninto a table with a {@link com.google.cloud.WriteChannel} ({@link\nBigQuery#writer(WriteChannelConfiguration)}).",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.bigquery/WriteChannelConfiguration}
   [:autodetect {:optional true, :setter-doc nil} :boolean]
   [:clustering {:optional true, :setter-doc nil} :gcp.bigquery/Clustering]
   [:connectionProperties {:optional true, :setter-doc nil}
    [:sequential {:min 1, :gen/max 2} :gcp.bigquery/ConnectionProperty]]
   [:createDisposition {:optional true, :setter-doc nil}
    [:enum {:closed true} "CREATE_IF_NEEDED" "CREATE_NEVER"]]
   [:createSession {:optional true, :setter-doc nil} :boolean]
   [:decimalTargetTypes {:optional true, :setter-doc nil}
    [:sequential {:min 1, :gen/max 2} [:string {:min 1, :gen/max 1}]]]
   [:destinationEncryptionConfiguration {:optional true, :setter-doc nil}
    :gcp.bigquery/EncryptionConfiguration]
   [:destinationTable {:getter-doc nil} :gcp.bigquery/TableId]
   [:formatOptions {:optional true, :setter-doc nil} :gcp.bigquery/CsvOptions]
   [:ignoreUnknownValues {:optional true, :setter-doc nil} :boolean]
   [:labels {:optional true, :setter-doc nil}
    [:map-of [:or simple-keyword? [:string {:min 1}]]
     [:string {:min 1, :gen/max 1}]]]
   [:maxBadRecords {:optional true, :setter-doc nil} :i32]
   [:nullMarker {:optional true, :setter-doc nil}
    [:string {:min 1, :gen/max 1}]]
   [:schema {:optional true, :setter-doc nil} :gcp.bigquery/Schema]
   [:schemaUpdateOptions {:optional true, :setter-doc nil}
    [:sequential {:min 1, :gen/max 2}
     [:enum {:closed true} "ALLOW_FIELD_ADDITION" "ALLOW_FIELD_RELAXATION"]]]
   [:timePartitioning {:optional true, :setter-doc nil}
    :gcp.bigquery/TimePartitioning]
   [:useAvroLogicalTypes {:optional true, :setter-doc nil} :boolean]
   [:writeDisposition {:optional true, :setter-doc nil}
    [:enum {:closed true} "WRITE_TRUNCATE" "WRITE_TRUNCATE_DATA" "WRITE_APPEND"
     "WRITE_EMPTY"]]])

(global/include-registry! "gcp.bigquery.WriteChannelConfiguration"
                          {:gcp.bigquery/WriteChannelConfiguration schema})