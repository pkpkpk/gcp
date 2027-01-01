;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.iam-admin.v1.QueryGrantableRolesRequest
  {:doc
     "<pre>\nThe grantable role query request.\n</pre>\n\nProtobuf type {@code google.iam.admin.v1.QueryGrantableRolesRequest}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.iam.admin.v1.QueryGrantableRolesRequest"
   :gcp.dev/certification
     {:base-seed 1798637257280
      :manifest "2a9bb576-5efb-5b55-adde-8f7adcc93a2f"
      :passed-stages
        {:smoke 1798637257280 :standard 1798637257281 :stress 1798637257282}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:37.285049479Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get int let not= some->> some?
                   when])
  (:require [gcp.global :as global])
  (:import [com.google.iam.admin.v1 QueryGrantableRolesRequest
            QueryGrantableRolesRequest$Builder RoleView]))

(declare from-edn to-edn)

(defn ^QueryGrantableRolesRequest from-edn
  [arg]
  (global/strict! :gcp.iam-admin.v1/QueryGrantableRolesRequest arg :from-edn)
  (let [builder (QueryGrantableRolesRequest/newBuilder)]
    (when (some? (get arg :fullResourceName))
      (.setFullResourceName builder (get arg :fullResourceName)))
    (when (some? (get arg :pageSize))
      (.setPageSize builder (int (get arg :pageSize))))
    (when (some? (get arg :pageToken))
      (.setPageToken builder (get arg :pageToken)))
    (when (some? (get arg :view))
      (.setView builder (RoleView/valueOf (get arg :view))))
    (.build builder)))

(defn to-edn
  [^QueryGrantableRolesRequest arg]
  (when arg
    (let [res (cond-> {:fullResourceName (.getFullResourceName arg)}
                (.getPageSize arg) (assoc :pageSize (.getPageSize arg))
                (some->> (.getPageToken arg)
                         (not= ""))
                  (assoc :pageToken (.getPageToken arg))
                (.getView arg) (assoc :view (.name (.getView arg))))]
      (global/strict! :gcp.iam-admin.v1/QueryGrantableRolesRequest res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nThe grantable role query request.\n</pre>\n\nProtobuf type {@code google.iam.admin.v1.QueryGrantableRolesRequest}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.iam-admin.v1/QueryGrantableRolesRequest}
   [:fullResourceName
    {:getter-doc
       "<pre>\nRequired. The full resource name to query from the list of grantable roles.\n\nThe name follows the Google Cloud Platform resource format.\nFor example, a Cloud Platform project with id `my-project` will be named\n`//cloudresourcemanager.googleapis.com/projects/my-project`.\n</pre>\n\n<code>string full_resource_name = 1 [(.google.api.field_behavior) = REQUIRED];</code>\n\n@return The fullResourceName.",
     :setter-doc
       "<pre>\nRequired. The full resource name to query from the list of grantable roles.\n\nThe name follows the Google Cloud Platform resource format.\nFor example, a Cloud Platform project with id `my-project` will be named\n`//cloudresourcemanager.googleapis.com/projects/my-project`.\n</pre>\n\n<code>string full_resource_name = 1 [(.google.api.field_behavior) = REQUIRED];</code>\n\n@param value The fullResourceName to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]
   [:pageSize
    {:optional true,
     :getter-doc
       "<pre>\nOptional limit on the number of roles to include in the response.\n\nThe default is 300, and the maximum is 1,000.\n</pre>\n\n<code>int32 page_size = 3;</code>\n\n@return The pageSize.",
     :setter-doc
       "<pre>\nOptional limit on the number of roles to include in the response.\n\nThe default is 300, and the maximum is 1,000.\n</pre>\n\n<code>int32 page_size = 3;</code>\n\n@param value The pageSize to set.\n@return This builder for chaining."}
    :i32]
   [:pageToken
    {:optional true,
     :getter-doc
       "<pre>\nOptional pagination token returned in an earlier\nQueryGrantableRolesResponse.\n</pre>\n\n<code>string page_token = 4;</code>\n\n@return The pageToken.",
     :setter-doc
       "<pre>\nOptional pagination token returned in an earlier\nQueryGrantableRolesResponse.\n</pre>\n\n<code>string page_token = 4;</code>\n\n@param value The pageToken to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]
   [:view
    {:optional true,
     :getter-doc
       "<code>.google.iam.admin.v1.RoleView view = 2;</code>\n\n@return The view.",
     :setter-doc
       "<code>.google.iam.admin.v1.RoleView view = 2;</code>\n\n@param value The view to set.\n@return This builder for chaining."}
    [:enum {:closed true} "BASIC" "FULL"]]])

(global/include-registry! "gcp.iam-admin.v1.QueryGrantableRolesRequest"
                          {:gcp.iam-admin.v1/QueryGrantableRolesRequest schema})