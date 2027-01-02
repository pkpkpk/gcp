;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.tasks.v2.StackdriverLoggingConfig
  {:doc
     "Configuration options for writing logs to\n[Stackdriver Logging](https://cloud.google.com/logging/docs/).\n\nProtobuf type `google.cloud.tasks.v2.StackdriverLoggingConfig`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.tasks.v2.StackdriverLoggingConfig"
   :gcp.dev/certification
     {:base-seed 1798842904675
      :manifest "245524ab-e3d3-55c1-aafe-0b9f4447f1c9"
      :passed-stages
        {:smoke 1798842904675 :standard 1798842904676 :stress 1798842904677}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:35:04.678088272Z"}}
  (:refer-clojure :only [assoc cond-> declare defn double get let some? when])
  (:require [gcp.global :as global])
  (:import [com.google.cloud.tasks.v2 StackdriverLoggingConfig
            StackdriverLoggingConfig$Builder]))

(declare from-edn to-edn)

(defn ^StackdriverLoggingConfig from-edn
  [arg]
  (global/strict! :gcp.tasks.v2/StackdriverLoggingConfig arg :from-edn)
  (let [builder (StackdriverLoggingConfig/newBuilder)]
    (when (some? (get arg :samplingRatio))
      (.setSamplingRatio builder (double (get arg :samplingRatio))))
    (.build builder)))

(defn to-edn
  [^StackdriverLoggingConfig arg]
  (when arg
    (let [res (cond-> {}
                (.getSamplingRatio arg) (assoc :samplingRatio
                                          (.getSamplingRatio arg)))]
      (global/strict! :gcp.tasks.v2/StackdriverLoggingConfig res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Configuration options for writing logs to\n[Stackdriver Logging](https://cloud.google.com/logging/docs/).\n\nProtobuf type `google.cloud.tasks.v2.StackdriverLoggingConfig`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.tasks.v2/StackdriverLoggingConfig}
   [:samplingRatio
    {:optional true,
     :doc
       "Specifies the fraction of operations to write to\n[Stackdriver Logging](https://cloud.google.com/logging/docs/).\nThis field may contain any value between 0.0 and 1.0, inclusive.\n0.0 is the default and means that no operations are logged.\n\n`double sampling_ratio = 1;`"}
    :f64]])

(global/include-registry! "gcp.tasks.v2.StackdriverLoggingConfig"
                          {:gcp.tasks.v2/StackdriverLoggingConfig schema})