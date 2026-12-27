;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.secretmanager.v1.BackupName
  {:doc nil
   :file-git-sha "57129235c894855b12d94a2ea15539e924ce7ad5"
   :fqcn "com.google.cloud.secretmanager.v1.BackupName"
   :gcp.dev/certification
     {:base-seed 1798408897081
      :manifest "00d0783a-b182-587c-89df-22dc52210344"
      :passed-stages
        {:smoke 1798408897081 :standard 1798408897082 :stress 1798408897083}
      :protocol-hash
        "d7f465afe14d283333d0b500bc76bec60270d776c51cc012968b75af9ed60136"
      :timestamp "2026-12-27T22:01:39.984173073Z"}}
  (:require [gcp.global :as global])
  (:import [com.google.cloud.secretmanager.v1 BackupName BackupName$Builder]))

(declare from-edn to-edn)

(defn ^BackupName from-edn
  [arg]
  (global/strict! :gcp.secretmanager.v1/BackupName arg :from-edn)
  (let [builder (BackupName/newBuilder)]
    (when (some? (get arg :backup)) (.setBackup builder (get arg :backup)))
    (when (some? (get arg :location))
      (.setLocation builder (get arg :location)))
    (when (some? (get arg :project)) (.setProject builder (get arg :project)))
    (.build builder)))

(defn to-edn
  [^BackupName arg]
  {:post [(global/strict! :gcp.secretmanager.v1/BackupName % :to-edn)]}
  (when arg
    (cond-> {:backup (.getBackup arg),
             :location (.getLocation arg),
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
    :gcp/key :gcp.secretmanager.v1/BackupName}
   [:backup {:getter-doc nil, :setter-doc nil} [:string {:min 1, :gen/max 1}]]
   [:fieldValuesMap {:optional true, :read-only? true}
    [:map-of [:or simple-keyword? [:string {:min 1}]]
     [:string {:min 1, :gen/max 1}]]]
   [:location {:getter-doc nil, :setter-doc nil} [:string {:min 1, :gen/max 1}]]
   [:project {:getter-doc nil, :setter-doc nil}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.secretmanager.v1.BackupName"
                          {:gcp.secretmanager.v1/BackupName schema})