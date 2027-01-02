;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.cloudbuild.v1.DeleteGitHubEnterpriseConfigOperationMetadata
  {:doc
     "Metadata for `DeleteGitHubEnterpriseConfig` operation.\n\nProtobuf type `google.devtools.cloudbuild.v1.DeleteGitHubEnterpriseConfigOperationMetadata`"
   :file-git-sha "36e4b2f7581f4901b0838a6f5465bad49b202f44"
   :fqcn "com.google.cloudbuild.v1.DeleteGitHubEnterpriseConfigOperationMetadata"
   :gcp.dev/certification
     {:base-seed 1798854186761
      :manifest "1f0a8878-b554-5159-9a7a-dff860ef9274"
      :passed-stages
        {:smoke 1798854186761 :standard 1798854186762 :stress 1798854186763}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-02T01:43:06.766843454Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let not= some->> some? when])
  (:require [gcp.foreign.com.google.protobuf :as protobuf]
            [gcp.global :as global])
  (:import [com.google.cloudbuild.v1
            DeleteGitHubEnterpriseConfigOperationMetadata
            DeleteGitHubEnterpriseConfigOperationMetadata$Builder]
           [com.google.protobuf Timestamp]))

(declare from-edn to-edn)

(defn ^DeleteGitHubEnterpriseConfigOperationMetadata from-edn
  [arg]
  (global/strict!
    :gcp.cloudbuild.v1/DeleteGitHubEnterpriseConfigOperationMetadata
    arg
    :from-edn)
  (let [builder (DeleteGitHubEnterpriseConfigOperationMetadata/newBuilder)]
    (when (some? (get arg :completeTime))
      (.setCompleteTime builder
                        (protobuf/Timestamp-from-edn (get arg :completeTime))))
    (when (some? (get arg :createTime))
      (.setCreateTime builder
                      (protobuf/Timestamp-from-edn (get arg :createTime))))
    (when (some? (get arg :githubEnterpriseConfig))
      (.setGithubEnterpriseConfig builder (get arg :githubEnterpriseConfig)))
    (.build builder)))

(defn to-edn
  [^DeleteGitHubEnterpriseConfigOperationMetadata arg]
  (when arg
    (let [res (cond-> {}
                (.hasCompleteTime arg) (assoc :completeTime
                                         (protobuf/Timestamp-to-edn
                                           (.getCompleteTime arg)))
                (.hasCreateTime arg) (assoc :createTime
                                       (protobuf/Timestamp-to-edn
                                         (.getCreateTime arg)))
                (some->> (.getGithubEnterpriseConfig arg)
                         (not= ""))
                  (assoc :githubEnterpriseConfig
                    (.getGithubEnterpriseConfig arg)))]
      (global/strict!
        :gcp.cloudbuild.v1/DeleteGitHubEnterpriseConfigOperationMetadata
        res
        :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Metadata for `DeleteGitHubEnterpriseConfig` operation.\n\nProtobuf type `google.devtools.cloudbuild.v1.DeleteGitHubEnterpriseConfigOperationMetadata`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.cloudbuild.v1/DeleteGitHubEnterpriseConfigOperationMetadata}
   [:completeTime
    {:optional true,
     :doc
       "Time the operation was completed.\n\n`.google.protobuf.Timestamp complete_time = 3;`"}
    :gcp.foreign.com.google.protobuf/Timestamp]
   [:createTime
    {:optional true,
     :doc
       "Time the operation was created.\n\n`.google.protobuf.Timestamp create_time = 2;`"}
    :gcp.foreign.com.google.protobuf/Timestamp]
   [:githubEnterpriseConfig
    {:optional true,
     :doc
       "The resource name of the GitHubEnterprise to be deleted.\nFormat:\n`projects/{project}/locations/{location}/githubEnterpriseConfigs/{id}`.\n\n`string github_enterprise_config = 1 [(.google.api.resource_reference) = { ... }`"}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry!
  "gcp.cloudbuild.v1.DeleteGitHubEnterpriseConfigOperationMetadata"
  {:gcp.cloudbuild.v1/DeleteGitHubEnterpriseConfigOperationMetadata schema})