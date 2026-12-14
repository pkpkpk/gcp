;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.storage.control.v2.RapidCacheName
  {:doc nil
   :file-git-sha "014650847f855a6810a3432d7e149fab2b5e3794"
   :fqcn "com.google.storage.control.v2.RapidCacheName"
   :gcp.dev/certification
     {:base-seed 1797180022236
      :manifest "00cccee5-3b72-52a6-904d-e2f81a27a6c8"
      :passed-stages
        {:smoke 1797180022236 :standard 1797180022237 :stress 1797180022238}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-13T16:40:23.463446378Z"}}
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