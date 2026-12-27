;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.artifact-registry.v1.ImportAptArtifactsMetadata
  {:doc
     "<pre>\nThe operation metadata for importing artifacts.\n</pre>\n\nProtobuf type {@code google.devtools.artifactregistry.v1.ImportAptArtifactsMetadata}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.devtools.artifactregistry.v1.ImportAptArtifactsMetadata"
   :gcp.dev/certification
     {:base-seed 1798404305474
      :manifest "159006f9-b2a1-53b5-af87-366b296b520f"
      :passed-stages
        {:smoke 1798404305474 :standard 1798404305475 :stress 1798404305476}
      :protocol-hash
        "d7f465afe14d283333d0b500bc76bec60270d776c51cc012968b75af9ed60136"
      :timestamp "2026-12-27T20:45:06.964159744Z"}}
  (:require [gcp.global :as global])
  (:import [com.google.devtools.artifactregistry.v1 ImportAptArtifactsMetadata
            ImportAptArtifactsMetadata$Builder]))

(declare from-edn to-edn)

(defn ^ImportAptArtifactsMetadata from-edn
  [arg]
  (global/strict! :gcp.artifact-registry.v1/ImportAptArtifactsMetadata
                  arg
                  :from-edn)
  (let [builder (ImportAptArtifactsMetadata/newBuilder)] (.build builder)))

(defn to-edn
  [^ImportAptArtifactsMetadata arg]
  {:post [(global/strict! :gcp.artifact-registry.v1/ImportAptArtifactsMetadata
                          %
                          :to-edn)]}
  (when arg (cond-> {})))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nThe operation metadata for importing artifacts.\n</pre>\n\nProtobuf type {@code google.devtools.artifactregistry.v1.ImportAptArtifactsMetadata}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.artifact-registry.v1/ImportAptArtifactsMetadata}])

(global/include-registry! "gcp.artifact-registry.v1.ImportAptArtifactsMetadata"
                          {:gcp.artifact-registry.v1/ImportAptArtifactsMetadata
                             schema})