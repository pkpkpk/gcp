;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.bigquery.TableMetadataCacheUsage
  {:doc "Represents Table level detail on the usage of metadata caching."
   :file-git-sha "cddead933ec9e24f8173156d6bdc3b0c4cb4cf8d"
   :fqcn "com.google.cloud.bigquery.TableMetadataCacheUsage"
   :gcp.dev/certification
     {:base-seed 1796746126648
      :manifest "27bdcb22-0283-5b0c-8fb3-ca87c9caf408"
      :passed-stages
        {:smoke 1796746126648 :standard 1796746126649 :stress 1796746126650}
      :protocol-hash
        "f6b3935defcad6843ad113c52a48e7354723da00c54c90203ad25226e2de3482"
      :timestamp "2026-12-08T16:08:48.212166153Z"}}
  (:require [gcp.bigquery.TableId :as TableId]
            [gcp.global :as global])
  (:import [com.google.cloud.bigquery TableMetadataCacheUsage
            TableMetadataCacheUsage$Builder
            TableMetadataCacheUsage$UnusedReason]))

(declare from-edn to-edn UnusedReason-from-edn UnusedReason-to-edn)

(def UnusedReason-schema
  [:enum
   {:closed true,
    :doc "Reason for not using metadata caching for the table.",
    :gcp/category :nested/enum,
    :gcp/key :gcp.bigquery/TableMetadataCacheUsage.UnusedReason}
   "UNUSED_REASON_UNSPECIFIED" "EXCEEDED_MAX_STALENESS"
   "METADATA_CACHING_NOT_ENABLED" "OTHER_REASON"])

(defn ^TableMetadataCacheUsage from-edn
  [arg]
  (global/strict! :gcp.bigquery/TableMetadataCacheUsage arg :from-edn)
  (let [builder (TableMetadataCacheUsage/newBuilder)]
    (when (some? (get arg :explanation))
      (.setExplanation builder (get arg :explanation)))
    (when (some? (get arg :tableReference))
      (.setTableReference builder (TableId/from-edn (get arg :tableReference))))
    (when (some? (get arg :tableType))
      (.setTableType builder (get arg :tableType)))
    (when (some? (get arg :unusedReason))
      (.setUnusedReason builder
                        (TableMetadataCacheUsage$UnusedReason/valueOf
                          (get arg :unusedReason))))
    (.build builder)))

(defn to-edn
  [^TableMetadataCacheUsage arg]
  {:post [(global/strict! :gcp.bigquery/TableMetadataCacheUsage % :to-edn)]}
  (when arg
    (cond-> {}
      (some->> (.getExplanation arg)
               (not= ""))
        (assoc :explanation (.getExplanation arg))
      (.getTableReference arg) (assoc :tableReference
                                 (TableId/to-edn (.getTableReference arg)))
      (some->> (.getTableType arg)
               (not= ""))
        (assoc :tableType (.getTableType arg))
      (.getUnusedReason arg) (assoc :unusedReason
                               (.name (.getUnusedReason arg))))))

(def schema
  [:map
   {:closed true,
    :doc "Represents Table level detail on the usage of metadata caching.",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.bigquery/TableMetadataCacheUsage}
   [:explanation
    {:optional true,
     :setter-doc
       "Sets the free form human-readable reason metadata caching was unused for the job."}
    [:string {:min 1, :gen/max 1}]]
   [:tableReference
    {:optional true,
     :setter-doc
       "Sets the metadata caching eligible table referenced in the query."}
    :gcp.bigquery/TableId]
   [:tableType {:optional true, :setter-doc "Sets the table type."}
    [:string {:min 1, :gen/max 1}]]
   [:unusedReason
    {:optional true,
     :setter-doc "Sets reason for not using metadata caching for the table."}
    [:enum {:closed true} "UNUSED_REASON_UNSPECIFIED" "EXCEEDED_MAX_STALENESS"
     "METADATA_CACHING_NOT_ENABLED" "OTHER_REASON"]]])

(global/include-registry! "gcp.bigquery.TableMetadataCacheUsage"
                          {:gcp.bigquery/TableMetadataCacheUsage schema,
                           :gcp.bigquery/TableMetadataCacheUsage.UnusedReason
                             UnusedReason-schema})