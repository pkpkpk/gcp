;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.secretmanager.v1.AccessSecretVersionResponse
  {:doc
     "<pre>\nResponse message for\n[SecretManagerService.AccessSecretVersion][google.cloud.secretmanager.v1.SecretManagerService.AccessSecretVersion].\n</pre>\n\nProtobuf type {@code google.cloud.secretmanager.v1.AccessSecretVersionResponse}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.secretmanager.v1.AccessSecretVersionResponse"
   :gcp.dev/certification
     {:base-seed 1798408906776
      :manifest "00d0783a-b182-587c-89df-22dc52210344"
      :passed-stages
        {:smoke 1798408906776 :standard 1798408906777 :stress 1798408906778}
      :protocol-hash
        "d7f465afe14d283333d0b500bc76bec60270d776c51cc012968b75af9ed60136"
      :timestamp "2026-12-27T22:01:49.712325137Z"}}
  (:require [gcp.global :as global]
            [gcp.secretmanager.v1.SecretPayload :as SecretPayload])
  (:import [com.google.cloud.secretmanager.v1 AccessSecretVersionResponse
            AccessSecretVersionResponse$Builder]))

(declare from-edn to-edn)

(defn ^AccessSecretVersionResponse from-edn
  [arg]
  (global/strict! :gcp.secretmanager.v1/AccessSecretVersionResponse
                  arg
                  :from-edn)
  (let [builder (AccessSecretVersionResponse/newBuilder)]
    (when (some? (get arg :name)) (.setName builder (get arg :name)))
    (when (some? (get arg :payload))
      (.setPayload builder (SecretPayload/from-edn (get arg :payload))))
    (.build builder)))

(defn to-edn
  [^AccessSecretVersionResponse arg]
  {:post [(global/strict! :gcp.secretmanager.v1/AccessSecretVersionResponse
                          %
                          :to-edn)]}
  (when arg
    (cond-> {}
      (some->> (.getName arg)
               (not= ""))
        (assoc :name (.getName arg))
      (.hasPayload arg) (assoc :payload
                          (SecretPayload/to-edn (.getPayload arg))))))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nResponse message for\n[SecretManagerService.AccessSecretVersion][google.cloud.secretmanager.v1.SecretManagerService.AccessSecretVersion].\n</pre>\n\nProtobuf type {@code google.cloud.secretmanager.v1.AccessSecretVersionResponse}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.secretmanager.v1/AccessSecretVersionResponse}
   [:name
    {:optional true,
     :getter-doc
       "<pre>\nThe resource name of the\n[SecretVersion][google.cloud.secretmanager.v1.SecretVersion] in the format\n`projects/&#42;&#47;secrets/&#42;&#47;versions/&#42;` or\n`projects/&#42;&#47;locations/&#42;&#47;secrets/&#42;&#47;versions/&#42;`.\n</pre>\n\n<code>string name = 1 [(.google.api.resource_reference) = { ... }</code>\n\n@return The name.",
     :setter-doc
       "<pre>\nThe resource name of the\n[SecretVersion][google.cloud.secretmanager.v1.SecretVersion] in the format\n`projects/&#42;&#47;secrets/&#42;&#47;versions/&#42;` or\n`projects/&#42;&#47;locations/&#42;&#47;secrets/&#42;&#47;versions/&#42;`.\n</pre>\n\n<code>string name = 1 [(.google.api.resource_reference) = { ... }</code>\n\n@param value The name to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]
   [:payload
    {:optional true,
     :getter-doc
       "<pre>\nSecret payload\n</pre>\n\n<code>.google.cloud.secretmanager.v1.SecretPayload payload = 2;</code>\n\n@return The payload.",
     :setter-doc
       "<pre>\nSecret payload\n</pre>\n\n<code>.google.cloud.secretmanager.v1.SecretPayload payload = 2;</code>"}
    :gcp.secretmanager.v1/SecretPayload]])

(global/include-registry! "gcp.secretmanager.v1.AccessSecretVersionResponse"
                          {:gcp.secretmanager.v1/AccessSecretVersionResponse
                             schema})