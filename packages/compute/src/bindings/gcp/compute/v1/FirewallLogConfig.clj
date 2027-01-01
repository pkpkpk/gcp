;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.compute.v1.FirewallLogConfig
  {:doc
     "<pre>\nThe available logging options for a firewall rule.\n</pre>\n\nProtobuf type {@code google.cloud.compute.v1.FirewallLogConfig}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.compute.v1.FirewallLogConfig"
   :gcp.dev/certification
     {:base-seed 1798810096252
      :manifest "0d7d1630-c692-5ac3-a86c-a90a31a782c7"
      :passed-stages
        {:smoke 1798810096252 :standard 1798810096253 :stress 1798810096254}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T13:28:16.255770697Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let some? when])
  (:require [gcp.global :as global])
  (:import [com.google.cloud.compute.v1 FirewallLogConfig
            FirewallLogConfig$Builder FirewallLogConfig$Metadata]))

(declare from-edn to-edn Metadata-from-edn Metadata-to-edn)

(def Metadata-schema
  [:enum
   {:closed true,
    :doc
      "<pre>\nThis field can only be specified for a particular firewall rule if\nlogging is enabled for that rule. This field denotes whether to include\nor exclude metadata for firewall logs.\n</pre>\n\nProtobuf enum {@code google.cloud.compute.v1.FirewallLogConfig.Metadata}",
    :gcp/category :nested/enum,
    :gcp/key :gcp.compute.v1/FirewallLogConfig.Metadata} "UNDEFINED_METADATA"
   "EXCLUDE_ALL_METADATA" "INCLUDE_ALL_METADATA"])

(defn ^FirewallLogConfig from-edn
  [arg]
  (global/strict! :gcp.compute.v1/FirewallLogConfig arg :from-edn)
  (let [builder (FirewallLogConfig/newBuilder)]
    (when (some? (get arg :enable)) (.setEnable builder (get arg :enable)))
    (when (some? (get arg :metadata))
      (.setMetadata builder (get arg :metadata)))
    (.build builder)))

(defn to-edn
  [^FirewallLogConfig arg]
  (when arg
    (let [res (cond-> {}
                (.hasEnable arg) (assoc :enable (.getEnable arg))
                (.hasMetadata arg) (assoc :metadata (.getMetadata arg)))]
      (global/strict! :gcp.compute.v1/FirewallLogConfig res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nThe available logging options for a firewall rule.\n</pre>\n\nProtobuf type {@code google.cloud.compute.v1.FirewallLogConfig}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.compute.v1/FirewallLogConfig}
   [:enable
    {:optional true,
     :getter-doc
       "<pre>\nThis field denotes whether to enable logging for a particular firewall\nrule.\n</pre>\n\n<code>optional bool enable = 311764355;</code>\n\n@return The enable.",
     :setter-doc
       "<pre>\nThis field denotes whether to enable logging for a particular firewall\nrule.\n</pre>\n\n<code>optional bool enable = 311764355;</code>\n\n@param value The enable to set.\n@return This builder for chaining."}
    :boolean]
   [:metadata
    {:optional true,
     :getter-doc
       "<pre>\nThis field can only be specified for a particular firewall rule if\nlogging is enabled for that rule. This field denotes whether to include\nor exclude metadata for firewall logs.\nCheck the Metadata enum for the list of possible values.\n</pre>\n\n<code>optional string metadata = 86866735;</code>\n\n@return The metadata.",
     :setter-doc
       "<pre>\nThis field can only be specified for a particular firewall rule if\nlogging is enabled for that rule. This field denotes whether to include\nor exclude metadata for firewall logs.\nCheck the Metadata enum for the list of possible values.\n</pre>\n\n<code>optional string metadata = 86866735;</code>\n\n@param value The metadata to set.\n@return This builder for chaining."}
    [:string {:gen/max 1}]]])

(global/include-registry! "gcp.compute.v1.FirewallLogConfig"
                          {:gcp.compute.v1/FirewallLogConfig schema,
                           :gcp.compute.v1/FirewallLogConfig.Metadata
                             Metadata-schema})