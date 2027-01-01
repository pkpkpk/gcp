;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.compute.v1.SchedulingOnInstanceStopAction
  {:doc
     "<pre>\nDefines the behaviour for instances with the instance_termination_actionSTOP.\n</pre>\n\nProtobuf type {@code google.cloud.compute.v1.SchedulingOnInstanceStopAction}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.compute.v1.SchedulingOnInstanceStopAction"
   :gcp.dev/certification
     {:base-seed 1798810098481
      :manifest "0d7d1630-c692-5ac3-a86c-a90a31a782c7"
      :passed-stages
        {:smoke 1798810098481 :standard 1798810098482 :stress 1798810098483}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T13:28:18.484172933Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let some? when])
  (:require [gcp.global :as global])
  (:import [com.google.cloud.compute.v1 SchedulingOnInstanceStopAction
            SchedulingOnInstanceStopAction$Builder]))

(declare from-edn to-edn)

(defn ^SchedulingOnInstanceStopAction from-edn
  [arg]
  (global/strict! :gcp.compute.v1/SchedulingOnInstanceStopAction arg :from-edn)
  (let [builder (SchedulingOnInstanceStopAction/newBuilder)]
    (when (some? (get arg :discardLocalSsd))
      (.setDiscardLocalSsd builder (get arg :discardLocalSsd)))
    (.build builder)))

(defn to-edn
  [^SchedulingOnInstanceStopAction arg]
  (when arg
    (let [res (cond-> {}
                (.hasDiscardLocalSsd arg) (assoc :discardLocalSsd
                                            (.getDiscardLocalSsd arg)))]
      (global/strict! :gcp.compute.v1/SchedulingOnInstanceStopAction
                      res
                      :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nDefines the behaviour for instances with the instance_termination_actionSTOP.\n</pre>\n\nProtobuf type {@code google.cloud.compute.v1.SchedulingOnInstanceStopAction}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.compute.v1/SchedulingOnInstanceStopAction}
   [:discardLocalSsd
    {:optional true,
     :getter-doc
       "<pre>\nIf true, the contents of any attached Local SSD disks will be discarded\nelse, the Local SSD data will be preserved when the instance is stopped\nat the end of the run duration/termination time.\n</pre>\n\n<code>optional bool discard_local_ssd = 319517903;</code>\n\n@return The discardLocalSsd.",
     :setter-doc
       "<pre>\nIf true, the contents of any attached Local SSD disks will be discarded\nelse, the Local SSD data will be preserved when the instance is stopped\nat the end of the run duration/termination time.\n</pre>\n\n<code>optional bool discard_local_ssd = 319517903;</code>\n\n@param value The discardLocalSsd to set.\n@return This builder for chaining."}
    :boolean]])

(global/include-registry! "gcp.compute.v1.SchedulingOnInstanceStopAction"
                          {:gcp.compute.v1/SchedulingOnInstanceStopAction
                             schema})