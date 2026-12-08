;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.bigquery.TableDefinition
  {:doc "Base class for a Google BigQuery table definition."
   :file-git-sha "a902eaf5d58fbeb11f473777c73b66106a87fd72"
   :fqcn "com.google.cloud.bigquery.TableDefinition"
   :gcp.dev/certification
     {:base-seed 1796746177629
      :manifest "27bdcb22-0283-5b0c-8fb3-ca87c9caf408"
      :passed-stages
        {:smoke 1796746177629 :standard 1796746177630 :stress 1796746177631}
      :protocol-hash
        "f6b3935defcad6843ad113c52a48e7354723da00c54c90203ad25226e2de3482"
      :timestamp "2026-12-08T16:09:42.518424999Z"}}
  (:require [gcp.bigquery.ExternalTableDefinition :as ExternalTableDefinition]
            [gcp.bigquery.MaterializedViewDefinition :as
             MaterializedViewDefinition]
            [gcp.bigquery.ModelTableDefinition :as ModelTableDefinition]
            [gcp.bigquery.SnapshotTableDefinition :as SnapshotTableDefinition]
            [gcp.bigquery.StandardTableDefinition :as StandardTableDefinition]
            [gcp.bigquery.ViewDefinition :as ViewDefinition]
            [gcp.global :as global])
  (:import [com.google.cloud.bigquery TableDefinition]))

(declare from-edn to-edn)

(defn ^TableDefinition from-edn
  [arg]
  (global/strict! :gcp.bigquery/TableDefinition arg :from-edn)
  (case (get arg :type)
    "SNAPSHOT" (SnapshotTableDefinition/from-edn arg)
    "EXTERNAL" (ExternalTableDefinition/from-edn arg)
    "MATERIALIZED_VIEW" (MaterializedViewDefinition/from-edn arg)
    "TABLE" (StandardTableDefinition/from-edn arg)
    "VIEW" (ViewDefinition/from-edn arg)
    "MODEL" (ModelTableDefinition/from-edn arg)))

(defn to-edn
  [^TableDefinition arg]
  {:post [(global/strict! :gcp.bigquery/TableDefinition % :to-edn)]}
  (when arg
    (case (.name (.getType arg))
      "SNAPSHOT" (SnapshotTableDefinition/to-edn arg)
      "EXTERNAL" (ExternalTableDefinition/to-edn arg)
      "MATERIALIZED_VIEW" (MaterializedViewDefinition/to-edn arg)
      "TABLE" (StandardTableDefinition/to-edn arg)
      "VIEW" (ViewDefinition/to-edn arg)
      "MODEL" (ModelTableDefinition/to-edn arg))))

(def schema
  [:or
   {:closed true,
    :doc "Base class for a Google BigQuery table definition.",
    :gcp/category :union-abstract,
    :gcp/key :gcp.bigquery/TableDefinition}
   :gcp.bigquery/SnapshotTableDefinition :gcp.bigquery/ExternalTableDefinition
   :gcp.bigquery/MaterializedViewDefinition
   :gcp.bigquery/StandardTableDefinition :gcp.bigquery/ViewDefinition
   :gcp.bigquery/ModelTableDefinition])

(global/include-registry! "gcp.bigquery.TableDefinition"
                          {:gcp.bigquery/TableDefinition schema})