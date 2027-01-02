;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.iam-policy.v3.AccessPolicyDetails
  {:doc
     "Access policy details.\n\nProtobuf type `google.iam.v3.AccessPolicyDetails`"
   :file-git-sha "9337a93a7e9f73494d23fbc2fae05df2d4318f11"
   :fqcn "com.google.iam.v3.AccessPolicyDetails"
   :gcp.dev/certification
     {:base-seed 1798842874175
      :manifest "23744e6c-0ed2-592f-a9b5-253bcdf2896f"
      :passed-stages
        {:smoke 1798842874175 :standard 1798842874176 :stress 1798842874177}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:34:34.225187144Z"}}
  (:refer-clojure :only [cond-> declare defn get let mapv seq when])
  (:require [gcp.global :as global]
            [gcp.iam-policy.v3.AccessPolicyRule :as AccessPolicyRule])
  (:import [com.google.iam.v3 AccessPolicyDetails AccessPolicyDetails$Builder]))

(declare from-edn to-edn)

(defn ^AccessPolicyDetails from-edn
  [arg]
  (global/strict! :gcp.iam-policy.v3/AccessPolicyDetails arg :from-edn)
  (let [builder (AccessPolicyDetails/newBuilder)]
    (when (seq (get arg :rules))
      (.addAllRules builder (mapv AccessPolicyRule/from-edn (get arg :rules))))
    (.build builder)))

(defn to-edn
  [^AccessPolicyDetails arg]
  (when arg
    (let [res (cond-> {:rules (mapv AccessPolicyRule/to-edn
                                (.getRulesList arg))})]
      (global/strict! :gcp.iam-policy.v3/AccessPolicyDetails res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Access policy details.\n\nProtobuf type `google.iam.v3.AccessPolicyDetails`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.iam-policy.v3/AccessPolicyDetails}
   [:rules
    {:doc
       "Required. A list of access policy rules.\n\n`repeated .google.iam.v3.AccessPolicyRule rules = 1 [(.google.api.field_behavior) = REQUIRED];`"}
    [:sequential {:min 1, :gen/max 2} :gcp.iam-policy.v3/AccessPolicyRule]]])

(global/include-registry! "gcp.iam-policy.v3.AccessPolicyDetails"
                          {:gcp.iam-policy.v3/AccessPolicyDetails schema})