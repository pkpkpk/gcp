;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.iam-policy.v3.CreatePolicyBindingRequest
  {:doc
     "<pre>\nRequest message for CreatePolicyBinding method.\n</pre>\n\nProtobuf type {@code google.iam.v3.CreatePolicyBindingRequest}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.iam.v3.CreatePolicyBindingRequest"
   :gcp.dev/certification
     {:base-seed 1798145915250
      :manifest "23744e6c-0ed2-592f-a9b5-253bcdf2896f"
      :passed-stages
        {:smoke 1798145915250 :standard 1798145915251 :stress 1798145915252}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-24T20:58:36.470904267Z"}}
  (:require [gcp.global :as global]
            [gcp.iam-policy.v3.PolicyBinding :as PolicyBinding])
  (:import [com.google.iam.v3 CreatePolicyBindingRequest
            CreatePolicyBindingRequest$Builder]))

(declare from-edn to-edn)

(defn ^CreatePolicyBindingRequest from-edn
  [arg]
  (global/strict! :gcp.iam-policy.v3/CreatePolicyBindingRequest arg :from-edn)
  (let [builder (CreatePolicyBindingRequest/newBuilder)]
    (when (some? (get arg :parent)) (.setParent builder (get arg :parent)))
    (when (some? (get arg :policyBinding))
      (.setPolicyBinding builder
                         (PolicyBinding/from-edn (get arg :policyBinding))))
    (when (some? (get arg :policyBindingId))
      (.setPolicyBindingId builder (get arg :policyBindingId)))
    (when (some? (get arg :validateOnly))
      (.setValidateOnly builder (get arg :validateOnly)))
    (.build builder)))

(defn to-edn
  [^CreatePolicyBindingRequest arg]
  {:post
     [(global/strict! :gcp.iam-policy.v3/CreatePolicyBindingRequest % :to-edn)]}
  (when arg
    (cond-> {:parent (.getParent arg),
             :policyBinding (PolicyBinding/to-edn (.getPolicyBinding arg)),
             :policyBindingId (.getPolicyBindingId arg)}
      (.getValidateOnly arg) (assoc :validateOnly (.getValidateOnly arg)))))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nRequest message for CreatePolicyBinding method.\n</pre>\n\nProtobuf type {@code google.iam.v3.CreatePolicyBindingRequest}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.iam-policy.v3/CreatePolicyBindingRequest}
   [:parent
    {:getter-doc
       "<pre>\nRequired. The parent resource where this policy binding will be created.\nThe binding parent is the closest Resource Manager resource (project,\nfolder or organization) to the binding target.\n\nFormat:\n\n* `projects/{project_id}/locations/{location}`\n* `projects/{project_number}/locations/{location}`\n* `folders/{folder_id}/locations/{location}`\n* `organizations/{organization_id}/locations/{location}`\n</pre>\n\n<code>\nstring parent = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }\n</code>\n\n@return The parent.",
     :setter-doc
       "<pre>\nRequired. The parent resource where this policy binding will be created.\nThe binding parent is the closest Resource Manager resource (project,\nfolder or organization) to the binding target.\n\nFormat:\n\n* `projects/{project_id}/locations/{location}`\n* `projects/{project_number}/locations/{location}`\n* `folders/{folder_id}/locations/{location}`\n* `organizations/{organization_id}/locations/{location}`\n</pre>\n\n<code>\nstring parent = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }\n</code>\n\n@param value The parent to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]
   [:policyBinding
    {:getter-doc
       "<pre>\nRequired. The policy binding to create.\n</pre>\n\n<code>\n.google.iam.v3.PolicyBinding policy_binding = 3 [(.google.api.field_behavior) = REQUIRED];\n</code>\n\n@return The policyBinding.",
     :setter-doc
       "<pre>\nRequired. The policy binding to create.\n</pre>\n\n<code>\n.google.iam.v3.PolicyBinding policy_binding = 3 [(.google.api.field_behavior) = REQUIRED];\n</code>"}
    :gcp.iam-policy.v3/PolicyBinding]
   [:policyBindingId
    {:getter-doc
       "<pre>\nRequired. The ID to use for the policy binding, which will become the final\ncomponent of the policy binding's resource name.\n\nThis value must start with a lowercase letter followed by up to 62\nlowercase letters, numbers, hyphens, or dots. Pattern,\n/[a-z][a-z0-9-&#92;.]{2,62}/.\n</pre>\n\n<code>string policy_binding_id = 2 [(.google.api.field_behavior) = REQUIRED];</code>\n\n@return The policyBindingId.",
     :setter-doc
       "<pre>\nRequired. The ID to use for the policy binding, which will become the final\ncomponent of the policy binding's resource name.\n\nThis value must start with a lowercase letter followed by up to 62\nlowercase letters, numbers, hyphens, or dots. Pattern,\n/[a-z][a-z0-9-&#92;.]{2,62}/.\n</pre>\n\n<code>string policy_binding_id = 2 [(.google.api.field_behavior) = REQUIRED];</code>\n\n@param value The policyBindingId to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]
   [:validateOnly
    {:optional true,
     :getter-doc
       "<pre>\nOptional. If set, validate the request and preview the creation, but do not\nactually post it.\n</pre>\n\n<code>bool validate_only = 4 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@return The validateOnly.",
     :setter-doc
       "<pre>\nOptional. If set, validate the request and preview the creation, but do not\nactually post it.\n</pre>\n\n<code>bool validate_only = 4 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@param value The validateOnly to set.\n@return This builder for chaining."}
    :boolean]])

(global/include-registry! "gcp.iam-policy.v3.CreatePolicyBindingRequest"
                          {:gcp.iam-policy.v3/CreatePolicyBindingRequest
                             schema})