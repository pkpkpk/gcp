;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.iam-policy.v3.DeletePrincipalAccessBoundaryPolicyRequest
  {:doc
     "<pre>\nRequest message for DeletePrincipalAccessBoundaryPolicy method.\n</pre>\n\nProtobuf type {@code google.iam.v3.DeletePrincipalAccessBoundaryPolicyRequest}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.iam.v3.DeletePrincipalAccessBoundaryPolicyRequest"
   :gcp.dev/certification
     {:base-seed 1798113800261
      :manifest "23744e6c-0ed2-592f-a9b5-253bcdf2896f"
      :passed-stages
        {:smoke 1798113800261 :standard 1798113800262 :stress 1798113800263}
      :protocol-hash
        "78709c4e0145804af9cdad2d3bab72375b09d5675cfabe9f0fde9c14781897b7"
      :timestamp "2026-12-24T12:03:21.122548429Z"}}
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
  {:post [(global/strict!
            :gcp.iam-policy.v3/DeletePrincipalAccessBoundaryPolicyRequest
            %
            :to-edn)]}
  (when arg
    (cond-> {:name (.getName arg)}
      (some->> (.getEtag arg)
               (not= ""))
        (assoc :etag (.getEtag arg))
      (.getForce arg) (assoc :force (.getForce arg))
      (.getValidateOnly arg) (assoc :validateOnly (.getValidateOnly arg)))))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nRequest message for DeletePrincipalAccessBoundaryPolicy method.\n</pre>\n\nProtobuf type {@code google.iam.v3.DeletePrincipalAccessBoundaryPolicyRequest}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.iam-policy.v3/DeletePrincipalAccessBoundaryPolicyRequest}
   [:etag
    {:optional true,
     :getter-doc
       "<pre>\nOptional. The etag of the principal access boundary policy.\nIf this is provided, it must match the server's etag.\n</pre>\n\n<code>string etag = 2 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@return The etag.",
     :setter-doc
       "<pre>\nOptional. The etag of the principal access boundary policy.\nIf this is provided, it must match the server's etag.\n</pre>\n\n<code>string etag = 2 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@param value The etag to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]
   [:force
    {:optional true,
     :getter-doc
       "<pre>\nOptional. If set to true, the request will force the deletion of the policy\neven if the policy is referenced in policy bindings.\n</pre>\n\n<code>bool force = 4 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@return The force.",
     :setter-doc
       "<pre>\nOptional. If set to true, the request will force the deletion of the policy\neven if the policy is referenced in policy bindings.\n</pre>\n\n<code>bool force = 4 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@param value The force to set.\n@return This builder for chaining."}
    :boolean]
   [:name
    {:getter-doc
       "<pre>\nRequired. The name of the principal access boundary policy to delete.\n\nFormat:\n`organizations/{organization_id}/locations/{location}/principalAccessBoundaryPolicies/{principal_access_boundary_policy_id}`\n</pre>\n\n<code>\nstring name = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }\n</code>\n\n@return The name.",
     :setter-doc
       "<pre>\nRequired. The name of the principal access boundary policy to delete.\n\nFormat:\n`organizations/{organization_id}/locations/{location}/principalAccessBoundaryPolicies/{principal_access_boundary_policy_id}`\n</pre>\n\n<code>\nstring name = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }\n</code>\n\n@param value The name to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]
   [:validateOnly
    {:optional true,
     :getter-doc
       "<pre>\nOptional. If set, validate the request and preview the deletion, but do not\nactually post it.\n</pre>\n\n<code>bool validate_only = 3 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@return The validateOnly.",
     :setter-doc
       "<pre>\nOptional. If set, validate the request and preview the deletion, but do not\nactually post it.\n</pre>\n\n<code>bool validate_only = 3 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@param value The validateOnly to set.\n@return This builder for chaining."}
    :boolean]])

(global/include-registry!
  "gcp.iam-policy.v3.DeletePrincipalAccessBoundaryPolicyRequest"
  {:gcp.iam-policy.v3/DeletePrincipalAccessBoundaryPolicyRequest schema})