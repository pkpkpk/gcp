;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.iam-policy.v3.GetAccessPolicyRequest
  {:doc
     "<pre>\nRequest message for GetAccessPolicy method.\n</pre>\n\nProtobuf type {@code google.iam.v3.GetAccessPolicyRequest}"
   :file-git-sha "9337a93a7e9f73494d23fbc2fae05df2d4318f11"
   :fqcn "com.google.iam.v3.GetAccessPolicyRequest"
   :gcp.dev/certification
     {:base-seed 1798145913918
      :manifest "23744e6c-0ed2-592f-a9b5-253bcdf2896f"
      :passed-stages
        {:smoke 1798145913918 :standard 1798145913919 :stress 1798145913920}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-24T20:58:35.049451232Z"}}
  (:require [gcp.global :as global])
  (:import [com.google.iam.v3 GetAccessPolicyRequest
            GetAccessPolicyRequest$Builder]))

(declare from-edn to-edn)

(defn ^GetAccessPolicyRequest from-edn
  [arg]
  (global/strict! :gcp.iam-policy.v3/GetAccessPolicyRequest arg :from-edn)
  (let [builder (GetAccessPolicyRequest/newBuilder)]
    (when (some? (get arg :name)) (.setName builder (get arg :name)))
    (.build builder)))

(defn to-edn
  [^GetAccessPolicyRequest arg]
  {:post [(global/strict! :gcp.iam-policy.v3/GetAccessPolicyRequest % :to-edn)]}
  (when arg (cond-> {:name (.getName arg)})))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nRequest message for GetAccessPolicy method.\n</pre>\n\nProtobuf type {@code google.iam.v3.GetAccessPolicyRequest}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.iam-policy.v3/GetAccessPolicyRequest}
   [:name
    {:getter-doc
       "<pre>\nRequired. The name of the access policy to retrieve.\n\nFormat:\n`projects/{project_id}/locations/{location}/accessPolicies/{access_policy_id}`\n`projects/{project_number}/locations/{location}/accessPolicies/{access_policy_id}`\n`folders/{folder_id}/locations/{location}/accessPolicies/{access_policy_id}`\n`organizations/{organization_id}/locations/{location}/accessPolicies/{access_policy_id}`\n</pre>\n\n<code>\nstring name = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }\n</code>\n\n@return The name.",
     :setter-doc
       "<pre>\nRequired. The name of the access policy to retrieve.\n\nFormat:\n`projects/{project_id}/locations/{location}/accessPolicies/{access_policy_id}`\n`projects/{project_number}/locations/{location}/accessPolicies/{access_policy_id}`\n`folders/{folder_id}/locations/{location}/accessPolicies/{access_policy_id}`\n`organizations/{organization_id}/locations/{location}/accessPolicies/{access_policy_id}`\n</pre>\n\n<code>\nstring name = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }\n</code>\n\n@param value The name to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.iam-policy.v3.GetAccessPolicyRequest"
                          {:gcp.iam-policy.v3/GetAccessPolicyRequest schema})