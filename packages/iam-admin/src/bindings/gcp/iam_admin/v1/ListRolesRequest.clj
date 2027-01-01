;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.iam-admin.v1.ListRolesRequest
  {:doc
     "<pre>\nThe request to get all roles defined under a resource.\n</pre>\n\nProtobuf type {@code google.iam.admin.v1.ListRolesRequest}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.iam.admin.v1.ListRolesRequest"
   :gcp.dev/certification
     {:base-seed 1798637257895
      :manifest "2a9bb576-5efb-5b55-adde-8f7adcc93a2f"
      :passed-stages
        {:smoke 1798637257895 :standard 1798637257896 :stress 1798637257897}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:37.900652010Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get int let not= some->> some?
                   when])
  (:require [gcp.global :as global])
  (:import [com.google.iam.admin.v1 ListRolesRequest ListRolesRequest$Builder
            RoleView]))

(declare from-edn to-edn)

(defn ^ListRolesRequest from-edn
  [arg]
  (global/strict! :gcp.iam-admin.v1/ListRolesRequest arg :from-edn)
  (let [builder (ListRolesRequest/newBuilder)]
    (when (some? (get arg :pageSize))
      (.setPageSize builder (int (get arg :pageSize))))
    (when (some? (get arg :pageToken))
      (.setPageToken builder (get arg :pageToken)))
    (when (some? (get arg :parent)) (.setParent builder (get arg :parent)))
    (when (some? (get arg :showDeleted))
      (.setShowDeleted builder (get arg :showDeleted)))
    (when (some? (get arg :view))
      (.setView builder (RoleView/valueOf (get arg :view))))
    (.build builder)))

(defn to-edn
  [^ListRolesRequest arg]
  (when arg
    (let [res (cond-> {}
                (.getPageSize arg) (assoc :pageSize (.getPageSize arg))
                (some->> (.getPageToken arg)
                         (not= ""))
                  (assoc :pageToken (.getPageToken arg))
                (some->> (.getParent arg)
                         (not= ""))
                  (assoc :parent (.getParent arg))
                (.getShowDeleted arg) (assoc :showDeleted (.getShowDeleted arg))
                (.getView arg) (assoc :view (.name (.getView arg))))]
      (global/strict! :gcp.iam-admin.v1/ListRolesRequest res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nThe request to get all roles defined under a resource.\n</pre>\n\nProtobuf type {@code google.iam.admin.v1.ListRolesRequest}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.iam-admin.v1/ListRolesRequest}
   [:pageSize
    {:optional true,
     :getter-doc
       "<pre>\nOptional limit on the number of roles to include in the response.\n\nThe default is 300, and the maximum is 1,000.\n</pre>\n\n<code>int32 page_size = 2;</code>\n\n@return The pageSize.",
     :setter-doc
       "<pre>\nOptional limit on the number of roles to include in the response.\n\nThe default is 300, and the maximum is 1,000.\n</pre>\n\n<code>int32 page_size = 2;</code>\n\n@param value The pageSize to set.\n@return This builder for chaining."}
    :i32]
   [:pageToken
    {:optional true,
     :getter-doc
       "<pre>\nOptional pagination token returned in an earlier ListRolesResponse.\n</pre>\n\n<code>string page_token = 3;</code>\n\n@return The pageToken.",
     :setter-doc
       "<pre>\nOptional pagination token returned in an earlier ListRolesResponse.\n</pre>\n\n<code>string page_token = 3;</code>\n\n@param value The pageToken to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]
   [:parent
    {:optional true,
     :getter-doc
       "<pre>\nThe `parent` parameter's value depends on the target resource for the\nrequest, namely\n[`roles`](https://cloud.google.com/iam/reference/rest/v1/roles),\n[`projects`](https://cloud.google.com/iam/reference/rest/v1/projects.roles),\nor\n[`organizations`](https://cloud.google.com/iam/reference/rest/v1/organizations.roles).\nEach resource type's `parent` value format is described below:\n\n* [`roles.list()`](https://cloud.google.com/iam/reference/rest/v1/roles/list): An empty string.\nThis method doesn't require a resource; it simply returns all\n[predefined\nroles](https://cloud.google.com/iam/docs/understanding-roles#predefined_roles)\nin Cloud IAM. Example request URL: `https://iam.googleapis.com/v1/roles`\n\n* [`projects.roles.list()`](https://cloud.google.com/iam/reference/rest/v1/projects.roles/list):\n`projects/{PROJECT_ID}`. This method lists all project-level\n[custom\nroles](https://cloud.google.com/iam/docs/understanding-custom-roles).\nExample request URL:\n`https://iam.googleapis.com/v1/projects/{PROJECT_ID}/roles`\n\n* [`organizations.roles.list()`](https://cloud.google.com/iam/reference/rest/v1/organizations.roles/list):\n`organizations/{ORGANIZATION_ID}`. This method lists all\norganization-level [custom\nroles](https://cloud.google.com/iam/docs/understanding-custom-roles).\nExample request URL:\n`https://iam.googleapis.com/v1/organizations/{ORGANIZATION_ID}/roles`\n\nNote: Wildcard (*) values are invalid; you must specify a complete project\nID or organization ID.\n</pre>\n\n<code>string parent = 1 [(.google.api.resource_reference) = { ... }</code>\n\n@return The parent.",
     :setter-doc
       "<pre>\nThe `parent` parameter's value depends on the target resource for the\nrequest, namely\n[`roles`](https://cloud.google.com/iam/reference/rest/v1/roles),\n[`projects`](https://cloud.google.com/iam/reference/rest/v1/projects.roles),\nor\n[`organizations`](https://cloud.google.com/iam/reference/rest/v1/organizations.roles).\nEach resource type's `parent` value format is described below:\n\n* [`roles.list()`](https://cloud.google.com/iam/reference/rest/v1/roles/list): An empty string.\nThis method doesn't require a resource; it simply returns all\n[predefined\nroles](https://cloud.google.com/iam/docs/understanding-roles#predefined_roles)\nin Cloud IAM. Example request URL: `https://iam.googleapis.com/v1/roles`\n\n* [`projects.roles.list()`](https://cloud.google.com/iam/reference/rest/v1/projects.roles/list):\n`projects/{PROJECT_ID}`. This method lists all project-level\n[custom\nroles](https://cloud.google.com/iam/docs/understanding-custom-roles).\nExample request URL:\n`https://iam.googleapis.com/v1/projects/{PROJECT_ID}/roles`\n\n* [`organizations.roles.list()`](https://cloud.google.com/iam/reference/rest/v1/organizations.roles/list):\n`organizations/{ORGANIZATION_ID}`. This method lists all\norganization-level [custom\nroles](https://cloud.google.com/iam/docs/understanding-custom-roles).\nExample request URL:\n`https://iam.googleapis.com/v1/organizations/{ORGANIZATION_ID}/roles`\n\nNote: Wildcard (*) values are invalid; you must specify a complete project\nID or organization ID.\n</pre>\n\n<code>string parent = 1 [(.google.api.resource_reference) = { ... }</code>\n\n@param value The parent to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]
   [:showDeleted
    {:optional true,
     :getter-doc
       "<pre>\nInclude Roles that have been deleted.\n</pre>\n\n<code>bool show_deleted = 6;</code>\n\n@return The showDeleted.",
     :setter-doc
       "<pre>\nInclude Roles that have been deleted.\n</pre>\n\n<code>bool show_deleted = 6;</code>\n\n@param value The showDeleted to set.\n@return This builder for chaining."}
    :boolean]
   [:view
    {:optional true,
     :getter-doc
       "<pre>\nOptional view for the returned Role objects. When `FULL` is specified,\nthe `includedPermissions` field is returned, which includes a list of all\npermissions in the role. The default value is `BASIC`, which does not\nreturn the `includedPermissions` field.\n</pre>\n\n<code>.google.iam.admin.v1.RoleView view = 4;</code>\n\n@return The view.",
     :setter-doc
       "<pre>\nOptional view for the returned Role objects. When `FULL` is specified,\nthe `includedPermissions` field is returned, which includes a list of all\npermissions in the role. The default value is `BASIC`, which does not\nreturn the `includedPermissions` field.\n</pre>\n\n<code>.google.iam.admin.v1.RoleView view = 4;</code>\n\n@param value The view to set.\n@return This builder for chaining."}
    [:enum {:closed true} "BASIC" "FULL"]]])

(global/include-registry! "gcp.iam-admin.v1.ListRolesRequest"
                          {:gcp.iam-admin.v1/ListRolesRequest schema})