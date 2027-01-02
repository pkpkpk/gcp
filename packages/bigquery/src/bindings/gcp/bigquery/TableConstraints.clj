;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.bigquery.TableConstraints
  {:file-git-sha "90b1e1a8b33e2f0ceedc9cdba1410c0f0053f7e8"
   :fqcn "com.google.cloud.bigquery.TableConstraints"
   :gcp.dev/certification
     {:base-seed 1798842808115
      :manifest "13344fb9-8863-5834-a083-7a946f1b21e0"
      :passed-stages
        {:smoke 1798842808115 :standard 1798842808116 :stress 1798842808117}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:33:28.123356873Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let mapv seq some? when])
  (:require [gcp.bigquery.ForeignKey :as ForeignKey]
            [gcp.bigquery.PrimaryKey :as PrimaryKey]
            [gcp.global :as global])
  (:import [com.google.cloud.bigquery TableConstraints
            TableConstraints$Builder]))

(declare from-edn to-edn)

(defn ^TableConstraints from-edn
  [arg]
  (global/strict! :gcp.bigquery/TableConstraints arg :from-edn)
  (let [builder (TableConstraints/newBuilder)]
    (when (seq (get arg :foreignKeys))
      (.setForeignKeys builder
                       (mapv ForeignKey/from-edn (get arg :foreignKeys))))
    (when (some? (get arg :primaryKey))
      (.setPrimaryKey builder (PrimaryKey/from-edn (get arg :primaryKey))))
    (.build builder)))

(defn to-edn
  [^TableConstraints arg]
  (when arg
    (let [res (cond-> {}
                (seq (.getForeignKeys arg)) (assoc :foreignKeys
                                              (mapv ForeignKey/to-edn
                                                (.getForeignKeys arg)))
                (.getPrimaryKey arg)
                  (assoc :primaryKey (PrimaryKey/to-edn (.getPrimaryKey arg))))]
      (global/strict! :gcp.bigquery/TableConstraints res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.bigquery/TableConstraints}
   [:foreignKeys
    {:optional true,
     :doc "The list of foreign keys for the table constraints. *"}
    [:sequential {:min 1, :gen/max 2} :gcp.bigquery/ForeignKey]]
   [:primaryKey
    {:optional true, :doc "The primary key for the table constraints. *"}
    :gcp.bigquery/PrimaryKey]])

(global/include-registry! "gcp.bigquery.TableConstraints"
                          {:gcp.bigquery/TableConstraints schema})