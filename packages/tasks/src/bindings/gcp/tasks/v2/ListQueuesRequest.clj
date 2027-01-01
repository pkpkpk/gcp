;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.tasks.v2.ListQueuesRequest
  {:doc
     "<pre>\nRequest message for\n[ListQueues][google.cloud.tasks.v2.CloudTasks.ListQueues].\n</pre>\n\nProtobuf type {@code google.cloud.tasks.v2.ListQueuesRequest}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.tasks.v2.ListQueuesRequest"
   :gcp.dev/certification
     {:base-seed 1798637273773
      :manifest "245524ab-e3d3-55c1-aafe-0b9f4447f1c9"
      :passed-stages
        {:smoke 1798637273773 :standard 1798637273774 :stress 1798637273775}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:53.777440256Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get int let not= some->> some?
                   when])
  (:require [gcp.global :as global])
  (:import [com.google.cloud.tasks.v2 ListQueuesRequest
            ListQueuesRequest$Builder]))

(declare from-edn to-edn)

(defn ^ListQueuesRequest from-edn
  [arg]
  (global/strict! :gcp.tasks.v2/ListQueuesRequest arg :from-edn)
  (let [builder (ListQueuesRequest/newBuilder)]
    (when (some? (get arg :filter)) (.setFilter builder (get arg :filter)))
    (when (some? (get arg :pageSize))
      (.setPageSize builder (int (get arg :pageSize))))
    (when (some? (get arg :pageToken))
      (.setPageToken builder (get arg :pageToken)))
    (when (some? (get arg :parent)) (.setParent builder (get arg :parent)))
    (.build builder)))

(defn to-edn
  [^ListQueuesRequest arg]
  (when arg
    (let [res (cond-> {:parent (.getParent arg)}
                (some->> (.getFilter arg)
                         (not= ""))
                  (assoc :filter (.getFilter arg))
                (.getPageSize arg) (assoc :pageSize (.getPageSize arg))
                (some->> (.getPageToken arg)
                         (not= ""))
                  (assoc :pageToken (.getPageToken arg)))]
      (global/strict! :gcp.tasks.v2/ListQueuesRequest res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nRequest message for\n[ListQueues][google.cloud.tasks.v2.CloudTasks.ListQueues].\n</pre>\n\nProtobuf type {@code google.cloud.tasks.v2.ListQueuesRequest}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.tasks.v2/ListQueuesRequest}
   [:filter
    {:optional true,
     :getter-doc
       "<pre>\n`filter` can be used to specify a subset of queues. Any\n[Queue][google.cloud.tasks.v2.Queue] field can be used as a filter and\nseveral operators as supported. For example: `&lt;=, &lt;, &gt;=, &gt;, !=, =, :`. The\nfilter syntax is the same as described in [Stackdriver's Advanced Logs\nFilters](https://cloud.google.com/logging/docs/view/advanced_filters).\n\nSample filter \"state: PAUSED\".\n\nNote that using filters might cause fewer queues than the\nrequested page_size to be returned.\n</pre>\n\n<code>string filter = 2;</code>\n\n@return The filter.",
     :setter-doc
       "<pre>\n`filter` can be used to specify a subset of queues. Any\n[Queue][google.cloud.tasks.v2.Queue] field can be used as a filter and\nseveral operators as supported. For example: `&lt;=, &lt;, &gt;=, &gt;, !=, =, :`. The\nfilter syntax is the same as described in [Stackdriver's Advanced Logs\nFilters](https://cloud.google.com/logging/docs/view/advanced_filters).\n\nSample filter \"state: PAUSED\".\n\nNote that using filters might cause fewer queues than the\nrequested page_size to be returned.\n</pre>\n\n<code>string filter = 2;</code>\n\n@param value The filter to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]
   [:pageSize
    {:optional true,
     :getter-doc
       "<pre>\nRequested page size.\n\nThe maximum page size is 9800. If unspecified, the page size will\nbe the maximum. Fewer queues than requested might be returned,\neven if more queues exist; use the\n[next_page_token][google.cloud.tasks.v2.ListQueuesResponse.next_page_token]\nin the response to determine if more queues exist.\n</pre>\n\n<code>int32 page_size = 3;</code>\n\n@return The pageSize.",
     :setter-doc
       "<pre>\nRequested page size.\n\nThe maximum page size is 9800. If unspecified, the page size will\nbe the maximum. Fewer queues than requested might be returned,\neven if more queues exist; use the\n[next_page_token][google.cloud.tasks.v2.ListQueuesResponse.next_page_token]\nin the response to determine if more queues exist.\n</pre>\n\n<code>int32 page_size = 3;</code>\n\n@param value The pageSize to set.\n@return This builder for chaining."}
    :i32]
   [:pageToken
    {:optional true,
     :getter-doc
       "<pre>\nA token identifying the page of results to return.\n\nTo request the first page results, page_token must be empty. To\nrequest the next page of results, page_token must be the value of\n[next_page_token][google.cloud.tasks.v2.ListQueuesResponse.next_page_token]\nreturned from the previous call to\n[ListQueues][google.cloud.tasks.v2.CloudTasks.ListQueues] method. It is an\nerror to switch the value of the\n[filter][google.cloud.tasks.v2.ListQueuesRequest.filter] while iterating\nthrough pages.\n</pre>\n\n<code>string page_token = 4;</code>\n\n@return The pageToken.",
     :setter-doc
       "<pre>\nA token identifying the page of results to return.\n\nTo request the first page results, page_token must be empty. To\nrequest the next page of results, page_token must be the value of\n[next_page_token][google.cloud.tasks.v2.ListQueuesResponse.next_page_token]\nreturned from the previous call to\n[ListQueues][google.cloud.tasks.v2.CloudTasks.ListQueues] method. It is an\nerror to switch the value of the\n[filter][google.cloud.tasks.v2.ListQueuesRequest.filter] while iterating\nthrough pages.\n</pre>\n\n<code>string page_token = 4;</code>\n\n@param value The pageToken to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]
   [:parent
    {:getter-doc
       "<pre>\nRequired. The location name.\nFor example: `projects/PROJECT_ID/locations/LOCATION_ID`\n</pre>\n\n<code>\nstring parent = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }\n</code>\n\n@return The parent.",
     :setter-doc
       "<pre>\nRequired. The location name.\nFor example: `projects/PROJECT_ID/locations/LOCATION_ID`\n</pre>\n\n<code>\nstring parent = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }\n</code>\n\n@param value The parent to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.tasks.v2.ListQueuesRequest"
                          {:gcp.tasks.v2/ListQueuesRequest schema})