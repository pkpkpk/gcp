;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.iam-admin.v1.ListServiceAccountsRequest
  {:doc
     "<pre>\nThe service account list request.\n</pre>\n\nProtobuf type {@code google.iam.admin.v1.ListServiceAccountsRequest}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.iam.admin.v1.ListServiceAccountsRequest"
   :gcp.dev/certification
     {:base-seed 1798637256256
      :manifest "2a9bb576-5efb-5b55-adde-8f7adcc93a2f"
      :passed-stages
        {:smoke 1798637256256 :standard 1798637256257 :stress 1798637256258}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:36.260233659Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get int let not= some->> some?
                   when])
  (:require [gcp.global :as global])
  (:import [com.google.iam.admin.v1 ListServiceAccountsRequest
            ListServiceAccountsRequest$Builder]))

(declare from-edn to-edn)

(defn ^ListServiceAccountsRequest from-edn
  [arg]
  (global/strict! :gcp.iam-admin.v1/ListServiceAccountsRequest arg :from-edn)
  (let [builder (ListServiceAccountsRequest/newBuilder)]
    (when (some? (get arg :name)) (.setName builder (get arg :name)))
    (when (some? (get arg :pageSize))
      (.setPageSize builder (int (get arg :pageSize))))
    (when (some? (get arg :pageToken))
      (.setPageToken builder (get arg :pageToken)))
    (.build builder)))

(defn to-edn
  [^ListServiceAccountsRequest arg]
  (when arg
    (let [res (cond-> {:name (.getName arg)}
                (.getPageSize arg) (assoc :pageSize (.getPageSize arg))
                (some->> (.getPageToken arg)
                         (not= ""))
                  (assoc :pageToken (.getPageToken arg)))]
      (global/strict! :gcp.iam-admin.v1/ListServiceAccountsRequest res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nThe service account list request.\n</pre>\n\nProtobuf type {@code google.iam.admin.v1.ListServiceAccountsRequest}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.iam-admin.v1/ListServiceAccountsRequest}
   [:name
    {:getter-doc
       "<pre>\nRequired. The resource name of the project associated with the service\naccounts, such as `projects/my-project-123`.\n</pre>\n\n<code>\nstring name = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }\n</code>\n\n@return The name.",
     :setter-doc
       "<pre>\nRequired. The resource name of the project associated with the service\naccounts, such as `projects/my-project-123`.\n</pre>\n\n<code>\nstring name = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }\n</code>\n\n@param value The name to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]
   [:pageSize
    {:optional true,
     :getter-doc
       "<pre>\nOptional limit on the number of service accounts to include in the\nresponse. Further accounts can subsequently be obtained by including the\n[ListServiceAccountsResponse.next_page_token][google.iam.admin.v1.ListServiceAccountsResponse.next_page_token]\nin a subsequent request.\n\nThe default is 20, and the maximum is 100.\n</pre>\n\n<code>int32 page_size = 2;</code>\n\n@return The pageSize.",
     :setter-doc
       "<pre>\nOptional limit on the number of service accounts to include in the\nresponse. Further accounts can subsequently be obtained by including the\n[ListServiceAccountsResponse.next_page_token][google.iam.admin.v1.ListServiceAccountsResponse.next_page_token]\nin a subsequent request.\n\nThe default is 20, and the maximum is 100.\n</pre>\n\n<code>int32 page_size = 2;</code>\n\n@param value The pageSize to set.\n@return This builder for chaining."}
    :i32]
   [:pageToken
    {:optional true,
     :getter-doc
       "<pre>\nOptional pagination token returned in an earlier\n[ListServiceAccountsResponse.next_page_token][google.iam.admin.v1.ListServiceAccountsResponse.next_page_token].\n</pre>\n\n<code>string page_token = 3;</code>\n\n@return The pageToken.",
     :setter-doc
       "<pre>\nOptional pagination token returned in an earlier\n[ListServiceAccountsResponse.next_page_token][google.iam.admin.v1.ListServiceAccountsResponse.next_page_token].\n</pre>\n\n<code>string page_token = 3;</code>\n\n@param value The pageToken to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.iam-admin.v1.ListServiceAccountsRequest"
                          {:gcp.iam-admin.v1/ListServiceAccountsRequest schema})