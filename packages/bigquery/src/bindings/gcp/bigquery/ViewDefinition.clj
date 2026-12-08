;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.bigquery.ViewDefinition
  {:doc
     "Google BigQuery view table definition. BigQuery's views are logical views, not materialized\nviews, which means that the query that defines the view is re-executed every time the view is\nqueried.\n\n@see <a href=\"https://docs.cloud.google.com/bigquery/docs/views-intro\">Views</a>"
   :file-git-sha "a902eaf5d58fbeb11f473777c73b66106a87fd72"
   :fqcn "com.google.cloud.bigquery.ViewDefinition"
   :gcp.dev/certification
     {:base-seed 1796746174860
      :manifest "27bdcb22-0283-5b0c-8fb3-ca87c9caf408"
      :passed-stages
        {:smoke 1796746174860 :standard 1796746174861 :stress 1796746174862}
      :protocol-hash
        "f6b3935defcad6843ad113c52a48e7354723da00c54c90203ad25226e2de3482"
      :timestamp "2026-12-08T16:09:37.133300052Z"}}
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
  {:post [(global/strict! :gcp.bigquery/ViewDefinition % :to-edn)]}
  (when arg
    (cond-> {:query (.getQuery arg), :type "VIEW"}
      (.getSchema arg) (assoc :schema (Schema/to-edn (.getSchema arg)))
      (.useLegacySql arg) (assoc :useLegacySql (.useLegacySql arg))
      (seq (.getUserDefinedFunctions arg))
        (assoc :userDefinedFunctions
          (mapv UserDefinedFunction/to-edn (.getUserDefinedFunctions arg))))))

(def schema
  [:map
   {:closed true,
    :doc
      "Google BigQuery view table definition. BigQuery's views are logical views, not materialized\nviews, which means that the query that defines the view is re-executed every time the view is\nqueried.\n\n@see <a href=\"https://docs.cloud.google.com/bigquery/docs/views-intro\">Views</a>",
    :gcp/category :variant-accessor,
    :gcp/key :gcp.bigquery/ViewDefinition} [:type [:= "VIEW"]]
   [:query {:getter-doc "Returns the query used to create the view."}
    [:string {:min 1, :gen/max 1}]]
   [:schema
    {:optional true,
     :getter-doc "Returns the table's schema.",
     :setter-doc "Sets the table schema."} :gcp.bigquery/Schema]
   [:useLegacySql
    {:optional true,
     :getter-doc
       "Returns whether to use BigQuery's legacy SQL dialect for this query. By default this property\nis set to {@code false}. If set to {@code false}, the query will use BigQuery's <a\nhref=\"https://docs.cloud.google.com/bigquery/docs/introduction-sql\">Standard SQL</a>. If set to\n{@code null} or {@code true}, legacy SQL dialect is used. This property is experimental and\nmight be subject to change.",
     :setter-doc
       "Sets whether to use BigQuery's legacy SQL dialect for this query. By default this property is\nset to {@code false}. If set to {@code false}, the query will use BigQuery's <a\nhref=\"https://docs.cloud.google.com/bigquery/docs/introduction-sql\">Standard SQL</a>.\n\n<p>If set to {@code null} or {@code true}, legacy SQL dialect is used. This property is\nexperimental and might be subject to change."}
    :boolean]
   [:userDefinedFunctions
    {:optional true,
     :getter-doc
       "Returns user defined functions that can be used by {@link #getQuery()}. Returns {@code null} if\nnot set.\n\n@see <a href=\"https://docs.cloud.google.com/bigquery/docs/user-defined-functions\">User-Defined\n    Functions </a>",
     :setter-doc
       "Sets user defined functions that can be used by {@link ViewDefinition#getQuery()}.\n\n@see <a\n    href=\"https://docs.cloud.google.com/bigquery/docs/user-defined-functions\">User-Defined\n    Functions</a>"}
    [:sequential {:min 1, :gen/max 2} :gcp.bigquery/UserDefinedFunction]]])

(global/include-registry! "gcp.bigquery.ViewDefinition"
                          {:gcp.bigquery/ViewDefinition schema})