;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.iam-policy.v3.AccessPolicyName
  {:doc nil
   :file-git-sha "9337a93a7e9f73494d23fbc2fae05df2d4318f11"
   :fqcn "com.google.iam.v3.AccessPolicyName"
   :gcp.dev/certification
     {:base-seed 1798637260987
      :manifest "23744e6c-0ed2-592f-a9b5-253bcdf2896f"
      :passed-stages
        {:smoke 1798637260987 :standard 1798637260988 :stress 1798637260989}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:40.994556444Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let not= seq simple-keyword?
                   some->> some? when])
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
  (when arg
    (let [res (cond-> {:accessPolicy (.getAccessPolicy arg),
                       :location (.getLocation arg),
                       :organization (.getOrganization arg)}
                (seq (.getFieldValuesMap arg)) (assoc :fieldValuesMap
                                                 (global/keywordize-keys
                                                   (.getFieldValuesMap arg)))
                (some->> (.getFolder arg)
                         (not= ""))
                  (assoc :folder (.getFolder arg))
                (some->> (.getProject arg)
                         (not= ""))
                  (assoc :project (.getProject arg)))]
      (global/strict! :gcp.iam-policy.v3/AccessPolicyName res :to-edn)
      res)))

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