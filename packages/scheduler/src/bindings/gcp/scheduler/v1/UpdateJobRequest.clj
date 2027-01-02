;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.scheduler.v1.UpdateJobRequest
  {:doc
     "Request message for\n[UpdateJob][google.cloud.scheduler.v1.CloudScheduler.UpdateJob].\n\nProtobuf type `google.cloud.scheduler.v1.UpdateJobRequest`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.scheduler.v1.UpdateJobRequest"
   :gcp.dev/certification
     {:base-seed 1798842893464
      :manifest "1437b3c6-d027-566e-be0c-8d9f3459a3d0"
      :passed-stages
        {:smoke 1798842893464 :standard 1798842893465 :stress 1798842893466}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:34:53.574717534Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let some? when])
  (:require [gcp.foreign.com.google.protobuf :as protobuf]
            [gcp.global :as global]
            [gcp.scheduler.v1.Job :as Job])
  (:import [com.google.cloud.scheduler.v1 UpdateJobRequest
            UpdateJobRequest$Builder]
           [com.google.protobuf FieldMask]))

(declare from-edn to-edn)

(defn ^UpdateJobRequest from-edn
  [arg]
  (global/strict! :gcp.scheduler.v1/UpdateJobRequest arg :from-edn)
  (let [builder (UpdateJobRequest/newBuilder)]
    (when (some? (get arg :job))
      (.setJob builder (Job/from-edn (get arg :job))))
    (when (some? (get arg :updateMask))
      (.setUpdateMask builder
                      (protobuf/FieldMask-from-edn (get arg :updateMask))))
    (.build builder)))

(defn to-edn
  [^UpdateJobRequest arg]
  (when arg
    (let [res (cond-> {:job (Job/to-edn (.getJob arg))}
                (.hasUpdateMask arg) (assoc :updateMask
                                       (protobuf/FieldMask-to-edn
                                         (.getUpdateMask arg))))]
      (global/strict! :gcp.scheduler.v1/UpdateJobRequest res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Request message for\n[UpdateJob][google.cloud.scheduler.v1.CloudScheduler.UpdateJob].\n\nProtobuf type `google.cloud.scheduler.v1.UpdateJobRequest`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.scheduler.v1/UpdateJobRequest}
   [:job
    {:doc
       "Required. The new job properties.\n[name][google.cloud.scheduler.v1.Job.name] must be specified.\n\nOutput only fields cannot be modified using UpdateJob.\nAny value specified for an output only field will be ignored.\n\n`.google.cloud.scheduler.v1.Job job = 1 [(.google.api.field_behavior) = REQUIRED];`"}
    :gcp.scheduler.v1/Job]
   [:updateMask
    {:optional true,
     :doc
       "A  mask used to specify which fields of the job are being updated.\n\n`.google.protobuf.FieldMask update_mask = 2;`"}
    :gcp.foreign.com.google.protobuf/FieldMask]])

(global/include-registry! "gcp.scheduler.v1.UpdateJobRequest"
                          {:gcp.scheduler.v1/UpdateJobRequest schema})