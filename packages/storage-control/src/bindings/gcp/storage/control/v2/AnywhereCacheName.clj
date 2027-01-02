;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.storage.control.v2.AnywhereCacheName
  {:file-git-sha "e3e9d0bc11bcd7cf8659c2da4051dada7606c2e8"
   :fqcn "com.google.storage.control.v2.AnywhereCacheName"
   :gcp.dev/certification
     {:base-seed 1798842900884
      :manifest "0ddc166a-fc33-5da3-a9b2-4ad0863e563a"
      :passed-stages
        {:smoke 1798842900884 :standard 1798842900885 :stress 1798842900886}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:35:00.891252408Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let seq simple-keyword? some?
                   when])
  (:require [gcp.global :as global])
  (:import [com.google.storage.control.v2 AnywhereCacheName
            AnywhereCacheName$Builder]))

(declare from-edn to-edn)

(defn ^AnywhereCacheName from-edn
  [arg]
  (global/strict! :gcp.storage.control.v2/AnywhereCacheName arg :from-edn)
  (let [builder (AnywhereCacheName/newBuilder)]
    (when (some? (get arg :anywhereCache))
      (.setAnywhereCache builder (get arg :anywhereCache)))
    (when (some? (get arg :bucket)) (.setBucket builder (get arg :bucket)))
    (when (some? (get arg :project)) (.setProject builder (get arg :project)))
    (.build builder)))

(defn to-edn
  [^AnywhereCacheName arg]
  (when arg
    (let [res (cond-> {:anywhereCache (.getAnywhereCache arg),
                       :bucket (.getBucket arg),
                       :project (.getProject arg)}
                (seq (.getFieldValuesMap arg)) (assoc :fieldValuesMap
                                                 (global/keywordize-keys
                                                   (.getFieldValuesMap arg))))]
      (global/strict! :gcp.storage.control.v2/AnywhereCacheName res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.storage.control.v2/AnywhereCacheName}
   [:anywhereCache [:string {:min 1, :gen/max 1}]]
   [:bucket [:string {:min 1, :gen/max 1}]]
   [:fieldValuesMap {:optional true, :read-only? true}
    [:map-of [:or simple-keyword? [:string {:min 1}]]
     [:string {:min 1, :gen/max 1}]]]
   [:project [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.storage.control.v2.AnywhereCacheName"
                          {:gcp.storage.control.v2/AnywhereCacheName schema})