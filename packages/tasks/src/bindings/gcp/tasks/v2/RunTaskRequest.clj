;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.tasks.v2.RunTaskRequest
  {:doc
     "<pre>\nRequest message for forcing a task to run now using\n[RunTask][google.cloud.tasks.v2.CloudTasks.RunTask].\n</pre>\n\nProtobuf type {@code google.cloud.tasks.v2.RunTaskRequest}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.tasks.v2.RunTaskRequest"
   :gcp.dev/certification
     {:base-seed 1798637274183
      :manifest "245524ab-e3d3-55c1-aafe-0b9f4447f1c9"
      :passed-stages
        {:smoke 1798637274183 :standard 1798637274184 :stress 1798637274185}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:54.187978682Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let some? when])
  (:require [gcp.global :as global])
  (:import [com.google.cloud.tasks.v2 RunTaskRequest RunTaskRequest$Builder
            Task$View]))

(declare from-edn to-edn)

(defn ^RunTaskRequest from-edn
  [arg]
  (global/strict! :gcp.tasks.v2/RunTaskRequest arg :from-edn)
  (let [builder (RunTaskRequest/newBuilder)]
    (when (some? (get arg :name)) (.setName builder (get arg :name)))
    (when (some? (get arg :responseView))
      (.setResponseView builder (Task$View/valueOf (get arg :responseView))))
    (.build builder)))

(defn to-edn
  [^RunTaskRequest arg]
  (when arg
    (let [res (cond-> {:name (.getName arg)}
                (.getResponseView arg) (assoc :responseView
                                         (.name (.getResponseView arg))))]
      (global/strict! :gcp.tasks.v2/RunTaskRequest res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nRequest message for forcing a task to run now using\n[RunTask][google.cloud.tasks.v2.CloudTasks.RunTask].\n</pre>\n\nProtobuf type {@code google.cloud.tasks.v2.RunTaskRequest}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.tasks.v2/RunTaskRequest}
   [:name
    {:getter-doc
       "<pre>\nRequired. The task name. For example:\n`projects/PROJECT_ID/locations/LOCATION_ID/queues/QUEUE_ID/tasks/TASK_ID`\n</pre>\n\n<code>\nstring name = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }\n</code>\n\n@return The name.",
     :setter-doc
       "<pre>\nRequired. The task name. For example:\n`projects/PROJECT_ID/locations/LOCATION_ID/queues/QUEUE_ID/tasks/TASK_ID`\n</pre>\n\n<code>\nstring name = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }\n</code>\n\n@param value The name to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]
   [:responseView
    {:optional true,
     :getter-doc
       "<pre>\nThe response_view specifies which subset of the\n[Task][google.cloud.tasks.v2.Task] will be returned.\n\nBy default response_view is [BASIC][google.cloud.tasks.v2.Task.View.BASIC];\nnot all information is retrieved by default because some data, such as\npayloads, might be desirable to return only when needed because\nof its large size or because of the sensitivity of data that it\ncontains.\n\nAuthorization for [FULL][google.cloud.tasks.v2.Task.View.FULL] requires\n`cloudtasks.tasks.fullView` [Google IAM](https://cloud.google.com/iam/)\npermission on the [Task][google.cloud.tasks.v2.Task] resource.\n</pre>\n\n<code>.google.cloud.tasks.v2.Task.View response_view = 2;</code>\n\n@return The responseView.",
     :setter-doc
       "<pre>\nThe response_view specifies which subset of the\n[Task][google.cloud.tasks.v2.Task] will be returned.\n\nBy default response_view is [BASIC][google.cloud.tasks.v2.Task.View.BASIC];\nnot all information is retrieved by default because some data, such as\npayloads, might be desirable to return only when needed because\nof its large size or because of the sensitivity of data that it\ncontains.\n\nAuthorization for [FULL][google.cloud.tasks.v2.Task.View.FULL] requires\n`cloudtasks.tasks.fullView` [Google IAM](https://cloud.google.com/iam/)\npermission on the [Task][google.cloud.tasks.v2.Task] resource.\n</pre>\n\n<code>.google.cloud.tasks.v2.Task.View response_view = 2;</code>\n\n@param value The responseView to set.\n@return This builder for chaining."}
    [:enum {:closed true} "VIEW_UNSPECIFIED" "BASIC" "FULL"]]])

(global/include-registry! "gcp.tasks.v2.RunTaskRequest"
                          {:gcp.tasks.v2/RunTaskRequest schema})