;; THIS FILE IS GENERATED; DO NOT EDIT
(ns gcp.cloudbuild.v1.GetWorkerPoolRequest
  {:doc
     "Request to get a `WorkerPool` with the specified name.\n\nProtobuf type `google.devtools.cloudbuild.v1.GetWorkerPoolRequest`"
   :file-git-sha "5c6478cfe19f0e6fed142f628f625a978a16f345"
   :fqcn "com.google.cloudbuild.v1.GetWorkerPoolRequest"
   :gcp.dev/certification
     {:base-seed 1798854194645
      :manifest "1f0a8878-b554-5159-9a7a-dff860ef9274"
      :passed-stages
        {:smoke 1798854194645 :standard 1798854194646 :stress 1798854194647}
      :protocol-hash
        "808b08943fdf58cdea3b4f26b2fc9eb84f551e1ba573af8b331fc3c9f42ed5f6"
      :timestamp "2027-01-02T01:43:14.649451799Z"}}
  (:refer-clojure :only [cond-> declare defn get let some? when])
  (:require [gcp.global :as global])
  (:import [com.google.cloudbuild.v1 GetWorkerPoolRequest
            GetWorkerPoolRequest$Builder]))

(declare from-edn to-edn)

(defn ^GetWorkerPoolRequest from-edn
  [arg]
  (global/strict! :gcp.cloudbuild.v1/GetWorkerPoolRequest arg :from-edn)
  (let [builder (GetWorkerPoolRequest/newBuilder)]
    (when (some? (get arg :name)) (.setName builder (get arg :name)))
    (.build builder)))

(defn to-edn
  [^GetWorkerPoolRequest arg]
  (when arg
    (let [res (cond-> {:name (.getName arg)})]
      (global/strict! :gcp.cloudbuild.v1/GetWorkerPoolRequest res :to-edn)
      res)))

(def schema
  [:map
   {:closed true,
    :doc
      "Request to get a `WorkerPool` with the specified name.\n\nProtobuf type `google.devtools.cloudbuild.v1.GetWorkerPoolRequest`",
    :gcp/category :protobuf-message,
    :gcp/key :gcp.cloudbuild.v1/GetWorkerPoolRequest}
   [:name
    {:doc
       "Required. The name of the `WorkerPool` to retrieve.\nFormat: `projects/{project}/locations/{location}/workerPools/{workerPool}`.\n\n`string name = 1 [(.google.api.field_behavior) = REQUIRED, (.google.api.resource_reference) = { ... }`"}
    [:string {:min 1, :gen/max 1}]]])

(global/include-registry! "gcp.cloudbuild.v1.GetWorkerPoolRequest"
                          {:gcp.cloudbuild.v1/GetWorkerPoolRequest schema})