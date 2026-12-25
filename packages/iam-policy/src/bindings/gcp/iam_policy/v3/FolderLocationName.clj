;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.iam-policy.v3.FolderLocationName
  {:doc nil
   :file-git-sha "e3e9d0bc11bcd7cf8659c2da4051dada7606c2e8"
   :fqcn "com.google.iam.v3.FolderLocationName"
   :gcp.dev/certification
     {:base-seed 1798145951549
      :manifest "23744e6c-0ed2-592f-a9b5-253bcdf2896f"
      :passed-stages
        {:smoke 1798145951549 :standard 1798145951550 :stress 1798145951551}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-24T20:59:12.762561099Z"}}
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