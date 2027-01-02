;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.bigquery.DatasetId
  {:doc "Google BigQuery Dataset identity."
   :file-git-sha "5410f6bbd78031621045db8ac9f56dc8ab6bb837"
   :fqcn "com.google.cloud.bigquery.DatasetId"
   :gcp.dev/certification
     {:base-seed 1798842803482
      :manifest "13344fb9-8863-5834-a083-7a946f1b21e0"
      :passed-stages
        {:smoke 1798842803482 :standard 1798842803483 :stress 1798842803484}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:33:23.485836372Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let string? when])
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
  (when arg
    (let [res (cond-> {:dataset (.getDataset arg)}
                (.getProject arg) (assoc :project (.getProject arg)))]
      (global/strict! :gcp.bigquery/DatasetId res :to-edn)
      res)))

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