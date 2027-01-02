;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.tasks.v2.Attempt
  {:doc
     "The status of a task attempt.\n\nProtobuf type `google.cloud.tasks.v2.Attempt`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.tasks.v2.Attempt"
   :gcp.dev/certification
     {:base-seed 1798842903505
      :manifest "245524ab-e3d3-55c1-aafe-0b9f4447f1c9"
      :passed-stages
        {:smoke 1798842903505 :standard 1798842903506 :stress 1798842903507}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:35:03.516980351Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let some? when])
  (:require [gcp.foreign.com.google.protobuf :as protobuf]
            [gcp.foreign.com.google.rpc :as rpc]
            [gcp.global :as global])
  (:import [com.google.cloud.tasks.v2 Attempt Attempt$Builder]
           [com.google.protobuf Timestamp]
           [com.google.rpc Status]))

(declare from-edn to-edn)

(defn ^Attempt from-edn
  [arg]
  (global/strict! :gcp.tasks.v2/Attempt arg :from-edn)
  (let [builder (Attempt/newBuilder)]
    (when (some? (get arg :dispatchTime))
      (.setDispatchTime builder
                        (protobuf/Timestamp-from-edn (get arg :dispatchTime))))
    (when (some? (get arg :responseStatus))
      (.setResponseStatus builder
                          (rpc/Status-from-edn (get arg :responseStatus))))
    (when (some? (get arg :responseTime))
      (.setResponseTime builder
                        (protobuf/Timestamp-from-edn (get arg :responseTime))))
    (when (some? (get arg :scheduleTime))
      (.setScheduleTime builder
                        (protobuf/Timestamp-from-edn (get arg :scheduleTime))))
    (.build builder)))

(defn to-edn
  [^Attempt arg]
  (when arg
    (let [res (cond-> {}
                (.hasDispatchTime arg) (assoc :dispatchTime
                                         (protobuf/Timestamp-to-edn
                                           (.getDispatchTime arg)))
                (.hasResponseStatus arg) (assoc :responseStatus
                                           (rpc/Status-to-edn
                                             (.getResponseStatus arg)))
                (.hasResponseTime arg) (assoc :responseTime
                                         (protobuf/Timestamp-to-edn
                                           (.getResponseTime arg)))
                (.hasScheduleTime arg) (assoc :scheduleTime
                                         (protobuf/Timestamp-to-edn
                                           (.getScheduleTime arg))))]
      (global/strict! :gcp.tasks.v2/Attempt res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "The status of a task attempt.\n\nProtobuf type `google.cloud.tasks.v2.Attempt`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.tasks.v2/Attempt}
   [:dispatchTime
    {:optional true,
     :read-only true,
     :doc
       "Output only. The time that this attempt was dispatched.\n\n`dispatch_time` will be truncated to the nearest microsecond.\n\n`.google.protobuf.Timestamp dispatch_time = 2;`"}
    :gcp.foreign.com.google.protobuf/Timestamp]
   [:responseStatus
    {:optional true,
     :read-only true,
     :doc
       "Output only. The response from the worker for this attempt.\n\nIf `response_time` is unset, then the task has not been attempted or is\ncurrently running and the `response_status` field is meaningless.\n\n`.google.rpc.Status response_status = 4;`"}
    :gcp.foreign.com.google.rpc/Status]
   [:responseTime
    {:optional true,
     :read-only true,
     :doc
       "Output only. The time that this attempt response was received.\n\n`response_time` will be truncated to the nearest microsecond.\n\n`.google.protobuf.Timestamp response_time = 3;`"}
    :gcp.foreign.com.google.protobuf/Timestamp]
   [:scheduleTime
    {:optional true,
     :read-only true,
     :doc
       "Output only. The time that this attempt was scheduled.\n\n`schedule_time` will be truncated to the nearest microsecond.\n\n`.google.protobuf.Timestamp schedule_time = 1;`"}
    :gcp.foreign.com.google.protobuf/Timestamp]])

(global/include-registry! "gcp.tasks.v2.Attempt" {:gcp.tasks.v2/Attempt schema})