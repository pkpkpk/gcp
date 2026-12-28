;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.scheduler
  {:gcp.dev/facade-hash "23564c5b-486d-5c76-a355-53e43cda8790"}
  (:require
   [gcp.scheduler.core :as core]
   [gcp.global :as g]
   [gcp.global.discovery :as discovery]
   [gcp.global.manifest :as manifest]))

(def client core/client)

(defn discover
  "Unified discovery & validation entry point for gcp.scheduler."
  ([] (discovery/discover 'gcp.scheduler))
  ([action & args] (apply discovery/discover 'gcp.scheduler action args)))

(defn build-info
  "Returns build and SDK version metadata for gcp.scheduler."
  []
  (manifest/build-info 'gcp.scheduler))

#!----------------------------------------------------------------------------------------------------------------------
#! JOBS

(defn create-job
  "Creates a Cloud Scheduler job in the specified location.

Semantics: Sync/Blocking · Create/Write

Preferred:
  (gcp.scheduler/create-job {:parent \"projects/my-project/locations/us-central1\" :job {:name \"projects/my-project/locations/us-central1/jobs/my-job\"}})
  (gcp.scheduler/create-job nil {:parent \"projects/my-project/locations/us-central1\" :job {:name \"projects/my-project/locations/us-central1/jobs/my-job\"}})

Pitfalls:
  - Parent path must follow the format `projects/PROJECT_ID/locations/LOCATION_ID`.
  - If specified, the job name must be unique within the location; otherwise, Cloud Scheduler generates a random name.

Arities:
  1 arg:
    (gcp.scheduler/create-job <cmd>)
    (gcp.scheduler/create-job <request>)
  2 args:
    (gcp.scheduler/create-job <client> <request>)

Parameters:
  <client>  :gcp.scheduler.core/client — A CloudSchedulerClient instance, CloudSchedulerSettings map/instance, or nil for the default client.
  <cmd>     :gcp.scheduler.core/CreateJob — {:client :gcp.scheduler.core/client (opt), :op {:= :gcp.scheduler.core/CreateJob} (opt), :request :gcp.scheduler.v1/CreateJobRequest (req)}
  <request> :gcp.scheduler.v1/CreateJobRequest — Request message for [CreateJob][google.cloud.scheduler.v1.CloudScheduler.CreateJob].

Returns:
  :gcp.scheduler.v1/Job.

Examples:
  ;; Create a job in a given location with default client
  (gcp.scheduler/create-job {:parent \"projects/my-project/locations/us-central1\"
                             :job {:description \"Daily background task\"}})
  ;; Create a job using explicit client and target location
  (gcp.scheduler/create-job nil {:parent \"projects/my-project/locations/us-central1\"
                                 :job {:name \"projects/my-project/locations/us-central1/jobs/my-job\"}})

See Also:
  Validate:     (gcp.scheduler/discover :validate 'create-job [...])
  Schemas:      (gcp.scheduler/discover :schema :gcp.scheduler.core/CreateJob {:depth 2})
                (gcp.scheduler/discover :schema :gcp.scheduler.core/client {:depth 2})
                (gcp.scheduler/discover :schema :gcp.scheduler.v1/CreateJobRequest {:depth 2})
                (gcp.scheduler/discover :schema :gcp.scheduler.v1/Job {:depth 2})
                (gcp.global/get-schema :gcp.scheduler.core/CreateJob)
                (gcp.global/explain :gcp.scheduler.core/CreateJob <args>)
  Docs:         https://docs.cloud.google.com/java/docs/setup#configure_endpoints_for_the_client_library"
  {:gcp/cmd :gcp.scheduler.core/CreateJob}
  ([cmd]
   (g/check-return! (:returns core/CreateJob-command)
                    (core/execute! (core/->CreateJob [cmd]))))
  ([client request]
   (g/check-return! (:returns core/CreateJob-command)
                    (core/execute! (core/->CreateJob [client request])))))

(defn delete-job
  "Deletes a Cloud Scheduler job.

Semantics: Sync/Blocking · Destructive

Preferred:
  (gcp.scheduler/delete-job \"projects/my-project/locations/us-central1/jobs/my-job\")
  (gcp.scheduler/delete-job nil {:name \"projects/my-project/locations/us-central1/jobs/my-job\"})

Arities:
  1 arg:
    (gcp.scheduler/delete-job <cmd>)
    (gcp.scheduler/delete-job <request>)
    (gcp.scheduler/delete-job <name>)
  2 args:
    (gcp.scheduler/delete-job <client> <request>)
    (gcp.scheduler/delete-job <client> <name>)

Parameters:
  <client>  :gcp.scheduler.core/client — A CloudSchedulerClient instance, CloudSchedulerSettings map/instance, or nil for the default client.
  <cmd>     :gcp.scheduler.core/DeleteJob — {:client :gcp.scheduler.core/client (opt), :op {:= :gcp.scheduler.core/DeleteJob} (opt), :request :gcp.scheduler.v1/DeleteJobRequest (req)}
  <name>    :string
  <request> :gcp.scheduler.v1/DeleteJobRequest — Request message for deleting a job using [DeleteJob][google.cloud.scheduler.v1.CloudScheduler.DeleteJob].

Returns:
  nil.

Examples:
  ;; Delete a job by name
  (gcp.scheduler/delete-job \"projects/my-project/locations/us-central1/jobs/my-job\")

See Also:
  Validate:     (gcp.scheduler/discover :validate 'delete-job [...])
  Schemas:      (gcp.scheduler/discover :schema :gcp.scheduler.core/DeleteJob {:depth 2})
                (gcp.scheduler/discover :schema :gcp.scheduler.core/client {:depth 2})
                (gcp.scheduler/discover :schema :gcp.scheduler.v1/DeleteJobRequest {:depth 2})
                (gcp.global/get-schema :gcp.scheduler.core/DeleteJob)
                (gcp.global/explain :gcp.scheduler.core/DeleteJob <args>)
  Docs:         https://docs.cloud.google.com/java/docs/setup#configure_endpoints_for_the_client_library"
  {:gcp/cmd :gcp.scheduler.core/DeleteJob}
  ([cmd]
   (g/check-return! (:returns core/DeleteJob-command)
                    (core/execute! (core/->DeleteJob [cmd]))))
  ([client request]
   (g/check-return! (:returns core/DeleteJob-command)
                    (core/execute! (core/->DeleteJob [client request])))))

(defn get-job
  "Gets a Cloud Scheduler job by name.

Semantics: Sync/Blocking · Read-only

Preferred:
  (gcp.scheduler/get-job \"projects/my-project/locations/us-central1/jobs/my-job\")
  (gcp.scheduler/get-job {:name \"projects/my-project/locations/us-central1/jobs/my-job\"})

Arities:
  1 arg:
    (gcp.scheduler/get-job <cmd>)
    (gcp.scheduler/get-job <request>)
    (gcp.scheduler/get-job <name>)
  2 args:
    (gcp.scheduler/get-job <client> <request>)
    (gcp.scheduler/get-job <client> <name>)

Parameters:
  <client>  :gcp.scheduler.core/client — A CloudSchedulerClient instance, CloudSchedulerSettings map/instance, or nil for the default client.
  <cmd>     :gcp.scheduler.core/GetJob — {:client :gcp.scheduler.core/client (opt), :op {:= :gcp.scheduler.core/GetJob} (opt), :request :gcp.scheduler.v1/GetJobRequest (req)}
  <name>    :string
  <request> :gcp.scheduler.v1/GetJobRequest — Request message for [GetJob][google.cloud.scheduler.v1.CloudScheduler.GetJob].

Returns:
  :gcp.scheduler.v1/Job.

Examples:
  ;; Get a job by its resource name string
  (gcp.scheduler/get-job \"projects/my-project/locations/us-central1/jobs/my-job\")
  ;; Get a job using a request map
  (gcp.scheduler/get-job {:name \"projects/my-project/locations/us-central1/jobs/my-job\"})

See Also:
  Validate:     (gcp.scheduler/discover :validate 'get-job [...])
  Schemas:      (gcp.scheduler/discover :schema :gcp.scheduler.core/GetJob {:depth 2})
                (gcp.scheduler/discover :schema :gcp.scheduler.core/client {:depth 2})
                (gcp.scheduler/discover :schema :gcp.scheduler.v1/GetJobRequest {:depth 2})
                (gcp.scheduler/discover :schema :gcp.scheduler.v1/Job {:depth 2})
                (gcp.global/get-schema :gcp.scheduler.core/GetJob)
                (gcp.global/explain :gcp.scheduler.core/GetJob <args>)
  Docs:         https://docs.cloud.google.com/java/docs/setup#configure_endpoints_for_the_client_library"
  {:gcp/cmd :gcp.scheduler.core/GetJob}
  ([cmd]
   (g/check-return! (:returns core/GetJob-command)
                    (core/execute! (core/->GetJob [cmd]))))
  ([client request]
   (g/check-return! (:returns core/GetJob-command)
                    (core/execute! (core/->GetJob [client request])))))

(defn list-jobs
  "Lists jobs in a given location.

Semantics: Lazy seq · Read-only

Preferred:
  (gcp.scheduler/list-jobs \"projects/my-project/locations/us-central1\")
  (gcp.scheduler/list-jobs {:parent \"projects/my-project/locations/us-central1\" :pageSize 500})

Arities:
  1 arg:
    (gcp.scheduler/list-jobs <cmd>)
    (gcp.scheduler/list-jobs <request>)
    (gcp.scheduler/list-jobs <parent>)
  2 args:
    (gcp.scheduler/list-jobs <client> <request>)
    (gcp.scheduler/list-jobs <client> <parent>)

Parameters:
  <client>  :gcp.scheduler.core/client — A CloudSchedulerClient instance, CloudSchedulerSettings map/instance, or nil for the default client.
  <cmd>     :gcp.scheduler.core/ListJobs — {:client :gcp.scheduler.core/client (opt), :op {:= :gcp.scheduler.core/ListJobs} (opt), :request :gcp.scheduler.v1/ListJobsRequest (req)}
  <parent>  :string
  <request> :gcp.scheduler.v1/ListJobsRequest — Request message for listing jobs using [ListJobs][google.cloud.scheduler.v1.CloudScheduler.ListJobs].

Returns:
  lazy-seq of :gcp.scheduler.v1/Job.

Examples:
  ;; List jobs in a location
  (gcp.scheduler/list-jobs \"projects/my-project/locations/us-central1\")
  ;; List jobs with pagination options
  (gcp.scheduler/list-jobs {:parent \"projects/my-project/locations/us-central1\" :pageSize 500 :pageToken \"token\"})

See Also:
  Validate:     (gcp.scheduler/discover :validate 'list-jobs [...])
  Schemas:      (gcp.scheduler/discover :schema :gcp.scheduler.core/ListJobs {:depth 2})
                (gcp.scheduler/discover :schema :gcp.scheduler.core/client {:depth 2})
                (gcp.scheduler/discover :schema :gcp.scheduler.v1/Job {:depth 2})
                (gcp.scheduler/discover :schema :gcp.scheduler.v1/ListJobsRequest {:depth 2})
                (gcp.global/get-schema :gcp.scheduler.core/ListJobs)
                (gcp.global/explain :gcp.scheduler.core/ListJobs <args>)
  Docs:         https://docs.cloud.google.com/java/docs/setup#configure_endpoints_for_the_client_library"
  {:gcp/cmd :gcp.scheduler.core/ListJobs}
  ([cmd]
   (g/check-return! (:returns core/ListJobs-command)
                    (core/execute! (core/->ListJobs [cmd]))))
  ([client request]
   (g/check-return! (:returns core/ListJobs-command)
                    (core/execute! (core/->ListJobs [client request])))))

(defn pause-job
  "Pauses a Cloud Scheduler job, stopping execution until re-enabled via resume-job.

Semantics: Sync/Blocking · Update/Mutate

Preferred:
  (gcp.scheduler/pause-job \"projects/my-project/locations/my-location/jobs/my-job\")
  (gcp.scheduler/pause-job {:name \"projects/my-project/locations/my-location/jobs/my-job\"})

Arities:
  1 arg:
    (gcp.scheduler/pause-job <cmd>)
    (gcp.scheduler/pause-job <request>)
    (gcp.scheduler/pause-job <name>)
  2 args:
    (gcp.scheduler/pause-job <client> <request>)
    (gcp.scheduler/pause-job <client> <name>)

Parameters:
  <client>  :gcp.scheduler.core/client — A CloudSchedulerClient instance, CloudSchedulerSettings map/instance, or nil for the default client.
  <cmd>     :gcp.scheduler.core/PauseJob — {:client :gcp.scheduler.core/client (opt), :op {:= :gcp.scheduler.core/PauseJob} (opt), :request :gcp.scheduler.v1/PauseJobRequest (req)}
  <name>    :string
  <request> :gcp.scheduler.v1/PauseJobRequest — Request message for [PauseJob][google.cloud.scheduler.v1.CloudScheduler.PauseJob].

Returns:
  :gcp.scheduler.v1/Job.

Examples:
  ;; Pause a job by name
  (gcp.scheduler/pause-job \"projects/my-project/locations/us-central1/jobs/my-job\")
  ;; Pause a job using a request map
  (gcp.scheduler/pause-job {:name \"projects/my-project/locations/us-central1/jobs/my-job\"})

See Also:
  Validate:     (gcp.scheduler/discover :validate 'pause-job [...])
  Schemas:      (gcp.scheduler/discover :schema :gcp.scheduler.core/PauseJob {:depth 2})
                (gcp.scheduler/discover :schema :gcp.scheduler.core/client {:depth 2})
                (gcp.scheduler/discover :schema :gcp.scheduler.v1/Job {:depth 2})
                (gcp.scheduler/discover :schema :gcp.scheduler.v1/PauseJobRequest {:depth 2})
                (gcp.global/get-schema :gcp.scheduler.core/PauseJob)
                (gcp.global/explain :gcp.scheduler.core/PauseJob <args>)
  Docs:         https://docs.cloud.google.com/java/docs/setup#configure_endpoints_for_the_client_library"
  {:gcp/cmd :gcp.scheduler.core/PauseJob}
  ([cmd]
   (g/check-return! (:returns core/PauseJob-command)
                    (core/execute! (core/->PauseJob [cmd]))))
  ([client request]
   (g/check-return! (:returns core/PauseJob-command)
                    (core/execute! (core/->PauseJob [client request])))))

(defn resume-job
  "Resume a paused job, re-enabling its schedule.

Semantics: Sync/Blocking · Update/Mutate

Preferred:
  (gcp.scheduler/resume-job \"projects/my-project/locations/my-location/jobs/my-job\")
  (gcp.scheduler/resume-job {:name \"projects/my-project/locations/my-location/jobs/my-job\"})

Arities:
  1 arg:
    (gcp.scheduler/resume-job <cmd>)
    (gcp.scheduler/resume-job <request>)
    (gcp.scheduler/resume-job <name>)
  2 args:
    (gcp.scheduler/resume-job <client> <request>)
    (gcp.scheduler/resume-job <client> <name>)

Parameters:
  <client>  :gcp.scheduler.core/client — A CloudSchedulerClient instance, CloudSchedulerSettings map/instance, or nil for the default client.
  <cmd>     :gcp.scheduler.core/ResumeJob — {:client :gcp.scheduler.core/client (opt), :op {:= :gcp.scheduler.core/ResumeJob} (opt), :request :gcp.scheduler.v1/ResumeJobRequest (req)}
  <name>    :string
  <request> :gcp.scheduler.v1/ResumeJobRequest — Request message for [ResumeJob][google.cloud.scheduler.v1.CloudScheduler.ResumeJob].

Returns:
  :gcp.scheduler.v1/Job.

Examples:
  ;; Resume a job by its resource name
  (gcp.scheduler/resume-job \"projects/my-project/locations/my-location/jobs/my-job\")
  ;; Resume a job using a request map
  (gcp.scheduler/resume-job {:name \"projects/my-project/locations/my-location/jobs/my-job\"})

See Also:
  Validate:     (gcp.scheduler/discover :validate 'resume-job [...])
  Schemas:      (gcp.scheduler/discover :schema :gcp.scheduler.core/ResumeJob {:depth 2})
                (gcp.scheduler/discover :schema :gcp.scheduler.core/client {:depth 2})
                (gcp.scheduler/discover :schema :gcp.scheduler.v1/Job {:depth 2})
                (gcp.scheduler/discover :schema :gcp.scheduler.v1/ResumeJobRequest {:depth 2})
                (gcp.global/get-schema :gcp.scheduler.core/ResumeJob)
                (gcp.global/explain :gcp.scheduler.core/ResumeJob <args>)
  Docs:         https://docs.cloud.google.com/java/docs/setup#configure_endpoints_for_the_client_library"
  {:gcp/cmd :gcp.scheduler.core/ResumeJob}
  ([cmd]
   (g/check-return! (:returns core/ResumeJob-command)
                    (core/execute! (core/->ResumeJob [cmd]))))
  ([client request]
   (g/check-return! (:returns core/ResumeJob-command)
                    (core/execute! (core/->ResumeJob [client request])))))

(defn run-job
  "Forces a job to run now, dispatching it immediately even if already running.

Semantics: Sync/Blocking · Update/Mutate

Preferred:
  (gcp.scheduler/run-job \"projects/my-project/locations/my-location/jobs/my-job\")
  (gcp.scheduler/run-job nil {:name \"projects/my-project/locations/my-location/jobs/my-job\"})

Arities:
  1 arg:
    (gcp.scheduler/run-job <cmd>)
    (gcp.scheduler/run-job <request>)
    (gcp.scheduler/run-job <name>)
  2 args:
    (gcp.scheduler/run-job <client> <request>)
    (gcp.scheduler/run-job <client> <name>)

Parameters:
  <client>  :gcp.scheduler.core/client — A CloudSchedulerClient instance, CloudSchedulerSettings map/instance, or nil for the default client.
  <cmd>     :gcp.scheduler.core/RunJob — {:client :gcp.scheduler.core/client (opt), :op {:= :gcp.scheduler.core/RunJob} (opt), :request :gcp.scheduler.v1/RunJobRequest (req)}
  <name>    :string
  <request> :gcp.scheduler.v1/RunJobRequest — Request message for forcing a job to run now using [RunJob][google.cloud.scheduler.v1.CloudScheduler.RunJob].

Returns:
  :gcp.scheduler.v1/Job.

Examples:
  ;; Force a job to run by its resource name string
  (gcp.scheduler/run-job \"projects/my-project/locations/us-central1/jobs/my-job\")
  ;; Force a job to run using a request map
  (gcp.scheduler/run-job {:request {:name \"projects/my-project/locations/us-central1/jobs/my-job\"}})

See Also:
  Validate:     (gcp.scheduler/discover :validate 'run-job [...])
  Schemas:      (gcp.scheduler/discover :schema :gcp.scheduler.core/RunJob {:depth 2})
                (gcp.scheduler/discover :schema :gcp.scheduler.core/client {:depth 2})
                (gcp.scheduler/discover :schema :gcp.scheduler.v1/Job {:depth 2})
                (gcp.scheduler/discover :schema :gcp.scheduler.v1/RunJobRequest {:depth 2})
                (gcp.global/get-schema :gcp.scheduler.core/RunJob)
                (gcp.global/explain :gcp.scheduler.core/RunJob <args>)
  Docs:         https://docs.cloud.google.com/java/docs/setup#configure_endpoints_for_the_client_library"
  {:gcp/cmd :gcp.scheduler.core/RunJob}
  ([cmd]
   (g/check-return! (:returns core/RunJob-command)
                    (core/execute! (core/->RunJob [cmd]))))
  ([client request]
   (g/check-return! (:returns core/RunJob-command)
                    (core/execute! (core/->RunJob [client request])))))

(defn update-job
  "Updates an existing Cloud Scheduler job with new properties and returns the updated job.

Semantics: Sync/Blocking · Update/Mutate

Preferred:
  (gcp.scheduler/update-job {:job {:name \"projects/my-project/locations/us-central1/jobs/my-job\", :description \"Updated description\"}})
  (gcp.scheduler/update-job nil {:job {:name \"projects/my-project/locations/us-central1/jobs/my-job\", :description \"Updated description\"}})

Pitfalls:
  - If UpdateJob fails, the job may enter an UPDATE_FAILED state and cannot execute until retried successfully.
  - Output-only fields in the provided Job resource are ignored during update.

Arities:
  1 arg:
    (gcp.scheduler/update-job <cmd>)
    (gcp.scheduler/update-job <request>)
  2 args:
    (gcp.scheduler/update-job <client> <request>)

Parameters:
  <client>  :gcp.scheduler.core/client — A CloudSchedulerClient instance, CloudSchedulerSettings map/instance, or nil for the default client.
  <cmd>     :gcp.scheduler.core/UpdateJob — {:client :gcp.scheduler.core/client (opt), :op {:= :gcp.scheduler.core/UpdateJob} (opt), :request :gcp.scheduler.v1/UpdateJobRequest (req)}
  <request> :gcp.scheduler.v1/UpdateJobRequest — Request message for [UpdateJob][google.cloud.scheduler.v1.CloudScheduler.UpdateJob].

Returns:
  :gcp.scheduler.v1/Job.

Examples:
  ;; Update a job description using a 1-arg request map
  (gcp.scheduler/update-job
   {:job {:name \"projects/my-project/locations/us-central1/jobs/my-job\"
          :description \"Updated description\"}})
  ;; => {:name \"projects/my-project/locations/us-central1/jobs/my-job\", :description \"Updated description\", :state :ENABLED}
  ;; Update a job using default client (nil) and update mask
  (gcp.scheduler/update-job
   nil
   {:job {:name \"projects/my-project/locations/us-central1/jobs/my-job\"
          :description \"Updated description\"}
    :updateMask [\"description\"]})

See Also:
  Validate:     (gcp.scheduler/discover :validate 'update-job [...])
  Schemas:      (gcp.scheduler/discover :schema :gcp.scheduler.core/UpdateJob {:depth 2})
                (gcp.scheduler/discover :schema :gcp.scheduler.core/client {:depth 2})
                (gcp.scheduler/discover :schema :gcp.scheduler.v1/Job {:depth 2})
                (gcp.scheduler/discover :schema :gcp.scheduler.v1/UpdateJobRequest {:depth 2})
                (gcp.global/get-schema :gcp.scheduler.core/UpdateJob)
                (gcp.global/explain :gcp.scheduler.core/UpdateJob <args>)
  Docs:         https://docs.cloud.google.com/java/docs/setup#configure_endpoints_for_the_client_library"
  {:gcp/cmd :gcp.scheduler.core/UpdateJob}
  ([cmd]
   (g/check-return! (:returns core/UpdateJob-command)
                    (core/execute! (core/->UpdateJob [cmd]))))
  ([client request]
   (g/check-return! (:returns core/UpdateJob-command)
                    (core/execute! (core/->UpdateJob [client request])))))

#!----------------------------------------------------------------------------------------------------------------------
#! LOCATIONS

(defn get-location
  "Gets information about a location.

Semantics: Sync/Blocking · Read-only

Preferred:
  (gcp.scheduler/get-location \"projects/my-project/locations/us-central1\")
  (gcp.scheduler/get-location nil {:name \"projects/my-project/locations/us-central1\"})

Arities:
  1 arg:
    (gcp.scheduler/get-location <cmd>)
    (gcp.scheduler/get-location <request>)
    (gcp.scheduler/get-location <name>)
  2 args:
    (gcp.scheduler/get-location <client> <request>)
    (gcp.scheduler/get-location <client> <name>)

Parameters:
  <client>  :gcp.scheduler.core/client — A CloudSchedulerClient instance, CloudSchedulerSettings map/instance, or nil for the default client.
  <cmd>     :gcp.scheduler.core/GetLocation — {:client :gcp.scheduler.core/client (opt), :op {:= :gcp.scheduler.core/GetLocation} (opt), :request :gcp.foreign.com.google.cloud.location/GetLocationRequest (req)}
  <name>    :string
  <request> :gcp.foreign.com.google.cloud.location/GetLocationRequest

Returns:
  :gcp.foreign.com.google.cloud.location/Location.

Examples:
  ;; Get location details
  (gcp.scheduler/get-location \"projects/my-project/locations/us-central1\")

See Also:
  Validate:     (gcp.scheduler/discover :validate 'get-location [...])
  Schemas:      (gcp.scheduler/discover :schema :gcp.foreign.com.google.cloud.location/GetLocationRequest {:depth 2})
                (gcp.scheduler/discover :schema :gcp.foreign.com.google.cloud.location/Location {:depth 2})
                (gcp.scheduler/discover :schema :gcp.scheduler.core/GetLocation {:depth 2})
                (gcp.scheduler/discover :schema :gcp.scheduler.core/client {:depth 2})
                (gcp.global/get-schema :gcp.scheduler.core/GetLocation)
                (gcp.global/explain :gcp.scheduler.core/GetLocation <args>)
  Docs:         https://docs.cloud.google.com/java/docs/setup#configure_endpoints_for_the_client_library"
  {:gcp/cmd :gcp.scheduler.core/GetLocation}
  ([cmd]
   (g/check-return! (:returns core/GetLocation-command)
                    (core/execute! (core/->GetLocation [cmd]))))
  ([client request]
   (g/check-return! (:returns core/GetLocation-command)
                    (core/execute! (core/->GetLocation [client request])))))

(defn list-locations
  "Lists information about the supported locations for this service.

Semantics: Lazy seq · Read-only

Preferred:
  (gcp.scheduler/list-locations {:name \"projects/my-project\" :filter \"\" :pageSize 10 :pageToken \"\"})

Pitfalls:
  - Returns a lazy sequence; network errors may occur during iteration.

Arities:
  1 arg:
    (gcp.scheduler/list-locations <cmd>)
    (gcp.scheduler/list-locations <request>)
  2 args:
    (gcp.scheduler/list-locations <client> <request>)

Parameters:
  <client>  :gcp.scheduler.core/client — A CloudSchedulerClient instance, CloudSchedulerSettings map/instance, or nil for the default client.
  <cmd>     :gcp.scheduler.core/ListLocations — {:client :gcp.scheduler.core/client (opt), :op {:= :gcp.scheduler.core/ListLocations} (opt), :request :gcp.foreign.com.google.cloud.location/ListLocationsRequest (req)}
  <request> :gcp.foreign.com.google.cloud.location/ListLocationsRequest

Returns:
  lazy-seq of :gcp.foreign.com.google.cloud.location/Location.

Examples:
  (let [locations (gcp.scheduler/list-locations {:name \"projects/my-project\" :filter \"\" :pageSize 10 :pageToken \"\"})]
     ;; => sequence of location maps
     (first locations))

See Also:
  Validate:     (gcp.scheduler/discover :validate 'list-locations [...])
  Schemas:      (gcp.scheduler/discover :schema :gcp.foreign.com.google.cloud.location/ListLocationsRequest {:depth 2})
                (gcp.scheduler/discover :schema :gcp.foreign.com.google.cloud.location/Location {:depth 2})
                (gcp.scheduler/discover :schema :gcp.scheduler.core/ListLocations {:depth 2})
                (gcp.scheduler/discover :schema :gcp.scheduler.core/client {:depth 2})
                (gcp.global/get-schema :gcp.scheduler.core/ListLocations)
                (gcp.global/explain :gcp.scheduler.core/ListLocations <args>)
  Docs:         https://docs.cloud.google.com/java/docs/setup#configure_endpoints_for_the_client_library"
  {:gcp/cmd :gcp.scheduler.core/ListLocations}
  ([cmd]
   (g/check-return! (:returns core/ListLocations-command)
                    (core/execute! (core/->ListLocations [cmd]))))
  ([client request]
   (g/check-return! (:returns core/ListLocations-command)
                    (core/execute! (core/->ListLocations [client request])))))
