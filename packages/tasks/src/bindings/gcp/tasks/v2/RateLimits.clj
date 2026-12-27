;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.tasks.v2.RateLimits
  {:doc
     "<pre>\nRate limits.\n\nThis message determines the maximum rate that tasks can be dispatched by a\nqueue, regardless of whether the dispatch is a first task attempt or a retry.\n\nNote: The debugging command,\n[RunTask][google.cloud.tasks.v2.CloudTasks.RunTask], will run a task even if\nthe queue has reached its [RateLimits][google.cloud.tasks.v2.RateLimits].\n</pre>\n\nProtobuf type {@code google.cloud.tasks.v2.RateLimits}"
   :file-git-sha "3ece96405896145d50509b549580389cd8a3503a"
   :fqcn "com.google.cloud.tasks.v2.RateLimits"
   :gcp.dev/certification
     {:base-seed 1798409835981
      :manifest "245524ab-e3d3-55c1-aafe-0b9f4447f1c9"
      :passed-stages
        {:smoke 1798409835981 :standard 1798409835982 :stress 1798409835983}
      :protocol-hash
        "d7f465afe14d283333d0b500bc76bec60270d776c51cc012968b75af9ed60136"
      :timestamp "2026-12-27T22:17:19.561289432Z"}}
  (:require [gcp.global :as global])
  (:import [com.google.cloud.tasks.v2 RateLimits RateLimits$Builder]))

(declare from-edn to-edn)

(defn ^RateLimits from-edn
  [arg]
  (global/strict! :gcp.tasks.v2/RateLimits arg :from-edn)
  (let [builder (RateLimits/newBuilder)]
    (when (some? (get arg :maxBurstSize))
      (.setMaxBurstSize builder (int (get arg :maxBurstSize))))
    (when (some? (get arg :maxConcurrentDispatches))
      (.setMaxConcurrentDispatches builder
                                   (int (get arg :maxConcurrentDispatches))))
    (when (some? (get arg :maxDispatchesPerSecond))
      (.setMaxDispatchesPerSecond builder
                                  (double (get arg :maxDispatchesPerSecond))))
    (.build builder)))

(defn to-edn
  [^RateLimits arg]
  {:post [(global/strict! :gcp.tasks.v2/RateLimits % :to-edn)]}
  (when arg
    (cond-> {}
      (.getMaxBurstSize arg) (assoc :maxBurstSize (.getMaxBurstSize arg))
      (.getMaxConcurrentDispatches arg) (assoc :maxConcurrentDispatches
                                          (.getMaxConcurrentDispatches arg))
      (.getMaxDispatchesPerSecond arg) (assoc :maxDispatchesPerSecond
                                         (.getMaxDispatchesPerSecond arg)))))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nRate limits.\n\nThis message determines the maximum rate that tasks can be dispatched by a\nqueue, regardless of whether the dispatch is a first task attempt or a retry.\n\nNote: The debugging command,\n[RunTask][google.cloud.tasks.v2.CloudTasks.RunTask], will run a task even if\nthe queue has reached its [RateLimits][google.cloud.tasks.v2.RateLimits].\n</pre>\n\nProtobuf type {@code google.cloud.tasks.v2.RateLimits}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.tasks.v2/RateLimits}
   [:maxBurstSize
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. The max burst size.\n\nMax burst size limits how fast tasks in queue are processed when\nmany tasks are in the queue and the rate is high. This field\nallows the queue to have a high rate so processing starts shortly\nafter a task is enqueued, but still limits resource usage when\nmany tasks are enqueued in a short period of time.\n\nThe [token bucket](https://wikipedia.org/wiki/Token_Bucket)\nalgorithm is used to control the rate of task dispatches. Each\nqueue has a token bucket that holds tokens, up to the maximum\nspecified by `max_burst_size`. Each time a task is dispatched, a\ntoken is removed from the bucket. Tasks will be dispatched until\nthe queue's bucket runs out of tokens. The bucket will be\ncontinuously refilled with new tokens based on\n`max_dispatches_per_second`.\n\nCloud Tasks automatically sets an appropriate `max_burst_size` based\non the value of `max_dispatches_per_second`. The value is dynamically\noptimized to ensure queue stability and throughput. It is generally at\nleast equal to `max_dispatches_per_second` but might be higher to\naccommodate bursts of traffic.\n\nFor queues that were created or updated using\n`queue.yaml/xml`, `max_burst_size` is equal to\n[bucket_size](https://cloud.google.com/appengine/docs/standard/python/config/queueref#bucket_size).\nSince `max_burst_size` is output only, if\n[UpdateQueue][google.cloud.tasks.v2.CloudTasks.UpdateQueue] is called on a\nqueue created by `queue.yaml/xml`, `max_burst_size` will be reset based on\nthe value of `max_dispatches_per_second`, regardless of whether\n`max_dispatches_per_second` is updated.\n</pre>\n\n<code>int32 max_burst_size = 2;</code>\n\n@return The maxBurstSize."}
    :i32]
   [:maxConcurrentDispatches
    {:optional true,
     :getter-doc
       "<pre>\nThe maximum number of concurrent tasks that Cloud Tasks allows\nto be dispatched for this queue. After this threshold has been\nreached, Cloud Tasks stops dispatching tasks until the number of\nconcurrent requests decreases.\n\nIf unspecified when the queue is created, Cloud Tasks will pick the\ndefault.\n\n\nThe maximum allowed value is 5,000.\n\n\nThis field has the same meaning as\n[max_concurrent_requests in\nqueue.yaml/xml](https://cloud.google.com/appengine/docs/standard/python/config/queueref#max_concurrent_requests).\n</pre>\n\n<code>int32 max_concurrent_dispatches = 3;</code>\n\n@return The maxConcurrentDispatches.",
     :setter-doc
       "<pre>\nThe maximum number of concurrent tasks that Cloud Tasks allows\nto be dispatched for this queue. After this threshold has been\nreached, Cloud Tasks stops dispatching tasks until the number of\nconcurrent requests decreases.\n\nIf unspecified when the queue is created, Cloud Tasks will pick the\ndefault.\n\n\nThe maximum allowed value is 5,000.\n\n\nThis field has the same meaning as\n[max_concurrent_requests in\nqueue.yaml/xml](https://cloud.google.com/appengine/docs/standard/python/config/queueref#max_concurrent_requests).\n</pre>\n\n<code>int32 max_concurrent_dispatches = 3;</code>\n\n@param value The maxConcurrentDispatches to set.\n@return This builder for chaining."}
    :i32]
   [:maxDispatchesPerSecond
    {:optional true,
     :getter-doc
       "<pre>\nThe maximum rate at which tasks are dispatched from this queue.\n\nIf unspecified when the queue is created, Cloud Tasks will pick the\ndefault.\n\nThe maximum allowed value is 500.\n\n\nThis field has the same meaning as\n[rate in\nqueue.yaml/xml](https://cloud.google.com/appengine/docs/standard/python/config/queueref#rate).\n</pre>\n\n<code>double max_dispatches_per_second = 1;</code>\n\n@return The maxDispatchesPerSecond.",
     :setter-doc
       "<pre>\nThe maximum rate at which tasks are dispatched from this queue.\n\nIf unspecified when the queue is created, Cloud Tasks will pick the\ndefault.\n\nThe maximum allowed value is 500.\n\n\nThis field has the same meaning as\n[rate in\nqueue.yaml/xml](https://cloud.google.com/appengine/docs/standard/python/config/queueref#rate).\n</pre>\n\n<code>double max_dispatches_per_second = 1;</code>\n\n@param value The maxDispatchesPerSecond to set.\n@return This builder for chaining."}
    :f64]])

(global/include-registry! "gcp.tasks.v2.RateLimits"
                          {:gcp.tasks.v2/RateLimits schema})