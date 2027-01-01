;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.secretmanager.v1.UpdateSecretRequest
  {:doc
     "<pre>\nRequest message for\n[SecretManagerService.UpdateSecret][google.cloud.secretmanager.v1.SecretManagerService.UpdateSecret].\n</pre>\n\nProtobuf type {@code google.cloud.secretmanager.v1.UpdateSecretRequest}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.secretmanager.v1.UpdateSecretRequest"
   :gcp.dev/certification
     {:base-seed 1798637267367
      :manifest "00d0783a-b182-587c-89df-22dc52210344"
      :passed-stages
        {:smoke 1798637267367 :standard 1798637267368 :stress 1798637267369}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:47.474272253Z"}}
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
      "<pre>\nRequest message for\n[SecretManagerService.UpdateSecret][google.cloud.secretmanager.v1.SecretManagerService.UpdateSecret].\n</pre>\n\nProtobuf type {@code google.cloud.secretmanager.v1.UpdateSecretRequest}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.secretmanager.v1/UpdateSecretRequest}
   [:secret
    {:getter-doc
       "<pre>\nRequired. [Secret][google.cloud.secretmanager.v1.Secret] with updated field\nvalues.\n</pre>\n\n<code>\n.google.cloud.secretmanager.v1.Secret secret = 1 [(.google.api.field_behavior) = REQUIRED];\n</code>\n\n@return The secret.",
     :setter-doc
       "<pre>\nRequired. [Secret][google.cloud.secretmanager.v1.Secret] with updated field\nvalues.\n</pre>\n\n<code>\n.google.cloud.secretmanager.v1.Secret secret = 1 [(.google.api.field_behavior) = REQUIRED];\n</code>"}
    :gcp.secretmanager.v1/Secret]
   [:updateMask
    {:getter-doc
       "<pre>\nRequired. Specifies the fields to be updated.\n</pre>\n\n<code>.google.protobuf.FieldMask update_mask = 2 [(.google.api.field_behavior) = REQUIRED];\n</code>\n\n@return The updateMask.",
     :setter-doc
       "<pre>\nRequired. Specifies the fields to be updated.\n</pre>\n\n<code>.google.protobuf.FieldMask update_mask = 2 [(.google.api.field_behavior) = REQUIRED];\n</code>"}
    :gcp.foreign.com.google.protobuf/FieldMask]])

(global/include-registry! "gcp.secretmanager.v1.UpdateSecretRequest"
                          {:gcp.secretmanager.v1/UpdateSecretRequest schema})