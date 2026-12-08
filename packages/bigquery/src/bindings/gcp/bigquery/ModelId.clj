;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.bigquery.ModelId
  {:doc nil
   :file-git-sha "5410f6bbd78031621045db8ac9f56dc8ab6bb837"
   :fqcn "com.google.cloud.bigquery.ModelId"
   :gcp.dev/certification
     {:base-seed 1796746190023
      :manifest "27bdcb22-0283-5b0c-8fb3-ca87c9caf408"
      :passed-stages
        {:smoke 1796746190023 :standard 1796746190024 :stress 1796746190025}
      :protocol-hash
        "f6b3935defcad6843ad113c52a48e7354723da00c54c90203ad25226e2de3482"
      :timestamp "2026-12-08T16:09:51.561930748Z"}}
  (:require [gcp.global :as global])
  (:import [com.google.cloud.bigquery ModelId]))

(declare from-edn to-edn)

(defn ^ModelId from-edn
  [arg]
  (global/strict! :gcp.bigquery/ModelId arg :from-edn)
  (if (get arg :project)
    (ModelId/of (get arg :project) (get arg :dataset) (get arg :model))
    (ModelId/of (get arg :dataset) (get arg :model))))

(defn to-edn
  [^ModelId arg]
  {:post [(global/strict! :gcp.bigquery/ModelId % :to-edn)]}
  (when arg
    (cond-> {:dataset (.getDataset arg), :model (.getModel arg)}
      (.getProject arg) (assoc :project (.getProject arg)))))

(def schema
  [:map
   {:closed true,
    :doc nil,
    :gcp/category :static-factory,
    :gcp/key :gcp.bigquery/ModelId}
   [:dataset {:doc "Return corresponding dataset ID for this model. *"}
    [:string {:min 1, :gen/max 1}]]
   [:model {:doc "Return corresponding model ID for this model. *"}
    [:string {:min 1, :gen/max 1}]]
   [:project
    {:doc "Return corresponding project ID for this model. *", :optional true}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.bigquery.ModelId" {:gcp.bigquery/ModelId schema})