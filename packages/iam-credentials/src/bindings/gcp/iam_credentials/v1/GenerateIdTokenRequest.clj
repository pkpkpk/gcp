;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.iam-credentials.v1.GenerateIdTokenRequest
  {:doc "Protobuf type `google.iam.credentials.v1.GenerateIdTokenRequest`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.iam.credentials.v1.GenerateIdTokenRequest"
   :gcp.dev/certification
     {:base-seed 1798842872763
      :manifest "21899321-1b05-5410-81cc-6cf12d289606"
      :passed-stages
        {:smoke 1798842872763 :standard 1798842872764 :stress 1798842872765}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:34:32.772924367Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let seq some? when])
  (:require [gcp.foreign.com.google.protobuf :as protobuf]
            [gcp.global :as global])
  (:import [com.google.cloud.iam.credentials.v1 GenerateIdTokenRequest
            GenerateIdTokenRequest$Builder]
           [com.google.protobuf ProtocolStringList]))

(declare from-edn to-edn)

(defn ^GenerateIdTokenRequest from-edn
  [arg]
  (global/strict! :gcp.iam-credentials.v1/GenerateIdTokenRequest arg :from-edn)
  (let [builder (GenerateIdTokenRequest/newBuilder)]
    (when (some? (get arg :audience))
      (.setAudience builder (get arg :audience)))
    (when (seq (get arg :delegates))
      (.addAllDelegates builder (seq (get arg :delegates))))
    (when (some? (get arg :includeEmail))
      (.setIncludeEmail builder (get arg :includeEmail)))
    (when (some? (get arg :name)) (.setName builder (get arg :name)))
    (.build builder)))

(defn to-edn
  [^GenerateIdTokenRequest arg]
  (when arg
    (let [res (cond-> {:audience (.getAudience arg), :name (.getName arg)}
                (seq (.getDelegatesList arg))
                  (assoc :delegates
                    (protobuf/ProtocolStringList-to-edn (.getDelegatesList
                                                          arg)))
                (.getIncludeEmail arg) (assoc :includeEmail
                                         (.getIncludeEmail arg)))]
      (global/strict! :gcp.iam-credentials.v1/GenerateIdTokenRequest
                      res
                      :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc "Protobuf type `google.iam.credentials.v1.GenerateIdTokenRequest`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.iam-credentials.v1/GenerateIdTokenRequest}
   [:audience
    {:doc
       "Required. The audience for the token, such as the API or account that this token\ngrants access to.\n\n`string audience = 3 [(.google.api.field_behavior) = REQUIRED];`"}
    [:string {:min 1, :gen/max 1}]]
   [:delegates
    {:optional true,
     :doc
       "The sequence of service accounts in a delegation chain. Each service\naccount must be granted the `roles/iam.serviceAccountTokenCreator` role\non its next service account in the chain. The last service account in the\nchain must be granted the `roles/iam.serviceAccountTokenCreator` role\non the service account that is specified in the `name` field of the\nrequest.\n\nThe delegates must have the following format:\n`projects/-/serviceAccounts/{ACCOUNT_EMAIL_OR_UNIQUEID}`. The `-` wildcard\ncharacter is required; replacing it with a project ID is invalid.\n\n`repeated string delegates = 2;`"}
    :gcp.foreign.com.google.protobuf/ProtocolStringList]
   [:includeEmail
    {:optional true,
     :doc
       "Include the service account email in the token. If set to `true`, the\ntoken will contain `email` and `email_verified` claims.\n\n`bool include_email = 4;`"}
    :boolean]
   [:name
    {:doc
       "Required. The resource name of the service account for which the credentials\nare requested, in the following format:\n`projects/-/serviceAccounts/{ACCOUNT_EMAIL_OR_UNIQUEID}`. The `-` wildcard\ncharacter is required; replacing it with a project ID is invalid.\n\n`string name = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }`"}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.iam-credentials.v1.GenerateIdTokenRequest"
                          {:gcp.iam-credentials.v1/GenerateIdTokenRequest
                             schema})