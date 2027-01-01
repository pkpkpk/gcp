;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.iam-admin.v1.CreateRoleRequest
  {:doc
     "<pre>\nThe request to create a new role.\n</pre>\n\nProtobuf type {@code google.iam.admin.v1.CreateRoleRequest}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.iam.admin.v1.CreateRoleRequest"
   :gcp.dev/certification
     {:base-seed 1798637257635
      :manifest "2a9bb576-5efb-5b55-adde-8f7adcc93a2f"
      :passed-stages
        {:smoke 1798637257635 :standard 1798637257636 :stress 1798637257637}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:37.657625757Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let not= some->> some? when])
  (:require [gcp.global :as global]
            [gcp.iam-admin.v1.Role :as Role])
  (:import [com.google.iam.admin.v1 CreateRoleRequest
            CreateRoleRequest$Builder]))

(declare from-edn to-edn)

(defn ^CreateRoleRequest from-edn
  [arg]
  (global/strict! :gcp.iam-admin.v1/CreateRoleRequest arg :from-edn)
  (let [builder (CreateRoleRequest/newBuilder)]
    (when (some? (get arg :parent)) (.setParent builder (get arg :parent)))
    (when (some? (get arg :role))
      (.setRole builder (Role/from-edn (get arg :role))))
    (when (some? (get arg :roleId)) (.setRoleId builder (get arg :roleId)))
    (.build builder)))

(defn to-edn
  [^CreateRoleRequest arg]
  (when arg
    (let [res (cond-> {}
                (some->> (.getParent arg)
                         (not= ""))
                  (assoc :parent (.getParent arg))
                (.hasRole arg) (assoc :role (Role/to-edn (.getRole arg)))
                (some->> (.getRoleId arg)
                         (not= ""))
                  (assoc :roleId (.getRoleId arg)))]
      (global/strict! :gcp.iam-admin.v1/CreateRoleRequest res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nThe request to create a new role.\n</pre>\n\nProtobuf type {@code google.iam.admin.v1.CreateRoleRequest}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.iam-admin.v1/CreateRoleRequest}
   [:parent
    {:optional true,
     :getter-doc
       "<pre>\nThe `parent` parameter's value depends on the target resource for the\nrequest, namely\n[`projects`](https://cloud.google.com/iam/reference/rest/v1/projects.roles)\nor\n[`organizations`](https://cloud.google.com/iam/reference/rest/v1/organizations.roles).\nEach resource type's `parent` value format is described below:\n\n* [`projects.roles.create()`](https://cloud.google.com/iam/reference/rest/v1/projects.roles/create):\n`projects/{PROJECT_ID}`. This method creates project-level\n[custom\nroles](https://cloud.google.com/iam/docs/understanding-custom-roles).\nExample request URL:\n`https://iam.googleapis.com/v1/projects/{PROJECT_ID}/roles`\n\n* [`organizations.roles.create()`](https://cloud.google.com/iam/reference/rest/v1/organizations.roles/create):\n`organizations/{ORGANIZATION_ID}`. This method creates organization-level\n[custom\nroles](https://cloud.google.com/iam/docs/understanding-custom-roles).\nExample request URL:\n`https://iam.googleapis.com/v1/organizations/{ORGANIZATION_ID}/roles`\n\nNote: Wildcard (*) values are invalid; you must specify a complete project\nID or organization ID.\n</pre>\n\n<code>string parent = 1 [(.google.api.resource_reference) = { ... }</code>\n\n@return The parent.",
     :setter-doc
       "<pre>\nThe `parent` parameter's value depends on the target resource for the\nrequest, namely\n[`projects`](https://cloud.google.com/iam/reference/rest/v1/projects.roles)\nor\n[`organizations`](https://cloud.google.com/iam/reference/rest/v1/organizations.roles).\nEach resource type's `parent` value format is described below:\n\n* [`projects.roles.create()`](https://cloud.google.com/iam/reference/rest/v1/projects.roles/create):\n`projects/{PROJECT_ID}`. This method creates project-level\n[custom\nroles](https://cloud.google.com/iam/docs/understanding-custom-roles).\nExample request URL:\n`https://iam.googleapis.com/v1/projects/{PROJECT_ID}/roles`\n\n* [`organizations.roles.create()`](https://cloud.google.com/iam/reference/rest/v1/organizations.roles/create):\n`organizations/{ORGANIZATION_ID}`. This method creates organization-level\n[custom\nroles](https://cloud.google.com/iam/docs/understanding-custom-roles).\nExample request URL:\n`https://iam.googleapis.com/v1/organizations/{ORGANIZATION_ID}/roles`\n\nNote: Wildcard (*) values are invalid; you must specify a complete project\nID or organization ID.\n</pre>\n\n<code>string parent = 1 [(.google.api.resource_reference) = { ... }</code>\n\n@param value The parent to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]
   [:role
    {:optional true,
     :getter-doc
       "<pre>\nThe Role resource to create.\n</pre>\n\n<code>.google.iam.admin.v1.Role role = 3;</code>\n\n@return The role.",
     :setter-doc
       "<pre>\nThe Role resource to create.\n</pre>\n\n<code>.google.iam.admin.v1.Role role = 3;</code>"}
    :gcp.iam-admin.v1/Role]
   [:roleId
    {:optional true,
     :getter-doc
       "<pre>\nThe role ID to use for this role.\n\nA role ID may contain alphanumeric characters, underscores (`_`), and\nperiods (`.`). It must contain a minimum of 3 characters and a maximum of\n64 characters.\n</pre>\n\n<code>string role_id = 2;</code>\n\n@return The roleId.",
     :setter-doc
       "<pre>\nThe role ID to use for this role.\n\nA role ID may contain alphanumeric characters, underscores (`_`), and\nperiods (`.`). It must contain a minimum of 3 characters and a maximum of\n64 characters.\n</pre>\n\n<code>string role_id = 2;</code>\n\n@param value The roleId to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.iam-admin.v1.CreateRoleRequest"
                          {:gcp.iam-admin.v1/CreateRoleRequest schema})