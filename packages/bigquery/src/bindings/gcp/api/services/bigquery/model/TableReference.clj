;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.api.services.bigquery.model.TableReference
  {:doc
     "Model definition for TableReference.\n\n<p> This is the Java data model class that specifies how to parse/serialize into the JSON that is\ntransmitted over HTTP when working with the BigQuery API. For a detailed explanation see:\n<a href=\"https://developers.google.com/api-client-library/java/google-http-java-client/json\">https://developers.google.com/api-client-library/java/google-http-java-client/json</a>\n</p>\n\n@author Google, Inc."
   :file-git-sha "71853cb52ee53d1c4f9de7baa4b49fe406c6735c"
   :fqcn "com.google.api.services.bigquery.model.TableReference"
   :gcp.dev/certification
     {:base-seed 1796747426377
      :manifest "083c8c9d-e38c-57d2-8a9a-9a89304d350d"
      :passed-stages
        {:smoke 1796747426377 :standard 1796747426378 :stress 1796747426379}
      :protocol-hash
        "f6b3935defcad6843ad113c52a48e7354723da00c54c90203ad25226e2de3482"
      :timestamp "2026-12-08T16:30:27.950454039Z"}}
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
  {:post [(global/strict! :gcp.api.services.bigquery.model/TableReference
                          %
                          :to-edn)]}
  (when arg
    (cond-> {}
      (some->> (.getDatasetId arg)
               (not= ""))
        (assoc :datasetId (.getDatasetId arg))
      (some->> (.getProjectId arg)
               (not= ""))
        (assoc :projectId (.getProjectId arg))
      (some->> (.getTableId arg)
               (not= ""))
        (assoc :tableId (.getTableId arg)))))

(def schema
  [:map
   {:closed true,
    :doc
      "Model definition for TableReference.\n\n<p> This is the Java data model class that specifies how to parse/serialize into the JSON that is\ntransmitted over HTTP when working with the BigQuery API. For a detailed explanation see:\n<a href=\"https://developers.google.com/api-client-library/java/google-http-java-client/json\">https://developers.google.com/api-client-library/java/google-http-java-client/json</a>\n</p>\n\n@author Google, Inc.",
    :gcp/category :mutable-pojo,
    :gcp/key :gcp.api.services.bigquery.model/TableReference}
   [:datasetId
    {:getter-doc
       "Required. The ID of the dataset containing this table.\n\n@return value or {@code null} for none",
     :setter-doc
       "Required. The ID of the dataset containing this table.\n\n@param datasetId datasetId or {@code null} for none",
     :optional true} [:string {:min 1, :gen/max 1}]]
   [:projectId
    {:getter-doc
       "Required. The ID of the project containing this table.\n\n@return value or {@code null} for none",
     :setter-doc
       "Required. The ID of the project containing this table.\n\n@param projectId projectId or {@code null} for none",
     :optional true} [:string {:min 1, :gen/max 1}]]
   [:tableId
    {:getter-doc
       "Required. The ID of the table. The ID can contain Unicode characters in category L (letter), M\n(mark), N (number), Pc (connector, including underscore), Pd (dash), and Zs (space). For more\ninformation, see [General\nCategory](https://wikipedia.org/wiki/Unicode_character_property#General_Category). The maximum\nlength is 1,024 characters. Certain operations allow suffixing of the table ID with a partition\ndecorator, such as `sample_table$20190123`.\n\n@return value or {@code null} for none",
     :setter-doc
       "Required. The ID of the table. The ID can contain Unicode characters in category L (letter), M\n(mark), N (number), Pc (connector, including underscore), Pd (dash), and Zs (space). For more\ninformation, see [General\nCategory](https://wikipedia.org/wiki/Unicode_character_property#General_Category). The maximum\nlength is 1,024 characters. Certain operations allow suffixing of the table ID with a partition\ndecorator, such as `sample_table$20190123`.\n\n@param tableId tableId or {@code null} for none",
     :optional true} [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.api.services.bigquery.model.TableReference"
                          {:gcp.api.services.bigquery.model/TableReference
                             schema})