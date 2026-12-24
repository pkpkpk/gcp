;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.iam-policy.v3.GetPolicyBindingRequest
  {:doc
     "<pre>\nRequest message for GetPolicyBinding method.\n</pre>\n\nProtobuf type {@code google.iam.v3.GetPolicyBindingRequest}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.iam.v3.GetPolicyBindingRequest"
   :gcp.dev/certification
     {:base-seed 1798113806666
      :manifest "23744e6c-0ed2-592f-a9b5-253bcdf2896f"
      :passed-stages
        {:smoke 1798113806666 :standard 1798113806667 :stress 1798113806668}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-24T12:03:27.576445642Z"}}
  (:require [gcp.global :as global])
  (:import [com.google.iam.v3 GetPolicyBindingRequest
            GetPolicyBindingRequest$Builder]))

(declare from-edn to-edn)

(defn ^GetPolicyBindingRequest from-edn
  [arg]
  (global/strict! :gcp.iam-policy.v3/GetPolicyBindingRequest arg :from-edn)
  (let [builder (GetPolicyBindingRequest/newBuilder)]
    (when (some? (get arg :name)) (.setName builder (get arg :name)))
    (.build builder)))

(defn to-edn
  [^GetPolicyBindingRequest arg]
  {:post
     [(global/strict! :gcp.iam-policy.v3/GetPolicyBindingRequest % :to-edn)]}
  (when arg (cond-> {:name (.getName arg)})))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nRequest message for GetPolicyBinding method.\n</pre>\n\nProtobuf type {@code google.iam.v3.GetPolicyBindingRequest}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.iam-policy.v3/GetPolicyBindingRequest}
   [:name
    {:getter-doc
       "<pre>\nRequired. The name of the policy binding to retrieve.\n\nFormat:\n\n* `projects/{project_id}/locations/{location}/policyBindings/{policy_binding_id}`\n* `projects/{project_number}/locations/{location}/policyBindings/{policy_binding_id}`\n* `folders/{folder_id}/locations/{location}/policyBindings/{policy_binding_id}`\n* `organizations/{organization_id}/locations/{location}/policyBindings/{policy_binding_id}`\n</pre>\n\n<code>\nstring name = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }\n</code>\n\n@return The name.",
     :setter-doc
       "<pre>\nRequired. The name of the policy binding to retrieve.\n\nFormat:\n\n* `projects/{project_id}/locations/{location}/policyBindings/{policy_binding_id}`\n* `projects/{project_number}/locations/{location}/policyBindings/{policy_binding_id}`\n* `folders/{folder_id}/locations/{location}/policyBindings/{policy_binding_id}`\n* `organizations/{organization_id}/locations/{location}/policyBindings/{policy_binding_id}`\n</pre>\n\n<code>\nstring name = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }\n</code>\n\n@param value The name to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.iam-policy.v3.GetPolicyBindingRequest"
                          {:gcp.iam-policy.v3/GetPolicyBindingRequest schema})