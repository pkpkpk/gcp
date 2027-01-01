;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.compute.v1.BulkInsertOperationStatus
  {:doc
     "<pre>\n</pre>\n\nProtobuf type {@code google.cloud.compute.v1.BulkInsertOperationStatus}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.compute.v1.BulkInsertOperationStatus"
   :gcp.dev/certification
     {:base-seed 1798810099911
      :manifest "0d7d1630-c692-5ac3-a86c-a90a31a782c7"
      :passed-stages
        {:smoke 1798810099911 :standard 1798810099912 :stress 1798810099913}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T13:28:19.915986593Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get int let some? when])
  (:require [gcp.global :as global])
  (:import [com.google.cloud.compute.v1 BulkInsertOperationStatus
            BulkInsertOperationStatus$Builder
            BulkInsertOperationStatus$Status]))

(declare from-edn to-edn Status-from-edn Status-to-edn)

(def Status-schema
  [:enum
   {:closed true,
    :doc
      "<pre>\n[Output Only] Creation status of BulkInsert operation - information\nif the flow is rolling forward or rolling back.\n</pre>\n\nProtobuf enum {@code google.cloud.compute.v1.BulkInsertOperationStatus.Status}",
    :gcp/category :nested/enum,
    :gcp/key :gcp.compute.v1/BulkInsertOperationStatus.Status}
   "UNDEFINED_STATUS" "CREATING" "DONE" "ROLLING_BACK" "STATUS_UNSPECIFIED"])

(defn ^BulkInsertOperationStatus from-edn
  [arg]
  (global/strict! :gcp.compute.v1/BulkInsertOperationStatus arg :from-edn)
  (let [builder (BulkInsertOperationStatus/newBuilder)]
    (when (some? (get arg :createdVmCount))
      (.setCreatedVmCount builder (int (get arg :createdVmCount))))
    (when (some? (get arg :deletedVmCount))
      (.setDeletedVmCount builder (int (get arg :deletedVmCount))))
    (when (some? (get arg :failedToCreateVmCount))
      (.setFailedToCreateVmCount builder
                                 (int (get arg :failedToCreateVmCount))))
    (when (some? (get arg :status)) (.setStatus builder (get arg :status)))
    (when (some? (get arg :targetVmCount))
      (.setTargetVmCount builder (int (get arg :targetVmCount))))
    (.build builder)))

(defn to-edn
  [^BulkInsertOperationStatus arg]
  (when arg
    (let [res (cond-> {}
                (.hasCreatedVmCount arg) (assoc :createdVmCount
                                           (.getCreatedVmCount arg))
                (.hasDeletedVmCount arg) (assoc :deletedVmCount
                                           (.getDeletedVmCount arg))
                (.hasFailedToCreateVmCount arg)
                  (assoc :failedToCreateVmCount (.getFailedToCreateVmCount arg))
                (.hasStatus arg) (assoc :status (.getStatus arg))
                (.hasTargetVmCount arg) (assoc :targetVmCount
                                          (.getTargetVmCount arg)))]
      (global/strict! :gcp.compute.v1/BulkInsertOperationStatus res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\n</pre>\n\nProtobuf type {@code google.cloud.compute.v1.BulkInsertOperationStatus}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.compute.v1/BulkInsertOperationStatus}
   [:createdVmCount
    {:optional true,
     :getter-doc
       "<pre>\n[Output Only] Count of VMs successfully created so far.\n</pre>\n\n<code>optional int32 created_vm_count = 396924158;</code>\n\n@return The createdVmCount.",
     :setter-doc
       "<pre>\n[Output Only] Count of VMs successfully created so far.\n</pre>\n\n<code>optional int32 created_vm_count = 396924158;</code>\n\n@param value The createdVmCount to set.\n@return This builder for chaining."}
    :i32]
   [:deletedVmCount
    {:optional true,
     :getter-doc
       "<pre>\n[Output Only] Count of VMs that got deleted during rollback.\n</pre>\n\n<code>optional int32 deleted_vm_count = 271756013;</code>\n\n@return The deletedVmCount.",
     :setter-doc
       "<pre>\n[Output Only] Count of VMs that got deleted during rollback.\n</pre>\n\n<code>optional int32 deleted_vm_count = 271756013;</code>\n\n@param value The deletedVmCount to set.\n@return This builder for chaining."}
    :i32]
   [:failedToCreateVmCount
    {:optional true,
     :getter-doc
       "<pre>\n[Output Only] Count of VMs that started creating but encountered an\nerror.\n</pre>\n\n<code>optional int32 failed_to_create_vm_count = 58384104;</code>\n\n@return The failedToCreateVmCount.",
     :setter-doc
       "<pre>\n[Output Only] Count of VMs that started creating but encountered an\nerror.\n</pre>\n\n<code>optional int32 failed_to_create_vm_count = 58384104;</code>\n\n@param value The failedToCreateVmCount to set.\n@return This builder for chaining."}
    :i32]
   [:status
    {:optional true,
     :getter-doc
       "<pre>\n[Output Only] Creation status of BulkInsert operation - information\nif the flow is rolling forward or rolling back.\nCheck the Status enum for the list of possible values.\n</pre>\n\n<code>optional string status = 181260274;</code>\n\n@return The status.",
     :setter-doc
       "<pre>\n[Output Only] Creation status of BulkInsert operation - information\nif the flow is rolling forward or rolling back.\nCheck the Status enum for the list of possible values.\n</pre>\n\n<code>optional string status = 181260274;</code>\n\n@param value The status to set.\n@return This builder for chaining."}
    [:string {:gen/max 1}]]
   [:targetVmCount
    {:optional true,
     :getter-doc
       "<pre>\n[Output Only] Count of VMs originally planned to be created.\n</pre>\n\n<code>optional int32 target_vm_count = 532975733;</code>\n\n@return The targetVmCount.",
     :setter-doc
       "<pre>\n[Output Only] Count of VMs originally planned to be created.\n</pre>\n\n<code>optional int32 target_vm_count = 532975733;</code>\n\n@param value The targetVmCount to set.\n@return This builder for chaining."}
    :i32]])

(global/include-registry! "gcp.compute.v1.BulkInsertOperationStatus"
                          {:gcp.compute.v1/BulkInsertOperationStatus schema,
                           :gcp.compute.v1/BulkInsertOperationStatus.Status
                             Status-schema})