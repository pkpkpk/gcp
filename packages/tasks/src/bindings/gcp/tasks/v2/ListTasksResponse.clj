;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.tasks.v2.ListTasksResponse
  {:doc
     "<pre>\nResponse message for listing tasks using\n[ListTasks][google.cloud.tasks.v2.CloudTasks.ListTasks].\n</pre>\n\nProtobuf type {@code google.cloud.tasks.v2.ListTasksResponse}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.tasks.v2.ListTasksResponse"
   :gcp.dev/certification
     {:base-seed 1798637276798
      :manifest "245524ab-e3d3-55c1-aafe-0b9f4447f1c9"
      :passed-stages
        {:smoke 1798637276798 :standard 1798637276799 :stress 1798637276800}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:56.885839939Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let mapv not= seq some->> some?
                   when])
  (:require [gcp.global :as global]
            [gcp.tasks.v2.Task :as Task])
  (:import [com.google.cloud.tasks.v2 ListTasksResponse
            ListTasksResponse$Builder]))

(declare from-edn to-edn)

(defn ^ListTasksResponse from-edn
  [arg]
  (global/strict! :gcp.tasks.v2/ListTasksResponse arg :from-edn)
  (let [builder (ListTasksResponse/newBuilder)]
    (when (some? (get arg :nextPageToken))
      (.setNextPageToken builder (get arg :nextPageToken)))
    (when (seq (get arg :tasks))
      (.addAllTasks builder (mapv Task/from-edn (get arg :tasks))))
    (.build builder)))

(defn to-edn
  [^ListTasksResponse arg]
  (when arg
    (let [res (cond-> {}
                (some->> (.getNextPageToken arg)
                         (not= ""))
                  (assoc :nextPageToken (.getNextPageToken arg))
                (seq (.getTasksList arg))
                  (assoc :tasks (mapv Task/to-edn (.getTasksList arg))))]
      (global/strict! :gcp.tasks.v2/ListTasksResponse res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nResponse message for listing tasks using\n[ListTasks][google.cloud.tasks.v2.CloudTasks.ListTasks].\n</pre>\n\nProtobuf type {@code google.cloud.tasks.v2.ListTasksResponse}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.tasks.v2/ListTasksResponse}
   [:nextPageToken
    {:optional true,
     :getter-doc
       "<pre>\nA token to retrieve next page of results.\n\nTo return the next page of results, call\n[ListTasks][google.cloud.tasks.v2.CloudTasks.ListTasks] with this value as\nthe [page_token][google.cloud.tasks.v2.ListTasksRequest.page_token].\n\nIf the next_page_token is empty, there are no more results.\n</pre>\n\n<code>string next_page_token = 2;</code>\n\n@return The nextPageToken.",
     :setter-doc
       "<pre>\nA token to retrieve next page of results.\n\nTo return the next page of results, call\n[ListTasks][google.cloud.tasks.v2.CloudTasks.ListTasks] with this value as\nthe [page_token][google.cloud.tasks.v2.ListTasksRequest.page_token].\n\nIf the next_page_token is empty, there are no more results.\n</pre>\n\n<code>string next_page_token = 2;</code>\n\n@param value The nextPageToken to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]
   [:tasks
    {:optional true,
     :getter-doc
       "<pre>\nThe list of tasks.\n</pre>\n\n<code>repeated .google.cloud.tasks.v2.Task tasks = 1;</code>",
     :setter-doc
       "<pre>\nThe list of tasks.\n</pre>\n\n<code>repeated .google.cloud.tasks.v2.Task tasks = 1;</code>"}
    [:sequential {:min 1, :gen/max 2} :gcp.tasks.v2/Task]]])

(global/include-registry! "gcp.tasks.v2.ListTasksResponse"
                          {:gcp.tasks.v2/ListTasksResponse schema})