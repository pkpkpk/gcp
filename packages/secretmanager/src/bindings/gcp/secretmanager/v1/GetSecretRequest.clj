;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.secretmanager.v1.GetSecretRequest
  {:doc
     "Request message for\n[SecretManagerService.GetSecret][google.cloud.secretmanager.v1.SecretManagerService.GetSecret].\n\nProtobuf type `google.cloud.secretmanager.v1.GetSecretRequest`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.secretmanager.v1.GetSecretRequest"
   :gcp.dev/certification
     {:base-seed 1798842896497
      :manifest "00d0783a-b182-587c-89df-22dc52210344"
      :passed-stages
        {:smoke 1798842896497 :standard 1798842896498 :stress 1798842896499}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:34:56.501250569Z"}}
  (:refer-clojure :only [cond-> declare defn get let some? when])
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
  (when arg
    (let [res (cond-> {:name (.getName arg)})]
      (global/strict! :gcp.secretmanager.v1/GetSecretRequest res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Request message for\n[SecretManagerService.GetSecret][google.cloud.secretmanager.v1.SecretManagerService.GetSecret].\n\nProtobuf type `google.cloud.secretmanager.v1.GetSecretRequest`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.secretmanager.v1/GetSecretRequest}
   [:name
    {:doc
       "Required. The resource name of the\n[Secret][google.cloud.secretmanager.v1.Secret], in the format\n`projects/*/secrets/*` or `projects/*/locations/*/secrets/*`.\n\n`string name = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }`"}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.secretmanager.v1.GetSecretRequest"
                          {:gcp.secretmanager.v1/GetSecretRequest schema})