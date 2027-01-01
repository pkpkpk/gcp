;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.tasks.v2.BatchDeleteTasksRequest
  {:doc
     "<pre>\nRequest message for deleting a batch of tasks using\n[BatchDeleteTasks][google.cloud.tasks.v2.CloudTasks.BatchDeleteTasks].\n</pre>\n\nProtobuf type {@code google.cloud.tasks.v2.BatchDeleteTasksRequest}"
   :file-git-sha "3ece96405896145d50509b549580389cd8a3503a"
   :fqcn "com.google.cloud.tasks.v2.BatchDeleteTasksRequest"
   :gcp.dev/certification
     {:base-seed 1798637273850
      :manifest "245524ab-e3d3-55c1-aafe-0b9f4447f1c9"
      :passed-stages
        {:smoke 1798637273850 :standard 1798637273851 :stress 1798637273852}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:53.865306525Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let not= seq some->> some?
                   when])
  (:require [gcp.foreign.com.google.protobuf :as protobuf]
            [gcp.global :as global])
  (:import [com.google.cloud.tasks.v2 BatchDeleteTasksRequest
            BatchDeleteTasksRequest$Builder]
           [com.google.protobuf ProtocolStringList]))

(declare from-edn to-edn)

(defn ^BatchDeleteTasksRequest from-edn
  [arg]
  (global/strict! :gcp.tasks.v2/BatchDeleteTasksRequest arg :from-edn)
  (let [builder (BatchDeleteTasksRequest/newBuilder)]
    (when (seq (get arg :names)) (.addAllNames builder (seq (get arg :names))))
    (when (some? (get arg :parent)) (.setParent builder (get arg :parent)))
    (when (some? (get arg :requestId))
      (.setRequestId builder (get arg :requestId)))
    (.build builder)))

(defn to-edn
  [^BatchDeleteTasksRequest arg]
  (when arg
    (let [res (cond-> {:names (protobuf/ProtocolStringList-to-edn (.getNamesList
                                                                    arg)),
                       :parent (.getParent arg)}
                (some->> (.getRequestId arg)
                         (not= ""))
                  (assoc :requestId (.getRequestId arg)))]
      (global/strict! :gcp.tasks.v2/BatchDeleteTasksRequest res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nRequest message for deleting a batch of tasks using\n[BatchDeleteTasks][google.cloud.tasks.v2.CloudTasks.BatchDeleteTasks].\n</pre>\n\nProtobuf type {@code google.cloud.tasks.v2.BatchDeleteTasksRequest}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.tasks.v2/BatchDeleteTasksRequest}
   [:names
    {:getter-doc
       "<pre>\nRequired. The names of the tasks to delete.\nA maximum of 1000 tasks can be deleted in a batch.\nFor example:\nFormat:\n`projects/PROJECT_ID/locations/LOCATION_ID/queues/QUEUE_ID/tasks/TASK_ID`\n</pre>\n\n<code>\nrepeated string names = 2 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }\n</code>\n\n@return A list containing the names.",
     :setter-doc
       "<pre>\nRequired. The names of the tasks to delete.\nA maximum of 1000 tasks can be deleted in a batch.\nFor example:\nFormat:\n`projects/PROJECT_ID/locations/LOCATION_ID/queues/QUEUE_ID/tasks/TASK_ID`\n</pre>\n\n<code>\nrepeated string names = 2 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }\n</code>\n\n@param values The names to add.\n@return This builder for chaining."}
    :gcp.foreign.com.google.protobuf/ProtocolStringList]
   [:parent
    {:getter-doc
       "<pre>\nRequired. The queue name. For example:\nFormat: `projects/PROJECT_ID/locations/LOCATION_ID/queues/QUEUE_ID`\n</pre>\n\n<code>\nstring parent = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }\n</code>\n\n@return The parent.",
     :setter-doc
       "<pre>\nRequired. The queue name. For example:\nFormat: `projects/PROJECT_ID/locations/LOCATION_ID/queues/QUEUE_ID`\n</pre>\n\n<code>\nstring parent = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }\n</code>\n\n@param value The parent to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]
   [:requestId
    {:optional true,
     :getter-doc
       "<pre>\nOptional. This field will be used to identify the long running operation,\navoiding duplication when user retries. If not provided, then a UUID will\nbe generated at server side.\n</pre>\n\n<code>\nstring request_id = 3 [(.google.api.field_behavior) = OPTIONAL, (.google.api.field_info) = { ... }\n</code>\n\n@return The requestId.",
     :setter-doc
       "<pre>\nOptional. This field will be used to identify the long running operation,\navoiding duplication when user retries. If not provided, then a UUID will\nbe generated at server side.\n</pre>\n\n<code>\nstring request_id = 3 [(.google.api.field_behavior) = OPTIONAL, (.google.api.field_info) = { ... }\n</code>\n\n@param value The requestId to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.tasks.v2.BatchDeleteTasksRequest"
                          {:gcp.tasks.v2/BatchDeleteTasksRequest schema})