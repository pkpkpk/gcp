;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.secretmanager.v1.RotateSecretRequest
  {:doc
     "<pre>\nRequest message for\n[SecretManagerService.RotateSecret][google.cloud.secretmanager.v1.SecretManagerService.RotateSecret].\n</pre>\n\nProtobuf type {@code google.cloud.secretmanager.v1.RotateSecretRequest}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.secretmanager.v1.RotateSecretRequest"
   :gcp.dev/certification
     {:base-seed 1798408988183
      :manifest "00d0783a-b182-587c-89df-22dc52210344"
      :passed-stages
        {:smoke 1798408988183 :standard 1798408988184 :stress 1798408988185}
      :protocol-hash
        "d7f465afe14d283333d0b500bc76bec60270d776c51cc012968b75af9ed60136"
      :timestamp "2026-12-27T22:03:10.922242021Z"}}
  (:require [gcp.global :as global])
  (:import [com.google.cloud.secretmanager.v1 RotateSecretRequest
            RotateSecretRequest$Builder]))

(declare from-edn to-edn)

(defn ^RotateSecretRequest from-edn
  [arg]
  (global/strict! :gcp.secretmanager.v1/RotateSecretRequest arg :from-edn)
  (let [builder (RotateSecretRequest/newBuilder)]
    (when (some? (get arg :parent)) (.setParent builder (get arg :parent)))
    (.build builder)))

(defn to-edn
  [^RotateSecretRequest arg]
  {:post [(global/strict! :gcp.secretmanager.v1/RotateSecretRequest % :to-edn)]}
  (when arg (cond-> {:parent (.getParent arg)})))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nRequest message for\n[SecretManagerService.RotateSecret][google.cloud.secretmanager.v1.SecretManagerService.RotateSecret].\n</pre>\n\nProtobuf type {@code google.cloud.secretmanager.v1.RotateSecretRequest}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.secretmanager.v1/RotateSecretRequest}
   [:parent
    {:getter-doc
       "<pre>\nRequired. The resource name of the\n[Secret][google.cloud.secretmanager.v1.Secret] to associate with the\n[SecretVersion][google.cloud.secretmanager.v1.SecretVersion] in the format\n`projects/&#42;&#47;secrets/&#42;` or `projects/&#42;&#47;locations/&#42;&#47;secrets/&#42;`.\n</pre>\n\n<code>\nstring parent = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }\n</code>\n\n@return The parent.",
     :setter-doc
       "<pre>\nRequired. The resource name of the\n[Secret][google.cloud.secretmanager.v1.Secret] to associate with the\n[SecretVersion][google.cloud.secretmanager.v1.SecretVersion] in the format\n`projects/&#42;&#47;secrets/&#42;` or `projects/&#42;&#47;locations/&#42;&#47;secrets/&#42;`.\n</pre>\n\n<code>\nstring parent = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }\n</code>\n\n@param value The parent to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.secretmanager.v1.RotateSecretRequest"
                          {:gcp.secretmanager.v1/RotateSecretRequest schema})