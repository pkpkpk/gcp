;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.storage.control.v2.RapidCacheName
  {:file-git-sha "014650847f855a6810a3432d7e149fab2b5e3794"
   :fqcn "com.google.storage.control.v2.RapidCacheName"
   :gcp.dev/certification
     {:base-seed 1798842902553
      :manifest "0ddc166a-fc33-5da3-a9b2-4ad0863e563a"
      :passed-stages
        {:smoke 1798842902553 :standard 1798842902554 :stress 1798842902555}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:35:02.560846894Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let seq simple-keyword? some?
                   when])
  (:require [gcp.global :as global])
  (:import [com.google.storage.control.v2 RapidCacheName
            RapidCacheName$Builder]))

(declare from-edn to-edn)

(defn ^RapidCacheName from-edn
  [arg]
  (global/strict! :gcp.storage.control.v2/RapidCacheName arg :from-edn)
  (let [builder (RapidCacheName/newBuilder)]
    (when (some? (get arg :bucket)) (.setBucket builder (get arg :bucket)))
    (when (some? (get arg :project)) (.setProject builder (get arg :project)))
    (when (some? (get arg :rapidCache))
      (.setRapidCache builder (get arg :rapidCache)))
    (.build builder)))

(defn to-edn
  [^RapidCacheName arg]
  (when arg
    (let [res (cond-> {:bucket (.getBucket arg),
                       :project (.getProject arg),
                       :rapidCache (.getRapidCache arg)}
                (seq (.getFieldValuesMap arg)) (assoc :fieldValuesMap
                                                 (global/keywordize-keys
                                                   (.getFieldValuesMap arg))))]
      (global/strict! :gcp.storage.control.v2/RapidCacheName res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.storage.control.v2/RapidCacheName}
   [:bucket [:string {:min 1, :gen/max 1}]]
   [:fieldValuesMap {:optional true, :read-only? true}
    [:map-of [:or simple-keyword? [:string {:min 1}]]
     [:string {:min 1, :gen/max 1}]]] [:project [:string {:min 1, :gen/max 1}]]
   [:rapidCache [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.storage.control.v2.RapidCacheName"
                          {:gcp.storage.control.v2/RapidCacheName schema})