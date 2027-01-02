;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.tasks.v2.QueueName
  {:file-git-sha "e3e9d0bc11bcd7cf8659c2da4051dada7606c2e8"
   :fqcn "com.google.cloud.tasks.v2.QueueName"
   :gcp.dev/certification
     {:base-seed 1798842907555
      :manifest "245524ab-e3d3-55c1-aafe-0b9f4447f1c9"
      :passed-stages
        {:smoke 1798842907555 :standard 1798842907556 :stress 1798842907557}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:35:07.564048251Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let seq simple-keyword? some?
                   when])
  (:require [gcp.global :as global])
  (:import [com.google.cloud.tasks.v2 QueueName QueueName$Builder]))

(declare from-edn to-edn)

(defn ^QueueName from-edn
  [arg]
  (global/strict! :gcp.tasks.v2/QueueName arg :from-edn)
  (let [builder (QueueName/newBuilder)]
    (when (some? (get arg :location))
      (.setLocation builder (get arg :location)))
    (when (some? (get arg :project)) (.setProject builder (get arg :project)))
    (when (some? (get arg :queue)) (.setQueue builder (get arg :queue)))
    (.build builder)))

(defn to-edn
  [^QueueName arg]
  (when arg
    (let [res (cond-> {:location (.getLocation arg),
                       :project (.getProject arg),
                       :queue (.getQueue arg)}
                (seq (.getFieldValuesMap arg)) (assoc :fieldValuesMap
                                                 (global/keywordize-keys
                                                   (.getFieldValuesMap arg))))]
      (global/strict! :gcp.tasks.v2/QueueName res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.tasks.v2/QueueName}
   [:fieldValuesMap {:optional true, :read-only? true}
    [:map-of [:or simple-keyword? [:string {:min 1}]]
     [:string {:min 1, :gen/max 1}]]] [:location [:string {:min 1, :gen/max 1}]]
   [:project [:string {:min 1, :gen/max 1}]]
   [:queue [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.tasks.v2.QueueName"
                          {:gcp.tasks.v2/QueueName schema})