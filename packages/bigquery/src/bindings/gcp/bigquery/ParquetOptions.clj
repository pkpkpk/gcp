;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.bigquery.ParquetOptions
  {:doc nil
   :file-git-sha "e62879504b96a68b77f3dbb0796001fe2a89d122"
   :fqcn "com.google.cloud.bigquery.ParquetOptions"
   :gcp.dev/certification
     {:base-seed 1798637182131
      :manifest "13344fb9-8863-5834-a083-7a946f1b21e0"
      :passed-stages
        {:smoke 1798637182131 :standard 1798637182132 :stress 1798637182133}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:26:22.135268725Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let not= some->> some? when])
  (:require [gcp.global :as global])
  (:import [com.google.cloud.bigquery ParquetOptions ParquetOptions$Builder]))

(declare from-edn to-edn)

(defn ^ParquetOptions from-edn
  [arg]
  (global/strict! :gcp.bigquery/ParquetOptions arg :from-edn)
  (let [builder (ParquetOptions/newBuilder)]
    (when (some? (get arg :enableListInference))
      (.setEnableListInference builder (get arg :enableListInference)))
    (when (some? (get arg :enumAsString))
      (.setEnumAsString builder (get arg :enumAsString)))
    (when (some? (get arg :mapTargetType))
      (.setMapTargetType builder (get arg :mapTargetType)))
    (.build builder)))

(defn to-edn
  [^ParquetOptions arg]
  (when arg
    (let [res (cond-> {:type "PARQUET"}
                (.getEnableListInference arg) (assoc :enableListInference
                                                (.getEnableListInference arg))
                (.getEnumAsString arg) (assoc :enumAsString
                                         (.getEnumAsString arg))
                (some->> (.getMapTargetType arg)
                         (not= ""))
                  (assoc :mapTargetType (.getMapTargetType arg)))]
      (global/strict! :gcp.bigquery/ParquetOptions res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc nil,
    :gcp/category :variant-accessor,
    :gcp/key :gcp.bigquery/ParquetOptions} [:type [:= "PARQUET"]]
   [:enableListInference {:optional true} :boolean]
   [:enumAsString {:optional true} :boolean]
   [:mapTargetType
    {:optional true,
     :getter-doc "Returns how the Parquet map is represented.",
     :setter-doc
       "[Optional] Indicates how to represent a Parquet map if present.\n\n@see <a\n    href=\"https://docs.cloud.google.com/bigquery/docs/reference/rest/v2/tables#maptargettype\">\n    MapTargetType</a>"}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.bigquery.ParquetOptions"
                          {:gcp.bigquery/ParquetOptions schema})