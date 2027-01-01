;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.bigquery.CloneDefinition
  {:doc nil
   :file-git-sha "48ef654bca49c82c24b8bddcda0422691c03d230"
   :fqcn "com.google.cloud.bigquery.CloneDefinition"
   :gcp.dev/certification
     {:base-seed 1798637196498
      :manifest "13344fb9-8863-5834-a083-7a946f1b21e0"
      :passed-stages
        {:smoke 1798637196498 :standard 1798637196499 :stress 1798637196500}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:26:36.502952452Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let not= some->> some? when])
  (:require [gcp.bigquery.TableId :as TableId]
            [gcp.global :as global])
  (:import [com.google.cloud.bigquery CloneDefinition CloneDefinition$Builder]))

(declare from-edn to-edn)

(defn ^CloneDefinition from-edn
  [arg]
  (global/strict! :gcp.bigquery/CloneDefinition arg :from-edn)
  (let [builder (CloneDefinition/newBuilder)]
    (when (some? (get arg :baseTableId))
      (.setBaseTableId builder (TableId/from-edn (get arg :baseTableId))))
    (when (some? (get arg :cloneTime))
      (.setCloneTime builder (get arg :cloneTime)))
    (.build builder)))

(defn to-edn
  [^CloneDefinition arg]
  (when arg
    (let [res (cond-> {}
                (.getBaseTableId arg) (assoc :baseTableId
                                        (TableId/to-edn (.getBaseTableId arg)))
                (some->> (.getCloneTime arg)
                         (not= ""))
                  (assoc :cloneTime (.getCloneTime arg)))]
      (global/strict! :gcp.bigquery/CloneDefinition res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc nil,
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.bigquery/CloneDefinition}
   [:baseTableId
    {:optional true,
     :setter-doc "Reference describing the ID of the table that was Cloned. *"}
    :gcp.bigquery/TableId]
   [:cloneTime
    {:optional true,
     :setter-doc
       "The time at which the base table was Cloned. This value is reported in the JSON response\nusing RFC3339 format. *"}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.bigquery.CloneDefinition"
                          {:gcp.bigquery/CloneDefinition schema})