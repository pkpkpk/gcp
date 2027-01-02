;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.cloudbuild.v1.GitHubEventsConfig
  {:doc
     "GitHubEventsConfig describes the configuration of a trigger that creates a\nbuild whenever a GitHub event is received.\n\nProtobuf type `google.devtools.cloudbuild.v1.GitHubEventsConfig`"
   :file-git-sha "36e4b2f7581f4901b0838a6f5465bad49b202f44"
   :fqcn "com.google.cloudbuild.v1.GitHubEventsConfig"
   :gcp.dev/certification
     {:base-seed 1798854187336
      :manifest "1f0a8878-b554-5159-9a7a-dff860ef9274"
      :passed-stages
        {:smoke 1798854187336 :standard 1798854187337 :stress 1798854187338}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-02T01:43:07.388046715Z"}}
  (:refer-clojure :only
                  [assoc case cond cond-> contains? declare defn get let not=
                   some->> some? when])
  (:require [gcp.cloudbuild.v1.PullRequestFilter :as PullRequestFilter]
            [gcp.cloudbuild.v1.PushFilter :as PushFilter]
            [gcp.global :as global])
  (:import [com.google.cloudbuild.v1 GitHubEventsConfig
            GitHubEventsConfig$Builder GitHubEventsConfig$EventCase]))

(declare from-edn to-edn EventCase-from-edn EventCase-to-edn)

(def EventCase-schema
  [:enum
   {:closed true,
    :gcp/category :nested/enum,
    :gcp/key :gcp.cloudbuild.v1/GitHubEventsConfig.EventCase} "PULL_REQUEST"
   "PUSH" "EVENT_NOT_SET"])

(defn ^GitHubEventsConfig from-edn
  [arg]
  (global/strict! :gcp.cloudbuild.v1/GitHubEventsConfig arg :from-edn)
  (let [builder (GitHubEventsConfig/newBuilder)]
    (when (some? (get arg :enterpriseConfigResourceName))
      (.setEnterpriseConfigResourceName builder
                                        (get arg
                                             :enterpriseConfigResourceName)))
    (when (some? (get arg :name)) (.setName builder (get arg :name)))
    (when (some? (get arg :owner)) (.setOwner builder (get arg :owner)))
    (cond (contains? arg :pullRequest) (.setPullRequest
                                         builder
                                         (PullRequestFilter/from-edn
                                           (get arg :pullRequest)))
          (contains? arg :push)
            (.setPush builder (PushFilter/from-edn (get arg :push))))
    (.build builder)))

(defn to-edn
  [^GitHubEventsConfig arg]
  (when arg
    (let [res (let [res (cond-> {}
                          (some->> (.getEnterpriseConfigResourceName arg)
                                   (not= ""))
                            (assoc :enterpriseConfigResourceName
                              (.getEnterpriseConfigResourceName arg))
                          (some->> (.getName arg)
                                   (not= ""))
                            (assoc :name (.getName arg))
                          (some->> (.getOwner arg)
                                   (not= ""))
                            (assoc :owner (.getOwner arg)))
                    res (case (.name (.getEventCase arg))
                          "PULL_REQUEST" (assoc res
                                           :pullRequest
                                             (PullRequestFilter/to-edn
                                               (.getPullRequest arg)))
                          "PUSH" (assoc res
                                   :push (PushFilter/to-edn (.getPush arg)))
                          res)]
                res)]
      (global/strict! :gcp.cloudbuild.v1/GitHubEventsConfig res :to-edn)
      res)))

(def schema
  [:and
   {:closed true,
    :doc
      "GitHubEventsConfig describes the configuration of a trigger that creates a\nbuild whenever a GitHub event is received.\n\nProtobuf type `google.devtools.cloudbuild.v1.GitHubEventsConfig`",
    :gcp/category :union-protobuf-oneof,
    :gcp/key :gcp.cloudbuild.v1/GitHubEventsConfig}
   [:map {:closed true}
    [:enterpriseConfigResourceName
     {:optional true,
      :doc
        "The resource name of the github enterprise config that should be\napplied to this installation.\nFor example:\n\"projects/{$project_id}/locations/{$location_id}/githubEnterpriseConfigs/{$config_id}\"\n\n`string enterprise_config_resource_name = 10;`"}
     [:string {:min 1, :gen/max 1}]]
    [:name
     {:optional true,
      :doc
        "Name of the repository. For example: The name for\nhttps://github.com/googlecloudplatform/cloud-builders is \"cloud-builders\".\n\n`string name = 7;`"}
     [:string {:min 1, :gen/max 1}]]
    [:owner
     {:optional true,
      :doc
        "Owner of the repository. For example: The owner for\nhttps://github.com/googlecloudplatform/cloud-builders is\n\"googlecloudplatform\".\n\n`string owner = 6;`"}
     [:string {:min 1, :gen/max 1}]]
    [:pullRequest
     {:optional true,
      :doc
        "filter to match changes in pull requests.\n\n`.google.devtools.cloudbuild.v1.PullRequestFilter pull_request = 4;`"}
     :gcp.cloudbuild.v1/PullRequestFilter]
    [:push
     {:optional true,
      :doc
        "filter to match changes in refs like branches, tags.\n\n`.google.devtools.cloudbuild.v1.PushFilter push = 5;`"}
     :gcp.cloudbuild.v1/PushFilter]]
   [:fn
    {:error/message
       "Only one of these keys may be present: #{:push :pullRequest}"}
    (quote (fn [m]
             (<= (count (filter (set (keys m)) #{:push :pullRequest})) 1)))]])

(global/include-registry! "gcp.cloudbuild.v1.GitHubEventsConfig"
                          {:gcp.cloudbuild.v1/GitHubEventsConfig schema,
                           :gcp.cloudbuild.v1/GitHubEventsConfig.EventCase
                             EventCase-schema})