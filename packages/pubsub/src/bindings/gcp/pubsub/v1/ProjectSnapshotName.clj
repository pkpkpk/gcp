;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.pubsub.v1.ProjectSnapshotName
  {:doc "AUTO-GENERATED DOCUMENTATION AND CLASS"
   :file-git-sha "5f5f2e49fb01d916e8a9d45abfe67b4c9027d260"
   :fqcn "com.google.pubsub.v1.ProjectSnapshotName"
   :gcp.dev/certification
     {:base-seed 1798407583393
      :manifest "335c97eb-c593-5906-b928-c6d4add7b16d"
      :passed-stages
        {:smoke 1798407583393 :standard 1798407583394 :stress 1798407583395}
      :protocol-hash
        "d7f465afe14d283333d0b500bc76bec60270d776c51cc012968b75af9ed60136"
      :timestamp "2026-12-27T21:39:45.957981614Z"}}
  (:require [gcp.global :as global])
  (:import [com.google.pubsub.v1 ProjectSnapshotName
            ProjectSnapshotName$Builder]))

(declare from-edn to-edn)

(defn ^ProjectSnapshotName from-edn
  [arg]
  (global/strict! :gcp.pubsub.v1/ProjectSnapshotName arg :from-edn)
  (let [builder (ProjectSnapshotName/newBuilder)]
    (when (some? (get arg :project)) (.setProject builder (get arg :project)))
    (when (some? (get arg :snapshot))
      (.setSnapshot builder (get arg :snapshot)))
    (.build builder)))

(defn to-edn
  [^ProjectSnapshotName arg]
  {:post [(global/strict! :gcp.pubsub.v1/ProjectSnapshotName % :to-edn)]}
  (when arg
    (cond-> {:project (.getProject arg), :snapshot (.getSnapshot arg)}
      (seq (.getFieldValuesMap arg)) (assoc :fieldValuesMap
                                       (into {}
                                             (map (fn [[k v]] [(keyword k) v]))
                                             (.getFieldValuesMap arg))))))

(def schema
  [:map
   {:closed true,
    :doc "AUTO-GENERATED DOCUMENTATION AND CLASS",
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.pubsub.v1/ProjectSnapshotName}
   [:fieldValuesMap {:optional true, :read-only? true}
    [:map-of [:or simple-keyword? [:string {:min 1}]]
     [:string {:min 1, :gen/max 1}]]]
   [:project {:getter-doc nil, :setter-doc nil} [:string {:min 1, :gen/max 1}]]
   [:snapshot {:getter-doc nil, :setter-doc nil}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.pubsub.v1.ProjectSnapshotName"
                          {:gcp.pubsub.v1/ProjectSnapshotName schema})