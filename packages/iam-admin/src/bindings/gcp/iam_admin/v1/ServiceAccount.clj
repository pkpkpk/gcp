;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.iam-admin.v1.ServiceAccount
  {:doc
     "An IAM service account.\n\nA service account is an account for an application or a virtual machine (VM)\ninstance, not a person. You can use a service account to call Google APIs. To\nlearn more, read the [overview of service\naccounts](https://cloud.google.com/iam/help/service-accounts/overview).\n\nWhen you create a service account, you specify the project ID that owns the\nservice account, as well as a name that must be unique within the project.\nIAM uses these values to create an email address that identifies the service\naccount.\n\nProtobuf type `google.iam.admin.v1.ServiceAccount`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.iam.admin.v1.ServiceAccount"
   :gcp.dev/certification
     {:base-seed 1798842870880
      :manifest "2a9bb576-5efb-5b55-adde-8f7adcc93a2f"
      :passed-stages
        {:smoke 1798842870880 :standard 1798842870881 :stress 1798842870882}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:34:30.885442273Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let not= some->> some? when])
  (:require [gcp.global :as global])
  (:import [com.google.iam.admin.v1 ServiceAccount ServiceAccount$Builder]))

(declare from-edn to-edn)

(defn ^ServiceAccount from-edn
  [arg]
  (global/strict! :gcp.iam-admin.v1/ServiceAccount arg :from-edn)
  (let [builder (ServiceAccount/newBuilder)]
    (when (some? (get arg :description))
      (.setDescription builder (get arg :description)))
    (when (some? (get arg :disabled))
      (.setDisabled builder (get arg :disabled)))
    (when (some? (get arg :displayName))
      (.setDisplayName builder (get arg :displayName)))
    (when (some? (get arg :email)) (.setEmail builder (get arg :email)))
    (when (some? (get arg :name)) (.setName builder (get arg :name)))
    (when (some? (get arg :oauth2ClientId))
      (.setOauth2ClientId builder (get arg :oauth2ClientId)))
    (when (some? (get arg :projectId))
      (.setProjectId builder (get arg :projectId)))
    (when (some? (get arg :uniqueId))
      (.setUniqueId builder (get arg :uniqueId)))
    (.build builder)))

(defn to-edn
  [^ServiceAccount arg]
  (when arg
    (let [res (cond-> {}
                (some->> (.getDescription arg)
                         (not= ""))
                  (assoc :description (.getDescription arg))
                (.getDisabled arg) (assoc :disabled (.getDisabled arg))
                (some->> (.getDisplayName arg)
                         (not= ""))
                  (assoc :displayName (.getDisplayName arg))
                (some->> (.getEmail arg)
                         (not= ""))
                  (assoc :email (.getEmail arg))
                (some->> (.getName arg)
                         (not= ""))
                  (assoc :name (.getName arg))
                (some->> (.getOauth2ClientId arg)
                         (not= ""))
                  (assoc :oauth2ClientId (.getOauth2ClientId arg))
                (some->> (.getProjectId arg)
                         (not= ""))
                  (assoc :projectId (.getProjectId arg))
                (some->> (.getUniqueId arg)
                         (not= ""))
                  (assoc :uniqueId (.getUniqueId arg)))]
      (global/strict! :gcp.iam-admin.v1/ServiceAccount res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "An IAM service account.\n\nA service account is an account for an application or a virtual machine (VM)\ninstance, not a person. You can use a service account to call Google APIs. To\nlearn more, read the [overview of service\naccounts](https://cloud.google.com/iam/help/service-accounts/overview).\n\nWhen you create a service account, you specify the project ID that owns the\nservice account, as well as a name that must be unique within the project.\nIAM uses these values to create an email address that identifies the service\naccount.\n\nProtobuf type `google.iam.admin.v1.ServiceAccount`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.iam-admin.v1/ServiceAccount}
   [:description
    {:optional true,
     :doc
       "Optional. A user-specified, human-readable description of the service account. The\nmaximum length is 256 UTF-8 bytes.\n\n`string description = 8 [(.google.api.field_behavior) = OPTIONAL];`"}
    [:string {:min 1, :gen/max 1}]]
   [:disabled
    {:optional true,
     :read-only true,
     :doc
       "Output only. Whether the service account is disabled.\n\n`bool disabled = 11 [(.google.api.field_behavior) = OUTPUT_ONLY];`"}
    :boolean]
   [:displayName
    {:optional true,
     :doc
       "Optional. A user-specified, human-readable name for the service account. The maximum\nlength is 100 UTF-8 bytes.\n\n`string display_name = 6 [(.google.api.field_behavior) = OPTIONAL];`"}
    [:string {:min 1, :gen/max 1}]]
   [:email
    {:optional true,
     :read-only true,
     :doc
       "Output only. The email address of the service account.\n\n`string email = 5 [(.google.api.field_behavior) = OUTPUT_ONLY];`"}
    [:string {:min 1, :gen/max 1}]]
   [:name
    {:optional true,
     :doc
       "The resource name of the service account.\n\nUse one of the following formats:\n\n* `projects/{PROJECT_ID}/serviceAccounts/{EMAIL_ADDRESS}`\n* `projects/{PROJECT_ID}/serviceAccounts/{UNIQUE_ID}`\n\nAs an alternative, you can use the `-` wildcard character instead of the\nproject ID:\n\n* `projects/-/serviceAccounts/{EMAIL_ADDRESS}`\n* `projects/-/serviceAccounts/{UNIQUE_ID}`\n\nWhen possible, avoid using the `-` wildcard character, because it can cause\nresponse messages to contain misleading error codes. For example, if you\ntry to get the service account\n`projects/-/serviceAccounts/fake&#64;example.com`, which does not exist, the\nresponse contains an HTTP `403 Forbidden` error instead of a `404 Not\nFound` error.\n\n`string name = 1;`"}
    [:string {:min 1, :gen/max 1}]]
   [:oauth2ClientId
    {:optional true,
     :read-only true,
     :doc
       "Output only. The OAuth 2.0 client ID for the service account.\n\n`string oauth2_client_id = 9 [(.google.api.field_behavior) = OUTPUT_ONLY];`"}
    [:string {:min 1, :gen/max 1}]]
   [:projectId
    {:optional true,
     :read-only true,
     :doc
       "Output only. The ID of the project that owns the service account.\n\n`string project_id = 2 [(.google.api.field_behavior) = OUTPUT_ONLY];`"}
    [:string {:min 1, :gen/max 1}]]
   [:uniqueId
    {:optional true,
     :read-only true,
     :doc
       "Output only. The unique, stable numeric ID for the service account.\n\nEach service account retains its unique ID even if you delete the service\naccount. For example, if you delete a service account, then create a new\nservice account with the same name, the new service account has a different\nunique ID than the deleted service account.\n\n`string unique_id = 4 [(.google.api.field_behavior) = OUTPUT_ONLY];`"}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.iam-admin.v1.ServiceAccount"
                          {:gcp.iam-admin.v1/ServiceAccount schema})