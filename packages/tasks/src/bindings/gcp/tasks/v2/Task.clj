;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.tasks.v2.Task
  {:doc
     "<pre>\nA unit of scheduled work.\n</pre>\n\nProtobuf type {@code google.cloud.tasks.v2.Task}"
   :file-git-sha "3ece96405896145d50509b549580389cd8a3503a"
   :fqcn "com.google.cloud.tasks.v2.Task"
   :gcp.dev/certification
     {:base-seed 1798637273078
      :manifest "245524ab-e3d3-55c1-aafe-0b9f4447f1c9"
      :passed-stages
        {:smoke 1798637273078 :standard 1798637273079 :stress 1798637273080}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:53.169035025Z"}}
  (:refer-clojure :only
                  [assoc case cond cond-> contains? declare defn get int let
                   not= some->> some? when])
  (:require [gcp.foreign.com.google.protobuf :as protobuf]
            [gcp.global :as global]
            [gcp.tasks.v2.AppEngineHttpRequest :as AppEngineHttpRequest]
            [gcp.tasks.v2.Attempt :as Attempt]
            [gcp.tasks.v2.HttpRequest :as HttpRequest]
            [gcp.tasks.v2.RetryConfig :as RetryConfig])
  (:import [com.google.cloud.tasks.v2 Task Task$Builder Task$MessageTypeCase
            Task$View]
           [com.google.protobuf Duration Timestamp]))

(declare from-edn
         to-edn
         View-from-edn
         View-to-edn
         MessageTypeCase-from-edn
         MessageTypeCase-to-edn)

(def View-schema
  [:enum
   {:closed true,
    :doc
      "<pre>\nThe view specifies a subset of [Task][google.cloud.tasks.v2.Task] data.\n\nWhen a task is returned in a response, not all\ninformation is retrieved by default because some data, such as\npayloads, might be desirable to return only when needed because\nof its large size or because of the sensitivity of data that it\ncontains.\n</pre>\n\nProtobuf enum {@code google.cloud.tasks.v2.Task.View}",
    :gcp/category :nested/enum,
    :gcp/key :gcp.tasks.v2/Task.View} "VIEW_UNSPECIFIED" "BASIC" "FULL"])

(def MessageTypeCase-schema
  [:enum
   {:closed true,
    :doc nil,
    :gcp/category :nested/enum,
    :gcp/key :gcp.tasks.v2/Task.MessageTypeCase} "APP_ENGINE_HTTP_REQUEST"
   "HTTP_REQUEST" "MESSAGETYPE_NOT_SET"])

(defn ^Task from-edn
  [arg]
  (global/strict! :gcp.tasks.v2/Task arg :from-edn)
  (let [builder (Task/newBuilder)]
    (when (some? (get arg :createTime))
      (.setCreateTime builder
                      (protobuf/Timestamp-from-edn (get arg :createTime))))
    (when (some? (get arg :dispatchCount))
      (.setDispatchCount builder (int (get arg :dispatchCount))))
    (when (some? (get arg :dispatchDeadline))
      (.setDispatchDeadline builder
                            (protobuf/Duration-from-edn
                              (get arg :dispatchDeadline))))
    (when (some? (get arg :firstAttempt))
      (.setFirstAttempt builder (Attempt/from-edn (get arg :firstAttempt))))
    (when (some? (get arg :lastAttempt))
      (.setLastAttempt builder (Attempt/from-edn (get arg :lastAttempt))))
    (when (some? (get arg :name)) (.setName builder (get arg :name)))
    (when (some? (get arg :responseCount))
      (.setResponseCount builder (int (get arg :responseCount))))
    (when (some? (get arg :retryConfig))
      (.setRetryConfig builder (RetryConfig/from-edn (get arg :retryConfig))))
    (when (some? (get arg :scheduleTime))
      (.setScheduleTime builder
                        (protobuf/Timestamp-from-edn (get arg :scheduleTime))))
    (when (some? (get arg :view))
      (.setView builder (Task$View/valueOf (get arg :view))))
    (cond (contains? arg :appEngineHttpRequest)
            (.setAppEngineHttpRequest builder
                                      (AppEngineHttpRequest/from-edn
                                        (get arg :appEngineHttpRequest)))
          (contains? arg :httpRequest)
            (.setHttpRequest builder
                             (HttpRequest/from-edn (get arg :httpRequest))))
    (.build builder)))

(defn to-edn
  [^Task arg]
  (when arg
    (let [res (let [res (cond-> {}
                          (.hasCreateTime arg) (assoc :createTime
                                                 (protobuf/Timestamp-to-edn
                                                   (.getCreateTime arg)))
                          (.getDispatchCount arg) (assoc :dispatchCount
                                                    (.getDispatchCount arg))
                          (.hasDispatchDeadline arg) (assoc :dispatchDeadline
                                                       (protobuf/Duration-to-edn
                                                         (.getDispatchDeadline
                                                           arg)))
                          (.hasFirstAttempt arg) (assoc :firstAttempt
                                                   (Attempt/to-edn
                                                     (.getFirstAttempt arg)))
                          (.hasLastAttempt arg) (assoc :lastAttempt
                                                  (Attempt/to-edn
                                                    (.getLastAttempt arg)))
                          (some->> (.getName arg)
                                   (not= ""))
                            (assoc :name (.getName arg))
                          (.getResponseCount arg) (assoc :responseCount
                                                    (.getResponseCount arg))
                          (.hasRetryConfig arg) (assoc :retryConfig
                                                  (RetryConfig/to-edn
                                                    (.getRetryConfig arg)))
                          (.hasScheduleTime arg) (assoc :scheduleTime
                                                   (protobuf/Timestamp-to-edn
                                                     (.getScheduleTime arg)))
                          (.getView arg) (assoc :view (.name (.getView arg))))
                    res (case (.name (.getMessageTypeCase arg))
                          "APP_ENGINE_HTTP_REQUEST"
                            (assoc res
                              :appEngineHttpRequest (AppEngineHttpRequest/to-edn
                                                      (.getAppEngineHttpRequest
                                                        arg)))
                          "HTTP_REQUEST" (assoc res
                                           :httpRequest (HttpRequest/to-edn
                                                          (.getHttpRequest
                                                            arg)))
                          res)]
                res)]
      (global/strict! :gcp.tasks.v2/Task res :to-edn)
      res)))

(def schema
  [:and
   {:closed true,
    :doc
      "<pre>\nA unit of scheduled work.\n</pre>\n\nProtobuf type {@code google.cloud.tasks.v2.Task}",
    :gcp/category :union-protobuf-oneof,
    :gcp/key :gcp.tasks.v2/Task}
   [:map {:closed true}
    [:appEngineHttpRequest
     {:optional true,
      :getter-doc
        "<pre>\nHTTP request that is sent to the App Engine app handler.\n\nAn App Engine task is a task that has\n[AppEngineHttpRequest][google.cloud.tasks.v2.AppEngineHttpRequest] set.\n</pre>\n\n<code>.google.cloud.tasks.v2.AppEngineHttpRequest app_engine_http_request = 2;</code>\n\n@return The appEngineHttpRequest.",
      :setter-doc
        "<pre>\nHTTP request that is sent to the App Engine app handler.\n\nAn App Engine task is a task that has\n[AppEngineHttpRequest][google.cloud.tasks.v2.AppEngineHttpRequest] set.\n</pre>\n\n<code>.google.cloud.tasks.v2.AppEngineHttpRequest app_engine_http_request = 2;</code>"}
     :gcp.tasks.v2/AppEngineHttpRequest]
    [:createTime
     {:optional true,
      :read-only true,
      :getter-doc
        "<pre>\nOutput only. The time that the task was created.\n\n`create_time` will be truncated to the nearest second.\n</pre>\n\n<code>.google.protobuf.Timestamp create_time = 5;</code>\n\n@return The createTime."}
     :gcp.foreign.com.google.protobuf/Timestamp]
    [:dispatchCount
     {:optional true,
      :read-only true,
      :getter-doc
        "<pre>\nOutput only. The number of attempts dispatched.\n\nThis count includes attempts which have been dispatched but haven't\nreceived a response.\n</pre>\n\n<code>int32 dispatch_count = 7;</code>\n\n@return The dispatchCount."}
     :i32]
    [:dispatchDeadline
     {:optional true,
      :getter-doc
        "<pre>\nThe deadline for requests sent to the worker. If the worker does not\nrespond by this deadline then the request is cancelled and the attempt\nis marked as a `DEADLINE_EXCEEDED` failure. Cloud Tasks will retry the\ntask according to the [RetryConfig][google.cloud.tasks.v2.RetryConfig].\n\nNote that when the request is cancelled, Cloud Tasks will stop listening\nfor the response, but whether the worker stops processing depends on the\nworker. For example, if the worker is stuck, it may not react to cancelled\nrequests.\n\nThe default and maximum values depend on the type of request:\n\n* For [HTTP tasks][google.cloud.tasks.v2.HttpRequest], the default is 10\nminutes. The deadline\nmust be in the interval [15 seconds, 30 minutes].\n\n* For [App Engine tasks][google.cloud.tasks.v2.AppEngineHttpRequest], 0\nindicates that the\nrequest has the default deadline. The default deadline depends on the\n[scaling\ntype](https://cloud.google.com/appengine/docs/standard/go/how-instances-are-managed#instance_scaling)\nof the service: 10 minutes for standard apps with automatic scaling, 24\nhours for standard apps with manual and basic scaling, and 60 minutes for\nflex apps. If the request deadline is set, it must be in the interval [15\nseconds, 24 hours 15 seconds]. Regardless of the task's\n`dispatch_deadline`, the app handler will not run for longer than than\nthe service's timeout. We recommend setting the `dispatch_deadline` to\nat most a few seconds more than the app handler's timeout. For more\ninformation see\n[Timeouts](https://cloud.google.com/tasks/docs/creating-appengine-handlers#timeouts).\n\nThe value must be given as a string that indicates the length of time\n(in seconds) followed by `s` (for \"seconds\"). For more information on the\nformat, see the documentation for\n[Duration](https://protobuf.dev/reference/protobuf/google.protobuf/#duration).\n`dispatch_deadline` will be truncated to the nearest millisecond. The\ndeadline is an approximate deadline.\n</pre>\n\n<code>.google.protobuf.Duration dispatch_deadline = 6;</code>\n\n@return The dispatchDeadline.",
      :setter-doc
        "<pre>\nThe deadline for requests sent to the worker. If the worker does not\nrespond by this deadline then the request is cancelled and the attempt\nis marked as a `DEADLINE_EXCEEDED` failure. Cloud Tasks will retry the\ntask according to the [RetryConfig][google.cloud.tasks.v2.RetryConfig].\n\nNote that when the request is cancelled, Cloud Tasks will stop listening\nfor the response, but whether the worker stops processing depends on the\nworker. For example, if the worker is stuck, it may not react to cancelled\nrequests.\n\nThe default and maximum values depend on the type of request:\n\n* For [HTTP tasks][google.cloud.tasks.v2.HttpRequest], the default is 10\nminutes. The deadline\nmust be in the interval [15 seconds, 30 minutes].\n\n* For [App Engine tasks][google.cloud.tasks.v2.AppEngineHttpRequest], 0\nindicates that the\nrequest has the default deadline. The default deadline depends on the\n[scaling\ntype](https://cloud.google.com/appengine/docs/standard/go/how-instances-are-managed#instance_scaling)\nof the service: 10 minutes for standard apps with automatic scaling, 24\nhours for standard apps with manual and basic scaling, and 60 minutes for\nflex apps. If the request deadline is set, it must be in the interval [15\nseconds, 24 hours 15 seconds]. Regardless of the task's\n`dispatch_deadline`, the app handler will not run for longer than than\nthe service's timeout. We recommend setting the `dispatch_deadline` to\nat most a few seconds more than the app handler's timeout. For more\ninformation see\n[Timeouts](https://cloud.google.com/tasks/docs/creating-appengine-handlers#timeouts).\n\nThe value must be given as a string that indicates the length of time\n(in seconds) followed by `s` (for \"seconds\"). For more information on the\nformat, see the documentation for\n[Duration](https://protobuf.dev/reference/protobuf/google.protobuf/#duration).\n`dispatch_deadline` will be truncated to the nearest millisecond. The\ndeadline is an approximate deadline.\n</pre>\n\n<code>.google.protobuf.Duration dispatch_deadline = 6;</code>"}
     :gcp.foreign.com.google.protobuf/Duration]
    [:firstAttempt
     {:optional true,
      :read-only true,
      :getter-doc
        "<pre>\nOutput only. The status of the task's first attempt.\n\nOnly [dispatch_time][google.cloud.tasks.v2.Attempt.dispatch_time] will be\nset. The other [Attempt][google.cloud.tasks.v2.Attempt] information is not\nretained by Cloud Tasks.\n</pre>\n\n<code>.google.cloud.tasks.v2.Attempt first_attempt = 9;</code>\n\n@return The firstAttempt."}
     :gcp.tasks.v2/Attempt]
    [:httpRequest
     {:optional true,
      :getter-doc
        "<pre>\nHTTP request that is sent to the worker.\n\nAn HTTP task is a task that has\n[HttpRequest][google.cloud.tasks.v2.HttpRequest] set.\n</pre>\n\n<code>.google.cloud.tasks.v2.HttpRequest http_request = 3;</code>\n\n@return The httpRequest.",
      :setter-doc
        "<pre>\nHTTP request that is sent to the worker.\n\nAn HTTP task is a task that has\n[HttpRequest][google.cloud.tasks.v2.HttpRequest] set.\n</pre>\n\n<code>.google.cloud.tasks.v2.HttpRequest http_request = 3;</code>"}
     :gcp.tasks.v2/HttpRequest]
    [:lastAttempt
     {:optional true,
      :read-only true,
      :getter-doc
        "<pre>\nOutput only. The status of the task's last attempt.\n</pre>\n\n<code>.google.cloud.tasks.v2.Attempt last_attempt = 10;</code>\n\n@return The lastAttempt."}
     :gcp.tasks.v2/Attempt]
    [:name
     {:optional true,
      :getter-doc
        "<pre>\nOptionally caller-specified in\n[CreateTask][google.cloud.tasks.v2.CloudTasks.CreateTask].\n\nThe task name.\n\nThe task name must have the following format:\n`projects/PROJECT_ID/locations/LOCATION_ID/queues/QUEUE_ID/tasks/TASK_ID`\n\n* `PROJECT_ID` can contain letters ([A-Za-z]), numbers ([0-9]),\nhyphens (-), colons (:), or periods (.).\nFor more information, see\n[Identifying\nprojects](https://cloud.google.com/resource-manager/docs/creating-managing-projects#identifying_projects)\n* `LOCATION_ID` is the canonical ID for the task's location.\nThe list of available locations can be obtained by calling\n[ListLocations][google.cloud.location.Locations.ListLocations].\nFor more information, see https://cloud.google.com/about/locations/.\n* `QUEUE_ID` can contain letters ([A-Za-z]), numbers ([0-9]), or\nhyphens (-). The maximum length is 100 characters.\n* `TASK_ID` can contain only letters ([A-Za-z]), numbers ([0-9]),\nhyphens (-), or underscores (_). The maximum length is 500 characters.\n</pre>\n\n<code>string name = 1;</code>\n\n@return The name.",
      :setter-doc
        "<pre>\nOptionally caller-specified in\n[CreateTask][google.cloud.tasks.v2.CloudTasks.CreateTask].\n\nThe task name.\n\nThe task name must have the following format:\n`projects/PROJECT_ID/locations/LOCATION_ID/queues/QUEUE_ID/tasks/TASK_ID`\n\n* `PROJECT_ID` can contain letters ([A-Za-z]), numbers ([0-9]),\nhyphens (-), colons (:), or periods (.).\nFor more information, see\n[Identifying\nprojects](https://cloud.google.com/resource-manager/docs/creating-managing-projects#identifying_projects)\n* `LOCATION_ID` is the canonical ID for the task's location.\nThe list of available locations can be obtained by calling\n[ListLocations][google.cloud.location.Locations.ListLocations].\nFor more information, see https://cloud.google.com/about/locations/.\n* `QUEUE_ID` can contain letters ([A-Za-z]), numbers ([0-9]), or\nhyphens (-). The maximum length is 100 characters.\n* `TASK_ID` can contain only letters ([A-Za-z]), numbers ([0-9]),\nhyphens (-), or underscores (_). The maximum length is 500 characters.\n</pre>\n\n<code>string name = 1;</code>\n\n@param value The name to set.\n@return This builder for chaining."}
     [:string {:min 1, :gen/max 1}]]
    [:responseCount
     {:optional true,
      :read-only true,
      :getter-doc
        "<pre>\nOutput only. The number of attempts which have received a response.\n</pre>\n\n<code>int32 response_count = 8;</code>\n\n@return The responseCount."}
     :i32]
    [:retryConfig
     {:optional true,
      :getter-doc
        "<pre>\nOptional. Specifies the task-level\n[RetryConfig][google.cloud.tasks.v2.RetryConfig].\n\nIf present, this overrides the\n[Queue.retry_config][google.cloud.tasks.v2.Queue.retry_config] for this\ntask.\n</pre>\n\n<code>\n.google.cloud.tasks.v2.RetryConfig retry_config = 12 [(.google.api.field_behavior) = OPTIONAL];\n</code>\n\n@return The retryConfig.",
      :setter-doc
        "<pre>\nOptional. Specifies the task-level\n[RetryConfig][google.cloud.tasks.v2.RetryConfig].\n\nIf present, this overrides the\n[Queue.retry_config][google.cloud.tasks.v2.Queue.retry_config] for this\ntask.\n</pre>\n\n<code>\n.google.cloud.tasks.v2.RetryConfig retry_config = 12 [(.google.api.field_behavior) = OPTIONAL];\n</code>"}
     :gcp.tasks.v2/RetryConfig]
    [:scheduleTime
     {:optional true,
      :getter-doc
        "<pre>\nThe time when the task is scheduled to be attempted or retried.\n\n`schedule_time` will be truncated to the nearest microsecond.\n</pre>\n\n<code>.google.protobuf.Timestamp schedule_time = 4;</code>\n\n@return The scheduleTime.",
      :setter-doc
        "<pre>\nThe time when the task is scheduled to be attempted or retried.\n\n`schedule_time` will be truncated to the nearest microsecond.\n</pre>\n\n<code>.google.protobuf.Timestamp schedule_time = 4;</code>"}
     :gcp.foreign.com.google.protobuf/Timestamp]
    [:view
     {:optional true,
      :read-only true,
      :getter-doc
        "<pre>\nOutput only. The view specifies which subset of the\n[Task][google.cloud.tasks.v2.Task] has been returned.\n</pre>\n\n<code>.google.cloud.tasks.v2.Task.View view = 11;</code>\n\n@return The view."}
     [:enum {:closed true} "VIEW_UNSPECIFIED" "BASIC" "FULL"]]]
   [:fn
    {:error/message
       "Only one of these keys may be present: #{:httpRequest :appEngineHttpRequest}"}
    (quote (fn [m]
             (<= (count (filter (set (keys m))
                          #{:httpRequest :appEngineHttpRequest}))
                 1)))]])

(global/include-registry! "gcp.tasks.v2.Task"
                          {:gcp.tasks.v2/Task schema,
                           :gcp.tasks.v2/Task.MessageTypeCase
                             MessageTypeCase-schema,
                           :gcp.tasks.v2/Task.View View-schema})