;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.bigquery.BigtableOptions
  {:doc nil
   :file-git-sha "8ef4330789702c93ec5ef8843f2202ccea1e9e36"
   :fqcn "com.google.cloud.bigquery.BigtableOptions"
   :gcp.dev/certification
     {:base-seed 1798637182014
      :manifest "13344fb9-8863-5834-a083-7a946f1b21e0"
      :passed-stages
        {:smoke 1798637182014 :standard 1798637182015 :stress 1798637182016}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:26:22.022604746Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let mapv seq some? when])
  (:require [gcp.bigquery.BigtableColumnFamily :as BigtableColumnFamily]
            [gcp.global :as global])
  (:import [com.google.cloud.bigquery BigtableOptions BigtableOptions$Builder]))

(declare from-edn to-edn)

(defn ^BigtableOptions from-edn
  [arg]
  (global/strict! :gcp.bigquery/BigtableOptions arg :from-edn)
  (let [builder (BigtableOptions/newBuilder)]
    (when (some? (get arg :columnFamilies))
      (.setColumnFamilies builder
                          (mapv BigtableColumnFamily/from-edn
                            (get arg :columnFamilies))))
    (when (some? (get arg :ignoreUnspecifiedColumnFamilies))
      (.setIgnoreUnspecifiedColumnFamilies
        builder
        (get arg :ignoreUnspecifiedColumnFamilies)))
    (when (some? (get arg :readRowkeyAsString))
      (.setReadRowkeyAsString builder (get arg :readRowkeyAsString)))
    (.build builder)))

(defn to-edn
  [^BigtableOptions arg]
  (when arg
    (let [res (cond-> {:type "BIGTABLE"}
                (seq (.getColumnFamilies arg))
                  (assoc :columnFamilies
                    (mapv BigtableColumnFamily/to-edn (.getColumnFamilies arg)))
                (.getIgnoreUnspecifiedColumnFamilies arg)
                  (assoc :ignoreUnspecifiedColumnFamilies
                    (.getIgnoreUnspecifiedColumnFamilies arg))
                (.getReadRowkeyAsString arg) (assoc :readRowkeyAsString
                                               (.getReadRowkeyAsString arg)))]
      (global/strict! :gcp.bigquery/BigtableOptions res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc nil,
    :gcp/category :variant-accessor,
    :gcp/key :gcp.bigquery/BigtableOptions} [:type [:= "BIGTABLE"]]
   [:columnFamilies
    {:optional true,
     :setter-doc
       "List of column families to expose in the table schema along with their types.\n\n<p>This list restricts the column families that can be referenced in queries and specifies\ntheir value types. You can use this list to do type conversions - see the 'type' field for\nmore details. If you leave this list empty, all column families are present in the table\nschema and their values are read as BYTES. During a query only the column families referenced\nin that query are read from Bigtable."}
    [:sequential {:min 1, :gen/max 2} :gcp.bigquery/BigtableColumnFamily]]
   [:ignoreUnspecifiedColumnFamilies
    {:optional true,
     :setter-doc
       "If field is true, then the column families that are not specified in columnFamilies list are\nnot exposed in the table schema. Otherwise, they are read with BYTES type values. The default\nvalue is false."}
    :boolean]
   [:readRowkeyAsString
    {:optional true,
     :setter-doc
       "If readRowkeyAsString is true, then the rowkey column families will be read and converted to\nstring. Otherwise they are read with BYTES type values and users need to manually cast them\nwith CAST if necessary. The default value is false."}
    :boolean]])

(global/include-registry! "gcp.bigquery.BigtableOptions"
                          {:gcp.bigquery/BigtableOptions schema})