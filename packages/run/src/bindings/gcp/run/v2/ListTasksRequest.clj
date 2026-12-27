;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.run.v2.ListTasksRequest
  {:doc
     "<pre>\nRequest message for retrieving a list of Tasks.\n</pre>\n\nProtobuf type {@code google.cloud.run.v2.ListTasksRequest}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.run.v2.ListTasksRequest"
   :gcp.dev/certification
     {:base-seed 1798408528650
      :manifest "2ad371e3-8fca-5274-85f8-56b6923093d1"
      :passed-stages
        {:smoke 1798408528650 :standard 1798408528651 :stress 1798408528652}
      :protocol-hash
        "d7f465afe14d283333d0b500bc76bec60270d776c51cc012968b75af9ed60136"
      :timestamp "2026-12-27T21:55:31.323877891Z"}}
  (:require [gcp.global :as global])
  (:import [com.google.cloud.run.v2 ListTasksRequest ListTasksRequest$Builder]))

(declare from-edn to-edn)

(defn ^ListTasksRequest from-edn
  [arg]
  (global/strict! :gcp.run.v2/ListTasksRequest arg :from-edn)
  (let [builder (ListTasksRequest/newBuilder)]
    (when (some? (get arg :pageSize))
      (.setPageSize builder (int (get arg :pageSize))))
    (when (some? (get arg :pageToken))
      (.setPageToken builder (get arg :pageToken)))
    (when (some? (get arg :parent)) (.setParent builder (get arg :parent)))
    (when (some? (get arg :showDeleted))
      (.setShowDeleted builder (get arg :showDeleted)))
    (.build builder)))

(defn to-edn
  [^ListTasksRequest arg]
  {:post [(global/strict! :gcp.run.v2/ListTasksRequest % :to-edn)]}
  (when arg
    (cond-> {:parent (.getParent arg)}
      (.getPageSize arg) (assoc :pageSize (.getPageSize arg))
      (some->> (.getPageToken arg)
               (not= ""))
        (assoc :pageToken (.getPageToken arg))
      (.getShowDeleted arg) (assoc :showDeleted (.getShowDeleted arg)))))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nRequest message for retrieving a list of Tasks.\n</pre>\n\nProtobuf type {@code google.cloud.run.v2.ListTasksRequest}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.run.v2/ListTasksRequest}
   [:pageSize
    {:optional true,
     :getter-doc
       "<pre>\nMaximum number of Tasks to return in this call.\n</pre>\n\n<code>int32 page_size = 2;</code>\n\n@return The pageSize.",
     :setter-doc
       "<pre>\nMaximum number of Tasks to return in this call.\n</pre>\n\n<code>int32 page_size = 2;</code>\n\n@param value The pageSize to set.\n@return This builder for chaining."}
    :i32]
   [:pageToken
    {:optional true,
     :getter-doc
       "<pre>\nA page token received from a previous call to ListTasks.\nAll other parameters must match.\n</pre>\n\n<code>string page_token = 3;</code>\n\n@return The pageToken.",
     :setter-doc
       "<pre>\nA page token received from a previous call to ListTasks.\nAll other parameters must match.\n</pre>\n\n<code>string page_token = 3;</code>\n\n@param value The pageToken to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]
   [:parent
    {:getter-doc
       "<pre>\nRequired. The Execution from which the Tasks should be listed.\nTo list all Tasks across Executions of a Job, use \"-\" instead of Execution\nname. To list all Tasks across Jobs, use \"-\" instead of Job name. Format:\nprojects/{project}/locations/{location}/jobs/{job}/executions/{execution}\n</pre>\n\n<code>\nstring parent = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }\n</code>\n\n@return The parent.",
     :setter-doc
       "<pre>\nRequired. The Execution from which the Tasks should be listed.\nTo list all Tasks across Executions of a Job, use \"-\" instead of Execution\nname. To list all Tasks across Jobs, use \"-\" instead of Job name. Format:\nprojects/{project}/locations/{location}/jobs/{job}/executions/{execution}\n</pre>\n\n<code>\nstring parent = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }\n</code>\n\n@param value The parent to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]
   [:showDeleted
    {:optional true,
     :getter-doc
       "<pre>\nIf true, returns deleted (but unexpired) resources along with active ones.\n</pre>\n\n<code>bool show_deleted = 4;</code>\n\n@return The showDeleted.",
     :setter-doc
       "<pre>\nIf true, returns deleted (but unexpired) resources along with active ones.\n</pre>\n\n<code>bool show_deleted = 4;</code>\n\n@param value The showDeleted to set.\n@return This builder for chaining."}
    :boolean]])

(global/include-registry! "gcp.run.v2.ListTasksRequest"
                          {:gcp.run.v2/ListTasksRequest schema})