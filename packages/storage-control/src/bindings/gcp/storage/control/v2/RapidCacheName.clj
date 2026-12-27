;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.storage.control.v2.RapidCacheName
  {:doc nil
   :file-git-sha "014650847f855a6810a3432d7e149fab2b5e3794"
   :fqcn "com.google.storage.control.v2.RapidCacheName"
   :gcp.dev/certification
     {:base-seed 1798410864637
      :manifest "0ddc166a-fc33-5da3-a9b2-4ad0863e563a"
      :passed-stages
        {:smoke 1798410864637 :standard 1798410864638 :stress 1798410864639}
      :protocol-hash
        "d7f465afe14d283333d0b500bc76bec60270d776c51cc012968b75af9ed60136"
      :timestamp "2026-12-27T22:34:28.731463512Z"}}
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
  {:post [(global/strict! :gcp.storage.control.v2/RapidCacheName % :to-edn)]}
  (when arg
    (cond-> {:bucket (.getBucket arg),
             :project (.getProject arg),
             :rapidCache (.getRapidCache arg)}
      (seq (.getFieldValuesMap arg)) (assoc :fieldValuesMap
                                       (into {}
                                             (map (fn [[k v]] [(keyword k) v]))
                                             (.getFieldValuesMap arg))))))

(def schema
  [:map
   {:closed true,
    :doc nil,
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.storage.control.v2/RapidCacheName}
   [:bucket {:getter-doc nil, :setter-doc nil} [:string {:min 1, :gen/max 1}]]
   [:fieldValuesMap {:optional true, :read-only? true}
    [:map-of [:or simple-keyword? [:string {:min 1}]]
     [:string {:min 1, :gen/max 1}]]]
   [:project {:getter-doc nil, :setter-doc nil} [:string {:min 1, :gen/max 1}]]
   [:rapidCache {:getter-doc nil, :setter-doc nil}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.storage.control.v2.RapidCacheName"
                          {:gcp.storage.control.v2/RapidCacheName schema})