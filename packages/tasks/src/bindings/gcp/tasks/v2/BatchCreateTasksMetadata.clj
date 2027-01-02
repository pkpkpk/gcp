;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.tasks.v2.BatchCreateTasksMetadata
  {:doc
     "Metadata message for [BatchCreateTasks].\n\nProtobuf type `google.cloud.tasks.v2.BatchCreateTasksMetadata`"
   :file-git-sha "3ece96405896145d50509b549580389cd8a3503a"
   :fqcn "com.google.cloud.tasks.v2.BatchCreateTasksMetadata"
   :gcp.dev/certification
     {:base-seed 1798842905435
      :manifest "245524ab-e3d3-55c1-aafe-0b9f4447f1c9"
      :passed-stages
        {:smoke 1798842905435 :standard 1798842905436 :stress 1798842905437}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:35:07.523743086Z"}}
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
      "The state of the batch create operation.\n\nProtobuf enum `google.cloud.tasks.v2.BatchCreateTasksMetadata.State`",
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
      "Metadata message for [BatchCreateTasks].\n\nProtobuf type `google.cloud.tasks.v2.BatchCreateTasksMetadata`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.tasks.v2/BatchCreateTasksMetadata}
   [:endTime
    {:optional true,
     :doc
       "The time when the batch create finished.\n\n`.google.protobuf.Timestamp end_time = 2;`"}
    :gcp.foreign.com.google.protobuf/Timestamp]
   [:failedRequests
    {:optional true,
     :doc
       "A map of failed requests, where the key is the index of the request in\nBatchCreateTasksRequest.requests and the value is the error status.\n\n`map<int32, .google.rpc.Status> failed_requests = 4;`"}
    [:map-of :i32 :gcp.foreign.com.google.rpc/Status]]
   [:startTime
    {:optional true,
     :doc
       "The time when the batch create started.\n\n`.google.protobuf.Timestamp start_time = 1;`"}
    :gcp.foreign.com.google.protobuf/Timestamp]
   [:state
    {:optional true,
     :read-only true,
     :doc
       "Output only. The state of the batch create operation.\n\n`.google.cloud.tasks.v2.BatchCreateTasksMetadata.State state = 3 [(.google.api.field_behavior) = OUTPUT_ONLY];`"}
    [:enum {:closed true} "STATE_UNSPECIFIED" "RUNNING" "SUCCEEDED"
     "PARTIALLY_SUCCEEDED" "FAILED" "CANCELLED"]]])

(global/include-registry! "gcp.tasks.v2.BatchCreateTasksMetadata"
                          {:gcp.tasks.v2/BatchCreateTasksMetadata schema,
                           :gcp.tasks.v2/BatchCreateTasksMetadata.State
                             State-schema})