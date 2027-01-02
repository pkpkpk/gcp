;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.api.services.bigquery.model.TableReference
  {:doc
     "Model definition for TableReference.\n\n This is the Java data model class that specifies how to parse/serialize into the JSON that is\ntransmitted over HTTP when working with the BigQuery API. For a detailed explanation see:\nhttps://developers.google.com/api-client-library/java/google-http-java-client/json\n\n@author Google, Inc."
   :file-git-sha "71853cb52ee53d1c4f9de7baa4b49fe406c6735c"
   :fqcn "com.google.api.services.bigquery.model.TableReference"
   :gcp.dev/certification
     {:base-seed 1798842817530
      :manifest "083c8c9d-e38c-57d2-8a9a-9a89304d350d"
      :passed-stages
        {:smoke 1798842817530 :standard 1798842817531 :stress 1798842817532}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:33:37.534702226Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let not= some->> some? when])
  (:require [gcp.global :as global])
  (:import [com.google.api.services.bigquery.model TableReference]))

(declare from-edn to-edn)

(defn ^TableReference from-edn
  [arg]
  (global/strict! :gcp.api.services.bigquery.model/TableReference arg :from-edn)
  (let [o (new TableReference)]
    (when (some? (get arg :datasetId)) (.setDatasetId o (get arg :datasetId)))
    (when (some? (get arg :projectId)) (.setProjectId o (get arg :projectId)))
    (when (some? (get arg :tableId)) (.setTableId o (get arg :tableId)))
    o))

(defn to-edn
  [^TableReference arg]
  (when arg
    (let [res (cond-> {}
                (some->> (.getDatasetId arg)
                         (not= ""))
                  (assoc :datasetId (.getDatasetId arg))
                (some->> (.getProjectId arg)
                         (not= ""))
                  (assoc :projectId (.getProjectId arg))
                (some->> (.getTableId arg)
                         (not= ""))
                  (assoc :tableId (.getTableId arg)))]
      (global/strict! :gcp.api.services.bigquery.model/TableReference
                      res
                      :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Model definition for TableReference.\n\n This is the Java data model class that specifies how to parse/serialize into the JSON that is\ntransmitted over HTTP when working with the BigQuery API. For a detailed explanation see:\nhttps://developers.google.com/api-client-library/java/google-http-java-client/json\n\n@author Google, Inc.",
    :gcp/category :mutable-pojo,
    :gcp/key :gcp.api.services.bigquery.model/TableReference}
   [:datasetId
    {:optional true,
     :doc "Required. The ID of the dataset containing this table."}
    [:string {:min 1, :gen/max 1}]]
   [:projectId
    {:optional true,
     :doc "Required. The ID of the project containing this table."}
    [:string {:min 1, :gen/max 1}]]
   [:tableId
    {:optional true,
     :doc
       "Required. The ID of the table. The ID can contain Unicode characters in category L (letter), M\n(mark), N (number), Pc (connector, including underscore), Pd (dash), and Zs (space). For more\ninformation, see [General\nCategory](https://wikipedia.org/wiki/Unicode_character_property#General_Category). The maximum\nlength is 1,024 characters. Certain operations allow suffixing of the table ID with a partition\ndecorator, such as `sample_table$20190123`."}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.api.services.bigquery.model.TableReference"
                          {:gcp.api.services.bigquery.model/TableReference
                             schema})