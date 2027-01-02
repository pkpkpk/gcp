;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.iam-policy.v3.PrincipalAccessBoundaryPolicyName
  {:file-git-sha "e3e9d0bc11bcd7cf8659c2da4051dada7606c2e8"
   :fqcn "com.google.iam.v3.PrincipalAccessBoundaryPolicyName"
   :gcp.dev/certification
     {:base-seed 1798842875472
      :manifest "23744e6c-0ed2-592f-a9b5-253bcdf2896f"
      :passed-stages
        {:smoke 1798842875472 :standard 1798842875473 :stress 1798842875474}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:34:35.481092405Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let seq simple-keyword? some?
                   when])
  (:require [gcp.global :as global])
  (:import [com.google.iam.v3 PrincipalAccessBoundaryPolicyName
            PrincipalAccessBoundaryPolicyName$Builder]))

(declare from-edn to-edn)

(defn ^PrincipalAccessBoundaryPolicyName from-edn
  [arg]
  (global/strict! :gcp.iam-policy.v3/PrincipalAccessBoundaryPolicyName
                  arg
                  :from-edn)
  (let [builder (PrincipalAccessBoundaryPolicyName/newBuilder)]
    (when (some? (get arg :location))
      (.setLocation builder (get arg :location)))
    (when (some? (get arg :organization))
      (.setOrganization builder (get arg :organization)))
    (when (some? (get arg :principalAccessBoundaryPolicy))
      (.setPrincipalAccessBoundaryPolicy builder
                                         (get arg
                                              :principalAccessBoundaryPolicy)))
    (.build builder)))

(defn to-edn
  [^PrincipalAccessBoundaryPolicyName arg]
  (when arg
    (let [res (cond-> {:location (.getLocation arg),
                       :organization (.getOrganization arg),
                       :principalAccessBoundaryPolicy
                         (.getPrincipalAccessBoundaryPolicy arg)}
                (seq (.getFieldValuesMap arg)) (assoc :fieldValuesMap
                                                 (global/keywordize-keys
                                                   (.getFieldValuesMap arg))))]
      (global/strict! :gcp.iam-policy.v3/PrincipalAccessBoundaryPolicyName
                      res
                      :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.iam-policy.v3/PrincipalAccessBoundaryPolicyName}
   [:fieldValuesMap {:optional true, :read-only? true}
    [:map-of [:or simple-keyword? [:string {:min 1}]]
     [:string {:min 1, :gen/max 1}]]] [:location [:string {:min 1, :gen/max 1}]]
   [:organization [:string {:min 1, :gen/max 1}]]
   [:principalAccessBoundaryPolicy [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.iam-policy.v3.PrincipalAccessBoundaryPolicyName"
                          {:gcp.iam-policy.v3/PrincipalAccessBoundaryPolicyName
                             schema})