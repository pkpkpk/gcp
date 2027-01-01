;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.iam-credentials.v1.SignBlobRequest
  {:doc "Protobuf type {@code google.iam.credentials.v1.SignBlobRequest}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.iam.credentials.v1.SignBlobRequest"
   :gcp.dev/certification
     {:base-seed 1798637258987
      :manifest "21899321-1b05-5410-81cc-6cf12d289606"
      :passed-stages
        {:smoke 1798637258987 :standard 1798637258988 :stress 1798637258989}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:39.009657047Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let seq some? when])
  (:require [gcp.foreign.com.google.protobuf :as protobuf]
            [gcp.global :as global])
  (:import [com.google.cloud.iam.credentials.v1 SignBlobRequest
            SignBlobRequest$Builder]
           [com.google.protobuf ByteString ProtocolStringList]))

(declare from-edn to-edn)

(defn ^SignBlobRequest from-edn
  [arg]
  (global/strict! :gcp.iam-credentials.v1/SignBlobRequest arg :from-edn)
  (let [builder (SignBlobRequest/newBuilder)]
    (when (seq (get arg :delegates))
      (.addAllDelegates builder (seq (get arg :delegates))))
    (when (some? (get arg :name)) (.setName builder (get arg :name)))
    (when (some? (get arg :payload))
      (.setPayload builder (protobuf/ByteString-from-edn (get arg :payload))))
    (.build builder)))

(defn to-edn
  [^SignBlobRequest arg]
  (when arg
    (let [res (cond-> {:name (.getName arg),
                       :payload (protobuf/ByteString-to-edn (.getPayload arg))}
                (seq (.getDelegatesList arg))
                  (assoc :delegates
                    (protobuf/ProtocolStringList-to-edn (.getDelegatesList
                                                          arg))))]
      (global/strict! :gcp.iam-credentials.v1/SignBlobRequest res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc "Protobuf type {@code google.iam.credentials.v1.SignBlobRequest}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.iam-credentials.v1/SignBlobRequest}
   [:delegates
    {:optional true,
     :getter-doc
       "<pre>\nThe sequence of service accounts in a delegation chain. Each service\naccount must be granted the `roles/iam.serviceAccountTokenCreator` role\non its next service account in the chain. The last service account in the\nchain must be granted the `roles/iam.serviceAccountTokenCreator` role\non the service account that is specified in the `name` field of the\nrequest.\n\nThe delegates must have the following format:\n`projects/-/serviceAccounts/{ACCOUNT_EMAIL_OR_UNIQUEID}`. The `-` wildcard\ncharacter is required; replacing it with a project ID is invalid.\n</pre>\n\n<code>repeated string delegates = 3;</code>\n\n@return A list containing the delegates.",
     :setter-doc
       "<pre>\nThe sequence of service accounts in a delegation chain. Each service\naccount must be granted the `roles/iam.serviceAccountTokenCreator` role\non its next service account in the chain. The last service account in the\nchain must be granted the `roles/iam.serviceAccountTokenCreator` role\non the service account that is specified in the `name` field of the\nrequest.\n\nThe delegates must have the following format:\n`projects/-/serviceAccounts/{ACCOUNT_EMAIL_OR_UNIQUEID}`. The `-` wildcard\ncharacter is required; replacing it with a project ID is invalid.\n</pre>\n\n<code>repeated string delegates = 3;</code>\n\n@param values The delegates to add.\n@return This builder for chaining."}
    :gcp.foreign.com.google.protobuf/ProtocolStringList]
   [:name
    {:getter-doc
       "<pre>\nRequired. The resource name of the service account for which the credentials\nare requested, in the following format:\n`projects/-/serviceAccounts/{ACCOUNT_EMAIL_OR_UNIQUEID}`. The `-` wildcard\ncharacter is required; replacing it with a project ID is invalid.\n</pre>\n\n<code>\nstring name = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }\n</code>\n\n@return The name.",
     :setter-doc
       "<pre>\nRequired. The resource name of the service account for which the credentials\nare requested, in the following format:\n`projects/-/serviceAccounts/{ACCOUNT_EMAIL_OR_UNIQUEID}`. The `-` wildcard\ncharacter is required; replacing it with a project ID is invalid.\n</pre>\n\n<code>\nstring name = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }\n</code>\n\n@param value The name to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]
   [:payload
    {:getter-doc
       "<pre>\nRequired. The bytes to sign.\n</pre>\n\n<code>bytes payload = 5 [(.google.api.field_behavior) = REQUIRED];</code>\n\n@return The payload.",
     :setter-doc
       "<pre>\nRequired. The bytes to sign.\n</pre>\n\n<code>bytes payload = 5 [(.google.api.field_behavior) = REQUIRED];</code>\n\n@param value The payload to set.\n@return This builder for chaining."}
    :gcp.foreign.com.google.protobuf/ByteString]])

(global/include-registry! "gcp.iam-credentials.v1.SignBlobRequest"
                          {:gcp.iam-credentials.v1/SignBlobRequest schema})