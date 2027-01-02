;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.tasks.v2.ListQueuesResponse
  {:doc
     "Response message for\n[ListQueues][google.cloud.tasks.v2.CloudTasks.ListQueues].\n\nProtobuf type `google.cloud.tasks.v2.ListQueuesResponse`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.tasks.v2.ListQueuesResponse"
   :gcp.dev/certification
     {:base-seed 1798842905270
      :manifest "245524ab-e3d3-55c1-aafe-0b9f4447f1c9"
      :passed-stages
        {:smoke 1798842905270 :standard 1798842905271 :stress 1798842905272}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:35:05.314920058Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let mapv not= seq some->> some?
                   when])
  (:require [gcp.global :as global]
            [gcp.tasks.v2.Queue :as Queue])
  (:import [com.google.cloud.tasks.v2 ListQueuesResponse
            ListQueuesResponse$Builder]))

(declare from-edn to-edn)

(defn ^ListQueuesResponse from-edn
  [arg]
  (global/strict! :gcp.tasks.v2/ListQueuesResponse arg :from-edn)
  (let [builder (ListQueuesResponse/newBuilder)]
    (when (some? (get arg :nextPageToken))
      (.setNextPageToken builder (get arg :nextPageToken)))
    (when (seq (get arg :queues))
      (.addAllQueues builder (mapv Queue/from-edn (get arg :queues))))
    (.build builder)))

(defn to-edn
  [^ListQueuesResponse arg]
  (when arg
    (let [res (cond-> {}
                (some->> (.getNextPageToken arg)
                         (not= ""))
                  (assoc :nextPageToken (.getNextPageToken arg))
                (seq (.getQueuesList arg))
                  (assoc :queues (mapv Queue/to-edn (.getQueuesList arg))))]
      (global/strict! :gcp.tasks.v2/ListQueuesResponse res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Response message for\n[ListQueues][google.cloud.tasks.v2.CloudTasks.ListQueues].\n\nProtobuf type `google.cloud.tasks.v2.ListQueuesResponse`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.tasks.v2/ListQueuesResponse}
   [:nextPageToken
    {:optional true,
     :doc
       "A token to retrieve next page of results.\n\nTo return the next page of results, call\n[ListQueues][google.cloud.tasks.v2.CloudTasks.ListQueues] with this value\nas the [page_token][google.cloud.tasks.v2.ListQueuesRequest.page_token].\n\nIf the next_page_token is empty, there are no more results.\n\nThe page token is valid for only 2 hours.\n\n`string next_page_token = 2;`"}
    [:string {:min 1, :gen/max 1}]]
   [:queues
    {:optional true,
     :doc
       "The list of queues.\n\n`repeated .google.cloud.tasks.v2.Queue queues = 1;`"}
    [:sequential {:min 1, :gen/max 2} :gcp.tasks.v2/Queue]]])

(global/include-registry! "gcp.tasks.v2.ListQueuesResponse"
                          {:gcp.tasks.v2/ListQueuesResponse schema})