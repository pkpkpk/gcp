;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.cloudbuild.v1.DefaultServiceAccount
  {:doc
     "The default service account used for `Builds`.\n\nProtobuf type `google.devtools.cloudbuild.v1.DefaultServiceAccount`"
   :file-git-sha "36e4b2f7581f4901b0838a6f5465bad49b202f44"
   :fqcn "com.google.cloudbuild.v1.DefaultServiceAccount"
   :gcp.dev/certification
     {:base-seed 1798854188997
      :manifest "1f0a8878-b554-5159-9a7a-dff860ef9274"
      :passed-stages
        {:smoke 1798854188997 :standard 1798854188998 :stress 1798854188999}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-02T01:43:09.000865729Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let not= some->> some? when])
  (:require [gcp.global :as global])
  (:import [com.google.cloudbuild.v1 DefaultServiceAccount
            DefaultServiceAccount$Builder]))

(declare from-edn to-edn)

(defn ^DefaultServiceAccount from-edn
  [arg]
  (global/strict! :gcp.cloudbuild.v1/DefaultServiceAccount arg :from-edn)
  (let [builder (DefaultServiceAccount/newBuilder)]
    (when (some? (get arg :name)) (.setName builder (get arg :name)))
    (when (some? (get arg :serviceAccountEmail))
      (.setServiceAccountEmail builder (get arg :serviceAccountEmail)))
    (.build builder)))

(defn to-edn
  [^DefaultServiceAccount arg]
  (when arg
    (let [res (cond-> {}
                (some->> (.getName arg)
                         (not= ""))
                  (assoc :name (.getName arg))
                (some->> (.getServiceAccountEmail arg)
                         (not= ""))
                  (assoc :serviceAccountEmail (.getServiceAccountEmail arg)))]
      (global/strict! :gcp.cloudbuild.v1/DefaultServiceAccount res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "The default service account used for `Builds`.\n\nProtobuf type `google.devtools.cloudbuild.v1.DefaultServiceAccount`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.cloudbuild.v1/DefaultServiceAccount}
   [:name
    {:optional true,
     :doc
       "Identifier. Format:\n`projects/{project}/locations/{location}/defaultServiceAccount`.\n\n`string name = 1 [(.google.api.field_behavior) = IDENTIFIER];`"}
    [:string {:min 1, :gen/max 1}]]
   [:serviceAccountEmail
    {:optional true,
     :read-only true,
     :doc
       "Output only. The email address of the service account identity that will be\nused for a build by default.\n\nThis is returned in the format\n`projects/{project}/serviceAccounts/{service_account}` where\n`{service_account}` could be the legacy Cloud Build SA, in the format\n[PROJECT_NUMBER]&#64;cloudbuild.gserviceaccount.com or the Compute SA, in the\nformat [PROJECT_NUMBER]-compute&#64;developer.gserviceaccount.com.\n\nIf no service account will be used by default, this will be empty.\n\n`string service_account_email = 2 [(.google.api.field_behavior) = OUTPUT_ONLY, (.google.api.resource_reference) = { ... }`"}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.cloudbuild.v1.DefaultServiceAccount"
                          {:gcp.cloudbuild.v1/DefaultServiceAccount schema})