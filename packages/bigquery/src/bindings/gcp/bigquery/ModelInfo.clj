;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.bigquery.ModelInfo
  {:doc
     "Google BigQuery ML model information. Models are not created directly via the API, but by issuing\na CREATE MODEL query."
   :file-git-sha "a902eaf5d58fbeb11f473777c73b66106a87fd72"
   :fqcn "com.google.cloud.bigquery.ModelInfo"
   :gcp.dev/certification
     {:base-seed 1798842818474
      :manifest "13344fb9-8863-5834-a083-7a946f1b21e0"
      :passed-stages
        {:smoke 1798842818474 :standard 1798842818475 :stress 1798842818476}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:33:38.563341279Z"}
   :gcp/see
     ["https://docs.cloud.google.com/bigquery/docs/reference/standard-sql/bigqueryml-syntax-create"]}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let long mapv not= seq
                   simple-keyword? some->> some? when])
  (:require [gcp.api.services.bigquery.model.TrainingRun :as TrainingRun]
            [gcp.bigquery.EncryptionConfiguration :as EncryptionConfiguration]
            [gcp.bigquery.ModelId :as ModelId]
            [gcp.bigquery.custom.StandardSQL :as StandardSQL]
            [gcp.global :as global])
  (:import [com.google.cloud.bigquery ModelInfo ModelInfo$Builder]))

(declare from-edn to-edn)

(defn ^ModelInfo from-edn
  [arg]
  (global/strict! :gcp.bigquery/ModelInfo arg :from-edn)
  (let [builder (ModelInfo/newBuilder (ModelId/from-edn (get arg :modelId)))]
    (when (some? (get arg :description))
      (.setDescription builder (get arg :description)))
    (when (some? (get arg :encryptionConfiguration))
      (.setEncryptionConfiguration builder
                                   (EncryptionConfiguration/from-edn
                                     (get arg :encryptionConfiguration))))
    (when (some? (get arg :expirationTime))
      (.setExpirationTime builder (long (get arg :expirationTime))))
    (when (some? (get arg :friendlyName))
      (.setFriendlyName builder (get arg :friendlyName)))
    (when (seq (get arg :labels))
      (.setLabels builder (global/stringify-keys (get arg :labels))))
    (.build builder)))

(defn to-edn
  [^ModelInfo arg]
  (when arg
    (let [res (cond-> {:modelId (ModelId/to-edn (.getModelId arg))}
                (.getCreationTime arg) (assoc :creationTime
                                         (.getCreationTime arg))
                (some->> (.getDescription arg)
                         (not= ""))
                  (assoc :description (.getDescription arg))
                (.getEncryptionConfiguration arg)
                  (assoc :encryptionConfiguration
                    (EncryptionConfiguration/to-edn (.getEncryptionConfiguration
                                                      arg)))
                (some->> (.getEtag arg)
                         (not= ""))
                  (assoc :etag (.getEtag arg))
                (.getExpirationTime arg) (assoc :expirationTime
                                           (.getExpirationTime arg))
                (seq (.getFeatureColumns arg))
                  (assoc :featureColumnList
                    (mapv StandardSQL/StandardSQLField-to-edn
                      (.getFeatureColumns arg)))
                (some->> (.getFriendlyName arg)
                         (not= ""))
                  (assoc :friendlyName (.getFriendlyName arg))
                (seq (.getLabelColumns arg))
                  (assoc :labelColumnList
                    (mapv StandardSQL/StandardSQLField-to-edn
                      (.getLabelColumns arg)))
                (seq (.getLabels arg))
                  (assoc :labels (global/keywordize-keys (.getLabels arg)))
                (.getLastModifiedTime arg) (assoc :lastModifiedTime
                                             (.getLastModifiedTime arg))
                (some->> (.getLocation arg)
                         (not= ""))
                  (assoc :location (.getLocation arg))
                (some->> (.getModelType arg)
                         (not= ""))
                  (assoc :modelType (.getModelType arg))
                (seq (.getTrainingRuns arg)) (assoc :trainingRunList
                                               (mapv TrainingRun/to-edn
                                                 (.getTrainingRuns arg))))]
      (global/strict! :gcp.bigquery/ModelInfo res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Google BigQuery ML model information. Models are not created directly via the API, but by issuing\na CREATE MODEL query.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.bigquery/ModelInfo,
    :gcp/see
      ["https://docs.cloud.google.com/bigquery/docs/reference/standard-sql/bigqueryml-syntax-create"]}
   [:creationTime
    {:optional true,
     :read-only? true,
     :doc
       "Returns the time when this model was created, in milliseconds since the epoch."}
    :i64]
   [:description
    {:optional true,
     :doc "Returns the user description of the model.",
     :setter-doc "Sets the user description for this model."}
    [:string {:min 1, :gen/max 1}]]
   [:encryptionConfiguration {:optional true}
    :gcp.bigquery/EncryptionConfiguration]
   [:etag
    {:optional true,
     :read-only? true,
     :doc "Returns the hash of the model resource."}
    [:string {:min 1, :gen/max 1}]]
   [:expirationTime
    {:optional true,
     :doc
       "Returns this this model expires, in milliseconds since the epoch. If not present, the model\nwill persist indefinitely. Expired models will be deleted.",
     :setter-doc
       "Set the time when this model expires, in milliseconds since the epoch. If not present, the\nmodel persists indefinitely. Expired models will be deleted."}
    :i64]
   [:featureColumnList
    {:optional true,
     :read-only? true,
     :doc "Returns information about the feature columns for this model."}
    [:sequential {:min 1, :gen/max 2} :gcp.bigquery/StandardSQLField]]
   [:friendlyName
    {:optional true,
     :doc "Returns the user-friendly name for the model.",
     :setter-doc "Sets the user-friendly name for this model."}
    [:string {:min 1, :gen/max 1}]]
   [:labelColumnList
    {:optional true,
     :read-only? true,
     :doc "Returns information about the label columns for this model."}
    [:sequential {:min 1, :gen/max 2} :gcp.bigquery/StandardSQLField]]
   [:labels
    {:optional true,
     :doc
       "Set the labels applied to this model.\n\nWhen used with `BigQuery#update(ModelInfo, BigQuery.ModelOption[])`, setting `labels` to `null` removes all labels; otherwise all keys that are mapped to `null` values are removed and other keys are updated to their respective values."}
    [:map-of [:or simple-keyword? [:string {:min 1}]]
     [:string {:min 1, :gen/max 1}]]]
   [:lastModifiedTime
    {:optional true,
     :read-only? true,
     :doc
       "Returns the time when this table was last modified, in milliseconds since the epoch."}
    :i64]
   [:location
    {:optional true, :read-only? true, :doc "Returns a location of the model."}
    [:string {:min 1, :gen/max 1}]]
   [:modelId {:doc "Returns the model identity."} :gcp.bigquery/ModelId]
   [:modelType
    {:optional true, :read-only? true, :doc "Returns the type of the ML model."}
    [:string {:min 1, :gen/max 1}]]
   [:trainingRunList
    {:optional true,
     :read-only? true,
     :doc "Returns metadata about each training run iteration."}
    [:sequential :gcp.api.services.bigquery.model/TrainingRun]]])

(global/include-registry! "gcp.bigquery.ModelInfo"
                          {:gcp.bigquery/ModelInfo schema})