;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.iam-policy.v3.AccessPolicyName
  {:doc nil
   :file-git-sha "9337a93a7e9f73494d23fbc2fae05df2d4318f11"
   :fqcn "com.google.iam.v3.AccessPolicyName"
   :gcp.dev/certification
     {:base-seed 1798113774856
      :manifest "23744e6c-0ed2-592f-a9b5-253bcdf2896f"
      :passed-stages
        {:smoke 1798113774856 :standard 1798113774857 :stress 1798113774858}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-24T12:02:55.728828065Z"}}
  (:require [gcp.global :as global])
  (:import [com.google.iam.v3 AccessPolicyName AccessPolicyName$Builder
            AccessPolicyName$FolderLocationAccessPolicyBuilder
            AccessPolicyName$ProjectLocationAccessPolicyBuilder]))

(declare from-edn to-edn)

(defn ^AccessPolicyName from-edn
  [arg]
  (global/strict! :gcp.iam-policy.v3/AccessPolicyName arg :from-edn)
  (let [builder (AccessPolicyName/newBuilder)]
    (when (some? (get arg :accessPolicy))
      (.setAccessPolicy builder (get arg :accessPolicy)))
    (when (some? (get arg :location))
      (.setLocation builder (get arg :location)))
    (when (some? (get arg :organization))
      (.setOrganization builder (get arg :organization)))
    (.build builder)))

(defn to-edn
  [^AccessPolicyName arg]
  {:post [(global/strict! :gcp.iam-policy.v3/AccessPolicyName % :to-edn)]}
  (when arg
    (cond-> {:accessPolicy (.getAccessPolicy arg),
             :location (.getLocation arg),
             :organization (.getOrganization arg)}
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
    :gcp/key :gcp.iam-policy.v3/AccessPolicyName}
   [:accessPolicy {:getter-doc nil, :setter-doc nil}
    [:string {:min 1, :gen/max 1}]]
   [:fieldValuesMap {:optional true, :read-only? true}
    [:map-of [:or simple-keyword? [:string {:min 1}]]
     [:string {:min 1, :gen/max 1}]]]
   [:folder {:optional true, :read-only? true} [:string {:min 1, :gen/max 1}]]
   [:location {:getter-doc nil, :setter-doc nil} [:string {:min 1, :gen/max 1}]]
   [:organization {:getter-doc nil, :setter-doc nil}
    [:string {:min 1, :gen/max 1}]]
   [:project {:optional true, :read-only? true}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.iam-policy.v3.AccessPolicyName"
                          {:gcp.iam-policy.v3/AccessPolicyName schema})