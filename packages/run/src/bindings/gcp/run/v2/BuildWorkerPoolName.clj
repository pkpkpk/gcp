;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.run.v2.BuildWorkerPoolName
  {:file-git-sha "e3e9d0bc11bcd7cf8659c2da4051dada7606c2e8"
   :fqcn "com.google.cloud.run.v2.BuildWorkerPoolName"
   :gcp.dev/certification
     {:base-seed 1798842886451
      :manifest "2ad371e3-8fca-5274-85f8-56b6923093d1"
      :passed-stages
        {:smoke 1798842886451 :standard 1798842886452 :stress 1798842886453}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:34:46.458393140Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let seq simple-keyword? some?
                   when])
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
  (when arg
    (let [res (cond-> {:location (.getLocation arg),
                       :project (.getProject arg),
                       :workerPool (.getWorkerPool arg)}
                (seq (.getFieldValuesMap arg)) (assoc :fieldValuesMap
                                                 (global/keywordize-keys
                                                   (.getFieldValuesMap arg))))]
      (global/strict! :gcp.run.v2/BuildWorkerPoolName res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.run.v2/BuildWorkerPoolName}
   [:fieldValuesMap {:optional true, :read-only? true}
    [:map-of [:or simple-keyword? [:string {:min 1}]]
     [:string {:min 1, :gen/max 1}]]] [:location [:string {:min 1, :gen/max 1}]]
   [:project [:string {:min 1, :gen/max 1}]]
   [:workerPool [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.run.v2.BuildWorkerPoolName"
                          {:gcp.run.v2/BuildWorkerPoolName schema})