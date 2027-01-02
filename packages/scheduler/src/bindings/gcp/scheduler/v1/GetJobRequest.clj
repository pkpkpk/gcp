;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.scheduler.v1.GetJobRequest
  {:doc
     "Request message for\n[GetJob][google.cloud.scheduler.v1.CloudScheduler.GetJob].\n\nProtobuf type `google.cloud.scheduler.v1.GetJobRequest`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.scheduler.v1.GetJobRequest"
   :gcp.dev/certification
     {:base-seed 1798842893901
      :manifest "1437b3c6-d027-566e-be0c-8d9f3459a3d0"
      :passed-stages
        {:smoke 1798842893901 :standard 1798842893902 :stress 1798842893903}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:34:53.904730700Z"}}
  (:refer-clojure :only [cond-> declare defn get let some? when])
  (:require [gcp.global :as global])
  (:import [com.google.cloud.scheduler.v1 GetJobRequest GetJobRequest$Builder]))

(declare from-edn to-edn)

(defn ^GetJobRequest from-edn
  [arg]
  (global/strict! :gcp.scheduler.v1/GetJobRequest arg :from-edn)
  (let [builder (GetJobRequest/newBuilder)]
    (when (some? (get arg :name)) (.setName builder (get arg :name)))
    (.build builder)))

(defn to-edn
  [^GetJobRequest arg]
  (when arg
    (let [res (cond-> {:name (.getName arg)})]
      (global/strict! :gcp.scheduler.v1/GetJobRequest res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Request message for\n[GetJob][google.cloud.scheduler.v1.CloudScheduler.GetJob].\n\nProtobuf type `google.cloud.scheduler.v1.GetJobRequest`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.scheduler.v1/GetJobRequest}
   [:name
    {:doc
       "Required. The job name. For example:\n`projects/PROJECT_ID/locations/LOCATION_ID/jobs/JOB_ID`.\n\n`string name = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }`"}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.scheduler.v1.GetJobRequest"
                          {:gcp.scheduler.v1/GetJobRequest schema})