;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.run.v2.SecretKeySelector
  {:doc
     "<pre>\nSecretEnvVarSource represents a source for the value of an EnvVar.\n</pre>\n\nProtobuf type {@code google.cloud.run.v2.SecretKeySelector}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.run.v2.SecretKeySelector"
   :gcp.dev/certification
     {:base-seed 1798408264780
      :manifest "2ad371e3-8fca-5274-85f8-56b6923093d1"
      :passed-stages
        {:smoke 1798408264780 :standard 1798408264781 :stress 1798408264782}
      :protocol-hash
        "d7f465afe14d283333d0b500bc76bec60270d776c51cc012968b75af9ed60136"
      :timestamp "2026-12-27T21:51:07.321993340Z"}}
  (:require [gcp.global :as global])
  (:import [com.google.cloud.run.v2 SecretKeySelector
            SecretKeySelector$Builder]))

(declare from-edn to-edn)

(defn ^SecretKeySelector from-edn
  [arg]
  (global/strict! :gcp.run.v2/SecretKeySelector arg :from-edn)
  (let [builder (SecretKeySelector/newBuilder)]
    (when (some? (get arg :secret)) (.setSecret builder (get arg :secret)))
    (when (some? (get arg :version)) (.setVersion builder (get arg :version)))
    (.build builder)))

(defn to-edn
  [^SecretKeySelector arg]
  {:post [(global/strict! :gcp.run.v2/SecretKeySelector % :to-edn)]}
  (when arg
    (cond-> {:secret (.getSecret arg)}
      (some->> (.getVersion arg)
               (not= ""))
        (assoc :version (.getVersion arg)))))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nSecretEnvVarSource represents a source for the value of an EnvVar.\n</pre>\n\nProtobuf type {@code google.cloud.run.v2.SecretKeySelector}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.run.v2/SecretKeySelector}
   [:secret
    {:getter-doc
       "<pre>\nRequired. The name of the secret in Cloud Secret Manager.\nFormat: {secret_name} if the secret is in the same project.\nprojects/{project}/secrets/{secret_name} if the secret is\nin a different project.\n</pre>\n\n<code>\nstring secret = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }\n</code>\n\n@return The secret.",
     :setter-doc
       "<pre>\nRequired. The name of the secret in Cloud Secret Manager.\nFormat: {secret_name} if the secret is in the same project.\nprojects/{project}/secrets/{secret_name} if the secret is\nin a different project.\n</pre>\n\n<code>\nstring secret = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }\n</code>\n\n@param value The secret to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]
   [:version
    {:optional true,
     :getter-doc
       "<pre>\nThe Cloud Secret Manager secret version.\nCan be 'latest' for the latest version, an integer for a specific version,\nor a version alias.\n</pre>\n\n<code>string version = 2 [(.google.api.resource_reference) = { ... }</code>\n\n@return The version.",
     :setter-doc
       "<pre>\nThe Cloud Secret Manager secret version.\nCan be 'latest' for the latest version, an integer for a specific version,\nor a version alias.\n</pre>\n\n<code>string version = 2 [(.google.api.resource_reference) = { ... }</code>\n\n@param value The version to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.run.v2.SecretKeySelector"
                          {:gcp.run.v2/SecretKeySelector schema})