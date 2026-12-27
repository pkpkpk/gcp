;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.tasks.v2.UpdateQueueRequest
  {:doc
     "<pre>\nRequest message for\n[UpdateQueue][google.cloud.tasks.v2.CloudTasks.UpdateQueue].\n</pre>\n\nProtobuf type {@code google.cloud.tasks.v2.UpdateQueueRequest}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.tasks.v2.UpdateQueueRequest"
   :gcp.dev/certification
     {:base-seed 1798409843855
      :manifest "245524ab-e3d3-55c1-aafe-0b9f4447f1c9"
      :passed-stages
        {:smoke 1798409843855 :standard 1798409843856 :stress 1798409843857}
      :protocol-hash
        "d7f465afe14d283333d0b500bc76bec60270d776c51cc012968b75af9ed60136"
      :timestamp "2026-12-27T22:17:27.467522770Z"}}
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
  {:post [(global/strict! :gcp.tasks.v2/UpdateQueueRequest % :to-edn)]}
  (when arg
    (cond-> {:queue (Queue/to-edn (.getQueue arg))}
      (.hasUpdateMask arg)
        (assoc :updateMask (protobuf/FieldMask-to-edn (.getUpdateMask arg))))))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nRequest message for\n[UpdateQueue][google.cloud.tasks.v2.CloudTasks.UpdateQueue].\n</pre>\n\nProtobuf type {@code google.cloud.tasks.v2.UpdateQueueRequest}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.tasks.v2/UpdateQueueRequest}
   [:queue
    {:getter-doc
       "<pre>\nRequired. The queue to create or update.\n\nThe queue's [name][google.cloud.tasks.v2.Queue.name] must be specified.\n\nOutput only fields cannot be modified using UpdateQueue.\nAny value specified for an output only field will be ignored.\nThe queue's [name][google.cloud.tasks.v2.Queue.name] cannot be changed.\n</pre>\n\n<code>.google.cloud.tasks.v2.Queue queue = 1 [(.google.api.field_behavior) = REQUIRED];</code>\n\n@return The queue.",
     :setter-doc
       "<pre>\nRequired. The queue to create or update.\n\nThe queue's [name][google.cloud.tasks.v2.Queue.name] must be specified.\n\nOutput only fields cannot be modified using UpdateQueue.\nAny value specified for an output only field will be ignored.\nThe queue's [name][google.cloud.tasks.v2.Queue.name] cannot be changed.\n</pre>\n\n<code>.google.cloud.tasks.v2.Queue queue = 1 [(.google.api.field_behavior) = REQUIRED];\n</code>"}
    :gcp.tasks.v2/Queue]
   [:updateMask
    {:optional true,
     :getter-doc
       "<pre>\nA mask used to specify which fields of the queue are being updated.\n\nIf empty, then all fields will be updated.\n</pre>\n\n<code>.google.protobuf.FieldMask update_mask = 2;</code>\n\n@return The updateMask.",
     :setter-doc
       "<pre>\nA mask used to specify which fields of the queue are being updated.\n\nIf empty, then all fields will be updated.\n</pre>\n\n<code>.google.protobuf.FieldMask update_mask = 2;</code>"}
    :gcp.foreign.com.google.protobuf/FieldMask]])

(global/include-registry! "gcp.tasks.v2.UpdateQueueRequest"
                          {:gcp.tasks.v2/UpdateQueueRequest schema})