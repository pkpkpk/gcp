;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.bigquery.RoutineId
  {:doc "RoutineId represents the identifier for a given Routine."
   :file-git-sha "5410f6bbd78031621045db8ac9f56dc8ab6bb837"
   :fqcn "com.google.cloud.bigquery.RoutineId"
   :gcp.dev/certification
     {:base-seed 1798842810777
      :manifest "13344fb9-8863-5834-a083-7a946f1b21e0"
      :passed-stages
        {:smoke 1798842810777 :standard 1798842810778 :stress 1798842810779}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:33:30.780171104Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let when])
  (:require [gcp.global :as global])
  (:import [com.google.cloud.bigquery RoutineId]))

(declare from-edn to-edn)

(defn ^RoutineId from-edn
  [arg]
  (global/strict! :gcp.bigquery/RoutineId arg :from-edn)
  (if (get arg :project)
    (RoutineId/of (get arg :project) (get arg :dataset) (get arg :routine))
    (RoutineId/of (get arg :dataset) (get arg :routine))))

(defn to-edn
  [^RoutineId arg]
  (when arg
    (let [res (cond-> {:dataset (.getDataset arg), :routine (.getRoutine arg)}
                (.getProject arg) (assoc :project (.getProject arg)))]
      (global/strict! :gcp.bigquery/RoutineId res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc "RoutineId represents the identifier for a given Routine.",
    :gcp/category :static-factory,
    :gcp/key :gcp.bigquery/RoutineId}
   [:dataset {:doc "Return corresponding dataset ID for this routine. *"}
    [:string {:min 1, :gen/max 1}]]
   [:project
    {:doc "Return corresponding project ID for this routine. *", :optional true}
    [:string {:min 1, :gen/max 1}]]
   [:routine {:doc "Return corresponding routine ID for this routine. *"}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.bigquery.RoutineId"
                          {:gcp.bigquery/RoutineId schema})