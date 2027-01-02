;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.run.v2.TaskAttemptResult
  {:doc
     "Result of a task attempt.\n\nProtobuf type `google.cloud.run.v2.TaskAttemptResult`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.run.v2.TaskAttemptResult"
   :gcp.dev/certification
     {:base-seed 1798842888864
      :manifest "2ad371e3-8fca-5274-85f8-56b6923093d1"
      :passed-stages
        {:smoke 1798842888864 :standard 1798842888865 :stress 1798842888866}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:34:48.874447093Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get int let some? when])
  (:require [gcp.foreign.com.google.rpc :as rpc]
            [gcp.global :as global])
  (:import [com.google.cloud.run.v2 TaskAttemptResult TaskAttemptResult$Builder]
           [com.google.rpc Status]))

(declare from-edn to-edn)

(defn ^TaskAttemptResult from-edn
  [arg]
  (global/strict! :gcp.run.v2/TaskAttemptResult arg :from-edn)
  (let [builder (TaskAttemptResult/newBuilder)]
    (when (some? (get arg :exitCode))
      (.setExitCode builder (int (get arg :exitCode))))
    (when (some? (get arg :status))
      (.setStatus builder (rpc/Status-from-edn (get arg :status))))
    (when (some? (get arg :termSignal))
      (.setTermSignal builder (int (get arg :termSignal))))
    (.build builder)))

(defn to-edn
  [^TaskAttemptResult arg]
  (when arg
    (let [res (cond-> {}
                (.getExitCode arg) (assoc :exitCode (.getExitCode arg))
                (.hasStatus arg) (assoc :status
                                   (rpc/Status-to-edn (.getStatus arg)))
                (.getTermSignal arg) (assoc :termSignal (.getTermSignal arg)))]
      (global/strict! :gcp.run.v2/TaskAttemptResult res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Result of a task attempt.\n\nProtobuf type `google.cloud.run.v2.TaskAttemptResult`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.run.v2/TaskAttemptResult}
   [:exitCode
    {:optional true,
     :read-only true,
     :doc
       "Output only. The exit code of this attempt.\nThis may be unset if the container was unable to exit cleanly with a code\ndue to some other failure.\nSee status field for possible failure details.\n\nAt most one of exit_code or term_signal will be set.\n\n`int32 exit_code = 2 [(.google.api.field_behavior) = OUTPUT_ONLY];`"}
    :i32]
   [:status
    {:optional true,
     :read-only true,
     :doc
       "Output only. The status of this attempt.\nIf the status code is OK, then the attempt succeeded.\n\n`.google.rpc.Status status = 1 [(.google.api.field_behavior) = OUTPUT_ONLY];`"}
    :gcp.foreign.com.google.rpc/Status]
   [:termSignal
    {:optional true,
     :read-only true,
     :doc
       "Output only. Termination signal of the container. This is set to non-zero\nif the container is terminated by the system.\n\nAt most one of exit_code or term_signal will be set.\n\n`int32 term_signal = 3 [(.google.api.field_behavior) = OUTPUT_ONLY];`"}
    :i32]])

(global/include-registry! "gcp.run.v2.TaskAttemptResult"
                          {:gcp.run.v2/TaskAttemptResult schema})