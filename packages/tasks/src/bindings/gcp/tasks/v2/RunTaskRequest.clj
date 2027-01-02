;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.tasks.v2.RunTaskRequest
  {:doc
     "Request message for forcing a task to run now using\n[RunTask][google.cloud.tasks.v2.CloudTasks.RunTask].\n\nProtobuf type `google.cloud.tasks.v2.RunTaskRequest`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.tasks.v2.RunTaskRequest"
   :gcp.dev/certification
     {:base-seed 1798842905190
      :manifest "245524ab-e3d3-55c1-aafe-0b9f4447f1c9"
      :passed-stages
        {:smoke 1798842905190 :standard 1798842905191 :stress 1798842905192}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:35:05.194419626Z"}}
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
      "Request message for forcing a task to run now using\n[RunTask][google.cloud.tasks.v2.CloudTasks.RunTask].\n\nProtobuf type `google.cloud.tasks.v2.RunTaskRequest`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.tasks.v2/RunTaskRequest}
   [:name
    {:doc
       "Required. The task name. For example:\n`projects/PROJECT_ID/locations/LOCATION_ID/queues/QUEUE_ID/tasks/TASK_ID`\n\n`string name = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }`"}
    [:string {:min 1, :gen/max 1}]]
   [:responseView
    {:optional true,
     :doc
       "The response_view specifies which subset of the\n[Task][google.cloud.tasks.v2.Task] will be returned.\n\nBy default response_view is [BASIC][google.cloud.tasks.v2.Task.View.BASIC];\nnot all information is retrieved by default because some data, such as\npayloads, might be desirable to return only when needed because\nof its large size or because of the sensitivity of data that it\ncontains.\n\nAuthorization for [FULL][google.cloud.tasks.v2.Task.View.FULL] requires\n`cloudtasks.tasks.fullView` [Google IAM](https://cloud.google.com/iam/)\npermission on the [Task][google.cloud.tasks.v2.Task] resource.\n\n`.google.cloud.tasks.v2.Task.View response_view = 2;`"}
    [:enum {:closed true} "VIEW_UNSPECIFIED" "BASIC" "FULL"]]])

(global/include-registry! "gcp.tasks.v2.RunTaskRequest"
                          {:gcp.tasks.v2/RunTaskRequest schema})