;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.iam-policy.v3.OrganizationLocationName
  {:file-git-sha "e3e9d0bc11bcd7cf8659c2da4051dada7606c2e8"
   :fqcn "com.google.iam.v3.OrganizationLocationName"
   :gcp.dev/certification
     {:base-seed 1798842874929
      :manifest "23744e6c-0ed2-592f-a9b5-253bcdf2896f"
      :passed-stages
        {:smoke 1798842874929 :standard 1798842874930 :stress 1798842874931}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:34:34.935283050Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let seq simple-keyword? some?
                   when])
  (:require [gcp.global :as global])
  (:import [com.google.iam.v3 OrganizationLocationName
            OrganizationLocationName$Builder]))

(declare from-edn to-edn)

(defn ^OrganizationLocationName from-edn
  [arg]
  (global/strict! :gcp.iam-policy.v3/OrganizationLocationName arg :from-edn)
  (let [builder (OrganizationLocationName/newBuilder)]
    (when (some? (get arg :location))
      (.setLocation builder (get arg :location)))
    (when (some? (get arg :organization))
      (.setOrganization builder (get arg :organization)))
    (.build builder)))

(defn to-edn
  [^OrganizationLocationName arg]
  (when arg
    (let [res (cond-> {:location (.getLocation arg),
                       :organization (.getOrganization arg)}
                (seq (.getFieldValuesMap arg)) (assoc :fieldValuesMap
                                                 (global/keywordize-keys
                                                   (.getFieldValuesMap arg))))]
      (global/strict! :gcp.iam-policy.v3/OrganizationLocationName res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.iam-policy.v3/OrganizationLocationName}
   [:fieldValuesMap {:optional true, :read-only? true}
    [:map-of [:or simple-keyword? [:string {:min 1}]]
     [:string {:min 1, :gen/max 1}]]] [:location [:string {:min 1, :gen/max 1}]]
   [:organization [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.iam-policy.v3.OrganizationLocationName"
                          {:gcp.iam-policy.v3/OrganizationLocationName schema})