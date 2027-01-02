;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.tasks.v2.BatchCreateTasksRequest
  {:doc
     "Request message for [BatchCreateTasks].\n\nProtobuf type `google.cloud.tasks.v2.BatchCreateTasksRequest`"
   :file-git-sha "3ece96405896145d50509b549580389cd8a3503a"
   :fqcn "com.google.cloud.tasks.v2.BatchCreateTasksRequest"
   :gcp.dev/certification
     {:base-seed 1798842904432
      :manifest "245524ab-e3d3-55c1-aafe-0b9f4447f1c9"
      :passed-stages
        {:smoke 1798842904432 :standard 1798842904433 :stress 1798842904434}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:35:04.545308523Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let mapv not= seq some->> some?
                   when])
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
  (when arg
    (let [res (cond-> {:parent (.getParent arg),
                       :requests (mapv CreateTaskRequest/to-edn
                                   (.getRequestsList arg))}
                (some->> (.getRequestId arg)
                         (not= ""))
                  (assoc :requestId (.getRequestId arg)))]
      (global/strict! :gcp.tasks.v2/BatchCreateTasksRequest res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Request message for [BatchCreateTasks].\n\nProtobuf type `google.cloud.tasks.v2.BatchCreateTasksRequest`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.tasks.v2/BatchCreateTasksRequest}
   [:parent
    {:doc
       "Required. The queue name. For example:\n`projects/PROJECT_ID/locations/LOCATION_ID/queues/QUEUE_ID`\n\nThe queue must already exist.\n\n`string parent = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }`"}
    [:string {:min 1, :gen/max 1}]]
   [:requestId
    {:optional true,
     :doc
       "Optional. This field will be used to identify the long running operation,\navoiding duplication when user retries. If not provided, then a UUID will\nbe generated at server side.\n\n`string request_id = 3 [(.google.api.field_behavior) = OPTIONAL, (.google.api.field_info) = { ... }`"}
    [:string {:min 1, :gen/max 1}]]
   [:requests
    {:doc
       "Required. The list of requests to create tasks.\nThe queue specified in parent field of each CreateTaskRequest will be\nthe same. This validation happens on the client side as well as in the\nhandler.\nBatchCreateTasksRequest.parent will also be the same value as the\nindividual CreateTaskRequest.parent.\nThe maximum number of requests is 100.\n\n`repeated .google.cloud.tasks.v2.CreateTaskRequest requests = 2 [(.google.api.field_behavior) = REQUIRED];`"}
    [:sequential {:min 1, :gen/max 2} :gcp.tasks.v2/CreateTaskRequest]]])

(global/include-registry! "gcp.tasks.v2.BatchCreateTasksRequest"
                          {:gcp.tasks.v2/BatchCreateTasksRequest schema})