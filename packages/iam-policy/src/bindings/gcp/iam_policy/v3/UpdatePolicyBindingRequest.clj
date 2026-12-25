;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.iam-policy.v3.UpdatePolicyBindingRequest
  {:doc
     "<pre>\nRequest message for UpdatePolicyBinding method.\n</pre>\n\nProtobuf type {@code google.iam.v3.UpdatePolicyBindingRequest}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.iam.v3.UpdatePolicyBindingRequest"
   :gcp.dev/certification
     {:base-seed 1798147432296
      :manifest "23744e6c-0ed2-592f-a9b5-253bcdf2896f"
      :passed-stages
        {:smoke 1798147432296 :standard 1798147432297 :stress 1798147432298}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-24T21:23:53.516522677Z"}}
  (:require [gcp.foreign.com.google.protobuf :as protobuf]
            [gcp.global :as global]
            [gcp.iam-policy.v3.PolicyBinding :as PolicyBinding])
  (:import [com.google.iam.v3 UpdatePolicyBindingRequest
            UpdatePolicyBindingRequest$Builder]
           [com.google.protobuf FieldMask]))

(declare from-edn to-edn)

(defn ^UpdatePolicyBindingRequest from-edn
  [arg]
  (global/strict! :gcp.iam-policy.v3/UpdatePolicyBindingRequest arg :from-edn)
  (let [builder (UpdatePolicyBindingRequest/newBuilder)]
    (when (some? (get arg :policyBinding))
      (.setPolicyBinding builder
                         (PolicyBinding/from-edn (get arg :policyBinding))))
    (when (some? (get arg :updateMask))
      (.setUpdateMask builder
                      (protobuf/FieldMask-from-edn (get arg :updateMask))))
    (when (some? (get arg :validateOnly))
      (.setValidateOnly builder (get arg :validateOnly)))
    (.build builder)))

(defn to-edn
  [^UpdatePolicyBindingRequest arg]
  {:post
     [(global/strict! :gcp.iam-policy.v3/UpdatePolicyBindingRequest % :to-edn)]}
  (when arg
    (cond-> {:policyBinding (PolicyBinding/to-edn (.getPolicyBinding arg))}
      (.hasUpdateMask arg) (assoc :updateMask
                             (protobuf/FieldMask-to-edn (.getUpdateMask arg)))
      (.getValidateOnly arg) (assoc :validateOnly (.getValidateOnly arg)))))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nRequest message for UpdatePolicyBinding method.\n</pre>\n\nProtobuf type {@code google.iam.v3.UpdatePolicyBindingRequest}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.iam-policy.v3/UpdatePolicyBindingRequest}
   [:policyBinding
    {:getter-doc
       "<pre>\nRequired. The policy binding to update.\n\nThe policy binding's `name` field is used to identify the policy binding to\nupdate.\n</pre>\n\n<code>\n.google.iam.v3.PolicyBinding policy_binding = 1 [(.google.api.field_behavior) = REQUIRED];\n</code>\n\n@return The policyBinding.",
     :setter-doc
       "<pre>\nRequired. The policy binding to update.\n\nThe policy binding's `name` field is used to identify the policy binding to\nupdate.\n</pre>\n\n<code>\n.google.iam.v3.PolicyBinding policy_binding = 1 [(.google.api.field_behavior) = REQUIRED];\n</code>"}
    :gcp.iam-policy.v3/PolicyBinding]
   [:updateMask
    {:optional true,
     :getter-doc
       "<pre>\nOptional. The list of fields to update\n</pre>\n\n<code>.google.protobuf.FieldMask update_mask = 3 [(.google.api.field_behavior) = OPTIONAL];\n</code>\n\n@return The updateMask.",
     :setter-doc
       "<pre>\nOptional. The list of fields to update\n</pre>\n\n<code>.google.protobuf.FieldMask update_mask = 3 [(.google.api.field_behavior) = OPTIONAL];\n</code>"}
    :gcp.foreign.com.google.protobuf/FieldMask]
   [:validateOnly
    {:optional true,
     :getter-doc
       "<pre>\nOptional. If set, validate the request and preview the update, but do not\nactually post it.\n</pre>\n\n<code>bool validate_only = 2 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@return The validateOnly.",
     :setter-doc
       "<pre>\nOptional. If set, validate the request and preview the update, but do not\nactually post it.\n</pre>\n\n<code>bool validate_only = 2 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@param value The validateOnly to set.\n@return This builder for chaining."}
    :boolean]])

(global/include-registry! "gcp.iam-policy.v3.UpdatePolicyBindingRequest"
                          {:gcp.iam-policy.v3/UpdatePolicyBindingRequest
                             schema})