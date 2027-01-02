;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.run.v2.CreateWorkerPoolRequest
  {:doc
     "Request message for creating a WorkerPool.\n\nProtobuf type `google.cloud.run.v2.CreateWorkerPoolRequest`"
   :file-git-sha "75944f3ef3597403f76da765f8eb1091b0401537"
   :fqcn "com.google.cloud.run.v2.CreateWorkerPoolRequest"
   :gcp.dev/certification
     {:base-seed 1798842888213
      :manifest "2ad371e3-8fca-5274-85f8-56b6923093d1"
      :passed-stages
        {:smoke 1798842888213 :standard 1798842888214 :stress 1798842888215}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-01T22:34:48.481694338Z"}}
  (:refer-clojure :only
                  [assoc cond-> declare defn get let not= some->> some? when])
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
  (when arg
    (let [res (cond-> {:parent (.getParent arg),
                       :workerPool (WorkerPool/to-edn (.getWorkerPool arg))}
                (.getValidateOnly arg) (assoc :validateOnly
                                         (.getValidateOnly arg))
                (some->> (.getWorkerPoolId arg)
                         (not= ""))
                  (assoc :workerPoolId (.getWorkerPoolId arg)))]
      (global/strict! :gcp.run.v2/CreateWorkerPoolRequest res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Request message for creating a WorkerPool.\n\nProtobuf type `google.cloud.run.v2.CreateWorkerPoolRequest`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.run.v2/CreateWorkerPoolRequest}
   [:parent
    {:doc
       "Required. The location and project in which this worker pool should be\ncreated. Format: `projects/{project}/locations/{location}`, where\n`{project}` can be project id or number. Only lowercase characters, digits,\nand hyphens.\n\n`string parent = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }`"}
    [:string {:min 1, :gen/max 1}]]
   [:validateOnly
    {:optional true,
     :doc
       "Optional. Indicates that the request should be validated and default values\npopulated, without persisting the request or creating any resources.\n\n`bool validate_only = 4 [(.google.api.field_behavior) = OPTIONAL];`"}
    :boolean]
   [:workerPool
    {:doc
       "Required. The WorkerPool instance to create.\n\n`.google.cloud.run.v2.WorkerPool worker_pool = 2 [(.google.api.field_behavior) = REQUIRED];`"}
    :gcp.run.v2/WorkerPool]
   [:workerPoolId
    {:optional true,
     :doc
       "Optional. The unique identifier for the WorkerPool. It must begin with\nletter, and cannot end with hyphen; must contain fewer than 50 characters.\nThe name of the worker pool becomes\n`{parent}/workerPools/{worker_pool_id}`.\nIf not provided, the server will generate a unique `worker_pool_id`.\n\n`string worker_pool_id = 3 [(.google.api.field_behavior) = OPTIONAL];`"}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.run.v2.CreateWorkerPoolRequest"
                          {:gcp.run.v2/CreateWorkerPoolRequest schema})