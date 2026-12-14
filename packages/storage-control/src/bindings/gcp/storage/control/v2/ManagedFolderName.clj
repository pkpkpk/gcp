;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.storage.control.v2.ManagedFolderName
  {:doc nil
   :file-git-sha "e3e9d0bc11bcd7cf8659c2da4051dada7606c2e8"
   :fqcn "com.google.storage.control.v2.ManagedFolderName"
   :gcp.dev/certification
     {:base-seed 1797179849367
      :manifest "00cccee5-3b72-52a6-904d-e2f81a27a6c8"
      :passed-stages
        {:smoke 1797179849367 :standard 1797179849368 :stress 1797179849369}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-13T16:37:30.558587879Z"}}
  (:require [gcp.global :as global])
  (:import [com.google.storage.control.v2 ManagedFolderName
            ManagedFolderName$Builder]))

(declare from-edn to-edn)

(defn ^ManagedFolderName from-edn
  [arg]
  (global/strict! :gcp.storage.control.v2/ManagedFolderName arg :from-edn)
  (let [builder (ManagedFolderName/newBuilder)]
    (when (some? (get arg :bucket)) (.setBucket builder (get arg :bucket)))
    (when (some? (get arg :managedFolder))
      (.setManagedFolder builder (get arg :managedFolder)))
    (when (some? (get arg :project)) (.setProject builder (get arg :project)))
    (.build builder)))

(defn to-edn
  [^ManagedFolderName arg]
  {:post [(global/strict! :gcp.storage.control.v2/ManagedFolderName % :to-edn)]}
  (when arg
    (cond-> {:bucket (.getBucket arg),
             :managedFolder (.getManagedFolder arg),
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
    :gcp/key :gcp.storage.control.v2/ManagedFolderName}
   [:bucket {:getter-doc nil, :setter-doc nil} [:string {:min 1, :gen/max 1}]]
   [:fieldValuesMap {:optional true, :read-only? true}
    [:map-of [:or simple-keyword? [:string {:min 1}]]
     [:string {:min 1, :gen/max 1}]]]
   [:managedFolder {:getter-doc nil, :setter-doc nil}
    [:string {:min 1, :gen/max 1}]]
   [:project {:getter-doc nil, :setter-doc nil}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.storage.control.v2.ManagedFolderName"
                          {:gcp.storage.control.v2/ManagedFolderName schema})