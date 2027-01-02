;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.artifact-registry.v1.ImportAptArtifactsMetadata
  {:doc
     "The operation metadata for importing artifacts.\n\nProtobuf type `google.devtools.artifactregistry.v1.ImportAptArtifactsMetadata`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.devtools.artifactregistry.v1.ImportAptArtifactsMetadata"
   :gcp.dev/certification
     {:base-seed 1798842801555
      :manifest "159006f9-b2a1-53b5-af87-366b296b520f"
      :passed-stages
        {:smoke 1798842801555 :standard 1798842801556 :stress 1798842801557}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:33:21.558542676Z"}}
  (:refer-clojure :only [cond-> declare defn let when])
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
  (when arg
    (let [res (cond-> {})]
      (global/strict! :gcp.artifact-registry.v1/ImportAptArtifactsMetadata
                      res
                      :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "The operation metadata for importing artifacts.\n\nProtobuf type `google.devtools.artifactregistry.v1.ImportAptArtifactsMetadata`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.artifact-registry.v1/ImportAptArtifactsMetadata}])

(global/include-registry! "gcp.artifact-registry.v1.ImportAptArtifactsMetadata"
                          {:gcp.artifact-registry.v1/ImportAptArtifactsMetadata
                             schema})