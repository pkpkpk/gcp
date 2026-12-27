;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.scheduler.v1.ProjectName
  {:doc nil
   :file-git-sha "c70c8739f2caffdc87535f2e729c1d967d550e8c"
   :fqcn "com.google.cloud.scheduler.v1.ProjectName"
   :gcp.dev/certification
     {:base-seed 1798408834431
      :manifest "1437b3c6-d027-566e-be0c-8d9f3459a3d0"
      :passed-stages
        {:smoke 1798408834431 :standard 1798408834432 :stress 1798408834433}
      :protocol-hash
        "d7f465afe14d283333d0b500bc76bec60270d776c51cc012968b75af9ed60136"
      :timestamp "2026-12-27T22:00:37.126969073Z"}}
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
  {:post [(global/strict! :gcp.scheduler.v1/ProjectName % :to-edn)]}
  (when arg
    (cond-> {:project (.getProject arg)}
      (seq (.getFieldValuesMap arg)) (assoc :fieldValuesMap
                                       (into {}
                                             (map (fn [[k v]] [(keyword k) v]))
                                             (.getFieldValuesMap arg))))))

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