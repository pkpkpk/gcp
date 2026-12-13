(ns gcp.dev.packages.artifact-registry
  "Package definition for gcp.artifact-registry."
  (:require
   [clojure.java.io :as io]
   [gcp.dev.pkg.layout :as layout]
   [gcp.dev.pkg.registry :as reg]))

(def pkg-key :artifact-registry)

(def package
  {:name                     'gcp.artifact-registry
   :lib                      'com.github.pkpkpk/gcp.artifact-registry
   :description              "edn bindings for the google-cloud-artifact-registry sdk"
   :package-root             (io/file layout/packages-root "artifact-registry")
   :state-root               (io/file layout/state-root "artifact-registry")
   :type                     :static
   :monorepo?                true
   :discovery-url            "https://artifactregistry.googleapis.com/$discovery/rest?version=v1"
   :googleapis/mvn-org       "com.google.cloud"
   :googleapis/mvn-artifact  "google-cloud-artifact-registry"
   :googleapis/git-repo      "google-cloud-java"
   :googleapis/git-repo-root "java-artifact-registry"
   ; :pinned-version           "1.4.0"
   :api-roots                ["com.google.devtools.artifactregistry.v1.ArtifactRegistryClient"
                              "com.google.devtools.artifactregistry.v1.ArtifactRegistrySettings"]
   :include                  ["/google-cloud-artifact-registry/src/main/java/com/google/devtools/artifactregistry/v1"
                              "/proto-google-cloud-artifact-registry-v1/src/main/java/com/google/devtools/artifactregistry/v1"]
   :exclude                  ["/google-cloud-artifact-registry/src/main/java/com/google/devtools/artifactregistry/v1/stub"]
   :package-prefixes          #{"com.google.devtools.artifactregistry" "com.google.cloud.artifactregistry"}})

(reg/register! :artifact-registry package)
