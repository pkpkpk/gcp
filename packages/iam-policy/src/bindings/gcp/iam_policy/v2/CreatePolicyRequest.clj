;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.iam-policy.v2.CreatePolicyRequest
  {:doc
     "<pre>\nRequest message for `CreatePolicy`.\n</pre>\n\nProtobuf type {@code google.iam.v2.CreatePolicyRequest}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.iam.v2.CreatePolicyRequest"
   :gcp.dev/certification
     {:base-seed 1798637261803
      :manifest "23744e6c-0ed2-592f-a9b5-253bcdf2896f"
      :passed-stages
        {:smoke 1798637261803 :standard 1798637261804 :stress 1798637261805}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:41.852221264Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let not= some->> some? when])
  (:require [gcp.global :as global]
            [gcp.iam-policy.v2.Policy :as Policy])
  (:import [com.google.iam.v2 CreatePolicyRequest CreatePolicyRequest$Builder]))

(declare from-edn to-edn)

(defn ^CreatePolicyRequest from-edn
  [arg]
  (global/strict! :gcp.iam-policy.v2/CreatePolicyRequest arg :from-edn)
  (let [builder (CreatePolicyRequest/newBuilder)]
    (when (some? (get arg :parent)) (.setParent builder (get arg :parent)))
    (when (some? (get arg :policy))
      (.setPolicy builder (Policy/from-edn (get arg :policy))))
    (when (some? (get arg :policyId))
      (.setPolicyId builder (get arg :policyId)))
    (.build builder)))

(defn to-edn
  [^CreatePolicyRequest arg]
  (when arg
    (let [res (cond-> {:parent (.getParent arg),
                       :policy (Policy/to-edn (.getPolicy arg))}
                (some->> (.getPolicyId arg)
                         (not= ""))
                  (assoc :policyId (.getPolicyId arg)))]
      (global/strict! :gcp.iam-policy.v2/CreatePolicyRequest res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nRequest message for `CreatePolicy`.\n</pre>\n\nProtobuf type {@code google.iam.v2.CreatePolicyRequest}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.iam-policy.v2/CreatePolicyRequest}
   [:parent
    {:getter-doc
       "<pre>\nRequired. The resource that the policy is attached to, along with the kind of policy\nto create. Format: `policies/{attachment_point}/denypolicies`\n\n\nThe attachment point is identified by its URL-encoded full resource name,\nwhich means that the forward-slash character, `/`, must be written as\n`%2F`. For example,\n`policies/cloudresourcemanager.googleapis.com%2Fprojects%2Fmy-project/denypolicies`.\n\nFor organizations and folders, use the numeric ID in the full resource\nname. For projects, you can use the alphanumeric or the numeric ID.\n</pre>\n\n<code>string parent = 1 [(.google.api.field_behavior) = REQUIRED];</code>\n\n@return The parent.",
     :setter-doc
       "<pre>\nRequired. The resource that the policy is attached to, along with the kind of policy\nto create. Format: `policies/{attachment_point}/denypolicies`\n\n\nThe attachment point is identified by its URL-encoded full resource name,\nwhich means that the forward-slash character, `/`, must be written as\n`%2F`. For example,\n`policies/cloudresourcemanager.googleapis.com%2Fprojects%2Fmy-project/denypolicies`.\n\nFor organizations and folders, use the numeric ID in the full resource\nname. For projects, you can use the alphanumeric or the numeric ID.\n</pre>\n\n<code>string parent = 1 [(.google.api.field_behavior) = REQUIRED];</code>\n\n@param value The parent to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]
   [:policy
    {:getter-doc
       "<pre>\nRequired. The policy to create.\n</pre>\n\n<code>.google.iam.v2.Policy policy = 2 [(.google.api.field_behavior) = REQUIRED];</code>\n\n@return The policy.",
     :setter-doc
       "<pre>\nRequired. The policy to create.\n</pre>\n\n<code>.google.iam.v2.Policy policy = 2 [(.google.api.field_behavior) = REQUIRED];</code>"}
    :gcp.iam-policy.v2/Policy]
   [:policyId
    {:optional true,
     :getter-doc
       "<pre>\nThe ID to use for this policy, which will become the final component of\nthe policy's resource name. The ID must contain 3 to 63 characters. It can\ncontain lowercase letters and numbers, as well as dashes (`-`) and periods\n(`.`). The first character must be a lowercase letter.\n</pre>\n\n<code>string policy_id = 3;</code>\n\n@return The policyId.",
     :setter-doc
       "<pre>\nThe ID to use for this policy, which will become the final component of\nthe policy's resource name. The ID must contain 3 to 63 characters. It can\ncontain lowercase letters and numbers, as well as dashes (`-`) and periods\n(`.`). The first character must be a lowercase letter.\n</pre>\n\n<code>string policy_id = 3;</code>\n\n@param value The policyId to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.iam-policy.v2.CreatePolicyRequest"
                          {:gcp.iam-policy.v2/CreatePolicyRequest schema})