;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.iam-policy.v3.AccessPolicyDetails
  {:doc
     "<pre>\nAccess policy details.\n</pre>\n\nProtobuf type {@code google.iam.v3.AccessPolicyDetails}"
   :file-git-sha "9337a93a7e9f73494d23fbc2fae05df2d4318f11"
   :fqcn "com.google.iam.v3.AccessPolicyDetails"
   :gcp.dev/certification
     {:base-seed 1798113782023
      :manifest "23744e6c-0ed2-592f-a9b5-253bcdf2896f"
      :passed-stages
        {:smoke 1798113782023 :standard 1798113782024 :stress 1798113782025}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-24T12:03:05.292979666Z"}}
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
  {:post [(global/strict! :gcp.iam-policy.v3/AccessPolicyDetails % :to-edn)]}
  (when arg
    (cond-> {:rules (mapv AccessPolicyRule/to-edn (.getRulesList arg))})))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nAccess policy details.\n</pre>\n\nProtobuf type {@code google.iam.v3.AccessPolicyDetails}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.iam-policy.v3/AccessPolicyDetails}
   [:rules
    {:getter-doc
       "<pre>\nRequired. A list of access policy rules.\n</pre>\n\n<code>\nrepeated .google.iam.v3.AccessPolicyRule rules = 1 [(.google.api.field_behavior) = REQUIRED];\n</code>",
     :setter-doc
       "<pre>\nRequired. A list of access policy rules.\n</pre>\n\n<code>\nrepeated .google.iam.v3.AccessPolicyRule rules = 1 [(.google.api.field_behavior) = REQUIRED];\n</code>"}
    [:sequential {:min 1, :gen/max 2} :gcp.iam-policy.v3/AccessPolicyRule]]])

(global/include-registry! "gcp.iam-policy.v3.AccessPolicyDetails"
                          {:gcp.iam-policy.v3/AccessPolicyDetails schema})