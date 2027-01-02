;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.iam-policy.v3.GetPolicyBindingRequest
  {:doc
     "Request message for GetPolicyBinding method.\n\nProtobuf type `google.iam.v3.GetPolicyBindingRequest`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.iam.v3.GetPolicyBindingRequest"
   :gcp.dev/certification
     {:base-seed 1798842875358
      :manifest "23744e6c-0ed2-592f-a9b5-253bcdf2896f"
      :passed-stages
        {:smoke 1798842875358 :standard 1798842875359 :stress 1798842875360}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:34:35.361994269Z"}}
  (:refer-clojure :only [cond-> declare defn get let some? when])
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
  (when arg
    (let [res (cond-> {:name (.getName arg)})]
      (global/strict! :gcp.iam-policy.v3/GetPolicyBindingRequest res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Request message for GetPolicyBinding method.\n\nProtobuf type `google.iam.v3.GetPolicyBindingRequest`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.iam-policy.v3/GetPolicyBindingRequest}
   [:name
    {:doc
       "Required. The name of the policy binding to retrieve.\n\nFormat:\n\n* `projects/{project_id}/locations/{location}/policyBindings/{policy_binding_id}`\n* `projects/{project_number}/locations/{location}/policyBindings/{policy_binding_id}`\n* `folders/{folder_id}/locations/{location}/policyBindings/{policy_binding_id}`\n* `organizations/{organization_id}/locations/{location}/policyBindings/{policy_binding_id}`\n\n`string name = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }`"}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.iam-policy.v3.GetPolicyBindingRequest"
                          {:gcp.iam-policy.v3/GetPolicyBindingRequest schema})