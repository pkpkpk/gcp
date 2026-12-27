;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.run.v2.ListJobsResponse
  {:doc
     "<pre>\nResponse message containing a list of Jobs.\n</pre>\n\nProtobuf type {@code google.cloud.run.v2.ListJobsResponse}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.run.v2.ListJobsResponse"
   :gcp.dev/certification
     {:base-seed 1798408570061
      :manifest "2ad371e3-8fca-5274-85f8-56b6923093d1"
      :passed-stages
        {:smoke 1798408570061 :standard 1798408570062 :stress 1798408570063}
      :protocol-hash
        "d7f465afe14d283333d0b500bc76bec60270d776c51cc012968b75af9ed60136"
      :timestamp "2026-12-27T21:56:13.232346090Z"}}
  (:require [gcp.global :as global]
            [gcp.run.v2.Job :as Job])
  (:import [com.google.cloud.run.v2 ListJobsResponse ListJobsResponse$Builder]))

(declare from-edn to-edn)

(defn ^ListJobsResponse from-edn
  [arg]
  (global/strict! :gcp.run.v2/ListJobsResponse arg :from-edn)
  (let [builder (ListJobsResponse/newBuilder)]
    (when (seq (get arg :jobs))
      (.addAllJobs builder (mapv Job/from-edn (get arg :jobs))))
    (when (some? (get arg :nextPageToken))
      (.setNextPageToken builder (get arg :nextPageToken)))
    (.build builder)))

(defn to-edn
  [^ListJobsResponse arg]
  {:post [(global/strict! :gcp.run.v2/ListJobsResponse % :to-edn)]}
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
      "<pre>\nResponse message containing a list of Jobs.\n</pre>\n\nProtobuf type {@code google.cloud.run.v2.ListJobsResponse}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.run.v2/ListJobsResponse}
   [:jobs
    {:optional true,
     :getter-doc
       "<pre>\nThe resulting list of Jobs.\n</pre>\n\n<code>repeated .google.cloud.run.v2.Job jobs = 1;</code>",
     :setter-doc
       "<pre>\nThe resulting list of Jobs.\n</pre>\n\n<code>repeated .google.cloud.run.v2.Job jobs = 1;</code>"}
    [:sequential {:min 1, :gen/max 2} :gcp.run.v2/Job]]
   [:nextPageToken
    {:optional true,
     :getter-doc
       "<pre>\nA token indicating there are more items than page_size. Use it in the next\nListJobs request to continue.\n</pre>\n\n<code>string next_page_token = 2;</code>\n\n@return The nextPageToken.",
     :setter-doc
       "<pre>\nA token indicating there are more items than page_size. Use it in the next\nListJobs request to continue.\n</pre>\n\n<code>string next_page_token = 2;</code>\n\n@param value The nextPageToken to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.run.v2.ListJobsResponse"
                          {:gcp.run.v2/ListJobsResponse schema})