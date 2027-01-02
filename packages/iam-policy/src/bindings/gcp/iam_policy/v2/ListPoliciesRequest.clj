;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.iam-policy.v2.ListPoliciesRequest
  {:doc
     "Request message for `ListPolicies`.\n\nProtobuf type `google.iam.v2.ListPoliciesRequest`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.iam.v2.ListPoliciesRequest"
   :gcp.dev/certification
     {:base-seed 1798842875573
      :manifest "23744e6c-0ed2-592f-a9b5-253bcdf2896f"
      :passed-stages
        {:smoke 1798842875573 :standard 1798842875574 :stress 1798842875575}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:34:35.576755248Z"}}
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
      "Request message for `ListPolicies`.\n\nProtobuf type `google.iam.v2.ListPoliciesRequest`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.iam-policy.v2/ListPoliciesRequest}
   [:pageSize
    {:optional true,
     :doc
       "The maximum number of policies to return. IAM ignores this value and uses\nthe value 1000.\n\n`int32 page_size = 2;`"}
    :i32]
   [:pageToken
    {:optional true,
     :doc
       "A page token received in a [ListPoliciesResponse][google.iam.v2.ListPoliciesResponse]. Provide this token to\nretrieve the next page.\n\n`string page_token = 3;`"}
    [:string {:min 1, :gen/max 1}]]
   [:parent
    {:doc
       "Required. The resource that the policy is attached to, along with the kind of policy\nto list. Format:\n`policies/{attachment_point}/denypolicies`\n\nThe attachment point is identified by its URL-encoded full resource name,\nwhich means that the forward-slash character, `/`, must be written as\n`%2F`. For example,\n`policies/cloudresourcemanager.googleapis.com%2Fprojects%2Fmy-project/denypolicies`.\n\nFor organizations and folders, use the numeric ID in the full resource\nname. For projects, you can use the alphanumeric or the numeric ID.\n\n`string parent = 1 [(.google.api.field_behavior) = REQUIRED];`"}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.iam-policy.v2.ListPoliciesRequest"
                          {:gcp.iam-policy.v2/ListPoliciesRequest schema})