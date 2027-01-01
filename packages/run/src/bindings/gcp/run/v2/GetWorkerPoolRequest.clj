;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.run.v2.GetWorkerPoolRequest
  {:doc
     "<pre>\nRequest message for obtaining a WorkerPool by its full name.\n</pre>\n\nProtobuf type {@code google.cloud.run.v2.GetWorkerPoolRequest}"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloud.run.v2.GetWorkerPoolRequest"
   :gcp.dev/certification
     {:base-seed 1798637216038
      :manifest "2ad371e3-8fca-5274-85f8-56b6923093d1"
      :passed-stages
        {:smoke 1798637216038 :standard 1798637216039 :stress 1798637216040}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2026-12-30T13:26:56.041390401Z"}}
  (:refer-clojure :only [cond-> declare defn get let some? when])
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
  (when arg
    (let [res (cond-> {:name (.getName arg)})]
      (global/strict! :gcp.run.v2/GetWorkerPoolRequest res :to-edn)
      res)))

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