;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.iam-policy.v3.PolicyBindingName
  {:doc nil
   :file-git-sha "e3e9d0bc11bcd7cf8659c2da4051dada7606c2e8"
   :fqcn "com.google.iam.v3.PolicyBindingName"
   :gcp.dev/certification
     {:base-seed 1798637261186
      :manifest "23744e6c-0ed2-592f-a9b5-253bcdf2896f"
      :passed-stages
        {:smoke 1798637261186 :standard 1798637261187 :stress 1798637261188}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:41.193982607Z"}}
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