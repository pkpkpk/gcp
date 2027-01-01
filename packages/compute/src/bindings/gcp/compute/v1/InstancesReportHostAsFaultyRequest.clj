;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.compute.v1.InstancesReportHostAsFaultyRequest
  {:doc
     "<pre>\n</pre>\n\nProtobuf type {@code google.cloud.compute.v1.InstancesReportHostAsFaultyRequest}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.compute.v1.InstancesReportHostAsFaultyRequest"
   :gcp.dev/certification
     {:base-seed 1798810104919
      :manifest "0d7d1630-c692-5ac3-a86c-a90a31a782c7"
      :passed-stages
        {:smoke 1798810104919 :standard 1798810104920 :stress 1798810104921}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T13:28:24.924921672Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let mapv seq some? when])
  (:require [gcp.compute.v1.InstancesReportHostAsFaultyRequestFaultReason :as
             InstancesReportHostAsFaultyRequestFaultReason]
            [gcp.global :as global])
  (:import [com.google.cloud.compute.v1 InstancesReportHostAsFaultyRequest
            InstancesReportHostAsFaultyRequest$Builder
            InstancesReportHostAsFaultyRequest$DisruptionSchedule]))

(declare from-edn to-edn DisruptionSchedule-from-edn DisruptionSchedule-to-edn)

(def DisruptionSchedule-schema
  [:enum
   {:closed true,
    :doc
      "<pre>\nThe disruption schedule for the VM. Required field, only allows IMMEDIATE.\n</pre>\n\nProtobuf enum {@code\ngoogle.cloud.compute.v1.InstancesReportHostAsFaultyRequest.DisruptionSchedule}",
    :gcp/category :nested/enum,
    :gcp/key
      :gcp.compute.v1/InstancesReportHostAsFaultyRequest.DisruptionSchedule}
   "UNDEFINED_DISRUPTION_SCHEDULE" "DISRUPTION_SCHEDULE_UNSPECIFIED" "FUTURE"
   "IMMEDIATE"])

(defn ^InstancesReportHostAsFaultyRequest from-edn
  [arg]
  (global/strict! :gcp.compute.v1/InstancesReportHostAsFaultyRequest
                  arg
                  :from-edn)
  (let [builder (InstancesReportHostAsFaultyRequest/newBuilder)]
    (when (some? (get arg :disruptionSchedule))
      (.setDisruptionSchedule builder (get arg :disruptionSchedule)))
    (when (seq (get arg :faultReasons))
      (.addAllFaultReasons
        builder
        (mapv InstancesReportHostAsFaultyRequestFaultReason/from-edn
          (get arg :faultReasons))))
    (.build builder)))

(defn to-edn
  [^InstancesReportHostAsFaultyRequest arg]
  (when arg
    (let [res (cond-> {}
                (.hasDisruptionSchedule arg) (assoc :disruptionSchedule
                                               (.getDisruptionSchedule arg))
                (seq (.getFaultReasonsList arg))
                  (assoc :faultReasons
                    (mapv InstancesReportHostAsFaultyRequestFaultReason/to-edn
                      (.getFaultReasonsList arg))))]
      (global/strict! :gcp.compute.v1/InstancesReportHostAsFaultyRequest
                      res
                      :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\n</pre>\n\nProtobuf type {@code google.cloud.compute.v1.InstancesReportHostAsFaultyRequest}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.compute.v1/InstancesReportHostAsFaultyRequest}
   [:disruptionSchedule
    {:optional true,
     :getter-doc
       "<pre>\nThe disruption schedule for the VM. Required field, only allows IMMEDIATE.\nCheck the DisruptionSchedule enum for the list of possible values.\n</pre>\n\n<code>optional string disruption_schedule = 95871619;</code>\n\n@return The disruptionSchedule.",
     :setter-doc
       "<pre>\nThe disruption schedule for the VM. Required field, only allows IMMEDIATE.\nCheck the DisruptionSchedule enum for the list of possible values.\n</pre>\n\n<code>optional string disruption_schedule = 95871619;</code>\n\n@param value The disruptionSchedule to set.\n@return This builder for chaining."}
    [:string {:gen/max 1}]]
   [:faultReasons
    {:optional true,
     :getter-doc
       "<code>\nrepeated .google.cloud.compute.v1.InstancesReportHostAsFaultyRequestFaultReason fault_reasons = 168056210;\n</code>",
     :setter-doc
       "<code>\nrepeated .google.cloud.compute.v1.InstancesReportHostAsFaultyRequestFaultReason fault_reasons = 168056210;\n</code>"}
    [:sequential {:min 1, :gen/max 2}
     :gcp.compute.v1/InstancesReportHostAsFaultyRequestFaultReason]]])

(global/include-registry!
  "gcp.compute.v1.InstancesReportHostAsFaultyRequest"
  {:gcp.compute.v1/InstancesReportHostAsFaultyRequest schema,
   :gcp.compute.v1/InstancesReportHostAsFaultyRequest.DisruptionSchedule
     DisruptionSchedule-schema})