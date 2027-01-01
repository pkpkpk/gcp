;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.iam-admin.v1.ListServiceAccountKeysRequest
  {:doc
     "<pre>\nThe service account keys list request.\n</pre>\n\nProtobuf type {@code google.iam.admin.v1.ListServiceAccountKeysRequest}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.iam.admin.v1.ListServiceAccountKeysRequest"
   :gcp.dev/certification
     {:base-seed 1798637256682
      :manifest "2a9bb576-5efb-5b55-adde-8f7adcc93a2f"
      :passed-stages
        {:smoke 1798637256682 :standard 1798637256683 :stress 1798637256684}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:36.689757845Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn fn get let mapv seq some? when])
  (:require [gcp.global :as global])
  (:import [com.google.iam.admin.v1 ListServiceAccountKeysRequest
            ListServiceAccountKeysRequest$Builder
            ListServiceAccountKeysRequest$KeyType]))

(declare from-edn to-edn KeyType-from-edn KeyType-to-edn)

(def KeyType-schema
  [:enum
   {:closed true,
    :doc
      "<pre>\n`KeyType` filters to selectively retrieve certain varieties\nof keys.\n</pre>\n\nProtobuf enum {@code google.iam.admin.v1.ListServiceAccountKeysRequest.KeyType}",
    :gcp/category :nested/enum,
    :gcp/key :gcp.iam-admin.v1/ListServiceAccountKeysRequest.KeyType}
   "KEY_TYPE_UNSPECIFIED" "USER_MANAGED" "SYSTEM_MANAGED"])

(defn ^ListServiceAccountKeysRequest from-edn
  [arg]
  (global/strict! :gcp.iam-admin.v1/ListServiceAccountKeysRequest arg :from-edn)
  (let [builder (ListServiceAccountKeysRequest/newBuilder)]
    (when (seq (get arg :keyTypes))
      (.addAllKeyTypes builder
                       (mapv ListServiceAccountKeysRequest$KeyType/valueOf
                         (get arg :keyTypes))))
    (when (some? (get arg :name)) (.setName builder (get arg :name)))
    (.build builder)))

(defn to-edn
  [^ListServiceAccountKeysRequest arg]
  (when arg
    (let [res (cond-> {:name (.getName arg)}
                (seq (.getKeyTypesList arg))
                  (assoc :keyTypes
                    (mapv ListServiceAccountKeysRequest$KeyType/.name
                      (.getKeyTypesList arg))))]
      (global/strict! :gcp.iam-admin.v1/ListServiceAccountKeysRequest
                      res
                      :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nThe service account keys list request.\n</pre>\n\nProtobuf type {@code google.iam.admin.v1.ListServiceAccountKeysRequest}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.iam-admin.v1/ListServiceAccountKeysRequest}
   [:keyTypes
    {:optional true,
     :getter-doc
       "<pre>\nFilters the types of keys the user wants to include in the list\nresponse. Duplicate key types are not allowed. If no key type\nis provided, all keys are returned.\n</pre>\n\n<code>repeated .google.iam.admin.v1.ListServiceAccountKeysRequest.KeyType key_types = 2;</code>\n\n@return A list containing the keyTypes.",
     :setter-doc
       "<pre>\nFilters the types of keys the user wants to include in the list\nresponse. Duplicate key types are not allowed. If no key type\nis provided, all keys are returned.\n</pre>\n\n<code>repeated .google.iam.admin.v1.ListServiceAccountKeysRequest.KeyType key_types = 2;\n</code>\n\n@param values The keyTypes to add.\n@return This builder for chaining."}
    [:sequential {:min 1, :gen/max 2}
     [:enum {:closed true} "KEY_TYPE_UNSPECIFIED" "USER_MANAGED"
      "SYSTEM_MANAGED"]]]
   [:name
    {:getter-doc
       "<pre>\nRequired. The resource name of the service account in the following format:\n`projects/{PROJECT_ID}/serviceAccounts/{ACCOUNT}`.\n\nUsing `-` as a wildcard for the `PROJECT_ID`, will infer the project from\nthe account. The `ACCOUNT` value can be the `email` address or the\n`unique_id` of the service account.\n</pre>\n\n<code>\nstring name = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }\n</code>\n\n@return The name.",
     :setter-doc
       "<pre>\nRequired. The resource name of the service account in the following format:\n`projects/{PROJECT_ID}/serviceAccounts/{ACCOUNT}`.\n\nUsing `-` as a wildcard for the `PROJECT_ID`, will infer the project from\nthe account. The `ACCOUNT` value can be the `email` address or the\n`unique_id` of the service account.\n</pre>\n\n<code>\nstring name = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }\n</code>\n\n@param value The name to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry!
  "gcp.iam-admin.v1.ListServiceAccountKeysRequest"
  {:gcp.iam-admin.v1/ListServiceAccountKeysRequest schema,
   :gcp.iam-admin.v1/ListServiceAccountKeysRequest.KeyType KeyType-schema})