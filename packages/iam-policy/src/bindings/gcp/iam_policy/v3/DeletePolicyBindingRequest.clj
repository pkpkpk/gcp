;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.iam-policy.v3.DeletePolicyBindingRequest
  {:doc
     "<pre>\nRequest message for DeletePolicyBinding method.\n</pre>\n\nProtobuf type {@code google.iam.v3.DeletePolicyBindingRequest}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.iam.v3.DeletePolicyBindingRequest"
   :gcp.dev/certification
     {:base-seed 1798113770687
      :manifest "23744e6c-0ed2-592f-a9b5-253bcdf2896f"
      :passed-stages
        {:smoke 1798113770687 :standard 1798113770688 :stress 1798113770689}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-24T12:02:51.506276816Z"}}
  (:require [gcp.global :as global])
  (:import [com.google.iam.v3 DeletePolicyBindingRequest
            DeletePolicyBindingRequest$Builder]))

(declare from-edn to-edn)

(defn ^DeletePolicyBindingRequest from-edn
  [arg]
  (global/strict! :gcp.iam-policy.v3/DeletePolicyBindingRequest arg :from-edn)
  (let [builder (DeletePolicyBindingRequest/newBuilder)]
    (when (some? (get arg :etag)) (.setEtag builder (get arg :etag)))
    (when (some? (get arg :name)) (.setName builder (get arg :name)))
    (when (some? (get arg :validateOnly))
      (.setValidateOnly builder (get arg :validateOnly)))
    (.build builder)))

(defn to-edn
  [^DeletePolicyBindingRequest arg]
  {:post
     [(global/strict! :gcp.iam-policy.v3/DeletePolicyBindingRequest % :to-edn)]}
  (when arg
    (cond-> {:name (.getName arg)}
      (some->> (.getEtag arg)
               (not= ""))
        (assoc :etag (.getEtag arg))
      (.getValidateOnly arg) (assoc :validateOnly (.getValidateOnly arg)))))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nRequest message for DeletePolicyBinding method.\n</pre>\n\nProtobuf type {@code google.iam.v3.DeletePolicyBindingRequest}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.iam-policy.v3/DeletePolicyBindingRequest}
   [:etag
    {:optional true,
     :getter-doc
       "<pre>\nOptional. The etag of the policy binding.\nIf this is provided, it must match the server's etag.\n</pre>\n\n<code>string etag = 2 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@return The etag.",
     :setter-doc
       "<pre>\nOptional. The etag of the policy binding.\nIf this is provided, it must match the server's etag.\n</pre>\n\n<code>string etag = 2 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@param value The etag to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]
   [:name
    {:getter-doc
       "<pre>\nRequired. The name of the policy binding to delete.\n\nFormat:\n\n* `projects/{project_id}/locations/{location}/policyBindings/{policy_binding_id}`\n* `projects/{project_number}/locations/{location}/policyBindings/{policy_binding_id}`\n* `folders/{folder_id}/locations/{location}/policyBindings/{policy_binding_id}`\n* `organizations/{organization_id}/locations/{location}/policyBindings/{policy_binding_id}`\n</pre>\n\n<code>\nstring name = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }\n</code>\n\n@return The name.",
     :setter-doc
       "<pre>\nRequired. The name of the policy binding to delete.\n\nFormat:\n\n* `projects/{project_id}/locations/{location}/policyBindings/{policy_binding_id}`\n* `projects/{project_number}/locations/{location}/policyBindings/{policy_binding_id}`\n* `folders/{folder_id}/locations/{location}/policyBindings/{policy_binding_id}`\n* `organizations/{organization_id}/locations/{location}/policyBindings/{policy_binding_id}`\n</pre>\n\n<code>\nstring name = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }\n</code>\n\n@param value The name to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]
   [:validateOnly
    {:optional true,
     :getter-doc
       "<pre>\nOptional. If set, validate the request and preview the deletion, but do not\nactually post it.\n</pre>\n\n<code>bool validate_only = 3 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@return The validateOnly.",
     :setter-doc
       "<pre>\nOptional. If set, validate the request and preview the deletion, but do not\nactually post it.\n</pre>\n\n<code>bool validate_only = 3 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@param value The validateOnly to set.\n@return This builder for chaining."}
    :boolean]])

(global/include-registry! "gcp.iam-policy.v3.DeletePolicyBindingRequest"
                          {:gcp.iam-policy.v3/DeletePolicyBindingRequest
                             schema})