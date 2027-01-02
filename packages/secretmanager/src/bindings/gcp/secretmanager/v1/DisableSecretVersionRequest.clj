;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.secretmanager.v1.DisableSecretVersionRequest
  {:doc
     "Request message for\n[SecretManagerService.DisableSecretVersion][google.cloud.secretmanager.v1.SecretManagerService.DisableSecretVersion].\n\nProtobuf type `google.cloud.secretmanager.v1.DisableSecretVersionRequest`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.secretmanager.v1.DisableSecretVersionRequest"
   :gcp.dev/certification
     {:base-seed 1798842895916
      :manifest "00d0783a-b182-587c-89df-22dc52210344"
      :passed-stages
        {:smoke 1798842895916 :standard 1798842895917 :stress 1798842895918}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:34:55.920544151Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let not= some->> some? when])
  (:require [gcp.global :as global])
  (:import [com.google.cloud.secretmanager.v1 DisableSecretVersionRequest
            DisableSecretVersionRequest$Builder]))

(declare from-edn to-edn)

(defn ^DisableSecretVersionRequest from-edn
  [arg]
  (global/strict! :gcp.secretmanager.v1/DisableSecretVersionRequest
                  arg
                  :from-edn)
  (let [builder (DisableSecretVersionRequest/newBuilder)]
    (when (some? (get arg :etag)) (.setEtag builder (get arg :etag)))
    (when (some? (get arg :name)) (.setName builder (get arg :name)))
    (.build builder)))

(defn to-edn
  [^DisableSecretVersionRequest arg]
  (when arg
    (let [res (cond-> {:name (.getName arg)}
                (some->> (.getEtag arg)
                         (not= ""))
                  (assoc :etag (.getEtag arg)))]
      (global/strict! :gcp.secretmanager.v1/DisableSecretVersionRequest
                      res
                      :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Request message for\n[SecretManagerService.DisableSecretVersion][google.cloud.secretmanager.v1.SecretManagerService.DisableSecretVersion].\n\nProtobuf type `google.cloud.secretmanager.v1.DisableSecretVersionRequest`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.secretmanager.v1/DisableSecretVersionRequest}
   [:etag
    {:optional true,
     :doc
       "Optional. Etag of the\n[SecretVersion][google.cloud.secretmanager.v1.SecretVersion]. The request\nsucceeds if it matches the etag of the currently stored secret version\nobject. If the etag is omitted, the request succeeds.\n\n`string etag = 2 [(.google.api.field_behavior) = OPTIONAL];`"}
    [:string {:min 1, :gen/max 1}]]
   [:name
    {:doc
       "Required. The resource name of the\n[SecretVersion][google.cloud.secretmanager.v1.SecretVersion] to disable in\nthe format `projects/*/secrets/*/versions/*` or\n`projects/*/locations/*/secrets/*/versions/*`.\n\n`string name = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }`"}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.secretmanager.v1.DisableSecretVersionRequest"
                          {:gcp.secretmanager.v1/DisableSecretVersionRequest
                             schema})