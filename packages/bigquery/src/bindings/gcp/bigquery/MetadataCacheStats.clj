;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.bigquery.MetadataCacheStats
  {:doc
     "Represents statistics for metadata caching in BigLake tables.\n\n@see <a\n    href=\"https://docs.cloud.google.com/bigquery/docs/biglake-intro#metadata_caching_for_performance\">\n    BigLake Tables</a>"
   :file-git-sha "e62879504b96a68b77f3dbb0796001fe2a89d122"
   :fqcn "com.google.cloud.bigquery.MetadataCacheStats"
   :gcp.dev/certification
     {:base-seed 1798404871071
      :manifest "13344fb9-8863-5834-a083-7a946f1b21e0"
      :passed-stages
        {:smoke 1798404871071 :standard 1798404871072 :stress 1798404871073}
      :protocol-hash
        "d7f465afe14d283333d0b500bc76bec60270d776c51cc012968b75af9ed60136"
      :timestamp "2026-12-27T20:54:32.615023208Z"}}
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
  {:post [(global/strict! :gcp.bigquery/MetadataCacheStats % :to-edn)]}
  (when arg
    (cond-> {}
      (seq (.getTableMetadataCacheUsage arg))
        (assoc :tableMetadataCacheUsage
          (mapv TableMetadataCacheUsage/to-edn
            (.getTableMetadataCacheUsage arg))))))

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