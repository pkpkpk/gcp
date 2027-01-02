;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.secretmanager.v1.DeleteSecretRequest
  {:doc
     "Request message for\n[SecretManagerService.DeleteSecret][google.cloud.secretmanager.v1.SecretManagerService.DeleteSecret].\n\nProtobuf type `google.cloud.secretmanager.v1.DeleteSecretRequest`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.secretmanager.v1.DeleteSecretRequest"
   :gcp.dev/certification
     {:base-seed 1798842895274
      :manifest "00d0783a-b182-587c-89df-22dc52210344"
      :passed-stages
        {:smoke 1798842895274 :standard 1798842895275 :stress 1798842895276}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:34:55.278027074Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let not= some->> some? when])
  (:require [gcp.global :as global])
  (:import [com.google.cloud.secretmanager.v1 DeleteSecretRequest
            DeleteSecretRequest$Builder]))

(declare from-edn to-edn)

(defn ^DeleteSecretRequest from-edn
  [arg]
  (global/strict! :gcp.secretmanager.v1/DeleteSecretRequest arg :from-edn)
  (let [builder (DeleteSecretRequest/newBuilder)]
    (when (some? (get arg :etag)) (.setEtag builder (get arg :etag)))
    (when (some? (get arg :name)) (.setName builder (get arg :name)))
    (.build builder)))

(defn to-edn
  [^DeleteSecretRequest arg]
  (when arg
    (let [res (cond-> {:name (.getName arg)}
                (some->> (.getEtag arg)
                         (not= ""))
                  (assoc :etag (.getEtag arg)))]
      (global/strict! :gcp.secretmanager.v1/DeleteSecretRequest res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Request message for\n[SecretManagerService.DeleteSecret][google.cloud.secretmanager.v1.SecretManagerService.DeleteSecret].\n\nProtobuf type `google.cloud.secretmanager.v1.DeleteSecretRequest`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.secretmanager.v1/DeleteSecretRequest}
   [:etag
    {:optional true,
     :doc
       "Optional. Etag of the [Secret][google.cloud.secretmanager.v1.Secret]. The\nrequest succeeds if it matches the etag of the currently stored secret\nobject. If the etag is omitted, the request succeeds.\n\n`string etag = 2 [(.google.api.field_behavior) = OPTIONAL];`"}
    [:string {:min 1, :gen/max 1}]]
   [:name
    {:doc
       "Required. The resource name of the\n[Secret][google.cloud.secretmanager.v1.Secret] to delete in the format\n`projects/*/secrets/*`.\n\n`string name = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }`"}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.secretmanager.v1.DeleteSecretRequest"
                          {:gcp.secretmanager.v1/DeleteSecretRequest schema})