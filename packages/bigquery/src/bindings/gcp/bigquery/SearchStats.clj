;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.bigquery.SearchStats
  {:doc "Represents Search statistics information of a search query."
   :file-git-sha "486338fc73e62e318d13d1f2f476a3cc6a1b407a"
   :fqcn "com.google.cloud.bigquery.SearchStats"
   :gcp.dev/certification
     {:base-seed 1798842814143
      :manifest "13344fb9-8863-5834-a083-7a946f1b21e0"
      :passed-stages
        {:smoke 1798842814143 :standard 1798842814144 :stress 1798842814145}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:33:34.151292973Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let mapv not= seq some->> some?
                   when])
  (:require [gcp.bigquery.IndexUnusedReason :as IndexUnusedReason]
            [gcp.global :as global])
  (:import [com.google.cloud.bigquery SearchStats SearchStats$Builder]))

(declare from-edn to-edn)

(defn ^SearchStats from-edn
  [arg]
  (global/strict! :gcp.bigquery/SearchStats arg :from-edn)
  (let [builder (SearchStats/newBuilder)]
    (when (seq (get arg :indexUnusedReasons))
      (.setIndexUnusedReasons builder
                              (mapv IndexUnusedReason/from-edn
                                (get arg :indexUnusedReasons))))
    (when (some? (get arg :indexUsageMode))
      (.setIndexUsageMode builder (get arg :indexUsageMode)))
    (.build builder)))

(defn to-edn
  [^SearchStats arg]
  (when arg
    (let [res (cond-> {}
                (seq (.getIndexUnusedReasons arg))
                  (assoc :indexUnusedReasons
                    (mapv IndexUnusedReason/to-edn
                      (.getIndexUnusedReasons arg)))
                (some->> (.getIndexUsageMode arg)
                         (not= ""))
                  (assoc :indexUsageMode (.getIndexUsageMode arg)))]
      (global/strict! :gcp.bigquery/SearchStats res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc "Represents Search statistics information of a search query.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.bigquery/SearchStats}
   [:indexUnusedReasons
    {:optional true,
     :doc
       "When index_usage_mode is UNUSED or PARTIALLY_USED, this field explains why index was not used\nin all or part of the search query. If index_usage_mode is FULLY_USED, this field is not\npopulated."}
    [:sequential {:min 1, :gen/max 2} :gcp.bigquery/IndexUnusedReason]]
   [:indexUsageMode
    {:optional true, :doc "Specifies index usage mode for the query."}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.bigquery.SearchStats"
                          {:gcp.bigquery/SearchStats schema})