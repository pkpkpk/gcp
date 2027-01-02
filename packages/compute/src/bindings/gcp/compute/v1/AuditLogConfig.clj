;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.compute.v1.AuditLogConfig
  {:doc
     "Provides the configuration for logging a type of permissions.\nExample:\n\n{\n\"audit_log_configs\": [\n{\n\"log_type\": \"DATA_READ\",\n\"exempted_members\": [\n\"user:jose&#64;example.com\"\n]\n},\n{\n\"log_type\": \"DATA_WRITE\"\n}\n]\n}\n\nThis enables 'DATA_READ' and 'DATA_WRITE' logging, while exempting\njose&#64;example.com from DATA_READ logging.\n\nProtobuf type `google.cloud.compute.v1.AuditLogConfig`"
   :file-git-sha "e250d1a16e480b91630553dcc8bf9ac823db5b6a"
   :fqcn "com.google.cloud.compute.v1.AuditLogConfig"
   :gcp.dev/certification
     {:base-seed 1798842823510
      :manifest "0d7d1630-c692-5ac3-a86c-a90a31a782c7"
      :passed-stages
        {:smoke 1798842823510 :standard 1798842823511 :stress 1798842823512}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:33:43.518955068Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let seq some? when])
  (:require [gcp.foreign.com.google.protobuf :as protobuf]
            [gcp.global :as global])
  (:import [com.google.cloud.compute.v1 AuditLogConfig AuditLogConfig$Builder
            AuditLogConfig$LogType]
           [com.google.protobuf ProtocolStringList]))

(declare from-edn to-edn LogType-from-edn LogType-to-edn)

(def LogType-schema
  [:enum
   {:closed true,
    :doc
      "The log type that this config enables.\n\nProtobuf enum `google.cloud.compute.v1.AuditLogConfig.LogType`",
    :gcp/category :nested/enum,
    :gcp/key :gcp.compute.v1/AuditLogConfig.LogType} "UNDEFINED_LOG_TYPE"
   "ADMIN_READ" "DATA_READ" "DATA_WRITE" "LOG_TYPE_UNSPECIFIED"])

(defn ^AuditLogConfig from-edn
  [arg]
  (global/strict! :gcp.compute.v1/AuditLogConfig arg :from-edn)
  (let [builder (AuditLogConfig/newBuilder)]
    (when (seq (get arg :exemptedMembers))
      (.addAllExemptedMembers builder (seq (get arg :exemptedMembers))))
    (when (some? (get arg :logType)) (.setLogType builder (get arg :logType)))
    (.build builder)))

(defn to-edn
  [^AuditLogConfig arg]
  (when arg
    (let [res (cond-> {}
                (seq (.getExemptedMembersList arg))
                  (assoc :exemptedMembers
                    (protobuf/ProtocolStringList-to-edn (.getExemptedMembersList
                                                          arg)))
                (.hasLogType arg) (assoc :logType (.getLogType arg)))]
      (global/strict! :gcp.compute.v1/AuditLogConfig res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Provides the configuration for logging a type of permissions.\nExample:\n\n{\n\"audit_log_configs\": [\n{\n\"log_type\": \"DATA_READ\",\n\"exempted_members\": [\n\"user:jose&#64;example.com\"\n]\n},\n{\n\"log_type\": \"DATA_WRITE\"\n}\n]\n}\n\nThis enables 'DATA_READ' and 'DATA_WRITE' logging, while exempting\njose&#64;example.com from DATA_READ logging.\n\nProtobuf type `google.cloud.compute.v1.AuditLogConfig`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.compute.v1/AuditLogConfig}
   [:exemptedMembers
    {:optional true,
     :doc
       "Specifies the identities that do not cause logging for this type of\npermission.\nFollows the same format of Binding.members.\n\n`repeated string exempted_members = 232615576;`"}
    :gcp.foreign.com.google.protobuf/ProtocolStringList]
   [:logType
    {:optional true,
     :doc
       "The log type that this config enables.\nCheck the LogType enum for the list of possible values.\n\n`optional string log_type = 403115861;`"}
    [:string {:gen/max 1}]]])

(global/include-registry! "gcp.compute.v1.AuditLogConfig"
                          {:gcp.compute.v1/AuditLogConfig schema,
                           :gcp.compute.v1/AuditLogConfig.LogType
                             LogType-schema})