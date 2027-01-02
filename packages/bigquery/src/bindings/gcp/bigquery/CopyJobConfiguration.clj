;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.bigquery.CopyJobConfiguration
  {:doc
     "Google BigQuery copy job configuration. A copy job copies an existing table to another new or\nexisting table. Copy job configurations have `JobConfiguration.Type#COPY` type."
   :file-git-sha "e62879504b96a68b77f3dbb0796001fe2a89d122"
   :fqcn "com.google.cloud.bigquery.CopyJobConfiguration"
   :gcp.dev/certification
     {:base-seed 1798842810893
      :manifest "13344fb9-8863-5834-a083-7a946f1b21e0"
      :passed-stages
        {:smoke 1798842810893 :standard 1798842810894 :stress 1798842810895}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:33:30.921436355Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let long mapv not= seq
                   simple-keyword? some->> some? when])
  (:require [gcp.bigquery.EncryptionConfiguration :as EncryptionConfiguration]
            [gcp.bigquery.TableId :as TableId]
            [gcp.global :as global])
  (:import [com.google.cloud.bigquery CopyJobConfiguration
            CopyJobConfiguration$Builder JobInfo$CreateDisposition
            JobInfo$WriteDisposition]))

(declare from-edn to-edn)

(defn ^CopyJobConfiguration from-edn
  [arg]
  (global/strict! :gcp.bigquery/CopyJobConfiguration arg :from-edn)
  (let [builder (CopyJobConfiguration/newBuilder
                  (TableId/from-edn (get arg :destinationTable))
                  (mapv TableId/from-edn (get arg :sourceTables)))]
    (when (some? (get arg :createDisposition))
      (.setCreateDisposition builder
                             (JobInfo$CreateDisposition/valueOf
                               (get arg :createDisposition))))
    (when (some? (get arg :destinationEncryptionConfiguration))
      (.setDestinationEncryptionConfiguration
        builder
        (EncryptionConfiguration/from-edn
          (get arg :destinationEncryptionConfiguration))))
    (when (some? (get arg :destinationExpirationTime))
      (.setDestinationExpirationTime builder
                                     (get arg :destinationExpirationTime)))
    (when (some? (get arg :jobTimeoutMs))
      (.setJobTimeoutMs builder (long (get arg :jobTimeoutMs))))
    (when (some? (get arg :labels))
      (.setLabels builder (global/stringify-keys (get arg :labels))))
    (when (some? (get arg :operationType))
      (.setOperationType builder (get arg :operationType)))
    (when (some? (get arg :reservation))
      (.setReservation builder (get arg :reservation)))
    (when (some? (get arg :writeDisposition))
      (.setWriteDisposition builder
                            (JobInfo$WriteDisposition/valueOf
                              (get arg :writeDisposition))))
    (.build builder)))

(defn to-edn
  [^CopyJobConfiguration arg]
  (when arg
    (let [res (cond-> {:destinationTable (TableId/to-edn (.getDestinationTable
                                                           arg)),
                       :sourceTables (mapv TableId/to-edn
                                       (.getSourceTables arg)),
                       :type "COPY"}
                (.getCreateDisposition arg)
                  (assoc :createDisposition (.name (.getCreateDisposition arg)))
                (.getDestinationEncryptionConfiguration arg)
                  (assoc :destinationEncryptionConfiguration
                    (EncryptionConfiguration/to-edn
                      (.getDestinationEncryptionConfiguration arg)))
                (some->> (.getDestinationExpirationTime arg)
                         (not= ""))
                  (assoc :destinationExpirationTime
                    (.getDestinationExpirationTime arg))
                (.getJobTimeoutMs arg) (assoc :jobTimeoutMs
                                         (.getJobTimeoutMs arg))
                (seq (.getLabels arg))
                  (assoc :labels (global/keywordize-keys (.getLabels arg)))
                (some->> (.getOperationType arg)
                         (not= ""))
                  (assoc :operationType (.getOperationType arg))
                (some->> (.getReservation arg)
                         (not= ""))
                  (assoc :reservation (.getReservation arg))
                (.getWriteDisposition arg)
                  (assoc :writeDisposition (.name (.getWriteDisposition arg))))]
      (global/strict! :gcp.bigquery/CopyJobConfiguration res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Google BigQuery copy job configuration. A copy job copies an existing table to another new or\nexisting table. Copy job configurations have `JobConfiguration.Type#COPY` type.",
    :gcp/category :variant-accessor,
    :gcp/key :gcp.bigquery/CopyJobConfiguration} [:type [:= "COPY"]]
   [:createDisposition
    {:optional true,
     :doc "Returns whether the job is allowed to create new tables.",
     :gcp/see
       ["https://docs.cloud.google.com/bigquery/docs/reference/rest/v2/Job#JobConfigurationTableCopy.FIELDS.create_disposition"]}
    [:enum {:closed true} "CREATE_IF_NEEDED" "CREATE_NEVER"]]
   [:destinationEncryptionConfiguration {:optional true}
    :gcp.bigquery/EncryptionConfiguration]
   [:destinationExpirationTime
    {:optional true,
     :doc
       "Sets the time when the destination table expires. Expired tables will be deleted and their\nstorage reclaimed. More info:\nhttps://docs.cloud.google.com/bigquery/docs/reference/rest/v2/Job#JobConfigurationTableCopy.FIELDS.destination_expiration_time"}
    [:string {:min 1, :gen/max 1}]]
   [:destinationTable
    {:doc "Returns the destination table to load the data into."}
    :gcp.bigquery/TableId]
   [:jobTimeoutMs
    {:optional true,
     :doc
       "[Optional] Job timeout in milliseconds. If this time limit is exceeded, BigQuery may attempt\nto terminate the job."}
    :i64]
   [:labels
    {:optional true,
     :doc
       "The labels associated with this job. You can use these to organize and group your jobs. Label\nkeys and values can be no longer than 63 characters, can only contain lowercase letters,\nnumeric characters, underscores and dashes. International characters are allowed. Label\nvalues are optional. Label keys must start with a letter and each label in the list must have\na different key."}
    [:map-of [:or simple-keyword? [:string {:min 1}]]
     [:string {:min 1, :gen/max 1}]]]
   [:operationType
    {:optional true,
     :doc
       "Sets the supported operation types (COPY, CLONE, SNAPSHOT or RESTORE) in table copy job. More\ninfo: https://docs.cloud.google.com/bigquery/docs/reference/rest/v2/Job#operationtype"}
    [:string {:min 1, :gen/max 1}]]
   [:reservation
    {:optional true,
     :doc
       "[Optional] The reservation that job would use. User can specify a reservation to execute the\njob. If reservation is not set, reservation is determined based on the rules defined by the\nreservation assignments. The expected format is\n`projects/{project}/locations/{location}/reservations/{reservation}`."}
    [:string {:min 1, :gen/max 1}]]
   [:sourceTables {:doc "Returns the source tables to copy."}
    [:sequential {:min 1, :gen/max 2} :gcp.bigquery/TableId]]
   [:writeDisposition
    {:optional true,
     :doc
       "Returns the action that should occur if the destination table already exists.",
     :gcp/see
       ["https://docs.cloud.google.com/bigquery/docs/reference/rest/v2/Job#JobConfigurationTableCopy.FIELDS.write_disposition"]}
    [:enum {:closed true} "WRITE_TRUNCATE" "WRITE_TRUNCATE_DATA" "WRITE_APPEND"
     "WRITE_EMPTY"]]])

(global/include-registry! "gcp.bigquery.CopyJobConfiguration"
                          {:gcp.bigquery/CopyJobConfiguration schema})