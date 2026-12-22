(ns gcp.dev.packages.logging
  "Package definition, REPL workflow, and 3-tier update protocol for gcp.logging."
  (:require
   [clojure.java.io :as io]
   [gcp.dev.pkg :as p]
   [gcp.dev.pkg.layout :as layout]
   [gcp.dev.pkg.registry :as reg]
   [gcp.dev.pkg.sync :as sync]
   [gcp.dev.pkg.update :as upd]))

(def pkg-key :logging)

(def main-namespaces
  ['gcp.logging.core
   'gcp.logging])

(def package
  {:name                     'gcp.logging
   :lib                      'com.github.pkpkpk/gcp.logging
   :description              "edn bindings for the google-cloud-logging sdk"
   :package-root             (io/file layout/packages-root "logging")
   :bindings-target-root     (io/file layout/packages-root "logging/src/bindings")
   :state-root               (io/file layout/state-root "logging")
   :type                     :static
   :monorepo?                true
   :discovery-url            "https://logging.googleapis.com/$discovery/rest?version=v2"
   :googleapis/mvn-org       "com.google.cloud"
   :googleapis/mvn-artifact  "google-cloud-logging"
   :googleapis/git-repo      "google-cloud-java"
   :googleapis/git-repo-root "java-logging"
   :main-namespaces          main-namespaces
   :facades                  [{:facade-ns   'gcp.logging
                               :core-ns     'gcp.logging.core
                               :service     "logging"
                               :version     "v2"
                               :client-fqcn "com.google.cloud.logging.Logging"
                               :dk-filter   "uri = \"https://docs.cloud.google.com/logging/*\""}]
   :api-roots                ["com.google.cloud.logging.Logging"
                              "com.google.cloud.logging.LoggingOptions"]
   :certify-roots            ["com.google.cloud.logging.Exclusion"
                              "com.google.cloud.logging.HttpRequest"
                              "com.google.cloud.logging.MetricInfo"
                              "com.google.cloud.logging.Operation"
                              "com.google.cloud.logging.SourceLocation"
                              "com.google.cloud.logging.Logging"]
   :include                  ["/google-cloud-logging/src/main/java/com/google/cloud/logging"
                              "/google-cloud-logging/src/main/java/com/google/cloud/logging/v2"
                              "/proto-google-cloud-logging-v2/src/main/java/com/google/logging/v2"]
   :exclude                  ["/google-cloud-logging/src/main/java/com/google/cloud/logging/spi"
                              "/google-cloud-logging/src/main/java/com/google/cloud/logging/spi/v2"
                              "/google-cloud-logging/src/main/java/com/google/cloud/logging/testing"
                              "/google-cloud-logging/src/main/java/com/google/cloud/logging/v2/stub"]
   :custom-namespace-mappings '{com.google.cloud.logging.LogDestinationName   gcp.logging.custom.LogDestinationName
                                com.google.cloud.logging.LogEntry             gcp.logging.custom.LogEntry
                                com.google.cloud.logging.LoggingOptions       gcp.logging.custom.LoggingOptions
                                com.google.cloud.logging.Payload              gcp.logging.custom.Payload
                                com.google.cloud.logging.SinkInfo             gcp.logging.custom.SinkInfo
                                com.google.cloud.logging.SinkInfo.Destination gcp.logging.custom.SinkInfo
                                com.google.logging.v2.LogName                 gcp.logging.custom.LogName}
   :exempt-types              #{"com.google.cloud.logging.LogEntry.StructuredLogFormatter"
                                "com.google.cloud.logging.Metric"
                                "com.google.cloud.logging.Sink"}
   :package-prefixes          #{"com.google.cloud.logging" "com.google.logging"}})

(reg/register! :logging package)

#!----------------------------------------------------------------------------------------------------------------------

(defn fetch!
  "Fetches all upstream commits and tags for gcp.logging."
  []
  (p/fetch-all-upstream pkg-key))

(defn status
  "Returns sync, manifest, runtime SDK, and worktree status for gcp.logging."
  []
  (p/status pkg-key))

(defn inspect
  "Step 1 of the 3-tier update protocol: fetch, compare current vs latest, and triage."
  ([] (upd/inspect pkg-key))
  ([opts] (upd/inspect pkg-key opts)))

(defn sync!
  "Step 2 of the 3-tier update protocol: advance manifest, deps.edn, and worktree."
  ([] (upd/sync! pkg-key))
  ([opts] (upd/sync! pkg-key opts)))

(defn regenerate!
  "Regenerates bindings for gcp.logging."
  [& opts]
  (apply upd/regenerate! pkg-key opts))

(defn verify!
  "Loads bindings and main namespaces to verify compilation."
  []
  (upd/verify! pkg-key))
