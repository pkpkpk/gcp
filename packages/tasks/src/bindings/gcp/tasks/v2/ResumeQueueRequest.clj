;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.tasks.v2.ResumeQueueRequest
  {:doc
     "<pre>\nRequest message for\n[ResumeQueue][google.cloud.tasks.v2.CloudTasks.ResumeQueue].\n</pre>\n\nProtobuf type {@code google.cloud.tasks.v2.ResumeQueueRequest}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.tasks.v2.ResumeQueueRequest"
   :gcp.dev/certification
     {:base-seed 1798409882240
      :manifest "245524ab-e3d3-55c1-aafe-0b9f4447f1c9"
      :passed-stages
        {:smoke 1798409882240 :standard 1798409882241 :stress 1798409882242}
      :protocol-hash
        "d7f465afe14d283333d0b500bc76bec60270d776c51cc012968b75af9ed60136"
      :timestamp "2026-12-27T22:18:05.866665213Z"}}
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
  {:post [(global/strict! :gcp.tasks.v2/ResumeQueueRequest % :to-edn)]}
  (when arg (cond-> {:name (.getName arg)})))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nRequest message for\n[ResumeQueue][google.cloud.tasks.v2.CloudTasks.ResumeQueue].\n</pre>\n\nProtobuf type {@code google.cloud.tasks.v2.ResumeQueueRequest}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.tasks.v2/ResumeQueueRequest}
   [:name
    {:getter-doc
       "<pre>\nRequired. The queue name. For example:\n`projects/PROJECT_ID/location/LOCATION_ID/queues/QUEUE_ID`\n</pre>\n\n<code>\nstring name = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }\n</code>\n\n@return The name.",
     :setter-doc
       "<pre>\nRequired. The queue name. For example:\n`projects/PROJECT_ID/location/LOCATION_ID/queues/QUEUE_ID`\n</pre>\n\n<code>\nstring name = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }\n</code>\n\n@param value The name to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.tasks.v2.ResumeQueueRequest"
                          {:gcp.tasks.v2/ResumeQueueRequest schema})