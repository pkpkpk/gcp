;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.cloudbuild.v1.DeveloperConnectEventConfig
  {:doc
     "The configuration of a trigger that creates a build whenever an event from\nthe DeveloperConnect API is received.\n\nProtobuf type `google.devtools.cloudbuild.v1.DeveloperConnectEventConfig`"
   :file-git-sha "36e4b2f7581f4901b0838a6f5465bad49b202f44"
   :fqcn "com.google.cloudbuild.v1.DeveloperConnectEventConfig"
   :gcp.dev/certification
     {:base-seed 1798854187118
      :manifest "1f0a8878-b554-5159-9a7a-dff860ef9274"
      :passed-stages
        {:smoke 1798854187118 :standard 1798854187119 :stress 1798854187120}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-02T01:43:07.169353602Z"}}
  (:refer-clojure :only
                  [assoc case cond cond-> contains? declare defn get let some?
                   when])
  (:require [gcp.cloudbuild.v1.PullRequestFilter :as PullRequestFilter]
            [gcp.cloudbuild.v1.PushFilter :as PushFilter]
            [gcp.global :as global])
  (:import [com.google.cloudbuild.v1 DeveloperConnectEventConfig
            DeveloperConnectEventConfig$Builder
            DeveloperConnectEventConfig$FilterCase
            DeveloperConnectEventConfig$GitRepositoryLinkType]))

(declare from-edn
         to-edn
         GitRepositoryLinkType-from-edn
         GitRepositoryLinkType-to-edn
         FilterCase-from-edn
         FilterCase-to-edn)

(def GitRepositoryLinkType-schema
  [:enum
   {:closed true,
    :doc
      "All possible SCM repo types from DeveloperConnect\n\nProtobuf enum `google.devtools.cloudbuild.v1.DeveloperConnectEventConfig.GitRepositoryLinkType`",
    :gcp/category :nested/enum,
    :gcp/key
      :gcp.cloudbuild.v1/DeveloperConnectEventConfig.GitRepositoryLinkType}
   "GIT_REPOSITORY_LINK_TYPE_UNSPECIFIED" "GITHUB" "GITHUB_ENTERPRISE" "GITLAB"
   "GITLAB_ENTERPRISE" "BITBUCKET_DATA_CENTER" "BITBUCKET_CLOUD"])

(def FilterCase-schema
  [:enum
   {:closed true,
    :gcp/category :nested/enum,
    :gcp/key :gcp.cloudbuild.v1/DeveloperConnectEventConfig.FilterCase}
   "PULL_REQUEST" "PUSH" "FILTER_NOT_SET"])

(defn ^DeveloperConnectEventConfig from-edn
  [arg]
  (global/strict! :gcp.cloudbuild.v1/DeveloperConnectEventConfig arg :from-edn)
  (let [builder (DeveloperConnectEventConfig/newBuilder)]
    (when (some? (get arg :gitRepositoryLink))
      (.setGitRepositoryLink builder (get arg :gitRepositoryLink)))
    (when (some? (get arg :gitRepositoryLinkType))
      (.setGitRepositoryLinkType
        builder
        (DeveloperConnectEventConfig$GitRepositoryLinkType/valueOf
          (get arg :gitRepositoryLinkType))))
    (cond (contains? arg :pullRequest) (.setPullRequest
                                         builder
                                         (PullRequestFilter/from-edn
                                           (get arg :pullRequest)))
          (contains? arg :push)
            (.setPush builder (PushFilter/from-edn (get arg :push))))
    (.build builder)))

(defn to-edn
  [^DeveloperConnectEventConfig arg]
  (when arg
    (let [res (let [res (cond-> {:gitRepositoryLink (.getGitRepositoryLink arg)}
                          (.getGitRepositoryLinkType arg)
                            (assoc :gitRepositoryLinkType
                              (.name (.getGitRepositoryLinkType arg))))
                    res (case (.name (.getFilterCase arg))
                          "PULL_REQUEST" (assoc res
                                           :pullRequest
                                             (PullRequestFilter/to-edn
                                               (.getPullRequest arg)))
                          "PUSH" (assoc res
                                   :push (PushFilter/to-edn (.getPush arg)))
                          res)]
                res)]
      (global/strict! :gcp.cloudbuild.v1/DeveloperConnectEventConfig
                      res
                      :to-edn)
      res)))

(def schema
  [:and
   {:closed true,
    :doc
      "The configuration of a trigger that creates a build whenever an event from\nthe DeveloperConnect API is received.\n\nProtobuf type `google.devtools.cloudbuild.v1.DeveloperConnectEventConfig`",
    :gcp/category :union-protobuf-oneof,
    :gcp/key :gcp.cloudbuild.v1/DeveloperConnectEventConfig}
   [:map {:closed true}
    [:gitRepositoryLink
     {:doc
        "Required. The Developer Connect Git repository link, formatted as\n`projects/*/locations/*/connections/*/gitRepositoryLink/*`.\n\n`string git_repository_link = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }`"}
     [:string {:min 1, :gen/max 1}]]
    [:gitRepositoryLinkType
     {:optional true,
      :read-only true,
      :doc
        "Output only. The type of DeveloperConnect GitRepositoryLink.\n\n`.google.devtools.cloudbuild.v1.DeveloperConnectEventConfig.GitRepositoryLinkType git_repository_link_type = 2 [(.google.api.field_behavior) = OUTPUT_ONLY];`"}
     [:enum {:closed true} "GIT_REPOSITORY_LINK_TYPE_UNSPECIFIED" "GITHUB"
      "GITHUB_ENTERPRISE" "GITLAB" "GITLAB_ENTERPRISE" "BITBUCKET_DATA_CENTER"
      "BITBUCKET_CLOUD"]]
    [:pullRequest
     {:optional true,
      :doc
        "Filter to match changes in pull requests.\n\n`.google.devtools.cloudbuild.v1.PullRequestFilter pull_request = 3;`"}
     :gcp.cloudbuild.v1/PullRequestFilter]
    [:push
     {:optional true,
      :doc
        "Filter to match changes in refs like branches and tags.\n\n`.google.devtools.cloudbuild.v1.PushFilter push = 4;`"}
     :gcp.cloudbuild.v1/PushFilter]]
   [:fn
    {:error/message
       "Only one of these keys may be present: #{:push :pullRequest}"}
    (quote (fn [m]
             (<= (count (filter (set (keys m)) #{:push :pullRequest})) 1)))]])

(global/include-registry!
  "gcp.cloudbuild.v1.DeveloperConnectEventConfig"
  {:gcp.cloudbuild.v1/DeveloperConnectEventConfig schema,
   :gcp.cloudbuild.v1/DeveloperConnectEventConfig.FilterCase FilterCase-schema,
   :gcp.cloudbuild.v1/DeveloperConnectEventConfig.GitRepositoryLinkType
     GitRepositoryLinkType-schema})