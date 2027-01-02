;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.artifact-registry.v1.ImportYumArtifactsMetadata
  {:doc
     "The operation metadata for importing artifacts.\n\nProtobuf type `google.devtools.artifactregistry.v1.ImportYumArtifactsMetadata`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.devtools.artifactregistry.v1.ImportYumArtifactsMetadata"
   :gcp.dev/certification
     {:base-seed 1798842803131
      :manifest "159006f9-b2a1-53b5-af87-366b296b520f"
      :passed-stages
        {:smoke 1798842803131 :standard 1798842803132 :stress 1798842803133}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:33:23.134127930Z"}}
  (:refer-clojure :only [cond-> declare defn let when])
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
  (when arg
    (let [res (cond-> {})]
      (global/strict! :gcp.artifact-registry.v1/ImportYumArtifactsMetadata
                      res
                      :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "The operation metadata for importing artifacts.\n\nProtobuf type `google.devtools.artifactregistry.v1.ImportYumArtifactsMetadata`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.artifact-registry.v1/ImportYumArtifactsMetadata}])

(global/include-registry! "gcp.artifact-registry.v1.ImportYumArtifactsMetadata"
                          {:gcp.artifact-registry.v1/ImportYumArtifactsMetadata
                             schema})