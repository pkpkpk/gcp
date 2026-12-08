;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.bigquery.TableId
  {:doc "Google BigQuery Table identity."
   :file-git-sha "5410f6bbd78031621045db8ac9f56dc8ab6bb837"
   :fqcn "com.google.cloud.bigquery.TableId"
   :gcp.dev/certification
     {:base-seed 1796744960553
      :manifest "27bdcb22-0283-5b0c-8fb3-ca87c9caf408"
      :passed-stages
        {:smoke 1796744960553 :standard 1796744960554 :stress 1796744960555}
      :protocol-hash
        "5186199d8f30ae372fbee3872a8b87e4cea4e0bffe05c322afd7ce8927164b9d"
      :timestamp "2026-12-08T15:49:22.291178701Z"}}
  (:require [gcp.global :as global])
  (:import [com.google.cloud.bigquery TableId]))

(declare from-edn to-edn)

(defn ^TableId from-edn
  [arg]
  (global/strict! :gcp.bigquery/TableId arg :from-edn)
  (if (get arg :project)
    (TableId/of (get arg :project) (get arg :dataset) (get arg :table))
    (TableId/of (get arg :dataset) (get arg :table))))

(defn to-edn
  [^TableId arg]
  {:post [(global/strict! :gcp.bigquery/TableId % :to-edn)]}
  (when arg
    (cond-> {:dataset (.getDataset arg), :table (.getTable arg)}
      (.getIAMResourceName arg) (assoc :iAMResourceName
                                  (.getIAMResourceName arg))
      (.getProject arg) (assoc :project (.getProject arg)))))

(def schema
  [:map
   {:closed true,
    :doc "Google BigQuery Table identity.",
    :gcp/category :static-factory,
    :gcp/key :gcp.bigquery/TableId}
   [:dataset {:doc "Returns dataset's user-defined id."}
    [:string {:min 1, :gen/max 1}]]
   [:iAMResourceName
    {:doc "Returns the IAM resource name for the table. *", :optional true}
    [:string {:min 1, :gen/max 1}]]
   [:project {:doc "Returns project's user-defined id.", :optional true}
    [:string {:min 1, :gen/max 1}]]
   [:table {:doc "Returns table's user-defined id."}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.bigquery.TableId" {:gcp.bigquery/TableId schema})