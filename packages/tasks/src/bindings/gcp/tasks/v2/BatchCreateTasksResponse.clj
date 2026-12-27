;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.tasks.v2.BatchCreateTasksResponse
  {:doc
     "<pre>\nResponse message for [BatchCreateTasks].\n</pre>\n\nProtobuf type {@code google.cloud.tasks.v2.BatchCreateTasksResponse}"
   :file-git-sha "3ece96405896145d50509b549580389cd8a3503a"
   :fqcn "com.google.cloud.tasks.v2.BatchCreateTasksResponse"
   :gcp.dev/certification
     {:base-seed 1798409777837
      :manifest "245524ab-e3d3-55c1-aafe-0b9f4447f1c9"
      :passed-stages
        {:smoke 1798409777837 :standard 1798409777838 :stress 1798409777839}
      :protocol-hash
        "d7f465afe14d283333d0b500bc76bec60270d776c51cc012968b75af9ed60136"
      :timestamp "2026-12-27T22:16:22.029736452Z"}}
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
  {:post [(global/strict! :gcp.tasks.v2/BatchCreateTasksResponse % :to-edn)]}
  (when arg
    (cond-> {}
      (seq (.getTasksList arg)) (assoc :tasks
                                  (mapv Task/to-edn (.getTasksList arg))))))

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