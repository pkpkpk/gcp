;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.bigquery.FieldList
  {:doc
     "Google BigQuery Table schema fields (columns). Each field has a unique name and index. Fields\nwith duplicate names are not allowed in BigQuery schema."
   :file-git-sha "322c61ae47058e3f1747474e5461c0d61ab9a4cd"
   :fqcn "com.google.cloud.bigquery.FieldList"
   :gcp.dev/certification
     {:base-seed 1798404782586
      :manifest "13344fb9-8863-5834-a083-7a946f1b21e0"
      :passed-stages
        {:smoke 1798404782586 :standard 1798404782587 :stress 1798404782588}
      :protocol-hash
        "d7f465afe14d283333d0b500bc76bec60270d776c51cc012968b75af9ed60136"
      :timestamp "2026-12-27T20:53:04.653186088Z"}}
  (:require [gcp.bigquery.custom :as custom]
            [gcp.global :as global])
  (:import [com.google.cloud.bigquery FieldList]))

(declare from-edn to-edn)

(defn ^FieldList from-edn
  [arg]
  (global/strict! :gcp.bigquery/FieldList arg :from-edn)
  (FieldList/of (mapv custom/Field-from-edn arg)))

(defn to-edn
  [^FieldList arg]
  {:post [(global/strict! :gcp.bigquery/FieldList % :to-edn)]}
  (when arg (mapv custom/Field-to-edn arg)))

(def schema
  [:sequential
   {:closed true,
    :doc
      "Google BigQuery Table schema fields (columns). Each field has a unique name and index. Fields\nwith duplicate names are not allowed in BigQuery schema.",
    :gcp/category :collection-wrapper,
    :gcp/key :gcp.bigquery/FieldList} :gcp.bigquery/Field])

(global/include-registry! "gcp.bigquery.FieldList"
                          {:gcp.bigquery/FieldList schema})