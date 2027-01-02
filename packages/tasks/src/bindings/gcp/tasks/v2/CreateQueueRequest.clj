;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.tasks.v2.CreateQueueRequest
  {:doc
     "Request message for\n[CreateQueue][google.cloud.tasks.v2.CloudTasks.CreateQueue].\n\nProtobuf type `google.cloud.tasks.v2.CreateQueueRequest`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.tasks.v2.CreateQueueRequest"
   :gcp.dev/certification
     {:base-seed 1798842910070
      :manifest "245524ab-e3d3-55c1-aafe-0b9f4447f1c9"
      :passed-stages
        {:smoke 1798842910070 :standard 1798842910071 :stress 1798842910072}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:35:10.114474738Z"}}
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
      "Request message for\n[CreateQueue][google.cloud.tasks.v2.CloudTasks.CreateQueue].\n\nProtobuf type `google.cloud.tasks.v2.CreateQueueRequest`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.tasks.v2/CreateQueueRequest}
   [:parent
    {:doc
       "Required. The location name in which the queue will be created.\nFor example: `projects/PROJECT_ID/locations/LOCATION_ID`\n\nThe list of allowed locations can be obtained by calling Cloud\nTasks' implementation of\n[ListLocations][google.cloud.location.Locations.ListLocations].\n\n`string parent = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }`"}
    [:string {:min 1, :gen/max 1}]]
   [:queue
    {:doc
       "Required. The queue to create.\n\n[Queue's name][google.cloud.tasks.v2.Queue.name] cannot be the same as an\nexisting queue.\n\n`.google.cloud.tasks.v2.Queue queue = 2 [(.google.api.field_behavior) = REQUIRED];`"}
    :gcp.tasks.v2/Queue]])

(global/include-registry! "gcp.tasks.v2.CreateQueueRequest"
                          {:gcp.tasks.v2/CreateQueueRequest schema})