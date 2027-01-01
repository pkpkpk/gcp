;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.iam-admin.v1.ProjectName
  {:doc nil
   :file-git-sha "e3e9d0bc11bcd7cf8659c2da4051dada7606c2e8"
   :fqcn "com.google.iam.admin.v1.ProjectName"
   :gcp.dev/certification
     {:base-seed 1798637257192
      :manifest "2a9bb576-5efb-5b55-adde-8f7adcc93a2f"
      :passed-stages
        {:smoke 1798637257192 :standard 1798637257193 :stress 1798637257194}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:37.198168172Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let seq simple-keyword? some?
                   when])
  (:require [gcp.global :as global])
  (:import [com.google.iam.admin.v1 ProjectName ProjectName$Builder]))

(declare from-edn to-edn)

(defn ^ProjectName from-edn
  [arg]
  (global/strict! :gcp.iam-admin.v1/ProjectName arg :from-edn)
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
      (global/strict! :gcp.iam-admin.v1/ProjectName res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc nil,
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.iam-admin.v1/ProjectName}
   [:fieldValuesMap {:optional true, :read-only? true}
    [:map-of [:or simple-keyword? [:string {:min 1}]]
     [:string {:min 1, :gen/max 1}]]]
   [:project {:getter-doc nil, :setter-doc nil}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.iam-admin.v1.ProjectName"
                          {:gcp.iam-admin.v1/ProjectName schema})