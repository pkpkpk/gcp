;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.run.v2.ExecutionReference
  {:doc
     "<pre>\nReference to an Execution. Use /Executions.GetExecution with the given name\nto get full execution including the latest status.\n</pre>\n\nProtobuf type {@code google.cloud.run.v2.ExecutionReference}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.run.v2.ExecutionReference"
   :gcp.dev/certification
     {:base-seed 1798637214982
      :manifest "2ad371e3-8fca-5274-85f8-56b6923093d1"
      :passed-stages
        {:smoke 1798637214982 :standard 1798637214983 :stress 1798637214984}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:26:54.988258960Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let not= some->> some? when])
  (:require [gcp.foreign.com.google.protobuf :as protobuf]
            [gcp.global :as global])
  (:import [com.google.cloud.run.v2 ExecutionReference
            ExecutionReference$Builder ExecutionReference$CompletionStatus]
           [com.google.protobuf Timestamp]))

(declare from-edn to-edn CompletionStatus-from-edn CompletionStatus-to-edn)

(def CompletionStatus-schema
  [:enum
   {:closed true,
    :doc
      "<pre>\nPossible execution completion status.\n</pre>\n\nProtobuf enum {@code google.cloud.run.v2.ExecutionReference.CompletionStatus}",
    :gcp/category :nested/enum,
    :gcp/key :gcp.run.v2/ExecutionReference.CompletionStatus}
   "COMPLETION_STATUS_UNSPECIFIED" "EXECUTION_SUCCEEDED" "EXECUTION_FAILED"
   "EXECUTION_RUNNING" "EXECUTION_PENDING" "EXECUTION_CANCELLED"])

(defn ^ExecutionReference from-edn
  [arg]
  (global/strict! :gcp.run.v2/ExecutionReference arg :from-edn)
  (let [builder (ExecutionReference/newBuilder)]
    (when (some? (get arg :completionStatus))
      (.setCompletionStatus builder
                            (ExecutionReference$CompletionStatus/valueOf
                              (get arg :completionStatus))))
    (when (some? (get arg :completionTime))
      (.setCompletionTime builder
                          (protobuf/Timestamp-from-edn (get arg
                                                            :completionTime))))
    (when (some? (get arg :createTime))
      (.setCreateTime builder
                      (protobuf/Timestamp-from-edn (get arg :createTime))))
    (when (some? (get arg :deleteTime))
      (.setDeleteTime builder
                      (protobuf/Timestamp-from-edn (get arg :deleteTime))))
    (when (some? (get arg :name)) (.setName builder (get arg :name)))
    (.build builder)))

(defn to-edn
  [^ExecutionReference arg]
  (when arg
    (let [res (cond-> {}
                (.getCompletionStatus arg) (assoc :completionStatus
                                             (.name (.getCompletionStatus arg)))
                (.hasCompletionTime arg) (assoc :completionTime
                                           (protobuf/Timestamp-to-edn
                                             (.getCompletionTime arg)))
                (.hasCreateTime arg) (assoc :createTime
                                       (protobuf/Timestamp-to-edn
                                         (.getCreateTime arg)))
                (.hasDeleteTime arg) (assoc :deleteTime
                                       (protobuf/Timestamp-to-edn
                                         (.getDeleteTime arg)))
                (some->> (.getName arg)
                         (not= ""))
                  (assoc :name (.getName arg)))]
      (global/strict! :gcp.run.v2/ExecutionReference res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nReference to an Execution. Use /Executions.GetExecution with the given name\nto get full execution including the latest status.\n</pre>\n\nProtobuf type {@code google.cloud.run.v2.ExecutionReference}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.run.v2/ExecutionReference}
   [:completionStatus
    {:optional true,
     :getter-doc
       "<pre>\nStatus for the execution completion.\n</pre>\n\n<code>.google.cloud.run.v2.ExecutionReference.CompletionStatus completion_status = 4;</code>\n\n@return The completionStatus.",
     :setter-doc
       "<pre>\nStatus for the execution completion.\n</pre>\n\n<code>.google.cloud.run.v2.ExecutionReference.CompletionStatus completion_status = 4;</code>\n\n@param value The completionStatus to set.\n@return This builder for chaining."}
    [:enum {:closed true} "COMPLETION_STATUS_UNSPECIFIED" "EXECUTION_SUCCEEDED"
     "EXECUTION_FAILED" "EXECUTION_RUNNING" "EXECUTION_PENDING"
     "EXECUTION_CANCELLED"]]
   [:completionTime
    {:optional true,
     :getter-doc
       "<pre>\nCreation timestamp of the execution.\n</pre>\n\n<code>.google.protobuf.Timestamp completion_time = 3;</code>\n\n@return The completionTime.",
     :setter-doc
       "<pre>\nCreation timestamp of the execution.\n</pre>\n\n<code>.google.protobuf.Timestamp completion_time = 3;</code>"}
    :gcp.foreign.com.google.protobuf/Timestamp]
   [:createTime
    {:optional true,
     :getter-doc
       "<pre>\nCreation timestamp of the execution.\n</pre>\n\n<code>.google.protobuf.Timestamp create_time = 2;</code>\n\n@return The createTime.",
     :setter-doc
       "<pre>\nCreation timestamp of the execution.\n</pre>\n\n<code>.google.protobuf.Timestamp create_time = 2;</code>"}
    :gcp.foreign.com.google.protobuf/Timestamp]
   [:deleteTime
    {:optional true,
     :getter-doc
       "<pre>\nThe deletion time of the execution. It is only\npopulated as a response to a Delete request.\n</pre>\n\n<code>.google.protobuf.Timestamp delete_time = 5;</code>\n\n@return The deleteTime.",
     :setter-doc
       "<pre>\nThe deletion time of the execution. It is only\npopulated as a response to a Delete request.\n</pre>\n\n<code>.google.protobuf.Timestamp delete_time = 5;</code>"}
    :gcp.foreign.com.google.protobuf/Timestamp]
   [:name
    {:optional true,
     :getter-doc
       "<pre>\nName of the execution.\n</pre>\n\n<code>string name = 1 [(.google.api.resource_reference) = { ... }</code>\n\n@return The name.",
     :setter-doc
       "<pre>\nName of the execution.\n</pre>\n\n<code>string name = 1 [(.google.api.resource_reference) = { ... }</code>\n\n@param value The name to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.run.v2.ExecutionReference"
                          {:gcp.run.v2/ExecutionReference schema,
                           :gcp.run.v2/ExecutionReference.CompletionStatus
                             CompletionStatus-schema})