;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.bigquery.CloneDefinition
  {:doc nil
   :file-git-sha "48ef654bca49c82c24b8bddcda0422691c03d230"
   :fqcn "com.google.cloud.bigquery.CloneDefinition"
   :gcp.dev/certification
     {:base-seed 1796747512497
      :manifest "27bdcb22-0283-5b0c-8fb3-ca87c9caf408"
      :passed-stages
        {:smoke 1796747512497 :standard 1796747512498 :stress 1796747512499}
      :protocol-hash
        "f6b3935defcad6843ad113c52a48e7354723da00c54c90203ad25226e2de3482"
      :timestamp "2026-12-08T16:31:54.074310602Z"}}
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
  {:post [(global/strict! :gcp.bigquery/CloneDefinition % :to-edn)]}
  (when arg
    (cond-> {}
      (.getBaseTableId arg) (assoc :baseTableId
                              (TableId/to-edn (.getBaseTableId arg)))
      (some->> (.getCloneTime arg)
               (not= ""))
        (assoc :cloneTime (.getCloneTime arg)))))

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