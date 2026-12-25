;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.iam-policy.v3.PrincipalAccessBoundaryPolicyName
  {:doc nil
   :file-git-sha "e3e9d0bc11bcd7cf8659c2da4051dada7606c2e8"
   :fqcn "com.google.iam.v3.PrincipalAccessBoundaryPolicyName"
   :gcp.dev/certification
     {:base-seed 1798145954264
      :manifest "23744e6c-0ed2-592f-a9b5-253bcdf2896f"
      :passed-stages
        {:smoke 1798145954264 :standard 1798145954265 :stress 1798145954266}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-24T20:59:15.360744653Z"}}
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
  {:post [(global/strict! :gcp.iam-policy.v3/PrincipalAccessBoundaryPolicyName
                          %
                          :to-edn)]}
  (when arg
    (cond-> {:location (.getLocation arg),
             :organization (.getOrganization arg),
             :principalAccessBoundaryPolicy (.getPrincipalAccessBoundaryPolicy
                                              arg)}
      (seq (.getFieldValuesMap arg)) (assoc :fieldValuesMap
                                       (into {}
                                             (map (fn [[k v]] [(keyword k) v]))
                                             (.getFieldValuesMap arg))))))

(def schema
  [:map
   {:closed true,
    :doc nil,
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.iam-policy.v3/PrincipalAccessBoundaryPolicyName}
   [:fieldValuesMap {:optional true, :read-only? true}
    [:map-of [:or simple-keyword? [:string {:min 1}]]
     [:string {:min 1, :gen/max 1}]]]
   [:location {:getter-doc nil, :setter-doc nil} [:string {:min 1, :gen/max 1}]]
   [:organization {:getter-doc nil, :setter-doc nil}
    [:string {:min 1, :gen/max 1}]]
   [:principalAccessBoundaryPolicy {:getter-doc nil, :setter-doc nil}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.iam-policy.v3.PrincipalAccessBoundaryPolicyName"
                          {:gcp.iam-policy.v3/PrincipalAccessBoundaryPolicyName
                             schema})