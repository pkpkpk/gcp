;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.run.executions
  {:gcp.dev/facade-hash "3e936780-1a12-5c0d-8be4-f9e279876b59"}
  (:require
   [gcp.run.executions.core :as core]
   [gcp.global :as g]
   [gcp.global.discovery :as discovery]
   [gcp.global.manifest :as manifest]))

(def client core/client)

(defn discover
  "Unified discovery & validation entry point for gcp.run.executions."
  ([] (discovery/discover 'gcp.run.executions))
  ([action & args] (apply discovery/discover 'gcp.run.executions action args)))

(defn build-info
  "Returns build and SDK version metadata for gcp.run.executions."
  []
  (manifest/build-info 'gcp.run.executions))

#!----------------------------------------------------------------------------------------------------------------------
#! EXECUTIONS

(defn cancel-execution-async
  "Cancels an Execution asynchronously, returning a wrapped OperationFuture that yields the cancelled execution as EDN on @fut.

Semantics: Async · Update/Mutate

Preferred:
  (gcp.run.executions/cancel-execution-async {:name \"projects/my-project/locations/us-central1/jobs/my-job/executions/my-execution\"})
  (gcp.run.executions/cancel-execution-async nil {:name \"projects/my-project/locations/us-central1/jobs/my-job/executions/my-execution\"})

Arities:
  1 arg:
    (gcp.run.executions/cancel-execution-async <cmd>)
    (gcp.run.executions/cancel-execution-async <request>)
    (gcp.run.executions/cancel-execution-async <name>)
  2 args:
    (gcp.run.executions/cancel-execution-async <client> <request>)
    (gcp.run.executions/cancel-execution-async <client> <name>)

Parameters:
  <client>  :gcp.run.executions.core/client — A ExecutionsClient instance, ExecutionsSettings map/instance, or nil for the default client.
  <cmd>     :gcp.run.executions.core/CancelExecutionAsync — {:client :gcp.run.executions.core/client (opt), :op {:= :gcp.run.executions.core/CancelExecutionAsync} (opt), :request :gcp.run.v2/CancelExecutionRequest (req)}
  <name>    :string
  <request> :gcp.run.v2/CancelExecutionRequest — Request message for deleting an Execution.

Returns:
  wrapped OperationFuture (@fut -> :gcp.run.v2/Execution; g/operation-metadata -> :gcp.run.v2/Execution).

Examples:
  ;; Cancel an execution asynchronously by resource name string
  (gcp.run.executions/cancel-execution-async \"projects/my-project/locations/us-central1/jobs/my-job/executions/my-execution\")
  ;; Cancel an execution with a request map containing validation options
  (gcp.run.executions/cancel-execution-async {:name \"projects/my-project/locations/us-central1/jobs/my-job/executions/my-execution\" :validateOnly true})

See Also:
  Validate:     (gcp.run.executions/discover :validate 'cancel-execution-async [...])
  Schemas:      (gcp.run.executions/discover :schema :gcp.run.executions.core/CancelExecutionAsync {:depth 2})
                (gcp.run.executions/discover :schema :gcp.run.executions.core/client {:depth 2})
                (gcp.run.executions/discover :schema :gcp.run.v2/CancelExecutionRequest {:depth 2})
                (gcp.run.executions/discover :schema :gcp.run.v2/Execution {:depth 2})
                (gcp.global/get-schema :gcp.run.executions.core/CancelExecutionAsync)
                (gcp.global/explain :gcp.run.executions.core/CancelExecutionAsync <args>)
  Docs:         https://docs.cloud.google.com/java/docs/long-running-operations
                https://docs.cloud.google.com/java/docs/reference/gax/latest/com.google.api.gax.longrunning.OperationFuture
                https://docs.cloud.google.com/java/docs/reference/gax/latest/com.google.api.gax.rpc.ApiException
                https://docs.cloud.google.com/java/docs/setup#configure_endpoints_for_the_client_library"
  {:gcp/cmd :gcp.run.executions.core/CancelExecutionAsync}
  ([cmd]
   (g/check-return! (:returns core/CancelExecutionAsync-command)
                    (core/execute! (core/->CancelExecutionAsync [cmd]))))
  ([client request]
   (g/check-return! (:returns core/CancelExecutionAsync-command)
                    (core/execute! (core/->CancelExecutionAsync [client request])))))

(defn delete-execution-async
  "Deletes an Execution asynchronously, returning a wrapped OperationFuture that yields the deleted execution as EDN on @fut.

Semantics: Async · Destructive

Preferred:
  (gcp.run.executions/delete-execution-async \"projects/my-project/locations/us-central1/jobs/my-job/executions/my-execution\")
  (gcp.run.executions/delete-execution-async {:name \"projects/my-project/locations/us-central1/jobs/my-job/executions/my-execution\" :validateOnly true})

Arities:
  1 arg:
    (gcp.run.executions/delete-execution-async <cmd>)
    (gcp.run.executions/delete-execution-async <request>)
    (gcp.run.executions/delete-execution-async <name>)
  2 args:
    (gcp.run.executions/delete-execution-async <client> <request>)
    (gcp.run.executions/delete-execution-async <client> <name>)

Parameters:
  <client>  :gcp.run.executions.core/client — A ExecutionsClient instance, ExecutionsSettings map/instance, or nil for the default client.
  <cmd>     :gcp.run.executions.core/DeleteExecutionAsync — {:client :gcp.run.executions.core/client (opt), :op {:= :gcp.run.executions.core/DeleteExecutionAsync} (opt), :request :gcp.run.v2/DeleteExecutionRequest (req)}
  <name>    :string
  <request> :gcp.run.v2/DeleteExecutionRequest — Request message for deleting an Execution.

Returns:
  wrapped OperationFuture (@fut -> :gcp.run.v2/Execution; g/operation-metadata -> :gcp.run.v2/Execution).

Examples:
  (comment
      ;; Delete an execution asynchronously by resource name string
      (gcp.run.executions/delete-execution-async \"projects/my-project/locations/us-central1/jobs/my-job/executions/my-execution\"))
  (comment
      ;; Delete an execution asynchronously with request map and explicit client settings
      (gcp.run.executions/delete-execution-async
        {:endpoint \"run.googleapis.com:443\"}
        {:name \"projects/my-project/locations/us-central1/jobs/my-job/executions/my-execution\"
         :validateOnly false}))

See Also:
  Validate:     (gcp.run.executions/discover :validate 'delete-execution-async [...])
  Schemas:      (gcp.run.executions/discover :schema :gcp.run.executions.core/DeleteExecutionAsync {:depth 2})
                (gcp.run.executions/discover :schema :gcp.run.executions.core/client {:depth 2})
                (gcp.run.executions/discover :schema :gcp.run.v2/DeleteExecutionRequest {:depth 2})
                (gcp.run.executions/discover :schema :gcp.run.v2/Execution {:depth 2})
                (gcp.global/get-schema :gcp.run.executions.core/DeleteExecutionAsync)
                (gcp.global/explain :gcp.run.executions.core/DeleteExecutionAsync <args>)
  Docs:         https://docs.cloud.google.com/java/docs/long-running-operations
                https://docs.cloud.google.com/java/docs/reference/gax/latest/com.google.api.gax.longrunning.OperationFuture
                https://docs.cloud.google.com/java/docs/reference/gax/latest/com.google.api.gax.rpc.ApiException
                https://docs.cloud.google.com/java/docs/setup#configure_endpoints_for_the_client_library"
  {:gcp/cmd :gcp.run.executions.core/DeleteExecutionAsync}
  ([cmd]
   (g/check-return! (:returns core/DeleteExecutionAsync-command)
                    (core/execute! (core/->DeleteExecutionAsync [cmd]))))
  ([client request]
   (g/check-return! (:returns core/DeleteExecutionAsync-command)
                    (core/execute! (core/->DeleteExecutionAsync [client request])))))

(defn get-execution
  "Gets information about an execution.

Semantics: Sync/Blocking · Read-only

Preferred:
  (gcp.run.executions/get-execution \"projects/my-project/locations/us-central1/jobs/my-job/executions/my-execution\")
  (gcp.run.executions/get-execution nil {:name \"projects/my-project/locations/us-central1/jobs/my-job/executions/my-execution\"})

Arities:
  1 arg:
    (gcp.run.executions/get-execution <cmd>)
    (gcp.run.executions/get-execution <request>)
    (gcp.run.executions/get-execution <name>)
  2 args:
    (gcp.run.executions/get-execution <client> <request>)
    (gcp.run.executions/get-execution <client> <name>)

Parameters:
  <client>  :gcp.run.executions.core/client — A ExecutionsClient instance, ExecutionsSettings map/instance, or nil for the default client.
  <cmd>     :gcp.run.executions.core/GetExecution — {:client :gcp.run.executions.core/client (opt), :op {:= :gcp.run.executions.core/GetExecution} (opt), :request :gcp.run.v2/GetExecutionRequest (req)}
  <name>    :string
  <request> :gcp.run.v2/GetExecutionRequest — Request message for obtaining a Execution by its full name.

Returns:
  :gcp.run.v2/Execution.

Examples:
  ;; Get an execution by its full resource name
  (gcp.run.executions/get-execution \"projects/my-project/locations/us-central1/jobs/my-job/executions/my-execution\")

See Also:
  Validate:     (gcp.run.executions/discover :validate 'get-execution [...])
  Schemas:      (gcp.run.executions/discover :schema :gcp.run.executions.core/GetExecution {:depth 2})
                (gcp.run.executions/discover :schema :gcp.run.executions.core/client {:depth 2})
                (gcp.run.executions/discover :schema :gcp.run.v2/Execution {:depth 2})
                (gcp.run.executions/discover :schema :gcp.run.v2/GetExecutionRequest {:depth 2})
                (gcp.global/get-schema :gcp.run.executions.core/GetExecution)
                (gcp.global/explain :gcp.run.executions.core/GetExecution <args>)
  Docs:         https://docs.cloud.google.com/java/docs/setup#configure_endpoints_for_the_client_library"
  {:gcp/cmd :gcp.run.executions.core/GetExecution}
  ([cmd]
   (g/check-return! (:returns core/GetExecution-command)
                    (core/execute! (core/->GetExecution [cmd]))))
  ([client request]
   (g/check-return! (:returns core/GetExecution-command)
                    (core/execute! (core/->GetExecution [client request])))))

(defn list-executions
  "Lists Executions from a Job, sorted by descending creation time.

Semantics: Lazy seq · Read-only

Preferred:
  (gcp.run.executions/list-executions \"projects/my-project/locations/us-central1/jobs/my-job\")
  (gcp.run.executions/list-executions nil {:parent \"projects/my-project/locations/us-central1/jobs/my-job\" :pageSize 50})

Pitfalls:
  - Returns a lazy sequence that performs network calls as pages are consumed; underlying client errors will surface during iteration.

Arities:
  1 arg:
    (gcp.run.executions/list-executions <cmd>)
    (gcp.run.executions/list-executions <request>)
    (gcp.run.executions/list-executions <parent>)
  2 args:
    (gcp.run.executions/list-executions <client> <request>)
    (gcp.run.executions/list-executions <client> <parent>)

Parameters:
  <client>  :gcp.run.executions.core/client — A ExecutionsClient instance, ExecutionsSettings map/instance, or nil for the default client.
  <cmd>     :gcp.run.executions.core/ListExecutions — {:client :gcp.run.executions.core/client (opt), :op {:= :gcp.run.executions.core/ListExecutions} (opt), :request :gcp.run.v2/ListExecutionsRequest (req)}
  <parent>  :string
  <request> :gcp.run.v2/ListExecutionsRequest — Request message for retrieving a list of Executions.

Returns:
  lazy-seq of :gcp.run.v2/Execution.

Examples:
  ;; List executions for a specific Cloud Run Job
  (gcp.run.executions/list-executions \"projects/my-project/locations/us-central1/jobs/my-job\")
  ;; List executions with pagination parameters and explicit client options
  (gcp.run.executions/list-executions nil {:parent \"projects/my-project/locations/us-central1/jobs/my-job\" :pageSize 10 :showDeleted true})

See Also:
  Validate:     (gcp.run.executions/discover :validate 'list-executions [...])
  Schemas:      (gcp.run.executions/discover :schema :gcp.run.executions.core/ListExecutions {:depth 2})
                (gcp.run.executions/discover :schema :gcp.run.executions.core/client {:depth 2})
                (gcp.run.executions/discover :schema :gcp.run.v2/Execution {:depth 2})
                (gcp.run.executions/discover :schema :gcp.run.v2/ListExecutionsRequest {:depth 2})
                (gcp.global/get-schema :gcp.run.executions.core/ListExecutions)
                (gcp.global/explain :gcp.run.executions.core/ListExecutions <args>)
  Docs:         https://docs.cloud.google.com/java/docs/setup#configure_endpoints_for_the_client_library"
  {:gcp/cmd :gcp.run.executions.core/ListExecutions}
  ([cmd]
   (g/check-return! (:returns core/ListExecutions-command)
                    (core/execute! (core/->ListExecutions [cmd]))))
  ([client request]
   (g/check-return! (:returns core/ListExecutions-command)
                    (core/execute! (core/->ListExecutions [client request])))))
