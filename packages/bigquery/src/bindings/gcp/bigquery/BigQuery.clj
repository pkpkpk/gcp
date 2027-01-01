;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.bigquery.BigQuery
  {:doc
     "An interface for Google Cloud BigQuery.\n\n<p>Provides synchronous operations to manage BigQuery resources ({@link Dataset}, {@link Table},\n{@link Model}, {@link Routine}), run SQL queries ({@link #query}), submit and monitor\nasynchronous {@link Job}s, and ingest data ({@link #writer}, {@link #insertAll}).\n\n<p>Typically, create one {@code BigQuery} instance per application via {@link\nBigQueryOptions#getService()} and reuse it across threads. Call {@link #close()} on application\nshutdown to release cached background resources (such as Storage Read API clients used for query\nstreaming). Operations on {@code BigQuery} are thread-safe, except for stateful helpers returned\nby this client such as {@link Connection} and {@link TableDataWriteChannel}.\n\n@see <a href=\"https://docs.cloud.google.com/bigquery/docs/introduction\">Google Cloud BigQuery</a>"
   :file-git-sha "a902eaf5d58fbeb11f473777c73b66106a87fd72"
   :fqcn "com.google.cloud.bigquery.BigQuery"
   :gcp.dev/certification
     {:base-seed 0
      :manifest "13344fb9-8863-5834-a083-7a946f1b21e0"
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :reason :client
      :skipped true
      :timestamp "2026-12-30T13:26:35.784358806Z"}}
  (:refer-clojure :only
                  [case conj defn fn int into-array long mapv reduce-kv
                   reduced])
  (:require [gcp.bigquery.custom.BigQueryRetryConfig :as BigQueryRetryConfig]
            [gcp.foreign.com.google.cloud :as cloud]
            [gcp.global :as global])
  (:import
    [com.google.cloud RetryOption]
    [com.google.cloud.bigquery BigQuery BigQuery$DatasetDeleteOption
     BigQuery$DatasetField BigQuery$DatasetListOption BigQuery$DatasetOption
     BigQuery$DatasetUpdateMode BigQuery$DatasetView BigQuery$IAMOption
     BigQuery$JobField BigQuery$JobListOption BigQuery$JobOption
     BigQuery$ModelField BigQuery$ModelListOption BigQuery$ModelOption
     BigQuery$ProjectListOption BigQuery$QueryOption BigQuery$QueryResultsOption
     BigQuery$RoutineField BigQuery$RoutineListOption BigQuery$RoutineOption
     BigQuery$TableDataListOption BigQuery$TableField BigQuery$TableListOption
     BigQuery$TableMetadataView BigQuery$TableOption JobStatus$State]))

(def DatasetField-schema
  [:enum
   {:closed true,
    :doc
      "Fields of a BigQuery Dataset resource.\n\n@see <a href=\n    \"https://docs.cloud.google.com/bigquery/docs/reference/rest/v2/datasets#resource:-dataset\">Dataset\n    Resource</a>",
    :gcp/category :nested/enum,
    :gcp/key :gcp.bigquery/BigQuery.DatasetField} "ACCESS" "CREATION_TIME"
   "DATASET_REFERENCE" "DEFAULT_TABLE_EXPIRATION_MS" "DESCRIPTION" "ETAG"
   "FRIENDLY_NAME" "ID" "LABELS" "LAST_MODIFIED_TIME" "LOCATION" "SELF_LINK"])

(def DatasetView-schema
  [:enum
   {:closed true,
    :doc nil,
    :gcp/category :nested/enum,
    :gcp/key :gcp.bigquery/BigQuery.DatasetView} "DATASET_VIEW_UNSPECIFIED"
   "FULL" "METADATA" "ACL"])

(def DatasetUpdateMode-schema
  [:enum
   {:closed true,
    :doc nil,
    :gcp/category :nested/enum,
    :gcp/key :gcp.bigquery/BigQuery.DatasetUpdateMode} "UPDATE_MODE_UNSPECIFIED"
   "UPDATE_FULL" "UPDATE_METADATA" "UPDATE_ACL"])

(def TableField-schema
  [:enum
   {:closed true,
    :doc
      "Fields of a BigQuery Table resource.\n\n@see <a href=\n    \"https://docs.cloud.google.com/bigquery/docs/reference/rest/v2/tables#resource:-table\">Table\n    Resource</a>",
    :gcp/category :nested/enum,
    :gcp/key :gcp.bigquery/BigQuery.TableField} "CREATION_TIME" "DESCRIPTION"
   "ETAG" "EXPIRATION_TIME" "EXTERNAL_DATA_CONFIGURATION" "FRIENDLY_NAME" "ID"
   "LABELS" "LAST_MODIFIED_TIME" "LOCATION" "NUM_BYTES" "NUM_LONG_TERM_BYTES"
   "NUM_ROWS" "SCHEMA" "SELF_LINK" "STREAMING_BUFFER" "TABLE_REFERENCE"
   "TIME_PARTITIONING" "RANGE_PARTITIONING" "TYPE" "VIEW"])

(def TableMetadataView-schema
  [:enum
   {:closed true,
    :doc
      "Metadata of a BigQuery Table.\n\n@see <a\n    href=\"https://docs.cloud.google.com/bigquery/docs/reference/rest/v2/tables/get#tablemetadataview\">TableMetadataView</a>",
    :gcp/category :nested/enum,
    :gcp/key :gcp.bigquery/BigQuery.TableMetadataView} "BASIC" "FULL"
   "STORAGE_STATS" "TABLE_METADATA_VIEW_UNSPECIFIED"])

(def ModelField-schema
  [:enum
   {:closed true,
    :doc
      "Fields of a BigQuery Model resource.\n\n@see <a href=\n    \"https://docs.cloud.google.com/bigquery/docs/reference/rest/v2/models#Model\">Model\n    Resource</a>",
    :gcp/category :nested/enum,
    :gcp/key :gcp.bigquery/BigQuery.ModelField} "CREATION_TIME" "DESCRIPTION"
   "ETAG" "EXPIRATION_TIME" "FRIENDLY_NAME" "LABELS" "LAST_MODIFIED_TIME"
   "LOCATION" "MODEL_REFERENCE" "TRAINING_RUNS" "LABEL_COLUMNS"
   "FEATURE_COLUMNS" "TYPE"])

(def RoutineField-schema
  [:enum
   {:closed true,
    :doc
      "Fields of a BigQuery Routine resource.\n\n@see <a href=\n    \"https://docs.cloud.google.com/bigquery/docs/reference/rest/v2/routines#resource:-routine\">Routine\n    Resource</a>",
    :gcp/category :nested/enum,
    :gcp/key :gcp.bigquery/BigQuery.RoutineField} "ARGUMENTS" "CREATION_TIME"
   "DEFINITION_BODY" "ETAG" "IMPORTED_LIBRARIES" "LANGUAGE" "LAST_MODIFIED_TIME"
   "RETURN_TYPE" "ROUTINE_REFERENCE" "ROUTINE_TYPE"])

(def JobField-schema
  [:enum
   {:closed true,
    :doc
      "Fields of a BigQuery Job resource.\n\n@see <a href=\"https://docs.cloud.google.com/bigquery/docs/reference/rest/v2/Job\">Job\n    Resource</a>",
    :gcp/category :nested/enum,
    :gcp/key :gcp.bigquery/BigQuery.JobField} "CONFIGURATION" "ETAG" "ID"
   "JOB_REFERENCE" "SELF_LINK" "STATISTICS" "STATUS" "USER_EMAIL"])

(do (defn ^BigQuery$DatasetListOption/1 DatasetListOption-Array-from-edn
      [arg]
      (global/strict! :gcp.bigquery/BigQuery.DatasetListOption arg :from-edn)
      (into-array
        BigQuery$DatasetListOption
        (reduce-kv
          (fn [acc k v]
            (case k
              :labelFilter (conj acc (BigQuery$DatasetListOption/labelFilter v))
              :pageSize (conj acc
                              (BigQuery$DatasetListOption/pageSize (long v)))
              :pageToken (conj acc (BigQuery$DatasetListOption/pageToken v))
              :all (if v
                     (clojure.core/conj acc (BigQuery$DatasetListOption/all))
                     acc)
              acc))
          []
          arg)))
    (defn ^BigQuery$DatasetListOption DatasetListOption-from-edn
      [arg]
      (global/strict! :gcp.bigquery/BigQuery.DatasetListOption arg :from-edn)
      (reduce-kv
        (fn [acc k v]
          (case k
            :labelFilter (reduced (BigQuery$DatasetListOption/labelFilter v))
            :pageSize (reduced (BigQuery$DatasetListOption/pageSize (long v)))
            :pageToken (reduced (BigQuery$DatasetListOption/pageToken v))
            :all (if v (reduced (BigQuery$DatasetListOption/all)) acc)
            acc))
        nil
        arg)))

(def DatasetListOption-schema
  [:maybe
   {:closed true,
    :doc "Class for specifying dataset list options.",
    :gcp/category :nested/client-options,
    :gcp/key :gcp.bigquery/BigQuery.DatasetListOption}
   [:map {:closed true}
    [:labelFilter
     {:optional true,
      :doc
        "Returns an option to specify a label filter. @see <a href=\n\"https://docs.cloud.google.com/bigquery/docs/filtering-labels#filtering_datasets_using_labels\">Filtering\nusing labels</a>\n\n@param labelFilter In the form \"labels.key:value\""}
     [:string {:min 1, :gen/max 1}]]
    [:pageSize
     {:optional true,
      :doc
        "Returns an option to specify the maximum number of datasets returned per page."}
     :i64]
    [:pageToken
     {:optional true,
      :doc
        "Returns an option to specify the page token from which to start listing datasets."}
     [:string {:min 1, :gen/max 1}]]
    [:all
     {:optional true,
      :doc "Returns an options to list all datasets, even hidden ones."}
     :boolean]]])

(do (defn ^BigQuery$ProjectListOption/1 ProjectListOption-Array-from-edn
      [arg]
      (global/strict! :gcp.bigquery/BigQuery.ProjectListOption arg :from-edn)
      (into-array
        BigQuery$ProjectListOption
        (reduce-kv
          (fn [acc k v]
            (case k
              :pageSize (conj acc
                              (BigQuery$ProjectListOption/pageSize (long v)))
              :pageToken (conj acc (BigQuery$ProjectListOption/pageToken v))
              acc))
          []
          arg)))
    (defn ^BigQuery$ProjectListOption ProjectListOption-from-edn
      [arg]
      (global/strict! :gcp.bigquery/BigQuery.ProjectListOption arg :from-edn)
      (reduce-kv
        (fn [acc k v]
          (case k
            :pageSize (reduced (BigQuery$ProjectListOption/pageSize (long v)))
            :pageToken (reduced (BigQuery$ProjectListOption/pageToken v))
            acc))
        nil
        arg)))

(def ProjectListOption-schema
  [:maybe
   {:closed true,
    :doc "Class for specifying project list options.",
    :gcp/category :nested/client-options,
    :gcp/key :gcp.bigquery/BigQuery.ProjectListOption}
   [:map {:closed true} [:pageSize {:optional true} :i64]
    [:pageToken {:optional true} [:string {:min 1, :gen/max 1}]]]])

(do
  (defn ^BigQuery$DatasetOption/1 DatasetOption-Array-from-edn
    [arg]
    (global/strict! :gcp.bigquery/BigQuery.DatasetOption arg :from-edn)
    (into-array
      BigQuery$DatasetOption
      (reduce-kv
        (fn [acc k v]
          (case k
            :fields (conj acc
                          (BigQuery$DatasetOption/fields
                            (into-array BigQuery$DatasetField
                                        (mapv BigQuery$DatasetField/valueOf
                                          v))))
            :accessPolicyVersion
              (conj acc (BigQuery$DatasetOption/accessPolicyVersion (int v)))
            :datasetView (conj acc
                               (BigQuery$DatasetOption/datasetView
                                 (BigQuery$DatasetView/valueOf v)))
            :updateMode (conj acc
                              (BigQuery$DatasetOption/updateMode
                                (BigQuery$DatasetUpdateMode/valueOf v)))
            acc))
        []
        arg)))
  (defn ^BigQuery$DatasetOption DatasetOption-from-edn
    [arg]
    (global/strict! :gcp.bigquery/BigQuery.DatasetOption arg :from-edn)
    (reduce-kv
      (fn [acc k v]
        (case k
          :fields (reduced (BigQuery$DatasetOption/fields
                             (into-array BigQuery$DatasetField
                                         (mapv BigQuery$DatasetField/valueOf
                                           v))))
          :accessPolicyVersion
            (reduced (BigQuery$DatasetOption/accessPolicyVersion (int v)))
          :datasetView (reduced (BigQuery$DatasetOption/datasetView
                                  (BigQuery$DatasetView/valueOf v)))
          :updateMode (reduced (BigQuery$DatasetOption/updateMode
                                 (BigQuery$DatasetUpdateMode/valueOf v)))
          acc))
      nil
      arg)))

(def DatasetOption-schema
  [:maybe
   {:closed true,
    :doc "Class for specifying dataset get, create and update options.",
    :gcp/category :nested/client-options,
    :gcp/key :gcp.bigquery/BigQuery.DatasetOption}
   [:map {:closed true}
    [:fields
     {:optional true,
      :doc
        "Returns an option to specify the dataset's fields to be returned by the RPC call. If this\noption is not provided all dataset's fields are returned. {@code DatasetOption.fields} can be\nused to specify only the fields of interest. {@link DatasetInfo#getDatasetId()} is always\nreturned, even if not specified."}
     [:sequential {:min 1, :gen/max 2}
      [:enum {:closed true} "ACCESS" "CREATION_TIME" "DATASET_REFERENCE"
       "DEFAULT_TABLE_EXPIRATION_MS" "DESCRIPTION" "ETAG" "FRIENDLY_NAME" "ID"
       "LABELS" "LAST_MODIFIED_TIME" "LOCATION" "SELF_LINK"]]]
    [:accessPolicyVersion
     {:optional true,
      :doc
        "Returns an option to specify the dataset's access policy version for conditional access. If\nthis option is not provided the field remains unset and conditional access cannot be used.\nValid values are 0, 1, and 3. Requests specifying an invalid value will be rejected. Requests\nfor conditional access policy binding in datasets must specify version 3. Datasets with no\nconditional role bindings in access policy may specify any valid value or leave the field\nunset. This field will be mapped to <a\nhref=\"https://docs.cloud.google.com/iam/docs/allow-policies#versions\">IAM Policy version</a>\nand will be used to fetch the policy from IAM. If unset or if 0 or 1 the value is used for a\ndataset with conditional bindings, access entry with condition will have role string appended\nby 'withcond' string followed by a hash value. Please refer to <a\nhref=\"https://docs.cloud.google.com/iam/docs/troubleshooting-withcond\">Troubleshooting\nwithcond</a> for more details."}
     :i32]
    [:datasetView
     {:optional true,
      :doc
        "Returns an option to specify the view that determines which dataset information is returned.\nBy default, metadata and ACL information are returned."}
     [:enum {:closed true} "DATASET_VIEW_UNSPECIFIED" "FULL" "METADATA" "ACL"]]
    [:updateMode
     {:optional true,
      :doc
        "Returns an option to specify the fields of dataset that update/patch operation is targeting.\nBy default, both metadata and ACL fields are updated."}
     [:enum {:closed true} "UPDATE_MODE_UNSPECIFIED" "UPDATE_FULL"
      "UPDATE_METADATA" "UPDATE_ACL"]]]])

(do (defn
      ^BigQuery$DatasetDeleteOption/1 DatasetDeleteOption-Array-from-edn
      [arg]
      (global/strict! :gcp.bigquery/BigQuery.DatasetDeleteOption arg :from-edn)
      (into-array BigQuery$DatasetDeleteOption
                  (reduce-kv
                    (fn [acc k v]
                      (case k
                        :deleteContents
                          (if v
                            (clojure.core/conj
                              acc
                              (BigQuery$DatasetDeleteOption/deleteContents))
                            acc)
                        acc))
                    []
                    arg)))
    (defn ^BigQuery$DatasetDeleteOption DatasetDeleteOption-from-edn
      [arg]
      (global/strict! :gcp.bigquery/BigQuery.DatasetDeleteOption arg :from-edn)
      (reduce-kv
        (fn [acc k v]
          (case k
            :deleteContents
              (if v (reduced (BigQuery$DatasetDeleteOption/deleteContents)) acc)
            acc))
        nil
        arg)))

(def DatasetDeleteOption-schema
  [:maybe
   {:closed true,
    :doc "Class for specifying dataset delete options.",
    :gcp/category :nested/client-options,
    :gcp/key :gcp.bigquery/BigQuery.DatasetDeleteOption}
   [:map {:closed true}
    [:deleteContents
     {:optional true,
      :doc
        "Returns an option to delete a dataset even if non-empty. If not provided, attempting to\ndelete a non-empty dataset will result in a {@link BigQueryException} being thrown."}
     :boolean]]])

(do (defn ^BigQuery$ModelListOption/1 ModelListOption-Array-from-edn
      [arg]
      (global/strict! :gcp.bigquery/BigQuery.ModelListOption arg :from-edn)
      (into-array
        BigQuery$ModelListOption
        (reduce-kv
          (fn [acc k v]
            (case k
              :pageSize (conj acc (BigQuery$ModelListOption/pageSize (long v)))
              :pageToken (conj acc (BigQuery$ModelListOption/pageToken v))
              acc))
          []
          arg)))
    (defn ^BigQuery$ModelListOption ModelListOption-from-edn
      [arg]
      (global/strict! :gcp.bigquery/BigQuery.ModelListOption arg :from-edn)
      (reduce-kv (fn [acc k v]
                   (case k
                     :pageSize (reduced (BigQuery$ModelListOption/pageSize
                                          (long v)))
                     :pageToken (reduced (BigQuery$ModelListOption/pageToken v))
                     acc))
                 nil
                 arg)))

(def ModelListOption-schema
  [:maybe
   {:closed true,
    :doc "Class for specifying model list options.",
    :gcp/category :nested/client-options,
    :gcp/key :gcp.bigquery/BigQuery.ModelListOption}
   [:map {:closed true}
    [:pageSize
     {:optional true,
      :doc
        "Returns an option to specify the maximum number of models returned per page."}
     :i64]
    [:pageToken
     {:optional true,
      :doc
        "Returns an option to specify the page token from which to start listing models."}
     [:string {:min 1, :gen/max 1}]]]])

(do (defn ^BigQuery$RoutineListOption/1 RoutineListOption-Array-from-edn
      [arg]
      (global/strict! :gcp.bigquery/BigQuery.RoutineListOption arg :from-edn)
      (into-array
        BigQuery$RoutineListOption
        (reduce-kv
          (fn [acc k v]
            (case k
              :pageSize (conj acc
                              (BigQuery$RoutineListOption/pageSize (long v)))
              :pageToken (conj acc (BigQuery$RoutineListOption/pageToken v))
              acc))
          []
          arg)))
    (defn ^BigQuery$RoutineListOption RoutineListOption-from-edn
      [arg]
      (global/strict! :gcp.bigquery/BigQuery.RoutineListOption arg :from-edn)
      (reduce-kv
        (fn [acc k v]
          (case k
            :pageSize (reduced (BigQuery$RoutineListOption/pageSize (long v)))
            :pageToken (reduced (BigQuery$RoutineListOption/pageToken v))
            acc))
        nil
        arg)))

(def RoutineListOption-schema
  [:maybe
   {:closed true,
    :doc "Class for specifying routine list options.",
    :gcp/category :nested/client-options,
    :gcp/key :gcp.bigquery/BigQuery.RoutineListOption}
   [:map {:closed true}
    [:pageSize
     {:optional true,
      :doc
        "Returns an option to specify the maximum number of routines returned per page."}
     :i64]
    [:pageToken
     {:optional true,
      :doc
        "Returns an option to specify the page token from which to start listing routines."}
     [:string {:min 1, :gen/max 1}]]]])

(do (defn ^BigQuery$TableListOption/1 TableListOption-Array-from-edn
      [arg]
      (global/strict! :gcp.bigquery/BigQuery.TableListOption arg :from-edn)
      (into-array
        BigQuery$TableListOption
        (reduce-kv
          (fn [acc k v]
            (case k
              :pageSize (conj acc (BigQuery$TableListOption/pageSize (long v)))
              :pageToken (conj acc (BigQuery$TableListOption/pageToken v))
              acc))
          []
          arg)))
    (defn ^BigQuery$TableListOption TableListOption-from-edn
      [arg]
      (global/strict! :gcp.bigquery/BigQuery.TableListOption arg :from-edn)
      (reduce-kv (fn [acc k v]
                   (case k
                     :pageSize (reduced (BigQuery$TableListOption/pageSize
                                          (long v)))
                     :pageToken (reduced (BigQuery$TableListOption/pageToken v))
                     acc))
                 nil
                 arg)))

(def TableListOption-schema
  [:maybe
   {:closed true,
    :doc "Class for specifying table list options.",
    :gcp/category :nested/client-options,
    :gcp/key :gcp.bigquery/BigQuery.TableListOption}
   [:map {:closed true}
    [:pageSize
     {:optional true,
      :doc
        "Returns an option to specify the maximum number of tables returned per page."}
     :i64]
    [:pageToken
     {:optional true,
      :doc
        "Returns an option to specify the page token from which to start listing tables."}
     [:string {:min 1, :gen/max 1}]]]])

(do
  (defn ^BigQuery$TableOption/1 TableOption-Array-from-edn
    [arg]
    (global/strict! :gcp.bigquery/BigQuery.TableOption arg :from-edn)
    (into-array
      BigQuery$TableOption
      (reduce-kv
        (fn [acc k v]
          (case k
            :fields (conj acc
                          (BigQuery$TableOption/fields
                            (into-array BigQuery$TableField
                                        (mapv BigQuery$TableField/valueOf v))))
            :autodetectSchema (conj acc
                                    (BigQuery$TableOption/autodetectSchema v))
            :tableMetadataView (conj acc
                                     (BigQuery$TableOption/tableMetadataView
                                       (BigQuery$TableMetadataView/valueOf v)))
            acc))
        []
        arg)))
  (defn ^BigQuery$TableOption TableOption-from-edn
    [arg]
    (global/strict! :gcp.bigquery/BigQuery.TableOption arg :from-edn)
    (reduce-kv
      (fn [acc k v]
        (case k
          :fields (reduced (BigQuery$TableOption/fields
                             (into-array BigQuery$TableField
                                         (mapv BigQuery$TableField/valueOf v))))
          :autodetectSchema (reduced (BigQuery$TableOption/autodetectSchema v))
          :tableMetadataView (reduced (BigQuery$TableOption/tableMetadataView
                                        (BigQuery$TableMetadataView/valueOf v)))
          acc))
      nil
      arg)))

(def TableOption-schema
  [:maybe
   {:closed true,
    :doc "Class for specifying table get, create and update options.",
    :gcp/category :nested/client-options,
    :gcp/key :gcp.bigquery/BigQuery.TableOption}
   [:map {:closed true}
    [:fields
     {:optional true,
      :doc
        "Returns an option to specify the table's fields to be returned by the RPC call. If this\noption is not provided all table's fields are returned. {@code TableOption.fields} can be\nused to specify only the fields of interest. {@link TableInfo#getTableId()} and type (which\nis part of {@link com.google.cloud.bigquery.TableInfo#getDefinition()\nTableInfo#getDefinition()}) are always returned, even if not specified."}
     [:sequential {:min 1, :gen/max 2}
      [:enum {:closed true} "CREATION_TIME" "DESCRIPTION" "ETAG"
       "EXPIRATION_TIME" "EXTERNAL_DATA_CONFIGURATION" "FRIENDLY_NAME" "ID"
       "LABELS" "LAST_MODIFIED_TIME" "LOCATION" "NUM_BYTES"
       "NUM_LONG_TERM_BYTES" "NUM_ROWS" "SCHEMA" "SELF_LINK" "STREAMING_BUFFER"
       "TABLE_REFERENCE" "TIME_PARTITIONING" "RANGE_PARTITIONING" "TYPE"
       "VIEW"]]]
    [:autodetectSchema
     {:optional true,
      :doc
        "Returns an option to specify the schema of the table (only applicable for external tables)\nshould be autodetected when updating the table from the underlying source."}
     :boolean]
    [:tableMetadataView
     {:optional true,
      :doc "Returns an option to specify the metadata of the table."}
     [:enum {:closed true} "BASIC" "FULL" "STORAGE_STATS"
      "TABLE_METADATA_VIEW_UNSPECIFIED"]]]])

(do (defn ^BigQuery$IAMOption/1 IAMOption-Array-from-edn
      [arg]
      (global/strict! :gcp.bigquery/BigQuery.IAMOption arg :from-edn)
      (into-array
        BigQuery$IAMOption
        (reduce-kv
          (fn [acc k v]
            (case k
              :requestedPolicyVersion
                (conj acc (BigQuery$IAMOption/requestedPolicyVersion (long v)))
              acc))
          []
          arg)))
    (defn ^BigQuery$IAMOption IAMOption-from-edn
      [arg]
      (global/strict! :gcp.bigquery/BigQuery.IAMOption arg :from-edn)
      (reduce-kv (fn [acc k v]
                   (case k
                     :requestedPolicyVersion
                       (reduced (BigQuery$IAMOption/requestedPolicyVersion
                                  (long v)))
                     acc))
                 nil
                 arg)))

(def IAMOption-schema
  [:maybe
   {:closed true,
    :doc nil,
    :gcp/category :nested/client-options,
    :gcp/key :gcp.bigquery/BigQuery.IAMOption}
   [:map {:closed true} [:requestedPolicyVersion {:optional true} :i64]]])

(do (defn ^BigQuery$ModelOption/1 ModelOption-Array-from-edn
      [arg]
      (global/strict! :gcp.bigquery/BigQuery.ModelOption arg :from-edn)
      (into-array
        BigQuery$ModelOption
        (reduce-kv (fn [acc k v]
                     (case k
                       :fields (conj acc
                                     (BigQuery$ModelOption/fields
                                       (into-array
                                         BigQuery$ModelField
                                         (mapv BigQuery$ModelField/valueOf v))))
                       acc))
                   []
                   arg)))
    (defn ^BigQuery$ModelOption ModelOption-from-edn
      [arg]
      (global/strict! :gcp.bigquery/BigQuery.ModelOption arg :from-edn)
      (reduce-kv (fn [acc k v]
                   (case k
                     :fields (reduced (BigQuery$ModelOption/fields
                                        (into-array
                                          BigQuery$ModelField
                                          (mapv BigQuery$ModelField/valueOf
                                            v))))
                     acc))
                 nil
                 arg)))

(def ModelOption-schema
  [:maybe
   {:closed true,
    :doc "Class for specifying model get, create and update options.",
    :gcp/category :nested/client-options,
    :gcp/key :gcp.bigquery/BigQuery.ModelOption}
   [:map {:closed true}
    [:fields
     {:optional true,
      :doc
        "Returns an option to specify the model's fields to be returned by the RPC call. If this\noption is not provided all model's fields are returned. {@code ModelOption.fields} can be\nused to specify only the fields of interest."}
     [:sequential {:min 1, :gen/max 2}
      [:enum {:closed true} "CREATION_TIME" "DESCRIPTION" "ETAG"
       "EXPIRATION_TIME" "FRIENDLY_NAME" "LABELS" "LAST_MODIFIED_TIME"
       "LOCATION" "MODEL_REFERENCE" "TRAINING_RUNS" "LABEL_COLUMNS"
       "FEATURE_COLUMNS" "TYPE"]]]]])

(do (defn ^BigQuery$RoutineOption/1 RoutineOption-Array-from-edn
      [arg]
      (global/strict! :gcp.bigquery/BigQuery.RoutineOption arg :from-edn)
      (into-array BigQuery$RoutineOption
                  (reduce-kv (fn [acc k v]
                               (case k
                                 :fields
                                   (conj acc
                                         (BigQuery$RoutineOption/fields
                                           (into-array
                                             BigQuery$RoutineField
                                             (mapv BigQuery$RoutineField/valueOf
                                               v))))
                                 acc))
                             []
                             arg)))
    (defn ^BigQuery$RoutineOption RoutineOption-from-edn
      [arg]
      (global/strict! :gcp.bigquery/BigQuery.RoutineOption arg :from-edn)
      (reduce-kv (fn [acc k v]
                   (case k
                     :fields (reduced (BigQuery$RoutineOption/fields
                                        (into-array
                                          BigQuery$RoutineField
                                          (mapv BigQuery$RoutineField/valueOf
                                            v))))
                     acc))
                 nil
                 arg)))

(def RoutineOption-schema
  [:maybe
   {:closed true,
    :doc "Class for specifying routine get, create and update options.",
    :gcp/category :nested/client-options,
    :gcp/key :gcp.bigquery/BigQuery.RoutineOption}
   [:map {:closed true}
    [:fields
     {:optional true,
      :doc
        "Returns an option to specify the routine's fields to be returned by the RPC call. If this\noption is not provided all routine's fields are returned. {@code RoutineOption.fields} can be\nused to specify only the fields of interest."}
     [:sequential {:min 1, :gen/max 2}
      [:enum {:closed true} "ARGUMENTS" "CREATION_TIME" "DEFINITION_BODY" "ETAG"
       "IMPORTED_LIBRARIES" "LANGUAGE" "LAST_MODIFIED_TIME" "RETURN_TYPE"
       "ROUTINE_REFERENCE" "ROUTINE_TYPE"]]]]])

(do (defn
      ^BigQuery$TableDataListOption/1 TableDataListOption-Array-from-edn
      [arg]
      (global/strict! :gcp.bigquery/BigQuery.TableDataListOption arg :from-edn)
      (into-array
        BigQuery$TableDataListOption
        (reduce-kv
          (fn [acc k v]
            (case k
              :pageSize (conj acc
                              (BigQuery$TableDataListOption/pageSize (long v)))
              :pageToken (conj acc (BigQuery$TableDataListOption/pageToken v))
              :startIndex
                (conj acc (BigQuery$TableDataListOption/startIndex (long v)))
              acc))
          []
          arg)))
    (defn ^BigQuery$TableDataListOption TableDataListOption-from-edn
      [arg]
      (global/strict! :gcp.bigquery/BigQuery.TableDataListOption arg :from-edn)
      (reduce-kv
        (fn [acc k v]
          (case k
            :pageSize (reduced (BigQuery$TableDataListOption/pageSize (long v)))
            :pageToken (reduced (BigQuery$TableDataListOption/pageToken v))
            :startIndex (reduced (BigQuery$TableDataListOption/startIndex (long
                                                                            v)))
            acc))
        nil
        arg)))

(def TableDataListOption-schema
  [:maybe
   {:closed true,
    :doc "Class for specifying table data list options.",
    :gcp/category :nested/client-options,
    :gcp/key :gcp.bigquery/BigQuery.TableDataListOption}
   [:map {:closed true}
    [:pageSize
     {:optional true,
      :doc
        "Returns an option to specify the maximum number of rows returned per page."}
     :i64]
    [:pageToken
     {:optional true,
      :doc
        "Returns an option to specify the page token from which to start listing table data."}
     [:string {:min 1, :gen/max 1}]]
    [:startIndex
     {:optional true,
      :doc
        "Returns an option that sets the zero-based index of the row from which to start listing table\ndata."}
     :i64]]])

(do
  (defn ^BigQuery$JobListOption/1 JobListOption-Array-from-edn
    [arg]
    (global/strict! :gcp.bigquery/BigQuery.JobListOption arg :from-edn)
    (into-array
      BigQuery$JobListOption
      (reduce-kv
        (fn [acc k v]
          (case k
            :allUsers (if v
                        (clojure.core/conj acc
                                           (BigQuery$JobListOption/allUsers))
                        acc)
            :stateFilter (conj acc
                               (BigQuery$JobListOption/stateFilter
                                 (into-array JobStatus$State
                                             (mapv JobStatus$State/valueOf v))))
            :minCreationTime
              (conj acc (BigQuery$JobListOption/minCreationTime (long v)))
            :maxCreationTime
              (conj acc (BigQuery$JobListOption/maxCreationTime (long v)))
            :pageSize (conj acc (BigQuery$JobListOption/pageSize (long v)))
            :pageToken (conj acc (BigQuery$JobListOption/pageToken v))
            :parentJobId (conj acc (BigQuery$JobListOption/parentJobId v))
            :fields (conj acc
                          (BigQuery$JobListOption/fields
                            (into-array BigQuery$JobField
                                        (mapv BigQuery$JobField/valueOf v))))
            acc))
        []
        arg)))
  (defn ^BigQuery$JobListOption JobListOption-from-edn
    [arg]
    (global/strict! :gcp.bigquery/BigQuery.JobListOption arg :from-edn)
    (reduce-kv
      (fn [acc k v]
        (case k
          :allUsers (if v (reduced (BigQuery$JobListOption/allUsers)) acc)
          :stateFilter (reduced (BigQuery$JobListOption/stateFilter
                                  (into-array JobStatus$State
                                              (mapv JobStatus$State/valueOf
                                                v))))
          :minCreationTime (reduced (BigQuery$JobListOption/minCreationTime
                                      (long v)))
          :maxCreationTime (reduced (BigQuery$JobListOption/maxCreationTime
                                      (long v)))
          :pageSize (reduced (BigQuery$JobListOption/pageSize (long v)))
          :pageToken (reduced (BigQuery$JobListOption/pageToken v))
          :parentJobId (reduced (BigQuery$JobListOption/parentJobId v))
          :fields (reduced (BigQuery$JobListOption/fields
                             (into-array BigQuery$JobField
                                         (mapv BigQuery$JobField/valueOf v))))
          acc))
      nil
      arg)))

(def JobListOption-schema
  [:maybe
   {:closed true,
    :doc "Class for specifying job list options.",
    :gcp/category :nested/client-options,
    :gcp/key :gcp.bigquery/BigQuery.JobListOption}
   [:map {:closed true}
    [:allUsers
     {:optional true,
      :doc
        "Returns an option to list all jobs, even the ones issued by other users."}
     :boolean]
    [:stateFilter
     {:optional true,
      :doc
        "Returns an option to list only jobs that match the provided state filters."}
     [:sequential {:min 1, :gen/max 2}
      [:enum {:closed true} "PENDING" "RUNNING" "DONE"]]]
    [:minCreationTime
     {:optional true,
      :doc
        "Returns an option to filter out jobs before the given minimum creation time."}
     :i64]
    [:maxCreationTime
     {:optional true,
      :doc
        "Returns an option to filter out jobs after the given maximum creation time."}
     :i64]
    [:pageSize
     {:optional true,
      :doc
        "Returns an option to specify the maximum number of jobs returned per page."}
     :i64]
    [:pageToken
     {:optional true,
      :doc
        "Returns an option to specify the page token from which to start listing jobs."}
     [:string {:min 1, :gen/max 1}]]
    [:parentJobId
     {:optional true,
      :doc
        "Returns an option to list only child job from specify parent job id."}
     [:string {:min 1, :gen/max 1}]]
    [:fields
     {:optional true,
      :doc
        "Returns an option to specify the job's fields to be returned by the RPC call. If this option\nis not provided all job's fields are returned. {@code JobListOption.fields()} can be used to\nspecify only the fields of interest. {@link JobInfo#getJobId()}, {@link\nJobStatus#getState()}, {@link JobStatus#getError()} as well as type-specific configuration\n(e.g. {@link QueryJobConfiguration#getQuery()} for Query Jobs) are always returned, even if\nnot specified. {@link JobField#SELF_LINK} and {@link JobField#ETAG} can not be selected when\nlisting jobs."}
     [:sequential {:min 1, :gen/max 2}
      [:enum {:closed true} "CONFIGURATION" "ETAG" "ID" "JOB_REFERENCE"
       "SELF_LINK" "STATISTICS" "STATUS" "USER_EMAIL"]]]]])

(do
  (defn ^BigQuery$JobOption/1 JobOption-Array-from-edn
    [arg]
    (global/strict! :gcp.bigquery/BigQuery.JobOption arg :from-edn)
    (into-array
      BigQuery$JobOption
      (reduce-kv
        (fn [acc k v]
          (case k
            :fields (conj acc
                          (BigQuery$JobOption/fields
                            (into-array BigQuery$JobField
                                        (mapv BigQuery$JobField/valueOf v))))
            :bigQueryRetryConfig (conj acc
                                       (BigQuery$JobOption/bigQueryRetryConfig
                                         (BigQueryRetryConfig/from-edn v)))
            :retryOptions (conj acc
                                (BigQuery$JobOption/retryOptions
                                  (into-array RetryOption
                                              (mapv cloud/RetryOption-from-edn
                                                v))))
            acc))
        []
        arg)))
  (defn ^BigQuery$JobOption JobOption-from-edn
    [arg]
    (global/strict! :gcp.bigquery/BigQuery.JobOption arg :from-edn)
    (reduce-kv
      (fn [acc k v]
        (case k
          :fields (reduced (BigQuery$JobOption/fields
                             (into-array BigQuery$JobField
                                         (mapv BigQuery$JobField/valueOf v))))
          :bigQueryRetryConfig (reduced (BigQuery$JobOption/bigQueryRetryConfig
                                          (BigQueryRetryConfig/from-edn v)))
          :retryOptions (reduced (BigQuery$JobOption/retryOptions
                                   (into-array RetryOption
                                               (mapv cloud/RetryOption-from-edn
                                                 v))))
          acc))
      nil
      arg)))

(def JobOption-schema
  [:maybe
   {:closed true,
    :doc "Class for specifying job get, create, and query options.",
    :gcp/category :nested/client-options,
    :gcp/key :gcp.bigquery/BigQuery.JobOption}
   [:map {:closed true}
    [:fields
     {:optional true,
      :doc
        "Returns an option to specify the job's fields to be returned by the RPC call. If this option\nis not provided all job's fields are returned. {@code JobOption.fields()} can be used to\nspecify only the fields of interest. {@link JobInfo#getJobId()} as well as type-specific\nconfiguration (e.g. {@link QueryJobConfiguration#getQuery()} for Query Jobs) are always\nreturned, even if not specified."}
     [:sequential {:min 1, :gen/max 2}
      [:enum {:closed true} "CONFIGURATION" "ETAG" "ID" "JOB_REFERENCE"
       "SELF_LINK" "STATISTICS" "STATUS" "USER_EMAIL"]]]
    [:bigQueryRetryConfig
     {:optional true,
      :doc
        "Returns an option to specify the job's BigQuery retry configuration."}
     :gcp.bigquery/BigQueryRetryConfig]
    [:retryOptions
     {:optional true,
      :doc "Returns an option to specify the job's retry options."}
     [:sequential {:min 1, :gen/max 2}
      :gcp.foreign.com.google.cloud/RetryOption]]]])

(do
  (defn ^BigQuery$QueryResultsOption/1 QueryResultsOption-Array-from-edn
    [arg]
    (global/strict! :gcp.bigquery/BigQuery.QueryResultsOption arg :from-edn)
    (into-array
      BigQuery$QueryResultsOption
      (reduce-kv
        (fn [acc k v]
          (case k
            :pageSize (conj acc (BigQuery$QueryResultsOption/pageSize (long v)))
            :pageToken (conj acc (BigQuery$QueryResultsOption/pageToken v))
            :startIndex (conj acc
                              (BigQuery$QueryResultsOption/startIndex (long v)))
            :maxWaitTime
              (conj acc (BigQuery$QueryResultsOption/maxWaitTime (long v)))
            acc))
        []
        arg)))
  (defn ^BigQuery$QueryResultsOption QueryResultsOption-from-edn
    [arg]
    (global/strict! :gcp.bigquery/BigQuery.QueryResultsOption arg :from-edn)
    (reduce-kv
      (fn [acc k v]
        (case k
          :pageSize (reduced (BigQuery$QueryResultsOption/pageSize (long v)))
          :pageToken (reduced (BigQuery$QueryResultsOption/pageToken v))
          :startIndex (reduced (BigQuery$QueryResultsOption/startIndex (long
                                                                         v)))
          :maxWaitTime (reduced (BigQuery$QueryResultsOption/maxWaitTime (long
                                                                           v)))
          acc))
      nil
      arg)))

(def QueryResultsOption-schema
  [:maybe
   {:closed true,
    :doc "Class for specifying query results options.",
    :gcp/category :nested/client-options,
    :gcp/key :gcp.bigquery/BigQuery.QueryResultsOption}
   [:map {:closed true}
    [:pageSize
     {:optional true,
      :doc
        "Returns an option to specify the maximum number of rows returned per page."}
     :i64]
    [:pageToken
     {:optional true,
      :doc
        "Returns an option to specify the page token from which to start getting query results."}
     [:string {:min 1, :gen/max 1}]]
    [:startIndex
     {:optional true,
      :doc
        "Returns an option that sets the zero-based index of the row from which to start getting query\nresults."}
     :i64]
    [:maxWaitTime
     {:optional true,
      :doc
        "Returns an option that sets how long to wait for the query to complete, in milliseconds,\nbefore returning. Default is 10 seconds."}
     :i64]]])

(do (defn ^BigQuery$QueryOption/1 QueryOption-Array-from-edn
      [arg]
      (global/strict! :gcp.bigquery/BigQuery.QueryOption arg :from-edn)
      (into-array BigQuery$QueryOption
                  (reduce-kv
                    (fn [acc k v]
                      (case k
                        :resultsOption (conj acc
                                             (BigQuery$QueryOption/of
                                               (QueryResultsOption-from-edn v)))
                        :waitOption (conj acc
                                          (BigQuery$QueryOption/of
                                            (cloud/RetryOption-from-edn v)))
                        acc))
                    []
                    arg)))
    (defn ^BigQuery$QueryOption QueryOption-from-edn
      [arg]
      (global/strict! :gcp.bigquery/BigQuery.QueryOption arg :from-edn)
      (reduce-kv (fn [acc k v]
                   (case k
                     :resultsOption (reduced (BigQuery$QueryOption/of
                                               (QueryResultsOption-from-edn v)))
                     :waitOption (reduced (BigQuery$QueryOption/of
                                            (cloud/RetryOption-from-edn v)))
                     acc))
                 nil
                 arg)))

(def QueryOption-schema
  [:maybe
   {:closed true,
    :doc nil,
    :gcp/category :nested/client-options,
    :gcp/key :gcp.bigquery/BigQuery.QueryOption}
   [:map {:closed true}
    [:resultsOption {:optional true}
     [:ref :gcp.bigquery/BigQuery.QueryResultsOption]]
    [:waitOption {:optional true} :gcp.foreign.com.google.cloud/RetryOption]]])

(global/include-registry!
  "gcp.bigquery.BigQuery"
  {:gcp.bigquery/BigQuery.DatasetDeleteOption DatasetDeleteOption-schema,
   :gcp.bigquery/BigQuery.DatasetField DatasetField-schema,
   :gcp.bigquery/BigQuery.DatasetListOption DatasetListOption-schema,
   :gcp.bigquery/BigQuery.DatasetOption DatasetOption-schema,
   :gcp.bigquery/BigQuery.DatasetUpdateMode DatasetUpdateMode-schema,
   :gcp.bigquery/BigQuery.DatasetView DatasetView-schema,
   :gcp.bigquery/BigQuery.IAMOption IAMOption-schema,
   :gcp.bigquery/BigQuery.JobField JobField-schema,
   :gcp.bigquery/BigQuery.JobListOption JobListOption-schema,
   :gcp.bigquery/BigQuery.JobOption JobOption-schema,
   :gcp.bigquery/BigQuery.ModelField ModelField-schema,
   :gcp.bigquery/BigQuery.ModelListOption ModelListOption-schema,
   :gcp.bigquery/BigQuery.ModelOption ModelOption-schema,
   :gcp.bigquery/BigQuery.ProjectListOption ProjectListOption-schema,
   :gcp.bigquery/BigQuery.QueryOption QueryOption-schema,
   :gcp.bigquery/BigQuery.QueryResultsOption QueryResultsOption-schema,
   :gcp.bigquery/BigQuery.RoutineField RoutineField-schema,
   :gcp.bigquery/BigQuery.RoutineListOption RoutineListOption-schema,
   :gcp.bigquery/BigQuery.RoutineOption RoutineOption-schema,
   :gcp.bigquery/BigQuery.TableDataListOption TableDataListOption-schema,
   :gcp.bigquery/BigQuery.TableField TableField-schema,
   :gcp.bigquery/BigQuery.TableListOption TableListOption-schema,
   :gcp.bigquery/BigQuery.TableMetadataView TableMetadataView-schema,
   :gcp.bigquery/BigQuery.TableOption TableOption-schema})