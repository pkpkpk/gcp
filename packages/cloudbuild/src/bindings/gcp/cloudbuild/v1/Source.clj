;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.cloudbuild.v1.Source
  {:doc
     "Location of the source in a supported storage service.\n\nProtobuf type `google.devtools.cloudbuild.v1.Source`"
   :file-git-sha "36e4b2f7581f4901b0838a6f5465bad49b202f44"
   :fqcn "com.google.cloudbuild.v1.Source"
   :gcp.dev/certification
     {:base-seed 1798854185768
      :manifest "1f0a8878-b554-5159-9a7a-dff860ef9274"
      :passed-stages
        {:smoke 1798854185768 :standard 1798854185769 :stress 1798854185770}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-02T01:43:05.819176556Z"}}
  (:refer-clojure :only
                  [assoc case cond cond-> contains? declare defn get let when])
  (:require [gcp.cloudbuild.v1.ConnectedRepository :as ConnectedRepository]
            [gcp.cloudbuild.v1.DeveloperConnectConfig :as
             DeveloperConnectConfig]
            [gcp.cloudbuild.v1.GitSource :as GitSource]
            [gcp.cloudbuild.v1.RepoSource :as RepoSource]
            [gcp.cloudbuild.v1.StorageSource :as StorageSource]
            [gcp.cloudbuild.v1.StorageSourceManifest :as StorageSourceManifest]
            [gcp.global :as global])
  (:import [com.google.cloudbuild.v1 Source Source$Builder Source$SourceCase]))

(declare from-edn to-edn SourceCase-from-edn SourceCase-to-edn)

(def SourceCase-schema
  [:enum
   {:closed true,
    :gcp/category :nested/enum,
    :gcp/key :gcp.cloudbuild.v1/Source.SourceCase} "STORAGE_SOURCE"
   "REPO_SOURCE" "GIT_SOURCE" "STORAGE_SOURCE_MANIFEST" "CONNECTED_REPOSITORY"
   "DEVELOPER_CONNECT_CONFIG" "SOURCE_NOT_SET"])

(defn ^Source from-edn
  [arg]
  (global/strict! :gcp.cloudbuild.v1/Source arg :from-edn)
  (let [builder (Source/newBuilder)]
    (cond (contains? arg :connectedRepository)
            (.setConnectedRepository builder
                                     (ConnectedRepository/from-edn
                                       (get arg :connectedRepository)))
          (contains? arg :developerConnectConfig)
            (.setDeveloperConnectConfig builder
                                        (DeveloperConnectConfig/from-edn
                                          (get arg :developerConnectConfig)))
          (contains? arg :gitSource)
            (.setGitSource builder (GitSource/from-edn (get arg :gitSource)))
          (contains? arg :repoSource)
            (.setRepoSource builder (RepoSource/from-edn (get arg :repoSource)))
          (contains? arg :storageSource) (.setStorageSource
                                           builder
                                           (StorageSource/from-edn
                                             (get arg :storageSource)))
          (contains? arg :storageSourceManifest)
            (.setStorageSourceManifest builder
                                       (StorageSourceManifest/from-edn
                                         (get arg :storageSourceManifest))))
    (.build builder)))

(defn to-edn
  [^Source arg]
  (when arg
    (let [res (let [res (cond-> {})
                    res (case (.name (.getSourceCase arg))
                          "CONNECTED_REPOSITORY" (assoc res
                                                   :connectedRepository
                                                     (ConnectedRepository/to-edn
                                                       (.getConnectedRepository
                                                         arg)))
                          "DEVELOPER_CONNECT_CONFIG"
                            (assoc res
                              :developerConnectConfig
                                (DeveloperConnectConfig/to-edn
                                  (.getDeveloperConnectConfig arg)))
                          "GIT_SOURCE" (assoc res
                                         :gitSource (GitSource/to-edn
                                                      (.getGitSource arg)))
                          "REPO_SOURCE" (assoc res
                                          :repoSource (RepoSource/to-edn
                                                        (.getRepoSource arg)))
                          "STORAGE_SOURCE" (assoc res
                                             :storageSource
                                               (StorageSource/to-edn
                                                 (.getStorageSource arg)))
                          "STORAGE_SOURCE_MANIFEST"
                            (assoc res
                              :storageSourceManifest
                                (StorageSourceManifest/to-edn
                                  (.getStorageSourceManifest arg)))
                          res)]
                res)]
      (global/strict! :gcp.cloudbuild.v1/Source res :to-edn)
      res)))

(def schema
  [:and
   {:closed true,
    :doc
      "Location of the source in a supported storage service.\n\nProtobuf type `google.devtools.cloudbuild.v1.Source`",
    :gcp/category :union-protobuf-oneof,
    :gcp/key :gcp.cloudbuild.v1/Source}
   [:map {:closed true}
    [:connectedRepository
     {:optional true,
      :doc
        "Optional. If provided, get the source from this 2nd-gen Google Cloud\nBuild repository resource.\n\n`.google.devtools.cloudbuild.v1.ConnectedRepository connected_repository = 9 [(.google.api.field_behavior) = OPTIONAL];`"}
     :gcp.cloudbuild.v1/ConnectedRepository]
    [:developerConnectConfig
     {:optional true,
      :doc
        "If provided, get the source from this Developer Connect config.\n\n`.google.devtools.cloudbuild.v1.DeveloperConnectConfig developer_connect_config = 10;`"}
     :gcp.cloudbuild.v1/DeveloperConnectConfig]
    [:gitSource
     {:optional true,
      :doc
        "If provided, get the source from this Git repository.\n\n`.google.devtools.cloudbuild.v1.GitSource git_source = 5;`"}
     :gcp.cloudbuild.v1/GitSource]
    [:repoSource
     {:optional true,
      :doc
        "If provided, get the source from this location in a Cloud Source\nRepository.\n\n`.google.devtools.cloudbuild.v1.RepoSource repo_source = 3;`"}
     :gcp.cloudbuild.v1/RepoSource]
    [:storageSource
     {:optional true,
      :doc
        "If provided, get the source from this location in Cloud Storage.\n\n`.google.devtools.cloudbuild.v1.StorageSource storage_source = 2;`"}
     :gcp.cloudbuild.v1/StorageSource]
    [:storageSourceManifest
     {:optional true,
      :doc
        "If provided, get the source from this manifest in Cloud Storage.\nThis feature is in Preview; see description\n[here](https://github.com/GoogleCloudPlatform/cloud-builders/tree/master/gcs-fetcher).\n\n`.google.devtools.cloudbuild.v1.StorageSourceManifest storage_source_manifest = 8;`"}
     :gcp.cloudbuild.v1/StorageSourceManifest]]
   [:fn
    {:error/message
       "Only one of these keys may be present: #{:developerConnectConfig :repoSource :storageSource :gitSource :connectedRepository :storageSourceManifest}"}
    (quote (fn [m]
             (<= (count (filter (set (keys m))
                          #{:developerConnectConfig :repoSource :storageSource
                            :gitSource :connectedRepository
                            :storageSourceManifest}))
                 1)))]])

(global/include-registry! "gcp.cloudbuild.v1.Source"
                          {:gcp.cloudbuild.v1/Source schema,
                           :gcp.cloudbuild.v1/Source.SourceCase
                             SourceCase-schema})