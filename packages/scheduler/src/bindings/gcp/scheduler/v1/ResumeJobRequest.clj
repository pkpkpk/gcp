;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.scheduler.v1.ResumeJobRequest
  {:doc
     "<pre>\nRequest message for\n[ResumeJob][google.cloud.scheduler.v1.CloudScheduler.ResumeJob].\n</pre>\n\nProtobuf type {@code google.cloud.scheduler.v1.ResumeJobRequest}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.scheduler.v1.ResumeJobRequest"
   :gcp.dev/certification
     {:base-seed 1798408837249
      :manifest "1437b3c6-d027-566e-be0c-8d9f3459a3d0"
      :passed-stages
        {:smoke 1798408837249 :standard 1798408837250 :stress 1798408837251}
      :protocol-hash
        "d7f465afe14d283333d0b500bc76bec60270d776c51cc012968b75af9ed60136"
      :timestamp "2026-12-27T22:00:40.383327195Z"}}
  (:require [gcp.global :as global])
  (:import [com.google.cloud.scheduler.v1 ResumeJobRequest
            ResumeJobRequest$Builder]))

(declare from-edn to-edn)

(defn ^ResumeJobRequest from-edn
  [arg]
  (global/strict! :gcp.scheduler.v1/ResumeJobRequest arg :from-edn)
  (let [builder (ResumeJobRequest/newBuilder)]
    (when (some? (get arg :name)) (.setName builder (get arg :name)))
    (.build builder)))

(defn to-edn
  [^ResumeJobRequest arg]
  {:post [(global/strict! :gcp.scheduler.v1/ResumeJobRequest % :to-edn)]}
  (when arg (cond-> {:name (.getName arg)})))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nRequest message for\n[ResumeJob][google.cloud.scheduler.v1.CloudScheduler.ResumeJob].\n</pre>\n\nProtobuf type {@code google.cloud.scheduler.v1.ResumeJobRequest}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.scheduler.v1/ResumeJobRequest}
   [:name
    {:getter-doc
       "<pre>\nRequired. The job name. For example:\n`projects/PROJECT_ID/locations/LOCATION_ID/jobs/JOB_ID`.\n</pre>\n\n<code>\nstring name = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }\n</code>\n\n@return The name.",
     :setter-doc
       "<pre>\nRequired. The job name. For example:\n`projects/PROJECT_ID/locations/LOCATION_ID/jobs/JOB_ID`.\n</pre>\n\n<code>\nstring name = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }\n</code>\n\n@param value The name to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.scheduler.v1.ResumeJobRequest"
                          {:gcp.scheduler.v1/ResumeJobRequest schema})