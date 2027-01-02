;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.iam-policy.v2.CreatePolicyRequest
  {:doc
     "Request message for `CreatePolicy`.\n\nProtobuf type `google.iam.v2.CreatePolicyRequest`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.iam.v2.CreatePolicyRequest"
   :gcp.dev/certification
     {:base-seed 1798842874761
      :manifest "23744e6c-0ed2-592f-a9b5-253bcdf2896f"
      :passed-stages
        {:smoke 1798842874761 :standard 1798842874762 :stress 1798842874763}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:34:34.808696877Z"}}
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
      "Request message for `CreatePolicy`.\n\nProtobuf type `google.iam.v2.CreatePolicyRequest`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.iam-policy.v2/CreatePolicyRequest}
   [:parent
    {:doc
       "Required. The resource that the policy is attached to, along with the kind of policy\nto create. Format: `policies/{attachment_point}/denypolicies`\n\nThe attachment point is identified by its URL-encoded full resource name,\nwhich means that the forward-slash character, `/`, must be written as\n`%2F`. For example,\n`policies/cloudresourcemanager.googleapis.com%2Fprojects%2Fmy-project/denypolicies`.\n\nFor organizations and folders, use the numeric ID in the full resource\nname. For projects, you can use the alphanumeric or the numeric ID.\n\n`string parent = 1 [(.google.api.field_behavior) = REQUIRED];`"}
    [:string {:min 1, :gen/max 1}]]
   [:policy
    {:doc
       "Required. The policy to create.\n\n`.google.iam.v2.Policy policy = 2 [(.google.api.field_behavior) = REQUIRED];`"}
    :gcp.iam-policy.v2/Policy]
   [:policyId
    {:optional true,
     :doc
       "The ID to use for this policy, which will become the final component of\nthe policy's resource name. The ID must contain 3 to 63 characters. It can\ncontain lowercase letters and numbers, as well as dashes (`-`) and periods\n(`.`). The first character must be a lowercase letter.\n\n`string policy_id = 3;`"}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.iam-policy.v2.CreatePolicyRequest"
                          {:gcp.iam-policy.v2/CreatePolicyRequest schema})