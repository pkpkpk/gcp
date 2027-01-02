;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.cloudbuild.v1.GitFileSource
  {:doc
     "GitFileSource describes a file within a (possibly remote) code repository.\n\nProtobuf type `google.devtools.cloudbuild.v1.GitFileSource`"
   :file-git-sha "36e4b2f7581f4901b0838a6f5465bad49b202f44"
   :fqcn "com.google.cloudbuild.v1.GitFileSource"
   :gcp.dev/certification
     {:base-seed 1798854189922
      :manifest "1f0a8878-b554-5159-9a7a-dff860ef9274"
      :passed-stages
        {:smoke 1798854189922 :standard 1798854189923 :stress 1798854189924}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-02T01:43:09.962160652Z"}}
  (:refer-clojure :only
                  [assoc case cond cond-> contains? declare defn get let not=
                   some->> some? when])
  (:require [gcp.global :as global])
  (:import [com.google.cloudbuild.v1 GitFileSource GitFileSource$Builder
            GitFileSource$EnterpriseConfigCase GitFileSource$RepoType
            GitFileSource$SourceCase]))

(declare from-edn
         to-edn
         RepoType-from-edn
         RepoType-to-edn
         SourceCase-from-edn
         SourceCase-to-edn
         EnterpriseConfigCase-from-edn
         EnterpriseConfigCase-to-edn)

(def RepoType-schema
  [:enum
   {:closed true,
    :doc
      "The type of the repo, since it may not be explicit from the `repo` field\n(e.g from a URL).\n\nProtobuf enum `google.devtools.cloudbuild.v1.GitFileSource.RepoType`",
    :gcp/category :nested/enum,
    :gcp/key :gcp.cloudbuild.v1/GitFileSource.RepoType} "UNKNOWN"
   "CLOUD_SOURCE_REPOSITORIES" "GITHUB" "BITBUCKET_SERVER" "GITLAB"
   "BITBUCKET_CLOUD"])

(def SourceCase-schema
  [:enum
   {:closed true,
    :gcp/category :nested/enum,
    :gcp/key :gcp.cloudbuild.v1/GitFileSource.SourceCase} "REPOSITORY"
   "SOURCE_NOT_SET"])

(def EnterpriseConfigCase-schema
  [:enum
   {:closed true,
    :gcp/category :nested/enum,
    :gcp/key :gcp.cloudbuild.v1/GitFileSource.EnterpriseConfigCase}
   "GITHUB_ENTERPRISE_CONFIG" "BITBUCKET_SERVER_CONFIG"
   "ENTERPRISECONFIG_NOT_SET"])

(defn ^GitFileSource from-edn
  [arg]
  (global/strict! :gcp.cloudbuild.v1/GitFileSource arg :from-edn)
  (let [builder (GitFileSource/newBuilder)]
    (when (some? (get arg :path)) (.setPath builder (get arg :path)))
    (when (some? (get arg :repoType))
      (.setRepoType builder
                    (GitFileSource$RepoType/valueOf (get arg :repoType))))
    (when (some? (get arg :revision))
      (.setRevision builder (get arg :revision)))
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
  [^GitFileSource arg]
  (when arg
    (let [res (let [res (cond-> {}
                          (some->> (.getPath arg)
                                   (not= ""))
                            (assoc :path (.getPath arg))
                          (.getRepoType arg) (assoc :repoType
                                               (.name (.getRepoType arg)))
                          (some->> (.getRevision arg)
                                   (not= ""))
                            (assoc :revision (.getRevision arg))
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
      (global/strict! :gcp.cloudbuild.v1/GitFileSource res :to-edn)
      res)))

(def schema
  [:and
   {:closed true,
    :doc
      "GitFileSource describes a file within a (possibly remote) code repository.\n\nProtobuf type `google.devtools.cloudbuild.v1.GitFileSource`",
    :gcp/category :union-protobuf-oneof,
    :gcp/key :gcp.cloudbuild.v1/GitFileSource}
   [:map {:closed true}
    [:bitbucketServerConfig
     {:optional true,
      :doc
        "The full resource name of the bitbucket server config.\nFormat:\n`projects/{project}/locations/{location}/bitbucketServerConfigs/{id}`.\n\n`string bitbucket_server_config = 6 [(.google.api.resource_reference) = { ... }`"}
     [:string {:min 1, :gen/max 1}]]
    [:githubEnterpriseConfig
     {:optional true,
      :doc
        "The full resource name of the github enterprise config.\nFormat:\n`projects/{project}/locations/{location}/githubEnterpriseConfigs/{id}`.\n`projects/{project}/githubEnterpriseConfigs/{id}`.\n\n`string github_enterprise_config = 5 [(.google.api.resource_reference) = { ... }`"}
     [:string {:min 1, :gen/max 1}]]
    [:path
     {:optional true,
      :doc
        "The path of the file, with the repo root as the root of the path.\n\n`string path = 1;`"}
     [:string {:min 1, :gen/max 1}]]
    [:repoType
     {:optional true,
      :doc
        "See RepoType above.\n\n`.google.devtools.cloudbuild.v1.GitFileSource.RepoType repo_type = 3;`"}
     [:enum {:closed true} "UNKNOWN" "CLOUD_SOURCE_REPOSITORIES" "GITHUB"
      "BITBUCKET_SERVER" "GITLAB" "BITBUCKET_CLOUD"]]
    [:repository
     {:optional true,
      :doc
        "The fully qualified resource name of the Repos API repository.\nEither URI or repository can be specified.\nIf unspecified, the repo from which the trigger invocation originated is\nassumed to be the repo from which to read the specified path.\n\n`string repository = 7 [(.google.api.resource_reference) = { ... }`"}
     [:string {:min 1, :gen/max 1}]]
    [:revision
     {:optional true,
      :doc
        "The branch, tag, arbitrary ref, or SHA version of the repo to use when\nresolving the filename (optional).\nThis field respects the same syntax/resolution as described here:\nhttps://git-scm.com/docs/gitrevisions\nIf unspecified, the revision from which the trigger invocation originated\nis assumed to be the revision from which to read the specified path.\n\n`string revision = 4;`"}
     [:string {:min 1, :gen/max 1}]]
    [:uri
     {:optional true,
      :doc
        "The URI of the repo.\nEither uri or repository can be specified.\nIf unspecified, the repo from which the trigger invocation originated is\nassumed to be the repo from which to read the specified path.\n\n`string uri = 2;`"}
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

(global/include-registry!
  "gcp.cloudbuild.v1.GitFileSource"
  {:gcp.cloudbuild.v1/GitFileSource schema,
   :gcp.cloudbuild.v1/GitFileSource.EnterpriseConfigCase
     EnterpriseConfigCase-schema,
   :gcp.cloudbuild.v1/GitFileSource.RepoType RepoType-schema,
   :gcp.cloudbuild.v1/GitFileSource.SourceCase SourceCase-schema})