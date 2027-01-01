;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.scheduler.v1.DeleteJobRequest
  {:doc
     "<pre>\nRequest message for deleting a job using\n[DeleteJob][google.cloud.scheduler.v1.CloudScheduler.DeleteJob].\n</pre>\n\nProtobuf type {@code google.cloud.scheduler.v1.DeleteJobRequest}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.scheduler.v1.DeleteJobRequest"
   :gcp.dev/certification
     {:base-seed 1798637264628
      :manifest "1437b3c6-d027-566e-be0c-8d9f3459a3d0"
      :passed-stages
        {:smoke 1798637264628 :standard 1798637264629 :stress 1798637264630}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:44.631409183Z"}}
  (:refer-clojure :only [cond-> declare defn get let some? when])
  (:require [gcp.global :as global])
  (:import [com.google.cloud.scheduler.v1 DeleteJobRequest
            DeleteJobRequest$Builder]))

(declare from-edn to-edn)

(defn ^DeleteJobRequest from-edn
  [arg]
  (global/strict! :gcp.scheduler.v1/DeleteJobRequest arg :from-edn)
  (let [builder (DeleteJobRequest/newBuilder)]
    (when (some? (get arg :name)) (.setName builder (get arg :name)))
    (.build builder)))

(defn to-edn
  [^DeleteJobRequest arg]
  (when arg
    (let [res (cond-> {:name (.getName arg)})]
      (global/strict! :gcp.scheduler.v1/DeleteJobRequest res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nRequest message for deleting a job using\n[DeleteJob][google.cloud.scheduler.v1.CloudScheduler.DeleteJob].\n</pre>\n\nProtobuf type {@code google.cloud.scheduler.v1.DeleteJobRequest}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.scheduler.v1/DeleteJobRequest}
   [:name
    {:getter-doc
       "<pre>\nRequired. The job name. For example:\n`projects/PROJECT_ID/locations/LOCATION_ID/jobs/JOB_ID`.\n</pre>\n\n<code>\nstring name = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }\n</code>\n\n@return The name.",
     :setter-doc
       "<pre>\nRequired. The job name. For example:\n`projects/PROJECT_ID/locations/LOCATION_ID/jobs/JOB_ID`.\n</pre>\n\n<code>\nstring name = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }\n</code>\n\n@param value The name to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.scheduler.v1.DeleteJobRequest"
                          {:gcp.scheduler.v1/DeleteJobRequest schema})