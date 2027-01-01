;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.tasks.v2.BatchDeleteTasksMetadata
  {:doc
     "<pre>\nMetadata for the long-running operation returned by\n[BatchDeleteTasks][google.cloud.tasks.v2.CloudTasks.BatchDeleteTasks].\nThis message is used to hold metadata information about the\nbatch delete tasks operation; that is, it is put in\n[google.longrunning.Operation.metadata][google.longrunning.Operation.metadata].\n</pre>\n\nProtobuf type {@code google.cloud.tasks.v2.BatchDeleteTasksMetadata}"
   :file-git-sha "3ece96405896145d50509b549580389cd8a3503a"
   :fqcn "com.google.cloud.tasks.v2.BatchDeleteTasksMetadata"
   :gcp.dev/certification
     {:base-seed 1798637276925
      :manifest "245524ab-e3d3-55c1-aafe-0b9f4447f1c9"
      :passed-stages
        {:smoke 1798637276925 :standard 1798637276926 :stress 1798637276927}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:59.870097481Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn fn get into let map seq some?
                   update-vals when])
  (:require [gcp.foreign.com.google.protobuf :as protobuf]
            [gcp.foreign.com.google.rpc :as rpc]
            [gcp.global :as global])
  (:import [com.google.cloud.tasks.v2 BatchDeleteTasksMetadata
            BatchDeleteTasksMetadata$Builder BatchDeleteTasksMetadata$State]
           [com.google.protobuf Timestamp]
           [com.google.rpc Status]))

(declare from-edn to-edn State-from-edn State-to-edn)

(def State-schema
  [:enum
   {:closed true,
    :doc
      "<pre>\nThe state of the batch delete operation.\nThis enum is not frozen and new values may be added in the future.\n</pre>\n\nProtobuf enum {@code google.cloud.tasks.v2.BatchDeleteTasksMetadata.State}",
    :gcp/category :nested/enum,
    :gcp/key :gcp.tasks.v2/BatchDeleteTasksMetadata.State} "STATE_UNSPECIFIED"
   "RUNNING" "SUCCEEDED" "PARTIALLY_SUCCEEDED" "FAILED"])

(defn ^BatchDeleteTasksMetadata from-edn
  [arg]
  (global/strict! :gcp.tasks.v2/BatchDeleteTasksMetadata arg :from-edn)
  (let [builder (BatchDeleteTasksMetadata/newBuilder)]
    (when (some? (get arg :endTime))
      (.setEndTime builder (protobuf/Timestamp-from-edn (get arg :endTime))))
    (when (seq (get arg :failedRequests))
      (.putAllFailedRequests builder
                             (update-vals (get arg :failedRequests)
                                          rpc/Status-from-edn)))
    (when (some? (get arg :startTime))
      (.setStartTime builder
                     (protobuf/Timestamp-from-edn (get arg :startTime))))
    (when (some? (get arg :state))
      (.setState builder
                 (BatchDeleteTasksMetadata$State/valueOf (get arg :state))))
    (.build builder)))

(defn to-edn
  [^BatchDeleteTasksMetadata arg]
  (when arg
    (let [res (cond-> {}
                (.hasEndTime arg)
                  (assoc :endTime (protobuf/Timestamp-to-edn (.getEndTime arg)))
                (seq (.getFailedRequestsMap arg))
                  (assoc :failedRequests
                    (into {}
                          (map (fn [[k v]] [k (rpc/Status-to-edn v)]))
                          (.getFailedRequestsMap arg)))
                (.hasStartTime arg) (assoc :startTime
                                      (protobuf/Timestamp-to-edn (.getStartTime
                                                                   arg)))
                (.getState arg) (assoc :state (.name (.getState arg))))]
      (global/strict! :gcp.tasks.v2/BatchDeleteTasksMetadata res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nMetadata for the long-running operation returned by\n[BatchDeleteTasks][google.cloud.tasks.v2.CloudTasks.BatchDeleteTasks].\nThis message is used to hold metadata information about the\nbatch delete tasks operation; that is, it is put in\n[google.longrunning.Operation.metadata][google.longrunning.Operation.metadata].\n</pre>\n\nProtobuf type {@code google.cloud.tasks.v2.BatchDeleteTasksMetadata}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.tasks.v2/BatchDeleteTasksMetadata}
   [:endTime
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. The time when the batch delete finished.\n</pre>\n\n<code>.google.protobuf.Timestamp end_time = 2 [(.google.api.field_behavior) = OUTPUT_ONLY];\n</code>\n\n@return The endTime."}
    :gcp.foreign.com.google.protobuf/Timestamp]
   [:failedRequests
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. A map of failed requests, where the key is the index of the\nrequest in BatchDeleteTasksRequest.names and the value is the error status.\n</pre>\n\n<code>\nmap&lt;int32, .google.rpc.Status&gt; failed_requests = 4 [(.google.api.field_behavior) = OUTPUT_ONLY];\n</code>"}
    [:map-of :i32 :gcp.foreign.com.google.rpc/Status]]
   [:startTime
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. The time when the batch delete started.\n</pre>\n\n<code>.google.protobuf.Timestamp start_time = 1 [(.google.api.field_behavior) = OUTPUT_ONLY];\n</code>\n\n@return The startTime."}
    :gcp.foreign.com.google.protobuf/Timestamp]
   [:state
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. The state of the batch delete operation.\n</pre>\n\n<code>\n.google.cloud.tasks.v2.BatchDeleteTasksMetadata.State state = 3 [(.google.api.field_behavior) = OUTPUT_ONLY];\n</code>\n\n@return The state."}
    [:enum {:closed true} "STATE_UNSPECIFIED" "RUNNING" "SUCCEEDED"
     "PARTIALLY_SUCCEEDED" "FAILED"]]])

(global/include-registry! "gcp.tasks.v2.BatchDeleteTasksMetadata"
                          {:gcp.tasks.v2/BatchDeleteTasksMetadata schema,
                           :gcp.tasks.v2/BatchDeleteTasksMetadata.State
                             State-schema})