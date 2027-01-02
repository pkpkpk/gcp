;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.secretmanager.v1.GetSecretVersionRequest
  {:doc
     "Request message for\n[SecretManagerService.GetSecretVersion][google.cloud.secretmanager.v1.SecretManagerService.GetSecretVersion].\n\nProtobuf type `google.cloud.secretmanager.v1.GetSecretVersionRequest`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.secretmanager.v1.GetSecretVersionRequest"
   :gcp.dev/certification
     {:base-seed 1798842896127
      :manifest "00d0783a-b182-587c-89df-22dc52210344"
      :passed-stages
        {:smoke 1798842896127 :standard 1798842896128 :stress 1798842896129}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:34:56.130758381Z"}}
  (:refer-clojure :only [cond-> declare defn get let some? when])
  (:require [gcp.global :as global])
  (:import [com.google.cloud.secretmanager.v1 GetSecretVersionRequest
            GetSecretVersionRequest$Builder]))

(declare from-edn to-edn)

(defn ^GetSecretVersionRequest from-edn
  [arg]
  (global/strict! :gcp.secretmanager.v1/GetSecretVersionRequest arg :from-edn)
  (let [builder (GetSecretVersionRequest/newBuilder)]
    (when (some? (get arg :name)) (.setName builder (get arg :name)))
    (.build builder)))

(defn to-edn
  [^GetSecretVersionRequest arg]
  (when arg
    (let [res (cond-> {:name (.getName arg)})]
      (global/strict! :gcp.secretmanager.v1/GetSecretVersionRequest res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Request message for\n[SecretManagerService.GetSecretVersion][google.cloud.secretmanager.v1.SecretManagerService.GetSecretVersion].\n\nProtobuf type `google.cloud.secretmanager.v1.GetSecretVersionRequest`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.secretmanager.v1/GetSecretVersionRequest}
   [:name
    {:doc
       "Required. The resource name of the\n[SecretVersion][google.cloud.secretmanager.v1.SecretVersion] in the format\n`projects/*/secrets/*/versions/*` or\n`projects/*/locations/*/secrets/*/versions/*`.\n\n`projects/*/secrets/*/versions/latest` or\n`projects/*/locations/*/secrets/*/versions/latest` is an alias to the most\nrecently created\n[SecretVersion][google.cloud.secretmanager.v1.SecretVersion].\n\n`string name = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }`"}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.secretmanager.v1.GetSecretVersionRequest"
                          {:gcp.secretmanager.v1/GetSecretVersionRequest
                             schema})