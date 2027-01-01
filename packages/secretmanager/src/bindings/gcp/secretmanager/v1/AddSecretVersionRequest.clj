;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.secretmanager.v1.AddSecretVersionRequest
  {:doc
     "<pre>\nRequest message for\n[SecretManagerService.AddSecretVersion][google.cloud.secretmanager.v1.SecretManagerService.AddSecretVersion].\n</pre>\n\nProtobuf type {@code google.cloud.secretmanager.v1.AddSecretVersionRequest}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.secretmanager.v1.AddSecretVersionRequest"
   :gcp.dev/certification
     {:base-seed 1798637266492
      :manifest "00d0783a-b182-587c-89df-22dc52210344"
      :passed-stages
        {:smoke 1798637266492 :standard 1798637266493 :stress 1798637266494}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:46.512068594Z"}}
  (:refer-clojure :only [cond-> declare defn get let some? when])
  (:require [gcp.global :as global]
            [gcp.secretmanager.v1.SecretPayload :as SecretPayload])
  (:import [com.google.cloud.secretmanager.v1 AddSecretVersionRequest
            AddSecretVersionRequest$Builder]))

(declare from-edn to-edn)

(defn ^AddSecretVersionRequest from-edn
  [arg]
  (global/strict! :gcp.secretmanager.v1/AddSecretVersionRequest arg :from-edn)
  (let [builder (AddSecretVersionRequest/newBuilder)]
    (when (some? (get arg :parent)) (.setParent builder (get arg :parent)))
    (when (some? (get arg :payload))
      (.setPayload builder (SecretPayload/from-edn (get arg :payload))))
    (.build builder)))

(defn to-edn
  [^AddSecretVersionRequest arg]
  (when arg
    (let [res (cond-> {:parent (.getParent arg),
                       :payload (SecretPayload/to-edn (.getPayload arg))})]
      (global/strict! :gcp.secretmanager.v1/AddSecretVersionRequest res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nRequest message for\n[SecretManagerService.AddSecretVersion][google.cloud.secretmanager.v1.SecretManagerService.AddSecretVersion].\n</pre>\n\nProtobuf type {@code google.cloud.secretmanager.v1.AddSecretVersionRequest}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.secretmanager.v1/AddSecretVersionRequest}
   [:parent
    {:getter-doc
       "<pre>\nRequired. The resource name of the\n[Secret][google.cloud.secretmanager.v1.Secret] to associate with the\n[SecretVersion][google.cloud.secretmanager.v1.SecretVersion] in the format\n`projects/&#42;&#47;secrets/&#42;` or `projects/&#42;&#47;locations/&#42;&#47;secrets/&#42;`.\n</pre>\n\n<code>\nstring parent = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }\n</code>\n\n@return The parent.",
     :setter-doc
       "<pre>\nRequired. The resource name of the\n[Secret][google.cloud.secretmanager.v1.Secret] to associate with the\n[SecretVersion][google.cloud.secretmanager.v1.SecretVersion] in the format\n`projects/&#42;&#47;secrets/&#42;` or `projects/&#42;&#47;locations/&#42;&#47;secrets/&#42;`.\n</pre>\n\n<code>\nstring parent = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }\n</code>\n\n@param value The parent to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]
   [:payload
    {:getter-doc
       "<pre>\nRequired. The secret payload of the\n[SecretVersion][google.cloud.secretmanager.v1.SecretVersion].\n</pre>\n\n<code>\n.google.cloud.secretmanager.v1.SecretPayload payload = 2 [(.google.api.field_behavior) = REQUIRED];\n</code>\n\n@return The payload.",
     :setter-doc
       "<pre>\nRequired. The secret payload of the\n[SecretVersion][google.cloud.secretmanager.v1.SecretVersion].\n</pre>\n\n<code>\n.google.cloud.secretmanager.v1.SecretPayload payload = 2 [(.google.api.field_behavior) = REQUIRED];\n</code>"}
    :gcp.secretmanager.v1/SecretPayload]])

(global/include-registry! "gcp.secretmanager.v1.AddSecretVersionRequest"
                          {:gcp.secretmanager.v1/AddSecretVersionRequest
                             schema})