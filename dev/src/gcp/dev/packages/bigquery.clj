(ns gcp.dev.packages.bigquery
  "Package definition, REPL workflow, and 3-tier update protocol for gcp.bigquery."
  (:require
   [clojure.java.io :as io]
   [gcp.dev.packages.bigquery.generators]
   [gcp.dev.pkg :as p]
   [gcp.dev.pkg.layout :as layout]
   [gcp.dev.pkg.registry :as reg]
   [gcp.dev.pkg.sync :as sync]
   [gcp.dev.pkg.update :as upd]))

(def pkg-key :bigquery)

(def main-namespaces
  ['gcp.bigquery.core
   'gcp.bigquery.aux
   'gcp.bigquery])

(def package
  {:name                      'gcp.bigquery
   :lib                       'com.github.pkpkpk/gcp.bigquery
   :description               "edn bindings for the google-cloud-bigquery sdk"
   :package-root              (io/file layout/packages-root "bigquery")
   :bindings-target-root      (io/file layout/packages-root "bigquery/src/bindings")
   :state-root                (io/file layout/state-root "bigquery")
   :type                      :static
   :monorepo?                 true
   :discovery-url             "https://bigquery.googleapis.com/$discovery/rest?version=v2"
   :googleapis/mvn-org        "com.google.cloud"
   :googleapis/mvn-artifact   "google-cloud-bigquery"
   :googleapis/git-repo       "google-cloud-java"
   :googleapis/git-repo-root  "java-bigquery"
   :main-namespaces           main-namespaces
   :facades                   [{:facade-ns   'gcp.bigquery
                                :core-ns     'gcp.bigquery.core
                                :client-fqcn "com.google.cloud.bigquery.BigQuery"
                                :groups      [{:id :datasets
                                               :title "Datasets"
                                               :doc "Manage BigQuery datasets and access metadata."
                                               :url "https://docs.cloud.google.com/bigquery/docs/datasets"}
                                              {:id :tables
                                               :title "Tables"
                                               :doc "Manage tables, schemas, partitions, streaming inserts, and row reads."
                                               :url "https://docs.cloud.google.com/bigquery/docs/tables"}
                                              {:id :jobs
                                               :title "Jobs & Queries"
                                               :doc "Run SQL queries and manage asynchronous BigQuery jobs."
                                               :url "https://docs.cloud.google.com/bigquery/docs/jobs-overview"}
                                              {:id :routines
                                               :title "Routines"
                                               :doc "Manage SQL/JS UDFs, table functions, and stored procedures."
                                               :url "https://docs.cloud.google.com/bigquery/docs/routines"}
                                              {:id :models
                                               :title "Models"
                                               :doc "Inspect, update, and delete BigQuery ML models."
                                               :url "https://docs.cloud.google.com/bigquery/docs/bqml-introduction"}
                                              {:id :iam
                                               :title "IAM"
                                               :doc "Get/set IAM policies and test permissions on BigQuery tables."
                                               :url "https://docs.cloud.google.com/bigquery/docs/access-control"}
                                              {:id :connections
                                               :title "Connections & Load Writers"
                                               :doc "Create BigQuery connections and batch load write channels."
                                               :url "https://docs.cloud.google.com/bigquery/docs/loading-data"}
                                              {:id :aux
                                               :title "Aux Helpers"
                                               :doc "Convenience export, extract, clone, schema, CSV writer, and local file load helpers in gcp.bigquery.aux."
                                               :url "https://docs.cloud.google.com/bigquery/docs/exporting-data"}]
                                :ops-overrides
                                {'gcp.bigquery.aux/get-schema
                                 {:group :aux :summary "Returns the :schema map from a BigQuery table definition, or nil if absent." :semantics #{:sync :read-only :blocking}}
                                 'gcp.bigquery.aux/export-query
                                 {:group :aux :summary "Exports SQL query results to GCS using EXPORT DATA with automatic wildcard insertion." :semantics #{:sync :blocking}}
                                 'gcp.bigquery.aux/extract-table
                                 {:group :aux :summary "Submits an EXTRACT job exporting a BigQuery table to GCS URI(s)." :semantics #{:sync :create :blocking}}
                                 'gcp.bigquery.aux/export-from-temp
                                 {:group :aux :summary "Materializes a query to a temporary table, extracts it to GCS, and drops the temp table." :semantics #{:sync :create :blocking}}
                                 'gcp.bigquery.aux/extract-parquet
                                 {:group :aux :summary "Extracts a BigQuery table to GCS as GZIP-compressed Parquet." :semantics #{:sync :create :blocking}}
                                 'gcp.bigquery.aux/extract-jsonl
                                 {:group :aux :summary "Extracts a BigQuery table to GCS as GZIP-compressed JSONL." :semantics #{:sync :create :blocking}}
                                 'gcp.bigquery.aux/clone-table
                                 {:group :aux :summary "Creates a BigQuery COPY job with operationType \"CLONE\"." :semantics #{:sync :create :blocking}}
                                 'gcp.bigquery.aux/open-csv-writer
                                 {:group :aux :summary "Returns a java.io.Writer streaming CSV rows into a BigQuery load job." :semantics #{:streaming :create}}
                                 'gcp.bigquery.aux/load-local-file
                                 {:group :aux :summary "Streams a local file into a BigQuery table and returns the resulting JobInfo." :semantics #{:sync :create :blocking}}}}]
   :api-roots                 ["com.google.cloud.bigquery.BigQuery"
                               "com.google.cloud.bigquery.BigQueryOptions"
                               "com.google.cloud.bigquery.JobStatistics"]
   :certify-roots             ["com.google.cloud.bigquery.JobInfo"
                               "com.google.cloud.bigquery.TableInfo"
                               "com.google.cloud.bigquery.ModelInfo"
                               "com.google.cloud.bigquery.DatasetInfo"
                               "com.google.cloud.bigquery.RoutineInfo"
                               "com.google.cloud.bigquery.Connection"
                               "com.google.cloud.bigquery.ConnectionSettings"
                               "com.google.cloud.bigquery.InsertAllResponse"
                               "com.google.cloud.bigquery.WriteChannelConfiguration"
                               "com.google.cloud.bigquery.DataFormatOptions"
                               "com.google.cloud.bigquery.BigQuery"]
   :custom-namespace-mappings '{com.google.cloud.bigquery.QueryParameterValue                      gcp.bigquery.custom
                                com.google.cloud.bigquery.TableResult                              gcp.bigquery.custom
                                com.google.cloud.bigquery.Field                                    gcp.bigquery.custom
                                com.google.cloud.bigquery.FieldElementType                         gcp.bigquery.custom
                                com.google.cloud.bigquery.FieldValue                               gcp.bigquery.custom
                                com.google.cloud.bigquery.Range                                    gcp.bigquery.custom
                                com.google.cloud.bigquery.InsertAllRequest                         gcp.bigquery.custom
                                com.google.cloud.bigquery.BigQueryException                        gcp.bigquery.custom.BigQueryException
                                com.google.cloud.bigquery.BigQuerySQLException                     gcp.bigquery.custom.BigQuerySQLException
                                com.google.cloud.bigquery.JobException                             gcp.bigquery.custom.JobException
                                com.google.cloud.bigquery.QueryJobConfiguration                    gcp.bigquery.custom.QueryJobConfiguration
                                com.google.cloud.bigquery.Dataset                                  gcp.bigquery.custom.Dataset
                                com.google.cloud.bigquery.Job                                      gcp.bigquery.custom.Job
                                com.google.cloud.bigquery.JobStatistics                            gcp.bigquery.custom.JobStatistics
                                com.google.cloud.bigquery.Model                                    gcp.bigquery.custom.Model
                                com.google.cloud.bigquery.Routine                                  gcp.bigquery.custom.Routine
                                com.google.cloud.bigquery.Table                                    gcp.bigquery.custom.Table
                                com.google.cloud.bigquery.StandardSQLDataType                      gcp.bigquery.custom.StandardSQL
                                com.google.cloud.bigquery.StandardSQLStructType                    gcp.bigquery.custom.StandardSQL
                                com.google.cloud.bigquery.StandardSQLField                         gcp.bigquery.custom.StandardSQL
                                com.google.cloud.bigquery.StandardSQLTypeName                      gcp.bigquery.custom.StandardSQL
                                com.google.cloud.bigquery.StandardSQLTableType                     gcp.bigquery.custom.StandardSQL
                                com.google.cloud.bigquery.BigQueryRetryConfig                      gcp.bigquery.custom.BigQueryRetryConfig
                                com.google.cloud.bigquery.BigQueryOptions                          gcp.bigquery.custom.BigQueryOptions}
   :support-packages          [:bigquery-services]
   :exempt-types              #{"com.google.cloud.bigquery.FieldValueList"
                                "com.google.cloud.bigquery.TableDataWriteChannel"
                                "com.google.cloud.bigquery.BigQueryBaseService"
                                "com.google.cloud.bigquery.BigQueryRetryAlgorithm"
                                "com.google.cloud.bigquery.BigQueryRetryHelper"
                                "com.google.cloud.bigquery.BigQueryFactory"
                                "com.google.cloud.bigquery.BigQueryResultImpl"
                                "com.google.cloud.bigquery.BigQueryResultStatsImpl"
                                "com.google.cloud.bigquery.BigQueryDryRunResultImpl"
                                "com.google.cloud.bigquery.LoadConfiguration"
                                "com.google.cloud.bigquery.LegacySQLTypeName"
                                "com.google.cloud.bigquery.ArrowQueryResult"}
   :include                   ["/google-cloud-bigquery/src/main/java/com/google/cloud/bigquery"]
   :exclude                   ["/google-cloud-bigquery/src/main/java/com/google/cloud/bigquery/spi"
                               "/google-cloud-bigquery/src/main/java/com/google/cloud/bigquery/testing"
                               "google-cloud-bigquery-jdbc"]
   :package-prefixes          #{"com.google.cloud.bigquery"}})

(def services-package
  {:name                      'gcp.bigquery-services
   :description               "edn bindings for the google-api-services-bigquery model"
   :package-root              (io/file layout/packages-root "bigquery-services")
   :bindings-target-root      (io/file layout/packages-root "bigquery/src/bindings")
   :state-root                (io/file layout/state-root "bigquery-services")
   :type                      :static
   :googleapis/mvn-org        "com.google.apis"
   :googleapis/mvn-artifact   "google-api-services-bigquery"
   :googleapis/git-repo       "google-api-java-client-services"
   ;; This repository does not use git tags for releases; pin to main to allow sync-to-release to function.
   :custom-namespace-mappings '{com.google.api.services.bigquery.model.QueryParameterValue gcp.api.services.bigquery.custom
                                com.google.api.services.bigquery.model.RangeValue gcp.api.services.bigquery.custom}
   :pinned-tag                "main"
   :include                   ["/clients/google-api-services-bigquery/v2/2.0.0"]
   :package-prefixes          #{"com.google.api.services.bigquery"}})

(reg/register! :bigquery package)
(reg/register! :bigquery-services services-package)

#!----------------------------------------------------------------------------------------------------------------------

(defn fetch!
  "Fetches all upstream commits and tags for gcp.bigquery."
  []
  (p/fetch-all-upstream pkg-key))

(defn status
  "Returns sync, manifest, runtime SDK, and worktree status for gcp.bigquery."
  []
  (p/status pkg-key))

(defn releases
  "Lists google-cloud-bigquery releases and resolved monorepo tags,
   optionally sliced to [from-ver .. to-ver] inclusive."
  ([] (sync/releases (p/as-pkg pkg-key)))
  ([from-ver to-ver] (sync/releases (p/as-pkg pkg-key) from-ver to-ver)))

(defn delta
  "Returns SDK-scoped commits and raw file changes for gcp.bigquery."
  ([] (p/delta pkg-key))
  ([new-rev] (p/delta pkg-key new-rev))
  ([old-rev new-rev] (p/delta pkg-key old-rev new-rev)))

(defn summary
  "Returns classified commits, AST-analyzed Java changes, and 3-tier triage for gcp.bigquery."
  ([] (p/summary pkg-key))
  ([new-rev] (p/summary pkg-key new-rev))
  ([old-rev new-rev] (p/summary pkg-key old-rev new-rev)))

(defn tier
  "Returns :superficial, :regenerate, or :interpret for gcp.bigquery."
  ([] (tier (summary)))
  ([summary-or-delta] (sync/update-tier (p/as-pkg pkg-key) summary-or-delta)))

(defn needs-interpretation?
  "Returns true if the update is tier :interpret (requires human/LLM review)."
  ([] (needs-interpretation? (summary)))
  ([summary-or-delta] (p/needs-interpretation? pkg-key summary-or-delta)))

(defn handoff
  "Builds a structured handoff report mapping upstream changes onto local gcp.bigquery files."
  ([] (sync/handoff (p/as-pkg pkg-key)))
  ([summary-map] (sync/handoff (p/as-pkg pkg-key) summary-map)))

(defn patch
  "Returns the unified diff patch for gcp.bigquery.
   Supports (patch), (patch opts), (patch summary-or-delta), or (patch summary-or-delta opts)."
  ([] (p/patch pkg-key (summary)))
  ([arg]
   (if (or (contains? arg :package) (contains? arg :files) (contains? arg :triage) (contains? arg :error))
     (p/patch pkg-key arg)
     (p/patch pkg-key (summary) arg)))
  ([summary-or-delta opts]
   (p/patch pkg-key summary-or-delta opts)))

(defn class-patch
  "Returns the unified git diff for a single BigQuery class (FQCN or simple class name)."
  ([fqcn-or-name] (upd/class-patch pkg-key fqcn-or-name))
  ([fqcn-or-name summary-map] (upd/class-patch pkg-key fqcn-or-name summary-map)))

(defn inspect
  "Inspects gcp.bigquery update status, 3-tier classification, local custom files, and next steps."
  [& opts]
  (apply upd/inspect pkg-key opts))

(defn sync!
  "Syncs gcp.bigquery manifest.edn, deps.edn, and worktree to the latest Maven release."
  []
  (upd/sync! pkg-key))

(defn regenerate!
  "Regenerates and fuzz-certifies bindings for gcp.bigquery per the 3-tier gate."
  [& opts]
  (apply upd/regenerate! pkg-key opts))

(defn verify!
  "Verifies runtime SDK, certification freshness, and reloads main BigQuery namespaces."
  []
  (upd/verify! pkg-key main-namespaces))

(defn release-status
  "Returns read-only release readiness, next version, and global status for gcp.bigquery."
  []
  (upd/release-status pkg-key))

(defn remaining
  "Returns uncertified BigQuery API types grouped by category."
  []
  (upd/remaining-by-category pkg-key))

(defn user-types
  "Returns topologically ordered peer types reachable from client-fqcns (defaults to BigQuery client)."
  ([] (user-types "com.google.cloud.bigquery.BigQuery"))
  ([& client-fqcns] (apply upd/user-types client-fqcns)))

(defn client-methods
  "Returns cleaned method signatures for client-fqcn (defaults to com.google.cloud.bigquery.BigQuery)."
  ([] (client-methods "com.google.cloud.bigquery.BigQuery"))
  ([client-fqcn] (map upd/clean-method (:methods (p/lookup-class pkg-key client-fqcn)))))

(comment
  ;; 3-tier BigQuery update protocol:
  (fetch!)
  (inspect)
  (sync!)
  ;; If manifest advanced and JVM had an older SDK loaded, restart REPL now.
  ;; Tier :superficial -> done (or verify!)
  ;; Tier :regenerate  -> (regenerate!) then (verify!)
  ;; Tier :interpret   -> review (handoff) / (class-patch "TableResult"), update custom/main/definitions,
  ;;                      then (regenerate! :force? true) and (verify!)
  )
