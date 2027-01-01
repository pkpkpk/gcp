;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.bigquery.ModelTableDefinition
  {:doc
     "A Google BigQuery Model table definition. This definition is used to represent a BigQuery ML\nmodel.\n\n@see <a href=\"https://docs.cloud.google.com/bigquery/docs/bqml-introduction\">BigQuery ML\n    Model</a>"
   :file-git-sha "e62879504b96a68b77f3dbb0796001fe2a89d122"
   :fqcn "com.google.cloud.bigquery.ModelTableDefinition"
   :gcp.dev/certification
     {:base-seed 1798637185449
      :manifest "13344fb9-8863-5834-a083-7a946f1b21e0"
      :passed-stages
        {:smoke 1798637185449 :standard 1798637185450 :stress 1798637185451}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:26:25.700979221Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let long not= some->> some?
                   when])
  (:require [gcp.bigquery.Schema :as Schema]
            [gcp.global :as global])
  (:import [com.google.cloud.bigquery ModelTableDefinition
            ModelTableDefinition$Builder]))

(declare from-edn to-edn)

(defn ^ModelTableDefinition from-edn
  [arg]
  (global/strict! :gcp.bigquery/ModelTableDefinition arg :from-edn)
  (let [builder (ModelTableDefinition/newBuilder)]
    (when (some? (get arg :location))
      (.setLocation builder (get arg :location)))
    (when (some? (get arg :numBytes))
      (.setNumBytes builder (long (get arg :numBytes))))
    (.build builder)))

(defn to-edn
  [^ModelTableDefinition arg]
  (when arg
    (let [res (cond-> {:type "MODEL"}
                (some->> (.getLocation arg)
                         (not= ""))
                  (assoc :location (.getLocation arg))
                (.getNumBytes arg) (assoc :numBytes (.getNumBytes arg))
                (.getSchema arg) (assoc :schema
                                   (Schema/to-edn (.getSchema arg))))]
      (global/strict! :gcp.bigquery/ModelTableDefinition res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "A Google BigQuery Model table definition. This definition is used to represent a BigQuery ML\nmodel.\n\n@see <a href=\"https://docs.cloud.google.com/bigquery/docs/bqml-introduction\">BigQuery ML\n    Model</a>",
    :gcp/category :variant-accessor,
    :gcp/key :gcp.bigquery/ModelTableDefinition} [:type [:= "MODEL"]]
   [:location
    {:optional true,
     :getter-doc
       "Returns the geographic location where the table should reside. This value is inherited from the\ndataset.\n\n@see <a href=\"https://docs.cloud.google.com/bigquery/docs/locations\">Dataset Location</a>"}
    [:string {:min 1, :gen/max 1}]]
   [:numBytes
    {:optional true,
     :getter-doc
       "Returns the size of this table in bytes, excluding any data in the streaming buffer."}
    :i64]
   [:schema
    {:optional true,
     :read-only? true,
     :getter-doc "Returns the table's schema."} :gcp.bigquery/Schema]])

(global/include-registry! "gcp.bigquery.ModelTableDefinition"
                          {:gcp.bigquery/ModelTableDefinition schema})