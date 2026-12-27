;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.run.v2.BuildWorkerPoolName
  {:doc nil
   :file-git-sha "e3e9d0bc11bcd7cf8659c2da4051dada7606c2e8"
   :fqcn "com.google.cloud.run.v2.BuildWorkerPoolName"
   :gcp.dev/certification
     {:base-seed 1798408447656
      :manifest "2ad371e3-8fca-5274-85f8-56b6923093d1"
      :passed-stages
        {:smoke 1798408447656 :standard 1798408447657 :stress 1798408447658}
      :protocol-hash
        "d7f465afe14d283333d0b500bc76bec60270d776c51cc012968b75af9ed60136"
      :timestamp "2026-12-27T21:54:10.434545816Z"}}
  (:require [gcp.global :as global])
  (:import [com.google.cloud.run.v2 BuildWorkerPoolName
            BuildWorkerPoolName$Builder]))

(declare from-edn to-edn)

(defn ^BuildWorkerPoolName from-edn
  [arg]
  (global/strict! :gcp.run.v2/BuildWorkerPoolName arg :from-edn)
  (let [builder (BuildWorkerPoolName/newBuilder)]
    (when (some? (get arg :location))
      (.setLocation builder (get arg :location)))
    (when (some? (get arg :project)) (.setProject builder (get arg :project)))
    (when (some? (get arg :workerPool))
      (.setWorkerPool builder (get arg :workerPool)))
    (.build builder)))

(defn to-edn
  [^BuildWorkerPoolName arg]
  {:post [(global/strict! :gcp.run.v2/BuildWorkerPoolName % :to-edn)]}
  (when arg
    (cond-> {:location (.getLocation arg),
             :project (.getProject arg),
             :workerPool (.getWorkerPool arg)}
      (seq (.getFieldValuesMap arg)) (assoc :fieldValuesMap
                                       (into {}
                                             (map (fn [[k v]] [(keyword k) v]))
                                             (.getFieldValuesMap arg))))))

(def schema
  [:map
   {:closed true,
    :doc nil,
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.run.v2/BuildWorkerPoolName}
   [:fieldValuesMap {:optional true, :read-only? true}
    [:map-of [:or simple-keyword? [:string {:min 1}]]
     [:string {:min 1, :gen/max 1}]]]
   [:location {:getter-doc nil, :setter-doc nil} [:string {:min 1, :gen/max 1}]]
   [:project {:getter-doc nil, :setter-doc nil} [:string {:min 1, :gen/max 1}]]
   [:workerPool {:getter-doc nil, :setter-doc nil}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.run.v2.BuildWorkerPoolName"
                          {:gcp.run.v2/BuildWorkerPoolName schema})