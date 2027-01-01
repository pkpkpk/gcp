;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.iam-policy.v2.ListPoliciesRequest
  {:doc
     "<pre>\nRequest message for `ListPolicies`.\n</pre>\n\nProtobuf type {@code google.iam.v2.ListPoliciesRequest}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.iam.v2.ListPoliciesRequest"
   :gcp.dev/certification
     {:base-seed 1798637262524
      :manifest "23744e6c-0ed2-592f-a9b5-253bcdf2896f"
      :passed-stages
        {:smoke 1798637262524 :standard 1798637262525 :stress 1798637262526}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:42.528200933Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get int let not= some->> some?
                   when])
  (:require [gcp.global :as global])
  (:import [com.google.iam.v2 ListPoliciesRequest ListPoliciesRequest$Builder]))

(declare from-edn to-edn)

(defn ^ListPoliciesRequest from-edn
  [arg]
  (global/strict! :gcp.iam-policy.v2/ListPoliciesRequest arg :from-edn)
  (let [builder (ListPoliciesRequest/newBuilder)]
    (when (some? (get arg :pageSize))
      (.setPageSize builder (int (get arg :pageSize))))
    (when (some? (get arg :pageToken))
      (.setPageToken builder (get arg :pageToken)))
    (when (some? (get arg :parent)) (.setParent builder (get arg :parent)))
    (.build builder)))

(defn to-edn
  [^ListPoliciesRequest arg]
  (when arg
    (let [res (cond-> {:parent (.getParent arg)}
                (.getPageSize arg) (assoc :pageSize (.getPageSize arg))
                (some->> (.getPageToken arg)
                         (not= ""))
                  (assoc :pageToken (.getPageToken arg)))]
      (global/strict! :gcp.iam-policy.v2/ListPoliciesRequest res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nRequest message for `ListPolicies`.\n</pre>\n\nProtobuf type {@code google.iam.v2.ListPoliciesRequest}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.iam-policy.v2/ListPoliciesRequest}
   [:pageSize
    {:optional true,
     :getter-doc
       "<pre>\nThe maximum number of policies to return. IAM ignores this value and uses\nthe value 1000.\n</pre>\n\n<code>int32 page_size = 2;</code>\n\n@return The pageSize.",
     :setter-doc
       "<pre>\nThe maximum number of policies to return. IAM ignores this value and uses\nthe value 1000.\n</pre>\n\n<code>int32 page_size = 2;</code>\n\n@param value The pageSize to set.\n@return This builder for chaining."}
    :i32]
   [:pageToken
    {:optional true,
     :getter-doc
       "<pre>\nA page token received in a [ListPoliciesResponse][google.iam.v2.ListPoliciesResponse]. Provide this token to\nretrieve the next page.\n</pre>\n\n<code>string page_token = 3;</code>\n\n@return The pageToken.",
     :setter-doc
       "<pre>\nA page token received in a [ListPoliciesResponse][google.iam.v2.ListPoliciesResponse]. Provide this token to\nretrieve the next page.\n</pre>\n\n<code>string page_token = 3;</code>\n\n@param value The pageToken to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]
   [:parent
    {:getter-doc
       "<pre>\nRequired. The resource that the policy is attached to, along with the kind of policy\nto list. Format:\n`policies/{attachment_point}/denypolicies`\n\n\nThe attachment point is identified by its URL-encoded full resource name,\nwhich means that the forward-slash character, `/`, must be written as\n`%2F`. For example,\n`policies/cloudresourcemanager.googleapis.com%2Fprojects%2Fmy-project/denypolicies`.\n\nFor organizations and folders, use the numeric ID in the full resource\nname. For projects, you can use the alphanumeric or the numeric ID.\n</pre>\n\n<code>string parent = 1 [(.google.api.field_behavior) = REQUIRED];</code>\n\n@return The parent.",
     :setter-doc
       "<pre>\nRequired. The resource that the policy is attached to, along with the kind of policy\nto list. Format:\n`policies/{attachment_point}/denypolicies`\n\n\nThe attachment point is identified by its URL-encoded full resource name,\nwhich means that the forward-slash character, `/`, must be written as\n`%2F`. For example,\n`policies/cloudresourcemanager.googleapis.com%2Fprojects%2Fmy-project/denypolicies`.\n\nFor organizations and folders, use the numeric ID in the full resource\nname. For projects, you can use the alphanumeric or the numeric ID.\n</pre>\n\n<code>string parent = 1 [(.google.api.field_behavior) = REQUIRED];</code>\n\n@param value The parent to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.iam-policy.v2.ListPoliciesRequest"
                          {:gcp.iam-policy.v2/ListPoliciesRequest schema})