;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.cloudbuild.v1.UpdateGitHubEnterpriseConfigRequest
  {:doc
     "RPC request object accepted by UpdateGitHubEnterpriseConfigRequest RPC\nmethod.\n\nProtobuf type `google.devtools.cloudbuild.v1.UpdateGitHubEnterpriseConfigRequest`"
   :file-git-sha "36e4b2f7581f4901b0838a6f5465bad49b202f44"
   :fqcn "com.google.cloudbuild.v1.UpdateGitHubEnterpriseConfigRequest"
   :gcp.dev/certification
     {:base-seed 1798854183729
      :manifest "1f0a8878-b554-5159-9a7a-dff860ef9274"
      :passed-stages
        {:smoke 1798854183729 :standard 1798854183730 :stress 1798854183731}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-02T01:43:03.739504184Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let some? when])
  (:require [gcp.cloudbuild.v1.GitHubEnterpriseConfig :as
             GitHubEnterpriseConfig]
            [gcp.foreign.com.google.protobuf :as protobuf]
            [gcp.global :as global])
  (:import [com.google.cloudbuild.v1 UpdateGitHubEnterpriseConfigRequest
            UpdateGitHubEnterpriseConfigRequest$Builder]
           [com.google.protobuf FieldMask]))

(declare from-edn to-edn)

(defn ^UpdateGitHubEnterpriseConfigRequest from-edn
  [arg]
  (global/strict! :gcp.cloudbuild.v1/UpdateGitHubEnterpriseConfigRequest
                  arg
                  :from-edn)
  (let [builder (UpdateGitHubEnterpriseConfigRequest/newBuilder)]
    (when (some? (get arg :githubEnterpriseConfig))
      (.setGithubEnterpriseConfig builder
                                  (GitHubEnterpriseConfig/from-edn
                                    (get arg :githubEnterpriseConfig))))
    (when (some? (get arg :updateMask))
      (.setUpdateMask builder
                      (protobuf/FieldMask-from-edn (get arg :updateMask))))
    (.build builder)))

(defn to-edn
  [^UpdateGitHubEnterpriseConfigRequest arg]
  (when arg
    (let [res (cond-> {:githubEnterpriseConfig (GitHubEnterpriseConfig/to-edn
                                                 (.getGithubEnterpriseConfig
                                                   arg))}
                (.hasUpdateMask arg) (assoc :updateMask
                                       (protobuf/FieldMask-to-edn
                                         (.getUpdateMask arg))))]
      (global/strict! :gcp.cloudbuild.v1/UpdateGitHubEnterpriseConfigRequest
                      res
                      :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "RPC request object accepted by UpdateGitHubEnterpriseConfigRequest RPC\nmethod.\n\nProtobuf type `google.devtools.cloudbuild.v1.UpdateGitHubEnterpriseConfigRequest`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.cloudbuild.v1/UpdateGitHubEnterpriseConfigRequest}
   [:githubEnterpriseConfig
    {:doc
       "Required. The `GitHubEnterpriseConfig` to update.\nThe `name` field is used to identify the `GitHubEnterpriseConfig`\nto be updated.\nFormat: \"projects/project-1/githubEnterpriseConfigs/id\"\n\n`.google.devtools.cloudbuild.v1.GitHubEnterpriseConfig github_enterprise_config = 1 [(.google.api.field_behavior) = REQUIRED];`"}
    :gcp.cloudbuild.v1/GitHubEnterpriseConfig]
   [:updateMask
    {:optional true,
     :doc
       "Update mask for the resource. If this is set,\nthe server will only update the fields specified in the field mask.\nOtherwise, a full update of the mutable resource fields will be performed.\n\n`.google.protobuf.FieldMask update_mask = 2;`"}
    :gcp.foreign.com.google.protobuf/FieldMask]])

(global/include-registry!
  "gcp.cloudbuild.v1.UpdateGitHubEnterpriseConfigRequest"
  {:gcp.cloudbuild.v1/UpdateGitHubEnterpriseConfigRequest schema})