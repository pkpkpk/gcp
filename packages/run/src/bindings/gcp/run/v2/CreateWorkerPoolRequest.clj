;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.run.v2.CreateWorkerPoolRequest
  {:doc
     "<pre>\nRequest message for creating a WorkerPool.\n</pre>\n\nProtobuf type {@code google.cloud.run.v2.CreateWorkerPoolRequest}"
   :file-git-sha "75944f3ef3597403f76da765f8eb1091b0401537"
   :fqcn "com.google.cloud.run.v2.CreateWorkerPoolRequest"
   :gcp.dev/certification
     {:base-seed 1798408498463
      :manifest "2ad371e3-8fca-5274-85f8-56b6923093d1"
      :passed-stages
        {:smoke 1798408498463 :standard 1798408498464 :stress 1798408498465}
      :protocol-hash
        "d7f465afe14d283333d0b500bc76bec60270d776c51cc012968b75af9ed60136"
      :timestamp "2026-12-27T21:55:01.502714380Z"}}
  (:require [gcp.global :as global]
            [gcp.run.v2.WorkerPool :as WorkerPool])
  (:import [com.google.cloud.run.v2 CreateWorkerPoolRequest
            CreateWorkerPoolRequest$Builder]))

(declare from-edn to-edn)

(defn ^CreateWorkerPoolRequest from-edn
  [arg]
  (global/strict! :gcp.run.v2/CreateWorkerPoolRequest arg :from-edn)
  (let [builder (CreateWorkerPoolRequest/newBuilder)]
    (when (some? (get arg :parent)) (.setParent builder (get arg :parent)))
    (when (some? (get arg :validateOnly))
      (.setValidateOnly builder (get arg :validateOnly)))
    (when (some? (get arg :workerPool))
      (.setWorkerPool builder (WorkerPool/from-edn (get arg :workerPool))))
    (when (some? (get arg :workerPoolId))
      (.setWorkerPoolId builder (get arg :workerPoolId)))
    (.build builder)))

(defn to-edn
  [^CreateWorkerPoolRequest arg]
  {:post [(global/strict! :gcp.run.v2/CreateWorkerPoolRequest % :to-edn)]}
  (when arg
    (cond-> {:parent (.getParent arg),
             :workerPool (WorkerPool/to-edn (.getWorkerPool arg))}
      (.getValidateOnly arg) (assoc :validateOnly (.getValidateOnly arg))
      (some->> (.getWorkerPoolId arg)
               (not= ""))
        (assoc :workerPoolId (.getWorkerPoolId arg)))))

(def schema
  [:map
   {:closed true,
    :doc
      "<pre>\nRequest message for creating a WorkerPool.\n</pre>\n\nProtobuf type {@code google.cloud.run.v2.CreateWorkerPoolRequest}",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.run.v2/CreateWorkerPoolRequest}
   [:parent
    {:getter-doc
       "<pre>\nRequired. The location and project in which this worker pool should be\ncreated. Format: `projects/{project}/locations/{location}`, where\n`{project}` can be project id or number. Only lowercase characters, digits,\nand hyphens.\n</pre>\n\n<code>\nstring parent = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }\n</code>\n\n@return The parent.",
     :setter-doc
       "<pre>\nRequired. The location and project in which this worker pool should be\ncreated. Format: `projects/{project}/locations/{location}`, where\n`{project}` can be project id or number. Only lowercase characters, digits,\nand hyphens.\n</pre>\n\n<code>\nstring parent = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }\n</code>\n\n@param value The parent to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]
   [:validateOnly
    {:optional true,
     :getter-doc
       "<pre>\nOptional. Indicates that the request should be validated and default values\npopulated, without persisting the request or creating any resources.\n</pre>\n\n<code>bool validate_only = 4 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@return The validateOnly.",
     :setter-doc
       "<pre>\nOptional. Indicates that the request should be validated and default values\npopulated, without persisting the request or creating any resources.\n</pre>\n\n<code>bool validate_only = 4 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@param value The validateOnly to set.\n@return This builder for chaining."}
    :boolean]
   [:workerPool
    {:getter-doc
       "<pre>\nRequired. The WorkerPool instance to create.\n</pre>\n\n<code>\n.google.cloud.run.v2.WorkerPool worker_pool = 2 [(.google.api.field_behavior) = REQUIRED];\n</code>\n\n@return The workerPool.",
     :setter-doc
       "<pre>\nRequired. The WorkerPool instance to create.\n</pre>\n\n<code>\n.google.cloud.run.v2.WorkerPool worker_pool = 2 [(.google.api.field_behavior) = REQUIRED];\n</code>"}
    :gcp.run.v2/WorkerPool]
   [:workerPoolId
    {:optional true,
     :getter-doc
       "<pre>\nOptional. The unique identifier for the WorkerPool. It must begin with\nletter, and cannot end with hyphen; must contain fewer than 50 characters.\nThe name of the worker pool becomes\n`{parent}/workerPools/{worker_pool_id}`.\nIf not provided, the server will generate a unique `worker_pool_id`.\n</pre>\n\n<code>string worker_pool_id = 3 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@return The workerPoolId.",
     :setter-doc
       "<pre>\nOptional. The unique identifier for the WorkerPool. It must begin with\nletter, and cannot end with hyphen; must contain fewer than 50 characters.\nThe name of the worker pool becomes\n`{parent}/workerPools/{worker_pool_id}`.\nIf not provided, the server will generate a unique `worker_pool_id`.\n</pre>\n\n<code>string worker_pool_id = 3 [(.google.api.field_behavior) = OPTIONAL];</code>\n\n@param value The workerPoolId to set.\n@return This builder for chaining."}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.run.v2.CreateWorkerPoolRequest"
                          {:gcp.run.v2/CreateWorkerPoolRequest schema})