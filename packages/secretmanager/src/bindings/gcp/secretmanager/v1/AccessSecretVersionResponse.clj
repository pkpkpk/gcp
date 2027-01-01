;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.secretmanager.v1.AccessSecretVersionResponse
  {:doc
     "<pre>\nResponse message for\n[SecretManagerService.AccessSecretVersion][google.cloud.secretmanager.v1.SecretManagerService.AccessSecretVersion].\n</pre>\n\nProtobuf type {@code google.cloud.secretmanager.v1.AccessSecretVersionResponse}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.secretmanager.v1.AccessSecretVersionResponse"
   :gcp.dev/certification
     {:base-seed 1798637266316
      :manifest "00d0783a-b182-587c-89df-22dc52210344"
      :passed-stages
        {:smoke 1798637266316 :standard 1798637266317 :stress 1798637266318}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:46.332831028Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let not= some->> some? when])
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
  (when arg
    (let [res (cond-> {}
                (some->> (.getName arg)
                         (not= ""))
                  (assoc :name (.getName arg))
                (.hasPayload arg) (assoc :payload
                                    (SecretPayload/to-edn (.getPayload arg))))]
      (global/strict! :gcp.secretmanager.v1/AccessSecretVersionResponse
                      res
                      :to-edn)
      res)))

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