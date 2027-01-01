;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.scheduler.v1.ProjectName
  {:doc nil
   :file-git-sha "c70c8739f2caffdc87535f2e729c1d967d550e8c"
   :fqcn "com.google.cloud.scheduler.v1.ProjectName"
   :gcp.dev/certification
     {:base-seed 1798637264506
      :manifest "1437b3c6-d027-566e-be0c-8d9f3459a3d0"
      :passed-stages
        {:smoke 1798637264506 :standard 1798637264507 :stress 1798637264508}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:44.512162518Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let seq simple-keyword? some?
                   when])
  (:require [gcp.global :as global])
  (:import [com.google.cloud.scheduler.v1 ProjectName ProjectName$Builder]))

(declare from-edn to-edn)

(defn ^ProjectName from-edn
  [arg]
  (global/strict! :gcp.scheduler.v1/ProjectName arg :from-edn)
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
      (global/strict! :gcp.scheduler.v1/ProjectName res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc nil,
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.scheduler.v1/ProjectName}
   [:fieldValuesMap {:optional true, :read-only? true}
    [:map-of [:or simple-keyword? [:string {:min 1}]]
     [:string {:min 1, :gen/max 1}]]]
   [:project {:getter-doc nil, :setter-doc nil}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.scheduler.v1.ProjectName"
                          {:gcp.scheduler.v1/ProjectName schema})