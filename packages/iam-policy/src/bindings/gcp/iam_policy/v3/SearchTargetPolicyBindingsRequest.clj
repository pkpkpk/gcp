;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.iam-policy.v3.SearchTargetPolicyBindingsRequest
  {:doc
     "Request message for SearchTargetPolicyBindings method.\n\nProtobuf type `google.iam.v3.SearchTargetPolicyBindingsRequest`"
   :file-git-sha "9337a93a7e9f73494d23fbc2fae05df2d4318f11"
   :fqcn "com.google.iam.v3.SearchTargetPolicyBindingsRequest"
   :gcp.dev/certification
     {:base-seed 1798842873734
      :manifest "23744e6c-0ed2-592f-a9b5-253bcdf2896f"
      :passed-stages
        {:smoke 1798842873734 :standard 1798842873735 :stress 1798842873736}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:34:33.738737346Z"}}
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
      "Request message for SearchTargetPolicyBindings method.\n\nProtobuf type `google.iam.v3.SearchTargetPolicyBindingsRequest`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.iam-policy.v3/SearchTargetPolicyBindingsRequest}
   [:filter
    {:optional true,
     :doc
       "Optional. Filtering currently only supports the kind of policies to return,\nand must be in the format \"policy_kind={policy_kind}\".\n\nIf String is empty, bindings bound to all kinds of policies would be\nreturned.\n\nThe only supported values are the following:\n\n* \"policy_kind=PRINCIPAL_ACCESS_BOUNDARY\",\n* \"policy_kind=ACCESS\"\n\n`string filter = 6 [(.google.api.field_behavior) = OPTIONAL];`"}
    [:string {:min 1, :gen/max 1}]]
   [:pageSize
    {:optional true,
     :doc
       "Optional. The maximum number of policy bindings to return. The service may\nreturn fewer than this value.\n\nThe default value is 50. The maximum value is 1000.\n\n`int32 page_size = 2 [(.google.api.field_behavior) = OPTIONAL];`"}
    :i32]
   [:pageToken
    {:optional true,
     :doc
       "Optional. A page token, received from a previous\n`SearchTargetPolicyBindingsRequest` call. Provide this to retrieve the\nsubsequent page.\n\nWhen paginating, all other parameters provided to\n`SearchTargetPolicyBindingsRequest` must match the call that provided the\npage token.\n\n`string page_token = 3 [(.google.api.field_behavior) = OPTIONAL];`"}
    [:string {:min 1, :gen/max 1}]]
   [:parent
    {:doc
       "Required. The parent resource where this search will be performed. This\nshould be the nearest Resource Manager resource (project, folder, or\norganization) to the target.\n\nFormat:\n\n* `projects/{project_id}/locations/{location}`\n* `projects/{project_number}/locations/{location}`\n* `folders/{folder_id}/locations/{location}`\n* `organizations/{organization_id}/locations/{location}`\n\n`string parent = 5 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }`"}
    [:string {:min 1, :gen/max 1}]]
   [:target
    {:doc
       "Required. The target resource, which is bound to the policy in the binding.\n\nFormat:\n\n* `//iam.googleapis.com/locations/global/workforcePools/POOL_ID`\n* `//iam.googleapis.com/projects/PROJECT_NUMBER/locations/global/workloadIdentityPools/POOL_ID`\n* `//iam.googleapis.com/locations/global/workspace/WORKSPACE_ID`\n* `//cloudresourcemanager.googleapis.com/projects/{project_number}`\n* `//cloudresourcemanager.googleapis.com/folders/{folder_id}`\n* `//cloudresourcemanager.googleapis.com/organizations/{organization_id}`\n\n`string target = 1 [(.google.api.field_behavior) = REQUIRED];`"}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.iam-policy.v3.SearchTargetPolicyBindingsRequest"
                          {:gcp.iam-policy.v3/SearchTargetPolicyBindingsRequest
                             schema})