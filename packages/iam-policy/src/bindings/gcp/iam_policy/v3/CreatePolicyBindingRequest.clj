;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.iam-policy.v3.CreatePolicyBindingRequest
  {:doc
     "<pre>\nRequest message for CreatePolicyBinding method.\n</pre>\n\nProtobuf type {@code google.iam.v3.CreatePolicyBindingRequest}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.iam.v3.CreatePolicyBindingRequest"
   :gcp.dev/certification
     {:base-seed 1798637261044
      :manifest "23744e6c-0ed2-592f-a9b5-253bcdf2896f"
      :passed-stages
        {:smoke 1798637261044 :standard 1798637261045 :stress 1798637261046}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:41.083062014Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let some? when])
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
  (when arg
    (let [res (cond-> {:parent (.getParent arg),
                       :policyBinding (PolicyBinding/to-edn (.getPolicyBinding
                                                              arg)),
                       :policyBindingId (.getPolicyBindingId arg)}
                (.getValidateOnly arg) (assoc :validateOnly
                                         (.getValidateOnly arg)))]
      (global/strict! :gcp.iam-policy.v3/CreatePolicyBindingRequest res :to-edn)
      res)))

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