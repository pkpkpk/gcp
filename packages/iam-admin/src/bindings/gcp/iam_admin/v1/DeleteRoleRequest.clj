;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.iam-admin.v1.DeleteRoleRequest
  {:doc
     "The request to delete an existing role.\n\nProtobuf type `google.iam.admin.v1.DeleteRoleRequest`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.iam.admin.v1.DeleteRoleRequest"
   :gcp.dev/certification
     {:base-seed 1798842870920
      :manifest "2a9bb576-5efb-5b55-adde-8f7adcc93a2f"
      :passed-stages
        {:smoke 1798842870920 :standard 1798842870921 :stress 1798842870922}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:34:30.938408469Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let not= some->> some? when])
  (:require [gcp.foreign.com.google.protobuf :as protobuf]
            [gcp.global :as global])
  (:import [com.google.iam.admin.v1 DeleteRoleRequest DeleteRoleRequest$Builder]
           [com.google.protobuf ByteString]))

(declare from-edn to-edn)

(defn ^DeleteRoleRequest from-edn
  [arg]
  (global/strict! :gcp.iam-admin.v1/DeleteRoleRequest arg :from-edn)
  (let [builder (DeleteRoleRequest/newBuilder)]
    (when (some? (get arg :etag))
      (.setEtag builder (protobuf/ByteString-from-edn (get arg :etag))))
    (when (some? (get arg :name)) (.setName builder (get arg :name)))
    (.build builder)))

(defn to-edn
  [^DeleteRoleRequest arg]
  (when arg
    (let [res (cond-> {}
                (.getEtag arg) (assoc :etag
                                 (protobuf/ByteString-to-edn (.getEtag arg)))
                (some->> (.getName arg)
                         (not= ""))
                  (assoc :name (.getName arg)))]
      (global/strict! :gcp.iam-admin.v1/DeleteRoleRequest res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "The request to delete an existing role.\n\nProtobuf type `google.iam.admin.v1.DeleteRoleRequest`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.iam-admin.v1/DeleteRoleRequest}
   [:etag
    {:optional true,
     :doc
       "Used to perform a consistent read-modify-write.\n\n`bytes etag = 2;`"}
    :gcp.foreign.com.google.protobuf/ByteString]
   [:name
    {:optional true,
     :doc
       "The `name` parameter's value depends on the target resource for the\nrequest, namely\n[`projects`](https://cloud.google.com/iam/reference/rest/v1/projects.roles)\nor\n[`organizations`](https://cloud.google.com/iam/reference/rest/v1/organizations.roles).\nEach resource type's `name` value format is described below:\n\n* [`projects.roles.delete()`](https://cloud.google.com/iam/reference/rest/v1/projects.roles/delete):\n`projects/{PROJECT_ID}/roles/{CUSTOM_ROLE_ID}`. This method deletes only\n[custom\nroles](https://cloud.google.com/iam/docs/understanding-custom-roles) that\nhave been created at the project level. Example request URL:\n`https://iam.googleapis.com/v1/projects/{PROJECT_ID}/roles/{CUSTOM_ROLE_ID}`\n\n* [`organizations.roles.delete()`](https://cloud.google.com/iam/reference/rest/v1/organizations.roles/delete):\n`organizations/{ORGANIZATION_ID}/roles/{CUSTOM_ROLE_ID}`. This method\ndeletes only [custom\nroles](https://cloud.google.com/iam/docs/understanding-custom-roles) that\nhave been created at the organization level. Example request URL:\n`https://iam.googleapis.com/v1/organizations/{ORGANIZATION_ID}/roles/{CUSTOM_ROLE_ID}`\n\nNote: Wildcard (*) values are invalid; you must specify a complete project\nID or organization ID.\n\n`string name = 1 [(.google.api.resource_reference) = { ... }`"}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.iam-admin.v1.DeleteRoleRequest"
                          {:gcp.iam-admin.v1/DeleteRoleRequest schema})