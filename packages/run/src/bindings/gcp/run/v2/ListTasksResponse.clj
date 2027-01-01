;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.run.v2.ListTasksResponse
  {:doc
     "<pre>\nResponse message containing a list of Tasks.\n</pre>\n\nProtobuf type {@code google.cloud.run.v2.ListTasksResponse}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.run.v2.ListTasksResponse"
   :gcp.dev/certification
     {:base-seed 1798637214389
      :manifest "2ad371e3-8fca-5274-85f8-56b6923093d1"
      :passed-stages
        {:smoke 1798637214389 :standard 1798637214390 :stress 1798637214391}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:26:54.585688978Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let mapv not= seq some->> some?
                   when])
  (:require [gcp.global :as global]
            [gcp.run.v2.Task :as Task])
  (:import [com.google.cloud.run.v2 ListTasksResponse
            ListTasksResponse$Builder]))

(declare from-edn to-edn)

(defn ^ListTasksResponse from-edn
  [arg]
  (global/strict! :gcp.run.v2/ListTasksResponse arg :from-edn)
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
      (global/strict! :gcp.run.v2/ListTasksResponse res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nResponse message containing a list of Tasks.\n</pre>\n\nProtobuf type {@code google.cloud.run.v2.ListTasksResponse}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.run.v2/ListTasksResponse}
   [:nextPageToken
    {:optional true,
     :getter-doc
       "<pre>\nA token indicating there are more items than page_size. Use it in the next\nListTasks request to continue.\n</pre>\n\n<code>string next_page_token = 2;</code>\n\n@return The nextPageToken.",
     :setter-doc
       "<pre>\nA token indicating there are more items than page_size. Use it in the next\nListTasks request to continue.\n</pre>\n\n<code>string next_page_token = 2;</code>\n\n@param value The nextPageToken to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]
   [:tasks
    {:optional true,
     :getter-doc
       "<pre>\nThe resulting list of Tasks.\n</pre>\n\n<code>repeated .google.cloud.run.v2.Task tasks = 1;</code>",
     :setter-doc
       "<pre>\nThe resulting list of Tasks.\n</pre>\n\n<code>repeated .google.cloud.run.v2.Task tasks = 1;</code>"}
    [:sequential {:min 1, :gen/max 2} :gcp.run.v2/Task]]])

(global/include-registry! "gcp.run.v2.ListTasksResponse"
                          {:gcp.run.v2/ListTasksResponse schema})