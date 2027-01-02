;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.cloudbuild.v1.BitbucketServerConfigName
  {:file-git-sha "36e4b2f7581f4901b0838a6f5465bad49b202f44"
   :fqcn "com.google.cloudbuild.v1.BitbucketServerConfigName"
   :gcp.dev/certification
     {:base-seed 1798854192178
      :manifest "1f0a8878-b554-5159-9a7a-dff860ef9274"
      :passed-stages
        {:smoke 1798854192178 :standard 1798854192179 :stress 1798854192180}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-02T01:43:12.191220975Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let seq simple-keyword? some?
                   when])
  (:require [gcp.global :as global])
  (:import [com.google.cloudbuild.v1 BitbucketServerConfigName
            BitbucketServerConfigName$Builder]))

(declare from-edn to-edn)

(defn ^BitbucketServerConfigName from-edn
  [arg]
  (global/strict! :gcp.cloudbuild.v1/BitbucketServerConfigName arg :from-edn)
  (let [builder (BitbucketServerConfigName/newBuilder)]
    (when (some? (get arg :config)) (.setConfig builder (get arg :config)))
    (when (some? (get arg :location))
      (.setLocation builder (get arg :location)))
    (when (some? (get arg :project)) (.setProject builder (get arg :project)))
    (.build builder)))

(defn to-edn
  [^BitbucketServerConfigName arg]
  (when arg
    (let [res (cond-> {:config (.getConfig arg),
                       :location (.getLocation arg),
                       :project (.getProject arg)}
                (seq (.getFieldValuesMap arg)) (assoc :fieldValuesMap
                                                 (global/keywordize-keys
                                                   (.getFieldValuesMap arg))))]
      (global/strict! :gcp.cloudbuild.v1/BitbucketServerConfigName res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.cloudbuild.v1/BitbucketServerConfigName}
   [:config [:string {:min 1, :gen/max 1}]]
   [:fieldValuesMap {:optional true, :read-only? true}
    [:map-of [:or simple-keyword? [:string {:min 1}]]
     [:string {:min 1, :gen/max 1}]]] [:location [:string {:min 1, :gen/max 1}]]
   [:project [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.cloudbuild.v1.BitbucketServerConfigName"
                          {:gcp.cloudbuild.v1/BitbucketServerConfigName schema})