;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.bigquery.RangePartitioning
  {:file-git-sha "038c3454011ecff892bd44471e16f184b9f05ce8"
   :fqcn "com.google.cloud.bigquery.RangePartitioning"
   :gcp.dev/certification
     {:base-seed 1798842805532
      :manifest "13344fb9-8863-5834-a083-7a946f1b21e0"
      :passed-stages
        {:smoke 1798842805532 :standard 1798842805533 :stress 1798842805534}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:33:25.537136750Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let long not= some->> some?
                   when])
  (:require [gcp.global :as global])
  (:import [com.google.cloud.bigquery RangePartitioning
            RangePartitioning$Builder RangePartitioning$Range
            RangePartitioning$Range$Builder]))

(declare from-edn to-edn Range-from-edn Range-to-edn)

(defn ^RangePartitioning$Range Range-from-edn
  [arg]
  (let [builder (RangePartitioning$Range/newBuilder)]
    (when (some? (get arg :end)) (.setEnd builder (long (get arg :end))))
    (when (some? (get arg :interval))
      (.setInterval builder (long (get arg :interval))))
    (when (some? (get arg :start)) (.setStart builder (long (get arg :start))))
    (.build builder)))

(defn Range-to-edn
  [^RangePartitioning$Range arg]
  (when arg
    (cond-> {}
      (.getEnd arg) (assoc :end (.getEnd arg))
      (.getInterval arg) (assoc :interval (.getInterval arg))
      (.getStart arg) (assoc :start (.getStart arg)))))

(def Range-schema
  [:map
   {:closed true,
    :gcp/category :nested/accessor-with-builder,
    :gcp/key :gcp.bigquery/RangePartitioning.Range}
   [:end
    {:optional true,
     :doc
       "[Required] The end of range partitioning, exclusive. The value may be `null`."}
    :i64]
   [:interval
    {:optional true,
     :doc "[Required] The width of each interval. The value may be `null`."}
    :i64]
   [:start
    {:optional true,
     :doc
       "[Required] The start of range partitioning, inclusive. The value may be `null`."}
    :i64]])

(defn ^RangePartitioning from-edn
  [arg]
  (global/strict! :gcp.bigquery/RangePartitioning arg :from-edn)
  (let [builder (RangePartitioning/newBuilder)]
    (when (some? (get arg :range))
      (.setRange builder (Range-from-edn (get arg :range))))
    (.build builder)))

(defn to-edn
  [^RangePartitioning arg]
  (when arg
    (let [res (cond-> {}
                (some->> (.getField arg)
                         (not= ""))
                  (assoc :field (.getField arg))
                (.getRange arg) (assoc :range (Range-to-edn (.getRange arg))))]
      (global/strict! :gcp.bigquery/RangePartitioning res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.bigquery/RangePartitioning}
   [:field
    {:optional true,
     :read-only? true,
     :doc "Returns the range partitioning field."}
    [:string {:min 1, :gen/max 1}]]
   [:range
    {:optional true,
     :doc "[Required] Defines the ranges for range partitioning."}
    [:ref :gcp.bigquery/RangePartitioning.Range]]])

(global/include-registry! "gcp.bigquery.RangePartitioning"
                          {:gcp.bigquery/RangePartitioning schema,
                           :gcp.bigquery/RangePartitioning.Range Range-schema})