;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.compute.v1.AuditConfig
  {:doc
     "<pre>\nSpecifies the audit configuration for a service.\nThe configuration determines which permission types are logged, and what\nidentities, if any, are exempted from logging.\nAn AuditConfig must have one or more AuditLogConfigs.\n\nIf there are AuditConfigs for both `allServices` and a specific service,\nthe union of the two AuditConfigs is used for that service: the log_types\nspecified in each AuditConfig are enabled, and the exempted_members in each\nAuditLogConfig are exempted.\n\nExample Policy with multiple AuditConfigs:\n\n{\n\"audit_configs\": [\n{\n\"service\": \"allServices\",\n\"audit_log_configs\": [\n{\n\"log_type\": \"DATA_READ\",\n\"exempted_members\": [\n\"user:jose&#64;example.com\"\n]\n},\n{\n\"log_type\": \"DATA_WRITE\"\n},\n{\n\"log_type\": \"ADMIN_READ\"\n}\n]\n},\n{\n\"service\": \"sampleservice.googleapis.com\",\n\"audit_log_configs\": [\n{\n\"log_type\": \"DATA_READ\"\n},\n{\n\"log_type\": \"DATA_WRITE\",\n\"exempted_members\": [\n\"user:aliya&#64;example.com\"\n]\n}\n]\n}\n]\n}\n\nFor sampleservice, this policy enables DATA_READ, DATA_WRITE and ADMIN_READ\nlogging. It also exempts `jose&#64;example.com` from DATA_READ logging, and\n`aliya&#64;example.com` from DATA_WRITE logging.\n</pre>\n\nProtobuf type {@code google.cloud.compute.v1.AuditConfig}"
   :file-git-sha "e250d1a16e480b91630553dcc8bf9ac823db5b6a"
   :fqcn "com.google.cloud.compute.v1.AuditConfig"
   :gcp.dev/certification
     {:base-seed 1798810097346
      :manifest "0d7d1630-c692-5ac3-a86c-a90a31a782c7"
      :passed-stages
        {:smoke 1798810097346 :standard 1798810097347 :stress 1798810097348}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T13:28:17.355099751Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let mapv seq some? when])
  (:require [gcp.compute.v1.AuditLogConfig :as AuditLogConfig]
            [gcp.global :as global])
  (:import [com.google.cloud.compute.v1 AuditConfig AuditConfig$Builder]))

(declare from-edn to-edn)

(defn ^AuditConfig from-edn
  [arg]
  (global/strict! :gcp.compute.v1/AuditConfig arg :from-edn)
  (let [builder (AuditConfig/newBuilder)]
    (when (seq (get arg :auditLogConfigs))
      (.addAllAuditLogConfigs builder
                              (mapv AuditLogConfig/from-edn
                                (get arg :auditLogConfigs))))
    (when (some? (get arg :service)) (.setService builder (get arg :service)))
    (.build builder)))

(defn to-edn
  [^AuditConfig arg]
  (when arg
    (let [res (cond-> {}
                (seq (.getAuditLogConfigsList arg))
                  (assoc :auditLogConfigs
                    (mapv AuditLogConfig/to-edn (.getAuditLogConfigsList arg)))
                (.hasService arg) (assoc :service (.getService arg)))]
      (global/strict! :gcp.compute.v1/AuditConfig res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nSpecifies the audit configuration for a service.\nThe configuration determines which permission types are logged, and what\nidentities, if any, are exempted from logging.\nAn AuditConfig must have one or more AuditLogConfigs.\n\nIf there are AuditConfigs for both `allServices` and a specific service,\nthe union of the two AuditConfigs is used for that service: the log_types\nspecified in each AuditConfig are enabled, and the exempted_members in each\nAuditLogConfig are exempted.\n\nExample Policy with multiple AuditConfigs:\n\n{\n\"audit_configs\": [\n{\n\"service\": \"allServices\",\n\"audit_log_configs\": [\n{\n\"log_type\": \"DATA_READ\",\n\"exempted_members\": [\n\"user:jose&#64;example.com\"\n]\n},\n{\n\"log_type\": \"DATA_WRITE\"\n},\n{\n\"log_type\": \"ADMIN_READ\"\n}\n]\n},\n{\n\"service\": \"sampleservice.googleapis.com\",\n\"audit_log_configs\": [\n{\n\"log_type\": \"DATA_READ\"\n},\n{\n\"log_type\": \"DATA_WRITE\",\n\"exempted_members\": [\n\"user:aliya&#64;example.com\"\n]\n}\n]\n}\n]\n}\n\nFor sampleservice, this policy enables DATA_READ, DATA_WRITE and ADMIN_READ\nlogging. It also exempts `jose&#64;example.com` from DATA_READ logging, and\n`aliya&#64;example.com` from DATA_WRITE logging.\n</pre>\n\nProtobuf type {@code google.cloud.compute.v1.AuditConfig}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.compute.v1/AuditConfig}
   [:auditLogConfigs
    {:optional true,
     :getter-doc
       "<pre>\nThe configuration for logging of each type of permission.\n</pre>\n\n<code>repeated .google.cloud.compute.v1.AuditLogConfig audit_log_configs = 488420626;</code>",
     :setter-doc
       "<pre>\nThe configuration for logging of each type of permission.\n</pre>\n\n<code>repeated .google.cloud.compute.v1.AuditLogConfig audit_log_configs = 488420626;</code>"}
    [:sequential {:min 1, :gen/max 2} :gcp.compute.v1/AuditLogConfig]]
   [:service
    {:optional true,
     :getter-doc
       "<pre>\nSpecifies a service that will be enabled for audit logging.\nFor example, `storage.googleapis.com`, `cloudsql.googleapis.com`.\n`allServices` is a special value that covers all services.\n</pre>\n\n<code>optional string service = 373540533;</code>\n\n@return The service.",
     :setter-doc
       "<pre>\nSpecifies a service that will be enabled for audit logging.\nFor example, `storage.googleapis.com`, `cloudsql.googleapis.com`.\n`allServices` is a special value that covers all services.\n</pre>\n\n<code>optional string service = 373540533;</code>\n\n@param value The service to set.\n@return This builder for chaining."}
    [:string {:gen/max 1}]]])

(global/include-registry! "gcp.compute.v1.AuditConfig"
                          {:gcp.compute.v1/AuditConfig schema})