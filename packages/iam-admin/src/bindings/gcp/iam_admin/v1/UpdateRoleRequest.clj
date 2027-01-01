;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.iam-admin.v1.UpdateRoleRequest
  {:doc
     "<pre>\nThe request to update a role.\n</pre>\n\nProtobuf type {@code google.iam.admin.v1.UpdateRoleRequest}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.iam.admin.v1.UpdateRoleRequest"
   :gcp.dev/certification
     {:base-seed 1798637256629
      :manifest "2a9bb576-5efb-5b55-adde-8f7adcc93a2f"
      :passed-stages
        {:smoke 1798637256629 :standard 1798637256630 :stress 1798637256631}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:36.653900376Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let not= some->> some? when])
  (:require [gcp.foreign.com.google.protobuf :as protobuf]
            [gcp.global :as global]
            [gcp.iam-admin.v1.Role :as Role])
  (:import [com.google.iam.admin.v1 UpdateRoleRequest UpdateRoleRequest$Builder]
           [com.google.protobuf FieldMask]))

(declare from-edn to-edn)

(defn ^UpdateRoleRequest from-edn
  [arg]
  (global/strict! :gcp.iam-admin.v1/UpdateRoleRequest arg :from-edn)
  (let [builder (UpdateRoleRequest/newBuilder)]
    (when (some? (get arg :name)) (.setName builder (get arg :name)))
    (when (some? (get arg :role))
      (.setRole builder (Role/from-edn (get arg :role))))
    (when (some? (get arg :updateMask))
      (.setUpdateMask builder
                      (protobuf/FieldMask-from-edn (get arg :updateMask))))
    (.build builder)))

(defn to-edn
  [^UpdateRoleRequest arg]
  (when arg
    (let [res (cond-> {}
                (some->> (.getName arg)
                         (not= ""))
                  (assoc :name (.getName arg))
                (.hasRole arg) (assoc :role (Role/to-edn (.getRole arg)))
                (.hasUpdateMask arg) (assoc :updateMask
                                       (protobuf/FieldMask-to-edn
                                         (.getUpdateMask arg))))]
      (global/strict! :gcp.iam-admin.v1/UpdateRoleRequest res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nThe request to update a role.\n</pre>\n\nProtobuf type {@code google.iam.admin.v1.UpdateRoleRequest}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.iam-admin.v1/UpdateRoleRequest}
   [:name
    {:optional true,
     :getter-doc
       "<pre>\nThe `name` parameter's value depends on the target resource for the\nrequest, namely\n[`projects`](https://cloud.google.com/iam/reference/rest/v1/projects.roles)\nor\n[`organizations`](https://cloud.google.com/iam/reference/rest/v1/organizations.roles).\nEach resource type's `name` value format is described below:\n\n* [`projects.roles.patch()`](https://cloud.google.com/iam/reference/rest/v1/projects.roles/patch):\n`projects/{PROJECT_ID}/roles/{CUSTOM_ROLE_ID}`. This method updates only\n[custom\nroles](https://cloud.google.com/iam/docs/understanding-custom-roles) that\nhave been created at the project level. Example request URL:\n`https://iam.googleapis.com/v1/projects/{PROJECT_ID}/roles/{CUSTOM_ROLE_ID}`\n\n* [`organizations.roles.patch()`](https://cloud.google.com/iam/reference/rest/v1/organizations.roles/patch):\n`organizations/{ORGANIZATION_ID}/roles/{CUSTOM_ROLE_ID}`. This method\nupdates only [custom\nroles](https://cloud.google.com/iam/docs/understanding-custom-roles) that\nhave been created at the organization level. Example request URL:\n`https://iam.googleapis.com/v1/organizations/{ORGANIZATION_ID}/roles/{CUSTOM_ROLE_ID}`\n\nNote: Wildcard (*) values are invalid; you must specify a complete project\nID or organization ID.\n</pre>\n\n<code>string name = 1 [(.google.api.resource_reference) = { ... }</code>\n\n@return The name.",
     :setter-doc
       "<pre>\nThe `name` parameter's value depends on the target resource for the\nrequest, namely\n[`projects`](https://cloud.google.com/iam/reference/rest/v1/projects.roles)\nor\n[`organizations`](https://cloud.google.com/iam/reference/rest/v1/organizations.roles).\nEach resource type's `name` value format is described below:\n\n* [`projects.roles.patch()`](https://cloud.google.com/iam/reference/rest/v1/projects.roles/patch):\n`projects/{PROJECT_ID}/roles/{CUSTOM_ROLE_ID}`. This method updates only\n[custom\nroles](https://cloud.google.com/iam/docs/understanding-custom-roles) that\nhave been created at the project level. Example request URL:\n`https://iam.googleapis.com/v1/projects/{PROJECT_ID}/roles/{CUSTOM_ROLE_ID}`\n\n* [`organizations.roles.patch()`](https://cloud.google.com/iam/reference/rest/v1/organizations.roles/patch):\n`organizations/{ORGANIZATION_ID}/roles/{CUSTOM_ROLE_ID}`. This method\nupdates only [custom\nroles](https://cloud.google.com/iam/docs/understanding-custom-roles) that\nhave been created at the organization level. Example request URL:\n`https://iam.googleapis.com/v1/organizations/{ORGANIZATION_ID}/roles/{CUSTOM_ROLE_ID}`\n\nNote: Wildcard (*) values are invalid; you must specify a complete project\nID or organization ID.\n</pre>\n\n<code>string name = 1 [(.google.api.resource_reference) = { ... }</code>\n\n@param value The name to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]
   [:role
    {:optional true,
     :getter-doc
       "<pre>\nThe updated role.\n</pre>\n\n<code>.google.iam.admin.v1.Role role = 2;</code>\n\n@return The role.",
     :setter-doc
       "<pre>\nThe updated role.\n</pre>\n\n<code>.google.iam.admin.v1.Role role = 2;</code>"}
    :gcp.iam-admin.v1/Role]
   [:updateMask
    {:optional true,
     :getter-doc
       "<pre>\nA mask describing which fields in the Role have changed.\n</pre>\n\n<code>.google.protobuf.FieldMask update_mask = 3;</code>\n\n@return The updateMask.",
     :setter-doc
       "<pre>\nA mask describing which fields in the Role have changed.\n</pre>\n\n<code>.google.protobuf.FieldMask update_mask = 3;</code>"}
    :gcp.foreign.com.google.protobuf/FieldMask]])

(global/include-registry! "gcp.iam-admin.v1.UpdateRoleRequest"
                          {:gcp.iam-admin.v1/UpdateRoleRequest schema})