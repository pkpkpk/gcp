;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.secretmanager.v1.AccessSecretVersionRequest
  {:doc
     "<pre>\nRequest message for\n[SecretManagerService.AccessSecretVersion][google.cloud.secretmanager.v1.SecretManagerService.AccessSecretVersion].\n</pre>\n\nProtobuf type {@code google.cloud.secretmanager.v1.AccessSecretVersionRequest}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.secretmanager.v1.AccessSecretVersionRequest"
   :gcp.dev/certification
     {:base-seed 1798637266871
      :manifest "00d0783a-b182-587c-89df-22dc52210344"
      :passed-stages
        {:smoke 1798637266871 :standard 1798637266872 :stress 1798637266873}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:46.874430720Z"}}
  (:refer-clojure :only [cond-> declare defn get let some? when])
  (:require [gcp.global :as global])
  (:import [com.google.cloud.secretmanager.v1 AccessSecretVersionRequest
            AccessSecretVersionRequest$Builder]))

(declare from-edn to-edn)

(defn ^AccessSecretVersionRequest from-edn
  [arg]
  (global/strict! :gcp.secretmanager.v1/AccessSecretVersionRequest
                  arg
                  :from-edn)
  (let [builder (AccessSecretVersionRequest/newBuilder)]
    (when (some? (get arg :name)) (.setName builder (get arg :name)))
    (.build builder)))

(defn to-edn
  [^AccessSecretVersionRequest arg]
  (when arg
    (let [res (cond-> {:name (.getName arg)})]
      (global/strict! :gcp.secretmanager.v1/AccessSecretVersionRequest
                      res
                      :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nRequest message for\n[SecretManagerService.AccessSecretVersion][google.cloud.secretmanager.v1.SecretManagerService.AccessSecretVersion].\n</pre>\n\nProtobuf type {@code google.cloud.secretmanager.v1.AccessSecretVersionRequest}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.secretmanager.v1/AccessSecretVersionRequest}
   [:name
    {:getter-doc
       "<pre>\nRequired. The resource name of the\n[SecretVersion][google.cloud.secretmanager.v1.SecretVersion] in the format\n`projects/&#42;&#47;secrets/&#42;&#47;versions/&#42;` or\n`projects/&#42;&#47;locations/&#42;&#47;secrets/&#42;&#47;versions/&#42;`.\n\n`projects/&#42;&#47;secrets/&#42;&#47;versions/latest` or\n`projects/&#42;&#47;locations/&#42;&#47;secrets/&#42;&#47;versions/latest` is an alias to the most\nrecently created\n[SecretVersion][google.cloud.secretmanager.v1.SecretVersion].\n</pre>\n\n<code>\nstring name = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }\n</code>\n\n@return The name.",
     :setter-doc
       "<pre>\nRequired. The resource name of the\n[SecretVersion][google.cloud.secretmanager.v1.SecretVersion] in the format\n`projects/&#42;&#47;secrets/&#42;&#47;versions/&#42;` or\n`projects/&#42;&#47;locations/&#42;&#47;secrets/&#42;&#47;versions/&#42;`.\n\n`projects/&#42;&#47;secrets/&#42;&#47;versions/latest` or\n`projects/&#42;&#47;locations/&#42;&#47;secrets/&#42;&#47;versions/latest` is an alias to the most\nrecently created\n[SecretVersion][google.cloud.secretmanager.v1.SecretVersion].\n</pre>\n\n<code>\nstring name = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }\n</code>\n\n@param value The name to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.secretmanager.v1.AccessSecretVersionRequest"
                          {:gcp.secretmanager.v1/AccessSecretVersionRequest
                             schema})