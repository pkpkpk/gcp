;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.bigquery.TableId
  {:doc "Google BigQuery Table identity."
   :file-git-sha "5410f6bbd78031621045db8ac9f56dc8ab6bb837"
   :fqcn "com.google.cloud.bigquery.TableId"
   :gcp.dev/certification
     {:base-seed 1798637182248
      :manifest "13344fb9-8863-5834-a083-7a946f1b21e0"
      :passed-stages
        {:smoke 1798637182248 :standard 1798637182249 :stress 1798637182250}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:26:22.252162466Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let when])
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
  (when arg
    (let [res (cond-> {:dataset (.getDataset arg), :table (.getTable arg)}
                (.getIAMResourceName arg) (assoc :iAMResourceName
                                            (.getIAMResourceName arg))
                (.getProject arg) (assoc :project (.getProject arg)))]
      (global/strict! :gcp.bigquery/TableId res :to-edn)
      res)))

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