;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.bigquery.Schema
  {:doc
     "This class represents the schema for a Google BigQuery Table or data source."
   :file-git-sha "a0d873f9ec51e8614c61c1f5caf20eadd67aa294"
   :fqcn "com.google.cloud.bigquery.Schema"
   :gcp.dev/certification
     {:base-seed 1796746093131
      :manifest "27bdcb22-0283-5b0c-8fb3-ca87c9caf408"
      :passed-stages
        {:smoke 1796746093131 :standard 1796746093132 :stress 1796746093133}
      :protocol-hash
        "f6b3935defcad6843ad113c52a48e7354723da00c54c90203ad25226e2de3482"
      :timestamp "2026-12-08T16:08:15.637976108Z"}}
  (:require [gcp.bigquery.FieldList :as FieldList]
            [gcp.bigquery.custom :as custom]
            [gcp.global :as global])
  (:import [com.google.cloud.bigquery Schema]))

(declare from-edn to-edn)

(defn ^Schema from-edn
  [arg]
  (global/strict! :gcp.bigquery/Schema arg :from-edn)
  (if (gcp.global/valid? [:sequential :gcp.bigquery/Field] arg)
    (Schema/of (mapv custom/Field-from-edn arg))
    (Schema/of (mapv custom/Field-from-edn (get arg :fields)))))

(defn to-edn
  [^Schema arg]
  {:post [(global/strict! :gcp.bigquery/Schema % :to-edn)]}
  (when arg {:fields (FieldList/to-edn (.getFields arg))}))

(def schema
  [:or
   {:closed true,
    :doc
      "This class represents the schema for a Google BigQuery Table or data source.",
    :gcp/category :static-factory,
    :gcp/key :gcp.bigquery/Schema} :gcp.bigquery/FieldList
   [:map {:closed true} [:fields :gcp.bigquery/FieldList]]])

(global/include-registry! "gcp.bigquery.Schema" {:gcp.bigquery/Schema schema})