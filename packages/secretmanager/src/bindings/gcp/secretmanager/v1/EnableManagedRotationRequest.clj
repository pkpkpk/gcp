;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.secretmanager.v1.EnableManagedRotationRequest
  {:doc
     "<pre>\nRequest message for\n[SecretManagerService.EnableManagedRotation][google.cloud.secretmanager.v1.SecretManagerService.EnableManagedRotation].\n</pre>\n\nProtobuf type {@code google.cloud.secretmanager.v1.EnableManagedRotationRequest}"
   :file-git-sha "efb34974e8a6525d246ba6d83468498d57654404"
   :fqcn "com.google.cloud.secretmanager.v1.EnableManagedRotationRequest"
   :gcp.dev/certification
     {:base-seed 1798637266997
      :manifest "00d0783a-b182-587c-89df-22dc52210344"
      :passed-stages
        {:smoke 1798637266997 :standard 1798637266998 :stress 1798637266999}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:47.019251815Z"}}
  (:refer-clojure :only
                  [assoc case cond cond-> contains? declare defn get let some?
                   when])
  (:require [gcp.global :as global]
            [gcp.secretmanager.v1.CloudSqlSingleUserCredentials :as
             CloudSqlSingleUserCredentials])
  (:import [com.google.cloud.secretmanager.v1 EnableManagedRotationRequest
            EnableManagedRotationRequest$Builder
            EnableManagedRotationRequest$CredentialCase]))

(declare from-edn to-edn CredentialCase-from-edn CredentialCase-to-edn)

(def CredentialCase-schema
  [:enum
   {:closed true,
    :doc nil,
    :gcp/category :nested/enum,
    :gcp/key :gcp.secretmanager.v1/EnableManagedRotationRequest.CredentialCase}
   "CLOUD_SQL_SINGLE_USER_CREDENTIALS" "CREDENTIAL_NOT_SET"])

(defn ^EnableManagedRotationRequest from-edn
  [arg]
  (global/strict! :gcp.secretmanager.v1/EnableManagedRotationRequest
                  arg
                  :from-edn)
  (let [builder (EnableManagedRotationRequest/newBuilder)]
    (when (some? (get arg :parent)) (.setParent builder (get arg :parent)))
    (cond (contains? arg :cloudSqlSingleUserCredentials)
            (.setCloudSqlSingleUserCredentials
              builder
              (CloudSqlSingleUserCredentials/from-edn
                (get arg :cloudSqlSingleUserCredentials))))
    (.build builder)))

(defn to-edn
  [^EnableManagedRotationRequest arg]
  (when arg
    (let [res (let [res (cond-> {:parent (.getParent arg)})
                    res (case (.name (.getCredentialCase arg))
                          "CLOUD_SQL_SINGLE_USER_CREDENTIALS"
                            (assoc res
                              :cloudSqlSingleUserCredentials
                                (CloudSqlSingleUserCredentials/to-edn
                                  (.getCloudSqlSingleUserCredentials arg)))
                          res)]
                res)]
      (global/strict! :gcp.secretmanager.v1/EnableManagedRotationRequest
                      res
                      :to-edn)
      res)))

(def schema
  [:and
   {:closed true,
    :doc
      "<pre>\nRequest message for\n[SecretManagerService.EnableManagedRotation][google.cloud.secretmanager.v1.SecretManagerService.EnableManagedRotation].\n</pre>\n\nProtobuf type {@code google.cloud.secretmanager.v1.EnableManagedRotationRequest}",
    :gcp/category :union-protobuf-oneof,
    :gcp/key :gcp.secretmanager.v1/EnableManagedRotationRequest}
   [:map {:closed true}
    [:cloudSqlSingleUserCredentials
     {:optional true,
      :getter-doc
        "<pre>\nCredentials required for Cloud SQL DB for Single user Managed Rotation.\n</pre>\n\n<code>\n.google.cloud.secretmanager.v1.CloudSqlSingleUserCredentials cloud_sql_single_user_credentials = 2;\n</code>\n\n@return The cloudSqlSingleUserCredentials.",
      :setter-doc
        "<pre>\nCredentials required for Cloud SQL DB for Single user Managed Rotation.\n</pre>\n\n<code>\n.google.cloud.secretmanager.v1.CloudSqlSingleUserCredentials cloud_sql_single_user_credentials = 2;\n</code>"}
     :gcp.secretmanager.v1/CloudSqlSingleUserCredentials]
    [:parent
     {:getter-doc
        "<pre>\nRequired. The resource name of the\n[Secret][google.cloud.secretmanager.v1.Secret] to associate with the\n[SecretVersion][google.cloud.secretmanager.v1.SecretVersion] in the format\n`projects/&#42;&#47;secrets/&#42;` or `projects/&#42;&#47;locations/&#42;&#47;secrets/&#42;`.\n</pre>\n\n<code>\nstring parent = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }\n</code>\n\n@return The parent.",
      :setter-doc
        "<pre>\nRequired. The resource name of the\n[Secret][google.cloud.secretmanager.v1.Secret] to associate with the\n[SecretVersion][google.cloud.secretmanager.v1.SecretVersion] in the format\n`projects/&#42;&#47;secrets/&#42;` or `projects/&#42;&#47;locations/&#42;&#47;secrets/&#42;`.\n</pre>\n\n<code>\nstring parent = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }\n</code>\n\n@param value The parent to set.\n@return This builder for chaining."}
     [:string {:min 1, :gen/max 1}]]]
   [:fn
    {:error/message
       "Only one of these keys may be present: #{:cloudSqlSingleUserCredentials}"}
    (quote (fn [m]
             (<= (count (filter (set (keys m))
                          #{:cloudSqlSingleUserCredentials}))
                 1)))]])

(global/include-registry!
  "gcp.secretmanager.v1.EnableManagedRotationRequest"
  {:gcp.secretmanager.v1/EnableManagedRotationRequest schema,
   :gcp.secretmanager.v1/EnableManagedRotationRequest.CredentialCase
     CredentialCase-schema})