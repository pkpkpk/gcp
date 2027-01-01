;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.iam-credentials.v1.GenerateAccessTokenRequest
  {:doc
     "Protobuf type {@code google.iam.credentials.v1.GenerateAccessTokenRequest}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.iam.credentials.v1.GenerateAccessTokenRequest"
   :gcp.dev/certification
     {:base-seed 1798637258809
      :manifest "21899321-1b05-5410-81cc-6cf12d289606"
      :passed-stages
        {:smoke 1798637258809 :standard 1798637258810 :stress 1798637258811}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:38.830683698Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let seq some? when])
  (:require [gcp.foreign.com.google.protobuf :as protobuf]
            [gcp.global :as global])
  (:import [com.google.cloud.iam.credentials.v1 GenerateAccessTokenRequest
            GenerateAccessTokenRequest$Builder]
           [com.google.protobuf Duration ProtocolStringList]))

(declare from-edn to-edn)

(defn ^GenerateAccessTokenRequest from-edn
  [arg]
  (global/strict! :gcp.iam-credentials.v1/GenerateAccessTokenRequest
                  arg
                  :from-edn)
  (let [builder (GenerateAccessTokenRequest/newBuilder)]
    (when (seq (get arg :delegates))
      (.addAllDelegates builder (seq (get arg :delegates))))
    (when (some? (get arg :lifetime))
      (.setLifetime builder (protobuf/Duration-from-edn (get arg :lifetime))))
    (when (some? (get arg :name)) (.setName builder (get arg :name)))
    (when (seq (get arg :scope)) (.addAllScope builder (seq (get arg :scope))))
    (.build builder)))

(defn to-edn
  [^GenerateAccessTokenRequest arg]
  (when arg
    (let [res (cond-> {:name (.getName arg),
                       :scope (protobuf/ProtocolStringList-to-edn (.getScopeList
                                                                    arg))}
                (seq (.getDelegatesList arg))
                  (assoc :delegates
                    (protobuf/ProtocolStringList-to-edn (.getDelegatesList
                                                          arg)))
                (.hasLifetime arg) (assoc :lifetime
                                     (protobuf/Duration-to-edn (.getLifetime
                                                                 arg))))]
      (global/strict! :gcp.iam-credentials.v1/GenerateAccessTokenRequest
                      res
                      :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Protobuf type {@code google.iam.credentials.v1.GenerateAccessTokenRequest}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.iam-credentials.v1/GenerateAccessTokenRequest}
   [:delegates
    {:optional true,
     :getter-doc
       "<pre>\nThe sequence of service accounts in a delegation chain. Each service\naccount must be granted the `roles/iam.serviceAccountTokenCreator` role\non its next service account in the chain. The last service account in the\nchain must be granted the `roles/iam.serviceAccountTokenCreator` role\non the service account that is specified in the `name` field of the\nrequest.\n\nThe delegates must have the following format:\n`projects/-/serviceAccounts/{ACCOUNT_EMAIL_OR_UNIQUEID}`. The `-` wildcard\ncharacter is required; replacing it with a project ID is invalid.\n</pre>\n\n<code>repeated string delegates = 2;</code>\n\n@return A list containing the delegates.",
     :setter-doc
       "<pre>\nThe sequence of service accounts in a delegation chain. Each service\naccount must be granted the `roles/iam.serviceAccountTokenCreator` role\non its next service account in the chain. The last service account in the\nchain must be granted the `roles/iam.serviceAccountTokenCreator` role\non the service account that is specified in the `name` field of the\nrequest.\n\nThe delegates must have the following format:\n`projects/-/serviceAccounts/{ACCOUNT_EMAIL_OR_UNIQUEID}`. The `-` wildcard\ncharacter is required; replacing it with a project ID is invalid.\n</pre>\n\n<code>repeated string delegates = 2;</code>\n\n@param values The delegates to add.\n@return This builder for chaining."}
    :gcp.foreign.com.google.protobuf/ProtocolStringList]
   [:lifetime
    {:optional true,
     :getter-doc
       "<pre>\nThe desired lifetime duration of the access token in seconds.\nMust be set to a value less than or equal to 3600 (1 hour). If a value is\nnot specified, the token's lifetime will be set to a default value of one\nhour.\n</pre>\n\n<code>.google.protobuf.Duration lifetime = 7;</code>\n\n@return The lifetime.",
     :setter-doc
       "<pre>\nThe desired lifetime duration of the access token in seconds.\nMust be set to a value less than or equal to 3600 (1 hour). If a value is\nnot specified, the token's lifetime will be set to a default value of one\nhour.\n</pre>\n\n<code>.google.protobuf.Duration lifetime = 7;</code>"}
    :gcp.foreign.com.google.protobuf/Duration]
   [:name
    {:getter-doc
       "<pre>\nRequired. The resource name of the service account for which the credentials\nare requested, in the following format:\n`projects/-/serviceAccounts/{ACCOUNT_EMAIL_OR_UNIQUEID}`. The `-` wildcard\ncharacter is required; replacing it with a project ID is invalid.\n</pre>\n\n<code>\nstring name = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }\n</code>\n\n@return The name.",
     :setter-doc
       "<pre>\nRequired. The resource name of the service account for which the credentials\nare requested, in the following format:\n`projects/-/serviceAccounts/{ACCOUNT_EMAIL_OR_UNIQUEID}`. The `-` wildcard\ncharacter is required; replacing it with a project ID is invalid.\n</pre>\n\n<code>\nstring name = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }\n</code>\n\n@param value The name to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]
   [:scope
    {:getter-doc
       "<pre>\nRequired. Code to identify the scopes to be included in the OAuth 2.0 access token.\nSee https://developers.google.com/identity/protocols/googlescopes for more\ninformation.\nAt least one value required.\n</pre>\n\n<code>repeated string scope = 4 [(.google.api.field_behavior) = REQUIRED];</code>\n\n@return A list containing the scope.",
     :setter-doc
       "<pre>\nRequired. Code to identify the scopes to be included in the OAuth 2.0 access token.\nSee https://developers.google.com/identity/protocols/googlescopes for more\ninformation.\nAt least one value required.\n</pre>\n\n<code>repeated string scope = 4 [(.google.api.field_behavior) = REQUIRED];</code>\n\n@param values The scope to add.\n@return This builder for chaining."}
    :gcp.foreign.com.google.protobuf/ProtocolStringList]])

(global/include-registry! "gcp.iam-credentials.v1.GenerateAccessTokenRequest"
                          {:gcp.iam-credentials.v1/GenerateAccessTokenRequest
                             schema})