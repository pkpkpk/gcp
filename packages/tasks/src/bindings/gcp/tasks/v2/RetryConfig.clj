;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.tasks.v2.RetryConfig
  {:doc
     "<pre>\nRetry config.\n\nThese settings determine when a failed task attempt is retried.\n</pre>\n\nProtobuf type {@code google.cloud.tasks.v2.RetryConfig}"
   :file-git-sha "3ece96405896145d50509b549580389cd8a3503a"
   :fqcn "com.google.cloud.tasks.v2.RetryConfig"
   :gcp.dev/certification
     {:base-seed 1798637273014
      :manifest "245524ab-e3d3-55c1-aafe-0b9f4447f1c9"
      :passed-stages
        {:smoke 1798637273014 :standard 1798637273015 :stress 1798637273016}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:53.018813782Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get int let some? when])
  (:require [gcp.foreign.com.google.protobuf :as protobuf]
            [gcp.global :as global])
  (:import [com.google.cloud.tasks.v2 RetryConfig RetryConfig$Builder]
           [com.google.protobuf Duration]))

(declare from-edn to-edn)

(defn ^RetryConfig from-edn
  [arg]
  (global/strict! :gcp.tasks.v2/RetryConfig arg :from-edn)
  (let [builder (RetryConfig/newBuilder)]
    (when (some? (get arg :maxAttempts))
      (.setMaxAttempts builder (int (get arg :maxAttempts))))
    (when (some? (get arg :maxBackoff))
      (.setMaxBackoff builder
                      (protobuf/Duration-from-edn (get arg :maxBackoff))))
    (when (some? (get arg :maxDoublings))
      (.setMaxDoublings builder (int (get arg :maxDoublings))))
    (when (some? (get arg :maxRetryDuration))
      (.setMaxRetryDuration builder
                            (protobuf/Duration-from-edn
                              (get arg :maxRetryDuration))))
    (when (some? (get arg :minBackoff))
      (.setMinBackoff builder
                      (protobuf/Duration-from-edn (get arg :minBackoff))))
    (.build builder)))

(defn to-edn
  [^RetryConfig arg]
  (when arg
    (let [res (cond-> {}
                (.getMaxAttempts arg) (assoc :maxAttempts (.getMaxAttempts arg))
                (.hasMaxBackoff arg) (assoc :maxBackoff
                                       (protobuf/Duration-to-edn (.getMaxBackoff
                                                                   arg)))
                (.getMaxDoublings arg) (assoc :maxDoublings
                                         (.getMaxDoublings arg))
                (.hasMaxRetryDuration arg) (assoc :maxRetryDuration
                                             (protobuf/Duration-to-edn
                                               (.getMaxRetryDuration arg)))
                (.hasMinBackoff arg) (assoc :minBackoff
                                       (protobuf/Duration-to-edn (.getMinBackoff
                                                                   arg))))]
      (global/strict! :gcp.tasks.v2/RetryConfig res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nRetry config.\n\nThese settings determine when a failed task attempt is retried.\n</pre>\n\nProtobuf type {@code google.cloud.tasks.v2.RetryConfig}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.tasks.v2/RetryConfig}
   [:maxAttempts
    {:optional true,
     :getter-doc
       "<pre>\nNumber of attempts per task, including the first attempt. (If the\nfirst attempt fails, there will be `max_attempts - 1` retries.)\n\nMust be greater than or equal to -1, which indicates unlimited attempts.\n\n\nCloud Tasks stops retrying only when `max_attempts` and\n`max_retry_duration` are both satisfied, or when the task is successfully\nexecuted. When the task has been attempted\n`max_attempts` times and when the `max_retry_duration` time has passed, no\nfurther attempts are made, and the task is deleted. If `max_attempts` is\nset to -1 and `max_retry_duration` is set to 0, the task is retried\nuntil the [maximum task\nretention](https://docs.cloud.google.com/tasks/docs/quotas#limits) limit is\nreached.\n\nIf unspecified when the queue is created, Cloud Tasks will pick the\ndefault.\n\nThis field has the same meaning as\n[task_retry_limit in\nqueue.yaml/xml](https://cloud.google.com/appengine/docs/standard/python/config/queueref#retry_parameters).\n</pre>\n\n<code>int32 max_attempts = 1;</code>\n\n@return The maxAttempts.",
     :setter-doc
       "<pre>\nNumber of attempts per task, including the first attempt. (If the\nfirst attempt fails, there will be `max_attempts - 1` retries.)\n\nMust be greater than or equal to -1, which indicates unlimited attempts.\n\n\nCloud Tasks stops retrying only when `max_attempts` and\n`max_retry_duration` are both satisfied, or when the task is successfully\nexecuted. When the task has been attempted\n`max_attempts` times and when the `max_retry_duration` time has passed, no\nfurther attempts are made, and the task is deleted. If `max_attempts` is\nset to -1 and `max_retry_duration` is set to 0, the task is retried\nuntil the [maximum task\nretention](https://docs.cloud.google.com/tasks/docs/quotas#limits) limit is\nreached.\n\nIf unspecified when the queue is created, Cloud Tasks will pick the\ndefault.\n\nThis field has the same meaning as\n[task_retry_limit in\nqueue.yaml/xml](https://cloud.google.com/appengine/docs/standard/python/config/queueref#retry_parameters).\n</pre>\n\n<code>int32 max_attempts = 1;</code>\n\n@param value The maxAttempts to set.\n@return This builder for chaining."}
    :i32]
   [:maxBackoff
    {:optional true,
     :getter-doc
       "<pre>\nA task will be [scheduled][google.cloud.tasks.v2.Task.schedule_time] for\nretry between [min_backoff][google.cloud.tasks.v2.RetryConfig.min_backoff]\nand [max_backoff][google.cloud.tasks.v2.RetryConfig.max_backoff] duration\nafter it fails, if the queue's\n[RetryConfig][google.cloud.tasks.v2.RetryConfig] specifies that the task\nshould be retried.\n\n\nThe value must be given as a string that indicates the length of time\n(in seconds) followed by `s` (for \"seconds\"). For more information on the\nformat, see the documentation for\n[Duration](https://protobuf.dev/reference/protobuf/google.protobuf/#duration).\n`max_backoff` will be truncated to the nearest second.\n\nIf unspecified when the queue is created, Cloud Tasks will pick the\ndefault.\n\nThis field has the same meaning as\n[max_backoff_seconds in\nqueue.yaml/xml](https://cloud.google.com/appengine/docs/standard/python/config/queueref#retry_parameters).\n</pre>\n\n<code>.google.protobuf.Duration max_backoff = 4;</code>\n\n@return The maxBackoff.",
     :setter-doc
       "<pre>\nA task will be [scheduled][google.cloud.tasks.v2.Task.schedule_time] for\nretry between [min_backoff][google.cloud.tasks.v2.RetryConfig.min_backoff]\nand [max_backoff][google.cloud.tasks.v2.RetryConfig.max_backoff] duration\nafter it fails, if the queue's\n[RetryConfig][google.cloud.tasks.v2.RetryConfig] specifies that the task\nshould be retried.\n\n\nThe value must be given as a string that indicates the length of time\n(in seconds) followed by `s` (for \"seconds\"). For more information on the\nformat, see the documentation for\n[Duration](https://protobuf.dev/reference/protobuf/google.protobuf/#duration).\n`max_backoff` will be truncated to the nearest second.\n\nIf unspecified when the queue is created, Cloud Tasks will pick the\ndefault.\n\nThis field has the same meaning as\n[max_backoff_seconds in\nqueue.yaml/xml](https://cloud.google.com/appengine/docs/standard/python/config/queueref#retry_parameters).\n</pre>\n\n<code>.google.protobuf.Duration max_backoff = 4;</code>"}
    :gcp.foreign.com.google.protobuf/Duration]
   [:maxDoublings
    {:optional true,
     :getter-doc
       "<pre>\nThe time between retries will double `max_doublings` times.\n\nA task's retry interval starts at\n[min_backoff][google.cloud.tasks.v2.RetryConfig.min_backoff], then doubles\n`max_doublings` times, then increases linearly, and finally\nretries at intervals of\n[max_backoff][google.cloud.tasks.v2.RetryConfig.max_backoff] up to\n[max_attempts][google.cloud.tasks.v2.RetryConfig.max_attempts] times.\n\nFor example, if\n[min_backoff][google.cloud.tasks.v2.RetryConfig.min_backoff] is 10s,\n[max_backoff][google.cloud.tasks.v2.RetryConfig.max_backoff] is 300s, and\n`max_doublings` is 3, then the a task will first be retried in\n10s. The retry interval will double three times, and then\nincrease linearly by 2^3 * 10s.  Finally, the task will retry at\nintervals of [max_backoff][google.cloud.tasks.v2.RetryConfig.max_backoff]\nuntil the task has been attempted\n[max_attempts][google.cloud.tasks.v2.RetryConfig.max_attempts] times. Thus,\nthe requests will retry at 10s, 20s, 40s, 80s, 160s, 240s, 300s, 300s, ....\n\nIf unspecified when the queue is created, Cloud Tasks will pick the\ndefault.\n\n\nThis field has the same meaning as\n[max_doublings in\nqueue.yaml/xml](https://cloud.google.com/appengine/docs/standard/python/config/queueref#retry_parameters).\n</pre>\n\n<code>int32 max_doublings = 5;</code>\n\n@return The maxDoublings.",
     :setter-doc
       "<pre>\nThe time between retries will double `max_doublings` times.\n\nA task's retry interval starts at\n[min_backoff][google.cloud.tasks.v2.RetryConfig.min_backoff], then doubles\n`max_doublings` times, then increases linearly, and finally\nretries at intervals of\n[max_backoff][google.cloud.tasks.v2.RetryConfig.max_backoff] up to\n[max_attempts][google.cloud.tasks.v2.RetryConfig.max_attempts] times.\n\nFor example, if\n[min_backoff][google.cloud.tasks.v2.RetryConfig.min_backoff] is 10s,\n[max_backoff][google.cloud.tasks.v2.RetryConfig.max_backoff] is 300s, and\n`max_doublings` is 3, then the a task will first be retried in\n10s. The retry interval will double three times, and then\nincrease linearly by 2^3 * 10s.  Finally, the task will retry at\nintervals of [max_backoff][google.cloud.tasks.v2.RetryConfig.max_backoff]\nuntil the task has been attempted\n[max_attempts][google.cloud.tasks.v2.RetryConfig.max_attempts] times. Thus,\nthe requests will retry at 10s, 20s, 40s, 80s, 160s, 240s, 300s, 300s, ....\n\nIf unspecified when the queue is created, Cloud Tasks will pick the\ndefault.\n\n\nThis field has the same meaning as\n[max_doublings in\nqueue.yaml/xml](https://cloud.google.com/appengine/docs/standard/python/config/queueref#retry_parameters).\n</pre>\n\n<code>int32 max_doublings = 5;</code>\n\n@param value The maxDoublings to set.\n@return This builder for chaining."}
    :i32]
   [:maxRetryDuration
    {:optional true,
     :getter-doc
       "<pre>\nIf positive, `max_retry_duration` specifies the time limit for\nretrying a failed task, measured from when the task was first\nattempted. Once `max_retry_duration` time has passed *and* the\ntask has been attempted\n[max_attempts][google.cloud.tasks.v2.RetryConfig.max_attempts] times, no\nfurther attempts are made and the task is deleted.\n\nA zero (0) indicates an unlimited duration, up to the\n[maximum task\nretention](https://docs.cloud.google.com/tasks/docs/quotas#limits) limit.\n\n\nThe value must be given as a string that indicates the length of time\n(in seconds) followed by `s` (for \"seconds\"). For the maximum possible\nvalue or the format, see the documentation for\n[Duration](https://protobuf.dev/reference/protobuf/google.protobuf/#duration).\n`max_retry_duration` will be truncated to the nearest second.\n\nIf unspecified when the queue is created, Cloud Tasks will pick the\ndefault.\n\nThis field has the same meaning as\n[task_age_limit in\nqueue.yaml/xml](https://cloud.google.com/appengine/docs/standard/python/config/queueref#retry_parameters).\n</pre>\n\n<code>.google.protobuf.Duration max_retry_duration = 2;</code>\n\n@return The maxRetryDuration.",
     :setter-doc
       "<pre>\nIf positive, `max_retry_duration` specifies the time limit for\nretrying a failed task, measured from when the task was first\nattempted. Once `max_retry_duration` time has passed *and* the\ntask has been attempted\n[max_attempts][google.cloud.tasks.v2.RetryConfig.max_attempts] times, no\nfurther attempts are made and the task is deleted.\n\nA zero (0) indicates an unlimited duration, up to the\n[maximum task\nretention](https://docs.cloud.google.com/tasks/docs/quotas#limits) limit.\n\n\nThe value must be given as a string that indicates the length of time\n(in seconds) followed by `s` (for \"seconds\"). For the maximum possible\nvalue or the format, see the documentation for\n[Duration](https://protobuf.dev/reference/protobuf/google.protobuf/#duration).\n`max_retry_duration` will be truncated to the nearest second.\n\nIf unspecified when the queue is created, Cloud Tasks will pick the\ndefault.\n\nThis field has the same meaning as\n[task_age_limit in\nqueue.yaml/xml](https://cloud.google.com/appengine/docs/standard/python/config/queueref#retry_parameters).\n</pre>\n\n<code>.google.protobuf.Duration max_retry_duration = 2;</code>"}
    :gcp.foreign.com.google.protobuf/Duration]
   [:minBackoff
    {:optional true,
     :getter-doc
       "<pre>\nA task will be [scheduled][google.cloud.tasks.v2.Task.schedule_time] for\nretry between [min_backoff][google.cloud.tasks.v2.RetryConfig.min_backoff]\nand [max_backoff][google.cloud.tasks.v2.RetryConfig.max_backoff] duration\nafter it fails, if the queue's\n[RetryConfig][google.cloud.tasks.v2.RetryConfig] specifies that the task\nshould be retried.\n\n\nThe value must be given as a string that indicates the length of time\n(in seconds) followed by `s` (for \"seconds\"). For more information on the\nformat, see the documentation for\n[Duration](https://protobuf.dev/reference/protobuf/google.protobuf/#duration).\n`min_backoff` will be truncated to the nearest second.\n\nIf unspecified when the queue is created, Cloud Tasks will pick the\ndefault.\n\nThis field has the same meaning as\n[min_backoff_seconds in\nqueue.yaml/xml](https://cloud.google.com/appengine/docs/standard/python/config/queueref#retry_parameters).\n</pre>\n\n<code>.google.protobuf.Duration min_backoff = 3;</code>\n\n@return The minBackoff.",
     :setter-doc
       "<pre>\nA task will be [scheduled][google.cloud.tasks.v2.Task.schedule_time] for\nretry between [min_backoff][google.cloud.tasks.v2.RetryConfig.min_backoff]\nand [max_backoff][google.cloud.tasks.v2.RetryConfig.max_backoff] duration\nafter it fails, if the queue's\n[RetryConfig][google.cloud.tasks.v2.RetryConfig] specifies that the task\nshould be retried.\n\n\nThe value must be given as a string that indicates the length of time\n(in seconds) followed by `s` (for \"seconds\"). For more information on the\nformat, see the documentation for\n[Duration](https://protobuf.dev/reference/protobuf/google.protobuf/#duration).\n`min_backoff` will be truncated to the nearest second.\n\nIf unspecified when the queue is created, Cloud Tasks will pick the\ndefault.\n\nThis field has the same meaning as\n[min_backoff_seconds in\nqueue.yaml/xml](https://cloud.google.com/appengine/docs/standard/python/config/queueref#retry_parameters).\n</pre>\n\n<code>.google.protobuf.Duration min_backoff = 3;</code>"}
    :gcp.foreign.com.google.protobuf/Duration]])

(global/include-registry! "gcp.tasks.v2.RetryConfig"
                          {:gcp.tasks.v2/RetryConfig schema})