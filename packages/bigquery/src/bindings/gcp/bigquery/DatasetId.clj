;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.bigquery.DatasetId
  {:doc "Google BigQuery Dataset identity."
   :file-git-sha "5410f6bbd78031621045db8ac9f56dc8ab6bb837"
   :fqcn "com.google.cloud.bigquery.DatasetId"
   :gcp.dev/certification
     {:base-seed 1798404759582
      :manifest "13344fb9-8863-5834-a083-7a946f1b21e0"
      :passed-stages
        {:smoke 1798404759582 :standard 1798404759583 :stress 1798404759584}
      :protocol-hash
        "d7f465afe14d283333d0b500bc76bec60270d776c51cc012968b75af9ed60136"
      :timestamp "2026-12-27T20:52:40.866272395Z"}}
  (:require [gcp.global :as global])
  (:import [com.google.cloud.bigquery DatasetId]))

(declare from-edn to-edn)

(defn ^DatasetId from-edn
  [arg]
  (global/strict! :gcp.bigquery/DatasetId arg :from-edn)
  (if (string? arg)
    (DatasetId/of arg)
    (if (get arg :project)
      (DatasetId/of (get arg :project) (get arg :dataset))
      (DatasetId/of (get arg :dataset)))))

(defn to-edn
  [^DatasetId arg]
  {:post [(global/strict! :gcp.bigquery/DatasetId % :to-edn)]}
  (when arg
    (cond-> {:dataset (.getDataset arg)}
      (.getProject arg) (assoc :project (.getProject arg)))))

(def schema
  [:or
   {:closed true,
    :doc "Google BigQuery Dataset identity.",
    :gcp/category :static-factory,
    :gcp/key :gcp.bigquery/DatasetId} [:string {:min 1, :gen/max 1}]
   [:map {:closed true}
    [:dataset {:doc "Returns dataset's user-defined id."}
     [:string {:min 1, :gen/max 1}]]
    [:project {:doc "Returns project's user-defined id.", :optional true}
     [:string {:min 1, :gen/max 1}]]]])

(global/include-registry! "gcp.bigquery.DatasetId"
                          {:gcp.bigquery/DatasetId schema})