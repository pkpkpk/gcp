;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.iam-policy.v3.FolderLocationName
  {:doc nil
   :file-git-sha "e3e9d0bc11bcd7cf8659c2da4051dada7606c2e8"
   :fqcn "com.google.iam.v3.FolderLocationName"
   :gcp.dev/certification
     {:base-seed 1798407396078
      :manifest "23744e6c-0ed2-592f-a9b5-253bcdf2896f"
      :passed-stages
        {:smoke 1798407396078 :standard 1798407396079 :stress 1798407396080}
      :protocol-hash
        "d7f465afe14d283333d0b500bc76bec60270d776c51cc012968b75af9ed60136"
      :timestamp "2026-12-27T21:36:38.621401584Z"}}
  (:require [gcp.global :as global])
  (:import [com.google.iam.v3 FolderLocationName FolderLocationName$Builder]))

(declare from-edn to-edn)

(defn ^FolderLocationName from-edn
  [arg]
  (global/strict! :gcp.iam-policy.v3/FolderLocationName arg :from-edn)
  (let [builder (FolderLocationName/newBuilder)]
    (when (some? (get arg :folder)) (.setFolder builder (get arg :folder)))
    (when (some? (get arg :location))
      (.setLocation builder (get arg :location)))
    (.build builder)))

(defn to-edn
  [^FolderLocationName arg]
  {:post [(global/strict! :gcp.iam-policy.v3/FolderLocationName % :to-edn)]}
  (when arg
    (cond-> {:folder (.getFolder arg), :location (.getLocation arg)}
      (seq (.getFieldValuesMap arg)) (assoc :fieldValuesMap
                                       (into {}
                                             (map (fn [[k v]] [(keyword k) v]))
                                             (.getFieldValuesMap arg))))))

(def schema
  [:map
   {:closed true,
    :doc nil,
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.iam-policy.v3/FolderLocationName}
   [:fieldValuesMap {:optional true, :read-only? true}
    [:map-of [:or simple-keyword? [:string {:min 1}]]
     [:string {:min 1, :gen/max 1}]]]
   [:folder {:getter-doc nil, :setter-doc nil} [:string {:min 1, :gen/max 1}]]
   [:location {:getter-doc nil, :setter-doc nil}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.iam-policy.v3.FolderLocationName"
                          {:gcp.iam-policy.v3/FolderLocationName schema})