;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.bigquery.BiEngineStats
  {:doc
     "BIEngineStatistics contains query statistics specific to the use of BI Engine."
   :file-git-sha "f4502aa716b19dd5836c19ac14e3167601e7f8a3"
   :fqcn "com.google.cloud.bigquery.BiEngineStats"
   :gcp.dev/certification
     {:base-seed 1798842813963
      :manifest "13344fb9-8863-5834-a083-7a946f1b21e0"
      :passed-stages
        {:smoke 1798842813963 :standard 1798842813964 :stress 1798842813965}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:33:33.969902766Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let mapv not= seq some->> some?
                   when])
  (:require [gcp.bigquery.BiEngineReason :as BiEngineReason]
            [gcp.global :as global])
  (:import [com.google.cloud.bigquery BiEngineStats BiEngineStats$Builder]))

(declare from-edn to-edn)

(defn ^BiEngineStats from-edn
  [arg]
  (global/strict! :gcp.bigquery/BiEngineStats arg :from-edn)
  (let [builder (BiEngineStats/newBuilder)]
    (when (some? (get arg :biEngineMode))
      (.setBiEngineMode builder (get arg :biEngineMode)))
    (when (seq (get arg :biEngineReasons))
      (.setBiEngineReasons builder
                           (mapv BiEngineReason/from-edn
                             (get arg :biEngineReasons))))
    (.build builder)))

(defn to-edn
  [^BiEngineStats arg]
  (when arg
    (let [res (cond-> {}
                (some->> (.getBiEngineMode arg)
                         (not= ""))
                  (assoc :biEngineMode (.getBiEngineMode arg))
                (seq (.getBiEngineReasons arg))
                  (assoc :biEngineReasons
                    (mapv BiEngineReason/to-edn (.getBiEngineReasons arg))))]
      (global/strict! :gcp.bigquery/BiEngineStats res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "BIEngineStatistics contains query statistics specific to the use of BI Engine.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.bigquery/BiEngineStats}
   [:biEngineMode
    {:optional true,
     :doc
       "Specifies which mode of BI Engine acceleration was performed (if any)."}
    [:string {:min 1, :gen/max 1}]]
   [:biEngineReasons
    {:optional true,
     :doc
       "In case of DISABLED or PARTIAL bi_engine_mode, these contain the explanatory reasons as to why\nBI Engine could not accelerate. In case the full query was accelerated, this field is not\npopulated."}
    [:sequential {:min 1, :gen/max 2} :gcp.bigquery/BiEngineReason]]])

(global/include-registry! "gcp.bigquery.BiEngineStats"
                          {:gcp.bigquery/BiEngineStats schema})