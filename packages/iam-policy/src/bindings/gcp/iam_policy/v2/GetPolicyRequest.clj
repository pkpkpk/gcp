;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.iam-policy.v2.GetPolicyRequest
  {:doc
     "<pre>\nRequest message for `GetPolicy`.\n</pre>\n\nProtobuf type {@code google.iam.v2.GetPolicyRequest}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.iam.v2.GetPolicyRequest"
   :gcp.dev/certification
     {:base-seed 1798113795146
      :manifest "23744e6c-0ed2-592f-a9b5-253bcdf2896f"
      :passed-stages
        {:smoke 1798113795146 :standard 1798113795147 :stress 1798113795148}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-24T12:03:16.023676456Z"}}
  (:require [gcp.global :as global])
  (:import [com.google.iam.v2 GetPolicyRequest GetPolicyRequest$Builder]))

(declare from-edn to-edn)

(defn ^GetPolicyRequest from-edn
  [arg]
  (global/strict! :gcp.iam-policy.v2/GetPolicyRequest arg :from-edn)
  (let [builder (GetPolicyRequest/newBuilder)]
    (when (some? (get arg :name)) (.setName builder (get arg :name)))
    (.build builder)))

(defn to-edn
  [^GetPolicyRequest arg]
  {:post [(global/strict! :gcp.iam-policy.v2/GetPolicyRequest % :to-edn)]}
  (when arg (cond-> {:name (.getName arg)})))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nRequest message for `GetPolicy`.\n</pre>\n\nProtobuf type {@code google.iam.v2.GetPolicyRequest}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.iam-policy.v2/GetPolicyRequest}
   [:name
    {:getter-doc
       "<pre>\nRequired. The resource name of the policy to retrieve. Format:\n`policies/{attachment_point}/denypolicies/{policy_id}`\n\n\nUse the URL-encoded full resource name, which means that the forward-slash\ncharacter, `/`, must be written as `%2F`. For example,\n`policies/cloudresourcemanager.googleapis.com%2Fprojects%2Fmy-project/denypolicies/my-policy`.\n\nFor organizations and folders, use the numeric ID in the full resource\nname. For projects, you can use the alphanumeric or the numeric ID.\n</pre>\n\n<code>string name = 1 [(.google.api.field_behavior) = REQUIRED];</code>\n\n@return The name.",
     :setter-doc
       "<pre>\nRequired. The resource name of the policy to retrieve. Format:\n`policies/{attachment_point}/denypolicies/{policy_id}`\n\n\nUse the URL-encoded full resource name, which means that the forward-slash\ncharacter, `/`, must be written as `%2F`. For example,\n`policies/cloudresourcemanager.googleapis.com%2Fprojects%2Fmy-project/denypolicies/my-policy`.\n\nFor organizations and folders, use the numeric ID in the full resource\nname. For projects, you can use the alphanumeric or the numeric ID.\n</pre>\n\n<code>string name = 1 [(.google.api.field_behavior) = REQUIRED];</code>\n\n@param value The name to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.iam-policy.v2.GetPolicyRequest"
                          {:gcp.iam-policy.v2/GetPolicyRequest schema})