;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.cloudbuild.v1.UpdateWorkerPoolRequest
  {:doc
     "Request to update a `WorkerPool`.\n\nProtobuf type `google.devtools.cloudbuild.v1.UpdateWorkerPoolRequest`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloudbuild.v1.UpdateWorkerPoolRequest"
   :gcp.dev/certification
     {:base-seed 1798854192067
      :manifest "1f0a8878-b554-5159-9a7a-dff860ef9274"
      :passed-stages
        {:smoke 1798854192067 :standard 1798854192068 :stress 1798854192069}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-02T01:43:12.131545119Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let some? when])
  (:require [gcp.cloudbuild.v1.WorkerPool :as WorkerPool]
            [gcp.foreign.com.google.protobuf :as protobuf]
            [gcp.global :as global])
  (:import [com.google.cloudbuild.v1 UpdateWorkerPoolRequest
            UpdateWorkerPoolRequest$Builder]
           [com.google.protobuf FieldMask]))

(declare from-edn to-edn)

(defn ^UpdateWorkerPoolRequest from-edn
  [arg]
  (global/strict! :gcp.cloudbuild.v1/UpdateWorkerPoolRequest arg :from-edn)
  (let [builder (UpdateWorkerPoolRequest/newBuilder)]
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
                (.hasUpdateMask arg) (assoc :updateMask
                                       (protobuf/FieldMask-to-edn
                                         (.getUpdateMask arg)))
                (.getValidateOnly arg) (assoc :validateOnly
                                         (.getValidateOnly arg)))]
      (global/strict! :gcp.cloudbuild.v1/UpdateWorkerPoolRequest res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Request to update a `WorkerPool`.\n\nProtobuf type `google.devtools.cloudbuild.v1.UpdateWorkerPoolRequest`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.cloudbuild.v1/UpdateWorkerPoolRequest}
   [:updateMask
    {:optional true,
     :doc
       "Optional. A mask specifying which fields in `worker_pool` to update.\n\n`.google.protobuf.FieldMask update_mask = 2 [(.google.api.field_behavior) = OPTIONAL];`"}
    :gcp.foreign.com.google.protobuf/FieldMask]
   [:validateOnly
    {:optional true,
     :doc
       "If set, validate the request and preview the response, but do not actually\npost it.\n\n`bool validate_only = 4;`"}
    :boolean]
   [:workerPool
    {:doc
       "Required. The `WorkerPool` to update.\n\nThe `name` field is used to identify the `WorkerPool` to update.\nFormat: `projects/{project}/locations/{location}/workerPools/{workerPool}`.\n\n`.google.devtools.cloudbuild.v1.WorkerPool worker_pool = 1 [(.google.api.field_behavior) = REQUIRED];`"}
    :gcp.cloudbuild.v1/WorkerPool]])

(global/include-registry! "gcp.cloudbuild.v1.UpdateWorkerPoolRequest"
                          {:gcp.cloudbuild.v1/UpdateWorkerPoolRequest schema})