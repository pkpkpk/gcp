;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.cloudbuild.v1.RepositoryEventConfig
  {:doc
     "The configuration of a trigger that creates a build whenever an event from\nRepo API is received.\n\nProtobuf type `google.devtools.cloudbuild.v1.RepositoryEventConfig`"
   :file-git-sha "36e4b2f7581f4901b0838a6f5465bad49b202f44"
   :fqcn "com.google.cloudbuild.v1.RepositoryEventConfig"
   :gcp.dev/certification
     {:base-seed 1798854189166
      :manifest "1f0a8878-b554-5159-9a7a-dff860ef9274"
      :passed-stages
        {:smoke 1798854189166 :standard 1798854189167 :stress 1798854189168}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-02T01:43:09.219901384Z"}}
  (:refer-clojure :only
                  [assoc case cond cond-> contains? declare defn get let not=
                   some->> some? when])
  (:require [gcp.cloudbuild.v1.PullRequestFilter :as PullRequestFilter]
            [gcp.cloudbuild.v1.PushFilter :as PushFilter]
            [gcp.global :as global])
  (:import [com.google.cloudbuild.v1 RepositoryEventConfig
            RepositoryEventConfig$Builder RepositoryEventConfig$FilterCase
            RepositoryEventConfig$RepositoryType]))

(declare from-edn
         to-edn
         RepositoryType-from-edn
         RepositoryType-to-edn
         FilterCase-from-edn
         FilterCase-to-edn)

(def RepositoryType-schema
  [:enum
   {:closed true,
    :doc
      "All possible SCM repo types from Repo API.\n\nProtobuf enum `google.devtools.cloudbuild.v1.RepositoryEventConfig.RepositoryType`",
    :gcp/category :nested/enum,
    :gcp/key :gcp.cloudbuild.v1/RepositoryEventConfig.RepositoryType}
   "REPOSITORY_TYPE_UNSPECIFIED" "GITHUB" "GITHUB_ENTERPRISE"
   "GITLAB_ENTERPRISE" "BITBUCKET_DATA_CENTER" "BITBUCKET_CLOUD"])

(def FilterCase-schema
  [:enum
   {:closed true,
    :gcp/category :nested/enum,
    :gcp/key :gcp.cloudbuild.v1/RepositoryEventConfig.FilterCase} "PULL_REQUEST"
   "PUSH" "FILTER_NOT_SET"])

(defn ^RepositoryEventConfig from-edn
  [arg]
  (global/strict! :gcp.cloudbuild.v1/RepositoryEventConfig arg :from-edn)
  (let [builder (RepositoryEventConfig/newBuilder)]
    (when (some? (get arg :repository))
      (.setRepository builder (get arg :repository)))
    (when (some? (get arg :repositoryType))
      (.setRepositoryType builder
                          (RepositoryEventConfig$RepositoryType/valueOf
                            (get arg :repositoryType))))
    (cond (contains? arg :pullRequest) (.setPullRequest
                                         builder
                                         (PullRequestFilter/from-edn
                                           (get arg :pullRequest)))
          (contains? arg :push)
            (.setPush builder (PushFilter/from-edn (get arg :push))))
    (.build builder)))

(defn to-edn
  [^RepositoryEventConfig arg]
  (when arg
    (let [res (let [res (cond-> {}
                          (some->> (.getRepository arg)
                                   (not= ""))
                            (assoc :repository (.getRepository arg))
                          (.getRepositoryType arg) (assoc :repositoryType
                                                     (.name (.getRepositoryType
                                                              arg))))
                    res (case (.name (.getFilterCase arg))
                          "PULL_REQUEST" (assoc res
                                           :pullRequest
                                             (PullRequestFilter/to-edn
                                               (.getPullRequest arg)))
                          "PUSH" (assoc res
                                   :push (PushFilter/to-edn (.getPush arg)))
                          res)]
                res)]
      (global/strict! :gcp.cloudbuild.v1/RepositoryEventConfig res :to-edn)
      res)))

(def schema
  [:and
   {:closed true,
    :doc
      "The configuration of a trigger that creates a build whenever an event from\nRepo API is received.\n\nProtobuf type `google.devtools.cloudbuild.v1.RepositoryEventConfig`",
    :gcp/category :union-protobuf-oneof,
    :gcp/key :gcp.cloudbuild.v1/RepositoryEventConfig}
   [:map {:closed true}
    [:pullRequest
     {:optional true,
      :doc
        "Filter to match changes in pull requests.\n\n`.google.devtools.cloudbuild.v1.PullRequestFilter pull_request = 3;`"}
     :gcp.cloudbuild.v1/PullRequestFilter]
    [:push
     {:optional true,
      :doc
        "Filter to match changes in refs like branches, tags.\n\n`.google.devtools.cloudbuild.v1.PushFilter push = 4;`"}
     :gcp.cloudbuild.v1/PushFilter]
    [:repository
     {:optional true,
      :doc
        "The resource name of the Repo API resource.\n\n`string repository = 1 [(.google.api.resource_reference) = { ... }`"}
     [:string {:min 1, :gen/max 1}]]
    [:repositoryType
     {:optional true,
      :read-only true,
      :doc
        "Output only. The type of the SCM vendor the repository points to.\n\n`.google.devtools.cloudbuild.v1.RepositoryEventConfig.RepositoryType repository_type = 2 [(.google.api.field_behavior) = OUTPUT_ONLY];`"}
     [:enum {:closed true} "REPOSITORY_TYPE_UNSPECIFIED" "GITHUB"
      "GITHUB_ENTERPRISE" "GITLAB_ENTERPRISE" "BITBUCKET_DATA_CENTER"
      "BITBUCKET_CLOUD"]]]
   [:fn
    {:error/message
       "Only one of these keys may be present: #{:push :pullRequest}"}
    (quote (fn [m]
             (<= (count (filter (set (keys m)) #{:push :pullRequest})) 1)))]])

(global/include-registry!
  "gcp.cloudbuild.v1.RepositoryEventConfig"
  {:gcp.cloudbuild.v1/RepositoryEventConfig schema,
   :gcp.cloudbuild.v1/RepositoryEventConfig.FilterCase FilterCase-schema,
   :gcp.cloudbuild.v1/RepositoryEventConfig.RepositoryType
     RepositoryType-schema})