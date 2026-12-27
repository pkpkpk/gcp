;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.artifact-registry.v1.ImportYumArtifactsMetadata
  {:doc
     "<pre>\nThe operation metadata for importing artifacts.\n</pre>\n\nProtobuf type {@code google.devtools.artifactregistry.v1.ImportYumArtifactsMetadata}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.devtools.artifactregistry.v1.ImportYumArtifactsMetadata"
   :gcp.dev/certification
     {:base-seed 1798404362450
      :manifest "159006f9-b2a1-53b5-af87-366b296b520f"
      :passed-stages
        {:smoke 1798404362450 :standard 1798404362451 :stress 1798404362452}
      :protocol-hash
        "d7f465afe14d283333d0b500bc76bec60270d776c51cc012968b75af9ed60136"
      :timestamp "2026-12-27T20:46:03.817347826Z"}}
  (:require [gcp.global :as global])
  (:import [com.google.devtools.artifactregistry.v1 ImportYumArtifactsMetadata
            ImportYumArtifactsMetadata$Builder]))

(declare from-edn to-edn)

(defn ^ImportYumArtifactsMetadata from-edn
  [arg]
  (global/strict! :gcp.artifact-registry.v1/ImportYumArtifactsMetadata
                  arg
                  :from-edn)
  (let [builder (ImportYumArtifactsMetadata/newBuilder)] (.build builder)))

(defn to-edn
  [^ImportYumArtifactsMetadata arg]
  {:post [(global/strict! :gcp.artifact-registry.v1/ImportYumArtifactsMetadata
                          %
                          :to-edn)]}
  (when arg (cond-> {})))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nThe operation metadata for importing artifacts.\n</pre>\n\nProtobuf type {@code google.devtools.artifactregistry.v1.ImportYumArtifactsMetadata}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.artifact-registry.v1/ImportYumArtifactsMetadata}])

(global/include-registry! "gcp.artifact-registry.v1.ImportYumArtifactsMetadata"
                          {:gcp.artifact-registry.v1/ImportYumArtifactsMetadata
                             schema})