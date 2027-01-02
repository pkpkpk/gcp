;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.run.v2.ExecutionName
  {:file-git-sha "e3e9d0bc11bcd7cf8659c2da4051dada7606c2e8"
   :fqcn "com.google.cloud.run.v2.ExecutionName"
   :gcp.dev/certification
     {:base-seed 1798842887650
      :manifest "2ad371e3-8fca-5274-85f8-56b6923093d1"
      :passed-stages
        {:smoke 1798842887650 :standard 1798842887651 :stress 1798842887652}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:34:47.657939100Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let seq simple-keyword? some?
                   when])
  (:require [gcp.global :as global])
  (:import [com.google.cloud.run.v2 ExecutionName ExecutionName$Builder]))

(declare from-edn to-edn)

(defn ^ExecutionName from-edn
  [arg]
  (global/strict! :gcp.run.v2/ExecutionName arg :from-edn)
  (let [builder (ExecutionName/newBuilder)]
    (when (some? (get arg :execution))
      (.setExecution builder (get arg :execution)))
    (when (some? (get arg :job)) (.setJob builder (get arg :job)))
    (when (some? (get arg :location))
      (.setLocation builder (get arg :location)))
    (when (some? (get arg :project)) (.setProject builder (get arg :project)))
    (.build builder)))

(defn to-edn
  [^ExecutionName arg]
  (when arg
    (let [res (cond-> {:execution (.getExecution arg),
                       :job (.getJob arg),
                       :location (.getLocation arg),
                       :project (.getProject arg)}
                (seq (.getFieldValuesMap arg)) (assoc :fieldValuesMap
                                                 (global/keywordize-keys
                                                   (.getFieldValuesMap arg))))]
      (global/strict! :gcp.run.v2/ExecutionName res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.run.v2/ExecutionName}
   [:execution [:string {:min 1, :gen/max 1}]]
   [:fieldValuesMap {:optional true, :read-only? true}
    [:map-of [:or simple-keyword? [:string {:min 1}]]
     [:string {:min 1, :gen/max 1}]]] [:job [:string {:min 1, :gen/max 1}]]
   [:location [:string {:min 1, :gen/max 1}]]
   [:project [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.run.v2.ExecutionName"
                          {:gcp.run.v2/ExecutionName schema})