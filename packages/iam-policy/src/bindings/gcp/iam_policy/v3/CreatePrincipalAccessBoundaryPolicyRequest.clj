;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.iam-policy.v3.CreatePrincipalAccessBoundaryPolicyRequest
  {:doc
     "<pre>\nRequest message for CreatePrincipalAccessBoundaryPolicyRequest method.\n</pre>\n\nProtobuf type {@code google.iam.v3.CreatePrincipalAccessBoundaryPolicyRequest}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.iam.v3.CreatePrincipalAccessBoundaryPolicyRequest"
   :gcp.dev/certification
     {:base-seed 1798637261110
      :manifest "23744e6c-0ed2-592f-a9b5-253bcdf2896f"
      :passed-stages
        {:smoke 1798637261110 :standard 1798637261111 :stress 1798637261112}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:41.132853884Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let some? when])
  (:require [gcp.global :as global]
            [gcp.iam-policy.v3.PrincipalAccessBoundaryPolicy :as
             PrincipalAccessBoundaryPolicy])
  (:import [com.google.iam.v3 CreatePrincipalAccessBoundaryPolicyRequest
            CreatePrincipalAccessBoundaryPolicyRequest$Builder]))

(declare from-edn to-edn)

(defn ^CreatePrincipalAccessBoundaryPolicyRequest from-edn
  [arg]
  (global/strict! :gcp.iam-policy.v3/CreatePrincipalAccessBoundaryPolicyRequest
                  arg
                  :from-edn)
  (let [builder (CreatePrincipalAccessBoundaryPolicyRequest/newBuilder)]
    (when (some? (get arg :parent)) (.setParent builder (get arg :parent)))
    (when (some? (get arg :principalAccessBoundaryPolicy))
      (.setPrincipalAccessBoundaryPolicy
        builder
        (PrincipalAccessBoundaryPolicy/from-edn
          (get arg :principalAccessBoundaryPolicy))))
    (when (some? (get arg :principalAccessBoundaryPolicyId))
      (.setPrincipalAccessBoundaryPolicyId
        builder
        (get arg :principalAccessBoundaryPolicyId)))
    (when (some? (get arg :validateOnly))
      (.setValidateOnly builder (get arg :validateOnly)))
    (.build builder)))

(defn to-edn
  [^CreatePrincipalAccessBoundaryPolicyRequest arg]
  (when arg
    (let [res (cond-> {:parent (.getParent arg),
                       :principalAccessBoundaryPolicy
                         (PrincipalAccessBoundaryPolicy/to-edn
                           (.getPrincipalAccessBoundaryPolicy arg)),
                       :principalAccessBoundaryPolicyId
                         (.getPrincipalAccessBoundaryPolicyId arg)}
                (.getValidateOnly arg) (assoc :validateOnly
                                         (.getValidateOnly arg)))]
      (global/strict!
        :gcp.iam-policy.v3/CreatePrincipalAccessBoundaryPolicyRequest
        res
        :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nRequest message for CreatePrincipalAccessBoundaryPolicyRequest method.\n</pre>\n\nProtobuf type {@code google.iam.v3.CreatePrincipalAccessBoundaryPolicyRequest}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.iam-policy.v3/CreatePrincipalAccessBoundaryPolicyRequest}
   [:parent
    {:getter-doc
       "<pre>\nRequired. The parent resource where this principal access boundary policy\nwill be created. Only organizations are supported.\n\nFormat:\n`organizations/{organization_id}/locations/{location}`\n</pre>\n\n<code>\nstring parent = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }\n</code>\n\n@return The parent.",
     :setter-doc
       "<pre>\nRequired. The parent resource where this principal access boundary policy\nwill be created. Only organizations are supported.\n\nFormat:\n`organizations/{organization_id}/locations/{location}`\n</pre>\n\n<code>\nstring parent = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }\n</code>\n\n@param value The parent to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]
   [:principalAccessBoundaryPolicy
    {:getter-doc
       "<pre>\nRequired. The principal access boundary policy to create.\n</pre>\n\n<code>\n.google.iam.v3.PrincipalAccessBoundaryPolicy principal_access_boundary_policy = 3 [(.google.api.field_behavior) = REQUIRED];\n</code>\n\n@return The principalAccessBoundaryPolicy.",
     :setter-doc
       "<pre>\nRequired. The principal access boundary policy to create.\n</pre>\n\n<code>\n.google.iam.v3.PrincipalAccessBoundaryPolicy principal_access_boundary_policy = 3 [(.google.api.field_behavior) = REQUIRED];\n</code>"}
    :gcp.iam-policy.v3/PrincipalAccessBoundaryPolicy]
   [:principalAccessBoundaryPolicyId
    {:getter-doc
       "<pre>\nRequired. The ID to use for the principal access boundary policy, which\nwill become the final component of the principal access boundary policy's\nresource name.\n\nThis value must start with a lowercase letter followed by up to 62\nlowercase letters, numbers, hyphens, or dots. Pattern,\n/[a-z][a-z0-9-&#92;.]{2,62}/.\n</pre>\n\n<code>string principal_access_boundary_policy_id = 2 [(.google.api.field_behavior) = REQUIRED];\n</code>\n\n@return The principalAccessBoundaryPolicyId.",
     :setter-doc
       "<pre>\nRequired. The ID to use for the principal access boundary policy, which\nwill become the final component of the principal access boundary policy's\nresource name.\n\nThis value must start with a lowercase letter followed by up to 62\nlowercase letters, numbers, hyphens, or dots. Pattern,\n/[a-z][a-z0-9-&#92;.]{2,62}/.\n</pre>\n\n<code>\nstring principal_access_boundary_policy_id = 2 [(.google.api.field_behavior) = REQUIRED];\n</code>\n\n@param value The principalAccessBoundaryPolicyId to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]
   [:validateOnly
    {:optional true,
     :getter-doc
       "<pre>\nOptional. If set, validate the request and preview the creation, but do not\nactually post it.\n</pre>\n\n<code>bool validate_only = 4 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@return The validateOnly.",
     :setter-doc
       "<pre>\nOptional. If set, validate the request and preview the creation, but do not\nactually post it.\n</pre>\n\n<code>bool validate_only = 4 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@param value The validateOnly to set.\n@return This builder for chaining."}
    :boolean]])

(global/include-registry!
  "gcp.iam-policy.v3.CreatePrincipalAccessBoundaryPolicyRequest"
  {:gcp.iam-policy.v3/CreatePrincipalAccessBoundaryPolicyRequest schema})