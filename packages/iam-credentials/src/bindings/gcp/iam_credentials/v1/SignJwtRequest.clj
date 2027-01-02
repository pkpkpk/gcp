;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.iam-credentials.v1.SignJwtRequest
  {:doc "Protobuf type `google.iam.credentials.v1.SignJwtRequest`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.iam.credentials.v1.SignJwtRequest"
   :gcp.dev/certification
     {:base-seed 1798842873068
      :manifest "21899321-1b05-5410-81cc-6cf12d289606"
      :passed-stages
        {:smoke 1798842873068 :standard 1798842873069 :stress 1798842873070}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:34:33.078627853Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let seq some? when])
  (:require [gcp.foreign.com.google.protobuf :as protobuf]
            [gcp.global :as global])
  (:import [com.google.cloud.iam.credentials.v1 SignJwtRequest
            SignJwtRequest$Builder]
           [com.google.protobuf ProtocolStringList]))

(declare from-edn to-edn)

(defn ^SignJwtRequest from-edn
  [arg]
  (global/strict! :gcp.iam-credentials.v1/SignJwtRequest arg :from-edn)
  (let [builder (SignJwtRequest/newBuilder)]
    (when (seq (get arg :delegates))
      (.addAllDelegates builder (seq (get arg :delegates))))
    (when (some? (get arg :name)) (.setName builder (get arg :name)))
    (when (some? (get arg :payload)) (.setPayload builder (get arg :payload)))
    (.build builder)))

(defn to-edn
  [^SignJwtRequest arg]
  (when arg
    (let [res (cond-> {:name (.getName arg), :payload (.getPayload arg)}
                (seq (.getDelegatesList arg))
                  (assoc :delegates
                    (protobuf/ProtocolStringList-to-edn (.getDelegatesList
                                                          arg))))]
      (global/strict! :gcp.iam-credentials.v1/SignJwtRequest res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc "Protobuf type `google.iam.credentials.v1.SignJwtRequest`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.iam-credentials.v1/SignJwtRequest}
   [:delegates
    {:optional true,
     :doc
       "The sequence of service accounts in a delegation chain. Each service\naccount must be granted the `roles/iam.serviceAccountTokenCreator` role\non its next service account in the chain. The last service account in the\nchain must be granted the `roles/iam.serviceAccountTokenCreator` role\non the service account that is specified in the `name` field of the\nrequest.\n\nThe delegates must have the following format:\n`projects/-/serviceAccounts/{ACCOUNT_EMAIL_OR_UNIQUEID}`. The `-` wildcard\ncharacter is required; replacing it with a project ID is invalid.\n\n`repeated string delegates = 3;`"}
    :gcp.foreign.com.google.protobuf/ProtocolStringList]
   [:name
    {:doc
       "Required. The resource name of the service account for which the credentials\nare requested, in the following format:\n`projects/-/serviceAccounts/{ACCOUNT_EMAIL_OR_UNIQUEID}`. The `-` wildcard\ncharacter is required; replacing it with a project ID is invalid.\n\n`string name = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }`"}
    [:string {:min 1, :gen/max 1}]]
   [:payload
    {:doc
       "Required. The JWT payload to sign: a JSON object that contains a JWT Claims Set.\n\n`string payload = 5 [(.google.api.field_behavior) = REQUIRED];`"}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.iam-credentials.v1.SignJwtRequest"
                          {:gcp.iam-credentials.v1/SignJwtRequest schema})