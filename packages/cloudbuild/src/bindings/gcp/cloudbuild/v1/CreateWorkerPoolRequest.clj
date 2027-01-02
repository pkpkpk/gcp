;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.cloudbuild.v1.CreateWorkerPoolRequest
  {:doc
     "Request to create a new `WorkerPool`.\n\nProtobuf type `google.devtools.cloudbuild.v1.CreateWorkerPoolRequest`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloudbuild.v1.CreateWorkerPoolRequest"
   :gcp.dev/certification
     {:base-seed 1798854192650
      :manifest "1f0a8878-b554-5159-9a7a-dff860ef9274"
      :passed-stages
        {:smoke 1798854192650 :standard 1798854192651 :stress 1798854192652}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-02T01:43:12.707562624Z"}}
  (:refer-clojure :only [assoc cond-> declare defn get let some? when])
  (:require [gcp.cloudbuild.v1.WorkerPool :as WorkerPool]
            [gcp.global :as global])
  (:import [com.google.cloudbuild.v1 CreateWorkerPoolRequest
            CreateWorkerPoolRequest$Builder]))

(declare from-edn to-edn)

(defn ^CreateWorkerPoolRequest from-edn
  [arg]
  (global/strict! :gcp.cloudbuild.v1/CreateWorkerPoolRequest arg :from-edn)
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
                       :workerPool (WorkerPool/to-edn (.getWorkerPool arg)),
                       :workerPoolId (.getWorkerPoolId arg)}
                (.getValidateOnly arg) (assoc :validateOnly
                                         (.getValidateOnly arg)))]
      (global/strict! :gcp.cloudbuild.v1/CreateWorkerPoolRequest res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Request to create a new `WorkerPool`.\n\nProtobuf type `google.devtools.cloudbuild.v1.CreateWorkerPoolRequest`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.cloudbuild.v1/CreateWorkerPoolRequest}
   [:parent
    {:doc
       "Required. The parent resource where this worker pool will be created.\nFormat: `projects/{project}/locations/{location}`.\n\n`string parent = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }`"}
    [:string {:min 1, :gen/max 1}]]
   [:validateOnly
    {:optional true,
     :doc
       "If set, validate the request and preview the response, but do not actually\npost it.\n\n`bool validate_only = 4;`"}
    :boolean]
   [:workerPool
    {:doc
       "Required. `WorkerPool` resource to create.\n\n`.google.devtools.cloudbuild.v1.WorkerPool worker_pool = 2 [(.google.api.field_behavior) = REQUIRED];`"}
    :gcp.cloudbuild.v1/WorkerPool]
   [:workerPoolId
    {:doc
       "Required. Immutable. The ID to use for the `WorkerPool`, which will become\nthe final component of the resource name.\n\nThis value should be 1-63 characters, and valid characters\nare /[a-z][0-9]-/.\n\n`string worker_pool_id = 3 [(.google.api.field_behavior) = IMMUTABLE, (.google.api.field_behavior) = REQUIRED];`"}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.cloudbuild.v1.CreateWorkerPoolRequest"
                          {:gcp.cloudbuild.v1/CreateWorkerPoolRequest schema})