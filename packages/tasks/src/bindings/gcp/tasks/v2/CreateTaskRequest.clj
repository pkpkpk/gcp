;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.tasks.v2.CreateTaskRequest
  {:doc
     "<pre>\nRequest message for\n[CreateTask][google.cloud.tasks.v2.CloudTasks.CreateTask].\n</pre>\n\nProtobuf type {@code google.cloud.tasks.v2.CreateTaskRequest}"
   :file-git-sha "3ece96405896145d50509b549580389cd8a3503a"
   :fqcn "com.google.cloud.tasks.v2.CreateTaskRequest"
   :gcp.dev/certification
     {:base-seed 1798637273458
      :manifest "245524ab-e3d3-55c1-aafe-0b9f4447f1c9"
      :passed-stages
        {:smoke 1798637273458 :standard 1798637273459 :stress 1798637273460}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:53.553034325Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let some? when])
  (:require [gcp.global :as global]
            [gcp.tasks.v2.Task :as Task])
  (:import [com.google.cloud.tasks.v2 CreateTaskRequest
            CreateTaskRequest$Builder Task$View]))

(declare from-edn to-edn)

(defn ^CreateTaskRequest from-edn
  [arg]
  (global/strict! :gcp.tasks.v2/CreateTaskRequest arg :from-edn)
  (let [builder (CreateTaskRequest/newBuilder)]
    (when (some? (get arg :parent)) (.setParent builder (get arg :parent)))
    (when (some? (get arg :responseView))
      (.setResponseView builder (Task$View/valueOf (get arg :responseView))))
    (when (some? (get arg :task))
      (.setTask builder (Task/from-edn (get arg :task))))
    (.build builder)))

(defn to-edn
  [^CreateTaskRequest arg]
  (when arg
    (let [res (cond-> {:parent (.getParent arg),
                       :task (Task/to-edn (.getTask arg))}
                (.getResponseView arg) (assoc :responseView
                                         (.name (.getResponseView arg))))]
      (global/strict! :gcp.tasks.v2/CreateTaskRequest res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nRequest message for\n[CreateTask][google.cloud.tasks.v2.CloudTasks.CreateTask].\n</pre>\n\nProtobuf type {@code google.cloud.tasks.v2.CreateTaskRequest}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.tasks.v2/CreateTaskRequest}
   [:parent
    {:getter-doc
       "<pre>\nRequired. The queue name. For example:\n`projects/PROJECT_ID/locations/LOCATION_ID/queues/QUEUE_ID`\n\nThe queue must already exist.\n</pre>\n\n<code>\nstring parent = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }\n</code>\n\n@return The parent.",
     :setter-doc
       "<pre>\nRequired. The queue name. For example:\n`projects/PROJECT_ID/locations/LOCATION_ID/queues/QUEUE_ID`\n\nThe queue must already exist.\n</pre>\n\n<code>\nstring parent = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }\n</code>\n\n@param value The parent to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]
   [:responseView
    {:optional true,
     :getter-doc
       "<pre>\nThe response_view specifies which subset of the\n[Task][google.cloud.tasks.v2.Task] will be returned.\n\nBy default response_view is [BASIC][google.cloud.tasks.v2.Task.View.BASIC];\nnot all information is retrieved by default because some data, such as\npayloads, might be desirable to return only when needed because\nof its large size or because of the sensitivity of data that it\ncontains.\n\nAuthorization for [FULL][google.cloud.tasks.v2.Task.View.FULL] requires\n`cloudtasks.tasks.fullView` [Google IAM](https://cloud.google.com/iam/)\npermission on the [Task][google.cloud.tasks.v2.Task] resource.\n</pre>\n\n<code>.google.cloud.tasks.v2.Task.View response_view = 3;</code>\n\n@return The responseView.",
     :setter-doc
       "<pre>\nThe response_view specifies which subset of the\n[Task][google.cloud.tasks.v2.Task] will be returned.\n\nBy default response_view is [BASIC][google.cloud.tasks.v2.Task.View.BASIC];\nnot all information is retrieved by default because some data, such as\npayloads, might be desirable to return only when needed because\nof its large size or because of the sensitivity of data that it\ncontains.\n\nAuthorization for [FULL][google.cloud.tasks.v2.Task.View.FULL] requires\n`cloudtasks.tasks.fullView` [Google IAM](https://cloud.google.com/iam/)\npermission on the [Task][google.cloud.tasks.v2.Task] resource.\n</pre>\n\n<code>.google.cloud.tasks.v2.Task.View response_view = 3;</code>\n\n@param value The responseView to set.\n@return This builder for chaining."}
    [:enum {:closed true} "VIEW_UNSPECIFIED" "BASIC" "FULL"]]
   [:task
    {:getter-doc
       "<pre>\nRequired. The task to add.\n\nTask names have the following format:\n`projects/PROJECT_ID/locations/LOCATION_ID/queues/QUEUE_ID/tasks/TASK_ID`.\nThe user can optionally specify a task\n[name][google.cloud.tasks.v2.Task.name]. If a name is not specified then\nthe system will generate a random unique task id, which will be set in the\ntask returned in the [response][google.cloud.tasks.v2.Task.name].\n\nIf [schedule_time][google.cloud.tasks.v2.Task.schedule_time] is not set or\nis in the past then Cloud Tasks will set it to the current time.\n\nTask De-duplication:\n\nExplicitly specifying a task ID enables task de-duplication.  If\na task's ID is identical to that of an existing task or a task\nthat was deleted or executed recently then the call will fail\nwith [ALREADY_EXISTS][google.rpc.Code.ALREADY_EXISTS].\nThe IDs of deleted tasks are not immediately available for reuse.  It can\ntake up to 24 hours (or 9 days if the task's queue was created using a\nqueue.yaml or queue.xml) for the task ID to be released and made available\nagain.\n\nBecause there is an extra lookup cost to identify duplicate task\nnames, these [CreateTask][google.cloud.tasks.v2.CloudTasks.CreateTask]\ncalls have significantly increased latency. Using hashed strings for the\ntask id or for the prefix of the task id is recommended. Choosing task ids\nthat are sequential or have sequential prefixes, for example using a\ntimestamp, causes an increase in latency and error rates in all\ntask commands. The infrastructure relies on an approximately\nuniform distribution of task ids to store and serve tasks\nefficiently.\n</pre>\n\n<code>.google.cloud.tasks.v2.Task task = 2 [(.google.api.field_behavior) = REQUIRED];</code>\n\n@return The task.",
     :setter-doc
       "<pre>\nRequired. The task to add.\n\nTask names have the following format:\n`projects/PROJECT_ID/locations/LOCATION_ID/queues/QUEUE_ID/tasks/TASK_ID`.\nThe user can optionally specify a task\n[name][google.cloud.tasks.v2.Task.name]. If a name is not specified then\nthe system will generate a random unique task id, which will be set in the\ntask returned in the [response][google.cloud.tasks.v2.Task.name].\n\nIf [schedule_time][google.cloud.tasks.v2.Task.schedule_time] is not set or\nis in the past then Cloud Tasks will set it to the current time.\n\nTask De-duplication:\n\nExplicitly specifying a task ID enables task de-duplication.  If\na task's ID is identical to that of an existing task or a task\nthat was deleted or executed recently then the call will fail\nwith [ALREADY_EXISTS][google.rpc.Code.ALREADY_EXISTS].\nThe IDs of deleted tasks are not immediately available for reuse.  It can\ntake up to 24 hours (or 9 days if the task's queue was created using a\nqueue.yaml or queue.xml) for the task ID to be released and made available\nagain.\n\nBecause there is an extra lookup cost to identify duplicate task\nnames, these [CreateTask][google.cloud.tasks.v2.CloudTasks.CreateTask]\ncalls have significantly increased latency. Using hashed strings for the\ntask id or for the prefix of the task id is recommended. Choosing task ids\nthat are sequential or have sequential prefixes, for example using a\ntimestamp, causes an increase in latency and error rates in all\ntask commands. The infrastructure relies on an approximately\nuniform distribution of task ids to store and serve tasks\nefficiently.\n</pre>\n\n<code>.google.cloud.tasks.v2.Task task = 2 [(.google.api.field_behavior) = REQUIRED];</code>"}
    :gcp.tasks.v2/Task]])

(global/include-registry! "gcp.tasks.v2.CreateTaskRequest"
                          {:gcp.tasks.v2/CreateTaskRequest schema})