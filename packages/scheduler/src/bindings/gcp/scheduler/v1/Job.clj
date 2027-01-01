;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.scheduler.v1.Job
  {:doc
     "<pre>\nConfiguration for a job.\nThe maximum allowed size for a job is 1MB.\n</pre>\n\nProtobuf type {@code google.cloud.scheduler.v1.Job}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.scheduler.v1.Job"
   :gcp.dev/certification
     {:base-seed 1798637264061
      :manifest "1437b3c6-d027-566e-be0c-8d9f3459a3d0"
      :passed-stages
        {:smoke 1798637264061 :standard 1798637264062 :stress 1798637264063}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:44.158511494Z"}}
  (:refer-clojure :only
                  [assoc case cond cond-> contains? declare defn get let not=
                   some->> some? when])
  (:require [gcp.foreign.com.google.protobuf :as protobuf]
            [gcp.foreign.com.google.rpc :as rpc]
            [gcp.global :as global]
            [gcp.scheduler.v1.AppEngineHttpTarget :as AppEngineHttpTarget]
            [gcp.scheduler.v1.HttpTarget :as HttpTarget]
            [gcp.scheduler.v1.PubsubTarget :as PubsubTarget]
            [gcp.scheduler.v1.RetryConfig :as RetryConfig])
  (:import [com.google.cloud.scheduler.v1 Job Job$Builder Job$State
            Job$TargetCase]
           [com.google.protobuf Duration Timestamp]
           [com.google.rpc Status]))

(declare from-edn
         to-edn
         State-from-edn
         State-to-edn
         TargetCase-from-edn
         TargetCase-to-edn)

(def State-schema
  [:enum
   {:closed true,
    :doc
      "<pre>\nState of the job.\n</pre>\n\nProtobuf enum {@code google.cloud.scheduler.v1.Job.State}",
    :gcp/category :nested/enum,
    :gcp/key :gcp.scheduler.v1/Job.State} "STATE_UNSPECIFIED" "ENABLED" "PAUSED"
   "DISABLED" "UPDATE_FAILED"])

(def TargetCase-schema
  [:enum
   {:closed true,
    :doc nil,
    :gcp/category :nested/enum,
    :gcp/key :gcp.scheduler.v1/Job.TargetCase} "PUBSUB_TARGET"
   "APP_ENGINE_HTTP_TARGET" "HTTP_TARGET" "TARGET_NOT_SET"])

(defn ^Job from-edn
  [arg]
  (global/strict! :gcp.scheduler.v1/Job arg :from-edn)
  (let [builder (Job/newBuilder)]
    (when (some? (get arg :attemptDeadline))
      (.setAttemptDeadline builder
                           (protobuf/Duration-from-edn (get arg
                                                            :attemptDeadline))))
    (when (some? (get arg :description))
      (.setDescription builder (get arg :description)))
    (when (some? (get arg :lastAttemptTime))
      (.setLastAttemptTime builder
                           (protobuf/Timestamp-from-edn
                             (get arg :lastAttemptTime))))
    (when (some? (get arg :name)) (.setName builder (get arg :name)))
    (when (some? (get arg :retryConfig))
      (.setRetryConfig builder (RetryConfig/from-edn (get arg :retryConfig))))
    (when (some? (get arg :schedule))
      (.setSchedule builder (get arg :schedule)))
    (when (some? (get arg :scheduleTime))
      (.setScheduleTime builder
                        (protobuf/Timestamp-from-edn (get arg :scheduleTime))))
    (when (some? (get arg :state))
      (.setState builder (Job$State/valueOf (get arg :state))))
    (when (some? (get arg :status))
      (.setStatus builder (rpc/Status-from-edn (get arg :status))))
    (when (some? (get arg :timeZone))
      (.setTimeZone builder (get arg :timeZone)))
    (when (some? (get arg :userUpdateTime))
      (.setUserUpdateTime builder
                          (protobuf/Timestamp-from-edn (get arg
                                                            :userUpdateTime))))
    (cond (contains? arg :appEngineHttpTarget)
            (.setAppEngineHttpTarget builder
                                     (AppEngineHttpTarget/from-edn
                                       (get arg :appEngineHttpTarget)))
          (contains? arg :httpTarget)
            (.setHttpTarget builder (HttpTarget/from-edn (get arg :httpTarget)))
          (contains? arg :pubsubTarget)
            (.setPubsubTarget builder
                              (PubsubTarget/from-edn (get arg :pubsubTarget))))
    (.build builder)))

(defn to-edn
  [^Job arg]
  (when arg
    (let [res
            (let [res
                    (cond-> {}
                      (.hasAttemptDeadline arg) (assoc :attemptDeadline
                                                  (protobuf/Duration-to-edn
                                                    (.getAttemptDeadline arg)))
                      (some->> (.getDescription arg)
                               (not= ""))
                        (assoc :description (.getDescription arg))
                      (.hasLastAttemptTime arg) (assoc :lastAttemptTime
                                                  (protobuf/Timestamp-to-edn
                                                    (.getLastAttemptTime arg)))
                      (some->> (.getName arg)
                               (not= ""))
                        (assoc :name (.getName arg))
                      (.hasRetryConfig arg) (assoc :retryConfig
                                              (RetryConfig/to-edn
                                                (.getRetryConfig arg)))
                      (some->> (.getSchedule arg)
                               (not= ""))
                        (assoc :schedule (.getSchedule arg))
                      (.hasScheduleTime arg) (assoc :scheduleTime
                                               (protobuf/Timestamp-to-edn
                                                 (.getScheduleTime arg)))
                      (.getState arg) (assoc :state (.name (.getState arg)))
                      (.hasStatus arg) (assoc :status
                                         (rpc/Status-to-edn (.getStatus arg)))
                      (some->> (.getTimeZone arg)
                               (not= ""))
                        (assoc :timeZone (.getTimeZone arg))
                      (.hasUserUpdateTime arg) (assoc :userUpdateTime
                                                 (protobuf/Timestamp-to-edn
                                                   (.getUserUpdateTime arg))))
                  res
                    (case (.name (.getTargetCase arg))
                      "APP_ENGINE_HTTP_TARGET"
                        (assoc res
                          :appEngineHttpTarget (AppEngineHttpTarget/to-edn
                                                 (.getAppEngineHttpTarget arg)))
                      "HTTP_TARGET" (assoc res
                                      :httpTarget (HttpTarget/to-edn
                                                    (.getHttpTarget arg)))
                      "PUBSUB_TARGET" (assoc res
                                        :pubsubTarget (PubsubTarget/to-edn
                                                        (.getPubsubTarget arg)))
                      res)]
              res)]
      (global/strict! :gcp.scheduler.v1/Job res :to-edn)
      res)))

(def schema
  [:and
   {:closed true,
    :doc
      "<pre>\nConfiguration for a job.\nThe maximum allowed size for a job is 1MB.\n</pre>\n\nProtobuf type {@code google.cloud.scheduler.v1.Job}",
    :gcp/category :union-protobuf-oneof,
    :gcp/key :gcp.scheduler.v1/Job}
   [:map {:closed true}
    [:appEngineHttpTarget
     {:optional true,
      :getter-doc
        "<pre>\nApp Engine HTTP target.\n</pre>\n\n<code>.google.cloud.scheduler.v1.AppEngineHttpTarget app_engine_http_target = 5;</code>\n\n@return The appEngineHttpTarget.",
      :setter-doc
        "<pre>\nApp Engine HTTP target.\n</pre>\n\n<code>.google.cloud.scheduler.v1.AppEngineHttpTarget app_engine_http_target = 5;</code>"}
     :gcp.scheduler.v1/AppEngineHttpTarget]
    [:attemptDeadline
     {:optional true,
      :getter-doc
        "<pre>\nThe deadline for job attempts. If the request handler does not respond by\nthis deadline then the request is cancelled and the attempt is marked as a\n`DEADLINE_EXCEEDED` failure. The failed attempt can be viewed in\nexecution logs. Cloud Scheduler will retry the job according\nto the [RetryConfig][google.cloud.scheduler.v1.RetryConfig].\n\nThe default and the allowed values depend on the type of target:\n\n* For [HTTP targets][google.cloud.scheduler.v1.Job.http_target], the\ndefault is 3 minutes. The deadline must be in the interval [15 seconds, 30\nminutes].\n\n* For [App Engine HTTP\ntargets][google.cloud.scheduler.v1.Job.app_engine_http_target], 0 indicates\nthat the request has the default deadline. The default deadline depends on\nthe scaling type of the service: 10 minutes for standard apps with\nautomatic scaling, 24 hours for standard apps with manual and basic\nscaling, and 60 minutes for flex apps. If the request deadline is set, it\nmust be in the interval [15 seconds, 24 hours 15 seconds].\n\n* For [Pub/Sub targets][google.cloud.scheduler.v1.Job.pubsub_target], this\nfield is ignored.\n</pre>\n\n<code>.google.protobuf.Duration attempt_deadline = 22;</code>\n\n@return The attemptDeadline.",
      :setter-doc
        "<pre>\nThe deadline for job attempts. If the request handler does not respond by\nthis deadline then the request is cancelled and the attempt is marked as a\n`DEADLINE_EXCEEDED` failure. The failed attempt can be viewed in\nexecution logs. Cloud Scheduler will retry the job according\nto the [RetryConfig][google.cloud.scheduler.v1.RetryConfig].\n\nThe default and the allowed values depend on the type of target:\n\n* For [HTTP targets][google.cloud.scheduler.v1.Job.http_target], the\ndefault is 3 minutes. The deadline must be in the interval [15 seconds, 30\nminutes].\n\n* For [App Engine HTTP\ntargets][google.cloud.scheduler.v1.Job.app_engine_http_target], 0 indicates\nthat the request has the default deadline. The default deadline depends on\nthe scaling type of the service: 10 minutes for standard apps with\nautomatic scaling, 24 hours for standard apps with manual and basic\nscaling, and 60 minutes for flex apps. If the request deadline is set, it\nmust be in the interval [15 seconds, 24 hours 15 seconds].\n\n* For [Pub/Sub targets][google.cloud.scheduler.v1.Job.pubsub_target], this\nfield is ignored.\n</pre>\n\n<code>.google.protobuf.Duration attempt_deadline = 22;</code>"}
     :gcp.foreign.com.google.protobuf/Duration]
    [:description
     {:optional true,
      :getter-doc
        "<pre>\nOptionally caller-specified in\n[CreateJob][google.cloud.scheduler.v1.CloudScheduler.CreateJob] or\n[UpdateJob][google.cloud.scheduler.v1.CloudScheduler.UpdateJob].\n\nA human-readable description for the job. This string must not contain\nmore than 500 characters.\n</pre>\n\n<code>string description = 2;</code>\n\n@return The description.",
      :setter-doc
        "<pre>\nOptionally caller-specified in\n[CreateJob][google.cloud.scheduler.v1.CloudScheduler.CreateJob] or\n[UpdateJob][google.cloud.scheduler.v1.CloudScheduler.UpdateJob].\n\nA human-readable description for the job. This string must not contain\nmore than 500 characters.\n</pre>\n\n<code>string description = 2;</code>\n\n@param value The description to set.\n@return This builder for chaining."}
     [:string {:min 1, :gen/max 1}]]
    [:httpTarget
     {:optional true,
      :getter-doc
        "<pre>\nHTTP target.\n</pre>\n\n<code>.google.cloud.scheduler.v1.HttpTarget http_target = 6;</code>\n\n@return The httpTarget.",
      :setter-doc
        "<pre>\nHTTP target.\n</pre>\n\n<code>.google.cloud.scheduler.v1.HttpTarget http_target = 6;</code>"}
     :gcp.scheduler.v1/HttpTarget]
    [:lastAttemptTime
     {:optional true,
      :read-only true,
      :getter-doc
        "<pre>\nOutput only. The time the last job attempt started.\n</pre>\n\n<code>\n.google.protobuf.Timestamp last_attempt_time = 18 [(.google.api.field_behavior) = OUTPUT_ONLY];\n</code>\n\n@return The lastAttemptTime."}
     :gcp.foreign.com.google.protobuf/Timestamp]
    [:name
     {:optional true,
      :getter-doc
        "<pre>\nOptionally caller-specified in\n[CreateJob][google.cloud.scheduler.v1.CloudScheduler.CreateJob], after\nwhich it becomes output only.\n\nThe job name. For example:\n`projects/PROJECT_ID/locations/LOCATION_ID/jobs/JOB_ID`.\n\n* `PROJECT_ID` can contain letters ([A-Za-z]), numbers ([0-9]),\nhyphens (-), colons (:), or periods (.).\nFor more information, see\n[Identifying\nprojects](https://cloud.google.com/resource-manager/docs/creating-managing-projects#identifying_projects)\n* `LOCATION_ID` is the canonical ID for the job's location.\nThe list of available locations can be obtained by calling\n[ListLocations][google.cloud.location.Locations.ListLocations].\nFor more information, see https://cloud.google.com/about/locations/.\n* `JOB_ID` can contain only letters ([A-Za-z]), numbers ([0-9]),\nhyphens (-), or underscores (_). The maximum length is 500 characters.\n</pre>\n\n<code>string name = 1;</code>\n\n@return The name.",
      :setter-doc
        "<pre>\nOptionally caller-specified in\n[CreateJob][google.cloud.scheduler.v1.CloudScheduler.CreateJob], after\nwhich it becomes output only.\n\nThe job name. For example:\n`projects/PROJECT_ID/locations/LOCATION_ID/jobs/JOB_ID`.\n\n* `PROJECT_ID` can contain letters ([A-Za-z]), numbers ([0-9]),\nhyphens (-), colons (:), or periods (.).\nFor more information, see\n[Identifying\nprojects](https://cloud.google.com/resource-manager/docs/creating-managing-projects#identifying_projects)\n* `LOCATION_ID` is the canonical ID for the job's location.\nThe list of available locations can be obtained by calling\n[ListLocations][google.cloud.location.Locations.ListLocations].\nFor more information, see https://cloud.google.com/about/locations/.\n* `JOB_ID` can contain only letters ([A-Za-z]), numbers ([0-9]),\nhyphens (-), or underscores (_). The maximum length is 500 characters.\n</pre>\n\n<code>string name = 1;</code>\n\n@param value The name to set.\n@return This builder for chaining."}
     [:string {:min 1, :gen/max 1}]]
    [:pubsubTarget
     {:optional true,
      :getter-doc
        "<pre>\nPub/Sub target.\n</pre>\n\n<code>.google.cloud.scheduler.v1.PubsubTarget pubsub_target = 4;</code>\n\n@return The pubsubTarget.",
      :setter-doc
        "<pre>\nPub/Sub target.\n</pre>\n\n<code>.google.cloud.scheduler.v1.PubsubTarget pubsub_target = 4;</code>"}
     :gcp.scheduler.v1/PubsubTarget]
    [:retryConfig
     {:optional true,
      :getter-doc
        "<pre>\nSettings that determine the retry behavior.\n</pre>\n\n<code>.google.cloud.scheduler.v1.RetryConfig retry_config = 19;</code>\n\n@return The retryConfig.",
      :setter-doc
        "<pre>\nSettings that determine the retry behavior.\n</pre>\n\n<code>.google.cloud.scheduler.v1.RetryConfig retry_config = 19;</code>"}
     :gcp.scheduler.v1/RetryConfig]
    [:schedule
     {:optional true,
      :getter-doc
        "<pre>\nRequired, except when used with\n[UpdateJob][google.cloud.scheduler.v1.CloudScheduler.UpdateJob].\n\nDescribes the schedule on which the job will be executed.\n\nThe schedule can be either of the following types:\n\n* [Crontab](https://en.wikipedia.org/wiki/Cron#Overview)\n* English-like\n[schedule](https://cloud.google.com/scheduler/docs/configuring/cron-job-schedules)\n\nAs a general rule, execution `n + 1` of a job will not begin\nuntil execution `n` has finished. Cloud Scheduler will never\nallow two simultaneously outstanding executions. For example,\nthis implies that if the `n+1`th execution is scheduled to run at\n16:00 but the `n`th execution takes until 16:15, the `n+1`th\nexecution will not start until `16:15`.\nA scheduled start time will be delayed if the previous\nexecution has not ended when its scheduled time occurs.\n\nIf [retry_count][google.cloud.scheduler.v1.RetryConfig.retry_count] &gt; 0 and\na job attempt fails, the job will be tried a total of\n[retry_count][google.cloud.scheduler.v1.RetryConfig.retry_count] times,\nwith exponential backoff, until the next scheduled start time. If\nretry_count is 0, a job attempt will not be retried if it fails. Instead\nthe Cloud Scheduler system will wait for the next scheduled execution time.\nSetting retry_count to 0 does not prevent failed jobs from running\naccording to schedule after the failure.\n</pre>\n\n<code>string schedule = 20;</code>\n\n@return The schedule.",
      :setter-doc
        "<pre>\nRequired, except when used with\n[UpdateJob][google.cloud.scheduler.v1.CloudScheduler.UpdateJob].\n\nDescribes the schedule on which the job will be executed.\n\nThe schedule can be either of the following types:\n\n* [Crontab](https://en.wikipedia.org/wiki/Cron#Overview)\n* English-like\n[schedule](https://cloud.google.com/scheduler/docs/configuring/cron-job-schedules)\n\nAs a general rule, execution `n + 1` of a job will not begin\nuntil execution `n` has finished. Cloud Scheduler will never\nallow two simultaneously outstanding executions. For example,\nthis implies that if the `n+1`th execution is scheduled to run at\n16:00 but the `n`th execution takes until 16:15, the `n+1`th\nexecution will not start until `16:15`.\nA scheduled start time will be delayed if the previous\nexecution has not ended when its scheduled time occurs.\n\nIf [retry_count][google.cloud.scheduler.v1.RetryConfig.retry_count] &gt; 0 and\na job attempt fails, the job will be tried a total of\n[retry_count][google.cloud.scheduler.v1.RetryConfig.retry_count] times,\nwith exponential backoff, until the next scheduled start time. If\nretry_count is 0, a job attempt will not be retried if it fails. Instead\nthe Cloud Scheduler system will wait for the next scheduled execution time.\nSetting retry_count to 0 does not prevent failed jobs from running\naccording to schedule after the failure.\n</pre>\n\n<code>string schedule = 20;</code>\n\n@param value The schedule to set.\n@return This builder for chaining."}
     [:string {:min 1, :gen/max 1}]]
    [:scheduleTime
     {:optional true,
      :read-only true,
      :getter-doc
        "<pre>\nOutput only. The next time the job is scheduled. Note that this may be a\nretry of a previously failed attempt or the next execution time\naccording to the schedule.\n</pre>\n\n<code>\n.google.protobuf.Timestamp schedule_time = 17 [(.google.api.field_behavior) = OUTPUT_ONLY];\n</code>\n\n@return The scheduleTime."}
     :gcp.foreign.com.google.protobuf/Timestamp]
    [:state
     {:optional true,
      :read-only true,
      :getter-doc
        "<pre>\nOutput only. State of the job.\n</pre>\n\n<code>\n.google.cloud.scheduler.v1.Job.State state = 10 [(.google.api.field_behavior) = OUTPUT_ONLY];\n</code>\n\n@return The state."}
     [:enum {:closed true} "STATE_UNSPECIFIED" "ENABLED" "PAUSED" "DISABLED"
      "UPDATE_FAILED"]]
    [:status
     {:optional true,
      :read-only true,
      :getter-doc
        "<pre>\nOutput only. The response from the target for the last attempted execution.\n</pre>\n\n<code>.google.rpc.Status status = 11 [(.google.api.field_behavior) = OUTPUT_ONLY];</code>\n\n@return The status."}
     :gcp.foreign.com.google.rpc/Status]
    [:timeZone
     {:optional true,
      :getter-doc
        "<pre>\nSpecifies the time zone to be used in interpreting\n[schedule][google.cloud.scheduler.v1.Job.schedule]. The value of this field\nmust be a time zone name from the [tz\ndatabase](http://en.wikipedia.org/wiki/Tz_database).\n\nNote that some time zones include a provision for\ndaylight savings time. The rules for daylight saving time are\ndetermined by the chosen tz. For UTC use the string \"utc\". If a\ntime zone is not specified, the default will be in UTC (also known\nas GMT).\n</pre>\n\n<code>string time_zone = 21;</code>\n\n@return The timeZone.",
      :setter-doc
        "<pre>\nSpecifies the time zone to be used in interpreting\n[schedule][google.cloud.scheduler.v1.Job.schedule]. The value of this field\nmust be a time zone name from the [tz\ndatabase](http://en.wikipedia.org/wiki/Tz_database).\n\nNote that some time zones include a provision for\ndaylight savings time. The rules for daylight saving time are\ndetermined by the chosen tz. For UTC use the string \"utc\". If a\ntime zone is not specified, the default will be in UTC (also known\nas GMT).\n</pre>\n\n<code>string time_zone = 21;</code>\n\n@param value The timeZone to set.\n@return This builder for chaining."}
     [:string {:min 1, :gen/max 1}]]
    [:userUpdateTime
     {:optional true,
      :read-only true,
      :getter-doc
        "<pre>\nOutput only. The creation time of the job.\n</pre>\n\n<code>\n.google.protobuf.Timestamp user_update_time = 9 [(.google.api.field_behavior) = OUTPUT_ONLY];\n</code>\n\n@return The userUpdateTime."}
     :gcp.foreign.com.google.protobuf/Timestamp]]
   [:fn
    {:error/message
       "Only one of these keys may be present: #{:httpTarget :pubsubTarget :appEngineHttpTarget}"}
    (quote (fn [m]
             (<= (count (filter (set (keys m))
                          #{:httpTarget :pubsubTarget :appEngineHttpTarget}))
                 1)))]])

(global/include-registry! "gcp.scheduler.v1.Job"
                          {:gcp.scheduler.v1/Job schema,
                           :gcp.scheduler.v1/Job.State State-schema,
                           :gcp.scheduler.v1/Job.TargetCase TargetCase-schema})