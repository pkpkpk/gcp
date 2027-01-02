;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.iam-policy.v2.GetPolicyRequest
  {:doc
     "Request message for `GetPolicy`.\n\nProtobuf type `google.iam.v2.GetPolicyRequest`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.iam.v2.GetPolicyRequest"
   :gcp.dev/certification
     {:base-seed 1798842874832
      :manifest "23744e6c-0ed2-592f-a9b5-253bcdf2896f"
      :passed-stages
        {:smoke 1798842874832 :standard 1798842874833 :stress 1798842874834}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:34:34.835411083Z"}}
  (:refer-clojure :only [cond-> declare defn get let some? when])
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
  (when arg
    (let [res (cond-> {:name (.getName arg)})]
      (global/strict! :gcp.iam-policy.v2/GetPolicyRequest res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Request message for `GetPolicy`.\n\nProtobuf type `google.iam.v2.GetPolicyRequest`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.iam-policy.v2/GetPolicyRequest}
   [:name
    {:doc
       "Required. The resource name of the policy to retrieve. Format:\n`policies/{attachment_point}/denypolicies/{policy_id}`\n\nUse the URL-encoded full resource name, which means that the forward-slash\ncharacter, `/`, must be written as `%2F`. For example,\n`policies/cloudresourcemanager.googleapis.com%2Fprojects%2Fmy-project/denypolicies/my-policy`.\n\nFor organizations and folders, use the numeric ID in the full resource\nname. For projects, you can use the alphanumeric or the numeric ID.\n\n`string name = 1 [(.google.api.field_behavior) = REQUIRED];`"}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.iam-policy.v2.GetPolicyRequest"
                          {:gcp.iam-policy.v2/GetPolicyRequest schema})