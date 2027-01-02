;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.secretmanager.v1.RotateSecretRequest
  {:doc
     "Request message for\n[SecretManagerService.RotateSecret][google.cloud.secretmanager.v1.SecretManagerService.RotateSecret].\n\nProtobuf type `google.cloud.secretmanager.v1.RotateSecretRequest`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.secretmanager.v1.RotateSecretRequest"
   :gcp.dev/certification
     {:base-seed 1798842896270
      :manifest "00d0783a-b182-587c-89df-22dc52210344"
      :passed-stages
        {:smoke 1798842896270 :standard 1798842896271 :stress 1798842896272}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:34:56.273781813Z"}}
  (:refer-clojure :only [cond-> declare defn get let some? when])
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
  (when arg
    (let [res (cond-> {:parent (.getParent arg)})]
      (global/strict! :gcp.secretmanager.v1/RotateSecretRequest res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Request message for\n[SecretManagerService.RotateSecret][google.cloud.secretmanager.v1.SecretManagerService.RotateSecret].\n\nProtobuf type `google.cloud.secretmanager.v1.RotateSecretRequest`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.secretmanager.v1/RotateSecretRequest}
   [:parent
    {:doc
       "Required. The resource name of the\n[Secret][google.cloud.secretmanager.v1.Secret] to associate with the\n[SecretVersion][google.cloud.secretmanager.v1.SecretVersion] in the format\n`projects/*/secrets/*` or `projects/*/locations/*/secrets/*`.\n\n`string parent = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }`"}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.secretmanager.v1.RotateSecretRequest"
                          {:gcp.secretmanager.v1/RotateSecretRequest schema})