;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.secretmanager.v1.GetSecretRequest
  {:doc
     "<pre>\nRequest message for\n[SecretManagerService.GetSecret][google.cloud.secretmanager.v1.SecretManagerService.GetSecret].\n</pre>\n\nProtobuf type {@code google.cloud.secretmanager.v1.GetSecretRequest}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.secretmanager.v1.GetSecretRequest"
   :gcp.dev/certification
     {:base-seed 1798409000862
      :manifest "00d0783a-b182-587c-89df-22dc52210344"
      :passed-stages
        {:smoke 1798409000862 :standard 1798409000863 :stress 1798409000864}
      :protocol-hash
        "d7f465afe14d283333d0b500bc76bec60270d776c51cc012968b75af9ed60136"
      :timestamp "2026-12-27T22:03:23.667141610Z"}}
  (:require [gcp.global :as global])
  (:import [com.google.cloud.secretmanager.v1 GetSecretRequest
            GetSecretRequest$Builder]))

(declare from-edn to-edn)

(defn ^GetSecretRequest from-edn
  [arg]
  (global/strict! :gcp.secretmanager.v1/GetSecretRequest arg :from-edn)
  (let [builder (GetSecretRequest/newBuilder)]
    (when (some? (get arg :name)) (.setName builder (get arg :name)))
    (.build builder)))

(defn to-edn
  [^GetSecretRequest arg]
  {:post [(global/strict! :gcp.secretmanager.v1/GetSecretRequest % :to-edn)]}
  (when arg (cond-> {:name (.getName arg)})))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nRequest message for\n[SecretManagerService.GetSecret][google.cloud.secretmanager.v1.SecretManagerService.GetSecret].\n</pre>\n\nProtobuf type {@code google.cloud.secretmanager.v1.GetSecretRequest}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.secretmanager.v1/GetSecretRequest}
   [:name
    {:getter-doc
       "<pre>\nRequired. The resource name of the\n[Secret][google.cloud.secretmanager.v1.Secret], in the format\n`projects/&#42;&#47;secrets/&#42;` or `projects/&#42;&#47;locations/&#42;&#47;secrets/&#42;`.\n</pre>\n\n<code>\nstring name = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }\n</code>\n\n@return The name.",
     :setter-doc
       "<pre>\nRequired. The resource name of the\n[Secret][google.cloud.secretmanager.v1.Secret], in the format\n`projects/&#42;&#47;secrets/&#42;` or `projects/&#42;&#47;locations/&#42;&#47;secrets/&#42;`.\n</pre>\n\n<code>\nstring name = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }\n</code>\n\n@param value The name to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.secretmanager.v1.GetSecretRequest"
                          {:gcp.secretmanager.v1/GetSecretRequest schema})