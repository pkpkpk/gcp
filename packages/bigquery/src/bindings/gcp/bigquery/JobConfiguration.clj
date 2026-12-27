;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.bigquery.JobConfiguration
  {:doc "Base class for a BigQuery job configuration."
   :file-git-sha "36af39e222ccf992d15ddbf82148b98e377b40f3"
   :fqcn "com.google.cloud.bigquery.JobConfiguration"
   :gcp.dev/certification
     {:base-seed 1798404852784
      :manifest "13344fb9-8863-5834-a083-7a946f1b21e0"
      :passed-stages
        {:smoke 1798404852784 :standard 1798404852785 :stress 1798404852786}
      :protocol-hash
        "d7f465afe14d283333d0b500bc76bec60270d776c51cc012968b75af9ed60136"
      :timestamp "2026-12-27T20:54:20.390966911Z"}}
  (:require [gcp.bigquery.CopyJobConfiguration :as CopyJobConfiguration]
            [gcp.bigquery.ExtractJobConfiguration :as ExtractJobConfiguration]
            [gcp.bigquery.LoadJobConfiguration :as LoadJobConfiguration]
            [gcp.bigquery.custom.QueryJobConfiguration :as
             QueryJobConfiguration]
            [gcp.global :as global])
  (:import [com.google.cloud.bigquery JobConfiguration]))

(declare from-edn to-edn)

(defn ^JobConfiguration from-edn
  [arg]
  (global/strict! :gcp.bigquery/JobConfiguration arg :from-edn)
  (case (get arg :type)
    "QUERY" (QueryJobConfiguration/from-edn arg)
    "LOAD" (LoadJobConfiguration/from-edn arg)
    "COPY" (CopyJobConfiguration/from-edn arg)
    "EXTRACT" (ExtractJobConfiguration/from-edn arg)))

(defn to-edn
  [^JobConfiguration arg]
  {:post [(global/strict! :gcp.bigquery/JobConfiguration % :to-edn)]}
  (when arg
    (case (.name (.getType arg))
      "QUERY" (QueryJobConfiguration/to-edn arg)
      "LOAD" (LoadJobConfiguration/to-edn arg)
      "COPY" (CopyJobConfiguration/to-edn arg)
      "EXTRACT" (ExtractJobConfiguration/to-edn arg))))

(def schema
  [:or
   {:closed true,
    :doc "Base class for a BigQuery job configuration.",
    :gcp/category :union-abstract,
    :gcp/key :gcp.bigquery/JobConfiguration} :gcp.bigquery/QueryJobConfiguration
   :gcp.bigquery/LoadJobConfiguration :gcp.bigquery/CopyJobConfiguration
   :gcp.bigquery/ExtractJobConfiguration])

(global/include-registry! "gcp.bigquery.JobConfiguration"
                          {:gcp.bigquery/JobConfiguration schema})