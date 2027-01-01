;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.bigquery.TableDefinition
  {:doc "Base class for a Google BigQuery table definition."
   :file-git-sha "a902eaf5d58fbeb11f473777c73b66106a87fd72"
   :fqcn "com.google.cloud.bigquery.TableDefinition"
   :gcp.dev/certification
     {:base-seed 1798637186825
      :manifest "13344fb9-8863-5834-a083-7a946f1b21e0"
      :passed-stages
        {:smoke 1798637186825 :standard 1798637186826 :stress 1798637186827}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:26:28.402461723Z"}}
  (:refer-clojure :only [case declare defn get let when])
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
  (when arg
    (let [res (case (.name (.getType arg))
                "SNAPSHOT" (SnapshotTableDefinition/to-edn arg)
                "EXTERNAL" (ExternalTableDefinition/to-edn arg)
                "MATERIALIZED_VIEW" (MaterializedViewDefinition/to-edn arg)
                "TABLE" (StandardTableDefinition/to-edn arg)
                "VIEW" (ViewDefinition/to-edn arg)
                "MODEL" (ModelTableDefinition/to-edn arg))]
      (global/strict! :gcp.bigquery/TableDefinition res :to-edn)
      res)))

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