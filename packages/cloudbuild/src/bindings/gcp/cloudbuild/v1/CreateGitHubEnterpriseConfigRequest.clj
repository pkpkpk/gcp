;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.cloudbuild.v1.CreateGitHubEnterpriseConfigRequest
  {:doc
     "RPC request object accepted by CreateGitHubEnterpriseConfig RPC method.\n\nProtobuf type `google.devtools.cloudbuild.v1.CreateGitHubEnterpriseConfigRequest`"
   :file-git-sha "36e4b2f7581f4901b0838a6f5465bad49b202f44"
   :fqcn "com.google.cloudbuild.v1.CreateGitHubEnterpriseConfigRequest"
   :gcp.dev/certification
     {:base-seed 1798854192506
      :manifest "1f0a8878-b554-5159-9a7a-dff860ef9274"
      :passed-stages
        {:smoke 1798854192506 :standard 1798854192507 :stress 1798854192508}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-02T01:43:12.520643302Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let not= some->> some? when])
  (:require [gcp.cloudbuild.v1.GitHubEnterpriseConfig :as
             GitHubEnterpriseConfig]
            [gcp.global :as global])
  (:import [com.google.cloudbuild.v1 CreateGitHubEnterpriseConfigRequest
            CreateGitHubEnterpriseConfigRequest$Builder]))

(declare from-edn to-edn)

(defn ^CreateGitHubEnterpriseConfigRequest from-edn
  [arg]
  (global/strict! :gcp.cloudbuild.v1/CreateGitHubEnterpriseConfigRequest
                  arg
                  :from-edn)
  (let [builder (CreateGitHubEnterpriseConfigRequest/newBuilder)]
    (when (some? (get arg :config))
      (.setConfig builder (GitHubEnterpriseConfig/from-edn (get arg :config))))
    (when (some? (get arg :gheConfigId))
      (.setGheConfigId builder (get arg :gheConfigId)))
    (when (some? (get arg :parent)) (.setParent builder (get arg :parent)))
    (.build builder)))

(defn to-edn
  [^CreateGitHubEnterpriseConfigRequest arg]
  (when arg
    (let [res (cond-> {:config (GitHubEnterpriseConfig/to-edn (.getConfig arg))}
                (some->> (.getGheConfigId arg)
                         (not= ""))
                  (assoc :gheConfigId (.getGheConfigId arg))
                (some->> (.getParent arg)
                         (not= ""))
                  (assoc :parent (.getParent arg)))]
      (global/strict! :gcp.cloudbuild.v1/CreateGitHubEnterpriseConfigRequest
                      res
                      :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "RPC request object accepted by CreateGitHubEnterpriseConfig RPC method.\n\nProtobuf type `google.devtools.cloudbuild.v1.CreateGitHubEnterpriseConfigRequest`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.cloudbuild.v1/CreateGitHubEnterpriseConfigRequest}
   [:config
    {:doc
       "Required. The GitHubEnterprise configuration. Name should not be set.\n\n`.google.devtools.cloudbuild.v1.GitHubEnterpriseConfig config = 2 [(.google.api.field_behavior) = REQUIRED];`"}
    :gcp.cloudbuild.v1/GitHubEnterpriseConfig]
   [:gheConfigId
    {:optional true,
     :doc
       "Optional. The ID to use for the GithubEnterpriseConfig, which will become\nthe final component of the GithubEnterpriseConfig's resource name.\n\nghe_config_id must meet the following requirements:\n+ They must contain only alphanumeric characters and dashes.\n+ They can be 1-64 characters long.\n+ They must begin and end with an alphanumeric character\n\n`string ghe_config_id = 4 [(.google.api.field_behavior) = OPTIONAL];`"}
    [:string {:min 1, :gen/max 1}]]
   [:parent
    {:optional true,
     :doc
       "Name of the parent project.\nFor example: projects/{$project_number} or projects/{$project_id}\n\n`string parent = 3;`"}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry!
  "gcp.cloudbuild.v1.CreateGitHubEnterpriseConfigRequest"
  {:gcp.cloudbuild.v1/CreateGitHubEnterpriseConfigRequest schema})