;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.tasks.v2.BatchCreateTasksMetadata
  {:doc
     "<pre>\nMetadata message for [BatchCreateTasks].\n</pre>\n\nProtobuf type {@code google.cloud.tasks.v2.BatchCreateTasksMetadata}"
   :file-git-sha "3ece96405896145d50509b549580389cd8a3503a"
   :fqcn "com.google.cloud.tasks.v2.BatchCreateTasksMetadata"
   :gcp.dev/certification
     {:base-seed 1798637274377
      :manifest "245524ab-e3d3-55c1-aafe-0b9f4447f1c9"
      :passed-stages
        {:smoke 1798637274377 :standard 1798637274378 :stress 1798637274379}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:56.710432012Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn fn get into let map seq some?
                   update-vals when])
  (:require [gcp.foreign.com.google.protobuf :as protobuf]
            [gcp.foreign.com.google.rpc :as rpc]
            [gcp.global :as global])
  (:import [com.google.cloud.tasks.v2 BatchCreateTasksMetadata
            BatchCreateTasksMetadata$Builder BatchCreateTasksMetadata$State]
           [com.google.protobuf Timestamp]
           [com.google.rpc Status]))

(declare from-edn to-edn State-from-edn State-to-edn)

(def State-schema
  [:enum
   {:closed true,
    :doc
      "<pre>\nThe state of the batch create operation.\n</pre>\n\nProtobuf enum {@code google.cloud.tasks.v2.BatchCreateTasksMetadata.State}",
    :gcp/category :nested/enum,
    :gcp/key :gcp.tasks.v2/BatchCreateTasksMetadata.State} "STATE_UNSPECIFIED"
   "RUNNING" "SUCCEEDED" "PARTIALLY_SUCCEEDED" "FAILED" "CANCELLED"])

(defn ^BatchCreateTasksMetadata from-edn
  [arg]
  (global/strict! :gcp.tasks.v2/BatchCreateTasksMetadata arg :from-edn)
  (let [builder (BatchCreateTasksMetadata/newBuilder)]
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
                 (BatchCreateTasksMetadata$State/valueOf (get arg :state))))
    (.build builder)))

(defn to-edn
  [^BatchCreateTasksMetadata arg]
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
      (global/strict! :gcp.tasks.v2/BatchCreateTasksMetadata res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nMetadata message for [BatchCreateTasks].\n</pre>\n\nProtobuf type {@code google.cloud.tasks.v2.BatchCreateTasksMetadata}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.tasks.v2/BatchCreateTasksMetadata}
   [:endTime
    {:optional true,
     :getter-doc
       "<pre>\nThe time when the batch create finished.\n</pre>\n\n<code>.google.protobuf.Timestamp end_time = 2;</code>\n\n@return The endTime.",
     :setter-doc
       "<pre>\nThe time when the batch create finished.\n</pre>\n\n<code>.google.protobuf.Timestamp end_time = 2;</code>"}
    :gcp.foreign.com.google.protobuf/Timestamp]
   [:failedRequests
    {:optional true,
     :getter-doc
       "<pre>\nA map of failed requests, where the key is the index of the request in\nBatchCreateTasksRequest.requests and the value is the error status.\n</pre>\n\n<code>map&lt;int32, .google.rpc.Status&gt; failed_requests = 4;</code>",
     :setter-doc
       "<pre>\nA map of failed requests, where the key is the index of the request in\nBatchCreateTasksRequest.requests and the value is the error status.\n</pre>\n\n<code>map&lt;int32, .google.rpc.Status&gt; failed_requests = 4;</code>"}
    [:map-of :i32 :gcp.foreign.com.google.rpc/Status]]
   [:startTime
    {:optional true,
     :getter-doc
       "<pre>\nThe time when the batch create started.\n</pre>\n\n<code>.google.protobuf.Timestamp start_time = 1;</code>\n\n@return The startTime.",
     :setter-doc
       "<pre>\nThe time when the batch create started.\n</pre>\n\n<code>.google.protobuf.Timestamp start_time = 1;</code>"}
    :gcp.foreign.com.google.protobuf/Timestamp]
   [:state
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. The state of the batch create operation.\n</pre>\n\n<code>\n.google.cloud.tasks.v2.BatchCreateTasksMetadata.State state = 3 [(.google.api.field_behavior) = OUTPUT_ONLY];\n</code>\n\n@return The state."}
    [:enum {:closed true} "STATE_UNSPECIFIED" "RUNNING" "SUCCEEDED"
     "PARTIALLY_SUCCEEDED" "FAILED" "CANCELLED"]]])

(global/include-registry! "gcp.tasks.v2.BatchCreateTasksMetadata"
                          {:gcp.tasks.v2/BatchCreateTasksMetadata schema,
                           :gcp.tasks.v2/BatchCreateTasksMetadata.State
                             State-schema})