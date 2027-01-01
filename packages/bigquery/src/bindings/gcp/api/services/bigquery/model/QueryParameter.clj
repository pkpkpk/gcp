;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.api.services.bigquery.model.QueryParameter
  {:doc
     "A parameter given to a query.\n\n<p> This is the Java data model class that specifies how to parse/serialize into the JSON that is\ntransmitted over HTTP when working with the BigQuery API. For a detailed explanation see:\n<a href=\"https://developers.google.com/api-client-library/java/google-http-java-client/json\">https://developers.google.com/api-client-library/java/google-http-java-client/json</a>\n</p>\n\n@author Google, Inc."
   :file-git-sha "71853cb52ee53d1c4f9de7baa4b49fe406c6735c"
   :fqcn "com.google.api.services.bigquery.model.QueryParameter"
   :gcp.dev/certification
     {:base-seed 1798637191008
      :manifest "083c8c9d-e38c-57d2-8a9a-9a89304d350d"
      :passed-stages
        {:smoke 1798637191008 :standard 1798637191009 :stress 1798637191010}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:26:31.067059378Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let not= some->> some? when])
  (:require [gcp.api.services.bigquery.custom :as custom]
            [gcp.api.services.bigquery.model.QueryParameterType :as
             QueryParameterType]
            [gcp.global :as global])
  (:import [com.google.api.services.bigquery.model QueryParameter]))

(declare from-edn to-edn)

(defn ^QueryParameter from-edn
  [arg]
  (global/strict! :gcp.api.services.bigquery.model/QueryParameter arg :from-edn)
  (let [o (new QueryParameter)]
    (when (some? (get arg :name)) (.setName o (get arg :name)))
    (when (some? (get arg :parameterType))
      (.setParameterType o
                         (QueryParameterType/from-edn (get arg
                                                           :parameterType))))
    (when (some? (get arg :parameterValue))
      (.setParameterValue o
                          (custom/QueryParameterValue-from-edn
                            (get arg :parameterValue))))
    o))

(defn to-edn
  [^QueryParameter arg]
  (when arg
    (let [res (cond-> {}
                (some->> (.getName arg)
                         (not= ""))
                  (assoc :name (.getName arg))
                (.getParameterType arg) (assoc :parameterType
                                          (QueryParameterType/to-edn
                                            (.getParameterType arg)))
                (.getParameterValue arg) (assoc :parameterValue
                                           (custom/QueryParameterValue-to-edn
                                             (.getParameterValue arg))))]
      (global/strict! :gcp.api.services.bigquery.model/QueryParameter
                      res
                      :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "A parameter given to a query.\n\n<p> This is the Java data model class that specifies how to parse/serialize into the JSON that is\ntransmitted over HTTP when working with the BigQuery API. For a detailed explanation see:\n<a href=\"https://developers.google.com/api-client-library/java/google-http-java-client/json\">https://developers.google.com/api-client-library/java/google-http-java-client/json</a>\n</p>\n\n@author Google, Inc.",
    :gcp/category :mutable-pojo,
    :gcp/key :gcp.api.services.bigquery.model/QueryParameter}
   [:name
    {:getter-doc
       "Optional. If unset, this is a positional parameter. Otherwise, should be unique within a query.\n\n@return value or {@code null} for none",
     :setter-doc
       "Optional. If unset, this is a positional parameter. Otherwise, should be unique within a query.\n\n@param name name or {@code null} for none",
     :optional true} [:string {:min 1, :gen/max 1}]]
   [:parameterType
    {:getter-doc
       "Required. The type of this parameter.\n\n@return value or {@code null} for none",
     :setter-doc
       "Required. The type of this parameter.\n\n@param parameterType parameterType or {@code null} for none",
     :optional true} :gcp.api.services.bigquery.model/QueryParameterType]
   [:parameterValue
    {:getter-doc
       "Required. The value of this parameter.\n\n@return value or {@code null} for none",
     :setter-doc
       "Required. The value of this parameter.\n\n@param parameterValue parameterValue or {@code null} for none",
     :optional true} :gcp.api.services.bigquery.model/QueryParameterValue]])

(global/include-registry! "gcp.api.services.bigquery.model.QueryParameter"
                          {:gcp.api.services.bigquery.model/QueryParameter
                             schema})