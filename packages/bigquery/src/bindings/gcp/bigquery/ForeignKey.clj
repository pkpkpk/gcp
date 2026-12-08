;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.bigquery.ForeignKey
  {:doc nil
   :file-git-sha "90b1e1a8b33e2f0ceedc9cdba1410c0f0053f7e8"
   :fqcn "com.google.cloud.bigquery.ForeignKey"
   :gcp.dev/certification
     {:base-seed 1796746136856
      :manifest "27bdcb22-0283-5b0c-8fb3-ca87c9caf408"
      :passed-stages
        {:smoke 1796746136856 :standard 1796746136857 :stress 1796746136858}
      :protocol-hash
        "f6b3935defcad6843ad113c52a48e7354723da00c54c90203ad25226e2de3482"
      :timestamp "2026-12-08T16:08:58.431707822Z"}}
  (:require [gcp.bigquery.ColumnReference :as ColumnReference]
            [gcp.bigquery.TableId :as TableId]
            [gcp.global :as global])
  (:import [com.google.cloud.bigquery ForeignKey ForeignKey$Builder]))

(declare from-edn to-edn)

(defn ^ForeignKey from-edn
  [arg]
  (global/strict! :gcp.bigquery/ForeignKey arg :from-edn)
  (let [builder (ForeignKey/newBuilder)]
    (when (seq (get arg :columnReferences))
      (.setColumnReferences builder
                            (mapv ColumnReference/from-edn
                              (get arg :columnReferences))))
    (when (some? (get arg :name)) (.setName builder (get arg :name)))
    (when (some? (get arg :referencedTable))
      (.setReferencedTable builder
                           (TableId/from-edn (get arg :referencedTable))))
    (.build builder)))

(defn to-edn
  [^ForeignKey arg]
  {:post [(global/strict! :gcp.bigquery/ForeignKey % :to-edn)]}
  (when arg
    (cond-> {}
      (seq (.getColumnReferences arg)) (assoc :columnReferences
                                         (mapv ColumnReference/to-edn
                                           (.getColumnReferences arg)))
      (some->> (.getName arg)
               (not= ""))
        (assoc :name (.getName arg))
      (.getReferencedTable arg) (assoc :referencedTable
                                  (TableId/to-edn (.getReferencedTable arg))))))

(def schema
  [:map
   {:closed true,
    :doc nil,
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.bigquery/ForeignKey}
   [:columnReferences
    {:optional true,
     :setter-doc "The set of column references for this foreign key. *"}
    [:sequential {:min 1, :gen/max 2} :gcp.bigquery/ColumnReference]]
   [:name {:optional true, :setter-doc "The name of the foreign key. *"}
    [:string {:min 1, :gen/max 1}]]
   [:referencedTable
    {:optional true, :setter-doc "The table referenced by this foreign key. *"}
    :gcp.bigquery/TableId]])

(global/include-registry! "gcp.bigquery.ForeignKey"
                          {:gcp.bigquery/ForeignKey schema})