;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.bigquery.AvroOptions
  {:doc
     "Google BigQuery options for AVRO format. This class wraps some properties of AVRO files used by\nBigQuery to parse external data."
   :file-git-sha "8041c3ff309ffbb7ee817d30e6bc9d905929f9d8"
   :fqcn "com.google.cloud.bigquery.AvroOptions"
   :gcp.dev/certification
     {:base-seed 1798637181923
      :manifest "13344fb9-8863-5834-a083-7a946f1b21e0"
      :passed-stages
        {:smoke 1798637181923 :standard 1798637181924 :stress 1798637181925}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:26:21.926238108Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let some? when])
  (:require [gcp.global :as global])
  (:import [com.google.cloud.bigquery AvroOptions AvroOptions$Builder]))

(declare from-edn to-edn)

(defn ^AvroOptions from-edn
  [arg]
  (global/strict! :gcp.bigquery/AvroOptions arg :from-edn)
  (let [builder (AvroOptions/newBuilder)]
    (when (some? (get arg :useAvroLogicalTypes))
      (.setUseAvroLogicalTypes builder (get arg :useAvroLogicalTypes)))
    (.build builder)))

(defn to-edn
  [^AvroOptions arg]
  (when arg
    (let [res (cond-> {:type "AVRO"}
                (.useAvroLogicalTypes arg) (assoc :useAvroLogicalTypes
                                             (.useAvroLogicalTypes arg)))]
      (global/strict! :gcp.bigquery/AvroOptions res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Google BigQuery options for AVRO format. This class wraps some properties of AVRO files used by\nBigQuery to parse external data.",
    :gcp/category :variant-accessor,
    :gcp/key :gcp.bigquery/AvroOptions} [:type [:= "AVRO"]]
   [:useAvroLogicalTypes
    {:optional true,
     :getter-doc
       "Returns whether BigQuery should interpret logical types as the corresponding BigQuery data type\n(for example, TIMESTAMP), instead of using the raw type (for example, INTEGER).",
     :setter-doc
       "[Optional] Sets whether BigQuery should interpret logical types as the corresponding BigQuery\ndata type (for example, TIMESTAMP), instead of using the raw type (for example, INTEGER)."}
    :boolean]])

(global/include-registry! "gcp.bigquery.AvroOptions"
                          {:gcp.bigquery/AvroOptions schema})