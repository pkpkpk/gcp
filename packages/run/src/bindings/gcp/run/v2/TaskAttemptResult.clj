;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.run.v2.TaskAttemptResult
  {:doc
     "<pre>\nResult of a task attempt.\n</pre>\n\nProtobuf type {@code google.cloud.run.v2.TaskAttemptResult}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.run.v2.TaskAttemptResult"
   :gcp.dev/certification
     {:base-seed 1798408512108
      :manifest "2ad371e3-8fca-5274-85f8-56b6923093d1"
      :passed-stages
        {:smoke 1798408512108 :standard 1798408512109 :stress 1798408512110}
      :protocol-hash
        "d7f465afe14d283333d0b500bc76bec60270d776c51cc012968b75af9ed60136"
      :timestamp "2026-12-27T21:55:14.777844190Z"}}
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
  {:post [(global/strict! :gcp.run.v2/TaskAttemptResult % :to-edn)]}
  (when arg
    (cond-> {}
      (.getExitCode arg) (assoc :exitCode (.getExitCode arg))
      (.hasStatus arg) (assoc :status (rpc/Status-to-edn (.getStatus arg)))
      (.getTermSignal arg) (assoc :termSignal (.getTermSignal arg)))))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nResult of a task attempt.\n</pre>\n\nProtobuf type {@code google.cloud.run.v2.TaskAttemptResult}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.run.v2/TaskAttemptResult}
   [:exitCode
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. The exit code of this attempt.\nThis may be unset if the container was unable to exit cleanly with a code\ndue to some other failure.\nSee status field for possible failure details.\n\nAt most one of exit_code or term_signal will be set.\n</pre>\n\n<code>int32 exit_code = 2 [(.google.api.field_behavior) = OUTPUT_ONLY];</code>\n\n@return The exitCode."}
    :i32]
   [:status
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. The status of this attempt.\nIf the status code is OK, then the attempt succeeded.\n</pre>\n\n<code>.google.rpc.Status status = 1 [(.google.api.field_behavior) = OUTPUT_ONLY];</code>\n\n@return The status."}
    :gcp.foreign.com.google.rpc/Status]
   [:termSignal
    {:optional true,
     :read-only true,
     :getter-doc
       "<pre>\nOutput only. Termination signal of the container. This is set to non-zero\nif the container is terminated by the system.\n\nAt most one of exit_code or term_signal will be set.\n</pre>\n\n<code>int32 term_signal = 3 [(.google.api.field_behavior) = OUTPUT_ONLY];</code>\n\n@return The termSignal."}
    :i32]])

(global/include-registry! "gcp.run.v2.TaskAttemptResult"
                          {:gcp.run.v2/TaskAttemptResult schema})