;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.iam-policy.v3.GetPrincipalAccessBoundaryPolicyRequest
  {:doc
     "<pre>\nRequest message for GetPrincipalAccessBoundaryPolicy method.\n</pre>\n\nProtobuf type {@code google.iam.v3.GetPrincipalAccessBoundaryPolicyRequest}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.iam.v3.GetPrincipalAccessBoundaryPolicyRequest"
   :gcp.dev/certification
     {:base-seed 1798113790928
      :manifest "23744e6c-0ed2-592f-a9b5-253bcdf2896f"
      :passed-stages
        {:smoke 1798113790928 :standard 1798113790929 :stress 1798113790930}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-24T12:03:11.794931125Z"}}
  (:require [gcp.global :as global])
  (:import [com.google.iam.v3 GetPrincipalAccessBoundaryPolicyRequest
            GetPrincipalAccessBoundaryPolicyRequest$Builder]))

(declare from-edn to-edn)

(defn ^GetPrincipalAccessBoundaryPolicyRequest from-edn
  [arg]
  (global/strict! :gcp.iam-policy.v3/GetPrincipalAccessBoundaryPolicyRequest
                  arg
                  :from-edn)
  (let [builder (GetPrincipalAccessBoundaryPolicyRequest/newBuilder)]
    (when (some? (get arg :name)) (.setName builder (get arg :name)))
    (.build builder)))

(defn to-edn
  [^GetPrincipalAccessBoundaryPolicyRequest arg]
  {:post [(global/strict!
            :gcp.iam-policy.v3/GetPrincipalAccessBoundaryPolicyRequest
            %
            :to-edn)]}
  (when arg (cond-> {:name (.getName arg)})))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nRequest message for GetPrincipalAccessBoundaryPolicy method.\n</pre>\n\nProtobuf type {@code google.iam.v3.GetPrincipalAccessBoundaryPolicyRequest}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.iam-policy.v3/GetPrincipalAccessBoundaryPolicyRequest}
   [:name
    {:getter-doc
       "<pre>\nRequired. The name of the principal access boundary policy to retrieve.\n\nFormat:\n`organizations/{organization_id}/locations/{location}/principalAccessBoundaryPolicies/{principal_access_boundary_policy_id}`\n</pre>\n\n<code>\nstring name = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }\n</code>\n\n@return The name.",
     :setter-doc
       "<pre>\nRequired. The name of the principal access boundary policy to retrieve.\n\nFormat:\n`organizations/{organization_id}/locations/{location}/principalAccessBoundaryPolicies/{principal_access_boundary_policy_id}`\n</pre>\n\n<code>\nstring name = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }\n</code>\n\n@param value The name to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry!
  "gcp.iam-policy.v3.GetPrincipalAccessBoundaryPolicyRequest"
  {:gcp.iam-policy.v3/GetPrincipalAccessBoundaryPolicyRequest schema})