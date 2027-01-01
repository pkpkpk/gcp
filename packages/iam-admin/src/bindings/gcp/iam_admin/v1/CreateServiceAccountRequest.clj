;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.iam-admin.v1.CreateServiceAccountRequest
  {:doc
     "<pre>\nThe service account create request.\n</pre>\n\nProtobuf type {@code google.iam.admin.v1.CreateServiceAccountRequest}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.iam.admin.v1.CreateServiceAccountRequest"
   :gcp.dev/certification
     {:base-seed 1798637256714
      :manifest "2a9bb576-5efb-5b55-adde-8f7adcc93a2f"
      :passed-stages
        {:smoke 1798637256714 :standard 1798637256715 :stress 1798637256716}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:36.720485875Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let some? when])
  (:require [gcp.global :as global]
            [gcp.iam-admin.v1.ServiceAccount :as ServiceAccount])
  (:import [com.google.iam.admin.v1 CreateServiceAccountRequest
            CreateServiceAccountRequest$Builder]))

(declare from-edn to-edn)

(defn ^CreateServiceAccountRequest from-edn
  [arg]
  (global/strict! :gcp.iam-admin.v1/CreateServiceAccountRequest arg :from-edn)
  (let [builder (CreateServiceAccountRequest/newBuilder)]
    (when (some? (get arg :accountId))
      (.setAccountId builder (get arg :accountId)))
    (when (some? (get arg :name)) (.setName builder (get arg :name)))
    (when (some? (get arg :serviceAccount))
      (.setServiceAccount builder
                          (ServiceAccount/from-edn (get arg :serviceAccount))))
    (.build builder)))

(defn to-edn
  [^CreateServiceAccountRequest arg]
  (when arg
    (let [res (cond-> {:accountId (.getAccountId arg), :name (.getName arg)}
                (.hasServiceAccount arg) (assoc :serviceAccount
                                           (ServiceAccount/to-edn
                                             (.getServiceAccount arg))))]
      (global/strict! :gcp.iam-admin.v1/CreateServiceAccountRequest res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nThe service account create request.\n</pre>\n\nProtobuf type {@code google.iam.admin.v1.CreateServiceAccountRequest}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.iam-admin.v1/CreateServiceAccountRequest}
   [:accountId
    {:getter-doc
       "<pre>\nRequired. The account id that is used to generate the service account\nemail address and a stable unique id. It is unique within a project,\nmust be 6-30 characters long, and match the regular expression\n`[a-z]([-a-z0-9]*[a-z0-9])` to comply with RFC1035.\n</pre>\n\n<code>string account_id = 2 [(.google.api.field_behavior) = REQUIRED];</code>\n\n@return The accountId.",
     :setter-doc
       "<pre>\nRequired. The account id that is used to generate the service account\nemail address and a stable unique id. It is unique within a project,\nmust be 6-30 characters long, and match the regular expression\n`[a-z]([-a-z0-9]*[a-z0-9])` to comply with RFC1035.\n</pre>\n\n<code>string account_id = 2 [(.google.api.field_behavior) = REQUIRED];</code>\n\n@param value The accountId to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]
   [:name
    {:getter-doc
       "<pre>\nRequired. The resource name of the project associated with the service\naccounts, such as `projects/my-project-123`.\n</pre>\n\n<code>\nstring name = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }\n</code>\n\n@return The name.",
     :setter-doc
       "<pre>\nRequired. The resource name of the project associated with the service\naccounts, such as `projects/my-project-123`.\n</pre>\n\n<code>\nstring name = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }\n</code>\n\n@param value The name to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]
   [:serviceAccount
    {:optional true,
     :getter-doc
       "<pre>\nThe [ServiceAccount][google.iam.admin.v1.ServiceAccount] resource to\ncreate. Currently, only the following values are user assignable:\n`display_name` and `description`.\n</pre>\n\n<code>.google.iam.admin.v1.ServiceAccount service_account = 3;</code>\n\n@return The serviceAccount.",
     :setter-doc
       "<pre>\nThe [ServiceAccount][google.iam.admin.v1.ServiceAccount] resource to\ncreate. Currently, only the following values are user assignable:\n`display_name` and `description`.\n</pre>\n\n<code>.google.iam.admin.v1.ServiceAccount service_account = 3;</code>"}
    :gcp.iam-admin.v1/ServiceAccount]])

(global/include-registry! "gcp.iam-admin.v1.CreateServiceAccountRequest"
                          {:gcp.iam-admin.v1/CreateServiceAccountRequest
                             schema})