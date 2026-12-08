;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.bigquery.RangePartitioning
  {:doc nil
   :file-git-sha "038c3454011ecff892bd44471e16f184b9f05ce8"
   :fqcn "com.google.cloud.bigquery.RangePartitioning"
   :gcp.dev/certification
     {:base-seed 1796746098769
      :manifest "27bdcb22-0283-5b0c-8fb3-ca87c9caf408"
      :passed-stages
        {:smoke 1796746098769 :standard 1796746098770 :stress 1796746098771}
      :protocol-hash
        "f6b3935defcad6843ad113c52a48e7354723da00c54c90203ad25226e2de3482"
      :timestamp "2026-12-08T16:08:20.292124333Z"}}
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
    :doc nil,
    :gcp/category :nested/accessor-with-builder,
    :gcp/key :gcp.bigquery/RangePartitioning.Range}
   [:end
    {:optional true,
     :getter-doc "Returns the end of range partitioning.",
     :setter-doc
       "[Required] The end of range partitioning, exclusive. The value may be {@code null}."}
    :i64]
   [:interval
    {:optional true,
     :getter-doc "Returns the width of each interval.",
     :setter-doc
       "[Required] The width of each interval. The value may be {@code null}."}
    :i64]
   [:start
    {:optional true,
     :getter-doc "Returns the start of range partitioning.",
     :setter-doc
       "[Required] The start of range partitioning, inclusive. The value may be {@code null}."}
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
  {:post [(global/strict! :gcp.bigquery/RangePartitioning % :to-edn)]}
  (when arg
    (cond-> {}
      (some->> (.getField arg)
               (not= ""))
        (assoc :field (.getField arg))
      (.getRange arg) (assoc :range (Range-to-edn (.getRange arg))))))

(def schema
  [:map
   {:closed true,
    :doc nil,
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.bigquery/RangePartitioning}
   [:field
    {:optional true,
     :read-only? true,
     :getter-doc "Returns the range partitioning field."}
    [:string {:min 1, :gen/max 1}]]
   [:range
    {:optional true,
     :getter-doc "Returns the range of range partitioning.",
     :setter-doc
       "[Required] Defines the ranges for range partitioning.\n\n@param range range or {@code null} for none"}
    [:ref :gcp.bigquery/RangePartitioning.Range]]])

(global/include-registry! "gcp.bigquery.RangePartitioning"
                          {:gcp.bigquery/RangePartitioning schema,
                           :gcp.bigquery/RangePartitioning.Range Range-schema})