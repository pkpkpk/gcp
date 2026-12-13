(ns gcp.dev.packages.logging
  "Package definition for gcp.logging."
  (:require
   [clojure.java.io :as io]
   [gcp.dev.pkg.layout :as layout]
   [gcp.dev.pkg.registry :as reg]))

(def pkg-key :logging)

(def package
  {:name                    'gcp.logging
   :lib                     'com.github.pkpkpk/gcp.logging
   :description             "edn bindings for the google-cloud-logging sdk"
   :package-root            (io/file layout/packages-root "logging")
   :state-root              (io/file layout/state-root "logging")
   :type                    :static
   :discovery-url           "https://logging.googleapis.com/$discovery/rest?version=v2"
   :googleapis/mvn-org      "com.google.cloud"
   :googleapis/mvn-artifact "google-cloud-logging"
   :googleapis/git-repo     "java-logging"
   :api-roots               ["com.google.cloud.logging.Logging"
                             "com.google.cloud.logging.LoggingOptions"]
   :include                 ["/google-cloud-logging/src/main/java/com/google/cloud/logging"
                             "/google-cloud-logging/src/main/java/com/google/cloud/logging/v2"
                             "/proto-google-cloud-logging-v2/src/main/java/com/google/logging/v2"]
   :exclude                 ["/google-cloud-logging/src/main/java/com/google/cloud/logging/spi"
                             "/google-cloud-logging/src/main/java/com/google/cloud/logging/testing"
                             "/google-cloud-logging/src/main/java/com/google/cloud/logging/v2/stub"]
   :package-prefixes        #{"com.google.cloud.logging" "com.google.logging"}})

(reg/register! :logging package)
