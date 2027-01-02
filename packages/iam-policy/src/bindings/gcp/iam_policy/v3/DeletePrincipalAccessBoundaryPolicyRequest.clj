;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.iam-policy.v3.DeletePrincipalAccessBoundaryPolicyRequest
  {:doc
     "Request message for DeletePrincipalAccessBoundaryPolicy method.\n\nProtobuf type `google.iam.v3.DeletePrincipalAccessBoundaryPolicyRequest`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.iam.v3.DeletePrincipalAccessBoundaryPolicyRequest"
   :gcp.dev/certification
     {:base-seed 1798842875031
      :manifest "23744e6c-0ed2-592f-a9b5-253bcdf2896f"
      :passed-stages
        {:smoke 1798842875031 :standard 1798842875032 :stress 1798842875033}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:34:35.036828010Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let not= some->> some? when])
  (:require [gcp.global :as global])
  (:import [com.google.iam.v3 DeletePrincipalAccessBoundaryPolicyRequest
            DeletePrincipalAccessBoundaryPolicyRequest$Builder]))

(declare from-edn to-edn)

(defn ^DeletePrincipalAccessBoundaryPolicyRequest from-edn
  [arg]
  (global/strict! :gcp.iam-policy.v3/DeletePrincipalAccessBoundaryPolicyRequest
                  arg
                  :from-edn)
  (let [builder (DeletePrincipalAccessBoundaryPolicyRequest/newBuilder)]
    (when (some? (get arg :etag)) (.setEtag builder (get arg :etag)))
    (when (some? (get arg :force)) (.setForce builder (get arg :force)))
    (when (some? (get arg :name)) (.setName builder (get arg :name)))
    (when (some? (get arg :validateOnly))
      (.setValidateOnly builder (get arg :validateOnly)))
    (.build builder)))

(defn to-edn
  [^DeletePrincipalAccessBoundaryPolicyRequest arg]
  (when arg
    (let [res (cond-> {:name (.getName arg)}
                (some->> (.getEtag arg)
                         (not= ""))
                  (assoc :etag (.getEtag arg))
                (.getForce arg) (assoc :force (.getForce arg))
                (.getValidateOnly arg) (assoc :validateOnly
                                         (.getValidateOnly arg)))]
      (global/strict!
        :gcp.iam-policy.v3/DeletePrincipalAccessBoundaryPolicyRequest
        res
        :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Request message for DeletePrincipalAccessBoundaryPolicy method.\n\nProtobuf type `google.iam.v3.DeletePrincipalAccessBoundaryPolicyRequest`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.iam-policy.v3/DeletePrincipalAccessBoundaryPolicyRequest}
   [:etag
    {:optional true,
     :doc
       "Optional. The etag of the principal access boundary policy.\nIf this is provided, it must match the server's etag.\n\n`string etag = 2 [(.google.api.field_behavior) = OPTIONAL];`"}
    [:string {:min 1, :gen/max 1}]]
   [:force
    {:optional true,
     :doc
       "Optional. If set to true, the request will force the deletion of the policy\neven if the policy is referenced in policy bindings.\n\n`bool force = 4 [(.google.api.field_behavior) = OPTIONAL];`"}
    :boolean]
   [:name
    {:doc
       "Required. The name of the principal access boundary policy to delete.\n\nFormat:\n`organizations/{organization_id}/locations/{location}/principalAccessBoundaryPolicies/{principal_access_boundary_policy_id}`\n\n`string name = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }`"}
    [:string {:min 1, :gen/max 1}]]
   [:validateOnly
    {:optional true,
     :doc
       "Optional. If set, validate the request and preview the deletion, but do not\nactually post it.\n\n`bool validate_only = 3 [(.google.api.field_behavior) = OPTIONAL];`"}
    :boolean]])

(global/include-registry!
  "gcp.iam-policy.v3.DeletePrincipalAccessBoundaryPolicyRequest"
  {:gcp.iam-policy.v3/DeletePrincipalAccessBoundaryPolicyRequest schema})