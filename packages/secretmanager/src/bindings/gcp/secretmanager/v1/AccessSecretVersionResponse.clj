;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.secretmanager.v1.AccessSecretVersionResponse
  {:doc
     "Response message for\n[SecretManagerService.AccessSecretVersion][google.cloud.secretmanager.v1.SecretManagerService.AccessSecretVersion].\n\nProtobuf type `google.cloud.secretmanager.v1.AccessSecretVersionResponse`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.secretmanager.v1.AccessSecretVersionResponse"
   :gcp.dev/certification
     {:base-seed 1798842895002
      :manifest "00d0783a-b182-587c-89df-22dc52210344"
      :passed-stages
        {:smoke 1798842895002 :standard 1798842895003 :stress 1798842895004}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:34:55.019089818Z"}}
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
      "Response message for\n[SecretManagerService.AccessSecretVersion][google.cloud.secretmanager.v1.SecretManagerService.AccessSecretVersion].\n\nProtobuf type `google.cloud.secretmanager.v1.AccessSecretVersionResponse`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.secretmanager.v1/AccessSecretVersionResponse}
   [:name
    {:optional true,
     :doc
       "The resource name of the\n[SecretVersion][google.cloud.secretmanager.v1.SecretVersion] in the format\n`projects/*/secrets/*/versions/*` or\n`projects/*/locations/*/secrets/*/versions/*`.\n\n`string name = 1 [(.google.api.resource_reference) = { ... }`"}
    [:string {:min 1, :gen/max 1}]]
   [:payload
    {:optional true,
     :doc
       "Secret payload\n\n`.google.cloud.secretmanager.v1.SecretPayload payload = 2;`"}
    :gcp.secretmanager.v1/SecretPayload]])

(global/include-registry! "gcp.secretmanager.v1.AccessSecretVersionResponse"
                          {:gcp.secretmanager.v1/AccessSecretVersionResponse
                             schema})