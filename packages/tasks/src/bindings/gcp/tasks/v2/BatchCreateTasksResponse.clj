;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.tasks.v2.BatchCreateTasksResponse
  {:doc
     "<pre>\nResponse message for [BatchCreateTasks].\n</pre>\n\nProtobuf type {@code google.cloud.tasks.v2.BatchCreateTasksResponse}"
   :file-git-sha "3ece96405896145d50509b549580389cd8a3503a"
   :fqcn "com.google.cloud.tasks.v2.BatchCreateTasksResponse"
   :gcp.dev/certification
     {:base-seed 1798637273198
      :manifest "245524ab-e3d3-55c1-aafe-0b9f4447f1c9"
      :passed-stages
        {:smoke 1798637273198 :standard 1798637273199 :stress 1798637273200}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:53.286520205Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let mapv seq when])
  (:require [gcp.global :as global]
            [gcp.tasks.v2.Task :as Task])
  (:import [com.google.cloud.tasks.v2 BatchCreateTasksResponse
            BatchCreateTasksResponse$Builder]))

(declare from-edn to-edn)

(defn ^BatchCreateTasksResponse from-edn
  [arg]
  (global/strict! :gcp.tasks.v2/BatchCreateTasksResponse arg :from-edn)
  (let [builder (BatchCreateTasksResponse/newBuilder)]
    (when (seq (get arg :tasks))
      (.addAllTasks builder (mapv Task/from-edn (get arg :tasks))))
    (.build builder)))

(defn to-edn
  [^BatchCreateTasksResponse arg]
  (when arg
    (let [res (cond-> {}
                (seq (.getTasksList arg))
                  (assoc :tasks (mapv Task/to-edn (.getTasksList arg))))]
      (global/strict! :gcp.tasks.v2/BatchCreateTasksResponse res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nResponse message for [BatchCreateTasks].\n</pre>\n\nProtobuf type {@code google.cloud.tasks.v2.BatchCreateTasksResponse}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.tasks.v2/BatchCreateTasksResponse}
   [:tasks
    {:optional true,
     :getter-doc
       "<pre>\nThe tasks that were successfully created.\n</pre>\n\n<code>repeated .google.cloud.tasks.v2.Task tasks = 1;</code>",
     :setter-doc
       "<pre>\nThe tasks that were successfully created.\n</pre>\n\n<code>repeated .google.cloud.tasks.v2.Task tasks = 1;</code>"}
    [:sequential {:min 1, :gen/max 2} :gcp.tasks.v2/Task]]])

(global/include-registry! "gcp.tasks.v2.BatchCreateTasksResponse"
                          {:gcp.tasks.v2/BatchCreateTasksResponse schema})