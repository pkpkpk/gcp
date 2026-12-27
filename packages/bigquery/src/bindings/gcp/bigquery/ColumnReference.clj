;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.bigquery.ColumnReference
  {:doc nil
   :file-git-sha "90b1e1a8b33e2f0ceedc9cdba1410c0f0053f7e8"
   :fqcn "com.google.cloud.bigquery.ColumnReference"
   :gcp.dev/certification
     {:base-seed 1798404824174
      :manifest "13344fb9-8863-5834-a083-7a946f1b21e0"
      :passed-stages
        {:smoke 1798404824174 :standard 1798404824175 :stress 1798404824176}
      :protocol-hash
        "d7f465afe14d283333d0b500bc76bec60270d776c51cc012968b75af9ed60136"
      :timestamp "2026-12-27T20:53:45.686463531Z"}}
  (:require [gcp.global :as global])
  (:import [com.google.cloud.bigquery ColumnReference ColumnReference$Builder]))

(declare from-edn to-edn)

(defn ^ColumnReference from-edn
  [arg]
  (global/strict! :gcp.bigquery/ColumnReference arg :from-edn)
  (let [builder (ColumnReference/newBuilder)]
    (when (some? (get arg :referencedColumn))
      (.setReferencedColumn builder (get arg :referencedColumn)))
    (when (some? (get arg :referencingColumn))
      (.setReferencingColumn builder (get arg :referencingColumn)))
    (.build builder)))

(defn to-edn
  [^ColumnReference arg]
  {:post [(global/strict! :gcp.bigquery/ColumnReference % :to-edn)]}
  (when arg
    (cond-> {}
      (some->> (.getReferencedColumn arg)
               (not= ""))
        (assoc :referencedColumn (.getReferencedColumn arg))
      (some->> (.getReferencingColumn arg)
               (not= ""))
        (assoc :referencingColumn (.getReferencingColumn arg)))))

(def schema
  [:map
   {:closed true,
    :doc nil,
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.bigquery/ColumnReference}
   [:referencedColumn
    {:optional true, :setter-doc "The target column of this reference. *"}
    [:string {:min 1, :gen/max 1}]]
   [:referencingColumn
    {:optional true, :setter-doc "The source column of this reference. *"}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.bigquery.ColumnReference"
                          {:gcp.bigquery/ColumnReference schema})