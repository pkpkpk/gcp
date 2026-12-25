;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.iam-admin.v1.KeyName
  {:doc nil
   :file-git-sha "e3e9d0bc11bcd7cf8659c2da4051dada7606c2e8"
   :fqcn "com.google.iam.admin.v1.KeyName"
   :gcp.dev/certification
     {:base-seed 1798145847328
      :manifest "2a9bb576-5efb-5b55-adde-8f7adcc93a2f"
      :passed-stages
        {:smoke 1798145847328 :standard 1798145847329 :stress 1798145847330}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-24T20:57:28.574649462Z"}}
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
  {:post [(global/strict! :gcp.iam-admin.v1/KeyName % :to-edn)]}
  (when arg
    (cond-> {:key (.getKey arg),
             :project (.getProject arg),
             :serviceAccount (.getServiceAccount arg)}
      (seq (.getFieldValuesMap arg)) (assoc :fieldValuesMap
                                       (into {}
                                             (map (fn [[k v]] [(keyword k) v]))
                                             (.getFieldValuesMap arg))))))

(def schema
  [:map
   {:closed true,
    :doc nil,
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.iam-admin.v1/KeyName}
   [:fieldValuesMap {:optional true, :read-only? true}
    [:map-of [:or simple-keyword? [:string {:min 1}]]
     [:string {:min 1, :gen/max 1}]]]
   [:key {:getter-doc nil, :setter-doc nil} [:string {:min 1, :gen/max 1}]]
   [:project {:getter-doc nil, :setter-doc nil} [:string {:min 1, :gen/max 1}]]
   [:serviceAccount {:getter-doc nil, :setter-doc nil}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.iam-admin.v1.KeyName"
                          {:gcp.iam-admin.v1/KeyName schema})