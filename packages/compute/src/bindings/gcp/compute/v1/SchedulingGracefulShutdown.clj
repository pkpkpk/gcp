;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.compute.v1.SchedulingGracefulShutdown
  {:doc
     "<pre>\nThe configuration for gracefully shutting down the instance.\n</pre>\n\nProtobuf type {@code google.cloud.compute.v1.SchedulingGracefulShutdown}"
   :file-git-sha "9337a93a7e9f73494d23fbc2fae05df2d4318f11"
   :fqcn "com.google.cloud.compute.v1.SchedulingGracefulShutdown"
   :gcp.dev/certification
     {:base-seed 1798810098455
      :manifest "0d7d1630-c692-5ac3-a86c-a90a31a782c7"
      :passed-stages
        {:smoke 1798810098455 :standard 1798810098456 :stress 1798810098457}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T13:28:18.458479032Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let some? when])
  (:require [gcp.compute.v1.Duration :as Duration]
            [gcp.global :as global])
  (:import [com.google.cloud.compute.v1 SchedulingGracefulShutdown
            SchedulingGracefulShutdown$Builder]))

(declare from-edn to-edn)

(defn ^SchedulingGracefulShutdown from-edn
  [arg]
  (global/strict! :gcp.compute.v1/SchedulingGracefulShutdown arg :from-edn)
  (let [builder (SchedulingGracefulShutdown/newBuilder)]
    (when (some? (get arg :enabled)) (.setEnabled builder (get arg :enabled)))
    (when (some? (get arg :maxDuration))
      (.setMaxDuration builder (Duration/from-edn (get arg :maxDuration))))
    (.build builder)))

(defn to-edn
  [^SchedulingGracefulShutdown arg]
  (when arg
    (let [res (cond-> {}
                (.hasEnabled arg) (assoc :enabled (.getEnabled arg))
                (.hasMaxDuration arg)
                  (assoc :maxDuration (Duration/to-edn (.getMaxDuration arg))))]
      (global/strict! :gcp.compute.v1/SchedulingGracefulShutdown res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nThe configuration for gracefully shutting down the instance.\n</pre>\n\nProtobuf type {@code google.cloud.compute.v1.SchedulingGracefulShutdown}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.compute.v1/SchedulingGracefulShutdown}
   [:enabled
    {:optional true,
     :getter-doc
       "<pre>\nOpts-in for graceful shutdown.\n</pre>\n\n<code>optional bool enabled = 1018689;</code>\n\n@return The enabled.",
     :setter-doc
       "<pre>\nOpts-in for graceful shutdown.\n</pre>\n\n<code>optional bool enabled = 1018689;</code>\n\n@param value The enabled to set.\n@return This builder for chaining."}
    :boolean]
   [:maxDuration
    {:optional true,
     :getter-doc
       "<pre>\nThe time allotted for the instance to gracefully shut down. If the\ngraceful shutdown isn't complete after this time, then the instance\ntransitions to the STOPPING state.\n</pre>\n\n<code>optional .google.cloud.compute.v1.Duration max_duration = 39954959;</code>\n\n@return The maxDuration.",
     :setter-doc
       "<pre>\nThe time allotted for the instance to gracefully shut down. If the\ngraceful shutdown isn't complete after this time, then the instance\ntransitions to the STOPPING state.\n</pre>\n\n<code>optional .google.cloud.compute.v1.Duration max_duration = 39954959;</code>"}
    :gcp.compute.v1/Duration]])

(global/include-registry! "gcp.compute.v1.SchedulingGracefulShutdown"
                          {:gcp.compute.v1/SchedulingGracefulShutdown schema})