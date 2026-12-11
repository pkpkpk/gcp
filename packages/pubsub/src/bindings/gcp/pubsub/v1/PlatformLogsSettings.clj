;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.pubsub.v1.PlatformLogsSettings
  {:doc
     "<pre>\nSettings for Platform Logs produced by Pub/Sub.\n</pre>\n\nProtobuf type {@code google.pubsub.v1.PlatformLogsSettings}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.pubsub.v1.PlatformLogsSettings"
   :gcp.dev/certification
     {:base-seed 1797003900611
      :manifest "086e6190-7195-5c7c-9be9-edb37e240f17"
      :passed-stages
        {:smoke 1797003900611 :standard 1797003900612 :stress 1797003900613}
      :protocol-hash
        "c34adfccf0ff859bfde15de5a914b89adc9f93c0b0f9c8c6cd3b8022fa8810b4"
      :timestamp "2026-12-11T15:45:01.563783749Z"}}
  (:require [gcp.global :as global])
  (:import [com.google.pubsub.v1 PlatformLogsSettings
            PlatformLogsSettings$Builder PlatformLogsSettings$Severity]))

(declare from-edn to-edn Severity-from-edn Severity-to-edn)

(def Severity-schema
  [:enum
   {:closed true,
    :doc
      "<pre>\nSeverity levels of Platform Logs.\n</pre>\n\nProtobuf enum {@code google.pubsub.v1.PlatformLogsSettings.Severity}",
    :gcp/category :nested/enum,
    :gcp/key :gcp.pubsub.v1/PlatformLogsSettings.Severity}
   "SEVERITY_UNSPECIFIED" "DISABLED" "DEBUG" "INFO" "WARNING" "ERROR"])

(defn ^PlatformLogsSettings from-edn
  [arg]
  (global/strict! :gcp.pubsub.v1/PlatformLogsSettings arg :from-edn)
  (let [builder (PlatformLogsSettings/newBuilder)]
    (when (some? (get arg :severity))
      (.setSeverity builder
                    (PlatformLogsSettings$Severity/valueOf (get arg
                                                                :severity))))
    (.build builder)))

(defn to-edn
  [^PlatformLogsSettings arg]
  {:post [(global/strict! :gcp.pubsub.v1/PlatformLogsSettings % :to-edn)]}
  (when arg
    (cond-> {}
      (.getSeverity arg) (assoc :severity (.name (.getSeverity arg))))))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nSettings for Platform Logs produced by Pub/Sub.\n</pre>\n\nProtobuf type {@code google.pubsub.v1.PlatformLogsSettings}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.pubsub.v1/PlatformLogsSettings}
   [:severity
    {:optional true,
     :getter-doc
       "<pre>\nOptional. The minimum severity level of Platform Logs that will be written.\n</pre>\n\n<code>\n.google.pubsub.v1.PlatformLogsSettings.Severity severity = 1 [(.google.api.field_behavior) = OPTIONAL];\n</code>\n\n@return The severity.",
     :setter-doc
       "<pre>\nOptional. The minimum severity level of Platform Logs that will be written.\n</pre>\n\n<code>\n.google.pubsub.v1.PlatformLogsSettings.Severity severity = 1 [(.google.api.field_behavior) = OPTIONAL];\n</code>\n\n@param value The severity to set.\n@return This builder for chaining."}
    [:enum {:closed true} "SEVERITY_UNSPECIFIED" "DISABLED" "DEBUG" "INFO"
     "WARNING" "ERROR"]]])

(global/include-registry! "gcp.pubsub.v1.PlatformLogsSettings"
                          {:gcp.pubsub.v1/PlatformLogsSettings schema,
                           :gcp.pubsub.v1/PlatformLogsSettings.Severity
                             Severity-schema})