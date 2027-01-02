;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.scheduler.v1.ListJobsResponse
  {:doc
     "Response message for listing jobs using\n[ListJobs][google.cloud.scheduler.v1.CloudScheduler.ListJobs].\n\nProtobuf type `google.cloud.scheduler.v1.ListJobsResponse`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.scheduler.v1.ListJobsResponse"
   :gcp.dev/certification
     {:base-seed 1798842893612
      :manifest "1437b3c6-d027-566e-be0c-8d9f3459a3d0"
      :passed-stages
        {:smoke 1798842893612 :standard 1798842893613 :stress 1798842893614}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:34:53.713920288Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let mapv not= seq some->> some?
                   when])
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
  (when arg
    (let [res (cond-> {}
                (seq (.getJobsList arg)) (assoc :jobs
                                           (mapv Job/to-edn (.getJobsList arg)))
                (some->> (.getNextPageToken arg)
                         (not= ""))
                  (assoc :nextPageToken (.getNextPageToken arg)))]
      (global/strict! :gcp.scheduler.v1/ListJobsResponse res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Response message for listing jobs using\n[ListJobs][google.cloud.scheduler.v1.CloudScheduler.ListJobs].\n\nProtobuf type `google.cloud.scheduler.v1.ListJobsResponse`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.scheduler.v1/ListJobsResponse}
   [:jobs
    {:optional true,
     :doc
       "The list of jobs.\n\n`repeated .google.cloud.scheduler.v1.Job jobs = 1;`"}
    [:sequential {:min 1, :gen/max 2} :gcp.scheduler.v1/Job]]
   [:nextPageToken
    {:optional true,
     :doc
       "A token to retrieve next page of results. Pass this value in the\n[page_token][google.cloud.scheduler.v1.ListJobsRequest.page_token] field in\nthe subsequent call to\n[ListJobs][google.cloud.scheduler.v1.CloudScheduler.ListJobs] to retrieve\nthe next page of results. If this is empty it indicates that there are no\nmore results through which to paginate.\n\nThe page token is valid for only 2 hours.\n\n`string next_page_token = 2;`"}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.scheduler.v1.ListJobsResponse"
                          {:gcp.scheduler.v1/ListJobsResponse schema})