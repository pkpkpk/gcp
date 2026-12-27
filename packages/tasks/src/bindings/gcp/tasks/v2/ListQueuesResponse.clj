;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.tasks.v2.ListQueuesResponse
  {:doc
     "<pre>\nResponse message for\n[ListQueues][google.cloud.tasks.v2.CloudTasks.ListQueues].\n</pre>\n\nProtobuf type {@code google.cloud.tasks.v2.ListQueuesResponse}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.tasks.v2.ListQueuesResponse"
   :gcp.dev/certification
     {:base-seed 1798409859166
      :manifest "245524ab-e3d3-55c1-aafe-0b9f4447f1c9"
      :passed-stages
        {:smoke 1798409859166 :standard 1798409859167 :stress 1798409859168}
      :protocol-hash
        "d7f465afe14d283333d0b500bc76bec60270d776c51cc012968b75af9ed60136"
      :timestamp "2026-12-27T22:17:42.904083033Z"}}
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
  {:post [(global/strict! :gcp.tasks.v2/ListQueuesResponse % :to-edn)]}
  (when arg
    (cond-> {}
      (some->> (.getNextPageToken arg)
               (not= ""))
        (assoc :nextPageToken (.getNextPageToken arg))
      (seq (.getQueuesList arg)) (assoc :queues
                                   (mapv Queue/to-edn (.getQueuesList arg))))))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nResponse message for\n[ListQueues][google.cloud.tasks.v2.CloudTasks.ListQueues].\n</pre>\n\nProtobuf type {@code google.cloud.tasks.v2.ListQueuesResponse}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.tasks.v2/ListQueuesResponse}
   [:nextPageToken
    {:optional true,
     :getter-doc
       "<pre>\nA token to retrieve next page of results.\n\nTo return the next page of results, call\n[ListQueues][google.cloud.tasks.v2.CloudTasks.ListQueues] with this value\nas the [page_token][google.cloud.tasks.v2.ListQueuesRequest.page_token].\n\nIf the next_page_token is empty, there are no more results.\n\nThe page token is valid for only 2 hours.\n</pre>\n\n<code>string next_page_token = 2;</code>\n\n@return The nextPageToken.",
     :setter-doc
       "<pre>\nA token to retrieve next page of results.\n\nTo return the next page of results, call\n[ListQueues][google.cloud.tasks.v2.CloudTasks.ListQueues] with this value\nas the [page_token][google.cloud.tasks.v2.ListQueuesRequest.page_token].\n\nIf the next_page_token is empty, there are no more results.\n\nThe page token is valid for only 2 hours.\n</pre>\n\n<code>string next_page_token = 2;</code>\n\n@param value The nextPageToken to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]
   [:queues
    {:optional true,
     :getter-doc
       "<pre>\nThe list of queues.\n</pre>\n\n<code>repeated .google.cloud.tasks.v2.Queue queues = 1;</code>",
     :setter-doc
       "<pre>\nThe list of queues.\n</pre>\n\n<code>repeated .google.cloud.tasks.v2.Queue queues = 1;</code>"}
    [:sequential {:min 1, :gen/max 2} :gcp.tasks.v2/Queue]]])

(global/include-registry! "gcp.tasks.v2.ListQueuesResponse"
                          {:gcp.tasks.v2/ListQueuesResponse schema})