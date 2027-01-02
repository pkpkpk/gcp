;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.iam-policy.v3.SearchAccessPolicyBindingsRequest
  {:doc
     "Request message for SearchAccessPolicyBindings rpc.\n\nProtobuf type `google.iam.v3.SearchAccessPolicyBindingsRequest`"
   :file-git-sha "9337a93a7e9f73494d23fbc2fae05df2d4318f11"
   :fqcn "com.google.iam.v3.SearchAccessPolicyBindingsRequest"
   :gcp.dev/certification
     {:base-seed 1798842875607
      :manifest "23744e6c-0ed2-592f-a9b5-253bcdf2896f"
      :passed-stages
        {:smoke 1798842875607 :standard 1798842875608 :stress 1798842875609}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:34:35.611851191Z"}}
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
      "Request message for SearchAccessPolicyBindings rpc.\n\nProtobuf type `google.iam.v3.SearchAccessPolicyBindingsRequest`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.iam-policy.v3/SearchAccessPolicyBindingsRequest}
   [:name
    {:doc
       "Required. The name of the access policy.\nFormat:\n`organizations/{organization_id}/locations/{location}/accessPolicies/{access_policy_id}`\n`folders/{folder_id}/locations/{location}/accessPolicies/{access_policy_id}`\n`projects/{project_id}/locations/{location}/accessPolicies/{access_policy_id}`\n`projects/{project_number}/locations/{location}/accessPolicies/{access_policy_id}`\n\n`string name = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }`"}
    [:string {:min 1, :gen/max 1}]]
   [:pageSize
    {:optional true,
     :doc
       "Optional. The maximum number of policy bindings to return. The service may\nreturn fewer than this value.\n\nIf unspecified, at most 50 policy bindings will be returned.\nThe maximum value is 1000; values above 1000 will be coerced to 1000.\n\n`int32 page_size = 2 [(.google.api.field_behavior) = OPTIONAL];`"}
    :i32]
   [:pageToken
    {:optional true,
     :doc
       "Optional. A page token, received from a previous\n`SearchAccessPolicyBindingsRequest` call. Provide this to\nretrieve the subsequent page.\n\nWhen paginating, all other parameters provided to\n`SearchAccessPolicyBindingsRequest` must match the call\nthat provided the page token.\n\n`string page_token = 3 [(.google.api.field_behavior) = OPTIONAL];`"}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.iam-policy.v3.SearchAccessPolicyBindingsRequest"
                          {:gcp.iam-policy.v3/SearchAccessPolicyBindingsRequest
                             schema})