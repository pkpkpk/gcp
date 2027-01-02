;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.scheduler.v1.JobName
  {:file-git-sha "e3e9d0bc11bcd7cf8659c2da4051dada7606c2e8"
   :fqcn "com.google.cloud.scheduler.v1.JobName"
   :gcp.dev/certification
     {:base-seed 1798842893986
      :manifest "1437b3c6-d027-566e-be0c-8d9f3459a3d0"
      :passed-stages
        {:smoke 1798842893986 :standard 1798842893987 :stress 1798842893988}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:34:53.992730146Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let seq simple-keyword? some?
                   when])
  (:require [gcp.global :as global])
  (:import [com.google.cloud.scheduler.v1 JobName JobName$Builder]))

(declare from-edn to-edn)

(defn ^JobName from-edn
  [arg]
  (global/strict! :gcp.scheduler.v1/JobName arg :from-edn)
  (let [builder (JobName/newBuilder)]
    (when (some? (get arg :job)) (.setJob builder (get arg :job)))
    (when (some? (get arg :location))
      (.setLocation builder (get arg :location)))
    (when (some? (get arg :project)) (.setProject builder (get arg :project)))
    (.build builder)))

(defn to-edn
  [^JobName arg]
  (when arg
    (let [res (cond-> {:job (.getJob arg),
                       :location (.getLocation arg),
                       :project (.getProject arg)}
                (seq (.getFieldValuesMap arg)) (assoc :fieldValuesMap
                                                 (global/keywordize-keys
                                                   (.getFieldValuesMap arg))))]
      (global/strict! :gcp.scheduler.v1/JobName res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.scheduler.v1/JobName}
   [:fieldValuesMap {:optional true, :read-only? true}
    [:map-of [:or simple-keyword? [:string {:min 1}]]
     [:string {:min 1, :gen/max 1}]]] [:job [:string {:min 1, :gen/max 1}]]
   [:location [:string {:min 1, :gen/max 1}]]
   [:project [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.scheduler.v1.JobName"
                          {:gcp.scheduler.v1/JobName schema})