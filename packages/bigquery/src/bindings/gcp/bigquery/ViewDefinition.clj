;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.bigquery.ViewDefinition
  {:doc
     "Google BigQuery view table definition. BigQuery's views are logical views, not materialized\nviews, which means that the query that defines the view is re-executed every time the view is\nqueried."
   :file-git-sha "a902eaf5d58fbeb11f473777c73b66106a87fd72"
   :fqcn "com.google.cloud.bigquery.ViewDefinition"
   :gcp.dev/certification
     {:base-seed 1798842808617
      :manifest "13344fb9-8863-5834-a083-7a946f1b21e0"
      :passed-stages
        {:smoke 1798842808617 :standard 1798842808618 :stress 1798842808619}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:33:28.946766971Z"}
   :gcp/see ["https://docs.cloud.google.com/bigquery/docs/views-intro"]}
  (:refer-clojure :only [assoc cond-> declare defn get let mapv seq some? when])
  (:require [gcp.bigquery.Schema :as Schema]
            [gcp.bigquery.UserDefinedFunction :as UserDefinedFunction]
            [gcp.global :as global])
  (:import [com.google.cloud.bigquery ViewDefinition ViewDefinition$Builder]))

(declare from-edn to-edn)

(defn ^ViewDefinition from-edn
  [arg]
  (global/strict! :gcp.bigquery/ViewDefinition arg :from-edn)
  (let [builder (ViewDefinition/newBuilder (get arg :query))]
    (when (some? (get arg :schema))
      (.setSchema builder (Schema/from-edn (get arg :schema))))
    (when (some? (get arg :useLegacySql))
      (.setUseLegacySql builder (get arg :useLegacySql)))
    (when (some? (get arg :userDefinedFunctions))
      (.setUserDefinedFunctions builder
                                (mapv UserDefinedFunction/from-edn
                                  (get arg :userDefinedFunctions))))
    (.build builder)))

(defn to-edn
  [^ViewDefinition arg]
  (when arg
    (let [res (cond-> {:query (.getQuery arg), :type "VIEW"}
                (.getSchema arg) (assoc :schema
                                   (Schema/to-edn (.getSchema arg)))
                (.useLegacySql arg) (assoc :useLegacySql (.useLegacySql arg))
                (seq (.getUserDefinedFunctions arg))
                  (assoc :userDefinedFunctions
                    (mapv UserDefinedFunction/to-edn
                      (.getUserDefinedFunctions arg))))]
      (global/strict! :gcp.bigquery/ViewDefinition res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Google BigQuery view table definition. BigQuery's views are logical views, not materialized\nviews, which means that the query that defines the view is re-executed every time the view is\nqueried.",
    :gcp/category :variant-accessor,
    :gcp/key :gcp.bigquery/ViewDefinition,
    :gcp/see ["https://docs.cloud.google.com/bigquery/docs/views-intro"]}
   [:type [:= "VIEW"]]
   [:query {:doc "Returns the query used to create the view."}
    [:string {:min 1, :gen/max 1}]]
   [:schema {:optional true, :doc "Returns the table's schema."}
    :gcp.bigquery/Schema]
   [:useLegacySql
    {:optional true,
     :doc
       "Returns whether to use BigQuery's legacy SQL dialect for this query. By default this property\nis set to `false`. If set to `false`, the query will use BigQuery's Standard SQL (https://docs.cloud.google.com/bigquery/docs/introduction-sql). If set to\n`null` or `true`, legacy SQL dialect is used. This property is experimental and\nmight be subject to change."}
    :boolean]
   [:userDefinedFunctions
    {:optional true,
     :doc
       "Returns user defined functions that can be used by `#getQuery()`. Returns `null` if\nnot set.",
     :setter-doc
       "Sets user defined functions that can be used by `ViewDefinition#getQuery()`.",
     :gcp/see
       ["https://docs.cloud.google.com/bigquery/docs/user-defined-functions"]}
    [:sequential {:min 1, :gen/max 2} :gcp.bigquery/UserDefinedFunction]]])

(global/include-registry! "gcp.bigquery.ViewDefinition"
                          {:gcp.bigquery/ViewDefinition schema})