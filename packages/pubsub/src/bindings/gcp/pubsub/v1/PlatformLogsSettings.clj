;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.pubsub.v1.PlatformLogsSettings
  {:doc
     "<pre>\nSettings for Platform Logs produced by Pub/Sub.\n</pre>\n\nProtobuf type {@code google.pubsub.v1.PlatformLogsSettings}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.pubsub.v1.PlatformLogsSettings"
   :gcp.dev/certification
     {:base-seed 1798637201570
      :manifest "335c97eb-c593-5906-b928-c6d4add7b16d"
      :passed-stages
        {:smoke 1798637201570 :standard 1798637201571 :stress 1798637201572}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:26:41.574163737Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let some? when])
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
  (when arg
    (let [res (cond-> {}
                (.getSeverity arg) (assoc :severity
                                     (.name (.getSeverity arg))))]
      (global/strict! :gcp.pubsub.v1/PlatformLogsSettings res :to-edn)
      res)))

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