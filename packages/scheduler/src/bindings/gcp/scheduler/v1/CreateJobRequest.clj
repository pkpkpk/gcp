;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.scheduler.v1.CreateJobRequest
  {:doc
     "Request message for\n[CreateJob][google.cloud.scheduler.v1.CloudScheduler.CreateJob].\n\nProtobuf type `google.cloud.scheduler.v1.CreateJobRequest`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.scheduler.v1.CreateJobRequest"
   :gcp.dev/certification
     {:base-seed 1798842894028
      :manifest "1437b3c6-d027-566e-be0c-8d9f3459a3d0"
      :passed-stages
        {:smoke 1798842894028 :standard 1798842894029 :stress 1798842894030}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:34:54.125657077Z"}}
  (:refer-clojure :only [cond-> declare defn get let some? when])
  (:require [gcp.global :as global]
            [gcp.scheduler.v1.Job :as Job])
  (:import [com.google.cloud.scheduler.v1 CreateJobRequest
            CreateJobRequest$Builder]))

(declare from-edn to-edn)

(defn ^CreateJobRequest from-edn
  [arg]
  (global/strict! :gcp.scheduler.v1/CreateJobRequest arg :from-edn)
  (let [builder (CreateJobRequest/newBuilder)]
    (when (some? (get arg :job))
      (.setJob builder (Job/from-edn (get arg :job))))
    (when (some? (get arg :parent)) (.setParent builder (get arg :parent)))
    (.build builder)))

(defn to-edn
  [^CreateJobRequest arg]
  (when arg
    (let [res (cond-> {:job (Job/to-edn (.getJob arg)),
                       :parent (.getParent arg)})]
      (global/strict! :gcp.scheduler.v1/CreateJobRequest res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Request message for\n[CreateJob][google.cloud.scheduler.v1.CloudScheduler.CreateJob].\n\nProtobuf type `google.cloud.scheduler.v1.CreateJobRequest`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.scheduler.v1/CreateJobRequest}
   [:job
    {:doc
       "Required. The job to add. The user can optionally specify a name for the\njob in [name][google.cloud.scheduler.v1.Job.name].\n[name][google.cloud.scheduler.v1.Job.name] cannot be the same as an\nexisting job. If a name is not specified then the system will\ngenerate a random unique name that will be returned\n([name][google.cloud.scheduler.v1.Job.name]) in the response.\n\n`.google.cloud.scheduler.v1.Job job = 2 [(.google.api.field_behavior) = REQUIRED];`"}
    :gcp.scheduler.v1/Job]
   [:parent
    {:doc
       "Required. The location name. For example:\n`projects/PROJECT_ID/locations/LOCATION_ID`.\n\n`string parent = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }`"}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.scheduler.v1.CreateJobRequest"
                          {:gcp.scheduler.v1/CreateJobRequest schema})