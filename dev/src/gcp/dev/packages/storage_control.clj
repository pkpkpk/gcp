(ns gcp.dev.packages.storage-control
  "Package definition for gcp.storage-control."
  (:require
   [clojure.java.io :as io]
   [gcp.dev.pkg.layout :as layout]
   [gcp.dev.pkg.registry :as reg]))

(def pkg-key :storage-control)

(def package
  {:name                    'gcp.storage-control
   :lib                     'com.github.pkpkpk/gcp.storage-control
   :description             "edn bindings for the google-cloud-storage-control sdk"
   :package-root            (io/file layout/packages-root "storage-control")
   :state-root              (io/file layout/state-root "storage-control")
   :type                    :static
   :monorepo?               true
   :googleapis/mvn-org      "com.google.cloud"
   :googleapis/mvn-artifact "google-cloud-storage-control"
   :googleapis/git-repo     "google-cloud-java"
   :googleapis/git-repo-root "java-storage"
   :api-roots               ["com.google.storage.control.v2.StorageControlClient"
                             "com.google.storage.control.v2.StorageControlSettings"]
   :include                 ["/google-cloud-storage-control/src/main/java/com/google/storage/control/v2"
                             "/proto-google-cloud-storage-control-v2/src/main/java/com/google/storage/control/v2"]
   :exclude                 ["/google-cloud-storage-control/src/main/java/com/google/storage/control/v2/stub"]
   :package-prefixes        #{"com.google.storage.control"}})

(reg/register! :storage-control package)
