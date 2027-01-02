;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.iam-policy.v3.PolicyBindingName
  {:file-git-sha "e3e9d0bc11bcd7cf8659c2da4051dada7606c2e8"
   :fqcn "com.google.iam.v3.PolicyBindingName"
   :gcp.dev/certification
     {:base-seed 1798842874102
      :manifest "23744e6c-0ed2-592f-a9b5-253bcdf2896f"
      :passed-stages
        {:smoke 1798842874102 :standard 1798842874103 :stress 1798842874104}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:34:34.111921438Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let not= seq simple-keyword?
                   some->> some? when])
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
  (when arg
    (let [res (cond-> {:location (.getLocation arg),
                       :organization (.getOrganization arg),
                       :policyBinding (.getPolicyBinding arg)}
                (seq (.getFieldValuesMap arg)) (assoc :fieldValuesMap
                                                 (global/keywordize-keys
                                                   (.getFieldValuesMap arg)))
                (some->> (.getFolder arg)
                         (not= ""))
                  (assoc :folder (.getFolder arg))
                (some->> (.getProject arg)
                         (not= ""))
                  (assoc :project (.getProject arg)))]
      (global/strict! :gcp.iam-policy.v3/PolicyBindingName res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :gcp/category :accessor-with-builder,
    :gcp/key :gcp.iam-policy.v3/PolicyBindingName}
   [:fieldValuesMap {:optional true, :read-only? true}
    [:map-of [:or simple-keyword? [:string {:min 1}]]
     [:string {:min 1, :gen/max 1}]]]
   [:folder {:optional true, :read-only? true} [:string {:min 1, :gen/max 1}]]
   [:location [:string {:min 1, :gen/max 1}]]
   [:organization [:string {:min 1, :gen/max 1}]]
   [:policyBinding [:string {:min 1, :gen/max 1}]]
   [:project {:optional true, :read-only? true}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.iam-policy.v3.PolicyBindingName"
                          {:gcp.iam-policy.v3/PolicyBindingName schema})