;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.cloudbuild.v1.BitbucketServerTriggerConfig
  {:doc
     "BitbucketServerTriggerConfig describes the configuration of a trigger that\ncreates a build whenever a Bitbucket Server event is received.\n\nProtobuf type `google.devtools.cloudbuild.v1.BitbucketServerTriggerConfig`"
   :file-git-sha "36e4b2f7581f4901b0838a6f5465bad49b202f44"
   :fqcn "com.google.cloudbuild.v1.BitbucketServerTriggerConfig"
   :gcp.dev/certification
     {:base-seed 1798854189800
      :manifest "1f0a8878-b554-5159-9a7a-dff860ef9274"
      :passed-stages
        {:smoke 1798854189800 :standard 1798854189801 :stress 1798854189802}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-02T01:43:09.867227968Z"}}
  (:refer-clojure :only
                  [assoc case cond cond-> contains? declare defn get let some?
                   when])
  (:require [gcp.cloudbuild.v1.BitbucketServerConfig :as BitbucketServerConfig]
            [gcp.cloudbuild.v1.PullRequestFilter :as PullRequestFilter]
            [gcp.cloudbuild.v1.PushFilter :as PushFilter]
            [gcp.global :as global])
  (:import [com.google.cloudbuild.v1 BitbucketServerTriggerConfig
            BitbucketServerTriggerConfig$Builder
            BitbucketServerTriggerConfig$EventCase]))

(declare from-edn to-edn EventCase-from-edn EventCase-to-edn)

(def EventCase-schema
  [:enum
   {:closed true,
    :gcp/category :nested/enum,
    :gcp/key :gcp.cloudbuild.v1/BitbucketServerTriggerConfig.EventCase}
   "PULL_REQUEST" "PUSH" "EVENT_NOT_SET"])

(defn ^BitbucketServerTriggerConfig from-edn
  [arg]
  (global/strict! :gcp.cloudbuild.v1/BitbucketServerTriggerConfig arg :from-edn)
  (let [builder (BitbucketServerTriggerConfig/newBuilder)]
    (when (some? (get arg :bitbucketServerConfig))
      (.setBitbucketServerConfig builder
                                 (BitbucketServerConfig/from-edn
                                   (get arg :bitbucketServerConfig))))
    (when (some? (get arg :bitbucketServerConfigResource))
      (.setBitbucketServerConfigResource builder
                                         (get arg
                                              :bitbucketServerConfigResource)))
    (when (some? (get arg :projectKey))
      (.setProjectKey builder (get arg :projectKey)))
    (when (some? (get arg :repoSlug))
      (.setRepoSlug builder (get arg :repoSlug)))
    (cond (contains? arg :pullRequest) (.setPullRequest
                                         builder
                                         (PullRequestFilter/from-edn
                                           (get arg :pullRequest)))
          (contains? arg :push)
            (.setPush builder (PushFilter/from-edn (get arg :push))))
    (.build builder)))

(defn to-edn
  [^BitbucketServerTriggerConfig arg]
  (when arg
    (let [res (let [res (cond-> {:bitbucketServerConfigResource
                                   (.getBitbucketServerConfigResource arg),
                                 :projectKey (.getProjectKey arg),
                                 :repoSlug (.getRepoSlug arg)}
                          (.hasBitbucketServerConfig arg)
                            (assoc :bitbucketServerConfig
                              (BitbucketServerConfig/to-edn
                                (.getBitbucketServerConfig arg))))
                    res (case (.name (.getEventCase arg))
                          "PULL_REQUEST" (assoc res
                                           :pullRequest
                                             (PullRequestFilter/to-edn
                                               (.getPullRequest arg)))
                          "PUSH" (assoc res
                                   :push (PushFilter/to-edn (.getPush arg)))
                          res)]
                res)]
      (global/strict! :gcp.cloudbuild.v1/BitbucketServerTriggerConfig
                      res
                      :to-edn)
      res)))

(def schema
  [:and
   {:closed true,
    :doc
      "BitbucketServerTriggerConfig describes the configuration of a trigger that\ncreates a build whenever a Bitbucket Server event is received.\n\nProtobuf type `google.devtools.cloudbuild.v1.BitbucketServerTriggerConfig`",
    :gcp/category :union-protobuf-oneof,
    :gcp/key :gcp.cloudbuild.v1/BitbucketServerTriggerConfig}
   [:map {:closed true}
    [:bitbucketServerConfig
     {:optional true,
      :read-only true,
      :doc
        "Output only. The BitbucketServerConfig specified in the\nbitbucket_server_config_resource field.\n\n`.google.devtools.cloudbuild.v1.BitbucketServerConfig bitbucket_server_config = 6 [(.google.api.field_behavior) = OUTPUT_ONLY];`"}
     :gcp.cloudbuild.v1/BitbucketServerConfig]
    [:bitbucketServerConfigResource
     {:doc
        "Required. The Bitbucket server config resource that this trigger config\nmaps to.\n\n`string bitbucket_server_config_resource = 5 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }`"}
     [:string {:min 1, :gen/max 1}]]
    [:projectKey
     {:doc
        "Required. Key of the project that the repo is in. For example: The key for\nhttps://mybitbucket.server/projects/TEST/repos/test-repo is \"TEST\".\n\n`string project_key = 2 [(.google.api.field_behavior) = REQUIRED];`"}
     [:string {:min 1, :gen/max 1}]]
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
    [:repoSlug
     {:doc
        "Required. Slug of the repository.\nA repository slug is a URL-friendly version of a repository name,\nautomatically generated by Bitbucket for use in the URL. For example, if\nthe repository name is 'test repo', in the URL it would become 'test-repo'\nas in https://mybitbucket.server/projects/TEST/repos/test-repo.\n\n`string repo_slug = 1 [(.google.api.field_behavior) = REQUIRED];`"}
     [:string {:min 1, :gen/max 1}]]]
   [:fn
    {:error/message
       "Only one of these keys may be present: #{:push :pullRequest}"}
    (quote (fn [m]
             (<= (count (filter (set (keys m)) #{:push :pullRequest})) 1)))]])

(global/include-registry!
  "gcp.cloudbuild.v1.BitbucketServerTriggerConfig"
  {:gcp.cloudbuild.v1/BitbucketServerTriggerConfig schema,
   :gcp.cloudbuild.v1/BitbucketServerTriggerConfig.EventCase EventCase-schema})