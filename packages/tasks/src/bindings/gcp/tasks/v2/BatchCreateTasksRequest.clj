;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.tasks.v2.BatchCreateTasksRequest
  {:doc
     "<pre>\nRequest message for [BatchCreateTasks].\n</pre>\n\nProtobuf type {@code google.cloud.tasks.v2.BatchCreateTasksRequest}"
   :file-git-sha "3ece96405896145d50509b549580389cd8a3503a"
   :fqcn "com.google.cloud.tasks.v2.BatchCreateTasksRequest"
   :gcp.dev/certification
     {:base-seed 1798409804839
      :manifest "245524ab-e3d3-55c1-aafe-0b9f4447f1c9"
      :passed-stages
        {:smoke 1798409804839 :standard 1798409804840 :stress 1798409804841}
      :protocol-hash
        "d7f465afe14d283333d0b500bc76bec60270d776c51cc012968b75af9ed60136"
      :timestamp "2026-12-27T22:16:48.551599133Z"}}
  (:require [gcp.global :as global]
            [gcp.tasks.v2.CreateTaskRequest :as CreateTaskRequest])
  (:import [com.google.cloud.tasks.v2 BatchCreateTasksRequest
            BatchCreateTasksRequest$Builder]))

(declare from-edn to-edn)

(defn ^BatchCreateTasksRequest from-edn
  [arg]
  (global/strict! :gcp.tasks.v2/BatchCreateTasksRequest arg :from-edn)
  (let [builder (BatchCreateTasksRequest/newBuilder)]
    (when (some? (get arg :parent)) (.setParent builder (get arg :parent)))
    (when (some? (get arg :requestId))
      (.setRequestId builder (get arg :requestId)))
    (when (seq (get arg :requests))
      (.addAllRequests builder
                       (mapv CreateTaskRequest/from-edn (get arg :requests))))
    (.build builder)))

(defn to-edn
  [^BatchCreateTasksRequest arg]
  {:post [(global/strict! :gcp.tasks.v2/BatchCreateTasksRequest % :to-edn)]}
  (when arg
    (cond-> {:parent (.getParent arg),
             :requests (mapv CreateTaskRequest/to-edn (.getRequestsList arg))}
      (some->> (.getRequestId arg)
               (not= ""))
        (assoc :requestId (.getRequestId arg)))))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nRequest message for [BatchCreateTasks].\n</pre>\n\nProtobuf type {@code google.cloud.tasks.v2.BatchCreateTasksRequest}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.tasks.v2/BatchCreateTasksRequest}
   [:parent
    {:getter-doc
       "<pre>\nRequired. The queue name. For example:\n`projects/PROJECT_ID/locations/LOCATION_ID/queues/QUEUE_ID`\n\nThe queue must already exist.\n</pre>\n\n<code>\nstring parent = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }\n</code>\n\n@return The parent.",
     :setter-doc
       "<pre>\nRequired. The queue name. For example:\n`projects/PROJECT_ID/locations/LOCATION_ID/queues/QUEUE_ID`\n\nThe queue must already exist.\n</pre>\n\n<code>\nstring parent = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }\n</code>\n\n@param value The parent to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]
   [:requestId
    {:optional true,
     :getter-doc
       "<pre>\nOptional. This field will be used to identify the long running operation,\navoiding duplication when user retries. If not provided, then a UUID will\nbe generated at server side.\n</pre>\n\n<code>\nstring request_id = 3 [(.google.api.field_behavior) = OPTIONAL, (.google.api.field_info) = { ... }\n</code>\n\n@return The requestId.",
     :setter-doc
       "<pre>\nOptional. This field will be used to identify the long running operation,\navoiding duplication when user retries. If not provided, then a UUID will\nbe generated at server side.\n</pre>\n\n<code>\nstring request_id = 3 [(.google.api.field_behavior) = OPTIONAL, (.google.api.field_info) = { ... }\n</code>\n\n@param value The requestId to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]
   [:requests
    {:getter-doc
       "<pre>\nRequired. The list of requests to create tasks.\nThe queue specified in parent field of each CreateTaskRequest will be\nthe same. This validation happens on the client side as well as in the\nhandler.\nBatchCreateTasksRequest.parent will also be the same value as the\nindividual CreateTaskRequest.parent.\nThe maximum number of requests is 100.\n</pre>\n\n<code>\nrepeated .google.cloud.tasks.v2.CreateTaskRequest requests = 2 [(.google.api.field_behavior) = REQUIRED];\n</code>",
     :setter-doc
       "<pre>\nRequired. The list of requests to create tasks.\nThe queue specified in parent field of each CreateTaskRequest will be\nthe same. This validation happens on the client side as well as in the\nhandler.\nBatchCreateTasksRequest.parent will also be the same value as the\nindividual CreateTaskRequest.parent.\nThe maximum number of requests is 100.\n</pre>\n\n<code>\nrepeated .google.cloud.tasks.v2.CreateTaskRequest requests = 2 [(.google.api.field_behavior) = REQUIRED];\n</code>"}
    [:sequential {:min 1, :gen/max 2} :gcp.tasks.v2/CreateTaskRequest]]])

(global/include-registry! "gcp.tasks.v2.BatchCreateTasksRequest"
                          {:gcp.tasks.v2/BatchCreateTasksRequest schema})