;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.secretmanager.v1.DeleteSecretRequest
  {:doc
     "<pre>\nRequest message for\n[SecretManagerService.DeleteSecret][google.cloud.secretmanager.v1.SecretManagerService.DeleteSecret].\n</pre>\n\nProtobuf type {@code google.cloud.secretmanager.v1.DeleteSecretRequest}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.secretmanager.v1.DeleteSecretRequest"
   :gcp.dev/certification
     {:base-seed 1798408925547
      :manifest "00d0783a-b182-587c-89df-22dc52210344"
      :passed-stages
        {:smoke 1798408925547 :standard 1798408925548 :stress 1798408925549}
      :protocol-hash
        "d7f465afe14d283333d0b500bc76bec60270d776c51cc012968b75af9ed60136"
      :timestamp "2026-12-27T22:02:08.357944069Z"}}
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
  {:post [(global/strict! :gcp.secretmanager.v1/DeleteSecretRequest % :to-edn)]}
  (when arg
    (cond-> {:name (.getName arg)}
      (some->> (.getEtag arg)
               (not= ""))
        (assoc :etag (.getEtag arg)))))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nRequest message for\n[SecretManagerService.DeleteSecret][google.cloud.secretmanager.v1.SecretManagerService.DeleteSecret].\n</pre>\n\nProtobuf type {@code google.cloud.secretmanager.v1.DeleteSecretRequest}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.secretmanager.v1/DeleteSecretRequest}
   [:etag
    {:optional true,
     :getter-doc
       "<pre>\nOptional. Etag of the [Secret][google.cloud.secretmanager.v1.Secret]. The\nrequest succeeds if it matches the etag of the currently stored secret\nobject. If the etag is omitted, the request succeeds.\n</pre>\n\n<code>string etag = 2 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@return The etag.",
     :setter-doc
       "<pre>\nOptional. Etag of the [Secret][google.cloud.secretmanager.v1.Secret]. The\nrequest succeeds if it matches the etag of the currently stored secret\nobject. If the etag is omitted, the request succeeds.\n</pre>\n\n<code>string etag = 2 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@param value The etag to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]
   [:name
    {:getter-doc
       "<pre>\nRequired. The resource name of the\n[Secret][google.cloud.secretmanager.v1.Secret] to delete in the format\n`projects/&#42;&#47;secrets/&#42;`.\n</pre>\n\n<code>\nstring name = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }\n</code>\n\n@return The name.",
     :setter-doc
       "<pre>\nRequired. The resource name of the\n[Secret][google.cloud.secretmanager.v1.Secret] to delete in the format\n`projects/&#42;&#47;secrets/&#42;`.\n</pre>\n\n<code>\nstring name = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }\n</code>\n\n@param value The name to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.secretmanager.v1.DeleteSecretRequest"
                          {:gcp.secretmanager.v1/DeleteSecretRequest schema})