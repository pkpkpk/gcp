;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.iam-policy.v3.ListPrincipalAccessBoundaryPoliciesRequest
  {:doc
     "Request message for ListPrincipalAccessBoundaryPolicies method.\n\nProtobuf type `google.iam.v3.ListPrincipalAccessBoundaryPoliciesRequest`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.iam.v3.ListPrincipalAccessBoundaryPoliciesRequest"
   :gcp.dev/certification
     {:base-seed 1798842874143
      :manifest "23744e6c-0ed2-592f-a9b5-253bcdf2896f"
      :passed-stages
        {:smoke 1798842874143 :standard 1798842874144 :stress 1798842874145}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:34:34.147313418Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get int let not= some->> some?
                   when])
  (:require [gcp.global :as global])
  (:import [com.google.iam.v3 ListPrincipalAccessBoundaryPoliciesRequest
            ListPrincipalAccessBoundaryPoliciesRequest$Builder]))

(declare from-edn to-edn)

(defn ^ListPrincipalAccessBoundaryPoliciesRequest from-edn
  [arg]
  (global/strict! :gcp.iam-policy.v3/ListPrincipalAccessBoundaryPoliciesRequest
                  arg
                  :from-edn)
  (let [builder (ListPrincipalAccessBoundaryPoliciesRequest/newBuilder)]
    (when (some? (get arg :pageSize))
      (.setPageSize builder (int (get arg :pageSize))))
    (when (some? (get arg :pageToken))
      (.setPageToken builder (get arg :pageToken)))
    (when (some? (get arg :parent)) (.setParent builder (get arg :parent)))
    (.build builder)))

(defn to-edn
  [^ListPrincipalAccessBoundaryPoliciesRequest arg]
  (when arg
    (let [res (cond-> {:parent (.getParent arg)}
                (.getPageSize arg) (assoc :pageSize (.getPageSize arg))
                (some->> (.getPageToken arg)
                         (not= ""))
                  (assoc :pageToken (.getPageToken arg)))]
      (global/strict!
        :gcp.iam-policy.v3/ListPrincipalAccessBoundaryPoliciesRequest
        res
        :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Request message for ListPrincipalAccessBoundaryPolicies method.\n\nProtobuf type `google.iam.v3.ListPrincipalAccessBoundaryPoliciesRequest`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.iam-policy.v3/ListPrincipalAccessBoundaryPoliciesRequest}
   [:pageSize
    {:optional true,
     :doc
       "Optional. The maximum number of principal access boundary policies to\nreturn. The service may return fewer than this value.\n\nIf unspecified, at most 50 principal access boundary policies will be\nreturned. The maximum value is 1000; values above 1000 will be coerced to\n1000.\n\n`int32 page_size = 2 [(.google.api.field_behavior) = OPTIONAL];`"}
    :i32]
   [:pageToken
    {:optional true,
     :doc
       "Optional. A page token, received from a previous\n`ListPrincipalAccessBoundaryPolicies` call. Provide this to retrieve the\nsubsequent page.\n\nWhen paginating, all other parameters provided to\n`ListPrincipalAccessBoundaryPolicies` must match the call that provided the\npage token.\n\n`string page_token = 3 [(.google.api.field_behavior) = OPTIONAL];`"}
    [:string {:min 1, :gen/max 1}]]
   [:parent
    {:doc
       "Required. The parent resource, which owns the collection of principal\naccess boundary policies.\n\nFormat:\n`organizations/{organization_id}/locations/{location}`\n\n`string parent = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }`"}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry!
  "gcp.iam-policy.v3.ListPrincipalAccessBoundaryPoliciesRequest"
  {:gcp.iam-policy.v3/ListPrincipalAccessBoundaryPoliciesRequest schema})