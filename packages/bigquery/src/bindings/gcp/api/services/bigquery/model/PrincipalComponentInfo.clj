;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.api.services.bigquery.model.PrincipalComponentInfo
  {:doc
     "Principal component infos, used only for eigen decomposition based models, e.g., PCA. Ordered by\nexplained_variance in the descending order.\n\n<p> This is the Java data model class that specifies how to parse/serialize into the JSON that is\ntransmitted over HTTP when working with the BigQuery API. For a detailed explanation see:\n<a href=\"https://developers.google.com/api-client-library/java/google-http-java-client/json\">https://developers.google.com/api-client-library/java/google-http-java-client/json</a>\n</p>\n\n@author Google, Inc."
   :file-git-sha "71853cb52ee53d1c4f9de7baa4b49fe406c6735c"
   :fqcn "com.google.api.services.bigquery.model.PrincipalComponentInfo"
   :gcp.dev/certification
     {:base-seed 1798637184514
      :manifest "083c8c9d-e38c-57d2-8a9a-9a89304d350d"
      :passed-stages
        {:smoke 1798637184514 :standard 1798637184515 :stress 1798637184516}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:26:24.517941451Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn double get let long some? when])
  (:require [gcp.global :as global])
  (:import [com.google.api.services.bigquery.model PrincipalComponentInfo]))

(declare from-edn to-edn)

(defn ^PrincipalComponentInfo from-edn
  [arg]
  (global/strict! :gcp.api.services.bigquery.model/PrincipalComponentInfo
                  arg
                  :from-edn)
  (let [o (new PrincipalComponentInfo)]
    (when (some? (get arg :cumulativeExplainedVarianceRatio))
      (.setCumulativeExplainedVarianceRatio
        o
        (double (get arg :cumulativeExplainedVarianceRatio))))
    (when (some? (get arg :explainedVariance))
      (.setExplainedVariance o (double (get arg :explainedVariance))))
    (when (some? (get arg :explainedVarianceRatio))
      (.setExplainedVarianceRatio o (double (get arg :explainedVarianceRatio))))
    (when (some? (get arg :principalComponentId))
      (.setPrincipalComponentId o (long (get arg :principalComponentId))))
    o))

(defn to-edn
  [^PrincipalComponentInfo arg]
  (when arg
    (let [res (cond-> {}
                (.getCumulativeExplainedVarianceRatio arg)
                  (assoc :cumulativeExplainedVarianceRatio
                    (.getCumulativeExplainedVarianceRatio arg))
                (.getExplainedVariance arg) (assoc :explainedVariance
                                              (.getExplainedVariance arg))
                (.getExplainedVarianceRatio arg) (assoc :explainedVarianceRatio
                                                   (.getExplainedVarianceRatio
                                                     arg))
                (.getPrincipalComponentId arg)
                  (assoc :principalComponentId (.getPrincipalComponentId arg)))]
      (global/strict! :gcp.api.services.bigquery.model/PrincipalComponentInfo
                      res
                      :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Principal component infos, used only for eigen decomposition based models, e.g., PCA. Ordered by\nexplained_variance in the descending order.\n\n<p> This is the Java data model class that specifies how to parse/serialize into the JSON that is\ntransmitted over HTTP when working with the BigQuery API. For a detailed explanation see:\n<a href=\"https://developers.google.com/api-client-library/java/google-http-java-client/json\">https://developers.google.com/api-client-library/java/google-http-java-client/json</a>\n</p>\n\n@author Google, Inc.",
    :gcp/category :mutable-pojo,
    :gcp/key :gcp.api.services.bigquery.model/PrincipalComponentInfo}
   [:cumulativeExplainedVarianceRatio
    {:getter-doc
       "The explained_variance is pre-ordered in the descending order to compute the cumulative\nexplained variance ratio.\n\n@return value or {@code null} for none",
     :setter-doc
       "The explained_variance is pre-ordered in the descending order to compute the cumulative\nexplained variance ratio.\n\n@param cumulativeExplainedVarianceRatio cumulativeExplainedVarianceRatio or {@code null} for none",
     :optional true} :f64]
   [:explainedVariance
    {:getter-doc
       "Explained variance by this principal component, which is simply the eigenvalue.\n\n@return value or {@code null} for none",
     :setter-doc
       "Explained variance by this principal component, which is simply the eigenvalue.\n\n@param explainedVariance explainedVariance or {@code null} for none",
     :optional true} :f64]
   [:explainedVarianceRatio
    {:getter-doc
       "Explained_variance over the total explained variance.\n\n@return value or {@code null} for none",
     :setter-doc
       "Explained_variance over the total explained variance.\n\n@param explainedVarianceRatio explainedVarianceRatio or {@code null} for none",
     :optional true} :f64]
   [:principalComponentId
    {:getter-doc
       "Id of the principal component.\n\n@return value or {@code null} for none",
     :setter-doc
       "Id of the principal component.\n\n@param principalComponentId principalComponentId or {@code null} for none",
     :optional true} :i64]])

(global/include-registry!
  "gcp.api.services.bigquery.model.PrincipalComponentInfo"
  {:gcp.api.services.bigquery.model/PrincipalComponentInfo schema})