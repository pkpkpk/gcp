;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.tasks.v2.BatchDeleteTasksRequest
  {:doc
     "Request message for deleting a batch of tasks using\n[BatchDeleteTasks][google.cloud.tasks.v2.CloudTasks.BatchDeleteTasks].\n\nProtobuf type `google.cloud.tasks.v2.BatchDeleteTasksRequest`"
   :file-git-sha "3ece96405896145d50509b549580389cd8a3503a"
   :fqcn "com.google.cloud.tasks.v2.BatchDeleteTasksRequest"
   :gcp.dev/certification
     {:base-seed 1798842904741
      :manifest "245524ab-e3d3-55c1-aafe-0b9f4447f1c9"
      :passed-stages
        {:smoke 1798842904741 :standard 1798842904742 :stress 1798842904743}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:35:04.756448228Z"}}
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
      "Request message for deleting a batch of tasks using\n[BatchDeleteTasks][google.cloud.tasks.v2.CloudTasks.BatchDeleteTasks].\n\nProtobuf type `google.cloud.tasks.v2.BatchDeleteTasksRequest`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.tasks.v2/BatchDeleteTasksRequest}
   [:names
    {:doc
       "Required. The names of the tasks to delete.\nA maximum of 1000 tasks can be deleted in a batch.\nFor example:\nFormat:\n`projects/PROJECT_ID/locations/LOCATION_ID/queues/QUEUE_ID/tasks/TASK_ID`\n\n`repeated string names = 2 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }`"}
    :gcp.foreign.com.google.protobuf/ProtocolStringList]
   [:parent
    {:doc
       "Required. The queue name. For example:\nFormat: `projects/PROJECT_ID/locations/LOCATION_ID/queues/QUEUE_ID`\n\n`string parent = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }`"}
    [:string {:min 1, :gen/max 1}]]
   [:requestId
    {:optional true,
     :doc
       "Optional. This field will be used to identify the long running operation,\navoiding duplication when user retries. If not provided, then a UUID will\nbe generated at server side.\n\n`string request_id = 3 [(.google.api.field_behavior) = OPTIONAL, (.google.api.field_info) = { ... }`"}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.tasks.v2.BatchDeleteTasksRequest"
                          {:gcp.tasks.v2/BatchDeleteTasksRequest schema})