;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.run.v2.GetWorkerPoolRequest
  {:doc
     "<pre>\nRequest message for obtaining a WorkerPool by its full name.\n</pre>\n\nProtobuf type {@code google.cloud.run.v2.GetWorkerPoolRequest}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.run.v2.GetWorkerPoolRequest"
   :gcp.dev/certification
     {:base-seed 1798408581001
      :manifest "2ad371e3-8fca-5274-85f8-56b6923093d1"
      :passed-stages
        {:smoke 1798408581001 :standard 1798408581002 :stress 1798408581003}
      :protocol-hash
        "d7f465afe14d283333d0b500bc76bec60270d776c51cc012968b75af9ed60136"
      :timestamp "2026-12-27T21:56:23.692816133Z"}}
  (:require [gcp.global :as global])
  (:import [com.google.cloud.run.v2 GetWorkerPoolRequest
            GetWorkerPoolRequest$Builder]))

(declare from-edn to-edn)

(defn ^GetWorkerPoolRequest from-edn
  [arg]
  (global/strict! :gcp.run.v2/GetWorkerPoolRequest arg :from-edn)
  (let [builder (GetWorkerPoolRequest/newBuilder)]
    (when (some? (get arg :name)) (.setName builder (get arg :name)))
    (.build builder)))

(defn to-edn
  [^GetWorkerPoolRequest arg]
  {:post [(global/strict! :gcp.run.v2/GetWorkerPoolRequest % :to-edn)]}
  (when arg (cond-> {:name (.getName arg)})))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nRequest message for obtaining a WorkerPool by its full name.\n</pre>\n\nProtobuf type {@code google.cloud.run.v2.GetWorkerPoolRequest}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.run.v2/GetWorkerPoolRequest}
   [:name
    {:getter-doc
       "<pre>\nRequired. The full name of the WorkerPool.\nFormat:\n`projects/{project}/locations/{location}/workerPools/{worker_pool}`, where\n`{project}` can be project id or number.\n</pre>\n\n<code>\nstring name = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }\n</code>\n\n@return The name.",
     :setter-doc
       "<pre>\nRequired. The full name of the WorkerPool.\nFormat:\n`projects/{project}/locations/{location}/workerPools/{worker_pool}`, where\n`{project}` can be project id or number.\n</pre>\n\n<code>\nstring name = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }\n</code>\n\n@param value The name to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.run.v2.GetWorkerPoolRequest"
                          {:gcp.run.v2/GetWorkerPoolRequest schema})