;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.tasks.v2.ResumeQueueRequest
  {:doc
     "Request message for\n[ResumeQueue][google.cloud.tasks.v2.CloudTasks.ResumeQueue].\n\nProtobuf type `google.cloud.tasks.v2.ResumeQueueRequest`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.tasks.v2.ResumeQueueRequest"
   :gcp.dev/certification
     {:base-seed 1798842907590
      :manifest "245524ab-e3d3-55c1-aafe-0b9f4447f1c9"
      :passed-stages
        {:smoke 1798842907590 :standard 1798842907591 :stress 1798842907592}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:35:07.592749666Z"}}
  (:refer-clojure :only [cond-> declare defn get let some? when])
  (:require [gcp.global :as global])
  (:import [com.google.cloud.tasks.v2 ResumeQueueRequest
            ResumeQueueRequest$Builder]))

(declare from-edn to-edn)

(defn ^ResumeQueueRequest from-edn
  [arg]
  (global/strict! :gcp.tasks.v2/ResumeQueueRequest arg :from-edn)
  (let [builder (ResumeQueueRequest/newBuilder)]
    (when (some? (get arg :name)) (.setName builder (get arg :name)))
    (.build builder)))

(defn to-edn
  [^ResumeQueueRequest arg]
  (when arg
    (let [res (cond-> {:name (.getName arg)})]
      (global/strict! :gcp.tasks.v2/ResumeQueueRequest res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Request message for\n[ResumeQueue][google.cloud.tasks.v2.CloudTasks.ResumeQueue].\n\nProtobuf type `google.cloud.tasks.v2.ResumeQueueRequest`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.tasks.v2/ResumeQueueRequest}
   [:name
    {:doc
       "Required. The queue name. For example:\n`projects/PROJECT_ID/location/LOCATION_ID/queues/QUEUE_ID`\n\n`string name = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }`"}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.tasks.v2.ResumeQueueRequest"
                          {:gcp.tasks.v2/ResumeQueueRequest schema})