;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.scheduler.v1.ListJobsRequest
  {:doc
     "<pre>\nRequest message for listing jobs using\n[ListJobs][google.cloud.scheduler.v1.CloudScheduler.ListJobs].\n</pre>\n\nProtobuf type {@code google.cloud.scheduler.v1.ListJobsRequest}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.scheduler.v1.ListJobsRequest"
   :gcp.dev/certification
     {:base-seed 1798637264479
      :manifest "1437b3c6-d027-566e-be0c-8d9f3459a3d0"
      :passed-stages
        {:smoke 1798637264479 :standard 1798637264480 :stress 1798637264481}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:44.482762068Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get int let not= some->> some?
                   when])
  (:require [gcp.global :as global])
  (:import [com.google.cloud.scheduler.v1 ListJobsRequest
            ListJobsRequest$Builder]))

(declare from-edn to-edn)

(defn ^ListJobsRequest from-edn
  [arg]
  (global/strict! :gcp.scheduler.v1/ListJobsRequest arg :from-edn)
  (let [builder (ListJobsRequest/newBuilder)]
    (when (some? (get arg :pageSize))
      (.setPageSize builder (int (get arg :pageSize))))
    (when (some? (get arg :pageToken))
      (.setPageToken builder (get arg :pageToken)))
    (when (some? (get arg :parent)) (.setParent builder (get arg :parent)))
    (.build builder)))

(defn to-edn
  [^ListJobsRequest arg]
  (when arg
    (let [res (cond-> {:parent (.getParent arg)}
                (.getPageSize arg) (assoc :pageSize (.getPageSize arg))
                (some->> (.getPageToken arg)
                         (not= ""))
                  (assoc :pageToken (.getPageToken arg)))]
      (global/strict! :gcp.scheduler.v1/ListJobsRequest res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nRequest message for listing jobs using\n[ListJobs][google.cloud.scheduler.v1.CloudScheduler.ListJobs].\n</pre>\n\nProtobuf type {@code google.cloud.scheduler.v1.ListJobsRequest}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.scheduler.v1/ListJobsRequest}
   [:pageSize
    {:optional true,
     :getter-doc
       "<pre>\nRequested page size.\n\nThe maximum page size is 500. If unspecified, the page size will\nbe the maximum. Fewer jobs than requested might be returned,\neven if more jobs exist; use next_page_token to determine if more\njobs exist.\n</pre>\n\n<code>int32 page_size = 5;</code>\n\n@return The pageSize.",
     :setter-doc
       "<pre>\nRequested page size.\n\nThe maximum page size is 500. If unspecified, the page size will\nbe the maximum. Fewer jobs than requested might be returned,\neven if more jobs exist; use next_page_token to determine if more\njobs exist.\n</pre>\n\n<code>int32 page_size = 5;</code>\n\n@param value The pageSize to set.\n@return This builder for chaining."}
    :i32]
   [:pageToken
    {:optional true,
     :getter-doc
       "<pre>\nA token identifying a page of results the server will return. To\nrequest the first page results, page_token must be empty. To\nrequest the next page of results, page_token must be the value of\n[next_page_token][google.cloud.scheduler.v1.ListJobsResponse.next_page_token]\nreturned from the previous call to\n[ListJobs][google.cloud.scheduler.v1.CloudScheduler.ListJobs].\n</pre>\n\n<code>string page_token = 6;</code>\n\n@return The pageToken.",
     :setter-doc
       "<pre>\nA token identifying a page of results the server will return. To\nrequest the first page results, page_token must be empty. To\nrequest the next page of results, page_token must be the value of\n[next_page_token][google.cloud.scheduler.v1.ListJobsResponse.next_page_token]\nreturned from the previous call to\n[ListJobs][google.cloud.scheduler.v1.CloudScheduler.ListJobs].\n</pre>\n\n<code>string page_token = 6;</code>\n\n@param value The pageToken to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]
   [:parent
    {:getter-doc
       "<pre>\nRequired. The location name. For example:\n`projects/PROJECT_ID/locations/LOCATION_ID`.\n</pre>\n\n<code>\nstring parent = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }\n</code>\n\n@return The parent.",
     :setter-doc
       "<pre>\nRequired. The location name. For example:\n`projects/PROJECT_ID/locations/LOCATION_ID`.\n</pre>\n\n<code>\nstring parent = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }\n</code>\n\n@param value The parent to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.scheduler.v1.ListJobsRequest"
                          {:gcp.scheduler.v1/ListJobsRequest schema})