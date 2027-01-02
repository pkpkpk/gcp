;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.iam-admin.v1.GetRoleRequest
  {:doc
     "The request to get the definition of an existing role.\n\nProtobuf type `google.iam.admin.v1.GetRoleRequest`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.iam.admin.v1.GetRoleRequest"
   :gcp.dev/certification
     {:base-seed 1798842870799
      :manifest "2a9bb576-5efb-5b55-adde-8f7adcc93a2f"
      :passed-stages
        {:smoke 1798842870799 :standard 1798842870800 :stress 1798842870801}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:34:30.802865538Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let not= some->> some? when])
  (:require [gcp.global :as global])
  (:import [com.google.iam.admin.v1 GetRoleRequest GetRoleRequest$Builder]))

(declare from-edn to-edn)

(defn ^GetRoleRequest from-edn
  [arg]
  (global/strict! :gcp.iam-admin.v1/GetRoleRequest arg :from-edn)
  (let [builder (GetRoleRequest/newBuilder)]
    (when (some? (get arg :name)) (.setName builder (get arg :name)))
    (.build builder)))

(defn to-edn
  [^GetRoleRequest arg]
  (when arg
    (let [res (cond-> {}
                (some->> (.getName arg)
                         (not= ""))
                  (assoc :name (.getName arg)))]
      (global/strict! :gcp.iam-admin.v1/GetRoleRequest res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "The request to get the definition of an existing role.\n\nProtobuf type `google.iam.admin.v1.GetRoleRequest`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.iam-admin.v1/GetRoleRequest}
   [:name
    {:optional true,
     :doc
       "The `name` parameter's value depends on the target resource for the\nrequest, namely\n[`roles`](https://cloud.google.com/iam/reference/rest/v1/roles),\n[`projects`](https://cloud.google.com/iam/reference/rest/v1/projects.roles),\nor\n[`organizations`](https://cloud.google.com/iam/reference/rest/v1/organizations.roles).\nEach resource type's `name` value format is described below:\n\n* [`roles.get()`](https://cloud.google.com/iam/reference/rest/v1/roles/get): `roles/{ROLE_NAME}`.\nThis method returns results from all\n[predefined\nroles](https://cloud.google.com/iam/docs/understanding-roles#predefined_roles)\nin Cloud IAM. Example request URL:\n`https://iam.googleapis.com/v1/roles/{ROLE_NAME}`\n\n* [`projects.roles.get()`](https://cloud.google.com/iam/reference/rest/v1/projects.roles/get):\n`projects/{PROJECT_ID}/roles/{CUSTOM_ROLE_ID}`. This method returns only\n[custom\nroles](https://cloud.google.com/iam/docs/understanding-custom-roles) that\nhave been created at the project level. Example request URL:\n`https://iam.googleapis.com/v1/projects/{PROJECT_ID}/roles/{CUSTOM_ROLE_ID}`\n\n* [`organizations.roles.get()`](https://cloud.google.com/iam/reference/rest/v1/organizations.roles/get):\n`organizations/{ORGANIZATION_ID}/roles/{CUSTOM_ROLE_ID}`. This method\nreturns only [custom\nroles](https://cloud.google.com/iam/docs/understanding-custom-roles) that\nhave been created at the organization level. Example request URL:\n`https://iam.googleapis.com/v1/organizations/{ORGANIZATION_ID}/roles/{CUSTOM_ROLE_ID}`\n\nNote: Wildcard (*) values are invalid; you must specify a complete project\nID or organization ID.\n\n`string name = 1 [(.google.api.resource_reference) = { ... }`"}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.iam-admin.v1.GetRoleRequest"
                          {:gcp.iam-admin.v1/GetRoleRequest schema})