;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.run.tasks
  {:gcp.dev/facade-hash "30a4a812-dca8-529f-8b36-d12a5b19fac4"}
  (:require
   [gcp.run.tasks.core :as core]
   [gcp.global :as g]
   [gcp.global.discovery :as discovery]
   [gcp.global.manifest :as manifest]))

(def client core/client)

(defn discover
  "Unified discovery & validation entry point for gcp.run.tasks."
  ([] (discovery/discover 'gcp.run.tasks))
  ([action & args] (apply discovery/discover 'gcp.run.tasks action args)))

(defn build-info
  "Returns build and SDK version metadata for gcp.run.tasks."
  []
  (manifest/build-info 'gcp.run.tasks))

#!----------------------------------------------------------------------------------------------------------------------
#! TASKS

(defn get-task
  "Gets information about a Cloud Run task.

Semantics: Sync/Blocking · Read-only

Preferred:
  (gcp.run.tasks/get-task \"projects/my-project/locations/us-central1/jobs/my-job/executions/my-exec/tasks/my-task\")
  (gcp.run.tasks/get-task {:name \"projects/my-project/locations/us-central1/jobs/my-job/executions/my-exec/tasks/my-task\"})

Pitfalls:
  - Throws a GoogleJsonResponseException (HTTP 404) if the task does not exist.

Arities:
  1 arg:
    (gcp.run.tasks/get-task <cmd>)
    (gcp.run.tasks/get-task <request>)
    (gcp.run.tasks/get-task <name>)
  2 args:
    (gcp.run.tasks/get-task <client> <request>)
    (gcp.run.tasks/get-task <client> <name>)

Parameters:
  <client>  :gcp.run.tasks.core/client — A TasksClient instance, TasksSettings map/instance, or nil for the default client.
  <cmd>     :gcp.run.tasks.core/GetTask — {:client :gcp.run.tasks.core/client (opt), :op {:= :gcp.run.tasks.core/GetTask} (opt), :request :gcp.run.v2/GetTaskRequest (req)}
  <name>    :string
  <request> :gcp.run.v2/GetTaskRequest — Request message for obtaining a Task by its full name.

Returns:
  :gcp.run.v2/Task.

Examples:
  (gcp.run.tasks/get-task \"projects/my-project/locations/us-central1/jobs/my-job/executions/my-exec/tasks/my-task\")
  ;; => {:name \"projects/my-project/locations/us-central1/jobs/my-job/executions/my-exec/tasks/my-task\" ...}

See Also:
  Validate:     (gcp.run.tasks/discover :validate 'get-task [...])
  Schemas:      (gcp.run.tasks/discover :schema :gcp.run.tasks.core/GetTask {:depth 2})
                (gcp.run.tasks/discover :schema :gcp.run.tasks.core/client {:depth 2})
                (gcp.run.tasks/discover :schema :gcp.run.v2/GetTaskRequest {:depth 2})
                (gcp.run.tasks/discover :schema :gcp.run.v2/Task {:depth 2})
                (gcp.global/get-schema :gcp.run.tasks.core/GetTask)
                (gcp.global/explain :gcp.run.tasks.core/GetTask <args>)
  Docs:         https://docs.cloud.google.com/java/docs/setup#configure_endpoints_for_the_client_library"
  {:gcp/cmd :gcp.run.tasks.core/GetTask}
  ([cmd]
   (g/check-return! (:returns core/GetTask-command)
                    (core/execute! (core/->GetTask [cmd]))))
  ([client request]
   (g/check-return! (:returns core/GetTask-command)
                    (core/execute! (core/->GetTask [client request])))))

(defn list-tasks
  "Lists Tasks from an Execution of a Job.

Semantics: Lazy seq · Read-only

Preferred:
  (gcp.run.tasks/list-tasks \"projects/my-project/locations/us-central1/jobs/my-job/executions/my-execution\")
  (gcp.run.tasks/list-tasks {:parent \"projects/my-project/locations/us-central1/jobs/my-job/executions/my-execution\"})

Arities:
  1 arg:
    (gcp.run.tasks/list-tasks <cmd>)
    (gcp.run.tasks/list-tasks <request>)
    (gcp.run.tasks/list-tasks <parent>)
  2 args:
    (gcp.run.tasks/list-tasks <client> <request>)
    (gcp.run.tasks/list-tasks <client> <parent>)

Parameters:
  <client>  :gcp.run.tasks.core/client — A TasksClient instance, TasksSettings map/instance, or nil for the default client.
  <cmd>     :gcp.run.tasks.core/ListTasks — {:client :gcp.run.tasks.core/client (opt), :op {:= :gcp.run.tasks.core/ListTasks} (opt), :request :gcp.run.v2/ListTasksRequest (req)}
  <parent>  :string
  <request> :gcp.run.v2/ListTasksRequest — Request message for retrieving a list of Tasks.

Returns:
  lazy-seq of :gcp.run.v2/Task.

Examples:
  ;; List tasks for a specific execution
  (gcp.run.tasks/list-tasks \"projects/my-project/locations/us-central1/jobs/my-job/executions/my-execution\")
  (gcp.run.tasks/list-tasks {:parent \"projects/my-project/locations/us-central1/jobs/my-job/executions/my-execution\" :pageSize 50 :showDeleted true})

See Also:
  Validate:     (gcp.run.tasks/discover :validate 'list-tasks [...])
  Schemas:      (gcp.run.tasks/discover :schema :gcp.run.tasks.core/ListTasks {:depth 2})
                (gcp.run.tasks/discover :schema :gcp.run.tasks.core/client {:depth 2})
                (gcp.run.tasks/discover :schema :gcp.run.v2/ListTasksRequest {:depth 2})
                (gcp.run.tasks/discover :schema :gcp.run.v2/Task {:depth 2})
                (gcp.global/get-schema :gcp.run.tasks.core/ListTasks)
                (gcp.global/explain :gcp.run.tasks.core/ListTasks <args>)
  Docs:         https://docs.cloud.google.com/java/docs/setup#configure_endpoints_for_the_client_library"
  {:gcp/cmd :gcp.run.tasks.core/ListTasks}
  ([cmd]
   (g/check-return! (:returns core/ListTasks-command)
                    (core/execute! (core/->ListTasks [cmd]))))
  ([client request]
   (g/check-return! (:returns core/ListTasks-command)
                    (core/execute! (core/->ListTasks [client request])))))
