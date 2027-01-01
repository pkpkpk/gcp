;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.run.v2.ListWorkerPoolsRequest
  {:doc
     "<pre>\nRequest message for retrieving a list of WorkerPools.\n</pre>\n\nProtobuf type {@code google.cloud.run.v2.ListWorkerPoolsRequest}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.run.v2.ListWorkerPoolsRequest"
   :gcp.dev/certification
     {:base-seed 1798637209332
      :manifest "2ad371e3-8fca-5274-85f8-56b6923093d1"
      :passed-stages
        {:smoke 1798637209332 :standard 1798637209333 :stress 1798637209334}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:26:49.336510058Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get int let not= some->> some?
                   when])
  (:require [gcp.global :as global])
  (:import [com.google.cloud.run.v2 ListWorkerPoolsRequest
            ListWorkerPoolsRequest$Builder]))

(declare from-edn to-edn)

(defn ^ListWorkerPoolsRequest from-edn
  [arg]
  (global/strict! :gcp.run.v2/ListWorkerPoolsRequest arg :from-edn)
  (let [builder (ListWorkerPoolsRequest/newBuilder)]
    (when (some? (get arg :pageSize))
      (.setPageSize builder (int (get arg :pageSize))))
    (when (some? (get arg :pageToken))
      (.setPageToken builder (get arg :pageToken)))
    (when (some? (get arg :parent)) (.setParent builder (get arg :parent)))
    (when (some? (get arg :showDeleted))
      (.setShowDeleted builder (get arg :showDeleted)))
    (.build builder)))

(defn to-edn
  [^ListWorkerPoolsRequest arg]
  (when arg
    (let [res (cond-> {:parent (.getParent arg)}
                (.getPageSize arg) (assoc :pageSize (.getPageSize arg))
                (some->> (.getPageToken arg)
                         (not= ""))
                  (assoc :pageToken (.getPageToken arg))
                (.getShowDeleted arg) (assoc :showDeleted
                                        (.getShowDeleted arg)))]
      (global/strict! :gcp.run.v2/ListWorkerPoolsRequest res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nRequest message for retrieving a list of WorkerPools.\n</pre>\n\nProtobuf type {@code google.cloud.run.v2.ListWorkerPoolsRequest}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.run.v2/ListWorkerPoolsRequest}
   [:pageSize
    {:optional true,
     :getter-doc
       "<pre>\nMaximum number of WorkerPools to return in this call.\n</pre>\n\n<code>int32 page_size = 2;</code>\n\n@return The pageSize.",
     :setter-doc
       "<pre>\nMaximum number of WorkerPools to return in this call.\n</pre>\n\n<code>int32 page_size = 2;</code>\n\n@param value The pageSize to set.\n@return This builder for chaining."}
    :i32]
   [:pageToken
    {:optional true,
     :getter-doc
       "<pre>\nA page token received from a previous call to ListWorkerPools.\nAll other parameters must match.\n</pre>\n\n<code>string page_token = 3;</code>\n\n@return The pageToken.",
     :setter-doc
       "<pre>\nA page token received from a previous call to ListWorkerPools.\nAll other parameters must match.\n</pre>\n\n<code>string page_token = 3;</code>\n\n@param value The pageToken to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]
   [:parent
    {:getter-doc
       "<pre>\nRequired. The location and project to list resources on.\nLocation must be a valid Google Cloud region, and cannot be the \"-\"\nwildcard. Format: `projects/{project}/locations/{location}`, where\n`{project}` can be project id or number.\n</pre>\n\n<code>\nstring parent = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }\n</code>\n\n@return The parent.",
     :setter-doc
       "<pre>\nRequired. The location and project to list resources on.\nLocation must be a valid Google Cloud region, and cannot be the \"-\"\nwildcard. Format: `projects/{project}/locations/{location}`, where\n`{project}` can be project id or number.\n</pre>\n\n<code>\nstring parent = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }\n</code>\n\n@param value The parent to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]
   [:showDeleted
    {:optional true,
     :getter-doc
       "<pre>\nIf true, returns deleted (but unexpired) resources along with active ones.\n</pre>\n\n<code>bool show_deleted = 4;</code>\n\n@return The showDeleted.",
     :setter-doc
       "<pre>\nIf true, returns deleted (but unexpired) resources along with active ones.\n</pre>\n\n<code>bool show_deleted = 4;</code>\n\n@param value The showDeleted to set.\n@return This builder for chaining."}
    :boolean]])

(global/include-registry! "gcp.run.v2.ListWorkerPoolsRequest"
                          {:gcp.run.v2/ListWorkerPoolsRequest schema})