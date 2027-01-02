;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.tasks.v2.UpdateQueueRequest
  {:doc
     "Request message for\n[UpdateQueue][google.cloud.tasks.v2.CloudTasks.UpdateQueue].\n\nProtobuf type `google.cloud.tasks.v2.UpdateQueueRequest`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.tasks.v2.UpdateQueueRequest"
   :gcp.dev/certification
     {:base-seed 1798842905073
      :manifest "245524ab-e3d3-55c1-aafe-0b9f4447f1c9"
      :passed-stages
        {:smoke 1798842905073 :standard 1798842905074 :stress 1798842905075}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:35:05.123222705Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let some? when])
  (:require [gcp.foreign.com.google.protobuf :as protobuf]
            [gcp.global :as global]
            [gcp.tasks.v2.Queue :as Queue])
  (:import [com.google.cloud.tasks.v2 UpdateQueueRequest
            UpdateQueueRequest$Builder]
           [com.google.protobuf FieldMask]))

(declare from-edn to-edn)

(defn ^UpdateQueueRequest from-edn
  [arg]
  (global/strict! :gcp.tasks.v2/UpdateQueueRequest arg :from-edn)
  (let [builder (UpdateQueueRequest/newBuilder)]
    (when (some? (get arg :queue))
      (.setQueue builder (Queue/from-edn (get arg :queue))))
    (when (some? (get arg :updateMask))
      (.setUpdateMask builder
                      (protobuf/FieldMask-from-edn (get arg :updateMask))))
    (.build builder)))

(defn to-edn
  [^UpdateQueueRequest arg]
  (when arg
    (let [res (cond-> {:queue (Queue/to-edn (.getQueue arg))}
                (.hasUpdateMask arg) (assoc :updateMask
                                       (protobuf/FieldMask-to-edn
                                         (.getUpdateMask arg))))]
      (global/strict! :gcp.tasks.v2/UpdateQueueRequest res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Request message for\n[UpdateQueue][google.cloud.tasks.v2.CloudTasks.UpdateQueue].\n\nProtobuf type `google.cloud.tasks.v2.UpdateQueueRequest`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.tasks.v2/UpdateQueueRequest}
   [:queue
    {:doc
       "Required. The queue to create or update.\n\nThe queue's [name][google.cloud.tasks.v2.Queue.name] must be specified.\n\nOutput only fields cannot be modified using UpdateQueue.\nAny value specified for an output only field will be ignored.\nThe queue's [name][google.cloud.tasks.v2.Queue.name] cannot be changed.\n\n`.google.cloud.tasks.v2.Queue queue = 1 [(.google.api.field_behavior) = REQUIRED];`"}
    :gcp.tasks.v2/Queue]
   [:updateMask
    {:optional true,
     :doc
       "A mask used to specify which fields of the queue are being updated.\n\nIf empty, then all fields will be updated.\n\n`.google.protobuf.FieldMask update_mask = 2;`"}
    :gcp.foreign.com.google.protobuf/FieldMask]])

(global/include-registry! "gcp.tasks.v2.UpdateQueueRequest"
                          {:gcp.tasks.v2/UpdateQueueRequest schema})