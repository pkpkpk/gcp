;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.bigquery.MetadataCacheStats
  {:doc
     "Represents statistics for metadata caching in BigLake tables.\n\n@see <a\n    href=\"https://docs.cloud.google.com/bigquery/docs/biglake-intro#metadata_caching_for_performance\">\n    BigLake Tables</a>"
   :file-git-sha "e62879504b96a68b77f3dbb0796001fe2a89d122"
   :fqcn "com.google.cloud.bigquery.MetadataCacheStats"
   :gcp.dev/certification
     {:base-seed 1798637191176
      :manifest "13344fb9-8863-5834-a083-7a946f1b21e0"
      :passed-stages
        {:smoke 1798637191176 :standard 1798637191177 :stress 1798637191178}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:26:31.181814225Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let mapv seq when])
  (:require [gcp.bigquery.TableMetadataCacheUsage :as TableMetadataCacheUsage]
            [gcp.global :as global])
  (:import [com.google.cloud.bigquery MetadataCacheStats
            MetadataCacheStats$Builder]))

(declare from-edn to-edn)

(defn ^MetadataCacheStats from-edn
  [arg]
  (global/strict! :gcp.bigquery/MetadataCacheStats arg :from-edn)
  (let [builder (MetadataCacheStats/newBuilder)]
    (when (seq (get arg :tableMetadataCacheUsage))
      (.setTableMetadataCacheUsage builder
                                   (mapv TableMetadataCacheUsage/from-edn
                                     (get arg :tableMetadataCacheUsage))))
    (.build builder)))

(defn to-edn
  [^MetadataCacheStats arg]
  (when arg
    (let [res (cond-> {}
                (seq (.getTableMetadataCacheUsage arg))
                  (assoc :tableMetadataCacheUsage
                    (mapv TableMetadataCacheUsage/to-edn
                      (.getTableMetadataCacheUsage arg))))]
      (global/strict! :gcp.bigquery/MetadataCacheStats res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Represents statistics for metadata caching in BigLake tables.\n\n@see <a\n    href=\"https://docs.cloud.google.com/bigquery/docs/biglake-intro#metadata_caching_for_performance\">\n    BigLake Tables</a>",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.bigquery/MetadataCacheStats}
   [:tableMetadataCacheUsage
    {:optional true,
     :setter-doc
       "Sets the free form human-readable reason metadata caching was unused for the job."}
    [:sequential {:min 1, :gen/max 2} :gcp.bigquery/TableMetadataCacheUsage]]])

(global/include-registry! "gcp.bigquery.MetadataCacheStats"
                          {:gcp.bigquery/MetadataCacheStats schema})