;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.storage.control.v2.AnywhereCacheName
  {:doc nil
   :file-git-sha "e3e9d0bc11bcd7cf8659c2da4051dada7606c2e8"
   :fqcn "com.google.storage.control.v2.AnywhereCacheName"
   :gcp.dev/certification
     {:base-seed 1797179870902
      :manifest "00cccee5-3b72-52a6-904d-e2f81a27a6c8"
      :passed-stages
        {:smoke 1797179870902 :standard 1797179870903 :stress 1797179870904}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-13T16:37:52.117749028Z"}}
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
  {:post [(global/strict! :gcp.storage.control.v2/AnywhereCacheName % :to-edn)]}
  (when arg
    (cond-> {:anywhereCache (.getAnywhereCache arg),
             :bucket (.getBucket arg),
             :project (.getProject arg)}
      (seq (.getFieldValuesMap arg)) (assoc :fieldValuesMap
                                       (into {}
                                             (map (fn [[k v]] [(keyword k) v]))
                                             (.getFieldValuesMap arg))))))

(def schema
  [:map
   {:closed true,
    :doc nil,
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.storage.control.v2/AnywhereCacheName}
   [:anywhereCache {:getter-doc nil, :setter-doc nil}
    [:string {:min 1, :gen/max 1}]]
   [:bucket {:getter-doc nil, :setter-doc nil} [:string {:min 1, :gen/max 1}]]
   [:fieldValuesMap {:optional true, :read-only? true}
    [:map-of [:or simple-keyword? [:string {:min 1}]]
     [:string {:min 1, :gen/max 1}]]]
   [:project {:getter-doc nil, :setter-doc nil}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.storage.control.v2.AnywhereCacheName"
                          {:gcp.storage.control.v2/AnywhereCacheName schema})