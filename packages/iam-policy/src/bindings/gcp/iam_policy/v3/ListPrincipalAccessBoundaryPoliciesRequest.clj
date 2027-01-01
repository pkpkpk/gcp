;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.iam-policy.v3.ListPrincipalAccessBoundaryPoliciesRequest
  {:doc
     "<pre>\nRequest message for ListPrincipalAccessBoundaryPolicies method.\n</pre>\n\nProtobuf type {@code google.iam.v3.ListPrincipalAccessBoundaryPoliciesRequest}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.iam.v3.ListPrincipalAccessBoundaryPoliciesRequest"
   :gcp.dev/certification
     {:base-seed 1798637261218
      :manifest "23744e6c-0ed2-592f-a9b5-253bcdf2896f"
      :passed-stages
        {:smoke 1798637261218 :standard 1798637261219 :stress 1798637261220}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:41.221840579Z"}}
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
      "<pre>\nRequest message for ListPrincipalAccessBoundaryPolicies method.\n</pre>\n\nProtobuf type {@code google.iam.v3.ListPrincipalAccessBoundaryPoliciesRequest}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.iam-policy.v3/ListPrincipalAccessBoundaryPoliciesRequest}
   [:pageSize
    {:optional true,
     :getter-doc
       "<pre>\nOptional. The maximum number of principal access boundary policies to\nreturn. The service may return fewer than this value.\n\nIf unspecified, at most 50 principal access boundary policies will be\nreturned. The maximum value is 1000; values above 1000 will be coerced to\n1000.\n</pre>\n\n<code>int32 page_size = 2 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@return The pageSize.",
     :setter-doc
       "<pre>\nOptional. The maximum number of principal access boundary policies to\nreturn. The service may return fewer than this value.\n\nIf unspecified, at most 50 principal access boundary policies will be\nreturned. The maximum value is 1000; values above 1000 will be coerced to\n1000.\n</pre>\n\n<code>int32 page_size = 2 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@param value The pageSize to set.\n@return This builder for chaining."}
    :i32]
   [:pageToken
    {:optional true,
     :getter-doc
       "<pre>\nOptional. A page token, received from a previous\n`ListPrincipalAccessBoundaryPolicies` call. Provide this to retrieve the\nsubsequent page.\n\nWhen paginating, all other parameters provided to\n`ListPrincipalAccessBoundaryPolicies` must match the call that provided the\npage token.\n</pre>\n\n<code>string page_token = 3 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@return The pageToken.",
     :setter-doc
       "<pre>\nOptional. A page token, received from a previous\n`ListPrincipalAccessBoundaryPolicies` call. Provide this to retrieve the\nsubsequent page.\n\nWhen paginating, all other parameters provided to\n`ListPrincipalAccessBoundaryPolicies` must match the call that provided the\npage token.\n</pre>\n\n<code>string page_token = 3 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@param value The pageToken to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]
   [:parent
    {:getter-doc
       "<pre>\nRequired. The parent resource, which owns the collection of principal\naccess boundary policies.\n\nFormat:\n`organizations/{organization_id}/locations/{location}`\n</pre>\n\n<code>\nstring parent = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }\n</code>\n\n@return The parent.",
     :setter-doc
       "<pre>\nRequired. The parent resource, which owns the collection of principal\naccess boundary policies.\n\nFormat:\n`organizations/{organization_id}/locations/{location}`\n</pre>\n\n<code>\nstring parent = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }\n</code>\n\n@param value The parent to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry!
  "gcp.iam-policy.v3.ListPrincipalAccessBoundaryPoliciesRequest"
  {:gcp.iam-policy.v3/ListPrincipalAccessBoundaryPoliciesRequest schema})