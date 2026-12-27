;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.scheduler.v1.ListJobsResponse
  {:doc
     "<pre>\nResponse message for listing jobs using\n[ListJobs][google.cloud.scheduler.v1.CloudScheduler.ListJobs].\n</pre>\n\nProtobuf type {@code google.cloud.scheduler.v1.ListJobsResponse}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.scheduler.v1.ListJobsResponse"
   :gcp.dev/certification
     {:base-seed 1798408825461
      :manifest "1437b3c6-d027-566e-be0c-8d9f3459a3d0"
      :passed-stages
        {:smoke 1798408825461 :standard 1798408825462 :stress 1798408825463}
      :protocol-hash
        "d7f465afe14d283333d0b500bc76bec60270d776c51cc012968b75af9ed60136"
      :timestamp "2026-12-27T22:00:28.527089959Z"}}
  (:require [gcp.global :as global]
            [gcp.scheduler.v1.Job :as Job])
  (:import [com.google.cloud.scheduler.v1 ListJobsResponse
            ListJobsResponse$Builder]))

(declare from-edn to-edn)

(defn ^ListJobsResponse from-edn
  [arg]
  (global/strict! :gcp.scheduler.v1/ListJobsResponse arg :from-edn)
  (let [builder (ListJobsResponse/newBuilder)]
    (when (seq (get arg :jobs))
      (.addAllJobs builder (mapv Job/from-edn (get arg :jobs))))
    (when (some? (get arg :nextPageToken))
      (.setNextPageToken builder (get arg :nextPageToken)))
    (.build builder)))

(defn to-edn
  [^ListJobsResponse arg]
  {:post [(global/strict! :gcp.scheduler.v1/ListJobsResponse % :to-edn)]}
  (when arg
    (cond-> {}
      (seq (.getJobsList arg)) (assoc :jobs
                                 (mapv Job/to-edn (.getJobsList arg)))
      (some->> (.getNextPageToken arg)
               (not= ""))
        (assoc :nextPageToken (.getNextPageToken arg)))))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nResponse message for listing jobs using\n[ListJobs][google.cloud.scheduler.v1.CloudScheduler.ListJobs].\n</pre>\n\nProtobuf type {@code google.cloud.scheduler.v1.ListJobsResponse}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.scheduler.v1/ListJobsResponse}
   [:jobs
    {:optional true,
     :getter-doc
       "<pre>\nThe list of jobs.\n</pre>\n\n<code>repeated .google.cloud.scheduler.v1.Job jobs = 1;</code>",
     :setter-doc
       "<pre>\nThe list of jobs.\n</pre>\n\n<code>repeated .google.cloud.scheduler.v1.Job jobs = 1;</code>"}
    [:sequential {:min 1, :gen/max 2} :gcp.scheduler.v1/Job]]
   [:nextPageToken
    {:optional true,
     :getter-doc
       "<pre>\nA token to retrieve next page of results. Pass this value in the\n[page_token][google.cloud.scheduler.v1.ListJobsRequest.page_token] field in\nthe subsequent call to\n[ListJobs][google.cloud.scheduler.v1.CloudScheduler.ListJobs] to retrieve\nthe next page of results. If this is empty it indicates that there are no\nmore results through which to paginate.\n\nThe page token is valid for only 2 hours.\n</pre>\n\n<code>string next_page_token = 2;</code>\n\n@return The nextPageToken.",
     :setter-doc
       "<pre>\nA token to retrieve next page of results. Pass this value in the\n[page_token][google.cloud.scheduler.v1.ListJobsRequest.page_token] field in\nthe subsequent call to\n[ListJobs][google.cloud.scheduler.v1.CloudScheduler.ListJobs] to retrieve\nthe next page of results. If this is empty it indicates that there are no\nmore results through which to paginate.\n\nThe page token is valid for only 2 hours.\n</pre>\n\n<code>string next_page_token = 2;</code>\n\n@param value The nextPageToken to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.scheduler.v1.ListJobsResponse"
                          {:gcp.scheduler.v1/ListJobsResponse schema})