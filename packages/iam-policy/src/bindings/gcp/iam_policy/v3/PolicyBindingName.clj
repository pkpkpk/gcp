;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.iam-policy.v3.PolicyBindingName
  {:doc nil
   :file-git-sha "e3e9d0bc11bcd7cf8659c2da4051dada7606c2e8"
   :fqcn "com.google.iam.v3.PolicyBindingName"
   :gcp.dev/certification
     {:base-seed 1798113780005
      :manifest "23744e6c-0ed2-592f-a9b5-253bcdf2896f"
      :passed-stages
        {:smoke 1798113780005 :standard 1798113780006 :stress 1798113780007}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-24T12:03:00.891001791Z"}}
  (:require [gcp.global :as global])
  (:import [com.google.iam.v3 PolicyBindingName PolicyBindingName$Builder
            PolicyBindingName$FolderLocationPolicyBindingBuilder
            PolicyBindingName$ProjectLocationPolicyBindingBuilder]))

(declare from-edn to-edn)

(defn ^PolicyBindingName from-edn
  [arg]
  (global/strict! :gcp.iam-policy.v3/PolicyBindingName arg :from-edn)
  (let [builder (PolicyBindingName/newBuilder)]
    (when (some? (get arg :location))
      (.setLocation builder (get arg :location)))
    (when (some? (get arg :organization))
      (.setOrganization builder (get arg :organization)))
    (when (some? (get arg :policyBinding))
      (.setPolicyBinding builder (get arg :policyBinding)))
    (.build builder)))

(defn to-edn
  [^PolicyBindingName arg]
  {:post [(global/strict! :gcp.iam-policy.v3/PolicyBindingName % :to-edn)]}
  (when arg
    (cond-> {:location (.getLocation arg),
             :organization (.getOrganization arg),
             :policyBinding (.getPolicyBinding arg)}
      (seq (.getFieldValuesMap arg))
        (assoc :fieldValuesMap
          (into {} (map (fn [[k v]] [(keyword k) v])) (.getFieldValuesMap arg)))
      (some->> (.getFolder arg)
               (not= ""))
        (assoc :folder (.getFolder arg))
      (some->> (.getProject arg)
               (not= ""))
        (assoc :project (.getProject arg)))))

(def schema
  [:map
   {:closed true,
    :doc nil,
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.iam-policy.v3/PolicyBindingName}
   [:fieldValuesMap {:optional true, :read-only? true}
    [:map-of [:or simple-keyword? [:string {:min 1}]]
     [:string {:min 1, :gen/max 1}]]]
   [:folder {:optional true, :read-only? true} [:string {:min 1, :gen/max 1}]]
   [:location {:getter-doc nil, :setter-doc nil} [:string {:min 1, :gen/max 1}]]
   [:organization {:getter-doc nil, :setter-doc nil}
    [:string {:min 1, :gen/max 1}]]
   [:policyBinding {:getter-doc nil, :setter-doc nil}
    [:string {:min 1, :gen/max 1}]]
   [:project {:optional true, :read-only? true}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.iam-policy.v3.PolicyBindingName"
                          {:gcp.iam-policy.v3/PolicyBindingName schema})