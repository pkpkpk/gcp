;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.iam-policy.v3.OrganizationLocationName
  {:doc nil
   :file-git-sha "e3e9d0bc11bcd7cf8659c2da4051dada7606c2e8"
   :fqcn "com.google.iam.v3.OrganizationLocationName"
   :gcp.dev/certification
     {:base-seed 1798113797258
      :manifest "23744e6c-0ed2-592f-a9b5-253bcdf2896f"
      :passed-stages
        {:smoke 1798113797258 :standard 1798113797259 :stress 1798113797260}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-24T12:03:18.134071179Z"}}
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
  {:post
     [(global/strict! :gcp.iam-policy.v3/OrganizationLocationName % :to-edn)]}
  (when arg
    (cond-> {:location (.getLocation arg), :organization (.getOrganization arg)}
      (seq (.getFieldValuesMap arg)) (assoc :fieldValuesMap
                                       (into {}
                                             (map (fn [[k v]] [(keyword k) v]))
                                             (.getFieldValuesMap arg))))))

(def schema
  [:map
   {:closed true,
    :doc nil,
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.iam-policy.v3/OrganizationLocationName}
   [:fieldValuesMap {:optional true, :read-only? true}
    [:map-of [:or simple-keyword? [:string {:min 1}]]
     [:string {:min 1, :gen/max 1}]]]
   [:location {:getter-doc nil, :setter-doc nil} [:string {:min 1, :gen/max 1}]]
   [:organization {:getter-doc nil, :setter-doc nil}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.iam-policy.v3.OrganizationLocationName"
                          {:gcp.iam-policy.v3/OrganizationLocationName schema})