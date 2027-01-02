;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.api.services.bigquery.model.QueryParameterType
  {:doc
     "The type of a query parameter.\n\n This is the Java data model class that specifies how to parse/serialize into the JSON that is\ntransmitted over HTTP when working with the BigQuery API. For a detailed explanation see:\nhttps://developers.google.com/api-client-library/java/google-http-java-client/json\n\n@author Google, Inc."
   :file-git-sha "71853cb52ee53d1c4f9de7baa4b49fe406c6735c"
   :fqcn "com.google.api.services.bigquery.model.QueryParameterType"
   :gcp.dev/certification
     {:base-seed 1798842813692
      :manifest "083c8c9d-e38c-57d2-8a9a-9a89304d350d"
      :passed-stages
        {:smoke 1798842813692 :standard 1798842813693 :stress 1798842813694}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:33:33.761959018Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let long mapv not= seq some->>
                   some? when])
  (:require [gcp.global :as global])
  (:import [com.google.api.services.bigquery.model QueryParameterType
            QueryParameterType$StructTypes]))

(declare from-edn to-edn StructTypes-from-edn StructTypes-to-edn)

(defn ^QueryParameterType$StructTypes StructTypes-from-edn
  [arg]
  (let [o (new QueryParameterType$StructTypes)]
    (when (some? (get arg :description))
      (.setDescription o (get arg :description)))
    (when (some? (get arg :name)) (.setName o (get arg :name)))
    (when (some? (get arg :type)) (.setType o (from-edn (get arg :type))))
    o))

(defn StructTypes-to-edn
  [^QueryParameterType$StructTypes arg]
  (when arg
    (cond-> {}
      (some->> (.getDescription arg)
               (not= ""))
        (assoc :description (.getDescription arg))
      (some->> (.getName arg)
               (not= ""))
        (assoc :name (.getName arg))
      (.getType arg) (assoc :type (to-edn (.getType arg))))))

(def StructTypes-schema
  [:map
   {:closed true,
    :doc "The type of a struct parameter.",
    :gcp/category :nested/mutable-pojo,
    :gcp/key :gcp.api.services.bigquery.model/QueryParameterType.StructTypes}
   [:description
    {:optional true, :doc "Optional. Human-oriented description of the field."}
    [:string {:min 1, :gen/max 1}]]
   [:name {:optional true, :doc "Optional. The name of this field."}
    [:string {:min 1, :gen/max 1}]]
   [:type {:optional true, :doc "Required. The type of this field."}
    [:ref :gcp.api.services.bigquery.model/QueryParameterType]]])

(defn ^QueryParameterType from-edn
  [arg]
  (global/strict! :gcp.api.services.bigquery.model/QueryParameterType
                  arg
                  :from-edn)
  (let [o (new QueryParameterType)]
    (when (some? (get arg :arrayType))
      (.setArrayType o (from-edn (get arg :arrayType))))
    (when (some? (get arg :rangeElementType))
      (.setRangeElementType o (from-edn (get arg :rangeElementType))))
    (when (some? (get arg :structTypes))
      (.setStructTypes o (mapv StructTypes-from-edn (get arg :structTypes))))
    (when (some? (get arg :timestampPrecision))
      (.setTimestampPrecision o (long (get arg :timestampPrecision))))
    (when (some? (get arg :type)) (.setType o (get arg :type)))
    o))

(defn to-edn
  [^QueryParameterType arg]
  (when arg
    (let [res (cond-> {}
                (.getArrayType arg) (assoc :arrayType
                                      (to-edn (.getArrayType arg)))
                (.getRangeElementType arg)
                  (assoc :rangeElementType (to-edn (.getRangeElementType arg)))
                (seq (.getStructTypes arg)) (assoc :structTypes
                                              (mapv StructTypes-to-edn
                                                (.getStructTypes arg)))
                (.getTimestampPrecision arg) (assoc :timestampPrecision
                                               (.getTimestampPrecision arg))
                (some->> (.getType arg)
                         (not= ""))
                  (assoc :type (.getType arg)))]
      (global/strict! :gcp.api.services.bigquery.model/QueryParameterType
                      res
                      :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "The type of a query parameter.\n\n This is the Java data model class that specifies how to parse/serialize into the JSON that is\ntransmitted over HTTP when working with the BigQuery API. For a detailed explanation see:\nhttps://developers.google.com/api-client-library/java/google-http-java-client/json\n\n@author Google, Inc.",
    :gcp/category :mutable-pojo,
    :gcp/key :gcp.api.services.bigquery.model/QueryParameterType}
   [:arrayType
    {:optional true,
     :doc "Optional. The type of the array's elements, if this is an array."}
    [:ref :gcp.api.services.bigquery.model/QueryParameterType]]
   [:rangeElementType
    {:optional true,
     :doc "Optional. The element type of the range, if this is a range."}
    [:ref :gcp.api.services.bigquery.model/QueryParameterType]]
   [:structTypes
    {:optional true,
     :doc
       "Optional. The types of the fields of this struct, in order, if this is a struct."}
    [:sequential {:min 1, :gen/max 2}
     [:ref :gcp.api.services.bigquery.model/QueryParameterType.StructTypes]]]
   [:timestampPrecision
    {:optional true,
     :doc
       "Optional. Precision (maximum number of total digits in base 10) for seconds of TIMESTAMP type.\nPossible values include: * 6 (Default, for TIMESTAMP type with microsecond precision) * 12 (For\nTIMESTAMP type with picosecond precision)"}
    :i64]
   [:type {:optional true, :doc "Required. The top level type of this field."}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry!
  "gcp.api.services.bigquery.model.QueryParameterType"
  {:gcp.api.services.bigquery.model/QueryParameterType schema,
   :gcp.api.services.bigquery.model/QueryParameterType.StructTypes
     StructTypes-schema})