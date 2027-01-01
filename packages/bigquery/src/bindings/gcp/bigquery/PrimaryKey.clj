;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.bigquery.PrimaryKey
  {:doc nil
   :file-git-sha "90b1e1a8b33e2f0ceedc9cdba1410c0f0053f7e8"
   :fqcn "com.google.cloud.bigquery.PrimaryKey"
   :gcp.dev/certification
     {:base-seed 1798637181792
      :manifest "13344fb9-8863-5834-a083-7a946f1b21e0"
      :passed-stages
        {:smoke 1798637181792 :standard 1798637181793 :stress 1798637181794}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:26:21.796259020Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let seq when])
  (:require [gcp.global :as global])
  (:import [com.google.cloud.bigquery PrimaryKey PrimaryKey$Builder]))

(declare from-edn to-edn)

(defn ^PrimaryKey from-edn
  [arg]
  (global/strict! :gcp.bigquery/PrimaryKey arg :from-edn)
  (let [builder (PrimaryKey/newBuilder)]
    (when (seq (get arg :columns))
      (.setColumns builder (seq (get arg :columns))))
    (.build builder)))

(defn to-edn
  [^PrimaryKey arg]
  (when arg
    (let [res (cond-> {}
                (seq (.getColumns arg)) (assoc :columns
                                          (seq (.getColumns arg))))]
      (global/strict! :gcp.bigquery/PrimaryKey res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc nil,
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.bigquery/PrimaryKey}
   [:columns
    {:optional true, :setter-doc "The column names that are primary keys. *"}
    [:sequential {:min 1, :gen/max 2} [:string {:min 1, :gen/max 1}]]]])

(global/include-registry! "gcp.bigquery.PrimaryKey"
                          {:gcp.bigquery/PrimaryKey schema})