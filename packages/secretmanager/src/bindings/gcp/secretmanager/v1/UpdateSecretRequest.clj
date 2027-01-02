;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.secretmanager.v1.UpdateSecretRequest
  {:doc
     "Request message for\n[SecretManagerService.UpdateSecret][google.cloud.secretmanager.v1.SecretManagerService.UpdateSecret].\n\nProtobuf type `google.cloud.secretmanager.v1.UpdateSecretRequest`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.secretmanager.v1.UpdateSecretRequest"
   :gcp.dev/certification
     {:base-seed 1798842896308
      :manifest "00d0783a-b182-587c-89df-22dc52210344"
      :passed-stages
        {:smoke 1798842896308 :standard 1798842896309 :stress 1798842896310}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:34:56.386102193Z"}}
  (:refer-clojure :only [cond-> declare defn get let some? when])
  (:require [gcp.foreign.com.google.protobuf :as protobuf]
            [gcp.global :as global]
            [gcp.secretmanager.v1.Secret :as Secret])
  (:import [com.google.cloud.secretmanager.v1 UpdateSecretRequest
            UpdateSecretRequest$Builder]
           [com.google.protobuf FieldMask]))

(declare from-edn to-edn)

(defn ^UpdateSecretRequest from-edn
  [arg]
  (global/strict! :gcp.secretmanager.v1/UpdateSecretRequest arg :from-edn)
  (let [builder (UpdateSecretRequest/newBuilder)]
    (when (some? (get arg :secret))
      (.setSecret builder (Secret/from-edn (get arg :secret))))
    (when (some? (get arg :updateMask))
      (.setUpdateMask builder
                      (protobuf/FieldMask-from-edn (get arg :updateMask))))
    (.build builder)))

(defn to-edn
  [^UpdateSecretRequest arg]
  (when arg
    (let [res (cond-> {:secret (Secret/to-edn (.getSecret arg)),
                       :updateMask (protobuf/FieldMask-to-edn (.getUpdateMask
                                                                arg))})]
      (global/strict! :gcp.secretmanager.v1/UpdateSecretRequest res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Request message for\n[SecretManagerService.UpdateSecret][google.cloud.secretmanager.v1.SecretManagerService.UpdateSecret].\n\nProtobuf type `google.cloud.secretmanager.v1.UpdateSecretRequest`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.secretmanager.v1/UpdateSecretRequest}
   [:secret
    {:doc
       "Required. [Secret][google.cloud.secretmanager.v1.Secret] with updated field\nvalues.\n\n`.google.cloud.secretmanager.v1.Secret secret = 1 [(.google.api.field_behavior) = REQUIRED];`"}
    :gcp.secretmanager.v1/Secret]
   [:updateMask
    {:doc
       "Required. Specifies the fields to be updated.\n\n`.google.protobuf.FieldMask update_mask = 2 [(.google.api.field_behavior) = REQUIRED];`"}
    :gcp.foreign.com.google.protobuf/FieldMask]])

(global/include-registry! "gcp.secretmanager.v1.UpdateSecretRequest"
                          {:gcp.secretmanager.v1/UpdateSecretRequest schema})