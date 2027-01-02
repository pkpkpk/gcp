;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.compute.v1.ShieldedInstanceConfig
  {:doc
     "A set of Shielded Instance options.\n\nProtobuf type `google.cloud.compute.v1.ShieldedInstanceConfig`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.compute.v1.ShieldedInstanceConfig"
   :gcp.dev/certification
     {:base-seed 1798842824958
      :manifest "0d7d1630-c692-5ac3-a86c-a90a31a782c7"
      :passed-stages
        {:smoke 1798842824958 :standard 1798842824959 :stress 1798842824960}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:33:44.962583603Z"}}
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
      "A set of Shielded Instance options.\n\nProtobuf type `google.cloud.compute.v1.ShieldedInstanceConfig`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.compute.v1/ShieldedInstanceConfig}
   [:enableIntegrityMonitoring
    {:optional true,
     :doc
       "Defines whether the instance has integrity monitoring enabled.Enabled by\ndefault.\n\n`optional bool enable_integrity_monitoring = 409071030;`"}
    :boolean]
   [:enableSecureBoot
    {:optional true,
     :doc
       "Defines whether the instance has Secure Boot enabled.Disabled by\ndefault.\n\n`optional bool enable_secure_boot = 123568638;`"}
    :boolean]
   [:enableVtpm
    {:optional true,
     :doc
       "Defines whether the instance has the vTPM enabled.Enabled by\ndefault.\n\n`optional bool enable_vtpm = 181858935;`"}
    :boolean]])

(global/include-registry! "gcp.compute.v1.ShieldedInstanceConfig"
                          {:gcp.compute.v1/ShieldedInstanceConfig schema})