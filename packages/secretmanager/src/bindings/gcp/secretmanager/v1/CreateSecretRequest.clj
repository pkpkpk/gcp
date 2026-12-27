;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.secretmanager.v1.CreateSecretRequest
  {:doc
     "<pre>\nRequest message for\n[SecretManagerService.CreateSecret][google.cloud.secretmanager.v1.SecretManagerService.CreateSecret].\n</pre>\n\nProtobuf type {@code google.cloud.secretmanager.v1.CreateSecretRequest}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.secretmanager.v1.CreateSecretRequest"
   :gcp.dev/certification
     {:base-seed 1798408887676
      :manifest "00d0783a-b182-587c-89df-22dc52210344"
      :passed-stages
        {:smoke 1798408887676 :standard 1798408887677 :stress 1798408887678}
      :protocol-hash
        "d7f465afe14d283333d0b500bc76bec60270d776c51cc012968b75af9ed60136"
      :timestamp "2026-12-27T22:01:30.769140888Z"}}
  (:require [gcp.global :as global]
            [gcp.secretmanager.v1.Secret :as Secret])
  (:import [com.google.cloud.secretmanager.v1 CreateSecretRequest
            CreateSecretRequest$Builder]))

(declare from-edn to-edn)

(defn ^CreateSecretRequest from-edn
  [arg]
  (global/strict! :gcp.secretmanager.v1/CreateSecretRequest arg :from-edn)
  (let [builder (CreateSecretRequest/newBuilder)]
    (when (some? (get arg :parent)) (.setParent builder (get arg :parent)))
    (when (some? (get arg :secret))
      (.setSecret builder (Secret/from-edn (get arg :secret))))
    (when (some? (get arg :secretId))
      (.setSecretId builder (get arg :secretId)))
    (.build builder)))

(defn to-edn
  [^CreateSecretRequest arg]
  {:post [(global/strict! :gcp.secretmanager.v1/CreateSecretRequest % :to-edn)]}
  (when arg
    (cond-> {:parent (.getParent arg),
             :secret (Secret/to-edn (.getSecret arg)),
             :secretId (.getSecretId arg)})))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nRequest message for\n[SecretManagerService.CreateSecret][google.cloud.secretmanager.v1.SecretManagerService.CreateSecret].\n</pre>\n\nProtobuf type {@code google.cloud.secretmanager.v1.CreateSecretRequest}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.secretmanager.v1/CreateSecretRequest}
   [:parent
    {:getter-doc
       "<pre>\nRequired. The resource name of the project to associate with the\n[Secret][google.cloud.secretmanager.v1.Secret], in the format `projects/&#42;`\nor `projects/&#42;&#47;locations/&#42;`.\n</pre>\n\n<code>\nstring parent = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }\n</code>\n\n@return The parent.",
     :setter-doc
       "<pre>\nRequired. The resource name of the project to associate with the\n[Secret][google.cloud.secretmanager.v1.Secret], in the format `projects/&#42;`\nor `projects/&#42;&#47;locations/&#42;`.\n</pre>\n\n<code>\nstring parent = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }\n</code>\n\n@param value The parent to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]
   [:secret
    {:getter-doc
       "<pre>\nRequired. A [Secret][google.cloud.secretmanager.v1.Secret] with initial\nfield values.\n</pre>\n\n<code>\n.google.cloud.secretmanager.v1.Secret secret = 3 [(.google.api.field_behavior) = REQUIRED];\n</code>\n\n@return The secret.",
     :setter-doc
       "<pre>\nRequired. A [Secret][google.cloud.secretmanager.v1.Secret] with initial\nfield values.\n</pre>\n\n<code>\n.google.cloud.secretmanager.v1.Secret secret = 3 [(.google.api.field_behavior) = REQUIRED];\n</code>"}
    :gcp.secretmanager.v1/Secret]
   [:secretId
    {:getter-doc
       "<pre>\nRequired. This must be unique within the project.\n\nA secret ID is a string with a maximum length of 255 characters and can\ncontain uppercase and lowercase letters, numerals, and the hyphen (`-`) and\nunderscore (`_`) characters.\n</pre>\n\n<code>string secret_id = 2 [(.google.api.field_behavior) = REQUIRED];</code>\n\n@return The secretId.",
     :setter-doc
       "<pre>\nRequired. This must be unique within the project.\n\nA secret ID is a string with a maximum length of 255 characters and can\ncontain uppercase and lowercase letters, numerals, and the hyphen (`-`) and\nunderscore (`_`) characters.\n</pre>\n\n<code>string secret_id = 2 [(.google.api.field_behavior) = REQUIRED];</code>\n\n@param value The secretId to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.secretmanager.v1.CreateSecretRequest"
                          {:gcp.secretmanager.v1/CreateSecretRequest schema})