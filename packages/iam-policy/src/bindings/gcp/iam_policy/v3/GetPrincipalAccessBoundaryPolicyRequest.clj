;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.iam-policy.v3.GetPrincipalAccessBoundaryPolicyRequest
  {:doc
     "<pre>\nRequest message for GetPrincipalAccessBoundaryPolicy method.\n</pre>\n\nProtobuf type {@code google.iam.v3.GetPrincipalAccessBoundaryPolicyRequest}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.iam.v3.GetPrincipalAccessBoundaryPolicyRequest"
   :gcp.dev/certification
     {:base-seed 1798637261678
      :manifest "23744e6c-0ed2-592f-a9b5-253bcdf2896f"
      :passed-stages
        {:smoke 1798637261678 :standard 1798637261679 :stress 1798637261680}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:41.681132871Z"}}
  (:refer-clojure :only [cond-> declare defn get let some? when])
  (:require [gcp.global :as global])
  (:import [com.google.iam.v3 GetPrincipalAccessBoundaryPolicyRequest
            GetPrincipalAccessBoundaryPolicyRequest$Builder]))

(declare from-edn to-edn)

(defn ^GetPrincipalAccessBoundaryPolicyRequest from-edn
  [arg]
  (global/strict! :gcp.iam-policy.v3/GetPrincipalAccessBoundaryPolicyRequest
                  arg
                  :from-edn)
  (let [builder (GetPrincipalAccessBoundaryPolicyRequest/newBuilder)]
    (when (some? (get arg :name)) (.setName builder (get arg :name)))
    (.build builder)))

(defn to-edn
  [^GetPrincipalAccessBoundaryPolicyRequest arg]
  (when arg
    (let [res (cond-> {:name (.getName arg)})]
      (global/strict! :gcp.iam-policy.v3/GetPrincipalAccessBoundaryPolicyRequest
                      res
                      :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nRequest message for GetPrincipalAccessBoundaryPolicy method.\n</pre>\n\nProtobuf type {@code google.iam.v3.GetPrincipalAccessBoundaryPolicyRequest}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.iam-policy.v3/GetPrincipalAccessBoundaryPolicyRequest}
   [:name
    {:getter-doc
       "<pre>\nRequired. The name of the principal access boundary policy to retrieve.\n\nFormat:\n`organizations/{organization_id}/locations/{location}/principalAccessBoundaryPolicies/{principal_access_boundary_policy_id}`\n</pre>\n\n<code>\nstring name = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }\n</code>\n\n@return The name.",
     :setter-doc
       "<pre>\nRequired. The name of the principal access boundary policy to retrieve.\n\nFormat:\n`organizations/{organization_id}/locations/{location}/principalAccessBoundaryPolicies/{principal_access_boundary_policy_id}`\n</pre>\n\n<code>\nstring name = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }\n</code>\n\n@param value The name to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry!
  "gcp.iam-policy.v3.GetPrincipalAccessBoundaryPolicyRequest"
  {:gcp.iam-policy.v3/GetPrincipalAccessBoundaryPolicyRequest schema})