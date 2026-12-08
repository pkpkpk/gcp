;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.bigquery.IndexUnusedReason
  {:doc "Represents Reason of why the index was not used in a SQL search."
   :file-git-sha "17048eda00b935598f0454d66e5f3da8e1d0979c"
   :fqcn "com.google.cloud.bigquery.IndexUnusedReason"
   :gcp.dev/certification
     {:base-seed 1796746122309
      :manifest "27bdcb22-0283-5b0c-8fb3-ca87c9caf408"
      :passed-stages
        {:smoke 1796746122309 :standard 1796746122310 :stress 1796746122311}
      :protocol-hash
        "f6b3935defcad6843ad113c52a48e7354723da00c54c90203ad25226e2de3482"
      :timestamp "2026-12-08T16:08:43.869597607Z"}}
  (:require [gcp.bigquery.TableId :as TableId]
            [gcp.global :as global])
  (:import [com.google.cloud.bigquery IndexUnusedReason
            IndexUnusedReason$Builder]))

(declare from-edn to-edn)

(defn ^IndexUnusedReason from-edn
  [arg]
  (global/strict! :gcp.bigquery/IndexUnusedReason arg :from-edn)
  (let [builder (IndexUnusedReason/newBuilder)]
    (when (some? (get arg :baseTableId))
      (.setBaseTableId builder (TableId/from-edn (get arg :baseTableId))))
    (when (some? (get arg :code)) (.setCode builder (get arg :code)))
    (when (some? (get arg :indexName))
      (.setIndexName builder (get arg :indexName)))
    (when (some? (get arg :message)) (.setMessage builder (get arg :message)))
    (.build builder)))

(defn to-edn
  [^IndexUnusedReason arg]
  {:post [(global/strict! :gcp.bigquery/IndexUnusedReason % :to-edn)]}
  (when arg
    (cond-> {}
      (.getBaseTableId arg) (assoc :baseTableId
                              (TableId/to-edn (.getBaseTableId arg)))
      (some->> (.getCode arg)
               (not= ""))
        (assoc :code (.getCode arg))
      (some->> (.getIndexName arg)
               (not= ""))
        (assoc :indexName (.getIndexName arg))
      (some->> (.getMessage arg)
               (not= ""))
        (assoc :message (.getMessage arg)))))

(def schema
  [:map
   {:closed true,
    :doc "Represents Reason of why the index was not used in a SQL search.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.bigquery/IndexUnusedReason}
   [:baseTableId
    {:optional true,
     :getter-doc
       "Returns the base table involved in the reason that no search index was used.\n\n@return value or {@code null} for none",
     :setter-doc
       "Specifies the base table involved in the reason that no search index was used.\n\n@param baseTable baseTable or {@code null} for none"}
    :gcp.bigquery/TableId]
   [:code
    {:optional true,
     :getter-doc
       "Returns the high-level reason for the scenario when no search index was used.\n\n@return value or {@code null} for none",
     :setter-doc
       "Specifies the high-level reason for the scenario when no search index was used.\n\n@param code code or {@code null} for none"}
    [:string {:min 1, :gen/max 1}]]
   [:indexName
    {:optional true,
     :getter-doc
       "Returns the name of the unused search index, if available.\n\n@return value or {@code null} for none",
     :setter-doc
       "Specifies the name of the unused search index, if available.\n\n@param indexName indexName or {@code null} for none"}
    [:string {:min 1, :gen/max 1}]]
   [:message
    {:optional true,
     :getter-doc
       "Returns free form human-readable reason for the scenario when no search index was used.\n\n@return value or {@code null} for none",
     :setter-doc
       "Free form human-readable reason for the scenario when no search index was used.\n\n@param message message or {@code null} for none"}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.bigquery.IndexUnusedReason"
                          {:gcp.bigquery/IndexUnusedReason schema})