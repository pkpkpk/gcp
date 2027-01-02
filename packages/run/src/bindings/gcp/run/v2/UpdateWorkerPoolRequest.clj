;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.run.v2.UpdateWorkerPoolRequest
  {:doc
     "Request message for updating a worker pool.\n\nProtobuf type `google.cloud.run.v2.UpdateWorkerPoolRequest`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.run.v2.UpdateWorkerPoolRequest"
   :gcp.dev/certification
     {:base-seed 1798842885521
      :manifest "2ad371e3-8fca-5274-85f8-56b6923093d1"
      :passed-stages
        {:smoke 1798842885521 :standard 1798842885522 :stress 1798842885523}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:34:45.820890992Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let some? when])
  (:require [gcp.foreign.com.google.protobuf :as protobuf]
            [gcp.global :as global]
            [gcp.run.v2.WorkerPool :as WorkerPool])
  (:import [com.google.cloud.run.v2 UpdateWorkerPoolRequest
            UpdateWorkerPoolRequest$Builder]
           [com.google.protobuf FieldMask]))

(declare from-edn to-edn)

(defn ^UpdateWorkerPoolRequest from-edn
  [arg]
  (global/strict! :gcp.run.v2/UpdateWorkerPoolRequest arg :from-edn)
  (let [builder (UpdateWorkerPoolRequest/newBuilder)]
    (when (some? (get arg :allowMissing))
      (.setAllowMissing builder (get arg :allowMissing)))
    (when (some? (get arg :forceNewRevision))
      (.setForceNewRevision builder (get arg :forceNewRevision)))
    (when (some? (get arg :updateMask))
      (.setUpdateMask builder
                      (protobuf/FieldMask-from-edn (get arg :updateMask))))
    (when (some? (get arg :validateOnly))
      (.setValidateOnly builder (get arg :validateOnly)))
    (when (some? (get arg :workerPool))
      (.setWorkerPool builder (WorkerPool/from-edn (get arg :workerPool))))
    (.build builder)))

(defn to-edn
  [^UpdateWorkerPoolRequest arg]
  (when arg
    (let [res (cond-> {:workerPool (WorkerPool/to-edn (.getWorkerPool arg))}
                (.getAllowMissing arg) (assoc :allowMissing
                                         (.getAllowMissing arg))
                (.getForceNewRevision arg) (assoc :forceNewRevision
                                             (.getForceNewRevision arg))
                (.hasUpdateMask arg) (assoc :updateMask
                                       (protobuf/FieldMask-to-edn
                                         (.getUpdateMask arg)))
                (.getValidateOnly arg) (assoc :validateOnly
                                         (.getValidateOnly arg)))]
      (global/strict! :gcp.run.v2/UpdateWorkerPoolRequest res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Request message for updating a worker pool.\n\nProtobuf type `google.cloud.run.v2.UpdateWorkerPoolRequest`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.run.v2/UpdateWorkerPoolRequest}
   [:allowMissing
    {:optional true,
     :doc
       "Optional. If set to true, and if the WorkerPool does not exist, it will\ncreate a new one. The caller must have 'run.workerpools.create' permissions\nif this is set to true and the WorkerPool does not exist.\n\n`bool allow_missing = 4 [(.google.api.field_behavior) = OPTIONAL];`"}
    :boolean]
   [:forceNewRevision
    {:optional true,
     :doc
       "Optional. If set to true, a new revision will be created from the template\neven if the system doesn't detect any changes from the previously deployed\nrevision.\n\nThis may be useful for cases where the underlying resources need to be\nrecreated or reinitialized. For example if the image is specified by label,\nbut the underlying image digest has changed) or if the container performs\ndeployment initialization work that needs to be performed again.\n\n`bool force_new_revision = 5 [(.google.api.field_behavior) = OPTIONAL];`"}
    :boolean]
   [:updateMask
    {:optional true,
     :doc
       "Optional. The list of fields to be updated.\n\n`.google.protobuf.FieldMask update_mask = 2 [(.google.api.field_behavior) = OPTIONAL];`"}
    :gcp.foreign.com.google.protobuf/FieldMask]
   [:validateOnly
    {:optional true,
     :doc
       "Optional. Indicates that the request should be validated and default values\npopulated, without persisting the request or updating any resources.\n\n`bool validate_only = 3 [(.google.api.field_behavior) = OPTIONAL];`"}
    :boolean]
   [:workerPool
    {:doc
       "Required. The WorkerPool to be updated.\n\n`.google.cloud.run.v2.WorkerPool worker_pool = 1 [(.google.api.field_behavior) = REQUIRED];`"}
    :gcp.run.v2/WorkerPool]])

(global/include-registry! "gcp.run.v2.UpdateWorkerPoolRequest"
                          {:gcp.run.v2/UpdateWorkerPoolRequest schema})