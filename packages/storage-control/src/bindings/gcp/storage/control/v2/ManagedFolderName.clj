;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.storage.control.v2.ManagedFolderName
  {:doc nil
   :file-git-sha "e3e9d0bc11bcd7cf8659c2da4051dada7606c2e8"
   :fqcn "com.google.storage.control.v2.ManagedFolderName"
   :gcp.dev/certification
     {:base-seed 1798637268898
      :manifest "0ddc166a-fc33-5da3-a9b2-4ad0863e563a"
      :passed-stages
        {:smoke 1798637268898 :standard 1798637268899 :stress 1798637268900}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:48.904999084Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let seq simple-keyword? some?
                   when])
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
  (when arg
    (let [res (cond-> {:bucket (.getBucket arg),
                       :managedFolder (.getManagedFolder arg),
                       :project (.getProject arg)}
                (seq (.getFieldValuesMap arg)) (assoc :fieldValuesMap
                                                 (global/keywordize-keys
                                                   (.getFieldValuesMap arg))))]
      (global/strict! :gcp.storage.control.v2/ManagedFolderName res :to-edn)
      res)))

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