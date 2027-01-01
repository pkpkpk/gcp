;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.tasks.v2.ListTasksRequest
  {:doc
     "<pre>\nRequest message for listing tasks using\n[ListTasks][google.cloud.tasks.v2.CloudTasks.ListTasks].\n</pre>\n\nProtobuf type {@code google.cloud.tasks.v2.ListTasksRequest}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.tasks.v2.ListTasksRequest"
   :gcp.dev/certification
     {:base-seed 1798637274213
      :manifest "245524ab-e3d3-55c1-aafe-0b9f4447f1c9"
      :passed-stages
        {:smoke 1798637274213 :standard 1798637274214 :stress 1798637274215}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:54.218356122Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get int let not= some->> some?
                   when])
  (:require [gcp.global :as global])
  (:import [com.google.cloud.tasks.v2 ListTasksRequest ListTasksRequest$Builder
            Task$View]))

(declare from-edn to-edn)

(defn ^ListTasksRequest from-edn
  [arg]
  (global/strict! :gcp.tasks.v2/ListTasksRequest arg :from-edn)
  (let [builder (ListTasksRequest/newBuilder)]
    (when (some? (get arg :pageSize))
      (.setPageSize builder (int (get arg :pageSize))))
    (when (some? (get arg :pageToken))
      (.setPageToken builder (get arg :pageToken)))
    (when (some? (get arg :parent)) (.setParent builder (get arg :parent)))
    (when (some? (get arg :responseView))
      (.setResponseView builder (Task$View/valueOf (get arg :responseView))))
    (.build builder)))

(defn to-edn
  [^ListTasksRequest arg]
  (when arg
    (let [res (cond-> {:parent (.getParent arg)}
                (.getPageSize arg) (assoc :pageSize (.getPageSize arg))
                (some->> (.getPageToken arg)
                         (not= ""))
                  (assoc :pageToken (.getPageToken arg))
                (.getResponseView arg) (assoc :responseView
                                         (.name (.getResponseView arg))))]
      (global/strict! :gcp.tasks.v2/ListTasksRequest res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nRequest message for listing tasks using\n[ListTasks][google.cloud.tasks.v2.CloudTasks.ListTasks].\n</pre>\n\nProtobuf type {@code google.cloud.tasks.v2.ListTasksRequest}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.tasks.v2/ListTasksRequest}
   [:pageSize
    {:optional true,
     :getter-doc
       "<pre>\nMaximum page size.\n\nFewer tasks than requested might be returned, even if more tasks exist; use\n[next_page_token][google.cloud.tasks.v2.ListTasksResponse.next_page_token]\nin the response to determine if more tasks exist.\n\nThe maximum page size is 1000. If unspecified, the page size will be the\nmaximum.\n</pre>\n\n<code>int32 page_size = 3;</code>\n\n@return The pageSize.",
     :setter-doc
       "<pre>\nMaximum page size.\n\nFewer tasks than requested might be returned, even if more tasks exist; use\n[next_page_token][google.cloud.tasks.v2.ListTasksResponse.next_page_token]\nin the response to determine if more tasks exist.\n\nThe maximum page size is 1000. If unspecified, the page size will be the\nmaximum.\n</pre>\n\n<code>int32 page_size = 3;</code>\n\n@param value The pageSize to set.\n@return This builder for chaining."}
    :i32]
   [:pageToken
    {:optional true,
     :getter-doc
       "<pre>\nA token identifying the page of results to return.\n\nTo request the first page results, page_token must be empty. To\nrequest the next page of results, page_token must be the value of\n[next_page_token][google.cloud.tasks.v2.ListTasksResponse.next_page_token]\nreturned from the previous call to\n[ListTasks][google.cloud.tasks.v2.CloudTasks.ListTasks] method.\n\nThe page token is valid for only 2 hours.\n</pre>\n\n<code>string page_token = 4;</code>\n\n@return The pageToken.",
     :setter-doc
       "<pre>\nA token identifying the page of results to return.\n\nTo request the first page results, page_token must be empty. To\nrequest the next page of results, page_token must be the value of\n[next_page_token][google.cloud.tasks.v2.ListTasksResponse.next_page_token]\nreturned from the previous call to\n[ListTasks][google.cloud.tasks.v2.CloudTasks.ListTasks] method.\n\nThe page token is valid for only 2 hours.\n</pre>\n\n<code>string page_token = 4;</code>\n\n@param value The pageToken to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]
   [:parent
    {:getter-doc
       "<pre>\nRequired. The queue name. For example:\n`projects/PROJECT_ID/locations/LOCATION_ID/queues/QUEUE_ID`\n</pre>\n\n<code>\nstring parent = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }\n</code>\n\n@return The parent.",
     :setter-doc
       "<pre>\nRequired. The queue name. For example:\n`projects/PROJECT_ID/locations/LOCATION_ID/queues/QUEUE_ID`\n</pre>\n\n<code>\nstring parent = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }\n</code>\n\n@param value The parent to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]
   [:responseView
    {:optional true,
     :getter-doc
       "<pre>\nThe response_view specifies which subset of the\n[Task][google.cloud.tasks.v2.Task] will be returned.\n\nBy default response_view is [BASIC][google.cloud.tasks.v2.Task.View.BASIC];\nnot all information is retrieved by default because some data, such as\npayloads, might be desirable to return only when needed because\nof its large size or because of the sensitivity of data that it\ncontains.\n\nAuthorization for [FULL][google.cloud.tasks.v2.Task.View.FULL] requires\n`cloudtasks.tasks.fullView` [Google IAM](https://cloud.google.com/iam/)\npermission on the [Task][google.cloud.tasks.v2.Task] resource.\n</pre>\n\n<code>.google.cloud.tasks.v2.Task.View response_view = 2;</code>\n\n@return The responseView.",
     :setter-doc
       "<pre>\nThe response_view specifies which subset of the\n[Task][google.cloud.tasks.v2.Task] will be returned.\n\nBy default response_view is [BASIC][google.cloud.tasks.v2.Task.View.BASIC];\nnot all information is retrieved by default because some data, such as\npayloads, might be desirable to return only when needed because\nof its large size or because of the sensitivity of data that it\ncontains.\n\nAuthorization for [FULL][google.cloud.tasks.v2.Task.View.FULL] requires\n`cloudtasks.tasks.fullView` [Google IAM](https://cloud.google.com/iam/)\npermission on the [Task][google.cloud.tasks.v2.Task] resource.\n</pre>\n\n<code>.google.cloud.tasks.v2.Task.View response_view = 2;</code>\n\n@param value The responseView to set.\n@return This builder for chaining."}
    [:enum {:closed true} "VIEW_UNSPECIFIED" "BASIC" "FULL"]]])

(global/include-registry! "gcp.tasks.v2.ListTasksRequest"
                          {:gcp.tasks.v2/ListTasksRequest schema})