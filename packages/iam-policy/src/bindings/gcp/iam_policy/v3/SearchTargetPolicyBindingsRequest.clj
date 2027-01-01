;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.iam-policy.v3.SearchTargetPolicyBindingsRequest
  {:doc
     "<pre>\nRequest message for SearchTargetPolicyBindings method.\n</pre>\n\nProtobuf type {@code google.iam.v3.SearchTargetPolicyBindingsRequest}"
   :file-git-sha "9337a93a7e9f73494d23fbc2fae05df2d4318f11"
   :fqcn "com.google.iam.v3.SearchTargetPolicyBindingsRequest"
   :gcp.dev/certification
     {:base-seed 1798637260888
      :manifest "23744e6c-0ed2-592f-a9b5-253bcdf2896f"
      :passed-stages
        {:smoke 1798637260888 :standard 1798637260889 :stress 1798637260890}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:40.892631193Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get int let not= some->> some?
                   when])
  (:require [gcp.global :as global])
  (:import [com.google.iam.v3 SearchTargetPolicyBindingsRequest
            SearchTargetPolicyBindingsRequest$Builder]))

(declare from-edn to-edn)

(defn ^SearchTargetPolicyBindingsRequest from-edn
  [arg]
  (global/strict! :gcp.iam-policy.v3/SearchTargetPolicyBindingsRequest
                  arg
                  :from-edn)
  (let [builder (SearchTargetPolicyBindingsRequest/newBuilder)]
    (when (some? (get arg :filter)) (.setFilter builder (get arg :filter)))
    (when (some? (get arg :pageSize))
      (.setPageSize builder (int (get arg :pageSize))))
    (when (some? (get arg :pageToken))
      (.setPageToken builder (get arg :pageToken)))
    (when (some? (get arg :parent)) (.setParent builder (get arg :parent)))
    (when (some? (get arg :target)) (.setTarget builder (get arg :target)))
    (.build builder)))

(defn to-edn
  [^SearchTargetPolicyBindingsRequest arg]
  (when arg
    (let [res (cond-> {:parent (.getParent arg), :target (.getTarget arg)}
                (some->> (.getFilter arg)
                         (not= ""))
                  (assoc :filter (.getFilter arg))
                (.getPageSize arg) (assoc :pageSize (.getPageSize arg))
                (some->> (.getPageToken arg)
                         (not= ""))
                  (assoc :pageToken (.getPageToken arg)))]
      (global/strict! :gcp.iam-policy.v3/SearchTargetPolicyBindingsRequest
                      res
                      :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nRequest message for SearchTargetPolicyBindings method.\n</pre>\n\nProtobuf type {@code google.iam.v3.SearchTargetPolicyBindingsRequest}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.iam-policy.v3/SearchTargetPolicyBindingsRequest}
   [:filter
    {:optional true,
     :getter-doc
       "<pre>\nOptional. Filtering currently only supports the kind of policies to return,\nand must be in the format \"policy_kind={policy_kind}\".\n\nIf String is empty, bindings bound to all kinds of policies would be\nreturned.\n\nThe only supported values are the following:\n\n* \"policy_kind=PRINCIPAL_ACCESS_BOUNDARY\",\n* \"policy_kind=ACCESS\"\n</pre>\n\n<code>string filter = 6 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@return The filter.",
     :setter-doc
       "<pre>\nOptional. Filtering currently only supports the kind of policies to return,\nand must be in the format \"policy_kind={policy_kind}\".\n\nIf String is empty, bindings bound to all kinds of policies would be\nreturned.\n\nThe only supported values are the following:\n\n* \"policy_kind=PRINCIPAL_ACCESS_BOUNDARY\",\n* \"policy_kind=ACCESS\"\n</pre>\n\n<code>string filter = 6 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@param value The filter to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]
   [:pageSize
    {:optional true,
     :getter-doc
       "<pre>\nOptional. The maximum number of policy bindings to return. The service may\nreturn fewer than this value.\n\nThe default value is 50. The maximum value is 1000.\n</pre>\n\n<code>int32 page_size = 2 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@return The pageSize.",
     :setter-doc
       "<pre>\nOptional. The maximum number of policy bindings to return. The service may\nreturn fewer than this value.\n\nThe default value is 50. The maximum value is 1000.\n</pre>\n\n<code>int32 page_size = 2 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@param value The pageSize to set.\n@return This builder for chaining."}
    :i32]
   [:pageToken
    {:optional true,
     :getter-doc
       "<pre>\nOptional. A page token, received from a previous\n`SearchTargetPolicyBindingsRequest` call. Provide this to retrieve the\nsubsequent page.\n\nWhen paginating, all other parameters provided to\n`SearchTargetPolicyBindingsRequest` must match the call that provided the\npage token.\n</pre>\n\n<code>string page_token = 3 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@return The pageToken.",
     :setter-doc
       "<pre>\nOptional. A page token, received from a previous\n`SearchTargetPolicyBindingsRequest` call. Provide this to retrieve the\nsubsequent page.\n\nWhen paginating, all other parameters provided to\n`SearchTargetPolicyBindingsRequest` must match the call that provided the\npage token.\n</pre>\n\n<code>string page_token = 3 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@param value The pageToken to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]
   [:parent
    {:getter-doc
       "<pre>\nRequired. The parent resource where this search will be performed. This\nshould be the nearest Resource Manager resource (project, folder, or\norganization) to the target.\n\nFormat:\n\n* `projects/{project_id}/locations/{location}`\n* `projects/{project_number}/locations/{location}`\n* `folders/{folder_id}/locations/{location}`\n* `organizations/{organization_id}/locations/{location}`\n</pre>\n\n<code>\nstring parent = 5 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }\n</code>\n\n@return The parent.",
     :setter-doc
       "<pre>\nRequired. The parent resource where this search will be performed. This\nshould be the nearest Resource Manager resource (project, folder, or\norganization) to the target.\n\nFormat:\n\n* `projects/{project_id}/locations/{location}`\n* `projects/{project_number}/locations/{location}`\n* `folders/{folder_id}/locations/{location}`\n* `organizations/{organization_id}/locations/{location}`\n</pre>\n\n<code>\nstring parent = 5 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }\n</code>\n\n@param value The parent to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]
   [:target
    {:getter-doc
       "<pre>\nRequired. The target resource, which is bound to the policy in the binding.\n\nFormat:\n\n* `//iam.googleapis.com/locations/global/workforcePools/POOL_ID`\n* `//iam.googleapis.com/projects/PROJECT_NUMBER/locations/global/workloadIdentityPools/POOL_ID`\n* `//iam.googleapis.com/locations/global/workspace/WORKSPACE_ID`\n* `//cloudresourcemanager.googleapis.com/projects/{project_number}`\n* `//cloudresourcemanager.googleapis.com/folders/{folder_id}`\n* `//cloudresourcemanager.googleapis.com/organizations/{organization_id}`\n</pre>\n\n<code>string target = 1 [(.google.api.field_behavior) = REQUIRED];</code>\n\n@return The target.",
     :setter-doc
       "<pre>\nRequired. The target resource, which is bound to the policy in the binding.\n\nFormat:\n\n* `//iam.googleapis.com/locations/global/workforcePools/POOL_ID`\n* `//iam.googleapis.com/projects/PROJECT_NUMBER/locations/global/workloadIdentityPools/POOL_ID`\n* `//iam.googleapis.com/locations/global/workspace/WORKSPACE_ID`\n* `//cloudresourcemanager.googleapis.com/projects/{project_number}`\n* `//cloudresourcemanager.googleapis.com/folders/{folder_id}`\n* `//cloudresourcemanager.googleapis.com/organizations/{organization_id}`\n</pre>\n\n<code>string target = 1 [(.google.api.field_behavior) = REQUIRED];</code>\n\n@param value The target to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.iam-policy.v3.SearchTargetPolicyBindingsRequest"
                          {:gcp.iam-policy.v3/SearchTargetPolicyBindingsRequest
                             schema})