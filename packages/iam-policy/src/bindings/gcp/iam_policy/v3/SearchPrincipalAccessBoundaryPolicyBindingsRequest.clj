;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.iam-policy.v3.SearchPrincipalAccessBoundaryPolicyBindingsRequest
  {:doc
     "<pre>\nRequest message for SearchPrincipalAccessBoundaryPolicyBindings rpc.\n</pre>\n\nProtobuf type {@code google.iam.v3.SearchPrincipalAccessBoundaryPolicyBindingsRequest}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.iam.v3.SearchPrincipalAccessBoundaryPolicyBindingsRequest"
   :gcp.dev/certification
     {:base-seed 1798637262019
      :manifest "23744e6c-0ed2-592f-a9b5-253bcdf2896f"
      :passed-stages
        {:smoke 1798637262019 :standard 1798637262020 :stress 1798637262021}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:42.023022966Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get int let not= some->> some?
                   when])
  (:require [gcp.global :as global])
  (:import [com.google.iam.v3 SearchPrincipalAccessBoundaryPolicyBindingsRequest
            SearchPrincipalAccessBoundaryPolicyBindingsRequest$Builder]))

(declare from-edn to-edn)

(defn ^SearchPrincipalAccessBoundaryPolicyBindingsRequest from-edn
  [arg]
  (global/strict!
    :gcp.iam-policy.v3/SearchPrincipalAccessBoundaryPolicyBindingsRequest
    arg
    :from-edn)
  (let [builder (SearchPrincipalAccessBoundaryPolicyBindingsRequest/newBuilder)]
    (when (some? (get arg :name)) (.setName builder (get arg :name)))
    (when (some? (get arg :pageSize))
      (.setPageSize builder (int (get arg :pageSize))))
    (when (some? (get arg :pageToken))
      (.setPageToken builder (get arg :pageToken)))
    (.build builder)))

(defn to-edn
  [^SearchPrincipalAccessBoundaryPolicyBindingsRequest arg]
  (when arg
    (let [res (cond-> {:name (.getName arg)}
                (.getPageSize arg) (assoc :pageSize (.getPageSize arg))
                (some->> (.getPageToken arg)
                         (not= ""))
                  (assoc :pageToken (.getPageToken arg)))]
      (global/strict!
        :gcp.iam-policy.v3/SearchPrincipalAccessBoundaryPolicyBindingsRequest
        res
        :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nRequest message for SearchPrincipalAccessBoundaryPolicyBindings rpc.\n</pre>\n\nProtobuf type {@code google.iam.v3.SearchPrincipalAccessBoundaryPolicyBindingsRequest}",
    :gcp/category :protobuf-message,
    :gcp/key
      :gcp.iam-policy.v3/SearchPrincipalAccessBoundaryPolicyBindingsRequest}
   [:name
    {:getter-doc
       "<pre>\nRequired. The name of the principal access boundary policy.\nFormat:\n`organizations/{organization_id}/locations/{location}/principalAccessBoundaryPolicies/{principal_access_boundary_policy_id}`\n</pre>\n\n<code>\nstring name = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }\n</code>\n\n@return The name.",
     :setter-doc
       "<pre>\nRequired. The name of the principal access boundary policy.\nFormat:\n`organizations/{organization_id}/locations/{location}/principalAccessBoundaryPolicies/{principal_access_boundary_policy_id}`\n</pre>\n\n<code>\nstring name = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }\n</code>\n\n@param value The name to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]
   [:pageSize
    {:optional true,
     :getter-doc
       "<pre>\nOptional. The maximum number of policy bindings to return. The service may\nreturn fewer than this value.\n\nIf unspecified, at most 50 policy bindings will be returned.\nThe maximum value is 1000; values above 1000 will be coerced to 1000.\n</pre>\n\n<code>int32 page_size = 3 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@return The pageSize.",
     :setter-doc
       "<pre>\nOptional. The maximum number of policy bindings to return. The service may\nreturn fewer than this value.\n\nIf unspecified, at most 50 policy bindings will be returned.\nThe maximum value is 1000; values above 1000 will be coerced to 1000.\n</pre>\n\n<code>int32 page_size = 3 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@param value The pageSize to set.\n@return This builder for chaining."}
    :i32]
   [:pageToken
    {:optional true,
     :getter-doc
       "<pre>\nOptional. A page token, received from a previous\n`SearchPrincipalAccessBoundaryPolicyBindingsRequest` call. Provide this to\nretrieve the subsequent page.\n\nWhen paginating, all other parameters provided to\n`SearchPrincipalAccessBoundaryPolicyBindingsRequest` must match the call\nthat provided the page token.\n</pre>\n\n<code>string page_token = 4 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@return The pageToken.",
     :setter-doc
       "<pre>\nOptional. A page token, received from a previous\n`SearchPrincipalAccessBoundaryPolicyBindingsRequest` call. Provide this to\nretrieve the subsequent page.\n\nWhen paginating, all other parameters provided to\n`SearchPrincipalAccessBoundaryPolicyBindingsRequest` must match the call\nthat provided the page token.\n</pre>\n\n<code>string page_token = 4 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@param value The pageToken to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry!
  "gcp.iam-policy.v3.SearchPrincipalAccessBoundaryPolicyBindingsRequest"
  {:gcp.iam-policy.v3/SearchPrincipalAccessBoundaryPolicyBindingsRequest
     schema})