;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.iam-admin.v1.QueryTestablePermissionsRequest
  {:doc
     "<pre>\nA request to get permissions which can be tested on a resource.\n</pre>\n\nProtobuf type {@code google.iam.admin.v1.QueryTestablePermissionsRequest}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.iam.admin.v1.QueryTestablePermissionsRequest"
   :gcp.dev/certification
     {:base-seed 1798637257605
      :manifest "2a9bb576-5efb-5b55-adde-8f7adcc93a2f"
      :passed-stages
        {:smoke 1798637257605 :standard 1798637257606 :stress 1798637257607}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:37.609066279Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get int let not= some->> some?
                   when])
  (:require [gcp.global :as global])
  (:import [com.google.iam.admin.v1 QueryTestablePermissionsRequest
            QueryTestablePermissionsRequest$Builder]))

(declare from-edn to-edn)

(defn ^QueryTestablePermissionsRequest from-edn
  [arg]
  (global/strict! :gcp.iam-admin.v1/QueryTestablePermissionsRequest
                  arg
                  :from-edn)
  (let [builder (QueryTestablePermissionsRequest/newBuilder)]
    (when (some? (get arg :fullResourceName))
      (.setFullResourceName builder (get arg :fullResourceName)))
    (when (some? (get arg :pageSize))
      (.setPageSize builder (int (get arg :pageSize))))
    (when (some? (get arg :pageToken))
      (.setPageToken builder (get arg :pageToken)))
    (.build builder)))

(defn to-edn
  [^QueryTestablePermissionsRequest arg]
  (when arg
    (let [res (cond-> {:fullResourceName (.getFullResourceName arg)}
                (.getPageSize arg) (assoc :pageSize (.getPageSize arg))
                (some->> (.getPageToken arg)
                         (not= ""))
                  (assoc :pageToken (.getPageToken arg)))]
      (global/strict! :gcp.iam-admin.v1/QueryTestablePermissionsRequest
                      res
                      :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nA request to get permissions which can be tested on a resource.\n</pre>\n\nProtobuf type {@code google.iam.admin.v1.QueryTestablePermissionsRequest}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.iam-admin.v1/QueryTestablePermissionsRequest}
   [:fullResourceName
    {:getter-doc
       "<pre>\nRequired. The full resource name to query from the list of testable\npermissions.\n\nThe name follows the Google Cloud Platform resource format.\nFor example, a Cloud Platform project with id `my-project` will be named\n`//cloudresourcemanager.googleapis.com/projects/my-project`.\n</pre>\n\n<code>string full_resource_name = 1;</code>\n\n@return The fullResourceName.",
     :setter-doc
       "<pre>\nRequired. The full resource name to query from the list of testable\npermissions.\n\nThe name follows the Google Cloud Platform resource format.\nFor example, a Cloud Platform project with id `my-project` will be named\n`//cloudresourcemanager.googleapis.com/projects/my-project`.\n</pre>\n\n<code>string full_resource_name = 1;</code>\n\n@param value The fullResourceName to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]
   [:pageSize
    {:optional true,
     :getter-doc
       "<pre>\nOptional limit on the number of permissions to include in the response.\n\nThe default is 100, and the maximum is 1,000.\n</pre>\n\n<code>int32 page_size = 2;</code>\n\n@return The pageSize.",
     :setter-doc
       "<pre>\nOptional limit on the number of permissions to include in the response.\n\nThe default is 100, and the maximum is 1,000.\n</pre>\n\n<code>int32 page_size = 2;</code>\n\n@param value The pageSize to set.\n@return This builder for chaining."}
    :i32]
   [:pageToken
    {:optional true,
     :getter-doc
       "<pre>\nOptional pagination token returned in an earlier\nQueryTestablePermissionsRequest.\n</pre>\n\n<code>string page_token = 3;</code>\n\n@return The pageToken.",
     :setter-doc
       "<pre>\nOptional pagination token returned in an earlier\nQueryTestablePermissionsRequest.\n</pre>\n\n<code>string page_token = 3;</code>\n\n@param value The pageToken to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.iam-admin.v1.QueryTestablePermissionsRequest"
                          {:gcp.iam-admin.v1/QueryTestablePermissionsRequest
                             schema})