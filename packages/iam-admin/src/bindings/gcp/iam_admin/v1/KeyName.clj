;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.iam-admin.v1.KeyName
  {:file-git-sha "e3e9d0bc11bcd7cf8659c2da4051dada7606c2e8"
   :fqcn "com.google.iam.admin.v1.KeyName"
   :gcp.dev/certification
     {:base-seed 1798842871450
      :manifest "2a9bb576-5efb-5b55-adde-8f7adcc93a2f"
      :passed-stages
        {:smoke 1798842871450 :standard 1798842871451 :stress 1798842871452}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:34:31.456916051Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let seq simple-keyword? some?
                   when])
  (:require [gcp.global :as global])
  (:import [com.google.iam.admin.v1 KeyName KeyName$Builder]))

(declare from-edn to-edn)

(defn ^KeyName from-edn
  [arg]
  (global/strict! :gcp.iam-admin.v1/KeyName arg :from-edn)
  (let [builder (KeyName/newBuilder)]
    (when (some? (get arg :key)) (.setKey builder (get arg :key)))
    (when (some? (get arg :project)) (.setProject builder (get arg :project)))
    (when (some? (get arg :serviceAccount))
      (.setServiceAccount builder (get arg :serviceAccount)))
    (.build builder)))

(defn to-edn
  [^KeyName arg]
  (when arg
    (let [res (cond-> {:key (.getKey arg),
                       :project (.getProject arg),
                       :serviceAccount (.getServiceAccount arg)}
                (seq (.getFieldValuesMap arg)) (assoc :fieldValuesMap
                                                 (global/keywordize-keys
                                                   (.getFieldValuesMap arg))))]
      (global/strict! :gcp.iam-admin.v1/KeyName res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.iam-admin.v1/KeyName}
   [:fieldValuesMap {:optional true, :read-only? true}
    [:map-of [:or simple-keyword? [:string {:min 1}]]
     [:string {:min 1, :gen/max 1}]]] [:key [:string {:min 1, :gen/max 1}]]
   [:project [:string {:min 1, :gen/max 1}]]
   [:serviceAccount [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.iam-admin.v1.KeyName"
                          {:gcp.iam-admin.v1/KeyName schema})