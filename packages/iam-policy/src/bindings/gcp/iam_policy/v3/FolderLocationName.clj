;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.iam-policy.v3.FolderLocationName
  {:file-git-sha "e3e9d0bc11bcd7cf8659c2da4051dada7606c2e8"
   :fqcn "com.google.iam.v3.FolderLocationName"
   :gcp.dev/certification
     {:base-seed 1798842875390
      :manifest "23744e6c-0ed2-592f-a9b5-253bcdf2896f"
      :passed-stages
        {:smoke 1798842875390 :standard 1798842875391 :stress 1798842875392}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:34:35.396609724Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let seq simple-keyword? some?
                   when])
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
  (when arg
    (let [res (cond-> {:folder (.getFolder arg), :location (.getLocation arg)}
                (seq (.getFieldValuesMap arg)) (assoc :fieldValuesMap
                                                 (global/keywordize-keys
                                                   (.getFieldValuesMap arg))))]
      (global/strict! :gcp.iam-policy.v3/FolderLocationName res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.iam-policy.v3/FolderLocationName}
   [:fieldValuesMap {:optional true, :read-only? true}
    [:map-of [:or simple-keyword? [:string {:min 1}]]
     [:string {:min 1, :gen/max 1}]]] [:folder [:string {:min 1, :gen/max 1}]]
   [:location [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.iam-policy.v3.FolderLocationName"
                          {:gcp.iam-policy.v3/FolderLocationName schema})