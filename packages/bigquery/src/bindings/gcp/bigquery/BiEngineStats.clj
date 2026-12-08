;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.bigquery.BiEngineStats
  {:doc
     "BIEngineStatistics contains query statistics specific to the use of BI Engine."
   :file-git-sha "f4502aa716b19dd5836c19ac14e3167601e7f8a3"
   :fqcn "com.google.cloud.bigquery.BiEngineStats"
   :gcp.dev/certification
     {:base-seed 1796747396366
      :manifest "27bdcb22-0283-5b0c-8fb3-ca87c9caf408"
      :passed-stages
        {:smoke 1796747396366 :standard 1796747396367 :stress 1796747396368}
      :protocol-hash
        "f6b3935defcad6843ad113c52a48e7354723da00c54c90203ad25226e2de3482"
      :timestamp "2026-12-08T16:29:57.916123514Z"}}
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
  {:post [(global/strict! :gcp.bigquery/BiEngineStats % :to-edn)]}
  (when arg
    (cond-> {}
      (some->> (.getBiEngineMode arg)
               (not= ""))
        (assoc :biEngineMode (.getBiEngineMode arg))
      (seq (.getBiEngineReasons arg)) (assoc :biEngineReasons
                                        (mapv BiEngineReason/to-edn
                                          (.getBiEngineReasons arg))))))

(def schema
  [:map
   {:closed true,
    :doc
      "BIEngineStatistics contains query statistics specific to the use of BI Engine.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.bigquery/BiEngineStats}
   [:biEngineMode
    {:optional true,
     :getter-doc
       "Specifies which mode of BI Engine acceleration was performed (if any).\n\n@return value or {@code null} for none",
     :setter-doc
       "Specifies which mode of BI Engine acceleration was performed (if any).\n\n@param biEngineMode biEngineMode or {@code null} for none"}
    [:string {:min 1, :gen/max 1}]]
   [:biEngineReasons
    {:optional true,
     :getter-doc
       "In case of DISABLED or PARTIAL bi_engine_mode, these contain the explanatory reasons as to why\nBI Engine could not accelerate. In case the full query was accelerated, this field is not\npopulated.\n\n@return value or {@code null} for none",
     :setter-doc
       "In case of DISABLED or PARTIAL bi_engine_mode, these contain the explanatory reasons as to\nwhy BI Engine could not accelerate. In case the full query was accelerated, this field is not\npopulated.\n\n@param biEngineReasons biEngineReasons or {@code null} for none"}
    [:sequential {:min 1, :gen/max 2} :gcp.bigquery/BiEngineReason]]])

(global/include-registry! "gcp.bigquery.BiEngineStats"
                          {:gcp.bigquery/BiEngineStats schema})