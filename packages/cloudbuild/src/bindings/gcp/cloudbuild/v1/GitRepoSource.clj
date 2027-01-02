;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.cloudbuild.v1.GitRepoSource
  {:doc
     "GitRepoSource describes a repo and ref of a code repository.\n\nProtobuf type `google.devtools.cloudbuild.v1.GitRepoSource`"
   :file-git-sha "36e4b2f7581f4901b0838a6f5465bad49b202f44"
   :fqcn "com.google.cloudbuild.v1.GitRepoSource"
   :gcp.dev/certification
     {:base-seed 1798854189510
      :manifest "1f0a8878-b554-5159-9a7a-dff860ef9274"
      :passed-stages
        {:smoke 1798854189510 :standard 1798854189511 :stress 1798854189512}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-02T01:43:09.550877114Z"}}
  (:refer-clojure :only
                  [assoc case cond cond-> contains? declare defn get let not=
                   some->> some? when])
  (:require [gcp.global :as global])
  (:import [com.google.cloudbuild.v1 GitFileSource$RepoType GitRepoSource
            GitRepoSource$Builder GitRepoSource$EnterpriseConfigCase
            GitRepoSource$SourceCase]))

(declare from-edn
         to-edn
         SourceCase-from-edn
         SourceCase-to-edn
         EnterpriseConfigCase-from-edn
         EnterpriseConfigCase-to-edn)

(def SourceCase-schema
  [:enum
   {:closed true,
    :gcp/category :nested/enum,
    :gcp/key :gcp.cloudbuild.v1/GitRepoSource.SourceCase} "REPOSITORY"
   "SOURCE_NOT_SET"])

(def EnterpriseConfigCase-schema
  [:enum
   {:closed true,
    :gcp/category :nested/enum,
    :gcp/key :gcp.cloudbuild.v1/GitRepoSource.EnterpriseConfigCase}
   "GITHUB_ENTERPRISE_CONFIG" "BITBUCKET_SERVER_CONFIG"
   "ENTERPRISECONFIG_NOT_SET"])

(defn ^GitRepoSource from-edn
  [arg]
  (global/strict! :gcp.cloudbuild.v1/GitRepoSource arg :from-edn)
  (let [builder (GitRepoSource/newBuilder)]
    (when (some? (get arg :ref)) (.setRef builder (get arg :ref)))
    (when (some? (get arg :repoType))
      (.setRepoType builder
                    (GitFileSource$RepoType/valueOf (get arg :repoType))))
    (when (some? (get arg :uri)) (.setUri builder (get arg :uri)))
    (cond (contains? arg :bitbucketServerConfig)
            (.setBitbucketServerConfig builder (get arg :bitbucketServerConfig))
          (contains? arg :githubEnterpriseConfig)
            (.setGithubEnterpriseConfig builder
                                        (get arg :githubEnterpriseConfig)))
    (cond (contains? arg :repository) (.setRepository builder
                                                      (get arg :repository)))
    (.build builder)))

(defn to-edn
  [^GitRepoSource arg]
  (when arg
    (let [res (let [res (cond-> {}
                          (some->> (.getRef arg)
                                   (not= ""))
                            (assoc :ref (.getRef arg))
                          (.getRepoType arg) (assoc :repoType
                                               (.name (.getRepoType arg)))
                          (some->> (.getUri arg)
                                   (not= ""))
                            (assoc :uri (.getUri arg)))
                    res (case (.name (.getEnterpriseConfigCase arg))
                          "BITBUCKET_SERVER_CONFIG"
                            (assoc res
                              :bitbucketServerConfig (.getBitbucketServerConfig
                                                       arg))
                          "GITHUB_ENTERPRISE_CONFIG"
                            (assoc res
                              :githubEnterpriseConfig
                                (.getGithubEnterpriseConfig arg))
                          res)
                    res (case (.name (.getSourceCase arg))
                          "REPOSITORY" (assoc res
                                         :repository (.getRepository arg))
                          res)]
                res)]
      (global/strict! :gcp.cloudbuild.v1/GitRepoSource res :to-edn)
      res)))

(def schema
  [:and
   {:closed true,
    :doc
      "GitRepoSource describes a repo and ref of a code repository.\n\nProtobuf type `google.devtools.cloudbuild.v1.GitRepoSource`",
    :gcp/category :union-protobuf-oneof,
    :gcp/key :gcp.cloudbuild.v1/GitRepoSource}
   [:map {:closed true}
    [:bitbucketServerConfig
     {:optional true,
      :doc
        "The full resource name of the bitbucket server config.\nFormat:\n`projects/{project}/locations/{location}/bitbucketServerConfigs/{id}`.\n\n`string bitbucket_server_config = 5 [(.google.api.resource_reference) = { ... }`"}
     [:string {:min 1, :gen/max 1}]]
    [:githubEnterpriseConfig
     {:optional true,
      :doc
        "The full resource name of the github enterprise config.\nFormat:\n`projects/{project}/locations/{location}/githubEnterpriseConfigs/{id}`.\n`projects/{project}/githubEnterpriseConfigs/{id}`.\n\n`string github_enterprise_config = 4 [(.google.api.resource_reference) = { ... }`"}
     [:string {:min 1, :gen/max 1}]]
    [:ref
     {:optional true,
      :doc
        "The branch or tag to use. Must start with \"refs/\" (required).\n\n`string ref = 2;`"}
     [:string {:min 1, :gen/max 1}]]
    [:repoType
     {:optional true,
      :doc
        "See RepoType below.\n\n`.google.devtools.cloudbuild.v1.GitFileSource.RepoType repo_type = 3;`"}
     [:enum {:closed true} "UNKNOWN" "CLOUD_SOURCE_REPOSITORIES" "GITHUB"
      "BITBUCKET_SERVER" "GITLAB" "BITBUCKET_CLOUD"]]
    [:repository
     {:optional true,
      :doc
        "The connected repository resource name, in the format\n`projects/*/locations/*/connections/*/repositories/*`. Either `uri` or\n`repository` can be specified and is required.\n\n`string repository = 6 [(.google.api.resource_reference) = { ... }`"}
     [:string {:min 1, :gen/max 1}]]
    [:uri
     {:optional true,
      :doc
        "The URI of the repo (e.g. https://github.com/user/repo.git).\nEither `uri` or `repository` can be specified and is required.\n\n`string uri = 1;`"}
     [:string {:min 1, :gen/max 1}]]]
   [:fn
    {:error/message
       "Only one of these keys may be present: #{:bitbucketServerConfig :githubEnterpriseConfig}"}
    (quote (fn [m]
             (<= (count (filter (set (keys m))
                          #{:bitbucketServerConfig :githubEnterpriseConfig}))
                 1)))]
   [:fn {:error/message "Only one of these keys may be present: #{:repository}"}
    (quote (fn [m] (<= (count (filter (set (keys m)) #{:repository})) 1)))]])

(global/include-registry! "gcp.cloudbuild.v1.GitRepoSource"
                          {:gcp.cloudbuild.v1/GitRepoSource schema,
                           :gcp.cloudbuild.v1/GitRepoSource.EnterpriseConfigCase
                             EnterpriseConfigCase-schema,
                           :gcp.cloudbuild.v1/GitRepoSource.SourceCase
                             SourceCase-schema})