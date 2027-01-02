;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.iam-policy.v3.ListAccessPoliciesRequest
  {:doc
     "Request message for ListAccessPolicies method.\n\nProtobuf type `google.iam.v3.ListAccessPoliciesRequest`"
   :file-git-sha "9337a93a7e9f73494d23fbc2fae05df2d4318f11"
   :fqcn "com.google.iam.v3.ListAccessPoliciesRequest"
   :gcp.dev/certification
     {:base-seed 1798842874723
      :manifest "23744e6c-0ed2-592f-a9b5-253bcdf2896f"
      :passed-stages
        {:smoke 1798842874723 :standard 1798842874724 :stress 1798842874725}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:34:34.728960570Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get int let not= some->> some?
                   when])
  (:require [gcp.global :as global])
  (:import [com.google.iam.v3 ListAccessPoliciesRequest
            ListAccessPoliciesRequest$Builder]))

(declare from-edn to-edn)

(defn ^ListAccessPoliciesRequest from-edn
  [arg]
  (global/strict! :gcp.iam-policy.v3/ListAccessPoliciesRequest arg :from-edn)
  (let [builder (ListAccessPoliciesRequest/newBuilder)]
    (when (some? (get arg :pageSize))
      (.setPageSize builder (int (get arg :pageSize))))
    (when (some? (get arg :pageToken))
      (.setPageToken builder (get arg :pageToken)))
    (when (some? (get arg :parent)) (.setParent builder (get arg :parent)))
    (.build builder)))

(defn to-edn
  [^ListAccessPoliciesRequest arg]
  (when arg
    (let [res (cond-> {:parent (.getParent arg)}
                (.getPageSize arg) (assoc :pageSize (.getPageSize arg))
                (some->> (.getPageToken arg)
                         (not= ""))
                  (assoc :pageToken (.getPageToken arg)))]
      (global/strict! :gcp.iam-policy.v3/ListAccessPoliciesRequest res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Request message for ListAccessPolicies method.\n\nProtobuf type `google.iam.v3.ListAccessPoliciesRequest`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.iam-policy.v3/ListAccessPoliciesRequest}
   [:pageSize
    {:optional true,
     :doc
       "Optional. The maximum number of access policies to return. The\nservice may return fewer than this value.\n\nIf unspecified, at most 50 access policies will be returned. Valid value\nranges from 1 to 1000; values above 1000 will be coerced to 1000.\n\n`int32 page_size = 2 [(.google.api.field_behavior) = OPTIONAL];`"}
    :i32]
   [:pageToken
    {:optional true,
     :doc
       "Optional. A page token, received from a previous\n`ListAccessPolicies` call. Provide this to retrieve the\nsubsequent page.\n\nWhen paginating, all other parameters provided to\n`ListAccessPolicies` must match the call that provided the\npage token.\n\n`string page_token = 3 [(.google.api.field_behavior) = OPTIONAL];`"}
    [:string {:min 1, :gen/max 1}]]
   [:parent
    {:doc
       "Required. The parent resource, which owns the collection of access policy\nresources.\n\nFormat:\n`projects/{project_id}/locations/{location}`\n`projects/{project_number}/locations/{location}`\n`folders/{folder_id}/locations/{location}`\n`organizations/{organization_id}/locations/{location}`\n\n`string parent = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }`"}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.iam-policy.v3.ListAccessPoliciesRequest"
                          {:gcp.iam-policy.v3/ListAccessPoliciesRequest schema})