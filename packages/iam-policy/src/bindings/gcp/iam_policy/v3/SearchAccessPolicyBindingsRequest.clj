;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.iam-policy.v3.SearchAccessPolicyBindingsRequest
  {:doc
     "<pre>\nRequest message for SearchAccessPolicyBindings rpc.\n</pre>\n\nProtobuf type {@code google.iam.v3.SearchAccessPolicyBindingsRequest}"
   :file-git-sha "9337a93a7e9f73494d23fbc2fae05df2d4318f11"
   :fqcn "com.google.iam.v3.SearchAccessPolicyBindingsRequest"
   :gcp.dev/certification
     {:base-seed 1798637262553
      :manifest "23744e6c-0ed2-592f-a9b5-253bcdf2896f"
      :passed-stages
        {:smoke 1798637262553 :standard 1798637262554 :stress 1798637262555}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:42.557030653Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get int let not= some->> some?
                   when])
  (:require [gcp.global :as global])
  (:import [com.google.iam.v3 SearchAccessPolicyBindingsRequest
            SearchAccessPolicyBindingsRequest$Builder]))

(declare from-edn to-edn)

(defn ^SearchAccessPolicyBindingsRequest from-edn
  [arg]
  (global/strict! :gcp.iam-policy.v3/SearchAccessPolicyBindingsRequest
                  arg
                  :from-edn)
  (let [builder (SearchAccessPolicyBindingsRequest/newBuilder)]
    (when (some? (get arg :name)) (.setName builder (get arg :name)))
    (when (some? (get arg :pageSize))
      (.setPageSize builder (int (get arg :pageSize))))
    (when (some? (get arg :pageToken))
      (.setPageToken builder (get arg :pageToken)))
    (.build builder)))

(defn to-edn
  [^SearchAccessPolicyBindingsRequest arg]
  (when arg
    (let [res (cond-> {:name (.getName arg)}
                (.getPageSize arg) (assoc :pageSize (.getPageSize arg))
                (some->> (.getPageToken arg)
                         (not= ""))
                  (assoc :pageToken (.getPageToken arg)))]
      (global/strict! :gcp.iam-policy.v3/SearchAccessPolicyBindingsRequest
                      res
                      :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nRequest message for SearchAccessPolicyBindings rpc.\n</pre>\n\nProtobuf type {@code google.iam.v3.SearchAccessPolicyBindingsRequest}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.iam-policy.v3/SearchAccessPolicyBindingsRequest}
   [:name
    {:getter-doc
       "<pre>\nRequired. The name of the access policy.\nFormat:\n`organizations/{organization_id}/locations/{location}/accessPolicies/{access_policy_id}`\n`folders/{folder_id}/locations/{location}/accessPolicies/{access_policy_id}`\n`projects/{project_id}/locations/{location}/accessPolicies/{access_policy_id}`\n`projects/{project_number}/locations/{location}/accessPolicies/{access_policy_id}`\n</pre>\n\n<code>\nstring name = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }\n</code>\n\n@return The name.",
     :setter-doc
       "<pre>\nRequired. The name of the access policy.\nFormat:\n`organizations/{organization_id}/locations/{location}/accessPolicies/{access_policy_id}`\n`folders/{folder_id}/locations/{location}/accessPolicies/{access_policy_id}`\n`projects/{project_id}/locations/{location}/accessPolicies/{access_policy_id}`\n`projects/{project_number}/locations/{location}/accessPolicies/{access_policy_id}`\n</pre>\n\n<code>\nstring name = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }\n</code>\n\n@param value The name to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]
   [:pageSize
    {:optional true,
     :getter-doc
       "<pre>\nOptional. The maximum number of policy bindings to return. The service may\nreturn fewer than this value.\n\nIf unspecified, at most 50 policy bindings will be returned.\nThe maximum value is 1000; values above 1000 will be coerced to 1000.\n</pre>\n\n<code>int32 page_size = 2 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@return The pageSize.",
     :setter-doc
       "<pre>\nOptional. The maximum number of policy bindings to return. The service may\nreturn fewer than this value.\n\nIf unspecified, at most 50 policy bindings will be returned.\nThe maximum value is 1000; values above 1000 will be coerced to 1000.\n</pre>\n\n<code>int32 page_size = 2 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@param value The pageSize to set.\n@return This builder for chaining."}
    :i32]
   [:pageToken
    {:optional true,
     :getter-doc
       "<pre>\nOptional. A page token, received from a previous\n`SearchAccessPolicyBindingsRequest` call. Provide this to\nretrieve the subsequent page.\n\nWhen paginating, all other parameters provided to\n`SearchAccessPolicyBindingsRequest` must match the call\nthat provided the page token.\n</pre>\n\n<code>string page_token = 3 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@return The pageToken.",
     :setter-doc
       "<pre>\nOptional. A page token, received from a previous\n`SearchAccessPolicyBindingsRequest` call. Provide this to\nretrieve the subsequent page.\n\nWhen paginating, all other parameters provided to\n`SearchAccessPolicyBindingsRequest` must match the call\nthat provided the page token.\n</pre>\n\n<code>string page_token = 3 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@param value The pageToken to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.iam-policy.v3.SearchAccessPolicyBindingsRequest"
                          {:gcp.iam-policy.v3/SearchAccessPolicyBindingsRequest
                             schema})