;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.iam-admin.v1.ServiceAccountName
  {:doc nil
   :file-git-sha "e3e9d0bc11bcd7cf8659c2da4051dada7606c2e8"
   :fqcn "com.google.iam.admin.v1.ServiceAccountName"
   :gcp.dev/certification
     {:base-seed 1798113655829
      :manifest "2a9bb576-5efb-5b55-adde-8f7adcc93a2f"
      :passed-stages
        {:smoke 1798113655829 :standard 1798113655830 :stress 1798113655831}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-24T12:00:56.674184697Z"}}
  (:require [gcp.global :as global])
  (:import [com.google.iam.admin.v1 ServiceAccountName
            ServiceAccountName$Builder]))

(declare from-edn to-edn)

(defn ^ServiceAccountName from-edn
  [arg]
  (global/strict! :gcp.iam-admin.v1/ServiceAccountName arg :from-edn)
  (let [builder (ServiceAccountName/newBuilder)]
    (when (some? (get arg :project)) (.setProject builder (get arg :project)))
    (when (some? (get arg :serviceAccount))
      (.setServiceAccount builder (get arg :serviceAccount)))
    (.build builder)))

(defn to-edn
  [^ServiceAccountName arg]
  {:post [(global/strict! :gcp.iam-admin.v1/ServiceAccountName % :to-edn)]}
  (when arg
    (cond-> {:project (.getProject arg),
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
    :gcp/key :gcp.iam-admin.v1/ServiceAccountName}
   [:fieldValuesMap {:optional true, :read-only? true}
    [:map-of [:or simple-keyword? [:string {:min 1}]]
     [:string {:min 1, :gen/max 1}]]]
   [:project {:getter-doc nil, :setter-doc nil} [:string {:min 1, :gen/max 1}]]
   [:serviceAccount {:getter-doc nil, :setter-doc nil}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.iam-admin.v1.ServiceAccountName"
                          {:gcp.iam-admin.v1/ServiceAccountName schema})