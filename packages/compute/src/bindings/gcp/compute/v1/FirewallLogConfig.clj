;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.compute.v1.FirewallLogConfig
  {:doc
     "The available logging options for a firewall rule.\n\nProtobuf type `google.cloud.compute.v1.FirewallLogConfig`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.compute.v1.FirewallLogConfig"
   :gcp.dev/certification
     {:base-seed 1798842822415
      :manifest "0d7d1630-c692-5ac3-a86c-a90a31a782c7"
      :passed-stages
        {:smoke 1798842822415 :standard 1798842822416 :stress 1798842822417}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:33:42.418124086Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let some? when])
  (:require [gcp.global :as global])
  (:import [com.google.cloud.compute.v1 FirewallLogConfig
            FirewallLogConfig$Builder FirewallLogConfig$Metadata]))

(declare from-edn to-edn Metadata-from-edn Metadata-to-edn)

(def Metadata-schema
  [:enum
   {:closed true,
    :doc
      "This field can only be specified for a particular firewall rule if\nlogging is enabled for that rule. This field denotes whether to include\nor exclude metadata for firewall logs.\n\nProtobuf enum `google.cloud.compute.v1.FirewallLogConfig.Metadata`",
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
      "The available logging options for a firewall rule.\n\nProtobuf type `google.cloud.compute.v1.FirewallLogConfig`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.compute.v1/FirewallLogConfig}
   [:enable
    {:optional true,
     :doc
       "This field denotes whether to enable logging for a particular firewall\nrule.\n\n`optional bool enable = 311764355;`"}
    :boolean]
   [:metadata
    {:optional true,
     :doc
       "This field can only be specified for a particular firewall rule if\nlogging is enabled for that rule. This field denotes whether to include\nor exclude metadata for firewall logs.\nCheck the Metadata enum for the list of possible values.\n\n`optional string metadata = 86866735;`"}
    [:string {:gen/max 1}]]])

(global/include-registry! "gcp.compute.v1.FirewallLogConfig"
                          {:gcp.compute.v1/FirewallLogConfig schema,
                           :gcp.compute.v1/FirewallLogConfig.Metadata
                             Metadata-schema})