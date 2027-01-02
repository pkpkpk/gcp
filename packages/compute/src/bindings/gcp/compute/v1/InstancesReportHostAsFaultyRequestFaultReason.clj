;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.compute.v1.InstancesReportHostAsFaultyRequestFaultReason
  {:doc
     "Protobuf type `google.cloud.compute.v1.InstancesReportHostAsFaultyRequestFaultReason`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn
     "com.google.cloud.compute.v1.InstancesReportHostAsFaultyRequestFaultReason"
   :gcp.dev/certification
     {:base-seed 1798842830385
      :manifest "0d7d1630-c692-5ac3-a86c-a90a31a782c7"
      :passed-stages
        {:smoke 1798842830385 :standard 1798842830386 :stress 1798842830387}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:33:50.388877268Z"}}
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
      "Protobuf enum `google.cloud.compute.v1.InstancesReportHostAsFaultyRequestFaultReason.Behavior`",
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
      "Protobuf type `google.cloud.compute.v1.InstancesReportHostAsFaultyRequestFaultReason`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.compute.v1/InstancesReportHostAsFaultyRequestFaultReason}
   [:behavior
    {:optional true,
     :doc
       "Check the Behavior enum for the list of possible values.\n\n`optional string behavior = 437170770;`"}
    [:string {:gen/max 1}]]
   [:description
    {:optional true, :doc "`optional string description = 422937596;`"}
    [:string {:gen/max 1}]]])

(global/include-registry!
  "gcp.compute.v1.InstancesReportHostAsFaultyRequestFaultReason"
  {:gcp.compute.v1/InstancesReportHostAsFaultyRequestFaultReason schema,
   :gcp.compute.v1/InstancesReportHostAsFaultyRequestFaultReason.Behavior
     Behavior-schema})