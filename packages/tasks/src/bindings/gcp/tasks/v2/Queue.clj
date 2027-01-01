;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.tasks.v2.Queue
  {:doc
     "<pre>\nA queue is a container of related tasks. Queues are configured to manage\nhow those tasks are dispatched. Configurable properties include rate limits,\nretry options, queue types, and others.\n</pre>\n\nProtobuf type {@code google.cloud.tasks.v2.Queue}"
   :file-git-sha "3ece96405896145d50509b549580389cd8a3503a"
   :fqcn "com.google.cloud.tasks.v2.Queue"
   :gcp.dev/certification
     {:base-seed 1798637274018
      :manifest "245524ab-e3d3-55c1-aafe-0b9f4447f1c9"
      :passed-stages
        {:smoke 1798637274018 :standard 1798637274019 :stress 1798637274020}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:54.059973280Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let not= some->> some? when])
  (:require [gcp.foreign.com.google.protobuf :as protobuf]
            [gcp.global :as global]
            [gcp.tasks.v2.AppEngineRouting :as AppEngineRouting]
            [gcp.tasks.v2.HttpTarget :as HttpTarget]
            [gcp.tasks.v2.RateLimits :as RateLimits]
            [gcp.tasks.v2.RetryConfig :as RetryConfig]
            [gcp.tasks.v2.StackdriverLoggingConfig :as
             StackdriverLoggingConfig])
  (:import [com.google.cloud.tasks.v2 Queue Queue$Builder Queue$State]
           [com.google.protobuf Timestamp]))

(declare from-edn to-edn State-from-edn State-to-edn)

(def State-schema
  [:enum
   {:closed true,
    :doc
      "<pre>\nState of the queue.\n</pre>\n\nProtobuf enum {@code google.cloud.tasks.v2.Queue.State}",
    :gcp/category :nested/enum,
    :gcp/key :gcp.tasks.v2/Queue.State} "STATE_UNSPECIFIED" "RUNNING" "PAUSED"
   "DISABLED"])

(defn ^Queue from-edn
  [arg]
  (global/strict! :gcp.tasks.v2/Queue arg :from-edn)
  (let [builder (Queue/newBuilder)]
    (when (some? (get arg :appEngineRoutingOverride))
      (.setAppEngineRoutingOverride builder
                                    (AppEngineRouting/from-edn
                                      (get arg :appEngineRoutingOverride))))
    (when (some? (get arg :httpTarget))
      (.setHttpTarget builder (HttpTarget/from-edn (get arg :httpTarget))))
    (when (some? (get arg :name)) (.setName builder (get arg :name)))
    (when (some? (get arg :purgeTime))
      (.setPurgeTime builder
                     (protobuf/Timestamp-from-edn (get arg :purgeTime))))
    (when (some? (get arg :rateLimits))
      (.setRateLimits builder (RateLimits/from-edn (get arg :rateLimits))))
    (when (some? (get arg :retryConfig))
      (.setRetryConfig builder (RetryConfig/from-edn (get arg :retryConfig))))
    (when (some? (get arg :stackdriverLoggingConfig))
      (.setStackdriverLoggingConfig builder
                                    (StackdriverLoggingConfig/from-edn
                                      (get arg :stackdriverLoggingConfig))))
    (when (some? (get arg :state))
      (.setState builder (Queue$State/valueOf (get arg :state))))
    (.build builder)))

(defn to-edn
  [^Queue arg]
  (when arg
    (let [res
            (cond-> {}
              (.hasAppEngineRoutingOverride arg)
                (assoc :appEngineRoutingOverride
                  (AppEngineRouting/to-edn (.getAppEngineRoutingOverride arg)))
              (.hasHttpTarget arg) (assoc :httpTarget
                                     (HttpTarget/to-edn (.getHttpTarget arg)))
              (some->> (.getName arg)
                       (not= ""))
                (assoc :name (.getName arg))
              (.hasPurgeTime arg) (assoc :purgeTime
                                    (protobuf/Timestamp-to-edn (.getPurgeTime
                                                                 arg)))
              (.hasRateLimits arg) (assoc :rateLimits
                                     (RateLimits/to-edn (.getRateLimits arg)))
              (.hasRetryConfig arg)
                (assoc :retryConfig (RetryConfig/to-edn (.getRetryConfig arg)))
              (.hasStackdriverLoggingConfig arg)
                (assoc :stackdriverLoggingConfig
                  (StackdriverLoggingConfig/to-edn (.getStackdriverLoggingConfig
                                                     arg)))
              (.getState arg) (assoc :state (.name (.getState arg))))]
      (global/strict! :gcp.tasks.v2/Queue res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nA queue is a container of related tasks. Queues are configured to manage\nhow those tasks are dispatched. Configurable properties include rate limits,\nretry options, queue types, and others.\n</pre>\n\nProtobuf type {@code google.cloud.tasks.v2.Queue}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.tasks.v2/Queue}
   [:appEngineRoutingOverride
    {:optional true,
     :getter-doc
       "<pre>\nOverrides for\n[task-level\napp_engine_routing][google.cloud.tasks.v2.AppEngineHttpRequest.app_engine_routing].\nThese settings apply only to\n[App Engine tasks][google.cloud.tasks.v2.AppEngineHttpRequest] in this\nqueue. [Http tasks][google.cloud.tasks.v2.HttpRequest] are not affected.\n\nIf set, `app_engine_routing_override` is used for all\n[App Engine tasks][google.cloud.tasks.v2.AppEngineHttpRequest] in the\nqueue, no matter what the setting is for the [task-level\napp_engine_routing][google.cloud.tasks.v2.AppEngineHttpRequest.app_engine_routing].\n</pre>\n\n<code>.google.cloud.tasks.v2.AppEngineRouting app_engine_routing_override = 2;</code>\n\n@return The appEngineRoutingOverride.",
     :setter-doc
       "<pre>\nOverrides for\n[task-level\napp_engine_routing][google.cloud.tasks.v2.AppEngineHttpRequest.app_engine_routing].\nThese settings apply only to\n[App Engine tasks][google.cloud.tasks.v2.AppEngineHttpRequest] in this\nqueue. [Http tasks][google.cloud.tasks.v2.HttpRequest] are not affected.\n\nIf set, `app_engine_routing_override` is used for all\n[App Engine tasks][google.cloud.tasks.v2.AppEngineHttpRequest] in the\nqueue, no matter what the setting is for the [task-level\napp_engine_routing][google.cloud.tasks.v2.AppEngineHttpRequest.app_engine_routing].\n</pre>\n\n<code>.google.cloud.tasks.v2.AppEngineRouting app_engine_routing_override = 2;</code>"}
    :gcp.tasks.v2/AppEngineRouting]
   [:httpTarget
    {:optional true,
     :getter-doc
       "<pre>\nModifies HTTP target for HTTP tasks.\n</pre>\n\n<code>.google.cloud.tasks.v2.HttpTarget http_target = 10;</code>\n\n@return The httpTarget.",
     :setter-doc
       "<pre>\nModifies HTTP target for HTTP tasks.\n</pre>\n\n<code>.google.cloud.tasks.v2.HttpTarget http_target = 10;</code>"}
    :gcp.tasks.v2/HttpTarget]
   [:name
    {:optional true,
     :getter-doc
       "<pre>\nCaller-specified and required in\n[CreateQueue][google.cloud.tasks.v2.CloudTasks.CreateQueue], after which it\nbecomes output only.\n\nThe queue name.\n\nThe queue name must have the following format:\n`projects/PROJECT_ID/locations/LOCATION_ID/queues/QUEUE_ID`\n\n* `PROJECT_ID` can contain letters ([A-Za-z]), numbers ([0-9]),\nhyphens (-), colons (:), or periods (.).\nFor more information, see\n[Identifying\nprojects](https://cloud.google.com/resource-manager/docs/creating-managing-projects#identifying_projects)\n* `LOCATION_ID` is the canonical ID for the queue's location.\nThe list of available locations can be obtained by calling\n[ListLocations][google.cloud.location.Locations.ListLocations].\nFor more information, see https://cloud.google.com/about/locations/.\n* `QUEUE_ID` can contain letters ([A-Za-z]), numbers ([0-9]), or\nhyphens (-). The maximum length is 100 characters.\n</pre>\n\n<code>string name = 1;</code>\n\n@return The name.",
     :setter-doc
       "<pre>\nCaller-specified and required in\n[CreateQueue][google.cloud.tasks.v2.CloudTasks.CreateQueue], after which it\nbecomes output only.\n\nThe queue name.\n\nThe queue name must have the following format:\n`projects/PROJECT_ID/locations/LOCATION_ID/queues/QUEUE_ID`\n\n* `PROJECT_ID` can contain letters ([A-Za-z]), numbers ([0-9]),\nhyphens (-), colons (:), or periods (.).\nFor more information, see\n[Identifying\nprojects](https://cloud.google.com/resource-manager/docs/creating-managing-projects#identifying_projects)\n* `LOCATION_ID` is the canonical ID for the queue's location.\nThe list of available locations can be obtained by calling\n[ListLocations][google.cloud.location.Locations.ListLocations].\nFor more information, see https://cloud.google.com/about/locations/.\n* `QUEUE_ID` can contain letters ([A-Za-z]), numbers ([0-9]), or\nhyphens (-). The maximum length is 100 characters.\n</pre>\n\n<code>string name = 1;</code>\n\n@param value The name to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]
   [:purgeTime
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. The last time this queue was purged.\n\nAll tasks that were [created][google.cloud.tasks.v2.Task.create_time]\nbefore this time were purged.\n\nA queue can be purged using\n[PurgeQueue][google.cloud.tasks.v2.CloudTasks.PurgeQueue], the [App Engine\nTask Queue SDK, or the Cloud\nConsole](https://cloud.google.com/appengine/docs/standard/python/taskqueue/push/deleting-tasks-and-queues#purging_all_tasks_from_a_queue).\n\nPurge time will be truncated to the nearest microsecond. Purge\ntime will be unset if the queue has never been purged.\n</pre>\n\n<code>.google.protobuf.Timestamp purge_time = 6;</code>\n\n@return The purgeTime."}
    :gcp.foreign.com.google.protobuf/Timestamp]
   [:rateLimits
    {:optional true,
     :getter-doc
       "<pre>\nRate limits for task dispatches.\n\n[rate_limits][google.cloud.tasks.v2.Queue.rate_limits] and\n[retry_config][google.cloud.tasks.v2.Queue.retry_config] are related\nbecause they both control task attempts. However they control task attempts\nin different ways:\n\n* [rate_limits][google.cloud.tasks.v2.Queue.rate_limits] controls the total\nrate of\ndispatches from a queue (i.e. all traffic dispatched from the\nqueue, regardless of whether the dispatch is from a first\nattempt or a retry).\n* [retry_config][google.cloud.tasks.v2.Queue.retry_config] controls what\nhappens to a\nparticular task after its first attempt fails. That is,\n[retry_config][google.cloud.tasks.v2.Queue.retry_config] controls task\nretries (the second attempt, third attempt, etc).\n\nThe queue's actual dispatch rate is the result of:\n\n* Number of tasks in the queue\n* User-specified throttling:\n[rate_limits][google.cloud.tasks.v2.Queue.rate_limits],\n[retry_config][google.cloud.tasks.v2.Queue.retry_config], and the\n[queue's state][google.cloud.tasks.v2.Queue.state].\n* System throttling due to `429` (Too Many Requests) or `503` (Service\nUnavailable) responses from the worker, high error rates, or to smooth\nsudden large traffic spikes.\n</pre>\n\n<code>.google.cloud.tasks.v2.RateLimits rate_limits = 3;</code>\n\n@return The rateLimits.",
     :setter-doc
       "<pre>\nRate limits for task dispatches.\n\n[rate_limits][google.cloud.tasks.v2.Queue.rate_limits] and\n[retry_config][google.cloud.tasks.v2.Queue.retry_config] are related\nbecause they both control task attempts. However they control task attempts\nin different ways:\n\n* [rate_limits][google.cloud.tasks.v2.Queue.rate_limits] controls the total\nrate of\ndispatches from a queue (i.e. all traffic dispatched from the\nqueue, regardless of whether the dispatch is from a first\nattempt or a retry).\n* [retry_config][google.cloud.tasks.v2.Queue.retry_config] controls what\nhappens to a\nparticular task after its first attempt fails. That is,\n[retry_config][google.cloud.tasks.v2.Queue.retry_config] controls task\nretries (the second attempt, third attempt, etc).\n\nThe queue's actual dispatch rate is the result of:\n\n* Number of tasks in the queue\n* User-specified throttling:\n[rate_limits][google.cloud.tasks.v2.Queue.rate_limits],\n[retry_config][google.cloud.tasks.v2.Queue.retry_config], and the\n[queue's state][google.cloud.tasks.v2.Queue.state].\n* System throttling due to `429` (Too Many Requests) or `503` (Service\nUnavailable) responses from the worker, high error rates, or to smooth\nsudden large traffic spikes.\n</pre>\n\n<code>.google.cloud.tasks.v2.RateLimits rate_limits = 3;</code>"}
    :gcp.tasks.v2/RateLimits]
   [:retryConfig
    {:optional true,
     :getter-doc
       "<pre>\nSettings that determine the retry behavior.\n\n* For tasks created using Cloud Tasks: the queue-level retry settings\napply to all tasks in the queue that were created using Cloud Tasks.\nRetry settings cannot be set on individual tasks.\n* For tasks created using the App Engine SDK: the queue-level retry\nsettings apply to all tasks in the queue which do not have retry settings\nexplicitly set on the task and were created by the App Engine SDK. See\n[App Engine\ndocumentation](https://cloud.google.com/appengine/docs/standard/python/taskqueue/push/retrying-tasks).\n</pre>\n\n<code>.google.cloud.tasks.v2.RetryConfig retry_config = 4;</code>\n\n@return The retryConfig.",
     :setter-doc
       "<pre>\nSettings that determine the retry behavior.\n\n* For tasks created using Cloud Tasks: the queue-level retry settings\napply to all tasks in the queue that were created using Cloud Tasks.\nRetry settings cannot be set on individual tasks.\n* For tasks created using the App Engine SDK: the queue-level retry\nsettings apply to all tasks in the queue which do not have retry settings\nexplicitly set on the task and were created by the App Engine SDK. See\n[App Engine\ndocumentation](https://cloud.google.com/appengine/docs/standard/python/taskqueue/push/retrying-tasks).\n</pre>\n\n<code>.google.cloud.tasks.v2.RetryConfig retry_config = 4;</code>"}
    :gcp.tasks.v2/RetryConfig]
   [:stackdriverLoggingConfig
    {:optional true,
     :getter-doc
       "<pre>\nConfiguration options for writing logs to\n[Stackdriver Logging](https://cloud.google.com/logging/docs/). If this\nfield is unset, then no logs are written.\n</pre>\n\n<code>.google.cloud.tasks.v2.StackdriverLoggingConfig stackdriver_logging_config = 9;</code>\n\n@return The stackdriverLoggingConfig.",
     :setter-doc
       "<pre>\nConfiguration options for writing logs to\n[Stackdriver Logging](https://cloud.google.com/logging/docs/). If this\nfield is unset, then no logs are written.\n</pre>\n\n<code>.google.cloud.tasks.v2.StackdriverLoggingConfig stackdriver_logging_config = 9;</code>"}
    :gcp.tasks.v2/StackdriverLoggingConfig]
   [:state
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. The state of the queue.\n\n`state` can only be changed by calling\n[PauseQueue][google.cloud.tasks.v2.CloudTasks.PauseQueue],\n[ResumeQueue][google.cloud.tasks.v2.CloudTasks.ResumeQueue], or uploading\n[queue.yaml/xml](https://cloud.google.com/appengine/docs/python/config/queueref).\n[UpdateQueue][google.cloud.tasks.v2.CloudTasks.UpdateQueue] cannot be used\nto change `state`.\n</pre>\n\n<code>.google.cloud.tasks.v2.Queue.State state = 5;</code>\n\n@return The state."}
    [:enum {:closed true} "STATE_UNSPECIFIED" "RUNNING" "PAUSED" "DISABLED"]]])

(global/include-registry! "gcp.tasks.v2.Queue"
                          {:gcp.tasks.v2/Queue schema,
                           :gcp.tasks.v2/Queue.State State-schema})