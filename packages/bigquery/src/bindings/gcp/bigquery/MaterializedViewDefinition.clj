;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.bigquery.MaterializedViewDefinition
  {:doc nil
   :file-git-sha "f9171e5e8fc559f5900cb7ce007945230911d8c4"
   :fqcn "com.google.cloud.bigquery.MaterializedViewDefinition"
   :gcp.dev/certification
     {:base-seed 1798637185049
      :manifest "13344fb9-8863-5834-a083-7a946f1b21e0"
      :passed-stages
        {:smoke 1798637185049 :standard 1798637185050 :stress 1798637185051}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:26:25.403917863Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let long some? when])
  (:require [gcp.bigquery.Clustering :as Clustering]
            [gcp.bigquery.RangePartitioning :as RangePartitioning]
            [gcp.bigquery.Schema :as Schema]
            [gcp.bigquery.TimePartitioning :as TimePartitioning]
            [gcp.global :as global])
  (:import [com.google.cloud.bigquery MaterializedViewDefinition
            MaterializedViewDefinition$Builder]))

(declare from-edn to-edn)

(defn ^MaterializedViewDefinition from-edn
  [arg]
  (global/strict! :gcp.bigquery/MaterializedViewDefinition arg :from-edn)
  (let [builder (MaterializedViewDefinition/newBuilder (get arg :query))]
    (when (some? (get arg :clustering))
      (.setClustering builder (Clustering/from-edn (get arg :clustering))))
    (when (some? (get arg :enableRefresh))
      (.setEnableRefresh builder (get arg :enableRefresh)))
    (when (some? (get arg :rangePartitioning))
      (.setRangePartitioning builder
                             (RangePartitioning/from-edn
                               (get arg :rangePartitioning))))
    (when (some? (get arg :refreshIntervalMs))
      (.setRefreshIntervalMs builder (long (get arg :refreshIntervalMs))))
    (when (some? (get arg :schema))
      (.setSchema builder (Schema/from-edn (get arg :schema))))
    (when (some? (get arg :timePartitioning))
      (.setTimePartitioning builder
                            (TimePartitioning/from-edn
                              (get arg :timePartitioning))))
    (.build builder)))

(defn to-edn
  [^MaterializedViewDefinition arg]
  (when arg
    (let [res (cond-> {:query (.getQuery arg), :type "MATERIALIZED_VIEW"}
                (.getClustering arg) (assoc :clustering
                                       (Clustering/to-edn (.getClustering arg)))
                (.getEnableRefresh arg) (assoc :enableRefresh
                                          (.getEnableRefresh arg))
                (.getLastRefreshTime arg) (assoc :lastRefreshTime
                                            (.getLastRefreshTime arg))
                (.getRangePartitioning arg) (assoc :rangePartitioning
                                              (RangePartitioning/to-edn
                                                (.getRangePartitioning arg)))
                (.getRefreshIntervalMs arg) (assoc :refreshIntervalMs
                                              (.getRefreshIntervalMs arg))
                (.getSchema arg) (assoc :schema
                                   (Schema/to-edn (.getSchema arg)))
                (.getTimePartitioning arg) (assoc :timePartitioning
                                             (TimePartitioning/to-edn
                                               (.getTimePartitioning arg))))]
      (global/strict! :gcp.bigquery/MaterializedViewDefinition res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc nil,
    :gcp/category :variant-accessor,
    :gcp/key :gcp.bigquery/MaterializedViewDefinition}
   [:type [:= "MATERIALIZED_VIEW"]]
   [:clustering
    {:optional true,
     :getter-doc
       "Returns the clustering configuration for this table. If {@code null}, the table is not\nclustered.",
     :setter-doc
       "Set the clustering configuration for the materialized view. If not set, the materialized view\nis not clustered. BigQuery supports clustering for both partitioned and non-partitioned\nmaterialized views."}
    :gcp.bigquery/Clustering]
   [:enableRefresh
    {:optional true,
     :getter-doc
       "Returns enable automatic refresh of the materialized view when the base table is updated. The\ndefault value is \"true\".",
     :setter-doc
       "Set enable automatic refresh of the materialized view when the base table is updated. The\ndefault value is \"true\"."}
    :boolean]
   [:lastRefreshTime
    {:optional true,
     :read-only? true,
     :getter-doc
       "Returns time when this materialized view was last modified, in milliseconds since the epoch."}
    :i64]
   [:query {:getter-doc "Returns a query whose result is persisted."}
    [:string {:min 1, :gen/max 1}]]
   [:rangePartitioning
    {:optional true,
     :getter-doc
       "Returns the range partitioning configuration for this table. If {@code null}, the table is not\nrange-partitioned.",
     :setter-doc
       "Sets the range partitioning configuration for the materialized view. Only one of\ntimePartitioning and rangePartitioning should be specified."}
    :gcp.bigquery/RangePartitioning]
   [:refreshIntervalMs
    {:optional true,
     :getter-doc
       "Returns a maximum frequency at which this materialized view will be refreshed. The default\nvalue is \"1800000\" (30 minutes).",
     :setter-doc
       "Set a maximum frequency at which this materialized view will be refreshed. The default value\nis \"1800000\" (30 minutes)."}
    :i64]
   [:schema
    {:optional true,
     :getter-doc "Returns the table's schema.",
     :setter-doc "Sets the table schema."} :gcp.bigquery/Schema]
   [:timePartitioning
    {:optional true,
     :getter-doc
       "Returns the time partitioning configuration for this table. If {@code null}, the table is not\ntime-partitioned.",
     :setter-doc
       "Sets the time partitioning configuration for the materialized view. If not set, the\nmaterialized view is not time-partitioned."}
    :gcp.bigquery/TimePartitioning]])

(global/include-registry! "gcp.bigquery.MaterializedViewDefinition"
                          {:gcp.bigquery/MaterializedViewDefinition schema})