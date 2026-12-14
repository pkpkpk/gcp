(ns ^{:url "https://cloud.google.com/java/docs/reference/google-cloud-logging/latest/com.google.cloud.logging.Logging"}
  gcp.logging
  (:refer-clojure :exclude [flush])
  (:require
   [gcp.global.manifest :as manifest]
   [gcp.logging.core :as core]))

(def client core/client)

(defn discovery
  "Returns discovery metadata for gcp.logging."
  []
  {:service "logging"
   :version "v2"})

(defn build-info [] (manifest/build-info 'gcp.logging))

(defn execute!
  "Executes a normalized gcp.logging command map."
  [cmd]
  (core/execute! cmd))

#!----------------------------------------------------------------------------------------------------------------------
;; Exclusions

(defn create-exclusion
  "Create a log exclusion."
  [& args]
  (core/execute! (core/->ExclusionCreate (vec args))))

(defn get-exclusion
  "Get an exclusion by name."
  [& args]
  (core/execute! (core/->ExclusionGet (vec args))))

(defn update-exclusion
  "Update a log exclusion."
  [& args]
  (core/execute! (core/->ExclusionUpdate (vec args))))

(defn delete-exclusion
  "Delete an exclusion by name."
  [& args]
  (core/execute! (core/->ExclusionDelete (vec args))))

(defn list-exclusions
  "List log exclusions."
  [& args]
  (core/execute! (core/->ExclusionList (vec args))))

#!----------------------------------------------------------------------------------------------------------------------
;; Metrics

(defn create-metric
  "Create a logs-based metric."
  [& args]
  (core/execute! (core/->MetricCreate (vec args))))

(defn get-metric
  "Get a logs-based metric by name."
  [& args]
  (core/execute! (core/->MetricGet (vec args))))

(defn update-metric
  "Update a logs-based metric."
  [& args]
  (core/execute! (core/->MetricUpdate (vec args))))

(defn delete-metric
  "Delete a logs-based metric by name."
  [& args]
  (core/execute! (core/->MetricDelete (vec args))))

(defn list-metrics
  "List logs-based metrics."
  [& args]
  (core/execute! (core/->MetricList (vec args))))

#!----------------------------------------------------------------------------------------------------------------------
;; Sinks

(defn create-sink
  "Create a log sink."
  [& args]
  (core/execute! (core/->SinkCreate (vec args))))

(defn get-sink
  "Get a log sink by name."
  [& args]
  (core/execute! (core/->SinkGet (vec args))))

(defn update-sink
  "Update a log sink."
  [& args]
  (core/execute! (core/->SinkUpdate (vec args))))

(defn delete-sink
  "Delete a log sink by name."
  [& args]
  (core/execute! (core/->SinkDelete (vec args))))

(defn list-sinks
  "List log sinks."
  [& args]
  (core/execute! (core/->SinkList (vec args))))

#!----------------------------------------------------------------------------------------------------------------------
;; Logs & Entries

(defn delete-log
  "Delete a log by name (optionally in a specific destination)."
  [& args]
  (core/execute! (core/->LogDelete (vec args))))

(defn list-logs
  "List logs."
  [& args]
  (core/execute! (core/->LogList (vec args))))

(defn list-log-entries
  "List log entries."
  [& args]
  (core/execute! (core/->LogEntryList (vec args))))

(defn write
  "Write log entries."
  [& args]
  (core/execute! (core/->LogEntryWrite (vec args))))

(defn tail-log-entries
  "Tail log entries."
  [& args]
  (core/execute! (core/->LogEntryTail (vec args))))

(defn list-MRDs
  "List MonitoredResourceDescriptors."
  [& args]
  (core/execute! (core/->MonitoredResourceDescriptorList (vec args))))

(defn populate-metadata
  "Enrich log entries with resource and labels."
  [& args]
  (core/execute! (core/->PopulateMetadata (vec args))))

#!----------------------------------------------------------------------------------------------------------------------
;; Client Control

(defn flush
  "Force-flush buffered writes."
  [& args]
  (core/execute! (core/->Flush (vec args))))

(defn get-flush-severity
  "Get current flush threshold Severity."
  [& args]
  (core/execute! (core/->FlushSeverityGet (vec args))))

(defn set-flush-severity
  "Set flush threshold Severity."
  [& args]
  (core/execute! (core/->FlushSeveritySet (vec args))))

(defn get-write-synchronicity
  "Get current write synchronicity."
  [& args]
  (core/execute! (core/->WriteSynchronicityGet (vec args))))

(defn set-write-synchronicity
  "Set write synchronicity."
  [& args]
  (core/execute! (core/->WriteSynchronicitySet (vec args))))
