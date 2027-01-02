;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.bigquery.Clustering
  {:file-git-sha "36af39e222ccf992d15ddbf82148b98e377b40f3"
   :fqcn "com.google.cloud.bigquery.Clustering"
   :gcp.dev/certification
     {:base-seed 1798842803412
      :manifest "13344fb9-8863-5834-a083-7a946f1b21e0"
      :passed-stages
        {:smoke 1798842803412 :standard 1798842803413 :stress 1798842803414}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:33:23.416257653Z"}}
  (:refer-clojure :only [cond-> declare defn get let seq when])
  (:require [gcp.global :as global])
  (:import [com.google.cloud.bigquery Clustering Clustering$Builder]))

(declare from-edn to-edn)

(defn ^Clustering from-edn
  [arg]
  (global/strict! :gcp.bigquery/Clustering arg :from-edn)
  (let [builder (Clustering/newBuilder)]
    (when (seq (get arg :fields)) (.setFields builder (seq (get arg :fields))))
    (.build builder)))

(defn to-edn
  [^Clustering arg]
  (when arg
    (let [res (cond-> {:fields (seq (.getFields arg))})]
      (global/strict! :gcp.bigquery/Clustering res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.bigquery/Clustering}
   [:fields [:sequential {:min 1, :gen/max 2} [:string {:min 1, :gen/max 1}]]]])

(global/include-registry! "gcp.bigquery.Clustering"
                          {:gcp.bigquery/Clustering schema})