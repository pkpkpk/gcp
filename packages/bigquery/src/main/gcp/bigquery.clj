;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.bigquery
  {:gcp.dev/facade-hash "2044930f-6f6a-5733-91a6-6144176d63fe"}
  (:require
   [gcp.bigquery.core :as core]
   [gcp.global :as g]
   [gcp.global.discovery :as discovery]
   [gcp.global.manifest :as manifest]))

(def client core/client)

(defn discover
  "Unified discovery & validation entry point for gcp.bigquery."
  ([] (discovery/discover 'gcp.bigquery))
  ([action & args] (apply discovery/discover 'gcp.bigquery action args)))

(defn build-info
  "Returns build and SDK version metadata for gcp.bigquery."
  []
  (manifest/build-info 'gcp.bigquery))

#!----------------------------------------------------------------------------------------------------------------------
#! DATASETS https://docs.cloud.google.com/bigquery/docs/datasets

(defn create-dataset
  "Creates a new BigQuery dataset.

Semantics: Sync/Blocking · Create/Write

Preferred:
  (gcp.bigquery/create-dataset \"my_dataset\")
  (gcp.bigquery/create-dataset {:datasetId {:dataset \"my_dataset\"} :location \"US\"})

Pitfalls:
  - Map keys are camelCase (:datasetId, :location, :defaultTableExpirationMs).

Arities:
  1 arg:
    (gcp.bigquery/create-dataset <cmd>)
    (gcp.bigquery/create-dataset <dataset>)
  2 args:
    (gcp.bigquery/create-dataset <dataset> <opts>)
    (gcp.bigquery/create-dataset <client> <dataset>)
  3 args:
    (gcp.bigquery/create-dataset <client> <dataset> <opts>)

Parameters:
  <client>  :gcp.bigquery/client — A BigQuery client instance, BigQueryOptions map/instance, or nil for the default client.
  <cmd>     :gcp.bigquery/DatasetCreate — {:bigquery :gcp.bigquery/client (opt), :datasetInfo :gcp.bigquery/DatasetInfo (req), :opts :gcp.bigquery/BigQuery.DatasetOption (opt)}
  <dataset> :gcp.bigquery/dataset — A DatasetId (map or instance), or a map containing :datasetId.
  <opts>    :gcp.bigquery/BigQuery.DatasetOption — Class for specifying dataset get, create and update options.
              :accessPolicyVersion :int (opt) — Returns an option to specify the dataset's access policy version for conditional access.
              :datasetView         enum \"DATASET_VIEW_UNSPECIFIED\" | \"FULL\" | \"METADATA\" | \"ACL\" (opt) — Returns an option to specify the view that determines which dataset information is returned.
              :fields              [:sequential [\"ACCESS\" \"CREATION_TIME\" \"DATASET_REFERENCE\" \"DEFAULT_TABLE_EXPIRATION_MS\" \"DESCRIPTION\" \"ETAG\" \"FRIENDLY_NAME\" \"ID\" \"LABELS\" \"LAST_MODIFIED_TIME\" \"LOCATION\" \"SELF_LINK\"]] (opt) — Returns an option to specify the dataset's fields to be returned by the RPC call.
              :updateMode          enum \"UPDATE_MODE_UNSPECIFIED\" | \"UPDATE_FULL\" | \"UPDATE_METADATA\" | \"UPDATE_ACL\" (opt) — Returns an option to specify the fields of dataset that update/patch operation is targeting.

Returns:
  :gcp.bigquery/DatasetInfo.

Examples:
  ;; Create a new dataset with default settings
  (gcp.bigquery/create-dataset {:datasetInfo {:datasetId \"my_dataset\"}})
  ;; Create a dataset using a specific client and options
  (gcp.bigquery/create-dataset client {:datasetId \"my_dataset\"} {:datasetView \"FULL\"})

See Also:
  Validate:     (gcp.bigquery/discover :validate 'create-dataset [...])
  Schemas:      (gcp.bigquery/discover :schema :gcp.bigquery/BigQuery.DatasetOption {:depth 2})
                (gcp.bigquery/discover :schema :gcp.bigquery/DatasetCreate {:depth 2})
                (gcp.bigquery/discover :schema :gcp.bigquery/DatasetInfo {:depth 2})
                (gcp.bigquery/discover :schema :gcp.bigquery/client {:depth 2})
                (gcp.bigquery/discover :schema :gcp.bigquery/dataset {:depth 2})
                (gcp.global/get-schema :gcp.bigquery/DatasetCreate)
                (gcp.global/explain :gcp.bigquery/DatasetCreate <args>)
  Related ops:  get-dataset, update-dataset, list-datasets
  Dev Knowledge API (if gcp/developer-knowledge is on classpath):
                (gcp.developer-knowledge/search-document-chunks
                  {:query \"create-dataset\"
                   :filter \"uri = \\\"https://docs.cloud.google.com/bigquery/*\\\"\"})
  Docs:         https://docs.cloud.google.com/bigquery/docs/datasets
                https://docs.cloud.google.com/bigquery/docs/reference/rest/v2/datasets/insert"
  {:gcp/cmd :gcp.bigquery/DatasetCreate}
  ([cmd]
   (g/check-return! (:returns core/DatasetCreate-command)
                    (core/execute! (core/->DatasetCreate [cmd]))))
  ([dataset opts]
   (g/check-return! (:returns core/DatasetCreate-command)
                    (core/execute! (core/->DatasetCreate [dataset opts]))))
  ([client dataset opts]
   (g/check-return! (:returns core/DatasetCreate-command)
                    (core/execute! (core/->DatasetCreate [client dataset opts])))))

(defn ^boolean delete-dataset
  "Deletes a BigQuery dataset; returns true if deleted, false if not found.

Semantics: Sync/Blocking · Destructive

Preferred:
  (gcp.bigquery/delete-dataset \"my_dataset\")
  (gcp.bigquery/delete-dataset \"my_dataset\" {:deleteContents true})

Pitfalls:
  - Pass {:deleteContents true} in :opts to delete non-empty datasets.
  - Destructive operation — deleted datasets cannot be recovered directly.

Arities:
  1 arg:
    (gcp.bigquery/delete-dataset <cmd>)
    (gcp.bigquery/delete-dataset <dataset>)
  2 args:
    (gcp.bigquery/delete-dataset <dataset> <opts>)
    (gcp.bigquery/delete-dataset <client> <dataset>)
  3 args:
    (gcp.bigquery/delete-dataset <client> <dataset> <opts>)

Parameters:
  <client>  :gcp.bigquery/client — A BigQuery client instance, BigQueryOptions map/instance, or nil for the default client.
  <cmd>     :gcp.bigquery/DatasetDelete — {:bigquery :gcp.bigquery/client (opt), :datasetId :gcp.bigquery/DatasetId (req), :opts :gcp.bigquery/BigQuery.DatasetDeleteOption (opt)}
  <dataset> :gcp.bigquery/dataset — A DatasetId (map or instance), or a map containing :datasetId.
  <opts>    :gcp.bigquery/BigQuery.DatasetDeleteOption — Class for specifying dataset delete options.
              :deleteContents :boolean (opt) — Returns an option to delete a dataset even if non-empty.

Returns:
  :boolean.

Examples:
  (gcp.bigquery/delete-dataset \"my_dataset\")
  ;; => true
  (gcp.bigquery/delete-dataset {:datasetId \"my_dataset\" :project \"my_project\"} {:deleteContents true})
  ;; => true

See Also:
  Validate:     (gcp.bigquery/discover :validate 'delete-dataset [...])
  Schemas:      (gcp.bigquery/discover :schema :gcp.bigquery/BigQuery.DatasetDeleteOption {:depth 2})
                (gcp.bigquery/discover :schema :gcp.bigquery/DatasetDelete {:depth 2})
                (gcp.bigquery/discover :schema :gcp.bigquery/client {:depth 2})
                (gcp.bigquery/discover :schema :gcp.bigquery/dataset {:depth 2})
                (gcp.global/get-schema :gcp.bigquery/DatasetDelete)
                (gcp.global/explain :gcp.bigquery/DatasetDelete <args>)
  Related ops:  get-dataset, list-datasets
  Dev Knowledge API (if gcp/developer-knowledge is on classpath):
                (gcp.developer-knowledge/search-document-chunks
                  {:query \"delete-dataset\"
                   :filter \"uri = \\\"https://docs.cloud.google.com/bigquery/*\\\"\"})
  Docs:         https://docs.cloud.google.com/bigquery/docs/managing-datasets
                https://docs.cloud.google.com/bigquery/docs/reference/rest/v2/datasets/delete"
  {:gcp/cmd :gcp.bigquery/DatasetDelete}
  ([cmd]
   (g/check-return! (:returns core/DatasetDelete-command)
                    (core/execute! (core/->DatasetDelete [cmd]))))
  ([dataset opts]
   (g/check-return! (:returns core/DatasetDelete-command)
                    (core/execute! (core/->DatasetDelete [dataset opts]))))
  ([client dataset opts]
   (g/check-return! (:returns core/DatasetDelete-command)
                    (core/execute! (core/->DatasetDelete [client dataset opts])))))

(defn get-dataset
  "Fetches metadata for a BigQuery dataset, or nil if absent.

Semantics: Sync/Blocking · Read-only

Preferred:
  (gcp.bigquery/get-dataset \"my_dataset\")
  (gcp.bigquery/get-dataset {:datasetId {:project \"my_project\" :dataset \"my_dataset\"}})

Pitfalls:
  - Returns nil when the dataset does not exist (does not throw 404).
  - Map keys are camelCase (:datasetId, :projectId).

Arities:
  1 arg:
    (gcp.bigquery/get-dataset <cmd>)
    (gcp.bigquery/get-dataset <dataset>)
  2 args:
    (gcp.bigquery/get-dataset <dataset> <opts>)
    (gcp.bigquery/get-dataset <client> <dataset>)
  3 args:
    (gcp.bigquery/get-dataset <client> <dataset> <opts>)

Parameters:
  <client>  :gcp.bigquery/client — A BigQuery client instance, BigQueryOptions map/instance, or nil for the default client.
  <cmd>     :gcp.bigquery/DatasetGet — {:bigquery :gcp.bigquery/client (opt), :datasetId :gcp.bigquery/DatasetId (req), :opts :gcp.bigquery/BigQuery.DatasetOption (opt)}
  <dataset> :gcp.bigquery/dataset — A DatasetId (map or instance), or a map containing :datasetId.
  <opts>    :gcp.bigquery/BigQuery.DatasetOption — Class for specifying dataset get, create and update options.
              :accessPolicyVersion :int (opt) — Returns an option to specify the dataset's access policy version for conditional access.
              :datasetView         enum \"DATASET_VIEW_UNSPECIFIED\" | \"FULL\" | \"METADATA\" | \"ACL\" (opt) — Returns an option to specify the view that determines which dataset information is returned.
              :fields              [:sequential [\"ACCESS\" \"CREATION_TIME\" \"DATASET_REFERENCE\" \"DEFAULT_TABLE_EXPIRATION_MS\" \"DESCRIPTION\" \"ETAG\" \"FRIENDLY_NAME\" \"ID\" \"LABELS\" \"LAST_MODIFIED_TIME\" \"LOCATION\" \"SELF_LINK\"]] (opt) — Returns an option to specify the dataset's fields to be returned by the RPC call.
              :updateMode          enum \"UPDATE_MODE_UNSPECIFIED\" | \"UPDATE_FULL\" | \"UPDATE_METADATA\" | \"UPDATE_ACL\" (opt) — Returns an option to specify the fields of dataset that update/patch operation is targeting.

Returns:
  :gcp.bigquery/DatasetInfo or nil.

Examples:
  ;; Get a dataset by ID string
  (gcp.bigquery/get-dataset {:datasetId \"my_dataset_name\"})
  ;; => #object[com.google.cloud.bigquery.Dataset ...]

See Also:
  Validate:     (gcp.bigquery/discover :validate 'get-dataset [...])
  Schemas:      (gcp.bigquery/discover :schema :gcp.bigquery/BigQuery.DatasetOption {:depth 2})
                (gcp.bigquery/discover :schema :gcp.bigquery/DatasetGet {:depth 2})
                (gcp.bigquery/discover :schema :gcp.bigquery/DatasetInfo {:depth 2})
                (gcp.bigquery/discover :schema :gcp.bigquery/client {:depth 2})
                (gcp.bigquery/discover :schema :gcp.bigquery/dataset {:depth 2})
                (gcp.global/get-schema :gcp.bigquery/DatasetGet)
                (gcp.global/explain :gcp.bigquery/DatasetGet <args>)
  Related ops:  list-datasets, create-dataset, update-dataset, delete-dataset
  Dev Knowledge API (if gcp/developer-knowledge is on classpath):
                (gcp.developer-knowledge/search-document-chunks
                  {:query \"get-dataset\"
                   :filter \"uri = \\\"https://docs.cloud.google.com/bigquery/*\\\"\"})
  Docs:         https://docs.cloud.google.com/bigquery/docs/datasets
                https://docs.cloud.google.com/bigquery/docs/reference/rest/v2/datasets/get"
  {:gcp/cmd :gcp.bigquery/DatasetGet}
  ([cmd]
   (g/check-return! (:returns core/DatasetGet-command)
                    (core/execute! (core/->DatasetGet [cmd]))))
  ([dataset opts]
   (g/check-return! (:returns core/DatasetGet-command)
                    (core/execute! (core/->DatasetGet [dataset opts]))))
  ([client dataset opts]
   (g/check-return! (:returns core/DatasetGet-command)
                    (core/execute! (core/->DatasetGet [client dataset opts])))))

(defn list-datasets
  "Returns a lazy sequence of datasets in a project.

Semantics: Lazy seq · Read-only

Preferred:
  (gcp.bigquery/list-datasets)
  (gcp.bigquery/list-datasets \"my_project\" {:all true :pageSize 50})

Pitfalls:
  - Returns a lazy paginated sequence; use (take n ...) to bound API calls.
  - Map keys in :opts are camelCase (:pageSize, :all, :filter).

Arities:
  0 args:
    (gcp.bigquery/list-datasets)
  1 arg:
    (gcp.bigquery/list-datasets <cmd>)
    (gcp.bigquery/list-datasets <projectId>)
    (gcp.bigquery/list-datasets <opts>)
    (gcp.bigquery/list-datasets <client>)
  2 args:
    (gcp.bigquery/list-datasets <projectId> <opts>)
    (gcp.bigquery/list-datasets <client> <projectId>)
    (gcp.bigquery/list-datasets <client> <opts>)
  3 args:
    (gcp.bigquery/list-datasets <client> <projectId> <opts>)

Parameters:
  <client>    :gcp.bigquery/client — A BigQuery client instance, BigQueryOptions map/instance, or nil for the default client.
  <cmd>       :gcp.bigquery/DatasetList — {:bigquery :gcp.bigquery/client (opt), :opts :gcp.bigquery/BigQuery.DatasetListOption (opt), :projectId :string (opt)}
  <opts>      :gcp.bigquery/BigQuery.DatasetListOption — Class for specifying dataset list options.
                :all         :boolean (opt) — Returns an options to list all datasets, even hidden ones.
                :labelFilter :string (opt) — Returns an option to specify a label filter.
                :pageSize    :int (opt) — Returns an option to specify the maximum number of datasets returned per page.
                :pageToken   :string (opt) — Returns an option to specify the page token from which to start listing datasets.
  <projectId> :string

Returns:
  lazy-seq of :gcp.bigquery/DatasetInfo.

Examples:
  ;; List datasets in a specified project with a page size option
  (gcp.bigquery/list-datasets \"my-project-id\" {:pageSize 100})

See Also:
  Validate:     (gcp.bigquery/discover :validate 'list-datasets [...])
  Schemas:      (gcp.bigquery/discover :schema :gcp.bigquery/BigQuery.DatasetListOption {:depth 2})
                (gcp.bigquery/discover :schema :gcp.bigquery/DatasetInfo {:depth 2})
                (gcp.bigquery/discover :schema :gcp.bigquery/DatasetList {:depth 2})
                (gcp.bigquery/discover :schema :gcp.bigquery/client {:depth 2})
                (gcp.global/get-schema :gcp.bigquery/DatasetList)
                (gcp.global/explain :gcp.bigquery/DatasetList <args>)
  Related ops:  get-dataset, create-dataset, delete-dataset
  Dev Knowledge API (if gcp/developer-knowledge is on classpath):
                (gcp.developer-knowledge/search-document-chunks
                  {:query \"list-datasets\"
                   :filter \"uri = \\\"https://docs.cloud.google.com/bigquery/*\\\"\"})
  Keywords:     \"BigQuery list datasets\", \"datasets.list\"
  Docs:         https://docs.cloud.google.com/bigquery/docs/listing-datasets
                https://docs.cloud.google.com/bigquery/docs/reference/rest/v2/datasets/list"
  {:gcp/cmd :gcp.bigquery/DatasetList}
  ([]
   (g/check-return! (:returns core/DatasetList-command)
                    (core/execute! (core/->DatasetList []))))
  ([cmd]
   (g/check-return! (:returns core/DatasetList-command)
                    (core/execute! (core/->DatasetList [cmd]))))
  ([projectId opts]
   (g/check-return! (:returns core/DatasetList-command)
                    (core/execute! (core/->DatasetList [projectId opts]))))
  ([client projectId opts]
   (g/check-return! (:returns core/DatasetList-command)
                    (core/execute! (core/->DatasetList [client projectId opts])))))

(defn update-dataset
  "Updates metadata on an existing BigQuery dataset.

Semantics: Sync/Blocking · Update/Mutate

Preferred:
  (gcp.bigquery/update-dataset {:datasetInfo {:datasetId {:dataset \"my_dataset_name\"} :description \"new_description\"}})
  (gcp.bigquery/update-dataset {:datasetId {:dataset \"my_dataset_name\"}} {:updateMode \"UPDATE_METADATA\"})

Pitfalls:
  - Map keys are camelCase (:datasetId, :friendlyName, :labels).

Arities:
  1 arg:
    (gcp.bigquery/update-dataset <cmd>)
    (gcp.bigquery/update-dataset <datasetInfo>)
  2 args:
    (gcp.bigquery/update-dataset <datasetInfo> <opts>)
    (gcp.bigquery/update-dataset <client> <datasetInfo>)
  3 args:
    (gcp.bigquery/update-dataset <client> <datasetInfo> <opts>)

Parameters:
  <client>      :gcp.bigquery/client — A BigQuery client instance, BigQueryOptions map/instance, or nil for the default client.
  <cmd>         :gcp.bigquery/DatasetUpdate — {:bigquery :gcp.bigquery/client (opt), :datasetInfo :gcp.bigquery/DatasetInfo (req), :opts :gcp.bigquery/BigQuery.DatasetOption (opt)}
  <datasetInfo> :gcp.bigquery/DatasetInfo — Google BigQuery Dataset information.
  <opts>        :gcp.bigquery/BigQuery.DatasetOption — Class for specifying dataset get, create and update options.
                  :accessPolicyVersion :int (opt) — Returns an option to specify the dataset's access policy version for conditional access.
                  :datasetView         enum \"DATASET_VIEW_UNSPECIFIED\" | \"FULL\" | \"METADATA\" | \"ACL\" (opt) — Returns an option to specify the view that determines which dataset information is returned.
                  :fields              [:sequential [\"ACCESS\" \"CREATION_TIME\" \"DATASET_REFERENCE\" \"DEFAULT_TABLE_EXPIRATION_MS\" \"DESCRIPTION\" \"ETAG\" \"FRIENDLY_NAME\" \"ID\" \"LABELS\" \"LAST_MODIFIED_TIME\" \"LOCATION\" \"SELF_LINK\"]] (opt) — Returns an option to specify the dataset's fields to be returned by the RPC call.
                  :updateMode          enum \"UPDATE_MODE_UNSPECIFIED\" | \"UPDATE_FULL\" | \"UPDATE_METADATA\" | \"UPDATE_ACL\" (opt) — Returns an option to specify the fields of dataset that update/patch operation is targeting.

Returns:
  :gcp.bigquery/DatasetInfo.

Examples:
  (let [dataset-info {:datasetId {:dataset \"my_dataset_name\"} :description \"new_description\"}]
      (gcp.bigquery/update-dataset dataset-info))
    ;; => #object[com.google.cloud.bigquery.Dataset ...]

See Also:
  Validate:     (gcp.bigquery/discover :validate 'update-dataset [...])
  Schemas:      (gcp.bigquery/discover :schema :gcp.bigquery/BigQuery.DatasetOption {:depth 2})
                (gcp.bigquery/discover :schema :gcp.bigquery/DatasetInfo {:depth 2})
                (gcp.bigquery/discover :schema :gcp.bigquery/DatasetUpdate {:depth 2})
                (gcp.bigquery/discover :schema :gcp.bigquery/client {:depth 2})
                (gcp.global/get-schema :gcp.bigquery/DatasetUpdate)
                (gcp.global/explain :gcp.bigquery/DatasetUpdate <args>)
  Related ops:  get-dataset, create-dataset
  Dev Knowledge API (if gcp/developer-knowledge is on classpath):
                (gcp.developer-knowledge/search-document-chunks
                  {:query \"update-dataset\"
                   :filter \"uri = \\\"https://docs.cloud.google.com/bigquery/*\\\"\"})
  Docs:         https://docs.cloud.google.com/bigquery/docs/managing-datasets
                https://docs.cloud.google.com/bigquery/docs/reference/rest/v2/datasets/patch"
  {:gcp/cmd :gcp.bigquery/DatasetUpdate}
  ([cmd]
   (g/check-return! (:returns core/DatasetUpdate-command)
                    (core/execute! (core/->DatasetUpdate [cmd]))))
  ([datasetInfo opts]
   (g/check-return! (:returns core/DatasetUpdate-command)
                    (core/execute! (core/->DatasetUpdate [datasetInfo opts]))))
  ([client datasetInfo opts]
   (g/check-return! (:returns core/DatasetUpdate-command)
                    (core/execute! (core/->DatasetUpdate [client datasetInfo opts])))))

#!----------------------------------------------------------------------------------------------------------------------
#! TABLES https://docs.cloud.google.com/bigquery/docs/tables

(defn create-table
  "Creates a new BigQuery table.

Semantics: Sync/Blocking · Create/Write

Preferred:
  (gcp.bigquery/create-table {:tableInfo {:tableId {:dataset \"my_dataset\" :table \"my_table\"} :definition {:type \"TABLE\" :schema {:fields [{:name \"id\" :type \"STRING\"}]}}}})
  (gcp.bigquery/create-table {:tableId {:dataset \"my_dataset\" :table \"my_table\"} :definition {:type \"TABLE\" :schema {:fields [{:name \"id\" :type \"STRING\"}]}}} {:tableMetadataView \"FULL\"})

Pitfalls:
  - Include :type discriminator inside :tableDefinition (e.g. \"TABLE\", \"VIEW\", \"EXTERNAL\").
  - Map keys are camelCase (:tableId, :tableDefinition, :timePartitioning).

Arities:
  1 arg:
    (gcp.bigquery/create-table <cmd>)
    (gcp.bigquery/create-table <tableInfo>)
  2 args:
    (gcp.bigquery/create-table <client> <tableInfo>)
    (gcp.bigquery/create-table <tableInfo> <opts>)
  3 args:
    (gcp.bigquery/create-table <client> <tableInfo> <opts>)

Parameters:
  <client>    :gcp.bigquery/client — A BigQuery client instance, BigQueryOptions map/instance, or nil for the default client.
  <cmd>       :gcp.bigquery/TableCreate — {:bigquery :gcp.bigquery/client (opt), :opts :gcp.bigquery/BigQuery.TableOption (opt), :tableInfo :gcp.bigquery/TableInfo (req)}
  <opts>      :gcp.bigquery/BigQuery.TableOption — Class for specifying table get, create and update options.
                :autodetectSchema  :boolean (opt) — Returns an option to specify the schema of the table (only applicable for external tables) should be autodetected when updating the table from the underlying source.
                :fields            [:sequential [\"CREATION_TIME\" \"DESCRIPTION\" \"ETAG\" \"EXPIRATION_TIME\" \"EXTERNAL_DATA_CONFIGURATION\" \"FRIENDLY_NAME\" \"ID\" \"LABELS\" \"LAST_MODIFIED_TIME\" \"LOCATION\" \"NUM_BYTES\" \"NUM_LONG_TERM_BYTES\" \"NUM_ROWS\" \"SCHEMA\" \"SELF_LINK\" \"STREAMING_BUFFER\" \"TABLE_REFERENCE\" \"TIME_PARTITIONING\" \"RANGE_PARTITIONING\" \"TYPE\" \"VIEW\"]] (opt) — Returns an option to specify the table's fields to be returned by the RPC call.
                :tableMetadataView enum \"BASIC\" | \"FULL\" | \"STORAGE_STATS\" | \"TABLE_METADATA_VIEW_UNSPECIFIED\" (opt) — Returns an option to specify the metadata of the table.
  <tableInfo> :gcp.bigquery/TableInfo — Google BigQuery table information.

Returns:
  :gcp.bigquery/TableInfo.

Examples:
  ;; Create a standard BigQuery table with a schema using a command map
  (gcp.bigquery/create-table
    {:tableInfo
     {:tableId {:dataset \"my_dataset\" :table \"my_table\"}
      :definition
      {:type \"TABLE\"
       :schema {:fields [{:name \"id\" :type \"STRING\"}]}}}})
  ;; => com.google.cloud.bigquery.Table instance

See Also:
  Validate:     (gcp.bigquery/discover :validate 'create-table [...])
  Schemas:      (gcp.bigquery/discover :schema :gcp.bigquery/BigQuery.TableOption {:depth 2})
                (gcp.bigquery/discover :schema :gcp.bigquery/TableCreate {:depth 2})
                (gcp.bigquery/discover :schema :gcp.bigquery/TableInfo {:depth 2})
                (gcp.bigquery/discover :schema :gcp.bigquery/client {:depth 2})
                (gcp.global/get-schema :gcp.bigquery/TableCreate)
                (gcp.global/explain :gcp.bigquery/TableCreate <args>)
  Related ops:  get-table, update-table, list-tables
  Dev Knowledge API (if gcp/developer-knowledge is on classpath):
                (gcp.developer-knowledge/search-document-chunks
                  {:query \"create-table\"
                   :filter \"uri = \\\"https://docs.cloud.google.com/bigquery/*\\\"\"})
  Keywords:     \"BigQuery TableDefinition\", \"tables.insert schema\"
  Docs:         https://docs.cloud.google.com/bigquery/docs/tables
                https://docs.cloud.google.com/bigquery/docs/reference/rest/v2/tables/insert"
  {:gcp/cmd :gcp.bigquery/TableCreate}
  ([cmd]
   (g/check-return! (:returns core/TableCreate-command)
                    (core/execute! (core/->TableCreate [cmd]))))
  ([client tableInfo]
   (g/check-return! (:returns core/TableCreate-command)
                    (core/execute! (core/->TableCreate [client tableInfo]))))
  ([client tableInfo opts]
   (g/check-return! (:returns core/TableCreate-command)
                    (core/execute! (core/->TableCreate [client tableInfo opts])))))

(defn ^boolean delete-table
  "Deletes a BigQuery table; returns true if deleted, false if not found.

Semantics: Sync/Blocking · Destructive

Preferred:
  (gcp.bigquery/delete-table \"my_dataset\" \"my_table\")

Pitfalls:
  - Destructive operation.

Arities:
  1 arg:
    (gcp.bigquery/delete-table <cmd>)
    (gcp.bigquery/delete-table <table:table>)
  2 args:
    (gcp.bigquery/delete-table <client> <table:table>)
    (gcp.bigquery/delete-table <dataset> <table>)
  3 args:
    (gcp.bigquery/delete-table <client> <dataset> <table>)
    (gcp.bigquery/delete-table <project> <dataset> <table>)
  4 args:
    (gcp.bigquery/delete-table <client> <project> <dataset> <table>)

Parameters:
  <client>  :gcp.bigquery/client — A BigQuery client instance, BigQueryOptions map/instance, or nil for the default client.
  <cmd>     :gcp.bigquery/TableDelete — {:bigquery :gcp.bigquery/client (opt), :tableId :gcp.bigquery/TableId (req)}
  <dataset> :non-empty-string — Non-empty string.
  <project> :non-empty-string — Non-empty string.
  <table>   :non-empty-string — Non-empty string.
            (in branches marked <table:table>: :gcp.bigquery/table — A TableId (map or instance), or a map containing :tableId.)

Returns:
  :boolean.

Examples:
  ;; Delete a table by dataset and table name
  (gcp.bigquery/delete-table \"my_dataset\" \"my_table\")
  ;; => true
  ;; Delete a table using a command map with explicit client options
  (gcp.bigquery/delete-table {:bigquery nil :tableId {:project \"my-project\" :dataset \"my-dataset\" :table \"my_table\"}})
  ;; => false

See Also:
  Validate:     (gcp.bigquery/discover :validate 'delete-table [...])
  Schemas:      (gcp.bigquery/discover :schema :gcp.bigquery/TableDelete {:depth 2})
                (gcp.bigquery/discover :schema :gcp.bigquery/client {:depth 2})
                (gcp.bigquery/discover :schema :gcp.bigquery/table {:depth 2})
                (gcp.global/get-schema :gcp.bigquery/TableDelete)
                (gcp.global/explain :gcp.bigquery/TableDelete <args>)
  Related ops:  get-table, list-tables
  Dev Knowledge API (if gcp/developer-knowledge is on classpath):
                (gcp.developer-knowledge/search-document-chunks
                  {:query \"delete-table\"
                   :filter \"uri = \\\"https://docs.cloud.google.com/bigquery/*\\\"\"})
  Docs:         https://docs.cloud.google.com/bigquery/docs/managing-tables
                https://docs.cloud.google.com/bigquery/docs/reference/rest/v2/tables/delete"
  {:gcp/cmd :gcp.bigquery/TableDelete}
  ([cmd]
   (g/check-return! (:returns core/TableDelete-command)
                    (core/execute! (core/->TableDelete [cmd]))))
  ([client table]
   (g/check-return! (:returns core/TableDelete-command)
                    (core/execute! (core/->TableDelete [client table]))))
  ([client dataset table]
   (g/check-return! (:returns core/TableDelete-command)
                    (core/execute! (core/->TableDelete [client dataset table]))))
  ([client project dataset table]
   (g/check-return! (:returns core/TableDelete-command)
                    (core/execute! (core/->TableDelete [client project dataset table])))))

(defn get-table
  "Fetches metadata for a BigQuery table, or nil if absent.

Semantics: Sync/Blocking · Read-only

Preferred:
  (gcp.bigquery/get-table \"my_dataset\" \"my_table\")
  (gcp.bigquery/get-table {:tableId {:project \"my_project\" :dataset \"my_dataset\" :table \"my_table\"}})

Pitfalls:
  - Returns nil when the table does not exist (does not throw 404).
  - Map keys are camelCase (:tableId, :datasetId), not kebab-case.

Arities:
  1 arg:
    (gcp.bigquery/get-table <cmd>)
    (gcp.bigquery/get-table <table:table>)
  2 args:
    (gcp.bigquery/get-table <dataset:dataset> <table>)
    (gcp.bigquery/get-table <table:table> <opts>)
    (gcp.bigquery/get-table <client> <table:table>)
  3 args:
    (gcp.bigquery/get-table <project> <dataset> <table>)
    (gcp.bigquery/get-table <dataset> <table> <opts>)
    (gcp.bigquery/get-table <client> <dataset> <table>)
    (gcp.bigquery/get-table <client> <table:table> <opts>)
  4 args:
    (gcp.bigquery/get-table <project> <dataset> <table> <opts>)
    (gcp.bigquery/get-table <client> <project> <dataset> <table>)
    (gcp.bigquery/get-table <client> <dataset> <table> <opts>)
  5 args:
    (gcp.bigquery/get-table <client> <project> <dataset> <table> <opts>)

Parameters:
  <client>  :gcp.bigquery/client — A BigQuery client instance, BigQueryOptions map/instance, or nil for the default client.
  <cmd>     :gcp.bigquery/TableGet — {:bigquery :gcp.bigquery/client (opt), :opts :gcp.bigquery/BigQuery.TableOption (opt), :tableId :gcp.bigquery/TableId (req)}
  <dataset> :non-empty-string — Non-empty string.
            (in branches marked <dataset:dataset>: :gcp.bigquery/dataset — A DatasetId (map or instance), or a map containing :datasetId.)
  <opts>    :gcp.bigquery/BigQuery.TableOption — Class for specifying table get, create and update options.
              :autodetectSchema  :boolean (opt) — Returns an option to specify the schema of the table (only applicable for external tables) should be autodetected when updating the table from the underlying source.
              :fields            [:sequential [\"CREATION_TIME\" \"DESCRIPTION\" \"ETAG\" \"EXPIRATION_TIME\" \"EXTERNAL_DATA_CONFIGURATION\" \"FRIENDLY_NAME\" \"ID\" \"LABELS\" \"LAST_MODIFIED_TIME\" \"LOCATION\" \"NUM_BYTES\" \"NUM_LONG_TERM_BYTES\" \"NUM_ROWS\" \"SCHEMA\" \"SELF_LINK\" \"STREAMING_BUFFER\" \"TABLE_REFERENCE\" \"TIME_PARTITIONING\" \"RANGE_PARTITIONING\" \"TYPE\" \"VIEW\"]] (opt) — Returns an option to specify the table's fields to be returned by the RPC call.
              :tableMetadataView enum \"BASIC\" | \"FULL\" | \"STORAGE_STATS\" | \"TABLE_METADATA_VIEW_UNSPECIFIED\" (opt) — Returns an option to specify the metadata of the table.
  <project> :non-empty-string — Non-empty string.
  <table>   :non-empty-string — Non-empty string.
            (in branches marked <table:table>: :gcp.bigquery/table — A TableId (map or instance), or a map containing :tableId.)

Returns:
  :gcp.bigquery/TableInfo or nil.

Examples:
  ;; Get a table using a TableId map
  (gcp.bigquery/get-table {:tableId {:project \"my_project_id\" :dataset \"my_dataset_name\" :table \"my_table_name\"}})

See Also:
  Validate:     (gcp.bigquery/discover :validate 'get-table [...])
  Schemas:      (gcp.bigquery/discover :schema :gcp.bigquery/BigQuery.TableOption {:depth 2})
                (gcp.bigquery/discover :schema :gcp.bigquery/TableGet {:depth 2})
                (gcp.bigquery/discover :schema :gcp.bigquery/TableInfo {:depth 2})
                (gcp.bigquery/discover :schema :gcp.bigquery/client {:depth 2})
                (gcp.bigquery/discover :schema :gcp.bigquery/dataset {:depth 2})
                (gcp.bigquery/discover :schema :gcp.bigquery/table {:depth 2})
                (gcp.global/get-schema :gcp.bigquery/TableGet)
                (gcp.global/explain :gcp.bigquery/TableGet <args>)
  Related ops:  list-tables, create-table, update-table, delete-table, list-table-data
  Dev Knowledge API (if gcp/developer-knowledge is on classpath):
                (gcp.developer-knowledge/search-document-chunks
                  {:query \"get-table\"
                   :filter \"uri = \\\"https://docs.cloud.google.com/bigquery/*\\\"\"})
  Keywords:     \"BigQuery TableMetadataView\", \"tables.get fields\", \"BigQuery TableInfo\"
  Docs:         https://docs.cloud.google.com/bigquery/docs/tables
                https://docs.cloud.google.com/bigquery/docs/reference/rest/v2/tables/get"
  {:gcp/cmd :gcp.bigquery/TableGet}
  ([cmd]
   (g/check-return! (:returns core/TableGet-command)
                    (core/execute! (core/->TableGet [cmd]))))
  ([dataset table]
   (g/check-return! (:returns core/TableGet-command)
                    (core/execute! (core/->TableGet [dataset table]))))
  ([project dataset table]
   (g/check-return! (:returns core/TableGet-command)
                    (core/execute! (core/->TableGet [project dataset table]))))
  ([project dataset table opts]
   (g/check-return! (:returns core/TableGet-command)
                    (core/execute! (core/->TableGet [project dataset table opts]))))
  ([client project dataset table opts]
   (g/check-return! (:returns core/TableGet-command)
                    (core/execute! (core/->TableGet [client project dataset table opts])))))

(defn insert-all
  "Streams rows directly into a BigQuery table via the legacy tabledata.insertAll API.

Semantics: Sync/Blocking · Create/Write

Preferred:
  (gcp.bigquery/insert-all \"my_dataset\" \"my_table\" [{\"booleanField\" true}])
  (gcp.bigquery/insert-all \"my_project\" \"my_dataset\" \"my_table\" [{\"booleanField\" true}])

Pitfalls:
  - Check :insertErrors on the returned map — partial failures do not throw.

Arities:
  1 arg:
    (gcp.bigquery/insert-all <cmd>)
    (gcp.bigquery/insert-all <insertAllRequest>)
  2 args:
    (gcp.bigquery/insert-all <client> <insertAllRequest>)
    (gcp.bigquery/insert-all <table:table> <rows>)
  3 args:
    (gcp.bigquery/insert-all <client> <table:table> <rows>)
    (gcp.bigquery/insert-all <dataset> <table> <rows>)
  4 args:
    (gcp.bigquery/insert-all <client> <dataset> <table> <rows>)
    (gcp.bigquery/insert-all <project> <dataset> <table> <rows>)
  5 args:
    (gcp.bigquery/insert-all <client> <project> <dataset> <table> <rows>)

Parameters:
  <client>           :gcp.bigquery/client — A BigQuery client instance, BigQueryOptions map/instance, or nil for the default client.
  <cmd>              :gcp.bigquery/InsertAll — {:bigquery :gcp.bigquery/client (opt), :insertAllRequest :gcp.bigquery/InsertAllRequest (req)}
  <dataset>          :non-empty-string — Non-empty string.
  <insertAllRequest> :gcp.bigquery/InsertAllRequest
  <project>          :non-empty-string — Non-empty string.
  <rows>             :gcp.bigquery/insert-rows — Non-empty sequence of InsertAllRequest$RowToInsert maps or instances.
  <table>            :non-empty-string — Non-empty string.
                     (in branches marked <table:table>: :gcp.bigquery/table — A TableId (map or instance), or a map containing :tableId.)

Returns:
  :gcp.bigquery/InsertAllResponse.

Examples:
  ;; Insert rows into a table by specifying project, dataset, table, and rows
  (gcp.bigquery/insert-all \"my_project\" \"my_dataset\" \"my_table\" [{\"booleanField\" true \"bytesField\" \"Cg0NDg0=\"}])

See Also:
  Validate:     (gcp.bigquery/discover :validate 'insert-all [...])
  Schemas:      (gcp.bigquery/discover :schema :gcp.bigquery/InsertAll {:depth 2})
                (gcp.bigquery/discover :schema :gcp.bigquery/InsertAllRequest {:depth 2})
                (gcp.bigquery/discover :schema :gcp.bigquery/InsertAllResponse {:depth 2})
                (gcp.bigquery/discover :schema :gcp.bigquery/client {:depth 2})
                (gcp.bigquery/discover :schema :gcp.bigquery/insert-rows {:depth 2})
                (gcp.bigquery/discover :schema :gcp.bigquery/table {:depth 2})
                (gcp.global/get-schema :gcp.bigquery/InsertAll)
                (gcp.global/explain :gcp.bigquery/InsertAll <args>)
  Related ops:  writer, get-table
  Dev Knowledge API (if gcp/developer-knowledge is on classpath):
                (gcp.developer-knowledge/search-document-chunks
                  {:query \"insert-all\"
                   :filter \"uri = \\\"https://docs.cloud.google.com/bigquery/*\\\"\"})
  Keywords:     \"BigQuery legacy streaming inserts\", \"InsertAllRequest\"
  Docs:         https://docs.cloud.google.com/bigquery/docs/streaming-data-into-bigquery
                https://docs.cloud.google.com/bigquery/docs/reference/rest/v2/tabledata/insertAll"
  {:gcp/cmd :gcp.bigquery/InsertAll}
  ([cmd]
   (g/check-return! (:returns core/InsertAll-command)
                    (core/execute! (core/->InsertAll [cmd]))))
  ([client insertAllRequest]
   (g/check-return! (:returns core/InsertAll-command)
                    (core/execute! (core/->InsertAll [client insertAllRequest]))))
  ([client table rows]
   (g/check-return! (:returns core/InsertAll-command)
                    (core/execute! (core/->InsertAll [client table rows]))))
  ([client dataset table rows]
   (g/check-return! (:returns core/InsertAll-command)
                    (core/execute! (core/->InsertAll [client dataset table rows]))))
  ([client project dataset table rows]
   (g/check-return! (:returns core/InsertAll-command)
                    (core/execute! (core/->InsertAll [client project dataset table rows])))))

(defn list-partitions
  "Returns a vector of partition IDs for a partitioned table.

Semantics: Sync/Blocking · Read-only

Preferred:
  (gcp.bigquery/list-partitions \"my_dataset\" \"my_table\")

Arities:
  1 arg:
    (gcp.bigquery/list-partitions <cmd>)
    (gcp.bigquery/list-partitions <table:table>)
  2 args:
    (gcp.bigquery/list-partitions <client> <table:table>)
    (gcp.bigquery/list-partitions <dataset> <table>)
  3 args:
    (gcp.bigquery/list-partitions <client> <dataset> <table>)
    (gcp.bigquery/list-partitions <project> <dataset> <table>)
  4 args:
    (gcp.bigquery/list-partitions <client> <project> <dataset> <table>)

Parameters:
  <client>  :gcp.bigquery/client — A BigQuery client instance, BigQueryOptions map/instance, or nil for the default client.
  <cmd>     :gcp.bigquery/TableListPartitions — {:bigquery :gcp.bigquery/client (opt), :tableId :gcp.bigquery/TableId (req)}
  <dataset> :non-empty-string — Non-empty string.
  <project> :non-empty-string — Non-empty string.
  <table>   :non-empty-string — Non-empty string.
            (in branches marked <table:table>: :gcp.bigquery/table — A TableId (map or instance), or a map containing :tableId.)

Returns:
  vector of :string.

Examples:
  ;; List partitions for a table using dataset and table names
  (gcp.bigquery/list-partitions \"my_dataset\" \"my_table\")
  (gcp.bigquery/list-partitions nil {:dataset \"my_dataset\" :table \"my_table\"})

See Also:
  Validate:     (gcp.bigquery/discover :validate 'list-partitions [...])
  Schemas:      (gcp.bigquery/discover :schema :gcp.bigquery/TableListPartitions {:depth 2})
                (gcp.bigquery/discover :schema :gcp.bigquery/client {:depth 2})
                (gcp.bigquery/discover :schema :gcp.bigquery/table {:depth 2})
                (gcp.global/get-schema :gcp.bigquery/TableListPartitions)
                (gcp.global/explain :gcp.bigquery/TableListPartitions <args>)
  Related ops:  get-table, list-table-data
  Dev Knowledge API (if gcp/developer-knowledge is on classpath):
                (gcp.developer-knowledge/search-document-chunks
                  {:query \"list-partitions\"
                   :filter \"uri = \\\"https://docs.cloud.google.com/bigquery/*\\\"\"})
  Keywords:     \"BigQuery partitioned tables\", \"listPartitions\"
  Docs:         https://docs.cloud.google.com/bigquery/docs/partitioned-tables"
  {:gcp/cmd :gcp.bigquery/TableListPartitions}
  ([cmd]
   (g/check-return! (:returns core/TableListPartitions-command)
                    (core/execute! (core/->TableListPartitions [cmd]))))
  ([client table]
   (g/check-return! (:returns core/TableListPartitions-command)
                    (core/execute! (core/->TableListPartitions [client table]))))
  ([client dataset table]
   (g/check-return! (:returns core/TableListPartitions-command)
                    (core/execute! (core/->TableListPartitions [client dataset table]))))
  ([client project dataset table]
   (g/check-return! (:returns core/TableListPartitions-command)
                    (core/execute! (core/->TableListPartitions [client project dataset table])))))

(defn list-table-data
  "Reads rows from a BigQuery table.

Semantics: Lazy seq · Read-only

Preferred:
  (gcp.bigquery/list-table-data \"my_dataset\" \"my_table\")

Pitfalls:
  - If you do not provide a schema, returns the raw TableResult instance instead of decoded EDN rows.

Arities:
  1 arg:
    (gcp.bigquery/list-table-data <cmd>)
    (gcp.bigquery/list-table-data <table:table>)
  2 args:
    (gcp.bigquery/list-table-data <client> <table:table>)
    (gcp.bigquery/list-table-data <dataset> <table>)
    (gcp.bigquery/list-table-data <table:table> <schema>)
    (gcp.bigquery/list-table-data <table:table> <opts>)
  3 args:
    (gcp.bigquery/list-table-data <client> <dataset> <table>)
    (gcp.bigquery/list-table-data <client> <table:table> <schema>)
    (gcp.bigquery/list-table-data <client> <table:table> <opts>)
    (gcp.bigquery/list-table-data <project> <dataset> <table>)
    (gcp.bigquery/list-table-data <dataset> <table> <schema>)
    (gcp.bigquery/list-table-data <dataset> <table> <opts>)
    (gcp.bigquery/list-table-data <table:table> <schema> <opts>)
  4 args:
    (gcp.bigquery/list-table-data <client> <project> <dataset> <table>)
    (gcp.bigquery/list-table-data <client> <dataset> <table> <schema>)
    (gcp.bigquery/list-table-data <client> <dataset> <table> <opts>)
    (gcp.bigquery/list-table-data <client> <table:table> <schema> <opts>)
    (gcp.bigquery/list-table-data <project> <dataset> <table> <schema>)
    (gcp.bigquery/list-table-data <project> <dataset> <table> <opts>)
    (gcp.bigquery/list-table-data <dataset> <table> <schema> <opts>)
  5 args:
    (gcp.bigquery/list-table-data <client> <project> <dataset> <table> <schema>)
    (gcp.bigquery/list-table-data <client> <project> <dataset> <table> <opts>)
    (gcp.bigquery/list-table-data <client> <dataset> <table> <schema> <opts>)
    (gcp.bigquery/list-table-data <project> <dataset> <table> <schema> <opts>)
  6 args:
    (gcp.bigquery/list-table-data <client> <project> <dataset> <table> <schema> <opts>)

Parameters:
  <client>  :gcp.bigquery/client — A BigQuery client instance, BigQueryOptions map/instance, or nil for the default client.
  <cmd>     :gcp.bigquery/TableListData — {:bigquery :gcp.bigquery/client (opt), :opts :gcp.bigquery/BigQuery.TableDataListOption (opt), :schema :gcp.bigquery/Schema (opt), :tableId :gcp.bigquery/TableId (req)}
  <dataset> :non-empty-string — Non-empty string.
  <opts>    :gcp.bigquery/BigQuery.TableDataListOption — Class for specifying table data list options.
              :pageSize   :int (opt) — Returns an option to specify the maximum number of rows returned per page.
              :pageToken  :string (opt) — Returns an option to specify the page token from which to start listing table data.
              :startIndex :int (opt) — Returns an option that sets the zero-based index of the row from which to start listing table data.
  <project> :non-empty-string — Non-empty string.
  <schema>  :gcp.bigquery/Schema — This class represents the schema for a Google BigQuery Table or data source.
  <table>   :non-empty-string — Non-empty string.
            (in branches marked <table:table>: :gcp.bigquery/table — A TableId (map or instance), or a map containing :tableId.)

Returns:
  :gcp.bigquery/TableResult — EDN rows when schema provided, or raw TableResult otherwise.

Examples:
  ;; List table data with page size option
  (gcp.bigquery/list-table-data \"my_dataset\" \"my_table\" {:pageSize 100})

See Also:
  Validate:     (gcp.bigquery/discover :validate 'list-table-data [...])
  Schemas:      (gcp.bigquery/discover :schema :gcp.bigquery/BigQuery.TableDataListOption {:depth 2})
                (gcp.bigquery/discover :schema :gcp.bigquery/Schema {:depth 2})
                (gcp.bigquery/discover :schema :gcp.bigquery/TableListData {:depth 2})
                (gcp.bigquery/discover :schema :gcp.bigquery/TableResult {:depth 2})
                (gcp.bigquery/discover :schema :gcp.bigquery/client {:depth 2})
                (gcp.bigquery/discover :schema :gcp.bigquery/table {:depth 2})
                (gcp.global/get-schema :gcp.bigquery/TableListData)
                (gcp.global/explain :gcp.bigquery/TableListData <args>)
  Related ops:  get-table, list-partitions
  Dev Knowledge API (if gcp/developer-knowledge is on classpath):
                (gcp.developer-knowledge/search-document-chunks
                  {:query \"list-table-data\"
                   :filter \"uri = \\\"https://docs.cloud.google.com/bigquery/*\\\"\"})
  Docs:         https://docs.cloud.google.com/bigquery/docs/reference/rest/v2/tabledata/list"
  {:gcp/cmd :gcp.bigquery/TableListData}
  ([cmd]
   (g/check-return! (:returns core/TableListData-command)
                    (core/execute! (core/->TableListData [cmd]))))
  ([client table]
   (g/check-return! (:returns core/TableListData-command)
                    (core/execute! (core/->TableListData [client table]))))
  ([client dataset table]
   (g/check-return! (:returns core/TableListData-command)
                    (core/execute! (core/->TableListData [client dataset table]))))
  ([client project dataset table]
   (g/check-return! (:returns core/TableListData-command)
                    (core/execute! (core/->TableListData [client project dataset table]))))
  ([client project dataset table schema]
   (g/check-return! (:returns core/TableListData-command)
                    (core/execute! (core/->TableListData [client project dataset table schema]))))
  ([client project dataset table schema opts]
   (g/check-return! (:returns core/TableListData-command)
                    (core/execute! (core/->TableListData [client project dataset table schema opts])))))

(defn list-tables
  "Returns a lazy sequence of tables in a dataset.

Semantics: Lazy seq · Read-only

Preferred:
  (gcp.bigquery/list-tables \"my_dataset\")
  (gcp.bigquery/list-tables \"my_project\" \"my_dataset\")

Pitfalls:
  - Returns a lazy paginated sequence; bound with (take n ...).

Arities:
  1 arg:
    (gcp.bigquery/list-tables <cmd>)
    (gcp.bigquery/list-tables <dataset>)
  2 args:
    (gcp.bigquery/list-tables <project> <dataset:string>)
    (gcp.bigquery/list-tables <dataset> <opts>)
    (gcp.bigquery/list-tables <client> <dataset>)
  3 args:
    (gcp.bigquery/list-tables <project> <dataset:string> <opts>)
    (gcp.bigquery/list-tables <client> <project> <dataset:string>)
    (gcp.bigquery/list-tables <client> <dataset> <opts>)
  4 args:
    (gcp.bigquery/list-tables <client> <project> <dataset:string> <opts>)

Parameters:
  <client>  :gcp.bigquery/client — A BigQuery client instance, BigQueryOptions map/instance, or nil for the default client.
  <cmd>     :gcp.bigquery/TableList — {:bigquery :gcp.bigquery/client (opt), :datasetId :gcp.bigquery/DatasetId (req), :opts :gcp.bigquery/BigQuery.TableListOption (opt)}
  <dataset> :gcp.bigquery/dataset — A DatasetId (map or instance), or a map containing :datasetId.
            (in branches marked <dataset:string>: :non-empty-string — Non-empty string.)
  <opts>    :gcp.bigquery/BigQuery.TableListOption — Class for specifying table list options.
              :pageSize  :int (opt) — Returns an option to specify the maximum number of tables returned per page.
              :pageToken :string (opt) — Returns an option to specify the page token from which to start listing tables.
  <project> :non-empty-string — Non-empty string.

Returns:
  lazy-seq of :gcp.bigquery/TableInfo.

Examples:
  ;; List tables in a dataset with a page size option
  (gcp.bigquery/list-tables \"my_dataset\" {:pageSize 100})

See Also:
  Validate:     (gcp.bigquery/discover :validate 'list-tables [...])
  Schemas:      (gcp.bigquery/discover :schema :gcp.bigquery/BigQuery.TableListOption {:depth 2})
                (gcp.bigquery/discover :schema :gcp.bigquery/TableInfo {:depth 2})
                (gcp.bigquery/discover :schema :gcp.bigquery/TableList {:depth 2})
                (gcp.bigquery/discover :schema :gcp.bigquery/client {:depth 2})
                (gcp.bigquery/discover :schema :gcp.bigquery/dataset {:depth 2})
                (gcp.global/get-schema :gcp.bigquery/TableList)
                (gcp.global/explain :gcp.bigquery/TableList <args>)
  Related ops:  get-table, create-table, delete-table
  Dev Knowledge API (if gcp/developer-knowledge is on classpath):
                (gcp.developer-knowledge/search-document-chunks
                  {:query \"list-tables\"
                   :filter \"uri = \\\"https://docs.cloud.google.com/bigquery/*\\\"\"})
  Docs:         https://docs.cloud.google.com/bigquery/docs/tables
                https://docs.cloud.google.com/bigquery/docs/reference/rest/v2/tables/list"
  {:gcp/cmd :gcp.bigquery/TableList}
  ([cmd]
   (g/check-return! (:returns core/TableList-command)
                    (core/execute! (core/->TableList [cmd]))))
  ([project dataset]
   (g/check-return! (:returns core/TableList-command)
                    (core/execute! (core/->TableList [project dataset]))))
  ([project dataset opts]
   (g/check-return! (:returns core/TableList-command)
                    (core/execute! (core/->TableList [project dataset opts]))))
  ([client project dataset opts]
   (g/check-return! (:returns core/TableList-command)
                    (core/execute! (core/->TableList [client project dataset opts])))))

(defn update-table
  "Updates metadata or schema on an existing BigQuery table.

Semantics: Sync/Blocking · Update/Mutate

Preferred:
  (gcp.bigquery/update-table {:tableId {:dataset \"my_dataset\" :table \"my_table\"} :definition {:type \"TABLE\"} :description \"Updated description\"})
  (gcp.bigquery/update-table nil {:tableId {:dataset \"my_dataset\" :table \"my_table\"} :definition {:type \"TABLE\"} :description \"Updated description\"})

Pitfalls:
  - Map keys are camelCase (:tableId, :tableDefinition, :labels).

Arities:
  1 arg:
    (gcp.bigquery/update-table <cmd>)
    (gcp.bigquery/update-table <tableInfo>)
  2 args:
    (gcp.bigquery/update-table <client> <tableInfo>)
    (gcp.bigquery/update-table <tableInfo> <opts>)
  3 args:
    (gcp.bigquery/update-table <client> <tableInfo> <opts>)

Parameters:
  <client>    :gcp.bigquery/client — A BigQuery client instance, BigQueryOptions map/instance, or nil for the default client.
  <cmd>       :gcp.bigquery/TableUpdate — {:bigquery :gcp.bigquery/client (opt), :opts :gcp.bigquery/BigQuery.TableOption (opt), :tableInfo :gcp.bigquery/TableInfo (req)}
  <opts>      :gcp.bigquery/BigQuery.TableOption — Class for specifying table get, create and update options.
                :autodetectSchema  :boolean (opt) — Returns an option to specify the schema of the table (only applicable for external tables) should be autodetected when updating the table from the underlying source.
                :fields            [:sequential [\"CREATION_TIME\" \"DESCRIPTION\" \"ETAG\" \"EXPIRATION_TIME\" \"EXTERNAL_DATA_CONFIGURATION\" \"FRIENDLY_NAME\" \"ID\" \"LABELS\" \"LAST_MODIFIED_TIME\" \"LOCATION\" \"NUM_BYTES\" \"NUM_LONG_TERM_BYTES\" \"NUM_ROWS\" \"SCHEMA\" \"SELF_LINK\" \"STREAMING_BUFFER\" \"TABLE_REFERENCE\" \"TIME_PARTITIONING\" \"RANGE_PARTITIONING\" \"TYPE\" \"VIEW\"]] (opt) — Returns an option to specify the table's fields to be returned by the RPC call.
                :tableMetadataView enum \"BASIC\" | \"FULL\" | \"STORAGE_STATS\" | \"TABLE_METADATA_VIEW_UNSPECIFIED\" (opt) — Returns an option to specify the metadata of the table.
  <tableInfo> :gcp.bigquery/TableInfo — Google BigQuery table information.

Returns:
  :gcp.bigquery/TableInfo.

Examples:
  ;; Update a table's description using the default client
  (gcp.bigquery/update-table {:tableId {:dataset \"my_dataset\" :table \"my_table\"} :definition {:type \"TABLE\"} :description \"Updated description\"})

See Also:
  Validate:     (gcp.bigquery/discover :validate 'update-table [...])
  Schemas:      (gcp.bigquery/discover :schema :gcp.bigquery/BigQuery.TableOption {:depth 2})
                (gcp.bigquery/discover :schema :gcp.bigquery/TableInfo {:depth 2})
                (gcp.bigquery/discover :schema :gcp.bigquery/TableUpdate {:depth 2})
                (gcp.bigquery/discover :schema :gcp.bigquery/client {:depth 2})
                (gcp.global/get-schema :gcp.bigquery/TableUpdate)
                (gcp.global/explain :gcp.bigquery/TableUpdate <args>)
  Related ops:  get-table, create-table
  Dev Knowledge API (if gcp/developer-knowledge is on classpath):
                (gcp.developer-knowledge/search-document-chunks
                  {:query \"update-table\"
                   :filter \"uri = \\\"https://docs.cloud.google.com/bigquery/*\\\"\"})
  Docs:         https://docs.cloud.google.com/bigquery/docs/managing-tables
                https://docs.cloud.google.com/bigquery/docs/reference/rest/v2/tables/patch"
  {:gcp/cmd :gcp.bigquery/TableUpdate}
  ([cmd]
   (g/check-return! (:returns core/TableUpdate-command)
                    (core/execute! (core/->TableUpdate [cmd]))))
  ([client tableInfo]
   (g/check-return! (:returns core/TableUpdate-command)
                    (core/execute! (core/->TableUpdate [client tableInfo]))))
  ([client tableInfo opts]
   (g/check-return! (:returns core/TableUpdate-command)
                    (core/execute! (core/->TableUpdate [client tableInfo opts])))))

#!----------------------------------------------------------------------------------------------------------------------
#! JOBS https://docs.cloud.google.com/bigquery/docs/jobs-overview

(defn ^boolean cancel-job
  "Requests cancellation of a running BigQuery job; returns true if cancelled.

Semantics: Sync/Blocking · Destructive

Preferred:
  (gcp.bigquery/cancel-job \"my_job_id\")
  (gcp.bigquery/cancel-job nil {:jobId {:job \"my_job_id\"}})
  (gcp.bigquery/cancel-job {:jobId {:job \"my_job_id\"}})
  (gcp.bigquery/cancel-job client {:jobId {:job \"my_job_id\"}})
  (gcp.bigquery/cancel-job client \"my_job_id\")

Arities:
  1 arg:
    (gcp.bigquery/cancel-job <cmd>)
    (gcp.bigquery/cancel-job <job>)
  2 args:
    (gcp.bigquery/cancel-job <client> <job>)

Parameters:
  <client> :gcp.bigquery/client — A BigQuery client instance, BigQueryOptions map/instance, or nil for the default client.
  <cmd>    :gcp.bigquery/JobCancel — {:bigquery :gcp.bigquery/client (opt), :jobId :gcp.bigquery/JobId (req)}
  <job>    :gcp.bigquery/job — A job ID string, JobId (map or instance), or a map containing :jobId.

Returns:
  :boolean.

Examples:
  (ns example.core
      (:require [gcp.bigquery :as bq]))

    ;; Cancel a BigQuery job by ID string
    (bq/cancel-job \"my_job_name\")
    ;; => true
  (ns example.core
      (:require [gcp.bigquery :as bq]))

    ;; Cancel a job specifying location and client
    (bq/cancel-job nil {:jobId {:job \"my_job_name\" :location \"US\"}})
    ;; => false

See Also:
  Validate:     (gcp.bigquery/discover :validate 'cancel-job [...])
  Schemas:      (gcp.bigquery/discover :schema :gcp.bigquery/JobCancel {:depth 2})
                (gcp.bigquery/discover :schema :gcp.bigquery/client {:depth 2})
                (gcp.bigquery/discover :schema :gcp.bigquery/job {:depth 2})
                (gcp.global/get-schema :gcp.bigquery/JobCancel)
                (gcp.global/explain :gcp.bigquery/JobCancel <args>)
  Related ops:  get-job, wait-for, delete-job
  Dev Knowledge API (if gcp/developer-knowledge is on classpath):
                (gcp.developer-knowledge/search-document-chunks
                  {:query \"cancel-job\"
                   :filter \"uri = \\\"https://docs.cloud.google.com/bigquery/*\\\"\"})
  Docs:         https://docs.cloud.google.com/bigquery/docs/managing-jobs
                https://docs.cloud.google.com/bigquery/docs/reference/rest/v2/jobs/cancel"
  {:gcp/cmd :gcp.bigquery/JobCancel}
  ([cmd]
   (g/check-return! (:returns core/JobCancel-command)
                    (core/execute! (core/->JobCancel [cmd]))))
  ([client job]
   (g/check-return! (:returns core/JobCancel-command)
                    (core/execute! (core/->JobCancel [client job])))))

(defn create-job
  "Submits a new BigQuery job (query, load, copy, or extract).

Semantics: Sync/Blocking · Create/Write

Preferred:
  (gcp.bigquery/create-job {:jobInfo {:configuration {:type \"QUERY\" :query \"SELECT 1\"}}})
  (gcp.bigquery/create-job nil {:configuration {:type \"QUERY\" :query \"SELECT 1\"}} {:fields [\"ID\" \"STATUS\"]})

Pitfalls:
  - Include :type discriminator on :configuration (e.g. \"QUERY\", \"LOAD\", \"COPY\", \"EXTRACT\").

Arities:
  1 arg:
    (gcp.bigquery/create-job <cmd>)
    (gcp.bigquery/create-job <jobInfo>)
  2 args:
    (gcp.bigquery/create-job <client> <jobInfo>)
    (gcp.bigquery/create-job <jobInfo> <opts>)
  3 args:
    (gcp.bigquery/create-job <client> <jobInfo> <opts>)

Parameters:
  <client>  :gcp.bigquery/client — A BigQuery client instance, BigQueryOptions map/instance, or nil for the default client.
  <cmd>     :gcp.bigquery/JobCreate — {:bigquery :gcp.bigquery/client (opt), :jobInfo :gcp.bigquery/JobInfo (req), :opts :gcp.bigquery/BigQuery.JobOption (opt)}
  <jobInfo> :gcp.bigquery/JobInfo | :gcp.bigquery/JobConfiguration
  <opts>    :gcp.bigquery/BigQuery.JobOption — Class for specifying job get, create, and query options.
              :bigQueryRetryConfig :gcp.bigquery/BigQueryRetryConfig (opt) — Returns an option to specify the job's BigQuery retry configuration.
              :fields              [:sequential [\"CONFIGURATION\" \"ETAG\" \"ID\" \"JOB_REFERENCE\" \"SELF_LINK\" \"STATISTICS\" \"STATUS\" \"USER_EMAIL\"]] (opt) — Returns an option to specify the job's fields to be returned by the RPC call.
              :retryOptions        [:sequential :gcp.foreign.com.google.cloud/RetryOption] (opt) — Returns an option to specify the job's retry options.

Returns:
  :gcp.bigquery/JobInfo.

Examples:
  ;; Submit a BigQuery query job using map wrapper
  (gcp.bigquery/create-job {:jobInfo {:configuration {:type \"QUERY\" :query \"SELECT 1 AS result\"}}})
  ;; Create a job specifying returned job fields
  (gcp.bigquery/create-job nil {:configuration {:type \"QUERY\" :query \"SELECT 1\"}} {:fields [\"ID\" \"STATUS\"]})

See Also:
  Validate:     (gcp.bigquery/discover :validate 'create-job [...])
  Schemas:      (gcp.bigquery/discover :schema :gcp.bigquery/BigQuery.JobOption {:depth 2})
                (gcp.bigquery/discover :schema :gcp.bigquery/JobCreate {:depth 2})
                (gcp.bigquery/discover :schema :gcp.bigquery/JobInfo {:depth 2})
                (gcp.bigquery/discover :schema :gcp.bigquery/client {:depth 2})
                (gcp.global/get-schema :gcp.bigquery/JobCreate)
                (gcp.global/explain :gcp.bigquery/JobCreate <args>)
  Related ops:  get-job, wait-for, done?
  Dev Knowledge API (if gcp/developer-knowledge is on classpath):
                (gcp.developer-knowledge/search-document-chunks
                  {:query \"create-job\"
                   :filter \"uri = \\\"https://docs.cloud.google.com/bigquery/*\\\"\"})
  Keywords:     \"BigQuery JobConfiguration\", \"jobs.insert\"
  Docs:         https://docs.cloud.google.com/bigquery/docs/jobs-overview
                https://docs.cloud.google.com/bigquery/docs/reference/rest/v2/jobs/insert"
  {:gcp/cmd :gcp.bigquery/JobCreate}
  ([cmd]
   (g/check-return! (:returns core/JobCreate-command)
                    (core/execute! (core/->JobCreate [cmd]))))
  ([client jobInfo]
   (g/check-return! (:returns core/JobCreate-command)
                    (core/execute! (core/->JobCreate [client jobInfo]))))
  ([client jobInfo opts]
   (g/check-return! (:returns core/JobCreate-command)
                    (core/execute! (core/->JobCreate [client jobInfo opts])))))

(defn ^boolean delete-job
  "Deletes metadata for a completed BigQuery job; returns true if deleted.

Semantics: Sync/Blocking · Destructive

Preferred:
  (gcp.bigquery/delete-job {:jobId {}})

Arities:
  1 arg:
    (gcp.bigquery/delete-job <cmd>)
    (gcp.bigquery/delete-job <job>)
  2 args:
    (gcp.bigquery/delete-job <client> <job>)

Parameters:
  <client> :gcp.bigquery/client — A BigQuery client instance, BigQueryOptions map/instance, or nil for the default client.
  <cmd>    :gcp.bigquery/JobDelete — {:bigquery :gcp.bigquery/client (opt), :jobId :gcp.bigquery/JobId (req)}
  <job>    :gcp.bigquery/job — A job ID string, JobId (map or instance), or a map containing :jobId.

Returns:
  :boolean.

See Also:
  Validate:     (gcp.bigquery/discover :validate 'delete-job [...])
  Schemas:      (gcp.bigquery/discover :schema :gcp.bigquery/JobDelete {:depth 2})
                (gcp.bigquery/discover :schema :gcp.bigquery/client {:depth 2})
                (gcp.bigquery/discover :schema :gcp.bigquery/job {:depth 2})
                (gcp.global/get-schema :gcp.bigquery/JobDelete)
                (gcp.global/explain :gcp.bigquery/JobDelete <args>)
  Related ops:  get-job, cancel-job
  Dev Knowledge API (if gcp/developer-knowledge is on classpath):
                (gcp.developer-knowledge/search-document-chunks
                  {:query \"delete-job\"
                   :filter \"uri = \\\"https://docs.cloud.google.com/bigquery/*\\\"\"})
  Docs:         https://docs.cloud.google.com/bigquery/docs/reference/rest/v2/jobs/delete"
  {:gcp/cmd :gcp.bigquery/JobDelete}
  ([cmd]
   (g/check-return! (:returns core/JobDelete-command)
                    (core/execute! (core/->JobDelete [cmd]))))
  ([client job]
   (g/check-return! (:returns core/JobDelete-command)
                    (core/execute! (core/->JobDelete [client job])))))

(defn ^boolean done?
  "Returns true if the specified BigQuery job has finished executing.

Semantics: Sync/Blocking · Read-only

Preferred:
  (gcp.bigquery/done? \"my-job-id\")
  (gcp.bigquery/done? nil \"my-job-id\" {})

Arities:
  1 arg:
    (gcp.bigquery/done? <cmd>)
    (gcp.bigquery/done? <job>)
  2 args:
    (gcp.bigquery/done? <client> <job>)
    (gcp.bigquery/done? <job> <opts>)
  3 args:
    (gcp.bigquery/done? <client> <job> <opts>)

Parameters:
  <client> :gcp.bigquery/client — A BigQuery client instance, BigQueryOptions map/instance, or nil for the default client.
  <cmd>    :gcp.bigquery/JobIsDone — {:bigquery :gcp.bigquery/client (opt), :jobId :gcp.bigquery/JobId (req)}
  <job>    :gcp.bigquery/job — A job ID string, JobId (map or instance), or a map containing :jobId.
  <opts>   :map

Returns:
  :boolean.

Examples:
  ;; Check if a job is done by ID string
  (gcp.bigquery/done? \"job_123\")
  ;; => true

See Also:
  Validate:     (gcp.bigquery/discover :validate 'done? [...])
  Schemas:      (gcp.bigquery/discover :schema :gcp.bigquery/JobIsDone {:depth 2})
                (gcp.bigquery/discover :schema :gcp.bigquery/client {:depth 2})
                (gcp.bigquery/discover :schema :gcp.bigquery/job {:depth 2})
                (gcp.global/get-schema :gcp.bigquery/JobIsDone)
                (gcp.global/explain :gcp.bigquery/JobIsDone <args>)
  Related ops:  get-job, wait-for
  Dev Knowledge API (if gcp/developer-knowledge is on classpath):
                (gcp.developer-knowledge/search-document-chunks
                  {:query \"done?\"
                   :filter \"uri = \\\"https://docs.cloud.google.com/bigquery/*\\\"\"})
  Docs:         https://docs.cloud.google.com/bigquery/docs/managing-jobs"
  {:gcp/cmd :gcp.bigquery/JobIsDone}
  ([cmd]
   (g/check-return! (:returns core/JobIsDone-command)
                    (core/execute! (core/->JobIsDone [cmd]))))
  ([client job]
   (g/check-return! (:returns core/JobIsDone-command)
                    (core/execute! (core/->JobIsDone [client job]))))
  ([client job opts]
   (g/check-return! (:returns core/JobIsDone-command)
                    (core/execute! (core/->JobIsDone [client job opts])))))

(defn get-job
  "Fetches metadata and status for a BigQuery job, or nil if absent.

Semantics: Sync/Blocking · Read-only

Preferred:
  (gcp.bigquery/get-job \"my_job_name\")
  (gcp.bigquery/get-job {:jobId {:job \"my_job_name\" :location \"US\"}} {:fields [\"CONFIGURATION\" \"STATUS\"]})

Pitfalls:
  - Returns nil when the job does not exist (does not throw 404).

Arities:
  1 arg:
    (gcp.bigquery/get-job <cmd>)
    (gcp.bigquery/get-job <job>)
  2 args:
    (gcp.bigquery/get-job <job> <opts>)
    (gcp.bigquery/get-job <client> <job>)
  3 args:
    (gcp.bigquery/get-job <client> <job> <opts>)

Parameters:
  <client> :gcp.bigquery/client — A BigQuery client instance, BigQueryOptions map/instance, or nil for the default client.
  <cmd>    :gcp.bigquery/JobGet — {:bigquery :gcp.bigquery/client (opt), :jobId :gcp.bigquery/JobId (req), :opts :gcp.bigquery/BigQuery.JobOption (opt)}
  <job>    :gcp.bigquery/job — A job ID string, JobId (map or instance), or a map containing :jobId.
  <opts>   :gcp.bigquery/BigQuery.JobOption — Class for specifying job get, create, and query options.
             :bigQueryRetryConfig :gcp.bigquery/BigQueryRetryConfig (opt) — Returns an option to specify the job's BigQuery retry configuration.
             :fields              [:sequential [\"CONFIGURATION\" \"ETAG\" \"ID\" \"JOB_REFERENCE\" \"SELF_LINK\" \"STATISTICS\" \"STATUS\" \"USER_EMAIL\"]] (opt) — Returns an option to specify the job's fields to be returned by the RPC call.
             :retryOptions        [:sequential :gcp.foreign.com.google.cloud/RetryOption] (opt) — Returns an option to specify the job's retry options.

Returns:
  :gcp.bigquery/JobInfo or nil.

Examples:
  ;; Get a job by string ID
  (gcp.bigquery/get-job \"my_job_name\")
  ;; Get a job with specific options and location
  (gcp.bigquery/get-job {:jobId {:job \"my_job_name\" :location \"US\"} :opts {:fields [\"STATUS\"]}})

See Also:
  Validate:     (gcp.bigquery/discover :validate 'get-job [...])
  Schemas:      (gcp.bigquery/discover :schema :gcp.bigquery/BigQuery.JobOption {:depth 2})
                (gcp.bigquery/discover :schema :gcp.bigquery/JobGet {:depth 2})
                (gcp.bigquery/discover :schema :gcp.bigquery/JobInfo {:depth 2})
                (gcp.bigquery/discover :schema :gcp.bigquery/client {:depth 2})
                (gcp.bigquery/discover :schema :gcp.bigquery/job {:depth 2})
                (gcp.global/get-schema :gcp.bigquery/JobGet)
                (gcp.global/explain :gcp.bigquery/JobGet <args>)
  Related ops:  list-jobs, wait-for, done?
  Dev Knowledge API (if gcp/developer-knowledge is on classpath):
                (gcp.developer-knowledge/search-document-chunks
                  {:query \"get-job\"
                   :filter \"uri = \\\"https://docs.cloud.google.com/bigquery/*\\\"\"})
  Docs:         https://docs.cloud.google.com/bigquery/docs/managing-jobs
                https://docs.cloud.google.com/bigquery/docs/reference/rest/v2/jobs/get"
  {:gcp/cmd :gcp.bigquery/JobGet}
  ([cmd]
   (g/check-return! (:returns core/JobGet-command)
                    (core/execute! (core/->JobGet [cmd]))))
  ([job opts]
   (g/check-return! (:returns core/JobGet-command)
                    (core/execute! (core/->JobGet [job opts]))))
  ([client job opts]
   (g/check-return! (:returns core/JobGet-command)
                    (core/execute! (core/->JobGet [client job opts])))))

(defn list-jobs
  "Returns a lazy sequence of jobs in the project.

Semantics: Lazy seq · Read-only

Preferred:
  (gcp.bigquery/list-jobs {:maxResults 25 :stateFilter \"DONE\"})

Pitfalls:
  - BigQuery retains job history for 6 months; in active projects this sequence can contain hundreds of thousands of entries. Use filters or (take n ...).
  - Listing jobs from all users (:allUsers true) requires IAM permission bigquery.jobs.listAll.

Arities:
  0 args:
    (gcp.bigquery/list-jobs)
  1 arg:
    (gcp.bigquery/list-jobs <cmd>)
    (gcp.bigquery/list-jobs <client>)
    (gcp.bigquery/list-jobs <opts>)
  2 args:
    (gcp.bigquery/list-jobs <client> <opts>)

Parameters:
  <client> :gcp.bigquery/client — A BigQuery client instance, BigQueryOptions map/instance, or nil for the default client.
  <cmd>    :gcp.bigquery/JobList — {:bigquery :gcp.bigquery/client (opt), :opts :gcp.bigquery/BigQuery.JobListOption (opt)}
  <opts>   :gcp.bigquery/BigQuery.JobListOption — Class for specifying job list options.
             :allUsers        :boolean (opt) — Returns an option to list all jobs, even the ones issued by other users.
             :fields          [:sequential [\"CONFIGURATION\" \"ETAG\" \"ID\" \"JOB_REFERENCE\" \"SELF_LINK\" \"STATISTICS\" \"STATUS\" \"USER_EMAIL\"]] (opt) — Returns an option to specify the job's fields to be returned by the RPC call.
             :maxCreationTime :int (opt) — Returns an option to filter out jobs after the given maximum creation time.
             :minCreationTime :int (opt) — Returns an option to filter out jobs before the given minimum creation time.
             :pageSize        :int (opt) — Returns an option to specify the maximum number of jobs returned per page.
             :pageToken       :string (opt) — Returns an option to specify the page token from which to start listing jobs.
             :parentJobId     :string (opt) — Returns an option to list only child job from specify parent job id.
             :stateFilter     [:sequential [\"PENDING\" \"RUNNING\" \"DONE\"]] (opt) — Returns an option to list only jobs that match the provided state filters.

Returns:
  lazy-seq of :gcp.bigquery/JobInfo.

Examples:
  ;; List up to 100 jobs across all users
  (gcp.bigquery/list-jobs {:allUsers true :pageSize 100})

See Also:
  Validate:     (gcp.bigquery/discover :validate 'list-jobs [...])
  Schemas:      (gcp.bigquery/discover :schema :gcp.bigquery/BigQuery.JobListOption {:depth 2})
                (gcp.bigquery/discover :schema :gcp.bigquery/JobInfo {:depth 2})
                (gcp.bigquery/discover :schema :gcp.bigquery/JobList {:depth 2})
                (gcp.bigquery/discover :schema :gcp.bigquery/client {:depth 2})
                (gcp.global/get-schema :gcp.bigquery/JobList)
                (gcp.global/explain :gcp.bigquery/JobList <args>)
  Related ops:  get-job, create-job, cancel-job
  Dev Knowledge API (if gcp/developer-knowledge is on classpath):
                (gcp.developer-knowledge/search-document-chunks
                  {:query \"list-jobs\"
                   :filter \"uri = \\\"https://docs.cloud.google.com/bigquery/*\\\"\"})
  Docs:         https://docs.cloud.google.com/bigquery/docs/managing-jobs
                https://docs.cloud.google.com/bigquery/docs/reference/rest/v2/jobs/list"
  {:gcp/cmd :gcp.bigquery/JobList}
  ([]
   (g/check-return! (:returns core/JobList-command)
                    (core/execute! (core/->JobList []))))
  ([cmd]
   (g/check-return! (:returns core/JobList-command)
                    (core/execute! (core/->JobList [cmd]))))
  ([client opts]
   (g/check-return! (:returns core/JobList-command)
                    (core/execute! (core/->JobList [client opts])))))

(defn query
  "Runs a BigQuery SQL query and returns the result.

Semantics: Sync/Blocking · Read-only

Preferred:
  (gcp.bigquery/query \"SELECT 1 AS x\")
  (gcp.bigquery/query {:configuration {:type \"QUERY\" :query \"SELECT 1 AS x\"}})

Pitfalls:
  - Use QueryJobConfiguration with :type \"QUERY\" when passing the :configuration map form.
  - Alias: gcp.bigquery/q.

Arities:
  1 arg:
    (gcp.bigquery/query <cmd>)
    (gcp.bigquery/query <query>)
    (gcp.bigquery/query <configuration>)
  2 args:
    (gcp.bigquery/query <configuration> <job>)
    (gcp.bigquery/query <configuration> <opts>)
    (gcp.bigquery/query <client> <configuration>)
    (gcp.bigquery/query <client> <query>)
    (gcp.bigquery/query <query> <positionalParameters>)
    (gcp.bigquery/query <query> <namedParameters>)
    (gcp.bigquery/query <query> <opts>)
  3 args:
    (gcp.bigquery/query <configuration> <job> <opts>)
    (gcp.bigquery/query <client> <configuration> <job>)
    (gcp.bigquery/query <client> <configuration> <opts>)
    (gcp.bigquery/query <client> <query> <positionalParameters>)
    (gcp.bigquery/query <client> <query> <namedParameters>)
    (gcp.bigquery/query <client> <query> <opts>)
    (gcp.bigquery/query <query> <positionalParameters> <opts>)
    (gcp.bigquery/query <query> <namedParameters> <opts>)
  4 args:
    (gcp.bigquery/query <client> <configuration> <job> <opts>)
    (gcp.bigquery/query <client> <query> <positionalParameters> <opts>)
    (gcp.bigquery/query <client> <query> <namedParameters> <opts>)

Parameters:
  <client>               :gcp.bigquery/client — A BigQuery client instance, BigQueryOptions map/instance, or nil for the default client.
  <cmd>                  :gcp.bigquery/Query — {:bigquery :gcp.bigquery/client (opt), :configuration :gcp.bigquery/QueryJobConfiguration (req), :jobId :gcp.bigquery/JobId (opt), :opts :gcp.bigquery/BigQuery.JobOption (opt)}
  <configuration>        :gcp.bigquery/QueryJobConfiguration — Google BigQuery Query Job configuration.
  <job>                  :gcp.bigquery/job — A job ID string, JobId (map or instance), or a map containing :jobId.
  <namedParameters>      :gcp.bigquery/NamedParameters — Map of parameter names (keyword or non-empty string) to QueryParameterValue, referenced in SQL via @key.
  <opts>                 :gcp.bigquery/BigQuery.JobOption — Class for specifying job get, create, and query options.
                           :bigQueryRetryConfig :gcp.bigquery/BigQueryRetryConfig (opt) — Returns an option to specify the job's BigQuery retry configuration.
                           :fields              [:sequential [\"CONFIGURATION\" \"ETAG\" \"ID\" \"JOB_REFERENCE\" \"SELF_LINK\" \"STATISTICS\" \"STATUS\" \"USER_EMAIL\"]] (opt) — Returns an option to specify the job's fields to be returned by the RPC call.
                           :retryOptions        [:sequential :gcp.foreign.com.google.cloud/RetryOption] (opt) — Returns an option to specify the job's retry options.
  <positionalParameters> :gcp.bigquery/PositionalParameters — Sequence of QueryParameterValue entries, referenced in SQL in order via ?.
  <query>                :gcp.bigquery/query-string — Non-empty BigQuery SQL query string.

Returns:
  :gcp.bigquery/TableResult.

Examples:
  ;; Execute a simple BigQuery SQL query string
  (gcp.bigquery/query \"SELECT 1 AS count\")
  ;; Execute a query configuration with options
  (gcp.bigquery/query {:query \"SELECT 1 AS count\" :type \"QUERY\"} {:fields [\"CONFIGURATION\"]})

See Also:
  Validate:     (gcp.bigquery/discover :validate 'query [...])
  Schemas:      (gcp.bigquery/discover :schema :gcp.bigquery/BigQuery.JobOption {:depth 2})
                (gcp.bigquery/discover :schema :gcp.bigquery/NamedParameters {:depth 2})
                (gcp.bigquery/discover :schema :gcp.bigquery/PositionalParameters {:depth 2})
                (gcp.bigquery/discover :schema :gcp.bigquery/Query {:depth 2})
                (gcp.bigquery/discover :schema :gcp.bigquery/QueryJobConfiguration {:depth 2})
                (gcp.bigquery/discover :schema :gcp.bigquery/TableResult {:depth 2})
                (gcp.bigquery/discover :schema :gcp.bigquery/client {:depth 2})
                (gcp.bigquery/discover :schema :gcp.bigquery/job {:depth 2})
                (gcp.bigquery/discover :schema :gcp.bigquery/query-string {:depth 2})
                (gcp.global/get-schema :gcp.bigquery/Query)
                (gcp.global/explain :gcp.bigquery/Query <args>)
  Related ops:  query-with-timeout, create-job, wait-for
  Dev Knowledge API (if gcp/developer-knowledge is on classpath):
                (gcp.developer-knowledge/search-document-chunks
                  {:query \"query\"
                   :filter \"uri = \\\"https://docs.cloud.google.com/bigquery/*\\\"\"})
  Keywords:     \"BigQuery running queries\", \"QueryJobConfiguration\"
  Docs:         https://docs.cloud.google.com/bigquery/docs/running-queries
                https://docs.cloud.google.com/bigquery/docs/reference/rest/v2/jobs/query"
  {:gcp/cmd :gcp.bigquery/Query}
  ([cmd]
   (g/check-return! (:returns core/Query-command)
                    (core/execute! (core/->Query [cmd]))))
  ([configuration job]
   (g/check-return! (:returns core/Query-command)
                    (core/execute! (core/->Query [configuration job]))))
  ([configuration job opts]
   (g/check-return! (:returns core/Query-command)
                    (core/execute! (core/->Query [configuration job opts]))))
  ([client configuration job opts]
   (g/check-return! (:returns core/Query-command)
                    (core/execute! (core/->Query [client configuration job opts])))))

(def q query)

(defn query-with-timeout
  "Runs a BigQuery SQL query with an explicit timeout in milliseconds.

Semantics: Sync/Blocking · Read-only

Preferred:
  (gcp.bigquery/query-with-timeout \"SELECT 1 AS x\" 5000)

Pitfalls:
  - Prefer the 1-arg command map form over the 16 positional overload branches.
  - Timeout unit is milliseconds (:timeoutMs).

Arities:
  1 arg:
    (gcp.bigquery/query-with-timeout <cmd>)
  2 args:
    (gcp.bigquery/query-with-timeout <query> <timeoutMs>)
  3 args:
    (gcp.bigquery/query-with-timeout <configuration> <job> <timeoutMs>)
    (gcp.bigquery/query-with-timeout <query> <positionalParameters> <timeoutMs>)
    (gcp.bigquery/query-with-timeout <query> <namedParameters> <timeoutMs>)
    (gcp.bigquery/query-with-timeout <client> <query> <timeoutMs>)
  4 args:
    (gcp.bigquery/query-with-timeout <client> <configuration> <job> <timeoutMs>)
    (gcp.bigquery/query-with-timeout <configuration> <job> <timeoutMs> <opts>)
    (gcp.bigquery/query-with-timeout <query> <positionalParameters> <timeoutMs> <opts>)
    (gcp.bigquery/query-with-timeout <query> <namedParameters> <timeoutMs> <opts>)
    (gcp.bigquery/query-with-timeout <client> <query> <positionalParameters> <timeoutMs>)
    (gcp.bigquery/query-with-timeout <client> <query> <namedParameters> <timeoutMs>)
    (gcp.bigquery/query-with-timeout <client> <configuration> <timeoutMs> <opts>)
  5 args:
    (gcp.bigquery/query-with-timeout <client> <configuration> <job> <timeoutMs> <opts>)
    (gcp.bigquery/query-with-timeout <client> <query> <positionalParameters> <timeoutMs> <opts>)
    (gcp.bigquery/query-with-timeout <client> <query> <namedParameters> <timeoutMs> <opts>)

Parameters:
  <client>               :gcp.bigquery/client — A BigQuery client instance, BigQueryOptions map/instance, or nil for the default client.
  <cmd>                  :gcp.bigquery/QueryWithTimeout — {:bigquery :gcp.bigquery/client (opt), :configuration :gcp.bigquery/QueryJobConfiguration (req), :jobId :gcp.bigquery/JobId (opt), :opts :gcp.bigquery/BigQuery.JobOption (opt), :timeoutMs :int (req)}
  <configuration>        :gcp.bigquery/QueryJobConfiguration — Google BigQuery Query Job configuration.
  <job>                  :gcp.bigquery/job — A job ID string, JobId (map or instance), or a map containing :jobId.
  <namedParameters>      :gcp.bigquery/NamedParameters — Map of parameter names (keyword or non-empty string) to QueryParameterValue, referenced in SQL via @key.
  <opts>                 :gcp.bigquery/BigQuery.JobOption — Class for specifying job get, create, and query options.
                           :bigQueryRetryConfig :gcp.bigquery/BigQueryRetryConfig (opt) — Returns an option to specify the job's BigQuery retry configuration.
                           :fields              [:sequential [\"CONFIGURATION\" \"ETAG\" \"ID\" \"JOB_REFERENCE\" \"SELF_LINK\" \"STATISTICS\" \"STATUS\" \"USER_EMAIL\"]] (opt) — Returns an option to specify the job's fields to be returned by the RPC call.
                           :retryOptions        [:sequential :gcp.foreign.com.google.cloud/RetryOption] (opt) — Returns an option to specify the job's retry options.
  <positionalParameters> :gcp.bigquery/PositionalParameters — Sequence of QueryParameterValue entries, referenced in SQL in order via ?.
  <query>                :gcp.bigquery/query-string — Non-empty BigQuery SQL query string.
  <timeoutMs>            :int

Returns:
  handle com.google.cloud.bigquery.TableResult — Raw BigQuery TableResult handle.

Examples:
  ;; Run a query with a 30-second timeout using default client
  (gcp.bigquery/query-with-timeout \"SELECT 1 AS val\" 30000)
  ;; Run a query with explicit client (or nil for default) and timeout
  (gcp.bigquery/query-with-timeout nil \"SELECT 1 AS val\" 30000)

See Also:
  Validate:     (gcp.bigquery/discover :validate 'query-with-timeout [...])
  Schemas:      (gcp.bigquery/discover :schema :gcp.bigquery/BigQuery.JobOption {:depth 2})
                (gcp.bigquery/discover :schema :gcp.bigquery/NamedParameters {:depth 2})
                (gcp.bigquery/discover :schema :gcp.bigquery/PositionalParameters {:depth 2})
                (gcp.bigquery/discover :schema :gcp.bigquery/QueryJobConfiguration {:depth 2})
                (gcp.bigquery/discover :schema :gcp.bigquery/QueryWithTimeout {:depth 2})
                (gcp.bigquery/discover :schema :gcp.bigquery/client {:depth 2})
                (gcp.bigquery/discover :schema :gcp.bigquery/job {:depth 2})
                (gcp.bigquery/discover :schema :gcp.bigquery/query-string {:depth 2})
                (gcp.global/get-schema :gcp.bigquery/QueryWithTimeout)
                (gcp.global/explain :gcp.bigquery/QueryWithTimeout <args>)
  Related ops:  query, create-job
  Dev Knowledge API (if gcp/developer-knowledge is on classpath):
                (gcp.developer-knowledge/search-document-chunks
                  {:query \"query-with-timeout\"
                   :filter \"uri = \\\"https://docs.cloud.google.com/bigquery/*\\\"\"})
  Docs:         https://docs.cloud.google.com/bigquery/docs/running-queries"
  {:gcp/cmd :gcp.bigquery/QueryWithTimeout}
  ([cmd]
   (g/check-return! (:returns core/QueryWithTimeout-command)
                    (core/execute! (core/->QueryWithTimeout [cmd]))))
  ([query timeoutMs]
   (g/check-return! (:returns core/QueryWithTimeout-command)
                    (core/execute! (core/->QueryWithTimeout [query timeoutMs]))))
  ([configuration job timeoutMs]
   (g/check-return! (:returns core/QueryWithTimeout-command)
                    (core/execute! (core/->QueryWithTimeout [configuration job timeoutMs]))))
  ([client configuration job timeoutMs]
   (g/check-return! (:returns core/QueryWithTimeout-command)
                    (core/execute! (core/->QueryWithTimeout [client configuration job timeoutMs]))))
  ([client configuration job timeoutMs opts]
   (g/check-return! (:returns core/QueryWithTimeout-command)
                    (core/execute! (core/->QueryWithTimeout [client configuration job timeoutMs opts])))))

(defn wait-for
  "Blocks until the specified BigQuery job completes.

Semantics: Sync/Blocking · Read-only

Preferred:
  (gcp.bigquery/wait-for \"my-job-id\")
  (gcp.bigquery/wait-for nil \"my-job-id\")

Pitfalls:
  - Accepts :retryOptions and :bigQueryRetryConfig inside :opts.

Arities:
  1 arg:
    (gcp.bigquery/wait-for <cmd>)
    (gcp.bigquery/wait-for <job>)
  2 args:
    (gcp.bigquery/wait-for <job> <opts>)
    (gcp.bigquery/wait-for <client> <job>)
  3 args:
    (gcp.bigquery/wait-for <client> <job> <opts>)

Parameters:
  <client> :gcp.bigquery/client — A BigQuery client instance, BigQueryOptions map/instance, or nil for the default client.
  <cmd>    :gcp.bigquery/JobWaitFor — {:bigQueryRetryConfig :gcp.bigquery/BigQueryRetryConfig (opt), :bigquery :gcp.bigquery/client (opt), :jobId :gcp.bigquery/JobId (req), :retryOptions [:sequential :gcp.foreign.com.google.cloud/RetryOption] (opt)}
  <job>    :gcp.bigquery/job — A job ID string, JobId (map or instance), or a map containing :jobId.
  <opts>   :map

Returns:
  :gcp.bigquery/JobInfo or nil.

Examples:
  ;; Wait for a job to complete using default options
  (gcp.bigquery/wait-for \"my-job-id\")

See Also:
  Validate:     (gcp.bigquery/discover :validate 'wait-for [...])
  Schemas:      (gcp.bigquery/discover :schema :gcp.bigquery/JobInfo {:depth 2})
                (gcp.bigquery/discover :schema :gcp.bigquery/JobWaitFor {:depth 2})
                (gcp.bigquery/discover :schema :gcp.bigquery/client {:depth 2})
                (gcp.bigquery/discover :schema :gcp.bigquery/job {:depth 2})
                (gcp.global/get-schema :gcp.bigquery/JobWaitFor)
                (gcp.global/explain :gcp.bigquery/JobWaitFor <args>)
  Related ops:  get-job, done?, cancel-job
  Dev Knowledge API (if gcp/developer-knowledge is on classpath):
                (gcp.developer-knowledge/search-document-chunks
                  {:query \"wait-for\"
                   :filter \"uri = \\\"https://docs.cloud.google.com/bigquery/*\\\"\"})
  Docs:         https://docs.cloud.google.com/bigquery/docs/managing-jobs"
  {:gcp/cmd :gcp.bigquery/JobWaitFor}
  ([cmd]
   (g/check-return! (:returns core/JobWaitFor-command)
                    (core/execute! (core/->JobWaitFor [cmd]))))
  ([job opts]
   (g/check-return! (:returns core/JobWaitFor-command)
                    (core/execute! (core/->JobWaitFor [job opts]))))
  ([client job opts]
   (g/check-return! (:returns core/JobWaitFor-command)
                    (core/execute! (core/->JobWaitFor [client job opts])))))

#!----------------------------------------------------------------------------------------------------------------------
#! ROUTINES https://docs.cloud.google.com/bigquery/docs/routines

(defn create-routine
  "Creates a new BigQuery routine.

Semantics: Sync/Blocking · Create/Write

Preferred:
  (gcp.bigquery/create-routine {:routineInfo {:routineId {:dataset \"my_dataset\" :routine \"my_routine\"} :language \"SQL\" :body \"CREATE FUNCTION my_dataset.add(x INT64, y INT64) RETURNS INT64 AS (x + y);\"}})
  (gcp.bigquery/create-routine {:routineId {:dataset \"my_dataset\" :routine \"my_routine\"} :language \"SQL\" :body \"SELECT 1;\"} {:fields [\"ROUTINE_REFERENCE\"]})

Pitfalls:
  - RoutineId map requires :dataset and :routine keys (not :datasetId or :routineId).
  - Throws BigQueryException if the routine already exists or if the query/definition syntax is invalid.

Arities:
  1 arg:
    (gcp.bigquery/create-routine <cmd>)
    (gcp.bigquery/create-routine <routineInfo>)
  2 args:
    (gcp.bigquery/create-routine <client> <routineInfo>)
    (gcp.bigquery/create-routine <routineInfo> <opts>)
  3 args:
    (gcp.bigquery/create-routine <client> <routineInfo> <opts>)

Parameters:
  <client>      :gcp.bigquery/client — A BigQuery client instance, BigQueryOptions map/instance, or nil for the default client.
  <cmd>         :gcp.bigquery/RoutineCreate — {:bigquery :gcp.bigquery/client (opt), :opts :gcp.bigquery/BigQuery.RoutineOption (opt), :routineInfo :gcp.bigquery/RoutineInfo (req)}
  <opts>        :gcp.bigquery/BigQuery.RoutineOption — Class for specifying routine get, create and update options.
                  :fields [:sequential [\"ARGUMENTS\" \"CREATION_TIME\" \"DEFINITION_BODY\" \"ETAG\" \"IMPORTED_LIBRARIES\" \"LANGUAGE\" \"LAST_MODIFIED_TIME\" \"RETURN_TYPE\" \"ROUTINE_REFERENCE\" \"ROUTINE_TYPE\"]] (opt) — Returns an option to specify the routine's fields to be returned by the RPC call.
  <routineInfo> :gcp.bigquery/RoutineInfo — Google BigQuery routine information.

Returns:
  :gcp.bigquery/RoutineInfo.

Examples:
  ;; Create a SQL function routine using a command map
  (gcp.bigquery/create-routine {:routineInfo {:routineId {:dataset \"my_dataset\" :routine \"my_routine\"} :language \"SQL\" :body \"CREATE FUNCTION my_dataset.add(x INT64, y INT64) RETURNS INT64 AS (x + y);\"}})
  ;; Create a routine specifying return field options
  (gcp.bigquery/create-routine {:routineId {:dataset \"my_dataset\" :routine \"my_routine\"} :language \"SQL\" :body \"SELECT 1;\"} {:fields [\"ROUTINE_REFERENCE\"]})

See Also:
  Validate:     (gcp.bigquery/discover :validate 'create-routine [...])
  Schemas:      (gcp.bigquery/discover :schema :gcp.bigquery/BigQuery.RoutineOption {:depth 2})
                (gcp.bigquery/discover :schema :gcp.bigquery/RoutineCreate {:depth 2})
                (gcp.bigquery/discover :schema :gcp.bigquery/RoutineInfo {:depth 2})
                (gcp.bigquery/discover :schema :gcp.bigquery/client {:depth 2})
                (gcp.global/get-schema :gcp.bigquery/RoutineCreate)
                (gcp.global/explain :gcp.bigquery/RoutineCreate <args>)
  Related ops:  get-routine, update-routine
  Dev Knowledge API (if gcp/developer-knowledge is on classpath):
                (gcp.developer-knowledge/search-document-chunks
                  {:query \"create-routine\"
                   :filter \"uri = \\\"https://docs.cloud.google.com/bigquery/*\\\"\"})
  Docs:         https://docs.cloud.google.com/bigquery/docs/routines
                https://docs.cloud.google.com/bigquery/docs/reference/rest/v2/routines/insert"
  {:gcp/cmd :gcp.bigquery/RoutineCreate}
  ([cmd]
   (g/check-return! (:returns core/RoutineCreate-command)
                    (core/execute! (core/->RoutineCreate [cmd]))))
  ([client routineInfo]
   (g/check-return! (:returns core/RoutineCreate-command)
                    (core/execute! (core/->RoutineCreate [client routineInfo]))))
  ([client routineInfo opts]
   (g/check-return! (:returns core/RoutineCreate-command)
                    (core/execute! (core/->RoutineCreate [client routineInfo opts])))))

(defn ^boolean delete-routine
  "Deletes a BigQuery routine; returns true if deleted, false if not found.

Semantics: Sync/Blocking · Destructive

Preferred:
  (gcp.bigquery/delete-routine {:routineId {:dataset \"my_dataset\" :routine \"my_routine\"}})
  (gcp.bigquery/delete-routine \"my_dataset\" \"my_routine\")

Arities:
  1 arg:
    (gcp.bigquery/delete-routine <cmd>)
    (gcp.bigquery/delete-routine <routine:routine>)
  2 args:
    (gcp.bigquery/delete-routine <client> <routine:routine>)
    (gcp.bigquery/delete-routine <dataset> <routine>)
  3 args:
    (gcp.bigquery/delete-routine <client> <dataset> <routine>)
    (gcp.bigquery/delete-routine <project> <dataset> <routine>)
  4 args:
    (gcp.bigquery/delete-routine <client> <project> <dataset> <routine>)

Parameters:
  <client>  :gcp.bigquery/client — A BigQuery client instance, BigQueryOptions map/instance, or nil for the default client.
  <cmd>     :gcp.bigquery/RoutineDelete — {:bigquery :gcp.bigquery/client (opt), :routineId :gcp.bigquery/RoutineId (req)}
  <dataset> :non-empty-string — Non-empty string.
  <project> :non-empty-string — Non-empty string.
  <routine> :non-empty-string — Non-empty string.
            (in branches marked <routine:routine>: :gcp.bigquery/routine — A RoutineId (map or instance), or a map containing :routineId.)

Returns:
  :boolean.

Examples:
  ;; Delete a routine using dataset and routine names
  (gcp.bigquery/delete-routine \"my_dataset\" \"my_routine\")

See Also:
  Validate:     (gcp.bigquery/discover :validate 'delete-routine [...])
  Schemas:      (gcp.bigquery/discover :schema :gcp.bigquery/RoutineDelete {:depth 2})
                (gcp.bigquery/discover :schema :gcp.bigquery/client {:depth 2})
                (gcp.bigquery/discover :schema :gcp.bigquery/routine {:depth 2})
                (gcp.global/get-schema :gcp.bigquery/RoutineDelete)
                (gcp.global/explain :gcp.bigquery/RoutineDelete <args>)
  Related ops:  get-routine, list-routines
  Dev Knowledge API (if gcp/developer-knowledge is on classpath):
                (gcp.developer-knowledge/search-document-chunks
                  {:query \"delete-routine\"
                   :filter \"uri = \\\"https://docs.cloud.google.com/bigquery/*\\\"\"})
  Docs:         https://docs.cloud.google.com/bigquery/docs/reference/rest/v2/routines/delete"
  {:gcp/cmd :gcp.bigquery/RoutineDelete}
  ([cmd]
   (g/check-return! (:returns core/RoutineDelete-command)
                    (core/execute! (core/->RoutineDelete [cmd]))))
  ([client routine]
   (g/check-return! (:returns core/RoutineDelete-command)
                    (core/execute! (core/->RoutineDelete [client routine]))))
  ([client dataset routine]
   (g/check-return! (:returns core/RoutineDelete-command)
                    (core/execute! (core/->RoutineDelete [client dataset routine]))))
  ([client project dataset routine]
   (g/check-return! (:returns core/RoutineDelete-command)
                    (core/execute! (core/->RoutineDelete [client project dataset routine])))))

(defn get-routine
  "Fetches metadata for a BigQuery routine, or nil if absent.

Semantics: Sync/Blocking · Read-only

Preferred:
  (gcp.bigquery/get-routine \"my_dataset\" \"my_routine\")
  (gcp.bigquery/get-routine \"my_project\" \"my_dataset\" \"my_routine\")

Pitfalls:
  - Returns nil if the routine is not found rather than throwing an exception.

Arities:
  1 arg:
    (gcp.bigquery/get-routine <cmd>)
    (gcp.bigquery/get-routine <routine:routine>)
  2 args:
    (gcp.bigquery/get-routine <client> <routine:routine>)
    (gcp.bigquery/get-routine <dataset> <routine>)
    (gcp.bigquery/get-routine <routine:routine> <opts>)
  3 args:
    (gcp.bigquery/get-routine <client> <dataset> <routine>)
    (gcp.bigquery/get-routine <client> <routine:routine> <opts>)
    (gcp.bigquery/get-routine <project> <dataset> <routine>)
    (gcp.bigquery/get-routine <dataset> <routine> <opts>)
  4 args:
    (gcp.bigquery/get-routine <client> <project> <dataset> <routine>)
    (gcp.bigquery/get-routine <client> <dataset> <routine> <opts>)
  5 args:
    (gcp.bigquery/get-routine <client> <project> <dataset> <routine> <opts>)

Parameters:
  <client>  :gcp.bigquery/client — A BigQuery client instance, BigQueryOptions map/instance, or nil for the default client.
  <cmd>     :gcp.bigquery/RoutineGet — {:bigquery :gcp.bigquery/client (opt), :opts :gcp.bigquery/BigQuery.RoutineOption (opt), :routineId :gcp.bigquery/RoutineId (req)}
  <dataset> :non-empty-string — Non-empty string.
  <opts>    :gcp.bigquery/BigQuery.RoutineOption — Class for specifying routine get, create and update options.
              :fields [:sequential [\"ARGUMENTS\" \"CREATION_TIME\" \"DEFINITION_BODY\" \"ETAG\" \"IMPORTED_LIBRARIES\" \"LANGUAGE\" \"LAST_MODIFIED_TIME\" \"RETURN_TYPE\" \"ROUTINE_REFERENCE\" \"ROUTINE_TYPE\"]] (opt) — Returns an option to specify the routine's fields to be returned by the RPC call.
  <project> :non-empty-string — Non-empty string.
  <routine> :non-empty-string — Non-empty string.
            (in branches marked <routine:routine>: :gcp.bigquery/routine — A RoutineId (map or instance), or a map containing :routineId.)

Returns:
  :gcp.bigquery/RoutineInfo or nil.

Examples:
  ;; Get a routine by dataset and routine name
  (gcp.bigquery/get-routine \"my_dataset\" \"my_routine\")

See Also:
  Validate:     (gcp.bigquery/discover :validate 'get-routine [...])
  Schemas:      (gcp.bigquery/discover :schema :gcp.bigquery/BigQuery.RoutineOption {:depth 2})
                (gcp.bigquery/discover :schema :gcp.bigquery/RoutineGet {:depth 2})
                (gcp.bigquery/discover :schema :gcp.bigquery/RoutineInfo {:depth 2})
                (gcp.bigquery/discover :schema :gcp.bigquery/client {:depth 2})
                (gcp.bigquery/discover :schema :gcp.bigquery/routine {:depth 2})
                (gcp.global/get-schema :gcp.bigquery/RoutineGet)
                (gcp.global/explain :gcp.bigquery/RoutineGet <args>)
  Related ops:  list-routines, create-routine, update-routine, delete-routine
  Dev Knowledge API (if gcp/developer-knowledge is on classpath):
                (gcp.developer-knowledge/search-document-chunks
                  {:query \"get-routine\"
                   :filter \"uri = \\\"https://docs.cloud.google.com/bigquery/*\\\"\"})
  Docs:         https://docs.cloud.google.com/bigquery/docs/routines
                https://docs.cloud.google.com/bigquery/docs/reference/rest/v2/routines/get"
  {:gcp/cmd :gcp.bigquery/RoutineGet}
  ([cmd]
   (g/check-return! (:returns core/RoutineGet-command)
                    (core/execute! (core/->RoutineGet [cmd]))))
  ([client routine]
   (g/check-return! (:returns core/RoutineGet-command)
                    (core/execute! (core/->RoutineGet [client routine]))))
  ([client dataset routine]
   (g/check-return! (:returns core/RoutineGet-command)
                    (core/execute! (core/->RoutineGet [client dataset routine]))))
  ([client project dataset routine]
   (g/check-return! (:returns core/RoutineGet-command)
                    (core/execute! (core/->RoutineGet [client project dataset routine]))))
  ([client project dataset routine opts]
   (g/check-return! (:returns core/RoutineGet-command)
                    (core/execute! (core/->RoutineGet [client project dataset routine opts])))))

(defn list-routines
  "Returns a lazy sequence of routines (UDFs, TVFs, procedures) in a dataset.

Semantics: Lazy seq · Read-only

Preferred:
  (gcp.bigquery/list-routines \"my-dataset\" {:pageSize 50})
  (gcp.bigquery/list-routines \\\" my-project \\\" \\\" my-dataset \\\")

Arities:
  1 arg:
    (gcp.bigquery/list-routines <cmd>)
    (gcp.bigquery/list-routines <dataset>)
  2 args:
    (gcp.bigquery/list-routines <project> <dataset:string>)
    (gcp.bigquery/list-routines <dataset> <opts>)
    (gcp.bigquery/list-routines <client> <dataset>)
  3 args:
    (gcp.bigquery/list-routines <client> <project> <dataset:string>)
    (gcp.bigquery/list-routines <client> <dataset> <opts>)
    (gcp.bigquery/list-routines <project> <dataset:string> <opts>)
  4 args:
    (gcp.bigquery/list-routines <client> <project> <dataset:string> <opts>)

Parameters:
  <client>  :gcp.bigquery/client — A BigQuery client instance, BigQueryOptions map/instance, or nil for the default client.
  <cmd>     :gcp.bigquery/RoutineList — {:bigquery :gcp.bigquery/client (opt), :datasetId :gcp.bigquery/DatasetId (req), :opts :gcp.bigquery/BigQuery.RoutineListOption (opt)}
  <dataset> :gcp.bigquery/dataset — A DatasetId (map or instance), or a map containing :datasetId.
            (in branches marked <dataset:string>: :non-empty-string — Non-empty string.)
  <opts>    :gcp.bigquery/BigQuery.RoutineListOption — Class for specifying routine list options.
              :pageSize  :int (opt) — Returns an option to specify the maximum number of routines returned per page.
              :pageToken :string (opt) — Returns an option to specify the page token from which to start listing routines.
  <project> :non-empty-string — Non-empty string.

Returns:
  lazy-seq of :gcp.bigquery/RoutineInfo.

Examples:
  ;; List routines in a dataset with options
  (gcp.bigquery/list-routines \"my-dataset\" {:pageSize 10})
  (gcp.bigquery/list-routines \\\" my-project \\\" \\\" my-dataset \\\")

See Also:
  Validate:     (gcp.bigquery/discover :validate 'list-routines [...])
  Schemas:      (gcp.bigquery/discover :schema :gcp.bigquery/BigQuery.RoutineListOption {:depth 2})
                (gcp.bigquery/discover :schema :gcp.bigquery/RoutineInfo {:depth 2})
                (gcp.bigquery/discover :schema :gcp.bigquery/RoutineList {:depth 2})
                (gcp.bigquery/discover :schema :gcp.bigquery/client {:depth 2})
                (gcp.bigquery/discover :schema :gcp.bigquery/dataset {:depth 2})
                (gcp.global/get-schema :gcp.bigquery/RoutineList)
                (gcp.global/explain :gcp.bigquery/RoutineList <args>)
  Related ops:  get-routine, create-routine, delete-routine
  Dev Knowledge API (if gcp/developer-knowledge is on classpath):
                (gcp.developer-knowledge/search-document-chunks
                  {:query \"list-routines\"
                   :filter \"uri = \\\"https://docs.cloud.google.com/bigquery/*\\\"\"})
  Docs:         https://docs.cloud.google.com/bigquery/docs/routines
                https://docs.cloud.google.com/bigquery/docs/reference/rest/v2/routines/list"
  {:gcp/cmd :gcp.bigquery/RoutineList}
  ([cmd]
   (g/check-return! (:returns core/RoutineList-command)
                    (core/execute! (core/->RoutineList [cmd]))))
  ([project dataset]
   (g/check-return! (:returns core/RoutineList-command)
                    (core/execute! (core/->RoutineList [project dataset]))))
  ([client project dataset]
   (g/check-return! (:returns core/RoutineList-command)
                    (core/execute! (core/->RoutineList [client project dataset]))))
  ([client project dataset opts]
   (g/check-return! (:returns core/RoutineList-command)
                    (core/execute! (core/->RoutineList [client project dataset opts])))))

(defn update-routine
  "Updates an existing BigQuery routine.

Semantics: Sync/Blocking · Update/Mutate

Preferred:
  (gcp.bigquery/update-routine {:routineInfo {:routineId {:dataset \"my_dataset\" :routine \"my_routine\"} :body \"SELECT 1\"}})
  (gcp.bigquery/update-routine {:routineId {:dataset \"my_dataset\" :routine \"my_routine\"} :body \"SELECT 1\"} {:fields [\"ROUTINE_REFERENCE\" \"DEFINITION_BODY\"]})

Pitfalls:
  - Requires bigquery.routines.update IAM permission on the target dataset and routine.
  - Map keys must use camelCase formatting (e.g. :routineId, :routineType).

Arities:
  1 arg:
    (gcp.bigquery/update-routine <cmd>)
    (gcp.bigquery/update-routine <routineInfo>)
  2 args:
    (gcp.bigquery/update-routine <client> <routineInfo>)
    (gcp.bigquery/update-routine <routineInfo> <opts>)
  3 args:
    (gcp.bigquery/update-routine <client> <routineInfo> <opts>)

Parameters:
  <client>      :gcp.bigquery/client — A BigQuery client instance, BigQueryOptions map/instance, or nil for the default client.
  <cmd>         :gcp.bigquery/RoutineUpdate — {:bigquery :gcp.bigquery/client (opt), :opts :gcp.bigquery/BigQuery.RoutineOption (opt), :routineInfo :gcp.bigquery/RoutineInfo (req)}
  <opts>        :gcp.bigquery/BigQuery.RoutineOption — Class for specifying routine get, create and update options.
                  :fields [:sequential [\"ARGUMENTS\" \"CREATION_TIME\" \"DEFINITION_BODY\" \"ETAG\" \"IMPORTED_LIBRARIES\" \"LANGUAGE\" \"LAST_MODIFIED_TIME\" \"RETURN_TYPE\" \"ROUTINE_REFERENCE\" \"ROUTINE_TYPE\"]] (opt) — Returns an option to specify the routine's fields to be returned by the RPC call.
  <routineInfo> :gcp.bigquery/RoutineInfo — Google BigQuery routine information.

Returns:
  :gcp.bigquery/RoutineInfo.

Examples:
  ;; Update routine definition using a single command map
  (gcp.bigquery/update-routine {:routineInfo {:routineId {:dataset \"my_dataset\" :routine \"my_routine\"} :body \"SELECT 1\"}})
  ;; Update routine definition and specify which fields to return in the response
  (gcp.bigquery/update-routine {:routineId {:dataset \"my_dataset\" :routine \"my_routine\"} :body \"SELECT 1\"} {:fields [\"ROUTINE_REFERENCE\" \"DEFINITION_BODY\"]})

See Also:
  Validate:     (gcp.bigquery/discover :validate 'update-routine [...])
  Schemas:      (gcp.bigquery/discover :schema :gcp.bigquery/BigQuery.RoutineOption {:depth 2})
                (gcp.bigquery/discover :schema :gcp.bigquery/RoutineInfo {:depth 2})
                (gcp.bigquery/discover :schema :gcp.bigquery/RoutineUpdate {:depth 2})
                (gcp.bigquery/discover :schema :gcp.bigquery/client {:depth 2})
                (gcp.global/get-schema :gcp.bigquery/RoutineUpdate)
                (gcp.global/explain :gcp.bigquery/RoutineUpdate <args>)
  Related ops:  get-routine, create-routine
  Dev Knowledge API (if gcp/developer-knowledge is on classpath):
                (gcp.developer-knowledge/search-document-chunks
                  {:query \"update-routine\"
                   :filter \"uri = \\\"https://docs.cloud.google.com/bigquery/*\\\"\"})
  Docs:         https://docs.cloud.google.com/bigquery/docs/routines
                https://docs.cloud.google.com/bigquery/docs/reference/rest/v2/routines/update"
  {:gcp/cmd :gcp.bigquery/RoutineUpdate}
  ([cmd]
   (g/check-return! (:returns core/RoutineUpdate-command)
                    (core/execute! (core/->RoutineUpdate [cmd]))))
  ([client routineInfo]
   (g/check-return! (:returns core/RoutineUpdate-command)
                    (core/execute! (core/->RoutineUpdate [client routineInfo]))))
  ([client routineInfo opts]
   (g/check-return! (:returns core/RoutineUpdate-command)
                    (core/execute! (core/->RoutineUpdate [client routineInfo opts])))))

#!----------------------------------------------------------------------------------------------------------------------
#! MODELS https://docs.cloud.google.com/bigquery/docs/bqml-introduction

(defn ^boolean delete-model
  "Deletes a BigQuery ML model; returns true if deleted, false if not found.

Semantics: Sync/Blocking · Destructive

Preferred:
  (gcp.bigquery/delete-model {:modelId {:dataset \"my_dataset\" :model \"my_model\"}})
  (gcp.bigquery/delete-model \"my_dataset\" \"my_model\")

Arities:
  1 arg:
    (gcp.bigquery/delete-model <cmd>)
    (gcp.bigquery/delete-model <model:model>)
  2 args:
    (gcp.bigquery/delete-model <client> <model:model>)
    (gcp.bigquery/delete-model <dataset> <model>)
  3 args:
    (gcp.bigquery/delete-model <client> <dataset> <model>)
    (gcp.bigquery/delete-model <project> <dataset> <model>)
  4 args:
    (gcp.bigquery/delete-model <client> <project> <dataset> <model>)

Parameters:
  <client>  :gcp.bigquery/client — A BigQuery client instance, BigQueryOptions map/instance, or nil for the default client.
  <cmd>     :gcp.bigquery/ModelDelete — {:bigquery :gcp.bigquery/client (opt), :modelId :gcp.bigquery/ModelId (req)}
  <dataset> :non-empty-string — Non-empty string.
  <model>   :non-empty-string — Non-empty string.
            (in branches marked <model:model>: :gcp.bigquery/model — A ModelId (map or instance), or a map containing :modelId.)
  <project> :non-empty-string — Non-empty string.

Returns:
  :boolean.

Examples:
  ;; Delete a model using dataset and model names
  (gcp.bigquery/delete-model \"my_dataset\" \"my_model\")
  ;; Delete a model using a model command map with an explicit project ID
  (gcp.bigquery/delete-model {:modelId {:project \"my_project\" :dataset \"my_dataset\" :model \"my_model\"}})

See Also:
  Validate:     (gcp.bigquery/discover :validate 'delete-model [...])
  Schemas:      (gcp.bigquery/discover :schema :gcp.bigquery/ModelDelete {:depth 2})
                (gcp.bigquery/discover :schema :gcp.bigquery/client {:depth 2})
                (gcp.bigquery/discover :schema :gcp.bigquery/model {:depth 2})
                (gcp.global/get-schema :gcp.bigquery/ModelDelete)
                (gcp.global/explain :gcp.bigquery/ModelDelete <args>)
  Related ops:  get-model, list-models
  Dev Knowledge API (if gcp/developer-knowledge is on classpath):
                (gcp.developer-knowledge/search-document-chunks
                  {:query \"delete-model\"
                   :filter \"uri = \\\"https://docs.cloud.google.com/bigquery/*\\\"\"})
  Docs:         https://docs.cloud.google.com/bigquery/docs/reference/rest/v2/models/delete"
  {:gcp/cmd :gcp.bigquery/ModelDelete}
  ([cmd]
   (g/check-return! (:returns core/ModelDelete-command)
                    (core/execute! (core/->ModelDelete [cmd]))))
  ([client model]
   (g/check-return! (:returns core/ModelDelete-command)
                    (core/execute! (core/->ModelDelete [client model]))))
  ([client dataset model]
   (g/check-return! (:returns core/ModelDelete-command)
                    (core/execute! (core/->ModelDelete [client dataset model]))))
  ([client project dataset model]
   (g/check-return! (:returns core/ModelDelete-command)
                    (core/execute! (core/->ModelDelete [client project dataset model])))))

(defn get-model
  "Fetches metadata for a BigQuery ML model, or nil if absent.

Semantics: Sync/Blocking · Read-only

Preferred:
  (gcp.bigquery/get-model \"my_dataset\" \"my_model\")
  (gcp.bigquery/get-model \"my_project\" \"my_dataset\" \"my_model\")

Pitfalls:
  - Returns nil when the model is not found rather than throwing a 404 exception.

Arities:
  1 arg:
    (gcp.bigquery/get-model <cmd>)
    (gcp.bigquery/get-model <model:model>)
  2 args:
    (gcp.bigquery/get-model <client> <model:model>)
    (gcp.bigquery/get-model <dataset> <model>)
    (gcp.bigquery/get-model <model:model> <opts>)
  3 args:
    (gcp.bigquery/get-model <client> <dataset> <model>)
    (gcp.bigquery/get-model <client> <model:model> <opts>)
    (gcp.bigquery/get-model <project> <dataset> <model>)
    (gcp.bigquery/get-model <dataset> <model> <opts>)
  4 args:
    (gcp.bigquery/get-model <client> <project> <dataset> <model>)
    (gcp.bigquery/get-model <client> <dataset> <model> <opts>)
  5 args:
    (gcp.bigquery/get-model <client> <project> <dataset> <model> <opts>)

Parameters:
  <client>  :gcp.bigquery/client — A BigQuery client instance, BigQueryOptions map/instance, or nil for the default client.
  <cmd>     :gcp.bigquery/ModelGet — {:bigquery :gcp.bigquery/client (opt), :modelId :gcp.bigquery/ModelId (req), :opts :gcp.bigquery/BigQuery.ModelOption (opt)}
  <dataset> :non-empty-string — Non-empty string.
  <model>   :non-empty-string — Non-empty string.
            (in branches marked <model:model>: :gcp.bigquery/model — A ModelId (map or instance), or a map containing :modelId.)
  <opts>    :gcp.bigquery/BigQuery.ModelOption — Class for specifying model get, create and update options.
              :fields [:sequential [\"CREATION_TIME\" \"DESCRIPTION\" \"ETAG\" \"EXPIRATION_TIME\" \"FRIENDLY_NAME\" \"LABELS\" \"LAST_MODIFIED_TIME\" \"LOCATION\" \"MODEL_REFERENCE\" \"TRAINING_RUNS\" \"LABEL_COLUMNS\" \"FEATURE_COLUMNS\" \"TYPE\"]] (opt) — Returns an option to specify the model's fields to be returned by the RPC call.
  <project> :non-empty-string — Non-empty string.

Returns:
  :gcp.bigquery/ModelInfo or nil.

Examples:
  ;; Fetch model metadata specifying restricted return fields
  (gcp.bigquery/get-model \"my_dataset\" \"my_model\" {:fields [\"FRIENDLY_NAME\" \"DESCRIPTION\"]})

See Also:
  Validate:     (gcp.bigquery/discover :validate 'get-model [...])
  Schemas:      (gcp.bigquery/discover :schema :gcp.bigquery/BigQuery.ModelOption {:depth 2})
                (gcp.bigquery/discover :schema :gcp.bigquery/ModelGet {:depth 2})
                (gcp.bigquery/discover :schema :gcp.bigquery/ModelInfo {:depth 2})
                (gcp.bigquery/discover :schema :gcp.bigquery/client {:depth 2})
                (gcp.bigquery/discover :schema :gcp.bigquery/model {:depth 2})
                (gcp.global/get-schema :gcp.bigquery/ModelGet)
                (gcp.global/explain :gcp.bigquery/ModelGet <args>)
  Related ops:  list-models, update-model, delete-model
  Dev Knowledge API (if gcp/developer-knowledge is on classpath):
                (gcp.developer-knowledge/search-document-chunks
                  {:query \"get-model\"
                   :filter \"uri = \\\"https://docs.cloud.google.com/bigquery/*\\\"\"})
  Docs:         https://docs.cloud.google.com/bigquery/docs/reference/rest/v2/models/get"
  {:gcp/cmd :gcp.bigquery/ModelGet}
  ([cmd]
   (g/check-return! (:returns core/ModelGet-command)
                    (core/execute! (core/->ModelGet [cmd]))))
  ([client model]
   (g/check-return! (:returns core/ModelGet-command)
                    (core/execute! (core/->ModelGet [client model]))))
  ([client dataset model]
   (g/check-return! (:returns core/ModelGet-command)
                    (core/execute! (core/->ModelGet [client dataset model]))))
  ([client project dataset model]
   (g/check-return! (:returns core/ModelGet-command)
                    (core/execute! (core/->ModelGet [client project dataset model]))))
  ([client project dataset model opts]
   (g/check-return! (:returns core/ModelGet-command)
                    (core/execute! (core/->ModelGet [client project dataset model opts])))))

(defn list-models
  "Returns a lazy sequence of BigQuery ML models in a dataset.

Semantics: Lazy seq · Read-only

Preferred:
  (gcp.bigquery/list-models \"my_dataset\")
  (gcp.bigquery/list-models \"my_project\" \"my_dataset\" {:pageSize 50})

Arities:
  1 arg:
    (gcp.bigquery/list-models <cmd>)
    (gcp.bigquery/list-models <dataset>)
  2 args:
    (gcp.bigquery/list-models <project> <dataset>)
    (gcp.bigquery/list-models <client> <dataset>)
    (gcp.bigquery/list-models <dataset> <opts>)
  3 args:
    (gcp.bigquery/list-models <client> <project> <dataset>)
    (gcp.bigquery/list-models <client> <dataset> <opts>)
    (gcp.bigquery/list-models <project> <dataset> <opts>)
  4 args:
    (gcp.bigquery/list-models <client> <project> <dataset:string> <opts>)

Parameters:
  <client>  :gcp.bigquery/client — A BigQuery client instance, BigQueryOptions map/instance, or nil for the default client.
  <cmd>     :gcp.bigquery/ModelList — {:bigquery :gcp.bigquery/client (opt), :datasetId :gcp.bigquery/DatasetId (req), :opts :gcp.bigquery/BigQuery.ModelListOption (opt)}
  <dataset> :gcp.bigquery/dataset — A DatasetId (map or instance), or a map containing :datasetId.
            (in branches marked <dataset:string>: :non-empty-string — Non-empty string.)
  <opts>    :gcp.bigquery/BigQuery.ModelListOption — Class for specifying model list options.
              :pageSize  :int (opt) — Returns an option to specify the maximum number of models returned per page.
              :pageToken :string (opt) — Returns an option to specify the page token from which to start listing models.
  <project> :non-empty-string — Non-empty string.

Returns:
  lazy-seq of :gcp.bigquery/ModelInfo.

Examples:
  ;; List models in a dataset with a page size limit
  (gcp.bigquery/list-models \"my_project\" \"my_dataset\" {:pageSize 10})

See Also:
  Validate:     (gcp.bigquery/discover :validate 'list-models [...])
  Schemas:      (gcp.bigquery/discover :schema :gcp.bigquery/BigQuery.ModelListOption {:depth 2})
                (gcp.bigquery/discover :schema :gcp.bigquery/ModelInfo {:depth 2})
                (gcp.bigquery/discover :schema :gcp.bigquery/ModelList {:depth 2})
                (gcp.bigquery/discover :schema :gcp.bigquery/client {:depth 2})
                (gcp.bigquery/discover :schema :gcp.bigquery/dataset {:depth 2})
                (gcp.global/get-schema :gcp.bigquery/ModelList)
                (gcp.global/explain :gcp.bigquery/ModelList <args>)
  Related ops:  get-model, update-model, delete-model
  Dev Knowledge API (if gcp/developer-knowledge is on classpath):
                (gcp.developer-knowledge/search-document-chunks
                  {:query \"list-models\"
                   :filter \"uri = \\\"https://docs.cloud.google.com/bigquery/*\\\"\"})
  Docs:         https://docs.cloud.google.com/bigquery/docs/bqml-introduction
                https://docs.cloud.google.com/bigquery/docs/reference/rest/v2/models/list"
  {:gcp/cmd :gcp.bigquery/ModelList}
  ([cmd]
   (g/check-return! (:returns core/ModelList-command)
                    (core/execute! (core/->ModelList [cmd]))))
  ([project dataset]
   (g/check-return! (:returns core/ModelList-command)
                    (core/execute! (core/->ModelList [project dataset]))))
  ([client project dataset]
   (g/check-return! (:returns core/ModelList-command)
                    (core/execute! (core/->ModelList [client project dataset]))))
  ([client project dataset opts]
   (g/check-return! (:returns core/ModelList-command)
                    (core/execute! (core/->ModelList [client project dataset opts])))))

(defn update-model
  "Updates metadata on an existing BigQuery ML model.

Semantics: Sync/Blocking · Update/Mutate

Preferred:
  (gcp.bigquery/update-model {:modelInfo {:modelId {:dataset \"my_dataset\", :model \"my_model\"}, :description \"Updated model description\"}})
  (gcp.bigquery/update-model {:modelId {:dataset \"my_dataset\", :model \"my_model\"}, :description \"Updated description\"} {:fields [\"DESCRIPTION\"]})

Pitfalls:
  - :modelId with :dataset and :model is required in modelInfo.
  - Map options use exact camelCase keys (e.g., :modelId, :friendlyName, :expirationTime).

Arities:
  1 arg:
    (gcp.bigquery/update-model <cmd>)
    (gcp.bigquery/update-model <modelInfo>)
  2 args:
    (gcp.bigquery/update-model <client> <modelInfo>)
    (gcp.bigquery/update-model <modelInfo> <opts>)
  3 args:
    (gcp.bigquery/update-model <client> <modelInfo> <opts>)

Parameters:
  <client>    :gcp.bigquery/client — A BigQuery client instance, BigQueryOptions map/instance, or nil for the default client.
  <cmd>       :gcp.bigquery/ModelUpdate — {:bigquery :gcp.bigquery/client (opt), :modelInfo :gcp.bigquery/ModelInfo (req), :opts :gcp.bigquery/BigQuery.ModelOption (opt)}
  <modelInfo> :gcp.bigquery/ModelInfo — Google BigQuery ML model information.
  <opts>      :gcp.bigquery/BigQuery.ModelOption — Class for specifying model get, create and update options.
                :fields [:sequential [\"CREATION_TIME\" \"DESCRIPTION\" \"ETAG\" \"EXPIRATION_TIME\" \"FRIENDLY_NAME\" \"LABELS\" \"LAST_MODIFIED_TIME\" \"LOCATION\" \"MODEL_REFERENCE\" \"TRAINING_RUNS\" \"LABEL_COLUMNS\" \"FEATURE_COLUMNS\" \"TYPE\"]] (opt) — Returns an option to specify the model's fields to be returned by the RPC call.

Returns:
  :gcp.bigquery/ModelInfo.

Examples:
  ;; Update model description and friendly name
  (gcp.bigquery/update-model
    {:modelId {:dataset \"my_dataset\", :model \"my_model\"}
     :description \"Updated ML model description\"
     :friendlyName \"My Updated Model\"})
  ;; Update model expiration time specifying return fields
  (gcp.bigquery/update-model
    nil
    {:modelId {:dataset \"my_dataset\", :model \"my_model\"}
     :expirationTime 1735689600000}
    {:fields [\"EXPIRATION_TIME\"]})

See Also:
  Validate:     (gcp.bigquery/discover :validate 'update-model [...])
  Schemas:      (gcp.bigquery/discover :schema :gcp.bigquery/BigQuery.ModelOption {:depth 2})
                (gcp.bigquery/discover :schema :gcp.bigquery/ModelInfo {:depth 2})
                (gcp.bigquery/discover :schema :gcp.bigquery/ModelUpdate {:depth 2})
                (gcp.bigquery/discover :schema :gcp.bigquery/client {:depth 2})
                (gcp.global/get-schema :gcp.bigquery/ModelUpdate)
                (gcp.global/explain :gcp.bigquery/ModelUpdate <args>)
  Related ops:  get-model, list-models
  Dev Knowledge API (if gcp/developer-knowledge is on classpath):
                (gcp.developer-knowledge/search-document-chunks
                  {:query \"update-model\"
                   :filter \"uri = \\\"https://docs.cloud.google.com/bigquery/*\\\"\"})
  Docs:         https://docs.cloud.google.com/bigquery/docs/reference/rest/v2/models/patch"
  {:gcp/cmd :gcp.bigquery/ModelUpdate}
  ([cmd]
   (g/check-return! (:returns core/ModelUpdate-command)
                    (core/execute! (core/->ModelUpdate [cmd]))))
  ([client modelInfo]
   (g/check-return! (:returns core/ModelUpdate-command)
                    (core/execute! (core/->ModelUpdate [client modelInfo]))))
  ([client modelInfo opts]
   (g/check-return! (:returns core/ModelUpdate-command)
                    (core/execute! (core/->ModelUpdate [client modelInfo opts])))))

#!----------------------------------------------------------------------------------------------------------------------
#! IAM https://docs.cloud.google.com/bigquery/docs/access-control

(defn get-iam-policy
  "Returns the IAM policy for a BigQuery table.

Semantics: Sync/Blocking · Read-only

Preferred:
  (gcp.bigquery/get-iam-policy {:tableId {:dataset \"example\", :table \"example\"}})

Arities:
  1 arg:
    (gcp.bigquery/get-iam-policy <cmd>)
    (gcp.bigquery/get-iam-policy <table:table>)
  2 args:
    (gcp.bigquery/get-iam-policy <client> <table:table>)
    (gcp.bigquery/get-iam-policy <dataset> <table>)
    (gcp.bigquery/get-iam-policy <table:table> <opts>)
  3 args:
    (gcp.bigquery/get-iam-policy <client> <dataset> <table>)
    (gcp.bigquery/get-iam-policy <client> <table:table> <opts>)
    (gcp.bigquery/get-iam-policy <project> <dataset> <table>)
    (gcp.bigquery/get-iam-policy <dataset> <table> <opts>)
  4 args:
    (gcp.bigquery/get-iam-policy <client> <project> <dataset> <table>)
    (gcp.bigquery/get-iam-policy <client> <dataset> <table> <opts>)
  5 args:
    (gcp.bigquery/get-iam-policy <client> <project> <dataset> <table> <opts>)

Parameters:
  <client>  :gcp.bigquery/client — A BigQuery client instance, BigQueryOptions map/instance, or nil for the default client.
  <cmd>     :gcp.bigquery/IamPolicyGet — {:bigquery :gcp.bigquery/client (opt), :opts :gcp.bigquery/BigQuery.IAMOption (opt), :tableId :gcp.bigquery/TableId (req)}
  <dataset> :non-empty-string — Non-empty string.
  <opts>    :gcp.bigquery/BigQuery.IAMOption
              :requestedPolicyVersion :int (opt)
  <project> :non-empty-string — Non-empty string.
  <table>   :non-empty-string — Non-empty string.
            (in branches marked <table:table>: :gcp.bigquery/table — A TableId (map or instance), or a map containing :tableId.)

Returns:
  :gcp.foreign.com.google.cloud/Policy.

See Also:
  Validate:     (gcp.bigquery/discover :validate 'get-iam-policy [...])
  Schemas:      (gcp.bigquery/discover :schema :gcp.bigquery/BigQuery.IAMOption {:depth 2})
                (gcp.bigquery/discover :schema :gcp.bigquery/IamPolicyGet {:depth 2})
                (gcp.bigquery/discover :schema :gcp.bigquery/client {:depth 2})
                (gcp.bigquery/discover :schema :gcp.bigquery/table {:depth 2})
                (gcp.bigquery/discover :schema :gcp.foreign.com.google.cloud/Policy {:depth 2})
                (gcp.global/get-schema :gcp.bigquery/IamPolicyGet)
                (gcp.global/explain :gcp.bigquery/IamPolicyGet <args>)
  Related ops:  set-iam-policy, test-iam-permissions
  Dev Knowledge API (if gcp/developer-knowledge is on classpath):
                (gcp.developer-knowledge/search-document-chunks
                  {:query \"get-iam-policy\"
                   :filter \"uri = \\\"https://docs.cloud.google.com/bigquery/*\\\"\"})
  Docs:         https://docs.cloud.google.com/bigquery/docs/access-control
                https://docs.cloud.google.com/bigquery/docs/reference/rest/v2/tables/getIamPolicy"
  {:gcp/cmd :gcp.bigquery/IamPolicyGet}
  ([cmd]
   (g/check-return! (:returns core/IamPolicyGet-command)
                    (core/execute! (core/->IamPolicyGet [cmd]))))
  ([client table]
   (g/check-return! (:returns core/IamPolicyGet-command)
                    (core/execute! (core/->IamPolicyGet [client table]))))
  ([client dataset table]
   (g/check-return! (:returns core/IamPolicyGet-command)
                    (core/execute! (core/->IamPolicyGet [client dataset table]))))
  ([client project dataset table]
   (g/check-return! (:returns core/IamPolicyGet-command)
                    (core/execute! (core/->IamPolicyGet [client project dataset table]))))
  ([client project dataset table opts]
   (g/check-return! (:returns core/IamPolicyGet-command)
                    (core/execute! (core/->IamPolicyGet [client project dataset table opts])))))

(defn set-iam-policy
  "Replaces the IAM policy on a BigQuery table.

Semantics: Sync/Blocking · Admin/IAM

Preferred:
  (gcp.bigquery/set-iam-policy {:tableId {:dataset \"my_dataset\" :table \"my_table\"} :policy {:version 0}})
  (gcp.bigquery/set-iam-policy \"my_dataset\" \"my_table\" {:version 0})

Pitfalls:
  - Admin/IAM mutation — fetch the current policy with get-iam-policy first to avoid overwriting bindings.

Arities:
  1 arg:
    (gcp.bigquery/set-iam-policy <cmd>)
  2 args:
    (gcp.bigquery/set-iam-policy <table:table> <policy>)
  3 args:
    (gcp.bigquery/set-iam-policy <client> <table:table> <policy>)
    (gcp.bigquery/set-iam-policy <dataset> <table> <policy>)
    (gcp.bigquery/set-iam-policy <table:table> <policy> <opts>)
  4 args:
    (gcp.bigquery/set-iam-policy <client> <dataset> <table> <policy>)
    (gcp.bigquery/set-iam-policy <project> <dataset> <table> <policy>)
    (gcp.bigquery/set-iam-policy <client> <table:table> <policy> <opts>)
  5 args:
    (gcp.bigquery/set-iam-policy <client> <project> <dataset> <table> <policy>)
    (gcp.bigquery/set-iam-policy <client> <dataset> <table> <policy> <opts>)
    (gcp.bigquery/set-iam-policy <project> <dataset> <table> <policy> <opts>)
  6 args:
    (gcp.bigquery/set-iam-policy <client> <project> <dataset> <table> <policy> <opts>)

Parameters:
  <client>  :gcp.bigquery/client — A BigQuery client instance, BigQueryOptions map/instance, or nil for the default client.
  <cmd>     :gcp.bigquery/IamPolicySet — {:bigquery :gcp.bigquery/client (opt), :opts :gcp.bigquery/BigQuery.IAMOption (opt), :policy :gcp.foreign.com.google.cloud/Policy (req), :tableId :gcp.bigquery/TableId (req)}
  <dataset> :non-empty-string — Non-empty string.
  <opts>    :gcp.bigquery/BigQuery.IAMOption
              :requestedPolicyVersion :int (opt)
  <policy>  :gcp.foreign.com.google.cloud/Policy — Class for Identity and Access Management (IAM) policies.
  <project> :non-empty-string — Non-empty string.
  <table>   :non-empty-string — Non-empty string.
            (in branches marked <table:table>: :gcp.bigquery/table — A TableId (map or instance), or a map containing :tableId.)

Returns:
  :gcp.foreign.com.google.cloud/Policy.

Examples:
  (gcp.bigquery/set-iam-policy \"my_dataset\" \"my_table\" {:version 0})
  ;; => #object[com.google.cloud.Policy ...]

See Also:
  Validate:     (gcp.bigquery/discover :validate 'set-iam-policy [...])
  Schemas:      (gcp.bigquery/discover :schema :gcp.bigquery/BigQuery.IAMOption {:depth 2})
                (gcp.bigquery/discover :schema :gcp.bigquery/IamPolicySet {:depth 2})
                (gcp.bigquery/discover :schema :gcp.bigquery/client {:depth 2})
                (gcp.bigquery/discover :schema :gcp.bigquery/table {:depth 2})
                (gcp.bigquery/discover :schema :gcp.foreign.com.google.cloud/Policy {:depth 2})
                (gcp.global/get-schema :gcp.bigquery/IamPolicySet)
                (gcp.global/explain :gcp.bigquery/IamPolicySet <args>)
  Related ops:  get-iam-policy, test-iam-permissions
  Dev Knowledge API (if gcp/developer-knowledge is on classpath):
                (gcp.developer-knowledge/search-document-chunks
                  {:query \"set-iam-policy\"
                   :filter \"uri = \\\"https://docs.cloud.google.com/bigquery/*\\\"\"})
  Docs:         https://docs.cloud.google.com/bigquery/docs/access-control
                https://docs.cloud.google.com/bigquery/docs/reference/rest/v2/tables/setIamPolicy"
  {:gcp/cmd :gcp.bigquery/IamPolicySet}
  ([cmd]
   (g/check-return! (:returns core/IamPolicySet-command)
                    (core/execute! (core/->IamPolicySet [cmd]))))
  ([table policy]
   (g/check-return! (:returns core/IamPolicySet-command)
                    (core/execute! (core/->IamPolicySet [table policy]))))
  ([client table policy]
   (g/check-return! (:returns core/IamPolicySet-command)
                    (core/execute! (core/->IamPolicySet [client table policy]))))
  ([client dataset table policy]
   (g/check-return! (:returns core/IamPolicySet-command)
                    (core/execute! (core/->IamPolicySet [client dataset table policy]))))
  ([client project dataset table policy]
   (g/check-return! (:returns core/IamPolicySet-command)
                    (core/execute! (core/->IamPolicySet [client project dataset table policy]))))
  ([client project dataset table policy opts]
   (g/check-return! (:returns core/IamPolicySet-command)
                    (core/execute! (core/->IamPolicySet [client project dataset table policy opts])))))

(defn test-iam-permissions
  "Returns the subset of requested IAM permissions the caller holds on a table.

Semantics: Sync/Blocking · Read-only

Preferred:
  (gcp.bigquery/test-iam-permissions {:tableId {:dataset \"example\", :table \"example\"}, :permissions [\"example\"]})

Arities:
  1 arg:
    (gcp.bigquery/test-iam-permissions <cmd>)
  2 args:
    (gcp.bigquery/test-iam-permissions <table:table> <permissions>)
  3 args:
    (gcp.bigquery/test-iam-permissions <client> <table:table> <permissions>)
    (gcp.bigquery/test-iam-permissions <dataset> <table> <permissions>)
    (gcp.bigquery/test-iam-permissions <table:table> <permissions> <opts>)
  4 args:
    (gcp.bigquery/test-iam-permissions <client> <dataset> <table> <permissions>)
    (gcp.bigquery/test-iam-permissions <project> <dataset> <table> <permissions>)
    (gcp.bigquery/test-iam-permissions <client> <table:table> <permissions> <opts>)
    (gcp.bigquery/test-iam-permissions <dataset> <table> <permissions> <opts>)
  5 args:
    (gcp.bigquery/test-iam-permissions <client> <project> <dataset> <table> <permissions>)
    (gcp.bigquery/test-iam-permissions <client> <dataset> <table> <permissions> <opts>)
    (gcp.bigquery/test-iam-permissions <project> <dataset> <table> <permissions> <opts>)
  6 args:
    (gcp.bigquery/test-iam-permissions <client> <project> <dataset> <table> <permissions> <opts>)

Parameters:
  <client>      :gcp.bigquery/client — A BigQuery client instance, BigQueryOptions map/instance, or nil for the default client.
  <cmd>         :gcp.bigquery/IamPermissionsTest — {:bigquery :gcp.bigquery/client (opt), :opts :gcp.bigquery/BigQuery.IAMOption (opt), :permissions [:sequential :string] (req), :tableId :gcp.bigquery/TableId (req)}
  <dataset>     :non-empty-string — Non-empty string.
  <opts>        :gcp.bigquery/BigQuery.IAMOption
                  :requestedPolicyVersion :int (opt)
  <permissions> [:string ...]
  <project>     :non-empty-string — Non-empty string.
  <table>       :non-empty-string — Non-empty string.
                (in branches marked <table:table>: :gcp.bigquery/table — A TableId (map or instance), or a map containing :tableId.)

Returns:
  vector of :string.

See Also:
  Validate:     (gcp.bigquery/discover :validate 'test-iam-permissions [...])
  Schemas:      (gcp.bigquery/discover :schema :gcp.bigquery/BigQuery.IAMOption {:depth 2})
                (gcp.bigquery/discover :schema :gcp.bigquery/IamPermissionsTest {:depth 2})
                (gcp.bigquery/discover :schema :gcp.bigquery/client {:depth 2})
                (gcp.bigquery/discover :schema :gcp.bigquery/table {:depth 2})
                (gcp.global/get-schema :gcp.bigquery/IamPermissionsTest)
                (gcp.global/explain :gcp.bigquery/IamPermissionsTest <args>)
  Related ops:  get-iam-policy, set-iam-policy
  Dev Knowledge API (if gcp/developer-knowledge is on classpath):
                (gcp.developer-knowledge/search-document-chunks
                  {:query \"test-iam-permissions\"
                   :filter \"uri = \\\"https://docs.cloud.google.com/bigquery/*\\\"\"})
  Docs:         https://docs.cloud.google.com/bigquery/docs/access-control
                https://docs.cloud.google.com/bigquery/docs/reference/rest/v2/tables/testIamPermissions"
  {:gcp/cmd :gcp.bigquery/IamPermissionsTest}
  ([cmd]
   (g/check-return! (:returns core/IamPermissionsTest-command)
                    (core/execute! (core/->IamPermissionsTest [cmd]))))
  ([table permissions]
   (g/check-return! (:returns core/IamPermissionsTest-command)
                    (core/execute! (core/->IamPermissionsTest [table permissions]))))
  ([client table permissions]
   (g/check-return! (:returns core/IamPermissionsTest-command)
                    (core/execute! (core/->IamPermissionsTest [client table permissions]))))
  ([client dataset table permissions]
   (g/check-return! (:returns core/IamPermissionsTest-command)
                    (core/execute! (core/->IamPermissionsTest [client dataset table permissions]))))
  ([client project dataset table permissions]
   (g/check-return! (:returns core/IamPermissionsTest-command)
                    (core/execute! (core/->IamPermissionsTest [client project dataset table permissions]))))
  ([client project dataset table permissions opts]
   (g/check-return! (:returns core/IamPermissionsTest-command)
                    (core/execute! (core/->IamPermissionsTest [client project dataset table permissions opts])))))

#!----------------------------------------------------------------------------------------------------------------------
#! CONNECTIONS https://docs.cloud.google.com/bigquery/docs/loading-data

(defn create-connection
  "Creates a BigQuery Connection for read/write sessions.

Semantics: Sync/Blocking · Create/Write

Preferred:
  (gcp.bigquery/create-connection)
  (gcp.bigquery/create-connection {:maxResults 100 :useQueryCache true})

Arities:
  0 args:
    (gcp.bigquery/create-connection)
  1 arg:
    (gcp.bigquery/create-connection <cmd>)
    (gcp.bigquery/create-connection <client>)
    (gcp.bigquery/create-connection <connectionSettings>)
  2 args:
    (gcp.bigquery/create-connection <client> <connectionSettings>)

Parameters:
  <client>             :gcp.bigquery/client — A BigQuery client instance, BigQueryOptions map/instance, or nil for the default client.
  <cmd>                :gcp.bigquery/ConnectionCreate — {:bigquery :gcp.bigquery/client (opt), :connectionSettings :gcp.bigquery/ConnectionSettings (opt)}
  <connectionSettings> :gcp.bigquery/ConnectionSettings — ConnectionSettings for setting up a BigQuery query connection.

Returns:
  handle com.google.cloud.bigquery.Connection — Raw BigQuery Connection handle.

Examples:
  (gcp.bigquery/create-connection {:requestTimeout 10000 :maxResults 100 :useQueryCache true})

See Also:
  Validate:     (gcp.bigquery/discover :validate 'create-connection [...])
  Schemas:      (gcp.bigquery/discover :schema :gcp.bigquery/ConnectionCreate {:depth 2})
                (gcp.bigquery/discover :schema :gcp.bigquery/ConnectionSettings {:depth 2})
                (gcp.bigquery/discover :schema :gcp.bigquery/client {:depth 2})
                (gcp.global/get-schema :gcp.bigquery/ConnectionCreate)
                (gcp.global/explain :gcp.bigquery/ConnectionCreate <args>)
  Related ops:  writer
  Dev Knowledge API (if gcp/developer-knowledge is on classpath):
                (gcp.developer-knowledge/search-document-chunks
                  {:query \"create-connection\"
                   :filter \"uri = \\\"https://docs.cloud.google.com/bigquery/*\\\"\"})
  Docs:         https://docs.cloud.google.com/bigquery/docs/connections-api-intro"
  {:gcp/cmd :gcp.bigquery/ConnectionCreate}
  ([]
   (g/check-return! (:returns core/ConnectionCreate-command)
                    (core/execute! (core/->ConnectionCreate []))))
  ([cmd]
   (g/check-return! (:returns core/ConnectionCreate-command)
                    (core/execute! (core/->ConnectionCreate [cmd]))))
  ([client connectionSettings]
   (g/check-return! (:returns core/ConnectionCreate-command)
                    (core/execute! (core/->ConnectionCreate [client connectionSettings])))))

(defn writer
  "Opens a TableDataWriteChannel for streaming batch load jobs into BigQuery.

Semantics: Streaming · Create/Write

Preferred:
  (gcp.bigquery/writer {:writeChannelConfiguration {:destinationTable {:dataset \"my_dataset\" :table \"my_table\"}}})
  (gcp.bigquery/writer {:jobId {:location \"US\"} :writeChannelConfiguration {:destinationTable {:dataset \"my_dataset\" :table \"my_table\"}}})

Arities:
  1 arg:
    (gcp.bigquery/writer <cmd>)
    (gcp.bigquery/writer <writeChannelConfiguration>)
  2 args:
    (gcp.bigquery/writer <job> <writeChannelConfiguration>)
    (gcp.bigquery/writer <client> <writeChannelConfiguration>)
  3 args:
    (gcp.bigquery/writer <client> <job> <writeChannelConfiguration>)

Parameters:
  <client>                    :gcp.bigquery/client — A BigQuery client instance, BigQueryOptions map/instance, or nil for the default client.
  <cmd>                       :gcp.bigquery/Writer — {:bigquery :gcp.bigquery/client (opt), :jobId :gcp.bigquery/JobId (opt), :writeChannelConfiguration :gcp.bigquery/WriteChannelConfiguration (req)}
  <job>                       :gcp.bigquery/job — A job ID string, JobId (map or instance), or a map containing :jobId.
  <writeChannelConfiguration> :gcp.bigquery/WriteChannelConfiguration — Google BigQuery Configuration for a load operation.

Returns:
  handle com.google.cloud.bigquery.TableDataWriteChannel — TableDataWriteChannel for streaming load writes.

Examples:
  ; Write CSV data to a BigQuery table channel
  (let [writer (gcp.bigquery/writer {:writeChannelConfiguration {:destinationTable {:dataset \"my_dataset\" :table \"my_table\"}
                                                                 :formatOptions {:type \"CSV\"}}})]
    (.write writer (java.nio.ByteBuffer/wrap (.getBytes \"val1,val2\\n\" \"UTF-8\")))
    (.close writer)
    (-> writer .getJob .waitFor .getStatistics))

See Also:
  Validate:     (gcp.bigquery/discover :validate 'writer [...])
  Schemas:      (gcp.bigquery/discover :schema :gcp.bigquery/WriteChannelConfiguration {:depth 2})
                (gcp.bigquery/discover :schema :gcp.bigquery/Writer {:depth 2})
                (gcp.bigquery/discover :schema :gcp.bigquery/client {:depth 2})
                (gcp.bigquery/discover :schema :gcp.bigquery/job {:depth 2})
                (gcp.global/get-schema :gcp.bigquery/Writer)
                (gcp.global/explain :gcp.bigquery/Writer <args>)
  Related ops:  create-connection, insert-all
  Dev Knowledge API (if gcp/developer-knowledge is on classpath):
                (gcp.developer-knowledge/search-document-chunks
                  {:query \"writer\"
                   :filter \"uri = \\\"https://docs.cloud.google.com/bigquery/*\\\"\"})
  Keywords:     \"BigQuery batch load jobs\", \"WriteChannelConfiguration\"
  Docs:         https://docs.cloud.google.com/bigquery/docs/loading-data"
  {:gcp/cmd :gcp.bigquery/Writer}
  ([cmd]
   (g/check-return! (:returns core/Writer-command)
                    (core/execute! (core/->Writer [cmd]))))
  ([job writeChannelConfiguration]
   (g/check-return! (:returns core/Writer-command)
                    (core/execute! (core/->Writer [job writeChannelConfiguration]))))
  ([client job writeChannelConfiguration]
   (g/check-return! (:returns core/Writer-command)
                    (core/execute! (core/->Writer [client job writeChannelConfiguration])))))
