;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.tasks.v2.StackdriverLoggingConfig
  {:doc
     "<pre>\nConfiguration options for writing logs to\n[Stackdriver Logging](https://cloud.google.com/logging/docs/).\n</pre>\n\nProtobuf type {@code google.cloud.tasks.v2.StackdriverLoggingConfig}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.tasks.v2.StackdriverLoggingConfig"
   :gcp.dev/certification
     {:base-seed 1798409820385
      :manifest "245524ab-e3d3-55c1-aafe-0b9f4447f1c9"
      :passed-stages
        {:smoke 1798409820385 :standard 1798409820386 :stress 1798409820387}
      :protocol-hash
        "d7f465afe14d283333d0b500bc76bec60270d776c51cc012968b75af9ed60136"
      :timestamp "2026-12-27T22:17:03.934766987Z"}}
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
  {:post [(global/strict! :gcp.tasks.v2/StackdriverLoggingConfig % :to-edn)]}
  (when arg
    (cond-> {}
      (.getSamplingRatio arg) (assoc :samplingRatio (.getSamplingRatio arg)))))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nConfiguration options for writing logs to\n[Stackdriver Logging](https://cloud.google.com/logging/docs/).\n</pre>\n\nProtobuf type {@code google.cloud.tasks.v2.StackdriverLoggingConfig}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.tasks.v2/StackdriverLoggingConfig}
   [:samplingRatio
    {:optional true,
     :getter-doc
       "<pre>\nSpecifies the fraction of operations to write to\n[Stackdriver Logging](https://cloud.google.com/logging/docs/).\nThis field may contain any value between 0.0 and 1.0, inclusive.\n0.0 is the default and means that no operations are logged.\n</pre>\n\n<code>double sampling_ratio = 1;</code>\n\n@return The samplingRatio.",
     :setter-doc
       "<pre>\nSpecifies the fraction of operations to write to\n[Stackdriver Logging](https://cloud.google.com/logging/docs/).\nThis field may contain any value between 0.0 and 1.0, inclusive.\n0.0 is the default and means that no operations are logged.\n</pre>\n\n<code>double sampling_ratio = 1;</code>\n\n@param value The samplingRatio to set.\n@return This builder for chaining."}
    :f64]])

(global/include-registry! "gcp.tasks.v2.StackdriverLoggingConfig"
                          {:gcp.tasks.v2/StackdriverLoggingConfig schema})