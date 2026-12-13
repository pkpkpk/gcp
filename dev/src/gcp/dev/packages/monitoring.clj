(ns gcp.dev.packages.monitoring
  "Package definition for gcp.monitoring."
  (:require
   [clojure.java.io :as io]
   [gcp.dev.pkg.layout :as layout]
   [gcp.dev.pkg.registry :as reg]))

(def pkg-key :monitoring)

(def package
  {:name                     'gcp.monitoring
   :lib                      'com.github.pkpkpk/gcp.monitoring
   :description              "edn bindings for the google-cloud-monitoring sdk"
   :package-root             (io/file layout/packages-root "monitoring")
   :state-root               (io/file layout/state-root "monitoring")
   :type                     :static
   :monorepo?                true
   :discovery-url            "https://monitoring.googleapis.com/$discovery/rest?version=v3"
   :googleapis/mvn-org       "com.google.cloud"
   :googleapis/mvn-artifact  "google-cloud-monitoring"
   :googleapis/git-repo      "google-cloud-java"
   :googleapis/git-repo-root "java-monitoring"
   :api-roots                ["com.google.cloud.monitoring.v3.AlertPolicyServiceClient"
                              "com.google.cloud.monitoring.v3.AlertPolicyServiceSettings"
                              "com.google.cloud.monitoring.v3.GroupServiceClient"
                              "com.google.cloud.monitoring.v3.GroupServiceSettings"
                              "com.google.cloud.monitoring.v3.MetricServiceClient"
                              "com.google.cloud.monitoring.v3.MetricServiceSettings"
                              "com.google.cloud.monitoring.v3.NotificationChannelServiceClient"
                              "com.google.cloud.monitoring.v3.NotificationChannelServiceSettings"
                              "com.google.cloud.monitoring.v3.QueryServiceClient"
                              "com.google.cloud.monitoring.v3.QueryServiceSettings"
                              "com.google.cloud.monitoring.v3.ServiceMonitoringServiceClient"
                              "com.google.cloud.monitoring.v3.ServiceMonitoringServiceSettings"
                              "com.google.cloud.monitoring.v3.SnoozeServiceClient"
                              "com.google.cloud.monitoring.v3.SnoozeServiceSettings"
                              "com.google.cloud.monitoring.v3.UptimeCheckServiceClient"
                              "com.google.cloud.monitoring.v3.UptimeCheckServiceSettings"]
   :include                  ["/google-cloud-monitoring/src/main/java/com/google/cloud/monitoring/v3"
                              "/proto-google-cloud-monitoring-v3/src/main/java/com/google/monitoring/v3"]
   :exclude                  ["/google-cloud-monitoring/src/main/java/com/google/cloud/monitoring/v3/stub"]
   :package-prefixes         #{"com.google.cloud.monitoring" "com.google.monitoring" "com.google.monitoring.v3"}})

(reg/register! :monitoring package)
