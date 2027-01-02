;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.cloudbuild.v2.GitHubConfig
  {:doc
     "Configuration for connections to github.com.\n\nProtobuf type `google.devtools.cloudbuild.v2.GitHubConfig`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloudbuild.v2.GitHubConfig"
   :gcp.dev/certification
     {:base-seed 1798854183210
      :manifest "1f0a8878-b554-5159-9a7a-dff860ef9274"
      :passed-stages
        {:smoke 1798854183210 :standard 1798854183211 :stress 1798854183212}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-02T01:43:03.214863291Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let long some? when])
  (:require [gcp.cloudbuild.v2.OAuthCredential :as OAuthCredential]
            [gcp.global :as global])
  (:import [com.google.cloudbuild.v2 GitHubConfig GitHubConfig$Builder]))

(declare from-edn to-edn)

(defn ^GitHubConfig from-edn
  [arg]
  (global/strict! :gcp.cloudbuild.v2/GitHubConfig arg :from-edn)
  (let [builder (GitHubConfig/newBuilder)]
    (when (some? (get arg :appInstallationId))
      (.setAppInstallationId builder (long (get arg :appInstallationId))))
    (when (some? (get arg :authorizerCredential))
      (.setAuthorizerCredential builder
                                (OAuthCredential/from-edn
                                  (get arg :authorizerCredential))))
    (.build builder)))

(defn to-edn
  [^GitHubConfig arg]
  (when arg
    (let [res (cond-> {}
                (.getAppInstallationId arg) (assoc :appInstallationId
                                              (.getAppInstallationId arg))
                (.hasAuthorizerCredential arg)
                  (assoc :authorizerCredential
                    (OAuthCredential/to-edn (.getAuthorizerCredential arg))))]
      (global/strict! :gcp.cloudbuild.v2/GitHubConfig res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Configuration for connections to github.com.\n\nProtobuf type `google.devtools.cloudbuild.v2.GitHubConfig`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.cloudbuild.v2/GitHubConfig}
   [:appInstallationId
    {:optional true,
     :doc "GitHub App installation id.\n\n`int64 app_installation_id = 2;`"}
    :i64]
   [:authorizerCredential
    {:optional true,
     :doc
       "OAuth credential of the account that authorized the Cloud Build GitHub App.\nIt is recommended to use a robot account instead of a human user account.\nThe OAuth token must be tied to the Cloud Build GitHub App.\n\n`.google.devtools.cloudbuild.v2.OAuthCredential authorizer_credential = 1;`"}
    :gcp.cloudbuild.v2/OAuthCredential]])

(global/include-registry! "gcp.cloudbuild.v2.GitHubConfig"
                          {:gcp.cloudbuild.v2/GitHubConfig schema})