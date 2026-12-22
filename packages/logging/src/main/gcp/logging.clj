;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.logging
  {:gcp.dev/facade-hash "044c0f28-ce18-5be7-8623-6516cc1aab58"}
  (:refer-clojure :exclude [flush])
  (:require
   [gcp.logging.core :as core]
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
  "Invokes gcp.logging/create-exclusion.

Preferred:
  (gcp.logging/create-exclusion {:exclusion {:filter \"example\", :name \"example\"}})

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
  [& args]
  (core/execute! (core/->ExclusionCreate (vec args))))

(defn create-metric
  "Invokes gcp.logging/create-metric.

Preferred:
  (gcp.logging/create-metric {:metric {:filter \"example\", :name \"example\"}})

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
  [& args]
  (core/execute! (core/->MetricCreate (vec args))))

(defn create-sink
  "Invokes gcp.logging/create-sink.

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
  [& args]
  (core/execute! (core/->SinkCreate (vec args))))

(defn delete-exclusion
  "Invokes gcp.logging/delete-exclusion.

Preferred:
  (gcp.logging/delete-exclusion {:name \"example\"})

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
  [& args]
  (core/execute! (core/->ExclusionDelete (vec args))))

(defn delete-log
  "Invokes gcp.logging/delete-log.

Preferred:
  (gcp.logging/delete-log {:log \"example\"})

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
                   :filter \"uri = \\\"https://docs.cloud.google.com/logging/*\\\"\"})"
  [& args]
  (core/execute! (core/->LogDelete (vec args))))

(defn delete-metric
  "Invokes gcp.logging/delete-metric.

Preferred:
  (gcp.logging/delete-metric {:name \"example\"})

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
  [& args]
  (core/execute! (core/->MetricDelete (vec args))))

(defn delete-sink
  "Invokes gcp.logging/delete-sink.

Preferred:
  (gcp.logging/delete-sink {:name \"example\"})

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
  [& args]
  (core/execute! (core/->SinkDelete (vec args))))

(defn flush
  "Invokes gcp.logging/flush.

Preferred:
  (gcp.logging/flush {})

Arities:
  0 args:
    (gcp.logging/flush)
  1 arg:
    (gcp.logging/flush <cmd>)
    (gcp.logging/flush <client>)

Parameters:
  <client> :gcp.logging/client — A Logging client instance, LoggingOptions map/instance, or nil for the default client.
  <cmd>    :gcp.logging/Flush — {:logging :gcp.logging/client (opt), :op {:= :gcp.logging/Flush} (opt)}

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
  [& args]
  (core/execute! (core/->Flush (vec args))))

(defn get-exclusion
  "Invokes gcp.logging/get-exclusion.

Preferred:
  (gcp.logging/get-exclusion {:name \"example\"})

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

See Also:
  Validate:     (gcp.logging/discover :validate 'get-exclusion [...])
  Schemas:      (gcp.logging/discover :schema :gcp.logging/ExclusionGet {:depth 2})
                (gcp.logging/discover :schema :gcp.logging/client {:depth 2})
                (gcp.global/get-schema :gcp.logging/ExclusionGet)
                (gcp.global/explain :gcp.logging/ExclusionGet <args>)
  Dev Knowledge API (if gcp/developer-knowledge is on classpath):
                (gcp.developer-knowledge/search-document-chunks
                  {:query \"get-exclusion\"
                   :filter \"uri = \\\"https://docs.cloud.google.com/logging/*\\\"\"})"
  [& args]
  (core/execute! (core/->ExclusionGet (vec args))))

(defn get-flush-severity
  "Invokes gcp.logging/get-flush-severity.

Preferred:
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
  [& args]
  (core/execute! (core/->FlushSeverityGet (vec args))))

(defn get-metric
  "Invokes gcp.logging/get-metric.

Preferred:
  (gcp.logging/get-metric {:name \"example\"})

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

See Also:
  Validate:     (gcp.logging/discover :validate 'get-metric [...])
  Schemas:      (gcp.logging/discover :schema :gcp.logging/MetricGet {:depth 2})
                (gcp.logging/discover :schema :gcp.logging/client {:depth 2})
                (gcp.global/get-schema :gcp.logging/MetricGet)
                (gcp.global/explain :gcp.logging/MetricGet <args>)
  Dev Knowledge API (if gcp/developer-knowledge is on classpath):
                (gcp.developer-knowledge/search-document-chunks
                  {:query \"get-metric\"
                   :filter \"uri = \\\"https://docs.cloud.google.com/logging/*\\\"\"})"
  [& args]
  (core/execute! (core/->MetricGet (vec args))))

(defn get-sink
  "Invokes gcp.logging/get-sink.

Preferred:
  (gcp.logging/get-sink {:name \"example\"})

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

See Also:
  Validate:     (gcp.logging/discover :validate 'get-sink [...])
  Schemas:      (gcp.logging/discover :schema :gcp.logging/SinkGet {:depth 2})
                (gcp.logging/discover :schema :gcp.logging/client {:depth 2})
                (gcp.global/get-schema :gcp.logging/SinkGet)
                (gcp.global/explain :gcp.logging/SinkGet <args>)
  Dev Knowledge API (if gcp/developer-knowledge is on classpath):
                (gcp.developer-knowledge/search-document-chunks
                  {:query \"get-sink\"
                   :filter \"uri = \\\"https://docs.cloud.google.com/logging/*\\\"\"})"
  [& args]
  (core/execute! (core/->SinkGet (vec args))))

(defn get-write-synchronicity
  "Invokes gcp.logging/get-write-synchronicity.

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
  [& args]
  (core/execute! (core/->WriteSynchronicityGet (vec args))))

(defn list-MRDs
  "Invokes gcp.logging/list-MRDs.

Preferred:
  (gcp.logging/list-MRDs {})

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

See Also:
  Validate:     (gcp.logging/discover :validate 'list-MRDs [...])
  Schemas:      (gcp.logging/discover :schema :gcp.logging/Logging.ListOption {:depth 2})
                (gcp.logging/discover :schema :gcp.logging/MonitoredResourceDescriptorList {:depth 2})
                (gcp.logging/discover :schema :gcp.logging/client {:depth 2})
                (gcp.global/get-schema :gcp.logging/MonitoredResourceDescriptorList)
                (gcp.global/explain :gcp.logging/MonitoredResourceDescriptorList <args>)
  Dev Knowledge API (if gcp/developer-knowledge is on classpath):
                (gcp.developer-knowledge/search-document-chunks
                  {:query \"list-MRDs\"
                   :filter \"uri = \\\"https://docs.cloud.google.com/logging/*\\\"\"})"
  [& args]
  (core/execute! (core/->MonitoredResourceDescriptorList (vec args))))

(defn list-exclusions
  "Invokes gcp.logging/list-exclusions.

Preferred:
  (gcp.logging/list-exclusions {})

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

See Also:
  Validate:     (gcp.logging/discover :validate 'list-exclusions [...])
  Schemas:      (gcp.logging/discover :schema :gcp.logging/ExclusionList {:depth 2})
                (gcp.logging/discover :schema :gcp.logging/Logging.ListOption {:depth 2})
                (gcp.logging/discover :schema :gcp.logging/client {:depth 2})
                (gcp.global/get-schema :gcp.logging/ExclusionList)
                (gcp.global/explain :gcp.logging/ExclusionList <args>)
  Dev Knowledge API (if gcp/developer-knowledge is on classpath):
                (gcp.developer-knowledge/search-document-chunks
                  {:query \"list-exclusions\"
                   :filter \"uri = \\\"https://docs.cloud.google.com/logging/*\\\"\"})"
  [& args]
  (core/execute! (core/->ExclusionList (vec args))))

(defn list-log-entries
  "Invokes gcp.logging/list-log-entries.

Preferred:
  (gcp.logging/list-log-entries {})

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

See Also:
  Validate:     (gcp.logging/discover :validate 'list-log-entries [...])
  Schemas:      (gcp.logging/discover :schema :gcp.logging/LogEntryList {:depth 2})
                (gcp.logging/discover :schema :gcp.logging/Logging.EntryListOption {:depth 2})
                (gcp.logging/discover :schema :gcp.logging/client {:depth 2})
                (gcp.global/get-schema :gcp.logging/LogEntryList)
                (gcp.global/explain :gcp.logging/LogEntryList <args>)
  Dev Knowledge API (if gcp/developer-knowledge is on classpath):
                (gcp.developer-knowledge/search-document-chunks
                  {:query \"list-log-entries\"
                   :filter \"uri = \\\"https://docs.cloud.google.com/logging/*\\\"\"})"
  [& args]
  (core/execute! (core/->LogEntryList (vec args))))

(defn list-logs
  "Invokes gcp.logging/list-logs.

Preferred:
  (gcp.logging/list-logs {})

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
  [& args]
  (core/execute! (core/->LogList (vec args))))

(defn list-metrics
  "Invokes gcp.logging/list-metrics.

Preferred:
  (gcp.logging/list-metrics {})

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

See Also:
  Validate:     (gcp.logging/discover :validate 'list-metrics [...])
  Schemas:      (gcp.logging/discover :schema :gcp.logging/Logging.ListOption {:depth 2})
                (gcp.logging/discover :schema :gcp.logging/MetricList {:depth 2})
                (gcp.logging/discover :schema :gcp.logging/client {:depth 2})
                (gcp.global/get-schema :gcp.logging/MetricList)
                (gcp.global/explain :gcp.logging/MetricList <args>)
  Dev Knowledge API (if gcp/developer-knowledge is on classpath):
                (gcp.developer-knowledge/search-document-chunks
                  {:query \"list-metrics\"
                   :filter \"uri = \\\"https://docs.cloud.google.com/logging/*\\\"\"})"
  [& args]
  (core/execute! (core/->MetricList (vec args))))

(defn list-sinks
  "Invokes gcp.logging/list-sinks.

Preferred:
  (gcp.logging/list-sinks {})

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

See Also:
  Validate:     (gcp.logging/discover :validate 'list-sinks [...])
  Schemas:      (gcp.logging/discover :schema :gcp.logging/Logging.ListOption {:depth 2})
                (gcp.logging/discover :schema :gcp.logging/SinkList {:depth 2})
                (gcp.logging/discover :schema :gcp.logging/client {:depth 2})
                (gcp.global/get-schema :gcp.logging/SinkList)
                (gcp.global/explain :gcp.logging/SinkList <args>)
  Dev Knowledge API (if gcp/developer-knowledge is on classpath):
                (gcp.developer-knowledge/search-document-chunks
                  {:query \"list-sinks\"
                   :filter \"uri = \\\"https://docs.cloud.google.com/logging/*\\\"\"})"
  [& args]
  (core/execute! (core/->SinkList (vec args))))

(defn populate-metadata
  "Invokes gcp.logging/populate-metadata.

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

See Also:
  Validate:     (gcp.logging/discover :validate 'populate-metadata [...])
  Schemas:      (gcp.logging/discover :schema :gcp.foreign.com.google.cloud/MonitoredResource {:depth 2})
                (gcp.logging/discover :schema :gcp.logging/PopulateMetadata {:depth 2})
                (gcp.logging/discover :schema :gcp.logging/client {:depth 2})
                (gcp.global/get-schema :gcp.logging/PopulateMetadata)
                (gcp.global/explain :gcp.logging/PopulateMetadata <args>)
  Dev Knowledge API (if gcp/developer-knowledge is on classpath):
                (gcp.developer-knowledge/search-document-chunks
                  {:query \"populate-metadata\"
                   :filter \"uri = \\\"https://docs.cloud.google.com/logging/*\\\"\"})"
  [& args]
  (core/execute! (core/->PopulateMetadata (vec args))))

(defn set-flush-severity
  "Invokes gcp.logging/set-flush-severity.

Preferred:
  (gcp.logging/set-flush-severity {:severity \"NONE\"})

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
  [& args]
  (core/execute! (core/->FlushSeveritySet (vec args))))

(defn set-write-synchronicity
  "Invokes gcp.logging/set-write-synchronicity.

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
  [& args]
  (core/execute! (core/->WriteSynchronicitySet (vec args))))

(defn tail-log-entries
  "Invokes gcp.logging/tail-log-entries.

Preferred:
  (gcp.logging/tail-log-entries {})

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
  [& args]
  (core/execute! (core/->LogEntryTail (vec args))))

(defn update-exclusion
  "Invokes gcp.logging/update-exclusion.

Preferred:
  (gcp.logging/update-exclusion {:exclusion {:filter \"example\", :name \"example\"}})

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
                   :filter \"uri = \\\"https://docs.cloud.google.com/logging/*\\\"\"})"
  [& args]
  (core/execute! (core/->ExclusionUpdate (vec args))))

(defn update-metric
  "Invokes gcp.logging/update-metric.

Preferred:
  (gcp.logging/update-metric {:metric {:filter \"example\", :name \"example\"}})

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
                   :filter \"uri = \\\"https://docs.cloud.google.com/logging/*\\\"\"})"
  [& args]
  (core/execute! (core/->MetricUpdate (vec args))))

(defn update-sink
  "Invokes gcp.logging/update-sink.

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
                   :filter \"uri = \\\"https://docs.cloud.google.com/logging/*\\\"\"})"
  [& args]
  (core/execute! (core/->SinkUpdate (vec args))))

(defn write
  "Invokes gcp.logging/write.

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
  [& args]
  (core/execute! (core/->LogEntryWrite (vec args))))
