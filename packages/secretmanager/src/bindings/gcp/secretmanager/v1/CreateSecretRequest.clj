;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.secretmanager.v1.CreateSecretRequest
  {:doc
     "Request message for\n[SecretManagerService.CreateSecret][google.cloud.secretmanager.v1.SecretManagerService.CreateSecret].\n\nProtobuf type `google.cloud.secretmanager.v1.CreateSecretRequest`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.secretmanager.v1.CreateSecretRequest"
   :gcp.dev/certification
     {:base-seed 1798842894664
      :manifest "00d0783a-b182-587c-89df-22dc52210344"
      :passed-stages
        {:smoke 1798842894664 :standard 1798842894665 :stress 1798842894666}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:34:54.749279930Z"}}
  (:refer-clojure :only [cond-> declare defn get let some? when])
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
  (when arg
    (let [res (cond-> {:parent (.getParent arg),
                       :secret (Secret/to-edn (.getSecret arg)),
                       :secretId (.getSecretId arg)})]
      (global/strict! :gcp.secretmanager.v1/CreateSecretRequest res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Request message for\n[SecretManagerService.CreateSecret][google.cloud.secretmanager.v1.SecretManagerService.CreateSecret].\n\nProtobuf type `google.cloud.secretmanager.v1.CreateSecretRequest`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.secretmanager.v1/CreateSecretRequest}
   [:parent
    {:doc
       "Required. The resource name of the project to associate with the\n[Secret][google.cloud.secretmanager.v1.Secret], in the format `projects/*`\nor `projects/*/locations/*`.\n\n`string parent = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }`"}
    [:string {:min 1, :gen/max 1}]]
   [:secret
    {:doc
       "Required. A [Secret][google.cloud.secretmanager.v1.Secret] with initial\nfield values.\n\n`.google.cloud.secretmanager.v1.Secret secret = 3 [(.google.api.field_behavior) = REQUIRED];`"}
    :gcp.secretmanager.v1/Secret]
   [:secretId
    {:doc
       "Required. This must be unique within the project.\n\nA secret ID is a string with a maximum length of 255 characters and can\ncontain uppercase and lowercase letters, numerals, and the hyphen (`-`) and\nunderscore (`_`) characters.\n\n`string secret_id = 2 [(.google.api.field_behavior) = REQUIRED];`"}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.secretmanager.v1.CreateSecretRequest"
                          {:gcp.secretmanager.v1/CreateSecretRequest schema})