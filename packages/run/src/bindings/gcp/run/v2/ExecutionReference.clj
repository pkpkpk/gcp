;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.run.v2.ExecutionReference
  {:doc
     "Reference to an Execution. Use /Executions.GetExecution with the given name\nto get full execution including the latest status.\n\nProtobuf type `google.cloud.run.v2.ExecutionReference`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.run.v2.ExecutionReference"
   :gcp.dev/certification
     {:base-seed 1798842890175
      :manifest "2ad371e3-8fca-5274-85f8-56b6923093d1"
      :passed-stages
        {:smoke 1798842890175 :standard 1798842890176 :stress 1798842890177}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:34:50.182298989Z"}}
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
      "Possible execution completion status.\n\nProtobuf enum `google.cloud.run.v2.ExecutionReference.CompletionStatus`",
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
      "Reference to an Execution. Use /Executions.GetExecution with the given name\nto get full execution including the latest status.\n\nProtobuf type `google.cloud.run.v2.ExecutionReference`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.run.v2/ExecutionReference}
   [:completionStatus
    {:optional true,
     :doc
       "Status for the execution completion.\n\n`.google.cloud.run.v2.ExecutionReference.CompletionStatus completion_status = 4;`"}
    [:enum {:closed true} "COMPLETION_STATUS_UNSPECIFIED" "EXECUTION_SUCCEEDED"
     "EXECUTION_FAILED" "EXECUTION_RUNNING" "EXECUTION_PENDING"
     "EXECUTION_CANCELLED"]]
   [:completionTime
    {:optional true,
     :doc
       "Creation timestamp of the execution.\n\n`.google.protobuf.Timestamp completion_time = 3;`"}
    :gcp.foreign.com.google.protobuf/Timestamp]
   [:createTime
    {:optional true,
     :doc
       "Creation timestamp of the execution.\n\n`.google.protobuf.Timestamp create_time = 2;`"}
    :gcp.foreign.com.google.protobuf/Timestamp]
   [:deleteTime
    {:optional true,
     :doc
       "The deletion time of the execution. It is only\npopulated as a response to a Delete request.\n\n`.google.protobuf.Timestamp delete_time = 5;`"}
    :gcp.foreign.com.google.protobuf/Timestamp]
   [:name
    {:optional true,
     :doc
       "Name of the execution.\n\n`string name = 1 [(.google.api.resource_reference) = { ... }`"}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.run.v2.ExecutionReference"
                          {:gcp.run.v2/ExecutionReference schema,
                           :gcp.run.v2/ExecutionReference.CompletionStatus
                             CompletionStatus-schema})