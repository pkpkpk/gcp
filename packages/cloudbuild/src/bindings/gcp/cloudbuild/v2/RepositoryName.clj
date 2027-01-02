;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.cloudbuild.v2.RepositoryName
  {:file-git-sha "e3e9d0bc11bcd7cf8659c2da4051dada7606c2e8"
   :fqcn "com.google.cloudbuild.v2.RepositoryName"
   :gcp.dev/certification
     {:base-seed 1798854189029
      :manifest "1f0a8878-b554-5159-9a7a-dff860ef9274"
      :passed-stages
        {:smoke 1798854189029 :standard 1798854189030 :stress 1798854189031}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-02T01:43:09.035932568Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let seq simple-keyword? some?
                   when])
  (:require [gcp.global :as global])
  (:import [com.google.cloudbuild.v2 RepositoryName RepositoryName$Builder]))

(declare from-edn to-edn)

(defn ^RepositoryName from-edn
  [arg]
  (global/strict! :gcp.cloudbuild.v2/RepositoryName arg :from-edn)
  (let [builder (RepositoryName/newBuilder)]
    (when (some? (get arg :connection))
      (.setConnection builder (get arg :connection)))
    (when (some? (get arg :location))
      (.setLocation builder (get arg :location)))
    (when (some? (get arg :project)) (.setProject builder (get arg :project)))
    (when (some? (get arg :repository))
      (.setRepository builder (get arg :repository)))
    (.build builder)))

(defn to-edn
  [^RepositoryName arg]
  (when arg
    (let [res (cond-> {:connection (.getConnection arg),
                       :location (.getLocation arg),
                       :project (.getProject arg),
                       :repository (.getRepository arg)}
                (seq (.getFieldValuesMap arg)) (assoc :fieldValuesMap
                                                 (global/keywordize-keys
                                                   (.getFieldValuesMap arg))))]
      (global/strict! :gcp.cloudbuild.v2/RepositoryName res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.cloudbuild.v2/RepositoryName}
   [:connection [:string {:min 1, :gen/max 1}]]
   [:fieldValuesMap {:optional true, :read-only? true}
    [:map-of [:or simple-keyword? [:string {:min 1}]]
     [:string {:min 1, :gen/max 1}]]] [:location [:string {:min 1, :gen/max 1}]]
   [:project [:string {:min 1, :gen/max 1}]]
   [:repository [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.cloudbuild.v2.RepositoryName"
                          {:gcp.cloudbuild.v2/RepositoryName schema})