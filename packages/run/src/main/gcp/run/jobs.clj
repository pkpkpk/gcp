;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.run.jobs
  {:gcp.dev/facade-hash "19fee5e4-72c5-51c4-9a46-c7ee2a51ffc8"}
  (:require
   [gcp.run.jobs.core :as core]
   [gcp.global :as g]
   [gcp.global.discovery :as discovery]
   [gcp.global.manifest :as manifest]))

(def client core/client)

(defn discover
  "Unified discovery & validation entry point for gcp.run.jobs."
  ([] (discovery/discover 'gcp.run.jobs))
  ([action & args] (apply discovery/discover 'gcp.run.jobs action args)))

(defn build-info
  "Returns build and SDK version metadata for gcp.run.jobs."
  []
  (manifest/build-info 'gcp.run.jobs))

#!----------------------------------------------------------------------------------------------------------------------
#! IAM-POLICY

(defn get-iam-policy
  "Gets the IAM Access Control policy currently in effect for the given Cloud Run job.

Semantics: Sync/Blocking · Read-only · Admin/IAM

Preferred:
  (gcp.run.jobs/get-iam-policy \"projects/my-project/locations/us-central1/jobs/my-job\")
  (gcp.run.jobs/get-iam-policy {:resource \"projects/my-project/locations/us-central1/jobs/my-job\"})

Arities:
  1 arg:
    (gcp.run.jobs/get-iam-policy <cmd>)
    (gcp.run.jobs/get-iam-policy <request>)
    (gcp.run.jobs/get-iam-policy <resource>)
  2 args:
    (gcp.run.jobs/get-iam-policy <client> <request>)
    (gcp.run.jobs/get-iam-policy <client> <resource>)

Parameters:
  <client>   :gcp.run.jobs.core/client — A JobsClient instance, JobsSettings map/instance, or nil for the default client.
  <cmd>      :gcp.run.jobs.core/GetIamPolicy — {:client :gcp.run.jobs.core/client (opt), :op {:= :gcp.run.jobs.core/GetIamPolicy} (opt), :request :gcp.foreign.com.google.iam.v1/GetIamPolicyRequest (req)}
  <request>  :gcp.foreign.com.google.iam.v1/GetIamPolicyRequest
  <resource> :string

Returns:
  :gcp.foreign.com.google.iam.v1/Policy.

Examples:
  ;; Get IAM policy for a job by resource name
  (gcp.run.jobs/get-iam-policy \"projects/my-project/locations/us-central1/jobs/my-job\")

See Also:
  Validate:     (gcp.run.jobs/discover :validate 'get-iam-policy [...])
  Schemas:      (gcp.run.jobs/discover :schema :gcp.foreign.com.google.iam.v1/GetIamPolicyRequest {:depth 2})
                (gcp.run.jobs/discover :schema :gcp.foreign.com.google.iam.v1/Policy {:depth 2})
                (gcp.run.jobs/discover :schema :gcp.run.jobs.core/GetIamPolicy {:depth 2})
                (gcp.run.jobs/discover :schema :gcp.run.jobs.core/client {:depth 2})
                (gcp.global/get-schema :gcp.run.jobs.core/GetIamPolicy)
                (gcp.global/explain :gcp.run.jobs.core/GetIamPolicy <args>)
  Docs:         https://docs.cloud.google.com/java/docs/setup#configure_endpoints_for_the_client_library"
  {:gcp/cmd :gcp.run.jobs.core/GetIamPolicy}
  ([cmd]
   (g/check-return! (:returns core/GetIamPolicy-command)
                    (core/execute! (core/->GetIamPolicy [cmd]))))
  ([client request]
   (g/check-return! (:returns core/GetIamPolicy-command)
                    (core/execute! (core/->GetIamPolicy [client request])))))

(defn set-iam-policy
  "Sets the IAM access control policy for the specified Cloud Run job, completely overwriting any existing policy.

Semantics: Sync/Blocking · Update/Mutate · Admin/IAM

Preferred:
  (gcp.run.jobs/set-iam-policy {:resource \"projects/my-project/locations/us-central1/jobs/my-job\", :policy {:version 1, :etag \"\", :bindings [{:role \"roles/run.invoker\", :members [\"user:alice@example.com\"]}]}})

Pitfalls:
  - Destructive operation: completely overwrites the existing IAM policy rather than merging bindings.
  - Requires proper IAM permissions (such as run.jobs.setIamPolicy) on the target job resource.

Arities:
  1 arg:
    (gcp.run.jobs/set-iam-policy <cmd>)
    (gcp.run.jobs/set-iam-policy <request>)
  2 args:
    (gcp.run.jobs/set-iam-policy <client> <request>)

Parameters:
  <client>  :gcp.run.jobs.core/client — A JobsClient instance, JobsSettings map/instance, or nil for the default client.
  <cmd>     :gcp.run.jobs.core/SetIamPolicy — {:client :gcp.run.jobs.core/client (opt), :op {:= :gcp.run.jobs.core/SetIamPolicy} (opt), :request :gcp.foreign.com.google.iam.v1/SetIamPolicyRequest (req)}
  <request> :gcp.foreign.com.google.iam.v1/SetIamPolicyRequest

Returns:
  :gcp.foreign.com.google.iam.v1/Policy.

Examples:
  ;; Set IAM policy for a Cloud Run job
  (gcp.run.jobs/set-iam-policy {:resource \"projects/my-project/locations/us-central1/jobs/my-job\", :policy {:version 1, :etag \"\", :bindings [{:role \"roles/run.invoker\", :members [\"user:alice@example.com\"]}]}})

See Also:
  Validate:     (gcp.run.jobs/discover :validate 'set-iam-policy [...])
  Schemas:      (gcp.run.jobs/discover :schema :gcp.foreign.com.google.iam.v1/Policy {:depth 2})
                (gcp.run.jobs/discover :schema :gcp.foreign.com.google.iam.v1/SetIamPolicyRequest {:depth 2})
                (gcp.run.jobs/discover :schema :gcp.run.jobs.core/SetIamPolicy {:depth 2})
                (gcp.run.jobs/discover :schema :gcp.run.jobs.core/client {:depth 2})
                (gcp.global/get-schema :gcp.run.jobs.core/SetIamPolicy)
                (gcp.global/explain :gcp.run.jobs.core/SetIamPolicy <args>)
  Docs:         https://docs.cloud.google.com/java/docs/setup#configure_endpoints_for_the_client_library"
  {:gcp/cmd :gcp.run.jobs.core/SetIamPolicy}
  ([cmd]
   (g/check-return! (:returns core/SetIamPolicy-command)
                    (core/execute! (core/->SetIamPolicy [cmd]))))
  ([client request]
   (g/check-return! (:returns core/SetIamPolicy-command)
                    (core/execute! (core/->SetIamPolicy [client request])))))

(defn test-iam-permissions
  "Tests permissions that the caller has on a Cloud Run Job or resource.

Semantics: Sync/Blocking · Read-only · Admin/IAM

Preferred:
  (gcp.run.jobs/test-iam-permissions {:resource \"projects/my-project/locations/us-central1/jobs/my-job\" :permissions [\"run.jobs.get\" \"run.jobs.delete\"]})
  (gcp.run.jobs/test-iam-permissions nil {:resource \"projects/my-project/locations/us-central1/jobs/my-job\" :permissions [\"run.jobs.get\" \"run.jobs.delete\"]})

Arities:
  1 arg:
    (gcp.run.jobs/test-iam-permissions <cmd>)
    (gcp.run.jobs/test-iam-permissions <request>)
  2 args:
    (gcp.run.jobs/test-iam-permissions <client> <request>)

Parameters:
  <client>  :gcp.run.jobs.core/client — A JobsClient instance, JobsSettings map/instance, or nil for the default client.
  <cmd>     :gcp.run.jobs.core/TestIamPermissions — {:client :gcp.run.jobs.core/client (opt), :op {:= :gcp.run.jobs.core/TestIamPermissions} (opt), :request :gcp.foreign.com.google.iam.v1/TestIamPermissionsRequest (req)}
  <request> :gcp.foreign.com.google.iam.v1/TestIamPermissionsRequest

Returns:
  :gcp.foreign.com.google.iam.v1/TestIamPermissionsResponse.

Examples:
  ;; Test IAM permissions on a Cloud Run job
  (gcp.run.jobs/test-iam-permissions {:resource \"projects/my-project/locations/us-central1/jobs/my-job\"
                                       :permissions [\"run.jobs.get\" \"run.jobs.delete\"]})
  ;; => {:permissions [\"run.jobs.get\"]}

See Also:
  Validate:     (gcp.run.jobs/discover :validate 'test-iam-permissions [...])
  Schemas:      (gcp.run.jobs/discover :schema :gcp.foreign.com.google.iam.v1/TestIamPermissionsRequest {:depth 2})
                (gcp.run.jobs/discover :schema :gcp.foreign.com.google.iam.v1/TestIamPermissionsResponse {:depth 2})
                (gcp.run.jobs/discover :schema :gcp.run.jobs.core/TestIamPermissions {:depth 2})
                (gcp.run.jobs/discover :schema :gcp.run.jobs.core/client {:depth 2})
                (gcp.global/get-schema :gcp.run.jobs.core/TestIamPermissions)
                (gcp.global/explain :gcp.run.jobs.core/TestIamPermissions <args>)
  Docs:         https://docs.cloud.google.com/java/docs/setup#configure_endpoints_for_the_client_library"
  {:gcp/cmd :gcp.run.jobs.core/TestIamPermissions}
  ([cmd]
   (g/check-return! (:returns core/TestIamPermissions-command)
                    (core/execute! (core/->TestIamPermissions [cmd]))))
  ([client request]
   (g/check-return! (:returns core/TestIamPermissions-command)
                    (core/execute! (core/->TestIamPermissions [client request])))))

#!----------------------------------------------------------------------------------------------------------------------
#! JOBS

(defn create-job-async
  "Asynchronously creates a new Cloud Run Job in the specified parent location, returning a wrapped OperationFuture that yields the created job as EDN on @fut.

Semantics: Async · Create/Write

Pitfalls:
  - Cancelling local polling via `cancel(boolean)` does not cancel the server-side job creation operation.
  - Returns a wrapped OperationFuture; dereference with @fut or (deref fut timeout-ms ::timeout) to await completion as EDN (use gcp.global/operation-metadata for progress metadata; unwrap ExecutionException with ex-cause).

Arities:
  1 arg:
    (gcp.run.jobs/create-job-async <cmd>)
    (gcp.run.jobs/create-job-async <request>)
  2 args:
    (gcp.run.jobs/create-job-async <client> <request>)

Parameters:
  <client>  :gcp.run.jobs.core/client — A JobsClient instance, JobsSettings map/instance, or nil for the default client.
  <cmd>     :gcp.run.jobs.core/CreateJobAsync — {:client :gcp.run.jobs.core/client (opt), :op {:= :gcp.run.jobs.core/CreateJobAsync} (opt), :request :gcp.run.v2/CreateJobRequest (req)}
  <request> :gcp.run.v2/CreateJobRequest — Request message for creating a Job.

Returns:
  wrapped OperationFuture (@fut -> :gcp.run.v2/Job; g/operation-metadata -> :gcp.run.v2/Job).

Examples:
  ;; Asynchronously create a Cloud Run job and dereference the wrapped OperationFuture
  @(gcp.run.jobs/create-job-async
     {:parent \"projects/my-project/locations/us-central1\"
      :jobId \"my-job\"
      :job {:template {:template {:containers [{:image \"us-docker.pkg.dev/cloudrun/container/hello:latest\"}]}}}})
  ;; => EDN Job map

See Also:
  Validate:     (gcp.run.jobs/discover :validate 'create-job-async [...])
  Schemas:      (gcp.run.jobs/discover :schema :gcp.run.jobs.core/CreateJobAsync {:depth 2})
                (gcp.run.jobs/discover :schema :gcp.run.jobs.core/client {:depth 2})
                (gcp.run.jobs/discover :schema :gcp.run.v2/CreateJobRequest {:depth 2})
                (gcp.run.jobs/discover :schema :gcp.run.v2/Job {:depth 2})
                (gcp.global/get-schema :gcp.run.jobs.core/CreateJobAsync)
                (gcp.global/explain :gcp.run.jobs.core/CreateJobAsync <args>)
  Docs:         https://docs.cloud.google.com/java/docs/long-running-operations
                https://docs.cloud.google.com/java/docs/reference/gax/latest/com.google.api.gax.longrunning.OperationFuture
                https://docs.cloud.google.com/java/docs/reference/gax/latest/com.google.api.gax.rpc.ApiException
                https://docs.cloud.google.com/java/docs/setup#configure_endpoints_for_the_client_library"
  {:gcp/cmd :gcp.run.jobs.core/CreateJobAsync}
  ([cmd]
   (g/check-return! (:returns core/CreateJobAsync-command)
                    (core/execute! (core/->CreateJobAsync [cmd]))))
  ([client request]
   (g/check-return! (:returns core/CreateJobAsync-command)
                    (core/execute! (core/->CreateJobAsync [client request])))))

(defn delete-job-async
  "Deletes a Job asynchronously, returning a wrapped OperationFuture that yields the deleted job as EDN on @fut.

Semantics: Async · Destructive

Preferred:
  (gcp.run.jobs/delete-job-async \"projects/my-project/locations/us-central1/jobs/my-job\")
  (gcp.run.jobs/delete-job-async {:request {:name \"projects/my-project/locations/us-central1/jobs/my-job\"}})

Arities:
  1 arg:
    (gcp.run.jobs/delete-job-async <cmd>)
    (gcp.run.jobs/delete-job-async <request>)
    (gcp.run.jobs/delete-job-async <name>)
  2 args:
    (gcp.run.jobs/delete-job-async <client> <request>)
    (gcp.run.jobs/delete-job-async <client> <name>)

Parameters:
  <client>  :gcp.run.jobs.core/client — A JobsClient instance, JobsSettings map/instance, or nil for the default client.
  <cmd>     :gcp.run.jobs.core/DeleteJobAsync — {:client :gcp.run.jobs.core/client (opt), :op {:= :gcp.run.jobs.core/DeleteJobAsync} (opt), :request :gcp.run.v2/DeleteJobRequest (req)}
  <name>    :string
  <request> :gcp.run.v2/DeleteJobRequest — Request message to delete a Job by its full name.

Returns:
  wrapped OperationFuture (@fut -> :gcp.run.v2/Job; g/operation-metadata -> :gcp.run.v2/Job).

Examples:
  ;; Delete a Job asynchronously by its full name
  (gcp.run.jobs/delete-job-async \"projects/my-project/locations/us-central1/jobs/my-job\")
  ;; Delete a Job with validation only enabled
  (gcp.run.jobs/delete-job-async {:request {:name \"projects/my-project/locations/us-central1/jobs/my-job\" :validateOnly true}})

See Also:
  Validate:     (gcp.run.jobs/discover :validate 'delete-job-async [...])
  Schemas:      (gcp.run.jobs/discover :schema :gcp.run.jobs.core/DeleteJobAsync {:depth 2})
                (gcp.run.jobs/discover :schema :gcp.run.jobs.core/client {:depth 2})
                (gcp.run.jobs/discover :schema :gcp.run.v2/DeleteJobRequest {:depth 2})
                (gcp.run.jobs/discover :schema :gcp.run.v2/Job {:depth 2})
                (gcp.global/get-schema :gcp.run.jobs.core/DeleteJobAsync)
                (gcp.global/explain :gcp.run.jobs.core/DeleteJobAsync <args>)
  Docs:         https://docs.cloud.google.com/java/docs/long-running-operations
                https://docs.cloud.google.com/java/docs/reference/gax/latest/com.google.api.gax.longrunning.OperationFuture
                https://docs.cloud.google.com/java/docs/reference/gax/latest/com.google.api.gax.rpc.ApiException
                https://docs.cloud.google.com/java/docs/setup#configure_endpoints_for_the_client_library"
  {:gcp/cmd :gcp.run.jobs.core/DeleteJobAsync}
  ([cmd]
   (g/check-return! (:returns core/DeleteJobAsync-command)
                    (core/execute! (core/->DeleteJobAsync [cmd]))))
  ([client request]
   (g/check-return! (:returns core/DeleteJobAsync-command)
                    (core/execute! (core/->DeleteJobAsync [client request])))))

(defn get-job
  "Gets information about a Job.

Semantics: Sync/Blocking · Read-only

Preferred:
  (gcp.run.jobs/get-job \"projects/my-project/locations/us-central1/jobs/my-job\")
  (gcp.run.jobs/get-job {:name \"projects/my-project/locations/us-central1/jobs/my-job\"})

Arities:
  1 arg:
    (gcp.run.jobs/get-job <cmd>)
    (gcp.run.jobs/get-job <request>)
    (gcp.run.jobs/get-job <name>)
  2 args:
    (gcp.run.jobs/get-job <client> <request>)
    (gcp.run.jobs/get-job <client> <name>)

Parameters:
  <client>  :gcp.run.jobs.core/client — A JobsClient instance, JobsSettings map/instance, or nil for the default client.
  <cmd>     :gcp.run.jobs.core/GetJob — {:client :gcp.run.jobs.core/client (opt), :op {:= :gcp.run.jobs.core/GetJob} (opt), :request :gcp.run.v2/GetJobRequest (req)}
  <name>    :string
  <request> :gcp.run.v2/GetJobRequest — Request message for obtaining a Job by its full name.

Returns:
  :gcp.run.v2/Job.

Examples:
  ;; Get a Cloud Run job by its full resource name
  (gcp.run.jobs/get-job \"projects/my-project/locations/us-central1/jobs/my-job\")

See Also:
  Validate:     (gcp.run.jobs/discover :validate 'get-job [...])
  Schemas:      (gcp.run.jobs/discover :schema :gcp.run.jobs.core/GetJob {:depth 2})
                (gcp.run.jobs/discover :schema :gcp.run.jobs.core/client {:depth 2})
                (gcp.run.jobs/discover :schema :gcp.run.v2/GetJobRequest {:depth 2})
                (gcp.run.jobs/discover :schema :gcp.run.v2/Job {:depth 2})
                (gcp.global/get-schema :gcp.run.jobs.core/GetJob)
                (gcp.global/explain :gcp.run.jobs.core/GetJob <args>)
  Docs:         https://docs.cloud.google.com/java/docs/setup#configure_endpoints_for_the_client_library"
  {:gcp/cmd :gcp.run.jobs.core/GetJob}
  ([cmd]
   (g/check-return! (:returns core/GetJob-command)
                    (core/execute! (core/->GetJob [cmd]))))
  ([client request]
   (g/check-return! (:returns core/GetJob-command)
                    (core/execute! (core/->GetJob [client request])))))

(defn list-jobs
  "Lists Jobs. Results are sorted by creation time, descending.

Semantics: Lazy seq · Read-only

Preferred:
  (gcp.run.jobs/list-jobs \"projects/my-project/locations/us-central1\")
  (gcp.run.jobs/list-jobs {:parent \"projects/my-project/locations/us-central1\" :pageSize 50})

Arities:
  1 arg:
    (gcp.run.jobs/list-jobs <cmd>)
    (gcp.run.jobs/list-jobs <request>)
    (gcp.run.jobs/list-jobs <parent>)
  2 args:
    (gcp.run.jobs/list-jobs <client> <request>)
    (gcp.run.jobs/list-jobs <client> <parent>)

Parameters:
  <client>  :gcp.run.jobs.core/client — A JobsClient instance, JobsSettings map/instance, or nil for the default client.
  <cmd>     :gcp.run.jobs.core/ListJobs — {:client :gcp.run.jobs.core/client (opt), :op {:= :gcp.run.jobs.core/ListJobs} (opt), :request :gcp.run.v2/ListJobsRequest (req)}
  <parent>  :string
  <request> :gcp.run.v2/ListJobsRequest — Request message for retrieving a list of Jobs.

Returns:
  lazy-seq of :gcp.run.v2/Job.

Examples:
  ;; List jobs in a given location
  (gcp.run.jobs/list-jobs \"projects/my-project/locations/us-central1\")
  ;; List jobs with a request map
  (gcp.run.jobs/list-jobs {:parent \"projects/my-project/locations/us-central1\" :pageSize 10 :showDeleted true})

See Also:
  Validate:     (gcp.run.jobs/discover :validate 'list-jobs [...])
  Schemas:      (gcp.run.jobs/discover :schema :gcp.run.jobs.core/ListJobs {:depth 2})
                (gcp.run.jobs/discover :schema :gcp.run.jobs.core/client {:depth 2})
                (gcp.run.jobs/discover :schema :gcp.run.v2/Job {:depth 2})
                (gcp.run.jobs/discover :schema :gcp.run.v2/ListJobsRequest {:depth 2})
                (gcp.global/get-schema :gcp.run.jobs.core/ListJobs)
                (gcp.global/explain :gcp.run.jobs.core/ListJobs <args>)
  Docs:         https://docs.cloud.google.com/java/docs/setup#configure_endpoints_for_the_client_library"
  {:gcp/cmd :gcp.run.jobs.core/ListJobs}
  ([cmd]
   (g/check-return! (:returns core/ListJobs-command)
                    (core/execute! (core/->ListJobs [cmd]))))
  ([client request]
   (g/check-return! (:returns core/ListJobs-command)
                    (core/execute! (core/->ListJobs [client request])))))

(defn run-job-async
  "Triggers creation of a new Execution of a Job asynchronously, returning a wrapped OperationFuture that yields the execution as EDN on @fut.

Semantics: Async · Update/Mutate

Preferred:
  (gcp.run.jobs/run-job-async \"projects/my-project/locations/us-central1/jobs/my-job\")
  (gcp.run.jobs/run-job-async {:name \"projects/my-project/locations/us-central1/jobs/my-job\"})

Pitfalls:
  - The name parameter must be the fully qualified job name: projects/{project}/locations/{location}/jobs/{job}.
  - Returns a wrapped OperationFuture; dereference with @fut or (deref fut timeout-ms ::timeout) to await completion as EDN (use gcp.global/operation-metadata for progress metadata; unwrap ExecutionException with ex-cause).

Arities:
  1 arg:
    (gcp.run.jobs/run-job-async <cmd>)
    (gcp.run.jobs/run-job-async <request>)
    (gcp.run.jobs/run-job-async <name>)
  2 args:
    (gcp.run.jobs/run-job-async <client> <request>)
    (gcp.run.jobs/run-job-async <client> <name>)

Parameters:
  <client>  :gcp.run.jobs.core/client — A JobsClient instance, JobsSettings map/instance, or nil for the default client.
  <cmd>     :gcp.run.jobs.core/RunJobAsync — {:client :gcp.run.jobs.core/client (opt), :op {:= :gcp.run.jobs.core/RunJobAsync} (opt), :request :gcp.run.v2/RunJobRequest (req)}
  <name>    :string
  <request> :gcp.run.v2/RunJobRequest — Request message to create a new Execution of a Job.

Returns:
  wrapped OperationFuture (@fut -> :gcp.run.v2/Execution; g/operation-metadata -> :gcp.run.v2/Execution).

Examples:
  ;; Run a job asynchronously by its resource name
  (gcp.run.jobs/run-job-async \"projects/my-project/locations/us-central1/jobs/my-job\")
  ;; Run a job with a request map including overrides
  (gcp.run.jobs/run-job-async {:name \"projects/my-project/locations/us-central1/jobs/my-job\" :validateOnly true})

See Also:
  Validate:     (gcp.run.jobs/discover :validate 'run-job-async [...])
  Schemas:      (gcp.run.jobs/discover :schema :gcp.run.jobs.core/RunJobAsync {:depth 2})
                (gcp.run.jobs/discover :schema :gcp.run.jobs.core/client {:depth 2})
                (gcp.run.jobs/discover :schema :gcp.run.v2/Execution {:depth 2})
                (gcp.run.jobs/discover :schema :gcp.run.v2/RunJobRequest {:depth 2})
                (gcp.global/get-schema :gcp.run.jobs.core/RunJobAsync)
                (gcp.global/explain :gcp.run.jobs.core/RunJobAsync <args>)
  Docs:         https://docs.cloud.google.com/java/docs/long-running-operations
                https://docs.cloud.google.com/java/docs/reference/gax/latest/com.google.api.gax.longrunning.OperationFuture
                https://docs.cloud.google.com/java/docs/reference/gax/latest/com.google.api.gax.rpc.ApiException
                https://docs.cloud.google.com/java/docs/setup#configure_endpoints_for_the_client_library"
  {:gcp/cmd :gcp.run.jobs.core/RunJobAsync}
  ([cmd]
   (g/check-return! (:returns core/RunJobAsync-command)
                    (core/execute! (core/->RunJobAsync [cmd]))))
  ([client request]
   (g/check-return! (:returns core/RunJobAsync-command)
                    (core/execute! (core/->RunJobAsync [client request])))))

(defn update-job-async
  "Asynchronously updates a Cloud Run Job, returning a wrapped OperationFuture that yields the updated job as EDN on @fut.

Semantics: Async · Update/Mutate

Preferred:
  (gcp.run.jobs/update-job-async {:request {:job {:name \"projects/my-project/locations/us-central1/jobs/my-job\" :template {:template {:containers [{:image \"us-docker.pkg.dev/cloudrun/container/job:1.0\"}]}}}}})
  (gcp.run.jobs/update-job-async nil {:job {:name \"projects/my-project/locations/us-central1/jobs/my-job\" :template {:template {:containers [{:image \"us-docker.pkg.dev/cloudrun/container/job:1.0\"}]}}}})

Pitfalls:
  - The :job map requires a nested :template specification (ExecutionTemplate).
  - Use camelCase EDN map keys such as :allowMissing and :validateOnly.
  - Returns a wrapped OperationFuture; dereference with @fut or (deref fut timeout-ms ::timeout) to await completion as EDN (use gcp.global/operation-metadata for progress metadata; unwrap ExecutionException with ex-cause).

Arities:
  1 arg:
    (gcp.run.jobs/update-job-async <cmd>)
    (gcp.run.jobs/update-job-async <request>)
  2 args:
    (gcp.run.jobs/update-job-async <client> <request>)

Parameters:
  <client>  :gcp.run.jobs.core/client — A JobsClient instance, JobsSettings map/instance, or nil for the default client.
  <cmd>     :gcp.run.jobs.core/UpdateJobAsync — {:client :gcp.run.jobs.core/client (opt), :op {:= :gcp.run.jobs.core/UpdateJobAsync} (opt), :request :gcp.run.v2/UpdateJobRequest (req)}
  <request> :gcp.run.v2/UpdateJobRequest — Request message for updating a Job.

Returns:
  wrapped OperationFuture (@fut -> :gcp.run.v2/Job; g/operation-metadata -> :gcp.run.v2/Job).

Examples:
  ;; Asynchronously update a Cloud Run Job with allowMissing enabled
  (gcp.run.jobs/update-job-async {:request {:allowMissing true :job {:name \"projects/my-project/locations/us-central1/jobs/my-job\" :template {:template {:containers [{:image \"us-docker.pkg.dev/cloudrun/container/job:1.0\"}]}}}}})

See Also:
  Validate:     (gcp.run.jobs/discover :validate 'update-job-async [...])
  Schemas:      (gcp.run.jobs/discover :schema :gcp.run.jobs.core/UpdateJobAsync {:depth 2})
                (gcp.run.jobs/discover :schema :gcp.run.jobs.core/client {:depth 2})
                (gcp.run.jobs/discover :schema :gcp.run.v2/Job {:depth 2})
                (gcp.run.jobs/discover :schema :gcp.run.v2/UpdateJobRequest {:depth 2})
                (gcp.global/get-schema :gcp.run.jobs.core/UpdateJobAsync)
                (gcp.global/explain :gcp.run.jobs.core/UpdateJobAsync <args>)
  Docs:         https://docs.cloud.google.com/java/docs/long-running-operations
                https://docs.cloud.google.com/java/docs/reference/gax/latest/com.google.api.gax.longrunning.OperationFuture
                https://docs.cloud.google.com/java/docs/reference/gax/latest/com.google.api.gax.rpc.ApiException
                https://docs.cloud.google.com/java/docs/setup#configure_endpoints_for_the_client_library"
  {:gcp/cmd :gcp.run.jobs.core/UpdateJobAsync}
  ([cmd]
   (g/check-return! (:returns core/UpdateJobAsync-command)
                    (core/execute! (core/->UpdateJobAsync [cmd]))))
  ([client request]
   (g/check-return! (:returns core/UpdateJobAsync-command)
                    (core/execute! (core/->UpdateJobAsync [client request])))))
