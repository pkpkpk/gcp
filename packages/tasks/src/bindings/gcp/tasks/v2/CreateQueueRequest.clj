;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.tasks.v2.CreateQueueRequest
  {:doc
     "<pre>\nRequest message for\n[CreateQueue][google.cloud.tasks.v2.CloudTasks.CreateQueue].\n</pre>\n\nProtobuf type {@code google.cloud.tasks.v2.CreateQueueRequest}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.tasks.v2.CreateQueueRequest"
   :gcp.dev/certification
     {:base-seed 1798637279897
      :manifest "245524ab-e3d3-55c1-aafe-0b9f4447f1c9"
      :passed-stages
        {:smoke 1798637279897 :standard 1798637279898 :stress 1798637279899}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:59.937488873Z"}}
  (:refer-clojure :only [cond-> declare defn get let some? when])
  (:require [gcp.global :as global]
            [gcp.tasks.v2.Queue :as Queue])
  (:import [com.google.cloud.tasks.v2 CreateQueueRequest
            CreateQueueRequest$Builder]))

(declare from-edn to-edn)

(defn ^CreateQueueRequest from-edn
  [arg]
  (global/strict! :gcp.tasks.v2/CreateQueueRequest arg :from-edn)
  (let [builder (CreateQueueRequest/newBuilder)]
    (when (some? (get arg :parent)) (.setParent builder (get arg :parent)))
    (when (some? (get arg :queue))
      (.setQueue builder (Queue/from-edn (get arg :queue))))
    (.build builder)))

(defn to-edn
  [^CreateQueueRequest arg]
  (when arg
    (let [res (cond-> {:parent (.getParent arg),
                       :queue (Queue/to-edn (.getQueue arg))})]
      (global/strict! :gcp.tasks.v2/CreateQueueRequest res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nRequest message for\n[CreateQueue][google.cloud.tasks.v2.CloudTasks.CreateQueue].\n</pre>\n\nProtobuf type {@code google.cloud.tasks.v2.CreateQueueRequest}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.tasks.v2/CreateQueueRequest}
   [:parent
    {:getter-doc
       "<pre>\nRequired. The location name in which the queue will be created.\nFor example: `projects/PROJECT_ID/locations/LOCATION_ID`\n\nThe list of allowed locations can be obtained by calling Cloud\nTasks' implementation of\n[ListLocations][google.cloud.location.Locations.ListLocations].\n</pre>\n\n<code>\nstring parent = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }\n</code>\n\n@return The parent.",
     :setter-doc
       "<pre>\nRequired. The location name in which the queue will be created.\nFor example: `projects/PROJECT_ID/locations/LOCATION_ID`\n\nThe list of allowed locations can be obtained by calling Cloud\nTasks' implementation of\n[ListLocations][google.cloud.location.Locations.ListLocations].\n</pre>\n\n<code>\nstring parent = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }\n</code>\n\n@param value The parent to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]
   [:queue
    {:getter-doc
       "<pre>\nRequired. The queue to create.\n\n[Queue's name][google.cloud.tasks.v2.Queue.name] cannot be the same as an\nexisting queue.\n</pre>\n\n<code>.google.cloud.tasks.v2.Queue queue = 2 [(.google.api.field_behavior) = REQUIRED];</code>\n\n@return The queue.",
     :setter-doc
       "<pre>\nRequired. The queue to create.\n\n[Queue's name][google.cloud.tasks.v2.Queue.name] cannot be the same as an\nexisting queue.\n</pre>\n\n<code>.google.cloud.tasks.v2.Queue queue = 2 [(.google.api.field_behavior) = REQUIRED];\n</code>"}
    :gcp.tasks.v2/Queue]])

(global/include-registry! "gcp.tasks.v2.CreateQueueRequest"
                          {:gcp.tasks.v2/CreateQueueRequest schema})