;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.iam-credentials.v1.ServiceAccountName
  {:doc nil
   :file-git-sha "e3e9d0bc11bcd7cf8659c2da4051dada7606c2e8"
   :fqcn "com.google.cloud.iam.credentials.v1.ServiceAccountName"
   :gcp.dev/certification
     {:base-seed 1798407262525
      :manifest "21899321-1b05-5410-81cc-6cf12d289606"
      :passed-stages
        {:smoke 1798407262525 :standard 1798407262526 :stress 1798407262527}
      :protocol-hash
        "d7f465afe14d283333d0b500bc76bec60270d776c51cc012968b75af9ed60136"
      :timestamp "2026-12-27T21:34:24.870037298Z"}}
  (:require [gcp.global :as global])
  (:import [com.google.cloud.iam.credentials.v1 ServiceAccountName
            ServiceAccountName$Builder]))

(declare from-edn to-edn)

(defn ^ServiceAccountName from-edn
  [arg]
  (global/strict! :gcp.iam-credentials.v1/ServiceAccountName arg :from-edn)
  (let [builder (ServiceAccountName/newBuilder)]
    (when (some? (get arg :project)) (.setProject builder (get arg :project)))
    (when (some? (get arg :serviceAccount))
      (.setServiceAccount builder (get arg :serviceAccount)))
    (.build builder)))

(defn to-edn
  [^ServiceAccountName arg]
  {:post
     [(global/strict! :gcp.iam-credentials.v1/ServiceAccountName % :to-edn)]}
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
    :gcp/key :gcp.iam-credentials.v1/ServiceAccountName}
   [:fieldValuesMap {:optional true, :read-only? true}
    [:map-of [:or simple-keyword? [:string {:min 1}]]
     [:string {:min 1, :gen/max 1}]]]
   [:project {:getter-doc nil, :setter-doc nil} [:string {:min 1, :gen/max 1}]]
   [:serviceAccount {:getter-doc nil, :setter-doc nil}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.iam-credentials.v1.ServiceAccountName"
                          {:gcp.iam-credentials.v1/ServiceAccountName schema})