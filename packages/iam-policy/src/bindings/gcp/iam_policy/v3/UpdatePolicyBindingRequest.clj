;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.iam-policy.v3.UpdatePolicyBindingRequest
  {:doc
     "Request message for UpdatePolicyBinding method.\n\nProtobuf type `google.iam.v3.UpdatePolicyBindingRequest`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.iam.v3.UpdatePolicyBindingRequest"
   :gcp.dev/certification
     {:base-seed 1798842873774
      :manifest "23744e6c-0ed2-592f-a9b5-253bcdf2896f"
      :passed-stages
        {:smoke 1798842873774 :standard 1798842873775 :stress 1798842873776}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:34:33.816046876Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let some? when])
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
  (when arg
    (let [res (cond-> {:policyBinding (PolicyBinding/to-edn (.getPolicyBinding
                                                              arg))}
                (.hasUpdateMask arg) (assoc :updateMask
                                       (protobuf/FieldMask-to-edn
                                         (.getUpdateMask arg)))
                (.getValidateOnly arg) (assoc :validateOnly
                                         (.getValidateOnly arg)))]
      (global/strict! :gcp.iam-policy.v3/UpdatePolicyBindingRequest res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Request message for UpdatePolicyBinding method.\n\nProtobuf type `google.iam.v3.UpdatePolicyBindingRequest`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.iam-policy.v3/UpdatePolicyBindingRequest}
   [:policyBinding
    {:doc
       "Required. The policy binding to update.\n\nThe policy binding's `name` field is used to identify the policy binding to\nupdate.\n\n`.google.iam.v3.PolicyBinding policy_binding = 1 [(.google.api.field_behavior) = REQUIRED];`"}
    :gcp.iam-policy.v3/PolicyBinding]
   [:updateMask
    {:optional true,
     :doc
       "Optional. The list of fields to update\n\n`.google.protobuf.FieldMask update_mask = 3 [(.google.api.field_behavior) = OPTIONAL];`"}
    :gcp.foreign.com.google.protobuf/FieldMask]
   [:validateOnly
    {:optional true,
     :doc
       "Optional. If set, validate the request and preview the update, but do not\nactually post it.\n\n`bool validate_only = 2 [(.google.api.field_behavior) = OPTIONAL];`"}
    :boolean]])

(global/include-registry! "gcp.iam-policy.v3.UpdatePolicyBindingRequest"
                          {:gcp.iam-policy.v3/UpdatePolicyBindingRequest
                             schema})