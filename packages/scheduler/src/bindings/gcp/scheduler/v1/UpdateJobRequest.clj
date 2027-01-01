;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.scheduler.v1.UpdateJobRequest
  {:doc
     "<pre>\nRequest message for\n[UpdateJob][google.cloud.scheduler.v1.CloudScheduler.UpdateJob].\n</pre>\n\nProtobuf type {@code google.cloud.scheduler.v1.UpdateJobRequest}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.scheduler.v1.UpdateJobRequest"
   :gcp.dev/certification
     {:base-seed 1798637264191
      :manifest "1437b3c6-d027-566e-be0c-8d9f3459a3d0"
      :passed-stages
        {:smoke 1798637264191 :standard 1798637264192 :stress 1798637264193}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:27:44.290647617Z"}}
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
      "<pre>\nRequest message for\n[UpdateJob][google.cloud.scheduler.v1.CloudScheduler.UpdateJob].\n</pre>\n\nProtobuf type {@code google.cloud.scheduler.v1.UpdateJobRequest}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.scheduler.v1/UpdateJobRequest}
   [:job
    {:getter-doc
       "<pre>\nRequired. The new job properties.\n[name][google.cloud.scheduler.v1.Job.name] must be specified.\n\nOutput only fields cannot be modified using UpdateJob.\nAny value specified for an output only field will be ignored.\n</pre>\n\n<code>.google.cloud.scheduler.v1.Job job = 1 [(.google.api.field_behavior) = REQUIRED];</code>\n\n@return The job.",
     :setter-doc
       "<pre>\nRequired. The new job properties.\n[name][google.cloud.scheduler.v1.Job.name] must be specified.\n\nOutput only fields cannot be modified using UpdateJob.\nAny value specified for an output only field will be ignored.\n</pre>\n\n<code>.google.cloud.scheduler.v1.Job job = 1 [(.google.api.field_behavior) = REQUIRED];\n</code>"}
    :gcp.scheduler.v1/Job]
   [:updateMask
    {:optional true,
     :getter-doc
       "<pre>\nA  mask used to specify which fields of the job are being updated.\n</pre>\n\n<code>.google.protobuf.FieldMask update_mask = 2;</code>\n\n@return The updateMask.",
     :setter-doc
       "<pre>\nA  mask used to specify which fields of the job are being updated.\n</pre>\n\n<code>.google.protobuf.FieldMask update_mask = 2;</code>"}
    :gcp.foreign.com.google.protobuf/FieldMask]])

(global/include-registry! "gcp.scheduler.v1.UpdateJobRequest"
                          {:gcp.scheduler.v1/UpdateJobRequest schema})