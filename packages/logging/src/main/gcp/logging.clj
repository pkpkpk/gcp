;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.logging
  {:gcp.dev/facade-hash "22c3be12-6487-56b2-8bb7-aaee9c4cbe17"}
  (:refer-clojure :exclude [flush])
  (:require
   [gcp.logging.core :as core]
   [gcp.global :as g]
   [gcp.global.discovery :as discovery]
   [gcp.global.manifest :as manifest]))

(def client core/client)

(defn discover
  "Unified discovery & validation entry point for gcp.logging."
  ([] (discovery/discover 'gcp.logging))
  ([action & args] (apply discovery/discover 'gcp.logging action args)))

(defn build-info
  "Returns build and SDK version metadata for gcp.logging."
  []
  (manifest/build-info 'gcp.logging))

#!----------------------------------------------------------------------------------------------------------------------
#! OPERATIONS

(defn create-exclusion
  "Creates a new log exclusion in a specified parent resource.

Semantics: Sync/Blocking · Create/Write

Preferred:
  (gcp.logging/create-exclusion {:exclusion {:name \"my-exclusion\" :filter \"resource.type=gcs_bucket severity<ERROR\"}})
  (gcp.logging/create-exclusion nil {:name \"my-exclusion\" :filter \"resource.type=gcs_bucket severity<ERROR\"})

Arities:
  1 arg:
    (gcp.logging/create-exclusion <cmd>)
    (gcp.logging/create-exclusion <exclusion>)
  2 args:
    (gcp.logging/create-exclusion <client> <exclusion>)

Parameters:
  <client>    :gcp.logging/client — A Logging client instance, LoggingOptions map/instance, or nil for the default client.
  <cmd>       :gcp.logging/ExclusionCreate — {:exclusion :gcp.logging/Exclusion (req), :logging :gcp.logging/client (opt), :op {:= :gcp.logging/ExclusionCreate} (opt)}
  <exclusion> :gcp.logging/Exclusion — Specifies a set of log entries that are not to be stored in Logging.

Returns:
  :gcp.logging/Exclusion.

Examples:
  ;; Create an exclusion using the default logging client
  (gcp.logging/create-exclusion {:exclusion {:name \"my-exclusion\" :filter \"resource.type=gcs_bucket severity<ERROR\"}})
  ;; Create an exclusion with an explicit client
  (gcp.logging/create-exclusion nil {:name \"my-exclusion\" :filter \"resource.type=gcs_bucket severity<ERROR\"})

See Also:
  Validate:     (gcp.logging/discover :validate 'create-exclusion [...])
  Schemas:      (gcp.logging/discover :schema :gcp.logging/Exclusion {:depth 2})
                (gcp.logging/discover :schema :gcp.logging/ExclusionCreate {:depth 2})
                (gcp.logging/discover :schema :gcp.logging/client {:depth 2})
                (gcp.global/get-schema :gcp.logging/ExclusionCreate)
                (gcp.global/explain :gcp.logging/ExclusionCreate <args>)
  Dev Knowledge API (if gcp/developer-knowledge is on classpath):
                (gcp.developer-knowledge/search-document-chunks
                  {:query \"create-exclusion\"
                   :filter \"uri = \\\"https://docs.cloud.google.com/logging/*\\\"\"})"
  {:gcp/cmd :gcp.logging/ExclusionCreate}
  ([cmd]
   (g/check-return! (:returns core/ExclusionCreate-command)
                    (core/execute! (core/->ExclusionCreate [cmd]))))
  ([client exclusion]
   (g/check-return! (:returns core/ExclusionCreate-command)
                    (core/execute! (core/->ExclusionCreate [client exclusion])))))

(defn create-metric
  "Creates a new logs-based metric in Cloud Logging.

Semantics: Sync/Blocking · Create/Write

Preferred:
  (gcp.logging/create-metric {:metric {:name \"severe-errors\" :filter \"severity>=ERROR\"}})
  (gcp.logging/create-metric nil {:name \"severe-errors\" :filter \"severity>=ERROR\"})

Arities:
  1 arg:
    (gcp.logging/create-metric <cmd>)
    (gcp.logging/create-metric <metric>)
  2 args:
    (gcp.logging/create-metric <client> <metric>)

Parameters:
  <client> :gcp.logging/client — A Logging client instance, LoggingOptions map/instance, or nil for the default client.
  <cmd>    :gcp.logging/MetricCreate — {:logging :gcp.logging/client (opt), :metric :gcp.logging/MetricInfo (req), :op {:= :gcp.logging/MetricCreate} (opt)}
  <metric> :gcp.logging/MetricInfo — Cloud Logging metrics describe logs-based metric.

Returns:
  :gcp.logging/MetricInfo.

Examples:
  ;; Create a new logs-based metric with a filter for severity >= ERROR
  (gcp.logging/create-metric {:metric {:name \"severe-errors\" :filter \"severity>=ERROR\"}})
  ;; Create a metric using an explicit client
  (gcp.logging/create-metric nil {:name \"severe-errors\" :filter \"severity>=ERROR\"})

See Also:
  Validate:     (gcp.logging/discover :validate 'create-metric [...])
  Schemas:      (gcp.logging/discover :schema :gcp.logging/MetricCreate {:depth 2})
                (gcp.logging/discover :schema :gcp.logging/MetricInfo {:depth 2})
                (gcp.logging/discover :schema :gcp.logging/client {:depth 2})
                (gcp.global/get-schema :gcp.logging/MetricCreate)
                (gcp.global/explain :gcp.logging/MetricCreate <args>)
  Dev Knowledge API (if gcp/developer-knowledge is on classpath):
                (gcp.developer-knowledge/search-document-chunks
                  {:query \"create-metric\"
                   :filter \"uri = \\\"https://docs.cloud.google.com/logging/*\\\"\"})"
  {:gcp/cmd :gcp.logging/MetricCreate}
  ([cmd]
   (g/check-return! (:returns core/MetricCreate-command)
                    (core/execute! (core/->MetricCreate [cmd]))))
  ([client metric]
   (g/check-return! (:returns core/MetricCreate-command)
                    (core/execute! (core/->MetricCreate [client metric])))))

(defn create-sink
  "Creates a new Cloud Logging sink to export log entries to a designated destination such as a BigQuery dataset, Cloud Storage bucket, or Pub/Sub topic.

Semantics: Sync/Blocking · Create/Write

Preferred:
  (gcp.logging/create-sink {:name \"my-sink\" :destination {:type \"DATASET\" :dataset \"my_dataset\"}})
  (gcp.logging/create-sink nil {:name \"my-sink\" :destination {:type \"DATASET\" :dataset \"my_dataset\"}})

Pitfalls:
  - Destination maps require an explicit discriminator type (\"DATASET\", \"BUCKET\", \"LOGGING_BUCKET\", or \"TOPIC\") along with their specific target keys.
  - The destination resource must exist before sink creation, and proper writer identity permissions must be granted to the sink after creation.

Arities:
  1 arg:
    (gcp.logging/create-sink <cmd>)
    (gcp.logging/create-sink <sink>)
  2 args:
    (gcp.logging/create-sink <client> <sink>)

Parameters:
  <client> :gcp.logging/client — A Logging client instance, LoggingOptions map/instance, or nil for the default client.
  <cmd>    :gcp.logging/SinkCreate — {:logging :gcp.logging/client (opt), :op {:= :gcp.logging/SinkCreate} (opt), :sink :gcp.logging/SinkInfo (req)}
  <sink>   :gcp.logging/SinkInfo

Returns:
  :gcp.logging/SinkInfo.

Examples:
  ;; Create a logging sink exporting ERROR logs to a BigQuery dataset
  (gcp.logging/create-sink {:name \"error-logs-sink\" :destination {:type \"DATASET\" :dataset \"error_logs\"} :filter \"severity >= ERROR\"})

See Also:
  Validate:     (gcp.logging/discover :validate 'create-sink [...])
  Schemas:      (gcp.logging/discover :schema :gcp.logging/SinkCreate {:depth 2})
                (gcp.logging/discover :schema :gcp.logging/SinkInfo {:depth 2})
                (gcp.logging/discover :schema :gcp.logging/client {:depth 2})
                (gcp.global/get-schema :gcp.logging/SinkCreate)
                (gcp.global/explain :gcp.logging/SinkCreate <args>)
  Dev Knowledge API (if gcp/developer-knowledge is on classpath):
                (gcp.developer-knowledge/search-document-chunks
                  {:query \"create-sink\"
                   :filter \"uri = \\\"https://docs.cloud.google.com/logging/*\\\"\"})"
  {:gcp/cmd :gcp.logging/SinkCreate}
  ([cmd]
   (g/check-return! (:returns core/SinkCreate-command)
                    (core/execute! (core/->SinkCreate [cmd]))))
  ([client sink]
   (g/check-return! (:returns core/SinkCreate-command)
                    (core/execute! (core/->SinkCreate [client sink])))))

(defn delete-exclusion
  "Deletes the requested exclusion by name.

Semantics: Sync/Blocking · Destructive

Preferred:
  (gcp.logging/delete-exclusion \"my_exclusion_name\")
  (gcp.logging/delete-exclusion nil \"my_exclusion_name\")

Arities:
  1 arg:
    (gcp.logging/delete-exclusion <cmd>)
    (gcp.logging/delete-exclusion <name>)
  2 args:
    (gcp.logging/delete-exclusion <client> <name>)

Parameters:
  <client> :gcp.logging/client — A Logging client instance, LoggingOptions map/instance, or nil for the default client.
  <cmd>    :gcp.logging/ExclusionDelete — {:logging :gcp.logging/client (opt), :name :string (req), :op {:= :gcp.logging/ExclusionDelete} (opt)}
  <name>   :non-empty-string — Non-empty string.

Returns:
  :boolean.

Examples:
  (gcp.logging/delete-exclusion \"my_exclusion_name\") ;; => true

See Also:
  Validate:     (gcp.logging/discover :validate 'delete-exclusion [...])
  Schemas:      (gcp.logging/discover :schema :gcp.logging/ExclusionDelete {:depth 2})
                (gcp.logging/discover :schema :gcp.logging/client {:depth 2})
                (gcp.global/get-schema :gcp.logging/ExclusionDelete)
                (gcp.global/explain :gcp.logging/ExclusionDelete <args>)
  Dev Knowledge API (if gcp/developer-knowledge is on classpath):
                (gcp.developer-knowledge/search-document-chunks
                  {:query \"delete-exclusion\"
                   :filter \"uri = \\\"https://docs.cloud.google.com/logging/*\\\"\"})"
  {:gcp/cmd :gcp.logging/ExclusionDelete}
  ([cmd]
   (g/check-return! (:returns core/ExclusionDelete-command)
                    (core/execute! (core/->ExclusionDelete [cmd]))))
  ([client name]
   (g/check-return! (:returns core/ExclusionDelete-command)
                    (core/execute! (core/->ExclusionDelete [client name])))))

(defn delete-log
  "Deletes a log and all its log entries for the specified log name and optional destination.

Semantics: Sync/Blocking · Destructive

Preferred:
  (gcp.logging/delete-log \"my_log_name\")
  (gcp.logging/delete-log \\\" my_log_name \\\" \\\" projects/my_project \\\")

Arities:
  1 arg:
    (gcp.logging/delete-log <cmd>)
    (gcp.logging/delete-log <log>)
  2 args:
    (gcp.logging/delete-log <client> <log>)
    (gcp.logging/delete-log <log> <destination>)
  3 args:
    (gcp.logging/delete-log <client> <log> <destination>)

Parameters:
  <client>      :gcp.logging/client — A Logging client instance, LoggingOptions map/instance, or nil for the default client.
  <cmd>         :gcp.logging/LogDelete — {:destination :gcp.logging/LogDestinationName (opt), :log :string (req), :logging :gcp.logging/client (opt), :op {:= :gcp.logging/LogDelete} (opt)}
  <destination> :gcp.logging/LogDestinationName
  <log>         :non-empty-string — Non-empty string.

Returns:
  :boolean.

Examples:
  (gcp.logging/delete-log \"my_log_name\")
  (gcp.logging/delete-log \"my_log_name\" {:folder \"my_folder\" :log \"my_log_name\"})

See Also:
  Validate:     (gcp.logging/discover :validate 'delete-log [...])
  Schemas:      (gcp.logging/discover :schema :gcp.logging/LogDelete {:depth 2})
                (gcp.logging/discover :schema :gcp.logging/LogDestinationName {:depth 2})
                (gcp.logging/discover :schema :gcp.logging/client {:depth 2})
                (gcp.global/get-schema :gcp.logging/LogDelete)
                (gcp.global/explain :gcp.logging/LogDelete <args>)
  Dev Knowledge API (if gcp/developer-knowledge is on classpath):
                (gcp.developer-knowledge/search-document-chunks
                  {:query \"delete-log\"
                   :filter \"uri = \\\"https://docs.cloud.google.com/logging/*\\\"\"})
  Docs:         https://cloud.google.com/logging/docs/reference/v2/rest/v2/LogEntry"
  {:gcp/cmd :gcp.logging/LogDelete}
  ([cmd]
   (g/check-return! (:returns core/LogDelete-command)
                    (core/execute! (core/->LogDelete [cmd]))))
  ([client log]
   (g/check-return! (:returns core/LogDelete-command)
                    (core/execute! (core/->LogDelete [client log]))))
  ([client log destination]
   (g/check-return! (:returns core/LogDelete-command)
                    (core/execute! (core/->LogDelete [client log destination])))))

(defn delete-metric
  "Deletes the requested logs metric.

Semantics: Sync/Blocking · Destructive

Preferred:
  (gcp.logging/delete-metric \"my_metric_name\")
  (gcp.logging/delete-metric {:name \"my_metric_name\"})

Arities:
  1 arg:
    (gcp.logging/delete-metric <cmd>)
    (gcp.logging/delete-metric <name>)
  2 args:
    (gcp.logging/delete-metric <client> <name>)

Parameters:
  <client> :gcp.logging/client — A Logging client instance, LoggingOptions map/instance, or nil for the default client.
  <cmd>    :gcp.logging/MetricDelete — {:logging :gcp.logging/client (opt), :name :string (req), :op {:= :gcp.logging/MetricDelete} (opt)}
  <name>   :non-empty-string — Non-empty string.

Returns:
  :boolean.

Examples:
  (gcp.logging/delete-metric \"my_metric_name\") ;; => true

See Also:
  Validate:     (gcp.logging/discover :validate 'delete-metric [...])
  Schemas:      (gcp.logging/discover :schema :gcp.logging/MetricDelete {:depth 2})
                (gcp.logging/discover :schema :gcp.logging/client {:depth 2})
                (gcp.global/get-schema :gcp.logging/MetricDelete)
                (gcp.global/explain :gcp.logging/MetricDelete <args>)
  Dev Knowledge API (if gcp/developer-knowledge is on classpath):
                (gcp.developer-knowledge/search-document-chunks
                  {:query \"delete-metric\"
                   :filter \"uri = \\\"https://docs.cloud.google.com/logging/*\\\"\"})"
  {:gcp/cmd :gcp.logging/MetricDelete}
  ([cmd]
   (g/check-return! (:returns core/MetricDelete-command)
                    (core/execute! (core/->MetricDelete [cmd]))))
  ([client name]
   (g/check-return! (:returns core/MetricDelete-command)
                    (core/execute! (core/->MetricDelete [client name])))))

(defn delete-sink
  "Deletes the requested logging sink by name, returning true if deleted or false if not found.

Semantics: Sync/Blocking · Destructive

Preferred:
  (gcp.logging/delete-sink \"my-sink\")
  (gcp.logging/delete-sink nil \"my-sink\")

Arities:
  1 arg:
    (gcp.logging/delete-sink <cmd>)
    (gcp.logging/delete-sink <name>)
  2 args:
    (gcp.logging/delete-sink <client> <name>)

Parameters:
  <client> :gcp.logging/client — A Logging client instance, LoggingOptions map/instance, or nil for the default client.
  <cmd>    :gcp.logging/SinkDelete — {:logging :gcp.logging/client (opt), :name :string (req), :op {:= :gcp.logging/SinkDelete} (opt)}
  <name>   :non-empty-string — Non-empty string.

Returns:
  :boolean.

Examples:
  ;; Delete a logging sink by name
  (gcp.logging/delete-sink \"my-sink\")
  ;; => true

See Also:
  Validate:     (gcp.logging/discover :validate 'delete-sink [...])
  Schemas:      (gcp.logging/discover :schema :gcp.logging/SinkDelete {:depth 2})
                (gcp.logging/discover :schema :gcp.logging/client {:depth 2})
                (gcp.global/get-schema :gcp.logging/SinkDelete)
                (gcp.global/explain :gcp.logging/SinkDelete <args>)
  Dev Knowledge API (if gcp/developer-knowledge is on classpath):
                (gcp.developer-knowledge/search-document-chunks
                  {:query \"delete-sink\"
                   :filter \"uri = \\\"https://docs.cloud.google.com/logging/*\\\"\"})"
  {:gcp/cmd :gcp.logging/SinkDelete}
  ([cmd]
   (g/check-return! (:returns core/SinkDelete-command)
                    (core/execute! (core/->SinkDelete [cmd]))))
  ([client name]
   (g/check-return! (:returns core/SinkDelete-command)
                    (core/execute! (core/->SinkDelete [client name])))))

(defn flush
  "Flushes any pending asynchronous logging writes.

Semantics: Sync/Blocking · Create/Write

Preferred:
  (gcp.logging/flush)
  (gcp.logging/flush {:logging nil})

Arities:
  0 args:
    (gcp.logging/flush)
  1 arg:
    (gcp.logging/flush <cmd>)
    (gcp.logging/flush <client>)

Parameters:
  <client> :gcp.logging/client — A Logging client instance, LoggingOptions map/instance, or nil for the default client.
  <cmd>    :gcp.logging/Flush — {:logging :gcp.logging/client (opt), :op {:= :gcp.logging/Flush} (opt)}

Returns:
  nil.

Examples:
  ;; Flush pending asynchronous log writes using the default client
  (gcp.logging/flush)
  ;; Flush using an explicit client configuration map
  (gcp.logging/flush {:logging {:projectId \"my-gcp-project\"}})

See Also:
  Validate:     (gcp.logging/discover :validate 'flush [...])
  Schemas:      (gcp.logging/discover :schema :gcp.logging/Flush {:depth 2})
                (gcp.logging/discover :schema :gcp.logging/client {:depth 2})
                (gcp.global/get-schema :gcp.logging/Flush)
                (gcp.global/explain :gcp.logging/Flush <args>)
  Dev Knowledge API (if gcp/developer-knowledge is on classpath):
                (gcp.developer-knowledge/search-document-chunks
                  {:query \"flush\"
                   :filter \"uri = \\\"https://docs.cloud.google.com/logging/*\\\"\"})"
  {:gcp/cmd :gcp.logging/Flush}
  ([]
   (g/check-return! (:returns core/Flush-command)
                    (core/execute! (core/->Flush []))))
  ([cmd]
   (g/check-return! (:returns core/Flush-command)
                    (core/execute! (core/->Flush [cmd])))))

(defn get-exclusion
  "Gets the description of an exclusion, or nil if not found.

Semantics: Sync/Blocking · Read-only

Preferred:
  (gcp.logging/get-exclusion \"my_exclusion_name\")
  (gcp.logging/get-exclusion nil \"my_exclusion_name\")

Arities:
  1 arg:
    (gcp.logging/get-exclusion <cmd>)
    (gcp.logging/get-exclusion <name>)
  2 args:
    (gcp.logging/get-exclusion <client> <name>)

Parameters:
  <client> :gcp.logging/client — A Logging client instance, LoggingOptions map/instance, or nil for the default client.
  <cmd>    :gcp.logging/ExclusionGet — {:logging :gcp.logging/client (opt), :name :string (req), :op {:= :gcp.logging/ExclusionGet} (opt)}
  <name>   :non-empty-string — Non-empty string.

Returns:
  :gcp.logging/Exclusion or nil.

Examples:
  (gcp.logging/get-exclusion \"my_exclusion_name\") ;; => exclusion map or nil

See Also:
  Validate:     (gcp.logging/discover :validate 'get-exclusion [...])
  Schemas:      (gcp.logging/discover :schema :gcp.logging/Exclusion {:depth 2})
                (gcp.logging/discover :schema :gcp.logging/ExclusionGet {:depth 2})
                (gcp.logging/discover :schema :gcp.logging/client {:depth 2})
                (gcp.global/get-schema :gcp.logging/ExclusionGet)
                (gcp.global/explain :gcp.logging/ExclusionGet <args>)
  Dev Knowledge API (if gcp/developer-knowledge is on classpath):
                (gcp.developer-knowledge/search-document-chunks
                  {:query \"get-exclusion\"
                   :filter \"uri = \\\"https://docs.cloud.google.com/logging/*\\\"\"})"
  {:gcp/cmd :gcp.logging/ExclusionGet}
  ([cmd]
   (g/check-return! (:returns core/ExclusionGet-command)
                    (core/execute! (core/->ExclusionGet [cmd]))))
  ([client name]
   (g/check-return! (:returns core/ExclusionGet-command)
                    (core/execute! (core/->ExclusionGet [client name])))))

(defn get-flush-severity
  "Gets the severity threshold that triggers automatic flushing of log entries.

Semantics: Sync/Blocking · Read-only

Preferred:
  (gcp.logging/get-flush-severity)
  (gcp.logging/get-flush-severity {})

Arities:
  0 args:
    (gcp.logging/get-flush-severity)
  1 arg:
    (gcp.logging/get-flush-severity <cmd>)
    (gcp.logging/get-flush-severity <client>)

Parameters:
  <client> :gcp.logging/client — A Logging client instance, LoggingOptions map/instance, or nil for the default client.
  <cmd>    :gcp.logging/FlushSeverityGet — {:logging :gcp.logging/client (opt), :op {:= :gcp.logging/FlushSeverityGet} (opt)}

Returns:
  :string.

Examples:
  ;; Get the flush severity using the default logging client
  (gcp.logging/get-flush-severity)
  ;; => #object[com.google.cloud.logging.Severity ...]

See Also:
  Validate:     (gcp.logging/discover :validate 'get-flush-severity [...])
  Schemas:      (gcp.logging/discover :schema :gcp.logging/FlushSeverityGet {:depth 2})
                (gcp.logging/discover :schema :gcp.logging/client {:depth 2})
                (gcp.global/get-schema :gcp.logging/FlushSeverityGet)
                (gcp.global/explain :gcp.logging/FlushSeverityGet <args>)
  Dev Knowledge API (if gcp/developer-knowledge is on classpath):
                (gcp.developer-knowledge/search-document-chunks
                  {:query \"get-flush-severity\"
                   :filter \"uri = \\\"https://docs.cloud.google.com/logging/*\\\"\"})"
  {:gcp/cmd :gcp.logging/FlushSeverityGet}
  ([]
   (g/check-return! (:returns core/FlushSeverityGet-command)
                    (core/execute! (core/->FlushSeverityGet []))))
  ([cmd]
   (g/check-return! (:returns core/FlushSeverityGet-command)
                    (core/execute! (core/->FlushSeverityGet [cmd])))))

(defn get-metric
  "Retrieves a logging metric by name, returning the metric object or nil if not found.

Semantics: Sync/Blocking · Read-only

Preferred:
  (gcp.logging/get-metric \"my_metric_name\")
  (gcp.logging/get-metric {:name \"my_metric_name\"})

Arities:
  1 arg:
    (gcp.logging/get-metric <cmd>)
    (gcp.logging/get-metric <name>)
  2 args:
    (gcp.logging/get-metric <client> <name>)

Parameters:
  <client> :gcp.logging/client — A Logging client instance, LoggingOptions map/instance, or nil for the default client.
  <cmd>    :gcp.logging/MetricGet — {:logging :gcp.logging/client (opt), :name :string (req), :op {:= :gcp.logging/MetricGet} (opt)}
  <name>   :non-empty-string — Non-empty string.

Returns:
  :gcp.logging/MetricInfo or nil.

Examples:
  (gcp.logging/get-metric \"my_metric_name\") ;; => #object[com.google.cloud.logging.Metric ...]
  (gcp.logging/get-metric {:name \"my_metric_name\"}) ;; => #object[com.google.cloud.logging.Metric ...]

See Also:
  Validate:     (gcp.logging/discover :validate 'get-metric [...])
  Schemas:      (gcp.logging/discover :schema :gcp.logging/MetricGet {:depth 2})
                (gcp.logging/discover :schema :gcp.logging/MetricInfo {:depth 2})
                (gcp.logging/discover :schema :gcp.logging/client {:depth 2})
                (gcp.global/get-schema :gcp.logging/MetricGet)
                (gcp.global/explain :gcp.logging/MetricGet <args>)
  Dev Knowledge API (if gcp/developer-knowledge is on classpath):
                (gcp.developer-knowledge/search-document-chunks
                  {:query \"get-metric\"
                   :filter \"uri = \\\"https://docs.cloud.google.com/logging/*\\\"\"})"
  {:gcp/cmd :gcp.logging/MetricGet}
  ([cmd]
   (g/check-return! (:returns core/MetricGet-command)
                    (core/execute! (core/->MetricGet [cmd]))))
  ([client name]
   (g/check-return! (:returns core/MetricGet-command)
                    (core/execute! (core/->MetricGet [client name])))))

(defn get-sink
  "Returns the requested logging sink, or nil if not found.

Semantics: Sync/Blocking · Read-only

Preferred:
  (gcp.logging/get-sink \"my-sink\")
  (gcp.logging/get-sink {:name \"my-sink\"})

Pitfalls:
  - Returns nil if the sink does not exist rather than throwing an exception.

Arities:
  1 arg:
    (gcp.logging/get-sink <cmd>)
    (gcp.logging/get-sink <name>)
  2 args:
    (gcp.logging/get-sink <client> <name>)

Parameters:
  <client> :gcp.logging/client — A Logging client instance, LoggingOptions map/instance, or nil for the default client.
  <cmd>    :gcp.logging/SinkGet — {:logging :gcp.logging/client (opt), :name :string (req), :op {:= :gcp.logging/SinkGet} (opt)}
  <name>   :non-empty-string — Non-empty string.

Returns:
  :gcp.logging/SinkInfo or nil.

Examples:
  (gcp.logging/get-sink \"my-sink\") ;; => #com.google.cloud.logging.Sink{...}

See Also:
  Validate:     (gcp.logging/discover :validate 'get-sink [...])
  Schemas:      (gcp.logging/discover :schema :gcp.logging/SinkGet {:depth 2})
                (gcp.logging/discover :schema :gcp.logging/SinkInfo {:depth 2})
                (gcp.logging/discover :schema :gcp.logging/client {:depth 2})
                (gcp.global/get-schema :gcp.logging/SinkGet)
                (gcp.global/explain :gcp.logging/SinkGet <args>)
  Dev Knowledge API (if gcp/developer-knowledge is on classpath):
                (gcp.developer-knowledge/search-document-chunks
                  {:query \"get-sink\"
                   :filter \"uri = \\\"https://docs.cloud.google.com/logging/*\\\"\"})"
  {:gcp/cmd :gcp.logging/SinkGet}
  ([cmd]
   (g/check-return! (:returns core/SinkGet-command)
                    (core/execute! (core/->SinkGet [cmd]))))
  ([client name]
   (g/check-return! (:returns core/SinkGet-command)
                    (core/execute! (core/->SinkGet [client name])))))

(defn get-write-synchronicity
  "Retrieves current set synchronicity `Synchronicity` of logging writes.

Semantics: Pure local · Read-only

Preferred:
  (gcp.logging/get-write-synchronicity {})

Arities:
  0 args:
    (gcp.logging/get-write-synchronicity)
  1 arg:
    (gcp.logging/get-write-synchronicity <cmd>)
    (gcp.logging/get-write-synchronicity <client>)

Parameters:
  <client> :gcp.logging/client — A Logging client instance, LoggingOptions map/instance, or nil for the default client.
  <cmd>    :gcp.logging/WriteSynchronicityGet — {:logging :gcp.logging/client (opt), :op {:= :gcp.logging/WriteSynchronicityGet} (opt)}

Returns:
  :string.

See Also:
  Validate:     (gcp.logging/discover :validate 'get-write-synchronicity [...])
  Schemas:      (gcp.logging/discover :schema :gcp.logging/WriteSynchronicityGet {:depth 2})
                (gcp.logging/discover :schema :gcp.logging/client {:depth 2})
                (gcp.global/get-schema :gcp.logging/WriteSynchronicityGet)
                (gcp.global/explain :gcp.logging/WriteSynchronicityGet <args>)
  Dev Knowledge API (if gcp/developer-knowledge is on classpath):
                (gcp.developer-knowledge/search-document-chunks
                  {:query \"get-write-synchronicity\"
                   :filter \"uri = \\\"https://docs.cloud.google.com/logging/*\\\"\"})"
  {:gcp/cmd :gcp.logging/WriteSynchronicityGet}
  ([]
   (g/check-return! (:returns core/WriteSynchronicityGet-command)
                    (core/execute! (core/->WriteSynchronicityGet []))))
  ([cmd]
   (g/check-return! (:returns core/WriteSynchronicityGet-command)
                    (core/execute! (core/->WriteSynchronicityGet [cmd])))))

(defn list-MRDs
  "Lists the monitored resource descriptors used by Cloud Logging, returning a paginated Page object.

Semantics: Lazy seq · Read-only

Preferred:
  (gcp.logging/list-MRDs)
  (gcp.logging/list-MRDs {:pageSize 100})

Arities:
  0 args:
    (gcp.logging/list-MRDs)
  1 arg:
    (gcp.logging/list-MRDs <cmd>)
    (gcp.logging/list-MRDs <client>)
    (gcp.logging/list-MRDs <opts>)
  2 args:
    (gcp.logging/list-MRDs <client> <opts>)

Parameters:
  <client> :gcp.logging/client — A Logging client instance, LoggingOptions map/instance, or nil for the default client.
  <cmd>    :gcp.logging/MonitoredResourceDescriptorList — {:logging :gcp.logging/client (opt), :op {:= :gcp.logging/MonitoredResourceDescriptorList} (opt), :opts :gcp.logging/Logging.ListOption (opt)}
  <opts>   :gcp.logging/Logging.ListOption — Class for specifying options for listing sinks, monitored resources and monitored resource descriptors.
             :pageSize  :int (opt) — Returns an option to specify the maximum number of resources returned per page.
             :pageToken :string (opt) — Returns an option to specify the page token from which to start listing resources.

Returns:
  lazy-seq of :gcp.foreign.com.google.cloud/MonitoredResourceDescriptor.

Examples:
  (gcp.logging/list-MRDs {:pageSize 100})
  ; => #object[com.google.cloud.PageImpl ...]

See Also:
  Validate:     (gcp.logging/discover :validate 'list-MRDs [...])
  Schemas:      (gcp.logging/discover :schema :gcp.foreign.com.google.cloud/MonitoredResourceDescriptor {:depth 2})
                (gcp.logging/discover :schema :gcp.logging/Logging.ListOption {:depth 2})
                (gcp.logging/discover :schema :gcp.logging/MonitoredResourceDescriptorList {:depth 2})
                (gcp.logging/discover :schema :gcp.logging/client {:depth 2})
                (gcp.global/get-schema :gcp.logging/MonitoredResourceDescriptorList)
                (gcp.global/explain :gcp.logging/MonitoredResourceDescriptorList <args>)
  Dev Knowledge API (if gcp/developer-knowledge is on classpath):
                (gcp.developer-knowledge/search-document-chunks
                  {:query \"list-MRDs\"
                   :filter \"uri = \\\"https://docs.cloud.google.com/logging/*\\\"\"})"
  {:gcp/cmd :gcp.logging/MonitoredResourceDescriptorList}
  ([]
   (g/check-return! (:returns core/MonitoredResourceDescriptorList-command)
                    (core/execute! (core/->MonitoredResourceDescriptorList []))))
  ([cmd]
   (g/check-return! (:returns core/MonitoredResourceDescriptorList-command)
                    (core/execute! (core/->MonitoredResourceDescriptorList [cmd]))))
  ([client opts]
   (g/check-return! (:returns core/MonitoredResourceDescriptorList-command)
                    (core/execute! (core/->MonitoredResourceDescriptorList [client opts])))))

(defn list-exclusions
  "Lists logging exclusions with optional pagination support.

Semantics: Lazy seq · Read-only

Preferred:
  (gcp.logging/list-exclusions)
  (gcp.logging/list-exclusions {:pageSize 100})

Arities:
  0 args:
    (gcp.logging/list-exclusions)
  1 arg:
    (gcp.logging/list-exclusions <cmd>)
    (gcp.logging/list-exclusions <client>)
    (gcp.logging/list-exclusions <opts>)
  2 args:
    (gcp.logging/list-exclusions <client> <opts>)

Parameters:
  <client> :gcp.logging/client — A Logging client instance, LoggingOptions map/instance, or nil for the default client.
  <cmd>    :gcp.logging/ExclusionList — {:logging :gcp.logging/client (opt), :op {:= :gcp.logging/ExclusionList} (opt), :opts :gcp.logging/Logging.ListOption (opt)}
  <opts>   :gcp.logging/Logging.ListOption — Class for specifying options for listing sinks, monitored resources and monitored resource descriptors.
             :pageSize  :int (opt) — Returns an option to specify the maximum number of resources returned per page.
             :pageToken :string (opt) — Returns an option to specify the page token from which to start listing resources.

Returns:
  lazy-seq of :gcp.logging/Exclusion.

Examples:
  ;; List exclusions with a specified page size
  (gcp.logging/list-exclusions {:pageSize 100})

See Also:
  Validate:     (gcp.logging/discover :validate 'list-exclusions [...])
  Schemas:      (gcp.logging/discover :schema :gcp.logging/Exclusion {:depth 2})
                (gcp.logging/discover :schema :gcp.logging/ExclusionList {:depth 2})
                (gcp.logging/discover :schema :gcp.logging/Logging.ListOption {:depth 2})
                (gcp.logging/discover :schema :gcp.logging/client {:depth 2})
                (gcp.global/get-schema :gcp.logging/ExclusionList)
                (gcp.global/explain :gcp.logging/ExclusionList <args>)
  Dev Knowledge API (if gcp/developer-knowledge is on classpath):
                (gcp.developer-knowledge/search-document-chunks
                  {:query \"list-exclusions\"
                   :filter \"uri = \\\"https://docs.cloud.google.com/logging/*\\\"\"})"
  {:gcp/cmd :gcp.logging/ExclusionList}
  ([]
   (g/check-return! (:returns core/ExclusionList-command)
                    (core/execute! (core/->ExclusionList []))))
  ([cmd]
   (g/check-return! (:returns core/ExclusionList-command)
                    (core/execute! (core/->ExclusionList [cmd]))))
  ([client opts]
   (g/check-return! (:returns core/ExclusionList-command)
                    (core/execute! (core/->ExclusionList [client opts])))))

(defn list-log-entries
  "Lists log entries across projects, folders, or organizations, returning a Page object for consuming paginated results.

Semantics: Lazy seq · Read-only

Preferred:
  (gcp.logging/list-log-entries)
  (gcp.logging/list-log-entries {:filter \"logName=projects/my-project/logs/my-log\" :pageSize 50})

Pitfalls:
  - By default, a 24-hour filter is applied if no custom filter is specified.
  - Returns a paginated Page object; consuming all entries may require iteration.

Arities:
  0 args:
    (gcp.logging/list-log-entries)
  1 arg:
    (gcp.logging/list-log-entries <cmd>)
    (gcp.logging/list-log-entries <client>)
    (gcp.logging/list-log-entries <opts>)
  2 args:
    (gcp.logging/list-log-entries <client> <opts>)

Parameters:
  <client> :gcp.logging/client — A Logging client instance, LoggingOptions map/instance, or nil for the default client.
  <cmd>    :gcp.logging/LogEntryList — {:logging :gcp.logging/client (opt), :op {:= :gcp.logging/LogEntryList} (opt), :opts :gcp.logging/Logging.EntryListOption (opt)}
  <opts>   :gcp.logging/Logging.EntryListOption — Class for specifying options for listing log entries.
             :billingAccount :string (opt) — Returns an option to specify a billingAccount for the log entries to be listed.
             :filter         :string (opt) — Returns an option to specify a filter to the log entries to be listed.
             :folder         :string (opt) — Returns an option to specify a folder for the log entries to be listed.
             :organization   :string (opt) — Returns an option to specify an organization for the log entries to be listed.
             :pageSize       :int (opt) — Returns an option to specify the maximum number of log entries returned per page.
             :pageToken      :string (opt) — Returns an option to specify the page token from which to start listing log entries.
             :sortOrder      :tuple (opt) — Returns an option to sort log entries.

Returns:
  lazy-seq of :gcp.logging/LogEntry.

Examples:
  ;; List log entries with a custom filter and page size
  (gcp.logging/list-log-entries {:filter \"severity>=ERROR\" :pageSize 10})

See Also:
  Validate:     (gcp.logging/discover :validate 'list-log-entries [...])
  Schemas:      (gcp.logging/discover :schema :gcp.logging/LogEntry {:depth 2})
                (gcp.logging/discover :schema :gcp.logging/LogEntryList {:depth 2})
                (gcp.logging/discover :schema :gcp.logging/Logging.EntryListOption {:depth 2})
                (gcp.logging/discover :schema :gcp.logging/client {:depth 2})
                (gcp.global/get-schema :gcp.logging/LogEntryList)
                (gcp.global/explain :gcp.logging/LogEntryList <args>)
  Dev Knowledge API (if gcp/developer-knowledge is on classpath):
                (gcp.developer-knowledge/search-document-chunks
                  {:query \"list-log-entries\"
                   :filter \"uri = \\\"https://docs.cloud.google.com/logging/*\\\"\"})"
  {:gcp/cmd :gcp.logging/LogEntryList}
  ([]
   (g/check-return! (:returns core/LogEntryList-command)
                    (core/execute! (core/->LogEntryList []))))
  ([cmd]
   (g/check-return! (:returns core/LogEntryList-command)
                    (core/execute! (core/->LogEntryList [cmd]))))
  ([client opts]
   (g/check-return! (:returns core/LogEntryList-command)
                    (core/execute! (core/->LogEntryList [client opts])))))

(defn list-logs
  "Lists the log names from GCP Cloud Logging, returning a paginated Page object.

Semantics: Lazy seq · Read-only

Preferred:
  (gcp.logging/list-logs)
  (gcp.logging/list-logs {:pageSize 100})

Pitfalls:
  - Returns a Page object; iterating or consuming all results may make remote network calls for subsequent pages.

Arities:
  0 args:
    (gcp.logging/list-logs)
  1 arg:
    (gcp.logging/list-logs <cmd>)
    (gcp.logging/list-logs <client>)
    (gcp.logging/list-logs <opts>)
  2 args:
    (gcp.logging/list-logs <client> <opts>)

Parameters:
  <client> :gcp.logging/client — A Logging client instance, LoggingOptions map/instance, or nil for the default client.
  <cmd>    :gcp.logging/LogList — {:logging :gcp.logging/client (opt), :op {:= :gcp.logging/LogList} (opt), :opts :gcp.logging/Logging.ListOption (opt)}
  <opts>   :gcp.logging/Logging.ListOption — Class for specifying options for listing sinks, monitored resources and monitored resource descriptors.
             :pageSize  :int (opt) — Returns an option to specify the maximum number of resources returned per page.
             :pageToken :string (opt) — Returns an option to specify the page token from which to start listing resources.

Returns:
  lazy-seq of :string or nil.

Examples:
  ;; List log names with a specified page size
  (gcp.logging/list-logs {:pageSize 100})

See Also:
  Validate:     (gcp.logging/discover :validate 'list-logs [...])
  Schemas:      (gcp.logging/discover :schema :gcp.logging/LogList {:depth 2})
                (gcp.logging/discover :schema :gcp.logging/Logging.ListOption {:depth 2})
                (gcp.logging/discover :schema :gcp.logging/client {:depth 2})
                (gcp.global/get-schema :gcp.logging/LogList)
                (gcp.global/explain :gcp.logging/LogList <args>)
  Dev Knowledge API (if gcp/developer-knowledge is on classpath):
                (gcp.developer-knowledge/search-document-chunks
                  {:query \"list-logs\"
                   :filter \"uri = \\\"https://docs.cloud.google.com/logging/*\\\"\"})"
  {:gcp/cmd :gcp.logging/LogList}
  ([]
   (g/check-return! (:returns core/LogList-command)
                    (core/execute! (core/->LogList []))))
  ([cmd]
   (g/check-return! (:returns core/LogList-command)
                    (core/execute! (core/->LogList [cmd]))))
  ([client opts]
   (g/check-return! (:returns core/LogList-command)
                    (core/execute! (core/->LogList [client opts])))))

(defn list-metrics
  "Lists the metrics with optional pagination support, returning a Page object.

Semantics: Lazy seq · Read-only

Preferred:
  (gcp.logging/list-metrics {:pageSize 100})
  (gcp.logging/list-metrics nil {:pageSize 50})

Pitfalls:
  - Returns a Page object; consumers must iterate or fetch pages to process items.
  - Large metric lists require pagination via pageToken and pageSize options.

Arities:
  0 args:
    (gcp.logging/list-metrics)
  1 arg:
    (gcp.logging/list-metrics <cmd>)
    (gcp.logging/list-metrics <client>)
    (gcp.logging/list-metrics <opts>)
  2 args:
    (gcp.logging/list-metrics <client> <opts>)

Parameters:
  <client> :gcp.logging/client — A Logging client instance, LoggingOptions map/instance, or nil for the default client.
  <cmd>    :gcp.logging/MetricList — {:logging :gcp.logging/client (opt), :op {:= :gcp.logging/MetricList} (opt), :opts :gcp.logging/Logging.ListOption (opt)}
  <opts>   :gcp.logging/Logging.ListOption — Class for specifying options for listing sinks, monitored resources and monitored resource descriptors.
             :pageSize  :int (opt) — Returns an option to specify the maximum number of resources returned per page.
             :pageToken :string (opt) — Returns an option to specify the page token from which to start listing resources.

Returns:
  lazy-seq of :gcp.logging/MetricInfo.

Examples:
  (-> (gcp.logging/list-metrics {:pageSize 100}) .iterateAll seq)
  (gcp.logging/list-metrics nil {:pageSize 10 :pageToken \"token-abc\"})

See Also:
  Validate:     (gcp.logging/discover :validate 'list-metrics [...])
  Schemas:      (gcp.logging/discover :schema :gcp.logging/Logging.ListOption {:depth 2})
                (gcp.logging/discover :schema :gcp.logging/MetricInfo {:depth 2})
                (gcp.logging/discover :schema :gcp.logging/MetricList {:depth 2})
                (gcp.logging/discover :schema :gcp.logging/client {:depth 2})
                (gcp.global/get-schema :gcp.logging/MetricList)
                (gcp.global/explain :gcp.logging/MetricList <args>)
  Dev Knowledge API (if gcp/developer-knowledge is on classpath):
                (gcp.developer-knowledge/search-document-chunks
                  {:query \"list-metrics\"
                   :filter \"uri = \\\"https://docs.cloud.google.com/logging/*\\\"\"})"
  {:gcp/cmd :gcp.logging/MetricList}
  ([]
   (g/check-return! (:returns core/MetricList-command)
                    (core/execute! (core/->MetricList []))))
  ([cmd]
   (g/check-return! (:returns core/MetricList-command)
                    (core/execute! (core/->MetricList [cmd]))))
  ([client opts]
   (g/check-return! (:returns core/MetricList-command)
                    (core/execute! (core/->MetricList [client opts])))))

(defn list-sinks
  "Lists Cloud Logging sinks for a project. Returns a paginated result set of sinks.

Semantics: Lazy seq · Read-only

Preferred:
  (gcp.logging/list-sinks)
  (gcp.logging/list-sinks {:pageSize 100})

Pitfalls:
  - :opts map keys must use camelCase keywords (e.g. :pageSize, :pageToken).

Arities:
  0 args:
    (gcp.logging/list-sinks)
  1 arg:
    (gcp.logging/list-sinks <cmd>)
    (gcp.logging/list-sinks <client>)
    (gcp.logging/list-sinks <opts>)
  2 args:
    (gcp.logging/list-sinks <client> <opts>)

Parameters:
  <client> :gcp.logging/client — A Logging client instance, LoggingOptions map/instance, or nil for the default client.
  <cmd>    :gcp.logging/SinkList — {:logging :gcp.logging/client (opt), :op {:= :gcp.logging/SinkList} (opt), :opts :gcp.logging/Logging.ListOption (opt)}
  <opts>   :gcp.logging/Logging.ListOption — Class for specifying options for listing sinks, monitored resources and monitored resource descriptors.
             :pageSize  :int (opt) — Returns an option to specify the maximum number of resources returned per page.
             :pageToken :string (opt) — Returns an option to specify the page token from which to start listing resources.

Returns:
  lazy-seq of :gcp.logging/SinkInfo.

Examples:
  ;; List sinks with default options
  (gcp.logging/list-sinks)
  ;; List sinks with pagination size specified
  (gcp.logging/list-sinks {:pageSize 100})

See Also:
  Validate:     (gcp.logging/discover :validate 'list-sinks [...])
  Schemas:      (gcp.logging/discover :schema :gcp.logging/Logging.ListOption {:depth 2})
                (gcp.logging/discover :schema :gcp.logging/SinkInfo {:depth 2})
                (gcp.logging/discover :schema :gcp.logging/SinkList {:depth 2})
                (gcp.logging/discover :schema :gcp.logging/client {:depth 2})
                (gcp.global/get-schema :gcp.logging/SinkList)
                (gcp.global/explain :gcp.logging/SinkList <args>)
  Dev Knowledge API (if gcp/developer-knowledge is on classpath):
                (gcp.developer-knowledge/search-document-chunks
                  {:query \"list-sinks\"
                   :filter \"uri = \\\"https://docs.cloud.google.com/logging/*\\\"\"})"
  {:gcp/cmd :gcp.logging/SinkList}
  ([]
   (g/check-return! (:returns core/SinkList-command)
                    (core/execute! (core/->SinkList []))))
  ([cmd]
   (g/check-return! (:returns core/SinkList-command)
                    (core/execute! (core/->SinkList [cmd]))))
  ([client opts]
   (g/check-return! (:returns core/SinkList-command)
                    (core/execute! (core/->SinkList [client opts])))))

(defn populate-metadata
  "Populates empty metadata fields (such as HTTP request, trace, span, and source location) on a collection of log entries.

Semantics: Pure local · Read-only

Preferred:
  (gcp.logging/populate-metadata {:entries [] :exclusionPaths [\"com.example.Exclude\"] :resource {:type \"global\" :labels {}}})
  (gcp.logging/populate-metadata [] {:type \"global\" :labels {}} [\"com.example.Exclude\"])

Arities:
  1 arg:
    (gcp.logging/populate-metadata <cmd>)
  3 args:
    (gcp.logging/populate-metadata <entries> <resource> <exclusionPaths>)
  4 args:
    (gcp.logging/populate-metadata <client> <entries> <resource> <exclusionPaths>)

Parameters:
  <client>         :gcp.logging/client — A Logging client instance, LoggingOptions map/instance, or nil for the default client.
  <cmd>            :gcp.logging/PopulateMetadata — {:entries [:sequential :gcp.logging/LogEntry] (req), :exclusionPaths [:sequential :string] (req), :logging :gcp.logging/client (opt), :op {:= :gcp.logging/PopulateMetadata} (opt), :resource :gcp.foreign.com.google.cloud/MonitoredResource (req)}
  <entries>        [:gcp.logging/LogEntry ...]
  <exclusionPaths> [:string ...]
  <resource>       :gcp.foreign.com.google.cloud/MonitoredResource

Returns:
  lazy-seq of :gcp.logging/LogEntry.

Examples:
  ;; Populate metadata for log entries using a map command
  (gcp.logging/populate-metadata {:entries [] :exclusionPaths [\"com.example.Exclude\"] :resource {:type \"global\" :labels {}}})

See Also:
  Validate:     (gcp.logging/discover :validate 'populate-metadata [...])
  Schemas:      (gcp.logging/discover :schema :gcp.foreign.com.google.cloud/MonitoredResource {:depth 2})
                (gcp.logging/discover :schema :gcp.logging/LogEntry {:depth 2})
                (gcp.logging/discover :schema :gcp.logging/PopulateMetadata {:depth 2})
                (gcp.logging/discover :schema :gcp.logging/client {:depth 2})
                (gcp.global/get-schema :gcp.logging/PopulateMetadata)
                (gcp.global/explain :gcp.logging/PopulateMetadata <args>)
  Dev Knowledge API (if gcp/developer-knowledge is on classpath):
                (gcp.developer-knowledge/search-document-chunks
                  {:query \"populate-metadata\"
                   :filter \"uri = \\\"https://docs.cloud.google.com/logging/*\\\"\"})"
  {:gcp/cmd :gcp.logging/PopulateMetadata}
  ([cmd]
   (g/check-return! (:returns core/PopulateMetadata-command)
                    (core/execute! (core/->PopulateMetadata [cmd]))))
  ([entries resource exclusionPaths]
   (g/check-return! (:returns core/PopulateMetadata-command)
                    (core/execute! (core/->PopulateMetadata [entries resource exclusionPaths]))))
  ([client entries resource exclusionPaths]
   (g/check-return! (:returns core/PopulateMetadata-command)
                    (core/execute! (core/->PopulateMetadata [client entries resource exclusionPaths])))))

(defn set-flush-severity
  "Sets the minimum severity level that triggers an immediate asynchronous log flush.

Semantics: Pure local · Update/Mutate

Preferred:
  (gcp.logging/set-flush-severity \"WARNING\")
  (gcp.logging/set-flush-severity nil \"ERROR\")
  (gcp.logging/set-flush-severity {:severity \"ERROR\"})

Pitfalls:
  - Enabling this can cause leaking and hanging threads (see BUG(2796), BUG(3880)); explicit calls to flush may be required.

Arities:
  1 arg:
    (gcp.logging/set-flush-severity <cmd>)
    (gcp.logging/set-flush-severity <severity>)
  2 args:
    (gcp.logging/set-flush-severity <client> <severity>)

Parameters:
  <client>   :gcp.logging/client — A Logging client instance, LoggingOptions map/instance, or nil for the default client.
  <cmd>      :gcp.logging/FlushSeveritySet — {:logging :gcp.logging/client (opt), :op {:= :gcp.logging/FlushSeveritySet} (opt), :severity :gcp.logging/Severity (req)}
  <severity> :gcp.logging/Severity

Returns:
  nil.

Examples:
  ;; Set flush severity to ERROR for the default client
  (gcp.logging/set-flush-severity \"ERROR\")
  ;; Set flush severity using a command map with a specific client
  (gcp.logging/set-flush-severity {:logging nil :severity \"WARNING\"})

See Also:
  Validate:     (gcp.logging/discover :validate 'set-flush-severity [...])
  Schemas:      (gcp.logging/discover :schema :gcp.logging/FlushSeveritySet {:depth 2})
                (gcp.logging/discover :schema :gcp.logging/Severity {:depth 2})
                (gcp.logging/discover :schema :gcp.logging/client {:depth 2})
                (gcp.global/get-schema :gcp.logging/FlushSeveritySet)
                (gcp.global/explain :gcp.logging/FlushSeveritySet <args>)
  Dev Knowledge API (if gcp/developer-knowledge is on classpath):
                (gcp.developer-knowledge/search-document-chunks
                  {:query \"set-flush-severity\"
                   :filter \"uri = \\\"https://docs.cloud.google.com/logging/*\\\"\"})"
  {:gcp/cmd :gcp.logging/FlushSeveritySet}
  ([cmd]
   (g/check-return! (:returns core/FlushSeveritySet-command)
                    (core/execute! (core/->FlushSeveritySet [cmd]))))
  ([client severity]
   (g/check-return! (:returns core/FlushSeveritySet-command)
                    (core/execute! (core/->FlushSeveritySet [client severity])))))

(defn set-write-synchronicity
  "Sets synchronicity `Synchronicity` of logging writes, defaults to asynchronous.

Semantics: Pure local · Update/Mutate

Preferred:
  (gcp.logging/set-write-synchronicity {:synchronicity \"SYNC\"})

Arities:
  1 arg:
    (gcp.logging/set-write-synchronicity <cmd>)
    (gcp.logging/set-write-synchronicity <synchronicity>)
  2 args:
    (gcp.logging/set-write-synchronicity <client> <synchronicity>)

Parameters:
  <client>        :gcp.logging/client — A Logging client instance, LoggingOptions map/instance, or nil for the default client.
  <cmd>           :gcp.logging/WriteSynchronicitySet — {:logging :gcp.logging/client (opt), :op {:= :gcp.logging/WriteSynchronicitySet} (opt), :synchronicity :gcp.logging/Synchronicity (req)}
  <synchronicity> :gcp.logging/Synchronicity

Returns:
  nil.

See Also:
  Validate:     (gcp.logging/discover :validate 'set-write-synchronicity [...])
  Schemas:      (gcp.logging/discover :schema :gcp.logging/Synchronicity {:depth 2})
                (gcp.logging/discover :schema :gcp.logging/WriteSynchronicitySet {:depth 2})
                (gcp.logging/discover :schema :gcp.logging/client {:depth 2})
                (gcp.global/get-schema :gcp.logging/WriteSynchronicitySet)
                (gcp.global/explain :gcp.logging/WriteSynchronicitySet <args>)
  Dev Knowledge API (if gcp/developer-knowledge is on classpath):
                (gcp.developer-knowledge/search-document-chunks
                  {:query \"set-write-synchronicity\"
                   :filter \"uri = \\\"https://docs.cloud.google.com/logging/*\\\"\"})"
  {:gcp/cmd :gcp.logging/WriteSynchronicitySet}
  ([cmd]
   (g/check-return! (:returns core/WriteSynchronicitySet-command)
                    (core/execute! (core/->WriteSynchronicitySet [cmd]))))
  ([client synchronicity]
   (g/check-return! (:returns core/WriteSynchronicitySet-command)
                    (core/execute! (core/->WriteSynchronicitySet [client synchronicity])))))

(defn tail-log-entries
  "Sends a request to stream fresh log entries, returning a stream object to iterate through the results.

Semantics: Streaming · Read-only

Preferred:
  (gcp.logging/tail-log-entries {:project \"my_project_id\"})
  (gcp.logging/tail-log-entries nil {:filter \"severity >= ERROR\"})

Pitfalls:
  - Returns a LogEntryServerStream; call .cancel() on the stream object to stop streaming when iterating.
  - Buffer window values must be between 0-60000 ms (default 2000 ms).

Arities:
  0 args:
    (gcp.logging/tail-log-entries)
  1 arg:
    (gcp.logging/tail-log-entries <cmd>)
    (gcp.logging/tail-log-entries <client>)
    (gcp.logging/tail-log-entries <opts>)
  2 args:
    (gcp.logging/tail-log-entries <client> <opts>)

Parameters:
  <client> :gcp.logging/client — A Logging client instance, LoggingOptions map/instance, or nil for the default client.
  <cmd>    :gcp.logging/LogEntryTail — {:logging :gcp.logging/client (opt), :op {:= :gcp.logging/LogEntryTail} (opt), :opts :gcp.logging/Logging.TailOption (opt)}
  <opts>   :gcp.logging/Logging.TailOption — Class for specifying options for tailing log entries.
             :billingAccount :string (opt) — Returns an option to specify a billingAccount for the log entries to be tailed.
             :bufferWindow   :string (opt) — Returns an option to specify the amount of time to buffer log entries at the server before being returned to prevent out of order results due to late arriving log entries.
             :filter         :string (opt) — Returns an option to specify a filter to the log entries to be tailed.
             :folder         :string (opt) — Returns an option to specify a folder for the log entries to be tailed.
             :organization   :string (opt) — Returns an option to specify an organization for the log entries to be tailed.
             :project        :string (opt) — Returns an option to specify a project for the log entries to be tailed.

Returns:
  handle com.google.cloud.logging.LogEntryServerStream.

Examples:
  (let [stream (gcp.logging/tail-log-entries {:project \"my_project_id\"})]
     ;; iterate through the LogEntryServerStream
     (.iterator stream))

See Also:
  Validate:     (gcp.logging/discover :validate 'tail-log-entries [...])
  Schemas:      (gcp.logging/discover :schema :gcp.logging/LogEntryTail {:depth 2})
                (gcp.logging/discover :schema :gcp.logging/Logging.TailOption {:depth 2})
                (gcp.logging/discover :schema :gcp.logging/client {:depth 2})
                (gcp.global/get-schema :gcp.logging/LogEntryTail)
                (gcp.global/explain :gcp.logging/LogEntryTail <args>)
  Dev Knowledge API (if gcp/developer-knowledge is on classpath):
                (gcp.developer-knowledge/search-document-chunks
                  {:query \"tail-log-entries\"
                   :filter \"uri = \\\"https://docs.cloud.google.com/logging/*\\\"\"})"
  {:gcp/cmd :gcp.logging/LogEntryTail}
  ([]
   (g/check-return! (:returns core/LogEntryTail-command)
                    (core/execute! (core/->LogEntryTail []))))
  ([cmd]
   (g/check-return! (:returns core/LogEntryTail-command)
                    (core/execute! (core/->LogEntryTail [cmd]))))
  ([client opts]
   (g/check-return! (:returns core/LogEntryTail-command)
                    (core/execute! (core/->LogEntryTail [client opts])))))

(defn update-exclusion
  "Updates one or more properties of an existing log exclusion.

Semantics: Sync/Blocking · Update/Mutate

Preferred:
  (gcp.logging/update-exclusion {:name \"my-exclusion\" :filter \"resource.type=gcs_bucket\" :description \"Updated description\"})
  (gcp.logging/update-exclusion nil {:name \"my-exclusion\" :filter \"resource.type=gcs_bucket\" :description \"Updated description\"})

Pitfalls:
  - The name and filter properties are required when updating an exclusion.
  - Requires roles/logging.admin or equivalent IAM permissions.

Arities:
  1 arg:
    (gcp.logging/update-exclusion <cmd>)
    (gcp.logging/update-exclusion <exclusion>)
  2 args:
    (gcp.logging/update-exclusion <client> <exclusion>)

Parameters:
  <client>    :gcp.logging/client — A Logging client instance, LoggingOptions map/instance, or nil for the default client.
  <cmd>       :gcp.logging/ExclusionUpdate — {:exclusion :gcp.logging/Exclusion (req), :logging :gcp.logging/client (opt), :op {:= :gcp.logging/ExclusionUpdate} (opt)}
  <exclusion> :gcp.logging/Exclusion — Specifies a set of log entries that are not to be stored in Logging.

Returns:
  :gcp.logging/Exclusion.

Examples:
  ;; Update an existing log exclusion filter and description
  (gcp.logging/update-exclusion {:name \"my-exclusion\" :filter \"resource.type=gcs_bucket\" :description \"Updated description\"})
  ;; Update an exclusion using an explicit client (or nil for default)
  (gcp.logging/update-exclusion nil {:name \"my-exclusion\" :filter \"resource.type=gcs_bucket\" :description \"Updated description\"})

See Also:
  Validate:     (gcp.logging/discover :validate 'update-exclusion [...])
  Schemas:      (gcp.logging/discover :schema :gcp.logging/Exclusion {:depth 2})
                (gcp.logging/discover :schema :gcp.logging/ExclusionUpdate {:depth 2})
                (gcp.logging/discover :schema :gcp.logging/client {:depth 2})
                (gcp.global/get-schema :gcp.logging/ExclusionUpdate)
                (gcp.global/explain :gcp.logging/ExclusionUpdate <args>)
  Dev Knowledge API (if gcp/developer-knowledge is on classpath):
                (gcp.developer-knowledge/search-document-chunks
                  {:query \"update-exclusion\"
                   :filter \"uri = \\\"https://docs.cloud.google.com/logging/*\\\"\"})
  Docs:         https://docs.cloud.google.com/logging/docs/reference/v2/rest/v2/projects.exclusions/patch"
  {:gcp/cmd :gcp.logging/ExclusionUpdate}
  ([cmd]
   (g/check-return! (:returns core/ExclusionUpdate-command)
                    (core/execute! (core/->ExclusionUpdate [cmd]))))
  ([client exclusion]
   (g/check-return! (:returns core/ExclusionUpdate-command)
                    (core/execute! (core/->ExclusionUpdate [client exclusion])))))

(defn update-metric
  "Updates a logs-based metric or creates one if it does not exist.

Semantics: Sync/Blocking · Update/Mutate

Preferred:
  (gcp.logging/update-metric {:metric {:name \"my-metric\" :filter \"severity>=ERROR\"}})
  (gcp.logging/update-metric nil {:name \"my-metric\" :filter \"severity>=ERROR\"})

Arities:
  1 arg:
    (gcp.logging/update-metric <cmd>)
    (gcp.logging/update-metric <metric>)
  2 args:
    (gcp.logging/update-metric <client> <metric>)

Parameters:
  <client> :gcp.logging/client — A Logging client instance, LoggingOptions map/instance, or nil for the default client.
  <cmd>    :gcp.logging/MetricUpdate — {:logging :gcp.logging/client (opt), :metric :gcp.logging/MetricInfo (req), :op {:= :gcp.logging/MetricUpdate} (opt)}
  <metric> :gcp.logging/MetricInfo — Cloud Logging metrics describe logs-based metric.

Returns:
  :gcp.logging/MetricInfo.

Examples:
  ;; Update or create a logs-based metric
  (gcp.logging/update-metric {:metric {:name \"severe-errors\" :filter \"severity>=ERROR\" :description \"Updated description\"}})

See Also:
  Validate:     (gcp.logging/discover :validate 'update-metric [...])
  Schemas:      (gcp.logging/discover :schema :gcp.logging/MetricInfo {:depth 2})
                (gcp.logging/discover :schema :gcp.logging/MetricUpdate {:depth 2})
                (gcp.logging/discover :schema :gcp.logging/client {:depth 2})
                (gcp.global/get-schema :gcp.logging/MetricUpdate)
                (gcp.global/explain :gcp.logging/MetricUpdate <args>)
  Dev Knowledge API (if gcp/developer-knowledge is on classpath):
                (gcp.developer-knowledge/search-document-chunks
                  {:query \"update-metric\"
                   :filter \"uri = \\\"https://docs.cloud.google.com/logging/*\\\"\"})
  Docs:         https://docs.cloud.google.com/logging/docs/reference/v2/rest/v2/projects.metrics/update"
  {:gcp/cmd :gcp.logging/MetricUpdate}
  ([cmd]
   (g/check-return! (:returns core/MetricUpdate-command)
                    (core/execute! (core/->MetricUpdate [cmd]))))
  ([client metric]
   (g/check-return! (:returns core/MetricUpdate-command)
                    (core/execute! (core/->MetricUpdate [client metric])))))

(defn update-sink
  "Updates an existing Cloud Logging sink with new destination or filter settings. Throws a LoggingException if the sink does not exist.

Semantics: Sync/Blocking · Update/Mutate

Preferred:
  (gcp.logging/update-sink {:name \"my-sink\", :destination {:type \"DATASET\", :dataset \"my_dataset\"}, :filter \"severity>=ERROR\"})
  (gcp.logging/update-sink {:projectId \"my-project-id\"} {:name \"my-sink\", :destination {:type \"DATASET\", :dataset \"my_dataset\"}, :filter \"severity>=ERROR\"})

Pitfalls:
  - Does not create the sink if it does not exist; throws a LoggingException instead of creating it.
  - Destination requires explicit camelCase keys and a discriminator :type (\"BUCKET\", \"DATASET\", \"LOGGING_BUCKET\", or \"TOPIC\").

Arities:
  1 arg:
    (gcp.logging/update-sink <cmd>)
    (gcp.logging/update-sink <sink>)
  2 args:
    (gcp.logging/update-sink <client> <sink>)

Parameters:
  <client> :gcp.logging/client — A Logging client instance, LoggingOptions map/instance, or nil for the default client.
  <cmd>    :gcp.logging/SinkUpdate — {:logging :gcp.logging/client (opt), :op {:= :gcp.logging/SinkUpdate} (opt), :sink :gcp.logging/SinkInfo (req)}
  <sink>   :gcp.logging/SinkInfo

Returns:
  :gcp.logging/SinkInfo.

Examples:
  ;; Update an existing sink filter and destination
  (gcp.logging/update-sink
   {:name \"my-sink\"
    :destination {:type \"DATASET\", :dataset \"my_dataset\"}
    :filter \"severity>=ERROR\"})
  ;; Update a sink using explicit client options
  (gcp.logging/update-sink
   {:projectId \"my-project-id\"}
   {:name \"my-sink\"
    :destination {:type \"TOPIC\", :topic \"my-topic\"}
    :filter \"severity>=WARNING\"})

See Also:
  Validate:     (gcp.logging/discover :validate 'update-sink [...])
  Schemas:      (gcp.logging/discover :schema :gcp.logging/SinkInfo {:depth 2})
                (gcp.logging/discover :schema :gcp.logging/SinkUpdate {:depth 2})
                (gcp.logging/discover :schema :gcp.logging/client {:depth 2})
                (gcp.global/get-schema :gcp.logging/SinkUpdate)
                (gcp.global/explain :gcp.logging/SinkUpdate <args>)
  Dev Knowledge API (if gcp/developer-knowledge is on classpath):
                (gcp.developer-knowledge/search-document-chunks
                  {:query \"update-sink\"
                   :filter \"uri = \\\"https://docs.cloud.google.com/logging/*\\\"\"})
  Docs:         https://docs.cloud.google.com/logging/docs/reference/v2/rest/v2/projects.sinks/update"
  {:gcp/cmd :gcp.logging/SinkUpdate}
  ([cmd]
   (g/check-return! (:returns core/SinkUpdate-command)
                    (core/execute! (core/->SinkUpdate [cmd]))))
  ([client sink]
   (g/check-return! (:returns core/SinkUpdate-command)
                    (core/execute! (core/->SinkUpdate [client sink])))))

(defn write
  "Sends one or more log entries to Cloud Logging, optionally specifying a client, write options, or log name.

Semantics: Sync/Blocking · Create/Write

Arities:
  1 arg:
    (gcp.logging/write <cmd>)
    (gcp.logging/write <entries>)
  2 args:
    (gcp.logging/write <client> <entries>)
    (gcp.logging/write <entries> <opts>)
  3 args:
    (gcp.logging/write <client> <entries> <opts>)

Parameters:
  <client>  :gcp.logging/client — A Logging client instance, LoggingOptions map/instance, or nil for the default client.
  <cmd>     :gcp.logging/LogEntryWrite — {:entries [:sequential :gcp.logging/LogEntry] (req), :logging :gcp.logging/client (opt), :op {:= :gcp.logging/LogEntryWrite} (opt), :opts :gcp.logging/Logging.WriteOption (opt)}
  <entries> [:gcp.logging/LogEntry ...]
  <opts>    :gcp.logging/Logging.WriteOption — Class for specifying options for writing log entries.
              :autoPopulateMetadata :boolean (opt) — Returns an option to opt-out automatic population of log entries metadata fields that are not set.
              :destination          :gcp.logging/LogDestinationName (opt) — Returns an option to specify a log destination resource path (see `LogDestinationName` for details)
              :labels               {map-of simple-keyword? | :string :string} (opt) — Sets an option to specify (key, value) pairs that are added to the `com.google.cloud.logging.LogEntry#getLabels() LogEntry#getLabels()` of each log entry written, except when a log entry already has a value associated to the same key.
              :logName              :string (opt) — Returns an option to specify a default log name (see `com.google.cloud.logging.LogEntry#getLogName() LogEntry#getLogName()`) for those log entries that do not specify their own log name.
              :partialSuccess       :boolean (opt) — Returns an option to set partialSuccess flag.
              :resource             :gcp.foreign.com.google.cloud/MonitoredResource (opt) — Returns an option to specify a default monitored resource (see `com.google.cloud.logging.LogEntry#getResource() LogEntry#getResource()`) for those log entries that do not specify their own resource.

Returns:
  nil.

See Also:
  Validate:     (gcp.logging/discover :validate 'write [...])
  Schemas:      (gcp.logging/discover :schema :gcp.logging/LogEntryWrite {:depth 2})
                (gcp.logging/discover :schema :gcp.logging/Logging.WriteOption {:depth 2})
                (gcp.logging/discover :schema :gcp.logging/client {:depth 2})
                (gcp.global/get-schema :gcp.logging/LogEntryWrite)
                (gcp.global/explain :gcp.logging/LogEntryWrite <args>)
  Dev Knowledge API (if gcp/developer-knowledge is on classpath):
                (gcp.developer-knowledge/search-document-chunks
                  {:query \"write\"
                   :filter \"uri = \\\"https://docs.cloud.google.com/logging/*\\\"\"})"
  {:gcp/cmd :gcp.logging/LogEntryWrite}
  ([cmd]
   (g/check-return! (:returns core/LogEntryWrite-command)
                    (core/execute! (core/->LogEntryWrite [cmd]))))
  ([client entries]
   (g/check-return! (:returns core/LogEntryWrite-command)
                    (core/execute! (core/->LogEntryWrite [client entries]))))
  ([client entries opts]
   (g/check-return! (:returns core/LogEntryWrite-command)
                    (core/execute! (core/->LogEntryWrite [client entries opts])))))
