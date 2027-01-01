;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.compute.v1.InstancesReportHostAsFaultyRequestFaultReason
  {:doc
     "<pre>\n</pre>\n\nProtobuf type {@code google.cloud.compute.v1.InstancesReportHostAsFaultyRequestFaultReason}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn
     "com.google.cloud.compute.v1.InstancesReportHostAsFaultyRequestFaultReason"
   :gcp.dev/certification
     {:base-seed 1798810103724
      :manifest "0d7d1630-c692-5ac3-a86c-a90a31a782c7"
      :passed-stages
        {:smoke 1798810103724 :standard 1798810103725 :stress 1798810103726}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T13:28:23.727937385Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let some? when])
  (:require [gcp.global :as global])
  (:import [com.google.cloud.compute.v1
            InstancesReportHostAsFaultyRequestFaultReason
            InstancesReportHostAsFaultyRequestFaultReason$Behavior
            InstancesReportHostAsFaultyRequestFaultReason$Builder]))

(declare from-edn to-edn Behavior-from-edn Behavior-to-edn)

(def Behavior-schema
  [:enum
   {:closed true,
    :doc
      "<pre>\n</pre>\n\nProtobuf enum {@code\ngoogle.cloud.compute.v1.InstancesReportHostAsFaultyRequestFaultReason.Behavior}",
    :gcp/category :nested/enum,
    :gcp/key
      :gcp.compute.v1/InstancesReportHostAsFaultyRequestFaultReason.Behavior}
   "UNDEFINED_BEHAVIOR" "BEHAVIOR_UNSPECIFIED" "CHIP_ERROR" "PERFORMANCE"
   "SILENT_DATA_CORRUPTION" "UNRECOVERABLE_GPU_ERROR"])

(defn ^InstancesReportHostAsFaultyRequestFaultReason from-edn
  [arg]
  (global/strict! :gcp.compute.v1/InstancesReportHostAsFaultyRequestFaultReason
                  arg
                  :from-edn)
  (let [builder (InstancesReportHostAsFaultyRequestFaultReason/newBuilder)]
    (when (some? (get arg :behavior))
      (.setBehavior builder (get arg :behavior)))
    (when (some? (get arg :description))
      (.setDescription builder (get arg :description)))
    (.build builder)))

(defn to-edn
  [^InstancesReportHostAsFaultyRequestFaultReason arg]
  (when arg
    (let [res (cond-> {}
                (.hasBehavior arg) (assoc :behavior (.getBehavior arg))
                (.hasDescription arg) (assoc :description
                                        (.getDescription arg)))]
      (global/strict!
        :gcp.compute.v1/InstancesReportHostAsFaultyRequestFaultReason
        res
        :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\n</pre>\n\nProtobuf type {@code google.cloud.compute.v1.InstancesReportHostAsFaultyRequestFaultReason}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.compute.v1/InstancesReportHostAsFaultyRequestFaultReason}
   [:behavior
    {:optional true,
     :getter-doc
       "<pre>\n\nCheck the Behavior enum for the list of possible values.\n</pre>\n\n<code>optional string behavior = 437170770;</code>\n\n@return The behavior.",
     :setter-doc
       "<pre>\n\nCheck the Behavior enum for the list of possible values.\n</pre>\n\n<code>optional string behavior = 437170770;</code>\n\n@param value The behavior to set.\n@return This builder for chaining."}
    [:string {:gen/max 1}]]
   [:description
    {:optional true,
     :getter-doc
       "<code>optional string description = 422937596;</code>\n\n@return The description.",
     :setter-doc
       "<code>optional string description = 422937596;</code>\n\n@param value The description to set.\n@return This builder for chaining."}
    [:string {:gen/max 1}]]])

(global/include-registry!
  "gcp.compute.v1.InstancesReportHostAsFaultyRequestFaultReason"
  {:gcp.compute.v1/InstancesReportHostAsFaultyRequestFaultReason schema,
   :gcp.compute.v1/InstancesReportHostAsFaultyRequestFaultReason.Behavior
     Behavior-schema})