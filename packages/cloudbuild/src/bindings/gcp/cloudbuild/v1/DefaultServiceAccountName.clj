;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.cloudbuild.v1.DefaultServiceAccountName
  {:file-git-sha "e3e9d0bc11bcd7cf8659c2da4051dada7606c2e8"
   :fqcn "com.google.cloudbuild.v1.DefaultServiceAccountName"
   :gcp.dev/certification
     {:base-seed 1798854188885
      :manifest "1f0a8878-b554-5159-9a7a-dff860ef9274"
      :passed-stages
        {:smoke 1798854188885 :standard 1798854188886 :stress 1798854188887}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-02T01:43:08.891798462Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let seq simple-keyword? some?
                   when])
  (:require [gcp.global :as global])
  (:import [com.google.cloudbuild.v1 DefaultServiceAccountName
            DefaultServiceAccountName$Builder]))

(declare from-edn to-edn)

(defn ^DefaultServiceAccountName from-edn
  [arg]
  (global/strict! :gcp.cloudbuild.v1/DefaultServiceAccountName arg :from-edn)
  (let [builder (DefaultServiceAccountName/newBuilder)]
    (when (some? (get arg :location))
      (.setLocation builder (get arg :location)))
    (when (some? (get arg :project)) (.setProject builder (get arg :project)))
    (.build builder)))

(defn to-edn
  [^DefaultServiceAccountName arg]
  (when arg
    (let [res (cond-> {:location (.getLocation arg), :project (.getProject arg)}
                (seq (.getFieldValuesMap arg)) (assoc :fieldValuesMap
                                                 (global/keywordize-keys
                                                   (.getFieldValuesMap arg))))]
      (global/strict! :gcp.cloudbuild.v1/DefaultServiceAccountName res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.cloudbuild.v1/DefaultServiceAccountName}
   [:fieldValuesMap {:optional true, :read-only? true}
    [:map-of [:or simple-keyword? [:string {:min 1}]]
     [:string {:min 1, :gen/max 1}]]] [:location [:string {:min 1, :gen/max 1}]]
   [:project [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.cloudbuild.v1.DefaultServiceAccountName"
                          {:gcp.cloudbuild.v1/DefaultServiceAccountName schema})