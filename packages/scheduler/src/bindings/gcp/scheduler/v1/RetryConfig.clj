;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.scheduler.v1.RetryConfig
  {:doc
     "Settings that determine the retry behavior.\n\nBy default, if a job does not complete successfully (meaning that\nan acknowledgement is not received from the handler, then it will be retried\nwith exponential backoff according to the settings in\n[RetryConfig][google.cloud.scheduler.v1.RetryConfig].\n\nProtobuf type `google.cloud.scheduler.v1.RetryConfig`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.scheduler.v1.RetryConfig"
   :gcp.dev/certification
     {:base-seed 1798842893218
      :manifest "1437b3c6-d027-566e-be0c-8d9f3459a3d0"
      :passed-stages
        {:smoke 1798842893218 :standard 1798842893219 :stress 1798842893220}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:34:53.223845070Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get int let some? when])
  (:require [gcp.foreign.com.google.protobuf :as protobuf]
            [gcp.global :as global])
  (:import [com.google.cloud.scheduler.v1 RetryConfig RetryConfig$Builder]
           [com.google.protobuf Duration]))

(declare from-edn to-edn)

(defn ^RetryConfig from-edn
  [arg]
  (global/strict! :gcp.scheduler.v1/RetryConfig arg :from-edn)
  (let [builder (RetryConfig/newBuilder)]
    (when (some? (get arg :maxBackoffDuration))
      (.setMaxBackoffDuration builder
                              (protobuf/Duration-from-edn
                                (get arg :maxBackoffDuration))))
    (when (some? (get arg :maxDoublings))
      (.setMaxDoublings builder (int (get arg :maxDoublings))))
    (when (some? (get arg :maxRetryDuration))
      (.setMaxRetryDuration builder
                            (protobuf/Duration-from-edn
                              (get arg :maxRetryDuration))))
    (when (some? (get arg :minBackoffDuration))
      (.setMinBackoffDuration builder
                              (protobuf/Duration-from-edn
                                (get arg :minBackoffDuration))))
    (when (some? (get arg :retryCount))
      (.setRetryCount builder (int (get arg :retryCount))))
    (.build builder)))

(defn to-edn
  [^RetryConfig arg]
  (when arg
    (let [res (cond-> {}
                (.hasMaxBackoffDuration arg) (assoc :maxBackoffDuration
                                               (protobuf/Duration-to-edn
                                                 (.getMaxBackoffDuration arg)))
                (.getMaxDoublings arg) (assoc :maxDoublings
                                         (.getMaxDoublings arg))
                (.hasMaxRetryDuration arg) (assoc :maxRetryDuration
                                             (protobuf/Duration-to-edn
                                               (.getMaxRetryDuration arg)))
                (.hasMinBackoffDuration arg) (assoc :minBackoffDuration
                                               (protobuf/Duration-to-edn
                                                 (.getMinBackoffDuration arg)))
                (.getRetryCount arg) (assoc :retryCount (.getRetryCount arg)))]
      (global/strict! :gcp.scheduler.v1/RetryConfig res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Settings that determine the retry behavior.\n\nBy default, if a job does not complete successfully (meaning that\nan acknowledgement is not received from the handler, then it will be retried\nwith exponential backoff according to the settings in\n[RetryConfig][google.cloud.scheduler.v1.RetryConfig].\n\nProtobuf type `google.cloud.scheduler.v1.RetryConfig`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.scheduler.v1/RetryConfig}
   [:maxBackoffDuration
    {:optional true,
     :doc
       "The maximum amount of time to wait before retrying a job after\nit fails.\n\nThe default value of this field is 1 hour.\n\n`.google.protobuf.Duration max_backoff_duration = 4;`"}
    :gcp.foreign.com.google.protobuf/Duration]
   [:maxDoublings
    {:optional true,
     :doc
       "The time between retries will double `max_doublings` times.\n\nA job's retry interval starts at\n[min_backoff_duration][google.cloud.scheduler.v1.RetryConfig.min_backoff_duration],\nthen doubles `max_doublings` times, then increases linearly, and finally\nretries at intervals of\n[max_backoff_duration][google.cloud.scheduler.v1.RetryConfig.max_backoff_duration]\nup to [retry_count][google.cloud.scheduler.v1.RetryConfig.retry_count]\ntimes.\n\nFor example, if\n[min_backoff_duration][google.cloud.scheduler.v1.RetryConfig.min_backoff_duration]\nis 10s,\n[max_backoff_duration][google.cloud.scheduler.v1.RetryConfig.max_backoff_duration]\nis 300s, and `max_doublings` is 3, then the job will first be retried in\n10s. The retry interval will double three times, and then increase linearly\nby 2^3 * 10s.  Finally, the job will retry at intervals of\n[max_backoff_duration][google.cloud.scheduler.v1.RetryConfig.max_backoff_duration]\nuntil the job has been attempted\n[retry_count][google.cloud.scheduler.v1.RetryConfig.retry_count] times.\nThus, the requests will retry at 10s, 20s, 40s, 80s, 160s, 240s, 300s,\n300s, ....\n\nThe default value of this field is 5.\n\n`int32 max_doublings = 5;`"}
    :i32]
   [:maxRetryDuration
    {:optional true,
     :doc
       "The time limit for retrying a failed job, measured from time when an\nexecution was first attempted. If specified with\n[retry_count][google.cloud.scheduler.v1.RetryConfig.retry_count], the job\nwill be retried until both limits are reached.\n\nThe default value for max_retry_duration is zero, which means retry\nduration is unlimited.\n\n`.google.protobuf.Duration max_retry_duration = 2;`"}
    :gcp.foreign.com.google.protobuf/Duration]
   [:minBackoffDuration
    {:optional true,
     :doc
       "The minimum amount of time to wait before retrying a job after\nit fails.\n\nThe default value of this field is 5 seconds.\n\n`.google.protobuf.Duration min_backoff_duration = 3;`"}
    :gcp.foreign.com.google.protobuf/Duration]
   [:retryCount
    {:optional true,
     :doc
       "The number of attempts that the system will make to run a job using the\nexponential backoff procedure described by\n[max_doublings][google.cloud.scheduler.v1.RetryConfig.max_doublings].\n\nThe default value of retry_count is zero.\n\nIf retry_count is 0, a job attempt will not be retried if\nit fails. Instead the Cloud Scheduler system will wait for the\nnext scheduled execution time. Setting retry_count to 0 does not prevent\nfailed jobs from running according to schedule after the failure.\n\nIf retry_count is set to a non-zero number then Cloud Scheduler\nwill retry failed attempts, using exponential backoff,\nretry_count times, or until the next scheduled execution time,\nwhichever comes first.\n\nValues greater than 5 and negative values are not allowed.\n\n`int32 retry_count = 1;`"}
    :i32]])

(global/include-registry! "gcp.scheduler.v1.RetryConfig"
                          {:gcp.scheduler.v1/RetryConfig schema})