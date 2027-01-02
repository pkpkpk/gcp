;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.cloudbuild.v1.SourceProvenance
  {:doc
     "Provenance of the source. Ways to find the original source, or verify that\nsome source was used for this build.\n\nProtobuf type `google.devtools.cloudbuild.v1.SourceProvenance`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloudbuild.v1.SourceProvenance"
   :gcp.dev/certification
     {:base-seed 1798854185861
      :manifest "1f0a8878-b554-5159-9a7a-dff860ef9274"
      :passed-stages
        {:smoke 1798854185861 :standard 1798854185862 :stress 1798854185863}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-02T01:43:05.918480841Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let seq simple-keyword? some?
                   when])
  (:require [gcp.cloudbuild.v1.ConnectedRepository :as ConnectedRepository]
            [gcp.cloudbuild.v1.FileHashes :as FileHashes]
            [gcp.cloudbuild.v1.GitSource :as GitSource]
            [gcp.cloudbuild.v1.RepoSource :as RepoSource]
            [gcp.cloudbuild.v1.StorageSource :as StorageSource]
            [gcp.cloudbuild.v1.StorageSourceManifest :as StorageSourceManifest]
            [gcp.global :as global])
  (:import [com.google.cloudbuild.v1 SourceProvenance
            SourceProvenance$Builder]))

(declare from-edn to-edn)

(defn ^SourceProvenance from-edn
  [arg]
  (global/strict! :gcp.cloudbuild.v1/SourceProvenance arg :from-edn)
  (let [builder (SourceProvenance/newBuilder)]
    (when (seq (get arg :fileHashes))
      (.putAllFileHashes builder
                         (global/stringify-keys (get arg :fileHashes)
                                                FileHashes/from-edn)))
    (when (some? (get arg :resolvedConnectedRepository))
      (.setResolvedConnectedRepository
        builder
        (ConnectedRepository/from-edn (get arg :resolvedConnectedRepository))))
    (when (some? (get arg :resolvedGitSource))
      (.setResolvedGitSource builder
                             (GitSource/from-edn (get arg :resolvedGitSource))))
    (when (some? (get arg :resolvedRepoSource))
      (.setResolvedRepoSource builder
                              (RepoSource/from-edn (get arg
                                                        :resolvedRepoSource))))
    (when (some? (get arg :resolvedStorageSource))
      (.setResolvedStorageSource builder
                                 (StorageSource/from-edn
                                   (get arg :resolvedStorageSource))))
    (when (some? (get arg :resolvedStorageSourceManifest))
      (.setResolvedStorageSourceManifest
        builder
        (StorageSourceManifest/from-edn (get arg
                                             :resolvedStorageSourceManifest))))
    (.build builder)))

(defn to-edn
  [^SourceProvenance arg]
  (when arg
    (let [res (cond-> {}
                (seq (.getFileHashesMap arg)) (assoc :fileHashes
                                                (global/keywordize-keys
                                                  (.getFileHashesMap arg)
                                                  FileHashes/to-edn))
                (.hasResolvedConnectedRepository arg)
                  (assoc :resolvedConnectedRepository
                    (ConnectedRepository/to-edn (.getResolvedConnectedRepository
                                                  arg)))
                (.hasResolvedGitSource arg) (assoc :resolvedGitSource
                                              (GitSource/to-edn
                                                (.getResolvedGitSource arg)))
                (.hasResolvedRepoSource arg) (assoc :resolvedRepoSource
                                               (RepoSource/to-edn
                                                 (.getResolvedRepoSource arg)))
                (.hasResolvedStorageSource arg)
                  (assoc :resolvedStorageSource
                    (StorageSource/to-edn (.getResolvedStorageSource arg)))
                (.hasResolvedStorageSourceManifest arg)
                  (assoc :resolvedStorageSourceManifest
                    (StorageSourceManifest/to-edn
                      (.getResolvedStorageSourceManifest arg))))]
      (global/strict! :gcp.cloudbuild.v1/SourceProvenance res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Provenance of the source. Ways to find the original source, or verify that\nsome source was used for this build.\n\nProtobuf type `google.devtools.cloudbuild.v1.SourceProvenance`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.cloudbuild.v1/SourceProvenance}
   [:fileHashes
    {:optional true,
     :read-only true,
     :doc
       "Output only. Hash(es) of the build source, which can be used to verify that\nthe original source integrity was maintained in the build. Note that\n`FileHashes` will only be populated if `BuildOptions` has requested a\n`SourceProvenanceHash`.\n\nThe keys to this map are file paths used as build source and the values\ncontain the hash values for those files.\n\nIf the build source came in a single package such as a gzipped tarfile\n(`.tar.gz`), the `FileHash` will be for the single path to that file.\n\n`map<string, .google.devtools.cloudbuild.v1.FileHashes> file_hashes = 4 [(.google.api.field_behavior) = OUTPUT_ONLY];`"}
    [:map-of [:or simple-keyword? [:string {:min 1}]]
     :gcp.cloudbuild.v1/FileHashes]]
   [:resolvedConnectedRepository
    {:optional true,
     :read-only true,
     :doc
       "Output only. A copy of the build's `source.connected_repository`, if\nexists, with any revisions resolved.\n\n`.google.devtools.cloudbuild.v1.ConnectedRepository resolved_connected_repository = 10 [(.google.api.field_behavior) = OUTPUT_ONLY];`"}
    :gcp.cloudbuild.v1/ConnectedRepository]
   [:resolvedGitSource
    {:optional true,
     :read-only true,
     :doc
       "Output only. A copy of the build's `source.git_source`, if exists, with any\nrevisions resolved.\n\n`.google.devtools.cloudbuild.v1.GitSource resolved_git_source = 11 [(.google.api.field_behavior) = OUTPUT_ONLY];`"}
    :gcp.cloudbuild.v1/GitSource]
   [:resolvedRepoSource
    {:optional true,
     :doc
       "A copy of the build's `source.repo_source`, if exists, with any\nrevisions resolved.\n\n`.google.devtools.cloudbuild.v1.RepoSource resolved_repo_source = 6;`"}
    :gcp.cloudbuild.v1/RepoSource]
   [:resolvedStorageSource
    {:optional true,
     :doc
       "A copy of the build's `source.storage_source`, if exists, with any\ngenerations resolved.\n\n`.google.devtools.cloudbuild.v1.StorageSource resolved_storage_source = 3;`"}
    :gcp.cloudbuild.v1/StorageSource]
   [:resolvedStorageSourceManifest
    {:optional true,
     :doc
       "A copy of the build's `source.storage_source_manifest`, if exists, with any\nrevisions resolved.\nThis feature is in Preview.\n\n`.google.devtools.cloudbuild.v1.StorageSourceManifest resolved_storage_source_manifest = 9;`"}
    :gcp.cloudbuild.v1/StorageSourceManifest]])

(global/include-registry! "gcp.cloudbuild.v1.SourceProvenance"
                          {:gcp.cloudbuild.v1/SourceProvenance schema})