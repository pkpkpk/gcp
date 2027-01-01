;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.compute.v1.ShieldedInstanceConfig
  {:doc
     "<pre>\nA set of Shielded Instance options.\n</pre>\n\nProtobuf type {@code google.cloud.compute.v1.ShieldedInstanceConfig}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.compute.v1.ShieldedInstanceConfig"
   :gcp.dev/certification
     {:base-seed 1798810098618
      :manifest "0d7d1630-c692-5ac3-a86c-a90a31a782c7"
      :passed-stages
        {:smoke 1798810098618 :standard 1798810098619 :stress 1798810098620}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T13:28:18.622052372Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let some? when])
  (:require [gcp.global :as global])
  (:import [com.google.cloud.compute.v1 ShieldedInstanceConfig
            ShieldedInstanceConfig$Builder]))

(declare from-edn to-edn)

(defn ^ShieldedInstanceConfig from-edn
  [arg]
  (global/strict! :gcp.compute.v1/ShieldedInstanceConfig arg :from-edn)
  (let [builder (ShieldedInstanceConfig/newBuilder)]
    (when (some? (get arg :enableIntegrityMonitoring))
      (.setEnableIntegrityMonitoring builder
                                     (get arg :enableIntegrityMonitoring)))
    (when (some? (get arg :enableSecureBoot))
      (.setEnableSecureBoot builder (get arg :enableSecureBoot)))
    (when (some? (get arg :enableVtpm))
      (.setEnableVtpm builder (get arg :enableVtpm)))
    (.build builder)))

(defn to-edn
  [^ShieldedInstanceConfig arg]
  (when arg
    (let [res (cond-> {}
                (.hasEnableIntegrityMonitoring arg)
                  (assoc :enableIntegrityMonitoring
                    (.getEnableIntegrityMonitoring arg))
                (.hasEnableSecureBoot arg) (assoc :enableSecureBoot
                                             (.getEnableSecureBoot arg))
                (.hasEnableVtpm arg) (assoc :enableVtpm (.getEnableVtpm arg)))]
      (global/strict! :gcp.compute.v1/ShieldedInstanceConfig res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nA set of Shielded Instance options.\n</pre>\n\nProtobuf type {@code google.cloud.compute.v1.ShieldedInstanceConfig}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.compute.v1/ShieldedInstanceConfig}
   [:enableIntegrityMonitoring
    {:optional true,
     :getter-doc
       "<pre>\nDefines whether the instance has integrity monitoring enabled.Enabled by\ndefault.\n</pre>\n\n<code>optional bool enable_integrity_monitoring = 409071030;</code>\n\n@return The enableIntegrityMonitoring.",
     :setter-doc
       "<pre>\nDefines whether the instance has integrity monitoring enabled.Enabled by\ndefault.\n</pre>\n\n<code>optional bool enable_integrity_monitoring = 409071030;</code>\n\n@param value The enableIntegrityMonitoring to set.\n@return This builder for chaining."}
    :boolean]
   [:enableSecureBoot
    {:optional true,
     :getter-doc
       "<pre>\nDefines whether the instance has Secure Boot enabled.Disabled by\ndefault.\n</pre>\n\n<code>optional bool enable_secure_boot = 123568638;</code>\n\n@return The enableSecureBoot.",
     :setter-doc
       "<pre>\nDefines whether the instance has Secure Boot enabled.Disabled by\ndefault.\n</pre>\n\n<code>optional bool enable_secure_boot = 123568638;</code>\n\n@param value The enableSecureBoot to set.\n@return This builder for chaining."}
    :boolean]
   [:enableVtpm
    {:optional true,
     :getter-doc
       "<pre>\nDefines whether the instance has the vTPM enabled.Enabled by\ndefault.\n</pre>\n\n<code>optional bool enable_vtpm = 181858935;</code>\n\n@return The enableVtpm.",
     :setter-doc
       "<pre>\nDefines whether the instance has the vTPM enabled.Enabled by\ndefault.\n</pre>\n\n<code>optional bool enable_vtpm = 181858935;</code>\n\n@param value The enableVtpm to set.\n@return This builder for chaining."}
    :boolean]])

(global/include-registry! "gcp.compute.v1.ShieldedInstanceConfig"
                          {:gcp.compute.v1/ShieldedInstanceConfig schema})