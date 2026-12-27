;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.secretmanager.v1.DestroySecretVersionRequest
  {:doc
     "<pre>\nRequest message for\n[SecretManagerService.DestroySecretVersion][google.cloud.secretmanager.v1.SecretManagerService.DestroySecretVersion].\n</pre>\n\nProtobuf type {@code google.cloud.secretmanager.v1.DestroySecretVersionRequest}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.secretmanager.v1.DestroySecretVersionRequest"
   :gcp.dev/certification
     {:base-seed 1798408890949
      :manifest "00d0783a-b182-587c-89df-22dc52210344"
      :passed-stages
        {:smoke 1798408890949 :standard 1798408890950 :stress 1798408890951}
      :protocol-hash
        "d7f465afe14d283333d0b500bc76bec60270d776c51cc012968b75af9ed60136"
      :timestamp "2026-12-27T22:01:33.911937280Z"}}
  (:require [gcp.global :as global])
  (:import [com.google.cloud.secretmanager.v1 DestroySecretVersionRequest
            DestroySecretVersionRequest$Builder]))

(declare from-edn to-edn)

(defn ^DestroySecretVersionRequest from-edn
  [arg]
  (global/strict! :gcp.secretmanager.v1/DestroySecretVersionRequest
                  arg
                  :from-edn)
  (let [builder (DestroySecretVersionRequest/newBuilder)]
    (when (some? (get arg :etag)) (.setEtag builder (get arg :etag)))
    (when (some? (get arg :name)) (.setName builder (get arg :name)))
    (.build builder)))

(defn to-edn
  [^DestroySecretVersionRequest arg]
  {:post [(global/strict! :gcp.secretmanager.v1/DestroySecretVersionRequest
                          %
                          :to-edn)]}
  (when arg
    (cond-> {:name (.getName arg)}
      (some->> (.getEtag arg)
               (not= ""))
        (assoc :etag (.getEtag arg)))))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nRequest message for\n[SecretManagerService.DestroySecretVersion][google.cloud.secretmanager.v1.SecretManagerService.DestroySecretVersion].\n</pre>\n\nProtobuf type {@code google.cloud.secretmanager.v1.DestroySecretVersionRequest}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.secretmanager.v1/DestroySecretVersionRequest}
   [:etag
    {:optional true,
     :getter-doc
       "<pre>\nOptional. Etag of the\n[SecretVersion][google.cloud.secretmanager.v1.SecretVersion]. The request\nsucceeds if it matches the etag of the currently stored secret version\nobject. If the etag is omitted, the request succeeds.\n</pre>\n\n<code>string etag = 2 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@return The etag.",
     :setter-doc
       "<pre>\nOptional. Etag of the\n[SecretVersion][google.cloud.secretmanager.v1.SecretVersion]. The request\nsucceeds if it matches the etag of the currently stored secret version\nobject. If the etag is omitted, the request succeeds.\n</pre>\n\n<code>string etag = 2 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@param value The etag to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]
   [:name
    {:getter-doc
       "<pre>\nRequired. The resource name of the\n[SecretVersion][google.cloud.secretmanager.v1.SecretVersion] to destroy in\nthe format `projects/&#42;&#47;secrets/&#42;&#47;versions/&#42;` or\n`projects/&#42;&#47;locations/&#42;&#47;secrets/&#42;&#47;versions/&#42;`.\n</pre>\n\n<code>\nstring name = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }\n</code>\n\n@return The name.",
     :setter-doc
       "<pre>\nRequired. The resource name of the\n[SecretVersion][google.cloud.secretmanager.v1.SecretVersion] to destroy in\nthe format `projects/&#42;&#47;secrets/&#42;&#47;versions/&#42;` or\n`projects/&#42;&#47;locations/&#42;&#47;secrets/&#42;&#47;versions/&#42;`.\n</pre>\n\n<code>\nstring name = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }\n</code>\n\n@param value The name to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.secretmanager.v1.DestroySecretVersionRequest"
                          {:gcp.secretmanager.v1/DestroySecretVersionRequest
                             schema})