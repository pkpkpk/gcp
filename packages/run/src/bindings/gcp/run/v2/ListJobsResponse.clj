;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.run.v2.ListJobsResponse
  {:doc
     "Response message containing a list of Jobs.\n\nProtobuf type `google.cloud.run.v2.ListJobsResponse`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.run.v2.ListJobsResponse"
   :gcp.dev/certification
     {:base-seed 1798842890650
      :manifest "2ad371e3-8fca-5274-85f8-56b6923093d1"
      :passed-stages
        {:smoke 1798842890650 :standard 1798842890651 :stress 1798842890652}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:34:50.900832010Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let mapv not= seq some->> some?
                   when])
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
  (when arg
    (let [res (cond-> {}
                (seq (.getJobsList arg)) (assoc :jobs
                                           (mapv Job/to-edn (.getJobsList arg)))
                (some->> (.getNextPageToken arg)
                         (not= ""))
                  (assoc :nextPageToken (.getNextPageToken arg)))]
      (global/strict! :gcp.run.v2/ListJobsResponse res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Response message containing a list of Jobs.\n\nProtobuf type `google.cloud.run.v2.ListJobsResponse`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.run.v2/ListJobsResponse}
   [:jobs
    {:optional true,
     :doc
       "The resulting list of Jobs.\n\n`repeated .google.cloud.run.v2.Job jobs = 1;`"}
    [:sequential {:min 1, :gen/max 2} :gcp.run.v2/Job]]
   [:nextPageToken
    {:optional true,
     :doc
       "A token indicating there are more items than page_size. Use it in the next\nListJobs request to continue.\n\n`string next_page_token = 2;`"}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.run.v2.ListJobsResponse"
                          {:gcp.run.v2/ListJobsResponse schema})