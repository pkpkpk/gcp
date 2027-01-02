;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.iam-policy.v3.CreatePrincipalAccessBoundaryPolicyRequest
  {:doc
     "Request message for CreatePrincipalAccessBoundaryPolicyRequest method.\n\nProtobuf type `google.iam.v3.CreatePrincipalAccessBoundaryPolicyRequest`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.iam.v3.CreatePrincipalAccessBoundaryPolicyRequest"
   :gcp.dev/certification
     {:base-seed 1798842874005
      :manifest "23744e6c-0ed2-592f-a9b5-253bcdf2896f"
      :passed-stages
        {:smoke 1798842874005 :standard 1798842874006 :stress 1798842874007}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:34:34.032831928Z"}}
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
      "Request message for CreatePrincipalAccessBoundaryPolicyRequest method.\n\nProtobuf type `google.iam.v3.CreatePrincipalAccessBoundaryPolicyRequest`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.iam-policy.v3/CreatePrincipalAccessBoundaryPolicyRequest}
   [:parent
    {:doc
       "Required. The parent resource where this principal access boundary policy\nwill be created. Only organizations are supported.\n\nFormat:\n`organizations/{organization_id}/locations/{location}`\n\n`string parent = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }`"}
    [:string {:min 1, :gen/max 1}]]
   [:principalAccessBoundaryPolicy
    {:doc
       "Required. The principal access boundary policy to create.\n\n`.google.iam.v3.PrincipalAccessBoundaryPolicy principal_access_boundary_policy = 3 [(.google.api.field_behavior) = REQUIRED];`"}
    :gcp.iam-policy.v3/PrincipalAccessBoundaryPolicy]
   [:principalAccessBoundaryPolicyId
    {:doc
       "Required. The ID to use for the principal access boundary policy, which\nwill become the final component of the principal access boundary policy's\nresource name.\n\nThis value must start with a lowercase letter followed by up to 62\nlowercase letters, numbers, hyphens, or dots. Pattern,\n/[a-z][a-z0-9-&#92;.]{2,62}/.\n\n`string principal_access_boundary_policy_id = 2 [(.google.api.field_behavior) = REQUIRED];`"}
    [:string {:min 1, :gen/max 1}]]
   [:validateOnly
    {:optional true,
     :doc
       "Optional. If set, validate the request and preview the creation, but do not\nactually post it.\n\n`bool validate_only = 4 [(.google.api.field_behavior) = OPTIONAL];`"}
    :boolean]])

(global/include-registry!
  "gcp.iam-policy.v3.CreatePrincipalAccessBoundaryPolicyRequest"
  {:gcp.iam-policy.v3/CreatePrincipalAccessBoundaryPolicyRequest schema})