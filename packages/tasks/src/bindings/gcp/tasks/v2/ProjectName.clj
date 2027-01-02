;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.tasks.v2.ProjectName
  {:file-git-sha "c70c8739f2caffdc87535f2e729c1d967d550e8c"
   :fqcn "com.google.cloud.tasks.v2.ProjectName"
   :gcp.dev/certification
     {:base-seed 1798842905153
      :manifest "245524ab-e3d3-55c1-aafe-0b9f4447f1c9"
      :passed-stages
        {:smoke 1798842905153 :standard 1798842905154 :stress 1798842905155}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:35:05.160512661Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let seq simple-keyword? some?
                   when])
  (:require [gcp.global :as global])
  (:import [com.google.cloud.tasks.v2 ProjectName ProjectName$Builder]))

(declare from-edn to-edn)

(defn ^ProjectName from-edn
  [arg]
  (global/strict! :gcp.tasks.v2/ProjectName arg :from-edn)
  (let [builder (ProjectName/newBuilder)]
    (when (some? (get arg :project)) (.setProject builder (get arg :project)))
    (.build builder)))

(defn to-edn
  [^ProjectName arg]
  (when arg
    (let [res (cond-> {:project (.getProject arg)}
                (seq (.getFieldValuesMap arg)) (assoc :fieldValuesMap
                                                 (global/keywordize-keys
                                                   (.getFieldValuesMap arg))))]
      (global/strict! :gcp.tasks.v2/ProjectName res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.tasks.v2/ProjectName}
   [:fieldValuesMap {:optional true, :read-only? true}
    [:map-of [:or simple-keyword? [:string {:min 1}]]
     [:string {:min 1, :gen/max 1}]]]
   [:project [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.tasks.v2.ProjectName"
                          {:gcp.tasks.v2/ProjectName schema})